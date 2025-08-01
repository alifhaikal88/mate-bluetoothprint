/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.ConditionVariable
 *  android.os.Looper
 *  android.view.View
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.ValueCallback
 *  android.webkit.WebResourceError
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.UnityCoreNetworkBridge
 *  com.safedk.android.utils.Logger
 *  com.unity3d.services.ads.api.AdUnit
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.configuration.IExperiments
 *  com.unity3d.services.core.properties.SdkProperties
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.IllegalThreadStateException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicReference
 *  org.json.JSONArray
 */
package com.unity3d.services.core.webview;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Looper;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.UnityCoreNetworkBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.services.ads.api.AdUnit;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.configuration.InitializeThread;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.misc.ViewUtilities;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewUrlBuilder;
import com.unity3d.services.core.webview.WebViewWithCache;
import com.unity3d.services.core.webview.bridge.CallbackStatus;
import com.unity3d.services.core.webview.bridge.IInvocationCallbackInvoker;
import com.unity3d.services.core.webview.bridge.IWebViewBridge;
import com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker;
import com.unity3d.services.core.webview.bridge.Invocation;
import com.unity3d.services.core.webview.bridge.NativeCallback;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import com.unity3d.services.core.webview.bridge.WebViewBridge;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;

public class WebViewApp
implements IWebViewBridgeInvoker {
    private static final int INVOKE_JS_CHARS_LENGTH = 22;
    private static ConditionVariable _conditionVariable;
    private static WebViewApp _currentApp;
    private static final AtomicReference<Boolean> _initialized;
    private static final AtomicReference<Integer> _webAppFailureCode;
    private static final AtomicReference<String> _webAppFailureMessage;
    private Configuration _configuration;
    private final HashMap<String, NativeCallback> _nativeCallbacks = new HashMap();
    private boolean _webAppLoaded = false;
    private WebView _webView;
    protected final IWebViewBridge _webViewBridge;

    static {
        _initialized = new AtomicReference((Object)false);
        _webAppFailureMessage = new AtomicReference();
        _webAppFailureCode = new AtomicReference();
    }

    public WebViewApp() {
        WebViewBridge.setClassTable(new Class[0]);
        this._webViewBridge = SharedInstances.INSTANCE.getWebViewBridge();
        _conditionVariable = new ConditionVariable();
    }

    private WebViewApp(Configuration configuration, boolean bl, boolean bl2) {
        this(configuration, bl, bl2, SharedInstances.INSTANCE.getWebViewBridge());
    }

    private WebViewApp(Configuration configuration, boolean bl, boolean bl2, IWebViewBridge iWebViewBridge) {
        WebView webView;
        this.setConfiguration(configuration);
        WebViewBridge.setClassTable(this.getConfiguration().getWebAppApiClassList());
        IExperiments iExperiments = configuration.getExperiments();
        this._webViewBridge = iWebViewBridge;
        if (bl) {
            webView = new WebViewWithCache(ClientProperties.getApplicationContext(), bl2, iExperiments);
        } else {
            Context context = ClientProperties.getApplicationContext();
            IWebViewBridge iWebViewBridge2 = SharedInstances.INSTANCE.getWebViewBridge();
            IInvocationCallbackInvoker iInvocationCallbackInvoker = SharedInstances.INSTANCE.getWebViewAppInvocationCallbackInvoker();
            webView = new WebView(context, bl2, iWebViewBridge2, iInvocationCallbackInvoker, iExperiments);
        }
        this._webView = webView;
        webView.setWebViewClient((WebViewClient)new WebAppClient());
    }

    private String buildInvokeJavascript(String string2, String string3, JSONArray jSONArray) {
        String string4 = jSONArray.toString();
        StringBuilder stringBuilder = new StringBuilder(22 + string2.length() + string3.length() + string4.length());
        stringBuilder.append("javascript:window.");
        stringBuilder.append(string2);
        stringBuilder.append(".");
        stringBuilder.append(string3);
        stringBuilder.append("(");
        stringBuilder.append(string4);
        stringBuilder.append(");");
        return stringBuilder.toString();
    }

    public static ErrorState create(Configuration configuration) throws IllegalThreadStateException {
        return WebViewApp.create(configuration, false);
    }

    public static ErrorState create(Configuration configuration, boolean bl) throws IllegalThreadStateException {
        DeviceLog.entered();
        if (bl) {
            return WebViewApp.createWithRemoteUrl(configuration);
        }
        if (!Thread.currentThread().equals((Object)Looper.getMainLooper().getThread())) {
            ConditionVariable conditionVariable;
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    WebViewApp webViewApp;
                    try {
                        Configuration configuration = Configuration.this;
                        webViewApp = new WebViewApp(configuration, configuration.getExperiments().isWebAssetAdCaching(), Configuration.this.getExperiments().isWebGestureNotRequired());
                    }
                    catch (Exception exception) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unity Ads SDK unable to create WebViewApp ");
                        stringBuilder.append(exception.getMessage());
                        DeviceLog.error(stringBuilder.toString());
                        _conditionVariable.open();
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("file://");
                    stringBuilder.append(SdkProperties.getLocalWebViewFile());
                    String string2 = new WebViewUrlBuilder(stringBuilder.toString(), Configuration.this).getUrlWithQueryString();
                    UnityCoreNetworkBridge.webviewLoadDataWithBaseURL((android.webkit.WebView)webViewApp.getWebView(), (String)string2, (String)Configuration.this.getWebViewData(), (String)"text/html", (String)"UTF-8", null);
                    WebViewApp.setCurrentApp(webViewApp);
                }
            });
            _conditionVariable = conditionVariable = new ConditionVariable();
            boolean bl2 = conditionVariable.block(configuration.getWebViewAppCreateTimeout());
            WebViewApp webViewApp = WebViewApp.getCurrentApp();
            boolean bl3 = true;
            boolean bl4 = webViewApp != null;
            boolean bl5 = bl4 && WebViewApp.getCurrentApp().isWebAppInitialized();
            if (!(bl2 && bl4 && bl5)) {
                bl3 = false;
            }
            if (!bl3) {
                if (!bl2) {
                    return ErrorState.CreateWebviewTimeout;
                }
                if (WebViewApp.getCurrentApp() == null) {
                    return ErrorState.CreateWebview;
                }
                return WebViewApp.getCurrentApp().getErrorStateFromWebAppCode();
            }
            return null;
        }
        throw new IllegalThreadStateException("Cannot call create() from main thread!");
    }

    private static ErrorState createWithRemoteUrl(Configuration configuration) {
        if (!Thread.currentThread().equals((Object)Looper.getMainLooper().getThread())) {
            ConditionVariable conditionVariable;
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    WebViewApp webViewApp;
                    try {
                        Configuration configuration = Configuration.this;
                        webViewApp = new WebViewApp(configuration, true, configuration.getExperiments().isWebGestureNotRequired());
                    }
                    catch (Exception exception) {
                        DeviceLog.error("Unity Ads SDK unable to create WebViewApp");
                        _conditionVariable.open();
                        return;
                    }
                    String string2 = new WebViewUrlBuilder(Configuration.this.getWebViewUrl(), Configuration.this).getUrlWithQueryString();
                    webViewApp.getWebView().loadUrl(string2);
                    WebViewApp.setCurrentApp(webViewApp);
                }
            });
            _conditionVariable = conditionVariable = new ConditionVariable();
            boolean bl = conditionVariable.block(configuration.getWebViewAppCreateTimeout());
            WebViewApp webViewApp = WebViewApp.getCurrentApp();
            boolean bl2 = true;
            boolean bl3 = webViewApp != null;
            boolean bl4 = bl3 && WebViewApp.getCurrentApp().isWebAppInitialized();
            if (!(bl && bl3 && bl4)) {
                bl2 = false;
            }
            if (!bl2) {
                if (!bl) {
                    return ErrorState.CreateWebviewTimeout;
                }
                if (WebViewApp.getCurrentApp() == null) {
                    return ErrorState.CreateWebview;
                }
                return WebViewApp.getCurrentApp().getErrorStateFromWebAppCode();
            }
            return null;
        }
        throw new IllegalThreadStateException("Cannot call create() from main thread!");
    }

    public static WebViewApp getCurrentApp() {
        return _currentApp;
    }

    private void invokeJavascriptMethod(String string2, String string3, JSONArray jSONArray) {
        String string4 = this.buildInvokeJavascript(string2, string3, jSONArray);
        DeviceLog.debug("Invoking javascript: %s", string4);
        this.getWebView().evaluateJavascript(string4, null);
    }

    public static void setCurrentApp(WebViewApp webViewApp) {
        _currentApp = webViewApp;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void addCallback(NativeCallback nativeCallback) {
        HashMap<String, NativeCallback> hashMap;
        HashMap<String, NativeCallback> hashMap2 = hashMap = this._nativeCallbacks;
        synchronized (hashMap2) {
            this._nativeCallbacks.put((Object)nativeCallback.getId(), (Object)nativeCallback);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public NativeCallback getCallback(String string2) {
        HashMap<String, NativeCallback> hashMap;
        HashMap<String, NativeCallback> hashMap2 = hashMap = this._nativeCallbacks;
        synchronized (hashMap2) {
            return (NativeCallback)this._nativeCallbacks.get((Object)string2);
        }
    }

    public Configuration getConfiguration() {
        return this._configuration;
    }

    public ErrorState getErrorStateFromWebAppCode() {
        int n = this.getWebAppFailureCode();
        if (n == 1) {
            return ErrorState.CreateWebviewGameIdDisabled;
        }
        if (n == 2) {
            return ErrorState.CreateWebviewConfigError;
        }
        if (n == 3) {
            return ErrorState.CreateWebviewInvalidArgument;
        }
        return ErrorState.CreateWebview;
    }

    public int getWebAppFailureCode() {
        return (Integer)_webAppFailureCode.get();
    }

    public String getWebAppFailureMessage() {
        return (String)_webAppFailureMessage.get();
    }

    public WebView getWebView() {
        return this._webView;
    }

    public boolean invokeCallback(Invocation invocation) {
        if (!this.isWebAppLoaded()) {
            DeviceLog.debug("invokeBatchCallback ignored because web app is not loaded");
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        ArrayList<ArrayList<Object>> arrayList = invocation.getResponses();
        if (arrayList != null && !arrayList.isEmpty()) {
            for (ArrayList arrayList2 : arrayList) {
                CallbackStatus callbackStatus = (CallbackStatus)((Object)arrayList2.get(0));
                Enum enum_ = (Enum)arrayList2.get(1);
                Object[] arrobject = (Object[])arrayList2.get(2);
                String string2 = (String)arrobject[0];
                Object[] arrobject2 = Arrays.copyOfRange((Object[])arrobject, (int)1, (int)arrobject.length);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add((Object)string2);
                arrayList3.add((Object)callbackStatus.toString());
                JSONArray jSONArray2 = new JSONArray();
                if (enum_ != null) {
                    jSONArray2.put((Object)enum_.name());
                }
                int n = arrobject2.length;
                for (int i = 0; i < n; ++i) {
                    jSONArray2.put(arrobject2[i]);
                }
                arrayList3.add((Object)jSONArray2);
                JSONArray jSONArray3 = new JSONArray();
                Iterator iterator = arrayList3.iterator();
                while (iterator.hasNext()) {
                    jSONArray3.put(iterator.next());
                }
                jSONArray.put((Object)jSONArray3);
            }
        }
        try {
            this.invokeJavascriptMethod("nativebridge", "handleCallback", jSONArray);
            return true;
        }
        catch (Exception exception) {
            DeviceLog.exception("Error while invoking batch response for WebView", exception);
            return true;
        }
    }

    @Override
    public /* varargs */ boolean invokeMethod(String string2, String string3, Method method, Object ... arrobject) {
        if (!this.isWebAppLoaded()) {
            DeviceLog.debug("invokeMethod ignored because web app is not loaded");
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put((Object)string2);
        jSONArray.put((Object)string3);
        if (method != null) {
            NativeCallback nativeCallback = new NativeCallback(method);
            this.addCallback(nativeCallback);
            jSONArray.put((Object)nativeCallback.getId());
        } else {
            jSONArray.put(null);
        }
        if (arrobject != null) {
            int n = arrobject.length;
            for (int i = 0; i < n; ++i) {
                jSONArray.put(arrobject[i]);
            }
        }
        try {
            this.invokeJavascriptMethod("nativebridge", "handleInvocation", jSONArray);
            return true;
        }
        catch (Exception exception) {
            DeviceLog.exception("Error invoking javascript method", exception);
            return false;
        }
    }

    public boolean isWebAppInitialized() {
        return (Boolean)_initialized.get();
    }

    public boolean isWebAppLoaded() {
        return this._webAppLoaded;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void removeCallback(NativeCallback nativeCallback) {
        HashMap<String, NativeCallback> hashMap;
        HashMap<String, NativeCallback> hashMap2 = hashMap = this._nativeCallbacks;
        synchronized (hashMap2) {
            this._nativeCallbacks.remove((Object)nativeCallback.getId());
            return;
        }
    }

    public void resetWebViewAppInitialization() {
        this._webAppLoaded = false;
        _webAppFailureCode.set((Object)-1);
        _webAppFailureMessage.set((Object)"");
        _initialized.set((Object)false);
    }

    public /* varargs */ boolean sendEvent(Enum enum_, Enum enum_2, Object ... arrobject) {
        if (!this.isWebAppLoaded()) {
            DeviceLog.debug("sendEvent ignored because web app is not loaded");
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put((Object)enum_.name());
        jSONArray.put((Object)enum_2.name());
        int n = arrobject.length;
        for (int i = 0; i < n; ++i) {
            jSONArray.put(arrobject[i]);
        }
        try {
            this.invokeJavascriptMethod("nativebridge", "handleEvent", jSONArray);
            return true;
        }
        catch (Exception exception) {
            DeviceLog.exception("Error while sending event to WebView", exception);
            return false;
        }
    }

    public void setConfiguration(Configuration configuration) {
        this._configuration = configuration;
    }

    public void setWebAppFailureCode(int n) {
        _webAppFailureCode.set((Object)n);
    }

    public void setWebAppFailureMessage(String string2) {
        _webAppFailureMessage.set((Object)string2);
    }

    public void setWebAppInitialized(boolean bl) {
        _initialized.set((Object)bl);
        _conditionVariable.open();
    }

    public void setWebAppLoaded(boolean bl) {
        this._webAppLoaded = bl;
    }

    public void setWebView(WebView webView) {
        this._webView = webView;
    }

    private static class WebAppClient
    extends WebViewClient {
        private WebAppClient() {
        }

        public void onLoadResource(android.webkit.WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.unity3d.services.core", (android.webkit.WebView)webView, (String)string2);
        }

        public void onPageFinished(android.webkit.WebView webView, String string2) {
            Logger.d((String)"UnityCore|SafeDK: Execution> Lcom/unity3d/services/core/webview/WebViewApp$WebAppClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.unity3d.services.core", (android.webkit.WebView)webView, (String)string2);
            this.safedk_WebViewApp$WebAppClient_onPageFinished_04e34a27a27fb7594f0b675e3426abd6(webView, string2);
        }

        public void onReceivedError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (Build.VERSION.SDK_INT >= 23 && webResourceRequest != null && webResourceError != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unity Ads SDK encountered an error (code: ");
                stringBuilder.append(webResourceError.getErrorCode());
                stringBuilder.append(")  in WebView while loading a resource ");
                stringBuilder.append((Object)webResourceRequest.getUrl());
                DeviceLog.error(stringBuilder.toString());
                return;
            }
            if (Build.VERSION.SDK_INT >= 21 && webResourceRequest != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unity Ads SDK encountered an error in WebView while loading a resource ");
                stringBuilder.append((Object)webResourceRequest.getUrl());
                DeviceLog.error(stringBuilder.toString());
                return;
            }
            DeviceLog.error("Unity Ads SDK encountered an error in WebView while loading a resource");
        }

        public boolean onRenderProcessGone(android.webkit.WebView webView, final RenderProcessGoneDetail renderProcessGoneDetail) {
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    if (AdUnit.getAdUnitActivity() != null) {
                        AdUnit.getAdUnitActivity().finish();
                    }
                    if (WebViewApp.getCurrentApp() != null && WebViewApp.getCurrentApp().getWebView() != null) {
                        ViewUtilities.removeViewFromParent((View)WebViewApp.getCurrentApp().getWebView());
                    }
                    InitializeThread.reset();
                }
            });
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UnityAds SDK WebView render process gone with following reason : ");
            stringBuilder.append(renderProcessGoneDetail.toString());
            DeviceLog.error(stringBuilder.toString());
            ((SDKMetricsSender)Utilities.getService(SDKMetricsSender.class)).sendEvent("native_webview_render_process_gone", null, (Map)new HashMap<String, String>(){
                {
                    if (Build.VERSION.SDK_INT >= 26) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("");
                        stringBuilder.append(renderProcessGoneDetail2.didCrash());
                        this.put((Object)"dc", (Object)stringBuilder.toString());
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("");
                        stringBuilder2.append(renderProcessGoneDetail2.rendererPriorityAtExit());
                        this.put((Object)"pae", (Object)stringBuilder2.toString());
                    }
                }
            });
            return true;
        }

        public void safedk_WebViewApp$WebAppClient_onPageFinished_04e34a27a27fb7594f0b675e3426abd6(android.webkit.WebView webView, String string2) {
            super.onPageFinished(webView, string2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unity Ads SDK finished loading URL inside WebView: ");
            stringBuilder.append(string2);
            DeviceLog.debug(stringBuilder.toString());
        }

        public WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.unity3d.services.core", (android.webkit.WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.unity3d.services.core", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }

        public boolean shouldOverrideUrlLoading(android.webkit.WebView webView, String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unity Ads SDK attempts to load URL inside WebView: ");
            stringBuilder.append(string2);
            DeviceLog.debug(stringBuilder.toString());
            return false;
        }

    }

}

