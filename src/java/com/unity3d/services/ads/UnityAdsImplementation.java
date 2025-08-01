/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.unity3d.ads.IUnityAdsInitializationListener
 *  com.unity3d.ads.IUnityAdsLoadListener
 *  com.unity3d.ads.IUnityAdsShowListener
 *  com.unity3d.ads.IUnityAdsTokenListener
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsLoadError
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  com.unity3d.ads.UnityAdsLoadOptions
 *  com.unity3d.ads.UnityAdsShowOptions
 *  com.unity3d.ads.core.configuration.AlternativeFlowReader
 *  com.unity3d.services.UnityAdsSDK
 *  com.unity3d.services.UnityServices
 *  com.unity3d.services.ads.IUnityAds
 *  com.unity3d.services.ads.gmascar.managers.BiddingBaseManager
 *  com.unity3d.services.ads.gmascar.managers.BiddingManagerFactory
 *  com.unity3d.services.ads.operation.show.IShowModule
 *  com.unity3d.services.ads.operation.show.ShowOperationState
 *  com.unity3d.services.ads.token.AsyncTokenStorage
 *  com.unity3d.services.ads.token.TokenStorage
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.configuration.ConfigurationReader
 *  com.unity3d.services.core.configuration.IExperiments
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.properties.ClientProperties
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  com.unity3d.services.core.webview.WebViewApp
 *  com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  kotlinx.coroutines.Job
 */
package com.unity3d.services.ads;

import android.app.Activity;
import android.content.Context;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.configuration.AlternativeFlowReader;
import com.unity3d.services.UnityAdsSDK;
import com.unity3d.services.UnityServices;
import com.unity3d.services.ads.IUnityAds;
import com.unity3d.services.ads.UnityAdsImplementation$$ExternalSyntheticLambda0;
import com.unity3d.services.ads.gmascar.managers.BiddingBaseManager;
import com.unity3d.services.ads.gmascar.managers.BiddingManagerFactory;
import com.unity3d.services.ads.gmascar.managers.IBiddingManager;
import com.unity3d.services.ads.operation.load.LoadModule;
import com.unity3d.services.ads.operation.load.LoadOperationState;
import com.unity3d.services.ads.operation.show.IShowModule;
import com.unity3d.services.ads.operation.show.ShowModule;
import com.unity3d.services.ads.operation.show.ShowOperationState;
import com.unity3d.services.ads.token.AsyncTokenStorage;
import com.unity3d.services.ads.token.TokenStorage;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.metrics.AdOperationMetric;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker;
import com.unity3d.services.core.webview.bridge.WebViewBridgeInvoker;
import kotlinx.coroutines.Job;

