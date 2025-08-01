/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.unity3d.services.ads.token.INativeTokenGenerator
 *  com.unity3d.services.ads.token.INativeTokenGeneratorListener
 *  com.unity3d.services.core.configuration.IExperiments
 *  com.unity3d.services.core.configuration.PrivacyConfigStorage
 *  com.unity3d.services.core.properties.SdkProperties
 *  com.unity3d.services.core.properties.SdkProperties$InitializationState
 *  java.lang.Exception
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 */
package com.unity3d.services.ads.token;

import android.os.Handler;
import com.unity3d.services.ads.gmascar.GMA;
import com.unity3d.services.ads.gmascar.managers.IBiddingManager;
import com.unity3d.services.ads.token.AsyncTokenStorage;
import com.unity3d.services.ads.token.INativeTokenGenerator;
import com.unity3d.services.ads.token.INativeTokenGeneratorListener;
import com.unity3d.services.ads.token.NativeTokenGenerator;
import com.unity3d.services.ads.token.NativeTokenGeneratorWithPrivacyAwait;
import com.unity3d.services.ads.token.TokenStorage;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.configuration.PrivacyConfigStorage;
import com.unity3d.services.core.device.TokenType;
import com.unity3d.services.core.device.reader.GameSessionIdReader;
import com.unity3d.services.core.device.reader.IGameSessionIdReader;
import com.unity3d.services.core.device.reader.builder.DeviceInfoReaderBuilder;
import com.unity3d.services.core.device.reader.builder.DeviceInfoReaderBuilderWithExtras;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.InitializationStatusReader;
import com.unity3d.services.core.properties.SdkProperties;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import com.unity3d.services.core.request.metrics.TSIMetric;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class InMemoryAsyncTokenStorage
implements AsyncTokenStorage {
    private Configuration _configuration = new Configuration();
    private boolean _configurationWasSet = false;
    private DeviceInfoReaderBuilderWithExtras _deviceInfoReaderBuilderWithExtras;
    private final Handler _handler;
    private final InitializationStatusReader _initStatusReader = new InitializationStatusReader();
    private INativeTokenGenerator _nativeTokenGenerator;
    private final SDKMetricsSender _sdkMetrics;
    private boolean _tokenAvailable = false;
    private final List<TokenListenerState> _tokenListeners = new LinkedList();
    private TokenStorage _tokenStorage;

    public InMemoryAsyncTokenStorage(INativeTokenGenerator iNativeTokenGenerator, Handler handler, SDKMetricsSender sDKMetricsSender, TokenStorage tokenStorage) {
        this._handler = handler;
        this._nativeTokenGenerator = iNativeTokenGenerator;
        this._sdkMetrics = sDKMetricsSender;
        this._tokenStorage = tokenStorage;
    }

    private TokenListenerState addTimeoutHandler(IBiddingManager iBiddingManager) {
        InMemoryAsyncTokenStorage inMemoryAsyncTokenStorage = this;
        synchronized (inMemoryAsyncTokenStorage) {
            final TokenListenerState tokenListenerState = new TokenListenerState();
            tokenListenerState.biddingManager = iBiddingManager;
            tokenListenerState.tokenType = TokenType.TOKEN_REMOTE;
            tokenListenerState.runnable = new Runnable(){

                public void run() {
                    InMemoryAsyncTokenStorage.this.notifyTokenReady(tokenListenerState, null);
                }
            };
            this._tokenListeners.add((Object)tokenListenerState);
            this._handler.postDelayed(tokenListenerState.runnable, (long)this._configuration.getTokenTimeout());
            return tokenListenerState;
        }
    }

    private Map<String, String> getMetricTags() {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"state", (Object)this._initStatusReader.getInitializationStateString(SdkProperties.getCurrentInitializationState()));
        return hashMap;
    }

    private void handleTokenInvocation(final TokenListenerState tokenListenerState) {
        if (tokenListenerState.invoked) {
            return;
        }
        tokenListenerState.invoked = true;
        if (!this._tokenAvailable) {
            tokenListenerState.tokenType = TokenType.TOKEN_NATIVE;
            if (GMA.getInstance().hasSCARBiddingSupport() && this._deviceInfoReaderBuilderWithExtras != null) {
                HashMap hashMap = new HashMap();
                hashMap.put((Object)"tid", (Object)tokenListenerState.biddingManager.getTokenIdentifier());
                this._deviceInfoReaderBuilderWithExtras.setExtras((Map<String, String>)hashMap);
            }
            this._nativeTokenGenerator.generateToken(new INativeTokenGeneratorListener(){

                public void onReady(final String string2) {
                    InMemoryAsyncTokenStorage.this._handler.post(new Runnable(){

                        public void run() {
                            InMemoryAsyncTokenStorage.this.notifyTokenReady(tokenListenerState, string2);
                        }
                    });
                }

            });
            return;
        }
        tokenListenerState.tokenType = TokenType.TOKEN_REMOTE;
        String string2 = this._tokenStorage.getToken();
        if (string2 != null) {
            if (string2.isEmpty()) {
                return;
            }
            this.notifyTokenReady(tokenListenerState, string2);
        }
    }

    private boolean isValidConfig(Configuration configuration) {
        return configuration != null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void notifyListenersTokenReady() {
        InMemoryAsyncTokenStorage inMemoryAsyncTokenStorage = this;
        synchronized (inMemoryAsyncTokenStorage) {
            while (!this._tokenListeners.isEmpty()) {
                String string2 = this._tokenStorage.getToken();
                if (string2 == null) {
                    return;
                }
                this.notifyTokenReady((TokenListenerState)this._tokenListeners.get(0), string2);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void notifyTokenReady(TokenListenerState tokenListenerState, String string2) {
        InMemoryAsyncTokenStorage inMemoryAsyncTokenStorage = this;
        synchronized (inMemoryAsyncTokenStorage) {
            if (this._tokenListeners.remove((Object)tokenListenerState)) {
                String string3 = tokenListenerState.tokenType == TokenType.TOKEN_REMOTE ? tokenListenerState.biddingManager.getFormattedToken(string2) : string2;
                tokenListenerState.biddingManager.onUnityAdsTokenReady(string3);
                try {
                    this._handler.removeCallbacks(tokenListenerState.runnable);
                }
                catch (Exception exception) {
                    DeviceLog.exception("Failed to remove callback from a handler", exception);
                }
            }
            this.sendTokenMetrics(string2, tokenListenerState.tokenType);
            return;
        }
    }

    private void sendNativeTokenMetrics(String string2) {
        SDKMetricsSender sDKMetricsSender = this._sdkMetrics;
        if (sDKMetricsSender == null) {
            return;
        }
        if (string2 == null) {
            sDKMetricsSender.sendMetric(TSIMetric.newNativeGeneratedTokenNull(this.getMetricTags()));
            return;
        }
        sDKMetricsSender.sendMetric(TSIMetric.newNativeGeneratedTokenAvailable(this.getMetricTags()));
    }

    private void sendRemoteTokenMetrics(String string2) {
        if (this._sdkMetrics == null) {
            return;
        }
        if (string2 != null && !string2.isEmpty()) {
            this._sdkMetrics.sendMetric(TSIMetric.newAsyncTokenAvailable(this.getMetricTags()));
            return;
        }
        this._sdkMetrics.sendMetric(TSIMetric.newAsyncTokenNull(this.getMetricTags()));
    }

    private void sendTokenMetrics(String string2, TokenType tokenType) {
        int n2 = 3.$SwitchMap$com$unity3d$services$core$device$TokenType[tokenType.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                DeviceLog.error("Unknown token type passed to sendTokenMetrics");
                return;
            }
            this.sendRemoteTokenMetrics(string2);
            return;
        }
        this.sendNativeTokenMetrics(string2);
    }

    @Override
    public void getToken(IBiddingManager iBiddingManager) {
        InMemoryAsyncTokenStorage inMemoryAsyncTokenStorage = this;
        synchronized (inMemoryAsyncTokenStorage) {
            TokenListenerState tokenListenerState;
            block6 : {
                if (SdkProperties.getCurrentInitializationState() == SdkProperties.InitializationState.INITIALIZED_FAILED) {
                    iBiddingManager.onUnityAdsTokenReady(null);
                    this.sendTokenMetrics(null, TokenType.TOKEN_REMOTE);
                    return;
                }
                if (SdkProperties.getCurrentInitializationState() == SdkProperties.InitializationState.NOT_INITIALIZED) {
                    iBiddingManager.onUnityAdsTokenReady(null);
                    this.sendTokenMetrics(null, TokenType.TOKEN_REMOTE);
                    return;
                }
                tokenListenerState = this.addTimeoutHandler(iBiddingManager);
                boolean bl = this._configurationWasSet;
                if (bl) break block6;
                return;
            }
            this.handleTokenInvocation(tokenListenerState);
            return;
        }
    }

    @Override
    public void onTokenAvailable() {
        InMemoryAsyncTokenStorage inMemoryAsyncTokenStorage = this;
        synchronized (inMemoryAsyncTokenStorage) {
            block4 : {
                this._tokenAvailable = true;
                boolean bl = this._configurationWasSet;
                if (bl) break block4;
                return;
            }
            this.notifyListenersTokenReady();
            return;
        }
    }

    @Override
    public void setConfiguration(Configuration configuration) {
        InMemoryAsyncTokenStorage inMemoryAsyncTokenStorage = this;
        synchronized (inMemoryAsyncTokenStorage) {
            block7 : {
                boolean bl;
                this._configuration = configuration;
                this._configurationWasSet = bl = this.isValidConfig(configuration);
                if (bl) break block7;
                return;
            }
            try {
                if (this._nativeTokenGenerator == null) {
                    this._deviceInfoReaderBuilderWithExtras = new DeviceInfoReaderBuilderWithExtras(new ConfigurationReader(), PrivacyConfigStorage.getInstance(), GameSessionIdReader.getInstance());
                    ExecutorService executorService = Executors.newSingleThreadExecutor();
                    this._nativeTokenGenerator = new NativeTokenGenerator(executorService, this._deviceInfoReaderBuilderWithExtras);
                    if (configuration.getExperiments().shouldNativeTokenAwaitPrivacy()) {
                        this._nativeTokenGenerator = new NativeTokenGeneratorWithPrivacyAwait(executorService, this._nativeTokenGenerator, configuration.getPrivacyRequestWaitTimeout());
                    }
                }
                Iterator iterator = new ArrayList(this._tokenListeners).iterator();
                while (iterator.hasNext()) {
                    this.handleTokenInvocation((TokenListenerState)iterator.next());
                }
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    class TokenListenerState {
        public IBiddingManager biddingManager;
        public boolean invoked;
        public Runnable runnable;
        public TokenType tokenType;

        TokenListenerState() {
        }
    }

}

