/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.ConditionVariable
 *  com.unity3d.services.ads.token.INativeTokenGenerator
 *  com.unity3d.services.ads.token.INativeTokenGeneratorListener
 *  com.unity3d.services.core.configuration.PrivacyConfig
 *  com.unity3d.services.core.configuration.PrivacyConfigStorage
 *  com.unity3d.services.core.misc.IObserver
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.concurrent.ExecutorService
 */
package com.unity3d.services.ads.token;

import android.os.ConditionVariable;
import com.unity3d.services.ads.token.INativeTokenGenerator;
import com.unity3d.services.ads.token.INativeTokenGeneratorListener;
import com.unity3d.services.core.configuration.PrivacyConfig;
import com.unity3d.services.core.configuration.PrivacyConfigStorage;
import com.unity3d.services.core.misc.IObserver;
import java.util.concurrent.ExecutorService;

public class NativeTokenGeneratorWithPrivacyAwait
implements INativeTokenGenerator {
    private final ExecutorService _executorService;
    private final INativeTokenGenerator _nativeTokenGenerator;
    private final ConditionVariable _privacyAwait;
    private final int _privacyAwaitTimeout;

    public NativeTokenGeneratorWithPrivacyAwait(ExecutorService executorService, INativeTokenGenerator iNativeTokenGenerator, int n) {
        this._executorService = executorService;
        this._nativeTokenGenerator = iNativeTokenGenerator;
        this._privacyAwait = new ConditionVariable();
        this._privacyAwaitTimeout = n;
    }

    public void generateToken(INativeTokenGeneratorListener iNativeTokenGeneratorListener) {
        IObserver<PrivacyConfig> iObserver = new IObserver<PrivacyConfig>(){

            public void updated(PrivacyConfig privacyConfig) {
                NativeTokenGeneratorWithPrivacyAwait.this._privacyAwait.open();
            }
        };
        PrivacyConfigStorage.getInstance().registerObserver((IObserver)iObserver);
        this._executorService.execute(new Runnable((IObserver)iObserver, iNativeTokenGeneratorListener){
            final /* synthetic */ INativeTokenGeneratorListener val$callback;
            final /* synthetic */ IObserver val$privacyConfigObserver;
            {
                this.val$privacyConfigObserver = iObserver;
                this.val$callback = iNativeTokenGeneratorListener;
            }

            public void run() {
                NativeTokenGeneratorWithPrivacyAwait.this._privacyAwait.block((long)NativeTokenGeneratorWithPrivacyAwait.this._privacyAwaitTimeout);
                PrivacyConfigStorage.getInstance().unregisterObserver(this.val$privacyConfigObserver);
                NativeTokenGeneratorWithPrivacyAwait.this._nativeTokenGenerator.generateToken(this.val$callback);
            }
        });
    }

}