public final class UnityAdsImplementation
implements IUnityAds {
    private static Configuration configuration;
    private static IUnityAds instance;
    private static WebViewBridgeInvoker webViewBridgeInvoker;
    private final AlternativeFlowReader alternativeFlowReader = (AlternativeFlowReader)Utilities.getService(AlternativeFlowReader.class);
    private final AsyncTokenStorage asyncTokenStorage = (AsyncTokenStorage)Utilities.getService(AsyncTokenStorage.class);
    private final SDKMetricsSender sdkMetricsSender = (SDKMetricsSender)Utilities.getService(SDKMetricsSender.class);
    private final TokenStorage tokenStorage = (TokenStorage)Utilities.getService(TokenStorage.class);

    static {
        webViewBridgeInvoker = new WebViewBridgeInvoker();
    }

    public static IUnityAds getInstance() {
        if (instance == null) {
            instance = new UnityAdsImplementation();
        }
        return instance;
    }

    private void handleShowError(IUnityAdsShowListener iUnityAdsShowListener, String string, UnityAds.UnityAdsShowError unityAdsShowError, String string2) {
        this.sdkMetricsSender.sendMetricWithInitState(AdOperationMetric.newAdShowFailure(unityAdsShowError, (Long)0L));
        if (iUnityAdsShowListener == null) {
            return;
        }
        iUnityAdsShowListener.onUnityAdsShowFailure(string, unityAdsShowError, string2);
    }

    static /* synthetic */ void lambda$getToken$0(IUnityAdsTokenListener iUnityAdsTokenListener) {
        iUnityAdsTokenListener.onUnityAdsTokenReady(null);
    }

    public static void setConfiguration(Configuration configuration) {
        UnityAdsImplementation.configuration = configuration;
    }

    public boolean getDebugMode() {
        return UnityServices.getDebugMode();
    }

    public String getToken() {
        String string = this.tokenStorage.getToken();
        if (string != null) {
            if (string.isEmpty()) {
                return null;
            }
            Configuration configuration = UnityAdsImplementation.configuration;
            if (configuration == null) {
                configuration = new ConfigurationReader().getCurrentConfiguration();
            }
            BiddingBaseManager biddingBaseManager = BiddingManagerFactory.getInstance().createManager(null, configuration.getExperiments());
            biddingBaseManager.start();
            return biddingBaseManager.getFormattedToken(string);
        }
        return null;
    }

    public void getToken(IUnityAdsTokenListener iUnityAdsTokenListener) {
        if (iUnityAdsTokenListener == null) {
            DeviceLog.info("Please provide non-null listener to UnityAds.GetToken method");
            return;
        }
        if (ClientProperties.getApplicationContext() == null) {
            Utilities.wrapCustomerListener((Runnable)new UnityAdsImplementation$$ExternalSyntheticLambda0(iUnityAdsTokenListener));
            return;
        }
        Configuration configuration = UnityAdsImplementation.configuration;
        if (configuration == null) {
            configuration = new ConfigurationReader().getCurrentConfiguration();
        }
        BiddingBaseManager biddingBaseManager = BiddingManagerFactory.getInstance().createManager(iUnityAdsTokenListener, configuration.getExperiments());
        biddingBaseManager.start();
        this.asyncTokenStorage.getToken((IBiddingManager)biddingBaseManager);
    }

    public String getVersion() {
        return UnityServices.getVersion();
    }

    public void initialize(Context context, String string, boolean bl, IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        DeviceLog.entered();
        UnityServices.initialize((Context)context, (String)string, (boolean)bl, (IUnityAdsInitializationListener)iUnityAdsInitializationListener);
    }

    public boolean isInitialized() {
        return UnityServices.isInitialized();
    }

    public boolean isSupported() {
        return UnityServices.isSupported();
    }

    public void load(String string, UnityAdsLoadOptions unityAdsLoadOptions, IUnityAdsLoadListener iUnityAdsLoadListener) {
        if (this.alternativeFlowReader.invoke()) {
            if (string == null) {
                if (iUnityAdsLoadListener != null) {
                    iUnityAdsLoadListener.onUnityAdsFailedToLoad(null, UnityAds.UnityAdsLoadError.INVALID_ARGUMENT, "[UnityAds] Placement ID cannot be null");
                }
                return;
            }
            UnityAdsSDK.INSTANCE.load(string, unityAdsLoadOptions, iUnityAdsLoadListener);
            return;
        }
        Configuration configuration = UnityAdsImplementation.configuration;
        if (configuration == null) {
            configuration = new Configuration();
        }
        LoadModule.getInstance().executeAdOperation((IWebViewBridgeInvoker)webViewBridgeInvoker, (Object)new LoadOperationState(string, iUnityAdsLoadListener, unityAdsLoadOptions, configuration));
    }

    public void setDebugMode(boolean bl) {
        UnityServices.setDebugMode((boolean)bl);
    }

    public void show(Activity activity, String string) {
        this.show(activity, string, new UnityAdsShowOptions(), null);
    }

    public void show(Activity activity, String string, IUnityAdsShowListener iUnityAdsShowListener) {
        this.show(activity, string, new UnityAdsShowOptions(), iUnityAdsShowListener);
    }

    public void show(Activity activity, String string, UnityAdsShowOptions unityAdsShowOptions, IUnityAdsShowListener iUnityAdsShowListener) {
        if (!this.isSupported()) {
            this.handleShowError(iUnityAdsShowListener, string, UnityAds.UnityAdsShowError.NOT_INITIALIZED, "Unity Ads is not supported for this device");
            return;
        }
        if (!this.isInitialized()) {
            this.handleShowError(iUnityAdsShowListener, string, UnityAds.UnityAdsShowError.NOT_INITIALIZED, "Unity Ads is not initialized");
            return;
        }
        if (activity == null) {
            this.handleShowError(iUnityAdsShowListener, string, UnityAds.UnityAdsShowError.INVALID_ARGUMENT, "Activity must not be null");
            return;
        }
        if (this.alternativeFlowReader.invoke()) {
            if (string == null) {
                this.handleShowError(iUnityAdsShowListener, "", UnityAds.UnityAdsShowError.INVALID_ARGUMENT, "[UnityAds] Placement ID cannot be null");
                return;
            }
            UnityAdsSDK.INSTANCE.show(string, unityAdsShowOptions, iUnityAdsShowListener);
            return;
        }
        Configuration configuration = UnityAdsImplementation.configuration;
        if (configuration == null) {
            configuration = new Configuration();
        }
        Configuration configuration2 = configuration;
        ClientProperties.setActivity((Activity)activity);
        IShowModule iShowModule = ShowModule.getInstance();
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        ShowOperationState showOperationState = new ShowOperationState(string, iUnityAdsShowListener, activity, unityAdsShowOptions, configuration2);
        iShowModule.executeAdOperation((IWebViewBridgeInvoker)webViewApp, (Object)showOperationState);
    }
}

