/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.MotionEvent
 *  android.view.View
 *  android.webkit.ValueCallback
 *  android.webkit.WebSettings
 *  android.webkit.WebSettings$PluginState
 *  android.webkit.WebSettings$RenderPriority
 *  android.webkit.WebView
 *  androidx.webkit.WebViewCompat
 *  androidx.webkit.WebViewCompat$WebMessageListener
 *  androidx.webkit.WebViewFeature
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.internal.SafeDKWebAppInterface
 *  com.safedk.android.internal.partials.NetworkBridge
 *  com.safedk.android.utils.Logger
 *  com.unity3d.services.core.configuration.IExperiments
 *  com.unity3d.services.core.di.IServiceComponent
 *  com.unity3d.services.core.di.IServiceProvider
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  com.unity3d.services.core.webview.WebView$
 *  com.unity3d.services.core.webview.WebView$$ExternalSyntheticLambda0
 *  com.unity3d.services.core.webview.WebView$$ExternalSyntheticLambda1
 *  com.unity3d.services.core.webview.WebView$$ExternalSyntheticLambda2
 *  com.unity3d.services.core.webview.WebView$special$
 *  com.unity3d.services.core.webview.WebView$special$$inlined
 *  com.unity3d.services.core.webview.WebView$special$$inlined$inject
 *  com.unity3d.services.core.webview.WebView$special$$inlined$inject$default
 *  com.unity3d.services.core.webview.bridge.IInvocationCallbackInvoker
 *  com.unity3d.services.core.webview.bridge.IWebViewBridge
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Set
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.webview;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.services.core.configuration.Experiments;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.misc.ViewUtilities;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import com.unity3d.services.core.webview.WebView$;
import com.unity3d.services.core.webview.WebView$special$;
import com.unity3d.services.core.webview.WebViewMetricKt;
import com.unity3d.services.core.webview.bridge.IInvocationCallbackInvoker;
import com.unity3d.services.core.webview.bridge.IWebViewBridge;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import com.unity3d.services.core.webview.bridge.WebViewBridgeInterface;
import dalvik.annotation.SourceDebugExtension;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@SourceDebugExtension(value="SMAP\nWebView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebView.kt\ncom/unity3d/services/core/webview/WebView\n+ 2 IServiceComponent.kt\ncom/unity3d/services/core/di/IServiceComponentKt\n*L\n1#1,110:1\n29#2,5:111\n*S KotlinDebug\n*F\n+ 1 WebView.kt\ncom/unity3d/services/core/webview/WebView\n*L\n32#1:111,5\n*E\n")
@Metadata(d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0019H\u0016R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lcom/unity3d/services/core/webview/WebView;", "Landroid/webkit/WebView;", "Lcom/unity3d/services/core/di/IServiceComponent;", "context", "Landroid/content/Context;", "shouldNotRequireGesturePlayback", "", "webViewBridge", "Lcom/unity3d/services/core/webview/bridge/IWebViewBridge;", "callbackInvoker", "Lcom/unity3d/services/core/webview/bridge/IInvocationCallbackInvoker;", "experiments", "Lcom/unity3d/services/core/configuration/IExperiments;", "(Landroid/content/Context;ZLcom/unity3d/services/core/webview/bridge/IWebViewBridge;Lcom/unity3d/services/core/webview/bridge/IInvocationCallbackInvoker;Lcom/unity3d/services/core/configuration/IExperiments;)V", "sdkMetricsSender", "Lcom/unity3d/services/core/request/metrics/SDKMetricsSender;", "getSdkMetricsSender", "()Lcom/unity3d/services/core/request/metrics/SDKMetricsSender;", "sdkMetricsSender$delegate", "Lkotlin/Lazy;", "webViewBridgeInterface", "Lcom/unity3d/services/core/webview/bridge/WebViewBridgeInterface;", "evaluateJavascript", "", "script", "", "resultCallback", "Landroid/webkit/ValueCallback;", "loadUrl", "url", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public class WebView
extends android.webkit.WebView
implements IServiceComponent {
    private final Lazy sdkMetricsSender$delegate;
    private final WebViewBridgeInterface webViewBridgeInterface;

    public static /* synthetic */ void $r8$lambda$_rTxiPsfKa4Kd9bNxyET7_zYdWU(WebView webView, String string, ValueCallback valueCallback) {
        WebView.evaluateJavascript$lambda$1(webView, string, valueCallback);
    }

    public WebView(Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        this(context, false, null, null, null, 30, null);
    }

    public WebView(Context context, boolean bl) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        this(context, bl, null, null, null, 28, null);
    }

    public WebView(Context context, boolean bl, IWebViewBridge iWebViewBridge) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)iWebViewBridge, (String)"webViewBridge");
        this(context, bl, iWebViewBridge, null, null, 24, null);
    }

    public WebView(Context context, boolean bl, IWebViewBridge iWebViewBridge, IInvocationCallbackInvoker iInvocationCallbackInvoker) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)iWebViewBridge, (String)"webViewBridge");
        Intrinsics.checkNotNullParameter((Object)iInvocationCallbackInvoker, (String)"callbackInvoker");
        this(context, bl, iWebViewBridge, iInvocationCallbackInvoker, null, 16, null);
    }

    public WebView(Context context, boolean bl, IWebViewBridge iWebViewBridge, IInvocationCallbackInvoker iInvocationCallbackInvoker, IExperiments iExperiments) {
        WebViewBridgeInterface webViewBridgeInterface;
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)iWebViewBridge, (String)"webViewBridge");
        Intrinsics.checkNotNullParameter((Object)iInvocationCallbackInvoker, (String)"callbackInvoker");
        Intrinsics.checkNotNullParameter((Object)iExperiments, (String)"experiments");
        super(context);
        IServiceComponent iServiceComponent = this;
        this.sdkMetricsSender$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.NONE, (Function0)((Function0)new Function0<SDKMetricsSender>(iServiceComponent, ""){
            final /* synthetic */ String $named;
            final /* synthetic */ IServiceComponent $this_inject;
            {
                this.$this_inject = iServiceComponent;
                this.$named = string;
                super(0);
            }

            public final SDKMetricsSender invoke() {
                IServiceComponent iServiceComponent = this.$this_inject;
                String string = this.$named;
                return iServiceComponent.getServiceProvider().getRegistry().getService(string, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(SDKMetricsSender.class));
            }
        }));
        this.webViewBridgeInterface = webViewBridgeInterface = new WebViewBridgeInterface(iWebViewBridge, iInvocationCallbackInvoker);
        WebSettings webSettings = this.getSettings();
        webSettings.setAllowFileAccessFromFileURLs(true);
        webSettings.setAllowUniversalAccessFromFileURLs(true);
        webSettings.setAllowFileAccess(true);
        webSettings.setBlockNetworkImage(false);
        webSettings.setBlockNetworkLoads(false);
        webSettings.setBuiltInZoomControls(false);
        webSettings.setCacheMode(2);
        webSettings.setDatabaseEnabled(false);
        webSettings.setDisplayZoomControls(false);
        webSettings.setDomStorageEnabled(false);
        webSettings.setEnableSmoothTransition(false);
        webSettings.setGeolocationEnabled(false);
        webSettings.setJavaScriptCanOpenWindowsAutomatically(false);
        webSettings.setJavaScriptEnabled(true);
        webSettings.setLightTouchEnabled(false);
        webSettings.setLoadWithOverviewMode(false);
        webSettings.setLoadsImagesAutomatically(true);
        webSettings.setMediaPlaybackRequiresUserGesture(false);
        if (Build.VERSION.SDK_INT >= 21) {
            webSettings.setMixedContentMode(1);
        }
        webSettings.setNeedInitialFocus(true);
        webSettings.setPluginState(WebSettings.PluginState.OFF);
        webSettings.setRenderPriority(WebSettings.RenderPriority.NORMAL);
        webSettings.setSaveFormData(false);
        webSettings.setSavePassword(false);
        webSettings.setSupportMultipleWindows(false);
        webSettings.setSupportZoom(false);
        webSettings.setUseWideViewPort(true);
        webSettings.setMediaPlaybackRequiresUserGesture(bl ^ true);
        this.setHorizontalScrollBarEnabled(false);
        this.setVerticalScrollBarEnabled(false);
        this.setInitialScale(0);
        this.setBackgroundColor(0);
        ViewUtilities.setBackground((View)this, (Drawable)new ColorDrawable(0));
        this.setBackgroundResource(0);
        boolean bl2 = iExperiments.isWebMessageEnabled();
        if (bl2) {
            this.getSdkMetricsSender().sendMetric(WebViewMetricKt.webMessageListenerEnabledMetric());
        } else {
            this.getSdkMetricsSender().sendMetric(WebViewMetricKt.webMessageListenerDisabledMetric());
        }
        boolean bl3 = WebViewFeature.isFeatureSupported((String)"WEB_MESSAGE_LISTENER");
        if (bl3) {
            this.getSdkMetricsSender().sendMetric(WebViewMetricKt.webMessageListenerSupportedMetric());
        } else {
            this.getSdkMetricsSender().sendMetric(WebViewMetricKt.webMessageListenerUnsupportedMetric());
        }
        if (bl2 && bl3) {
            android.webkit.WebView webView = this;
            WebViewCompat.addWebMessageListener((android.webkit.WebView)webView, (String)"handleInvocation", (Set)SetsKt.setOf((Object)"*"), (WebViewCompat.WebMessageListener)new $ExternalSyntheticLambda1(webViewBridgeInterface));
            WebViewCompat.addWebMessageListener((android.webkit.WebView)webView, (String)"handleCallback", (Set)SetsKt.setOf((Object)"*"), (WebViewCompat.WebMessageListener)new $ExternalSyntheticLambda0(webViewBridgeInterface));
            return;
        }
        this.addJavascriptInterface((Object)webViewBridgeInterface, "webviewbridge");
    }

    public /* synthetic */ WebView(Context context, boolean bl, IWebViewBridge iWebViewBridge, IInvocationCallbackInvoker iInvocationCallbackInvoker, IExperiments iExperiments, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean bl2 = (n2 & 2) != 0 ? false : bl;
        if ((n2 & 4) != 0) {
            iWebViewBridge = SharedInstances.INSTANCE.getWebViewBridge();
        }
        IWebViewBridge iWebViewBridge2 = iWebViewBridge;
        if ((n2 & 8) != 0) {
            iInvocationCallbackInvoker = SharedInstances.INSTANCE.getWebViewAppInvocationCallbackInvoker();
        }
        IInvocationCallbackInvoker iInvocationCallbackInvoker2 = iInvocationCallbackInvoker;
        if ((n2 & 16) != 0) {
            iExperiments = new Experiments();
        }
        this(context, bl2, iWebViewBridge2, iInvocationCallbackInvoker2, iExperiments);
    }

    private static final void evaluateJavascript$lambda$1(WebView webView, String string, ValueCallback valueCallback) {
        Intrinsics.checkNotNullParameter((Object)((Object)webView), (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)string, (String)"$script");
        super.evaluateJavascript(string, valueCallback);
    }

    private final SDKMetricsSender getSdkMetricsSender() {
        return (SDKMetricsSender)this.sdkMetricsSender$delegate.getValue();
    }

    private void safedk_webview_WebView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(String string) {
        Logger.d((String)"UnityCoreNetwork|SafeDK: Partial-Network> Lcom/unity3d/services/core/webview/WebView;->safedk_webview_WebView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(Ljava/lang/String;)V");
        Logger.d((String)"SafeDKNetwork", (String)("webviewLoadUrl. url: " + string + ", WebView address : " + this.toString()));
        NetworkBridge.logWebviewLoadURLRequest((String)"com.unity3d.services.core", (android.webkit.WebView)this, (String)string);
        SafeDKWebAppInterface.a((String)"com.unity3d.services.core", (android.webkit.WebView)this, (String)string);
        super.loadUrl(string);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.unity3d.services.core", (android.webkit.WebView)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void evaluateJavascript(String string, ValueCallback<String> valueCallback) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"script");
        Utilities.runOnUiThread((Runnable)new $ExternalSyntheticLambda2(this, string, valueCallback));
    }

    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    public void loadUrl(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"url");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading url: ");
        stringBuilder.append(string);
        DeviceLog.debug(stringBuilder.toString());
        this.safedk_webview_WebView_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(string);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

