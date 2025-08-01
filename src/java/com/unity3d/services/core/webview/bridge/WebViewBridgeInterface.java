/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.webkit.JavascriptInterface
 *  android.webkit.WebView
 *  androidx.webkit.JavaScriptReplyProxy
 *  androidx.webkit.WebMessageCompat
 *  com.safedk.android.internal.special.SpecialsBridge
 *  com.unity3d.ads.core.extensions.JSONArrayExtensionsKt
 *  com.unity3d.services.core.webview.bridge.IInvocationCallbackInvoker
 *  com.unity3d.services.core.webview.bridge.IWebViewBridge
 *  com.unity3d.services.core.webview.bridge.Invocation
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.unity3d.services.core.webview.bridge;

import android.net.Uri;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.WebMessageCompat;
import com.safedk.android.internal.special.SpecialsBridge;
import com.unity3d.ads.core.extensions.JSONArrayExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.bridge.IInvocationCallbackInvoker;
import com.unity3d.services.core.webview.bridge.IWebViewBridge;
import com.unity3d.services.core.webview.bridge.Invocation;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0007J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0007J.\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J.\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lcom/unity3d/services/core/webview/bridge/WebViewBridgeInterface;", "", "webViewBridge", "Lcom/unity3d/services/core/webview/bridge/IWebViewBridge;", "webViewAppInvocationCallbackInvoker", "Lcom/unity3d/services/core/webview/bridge/IInvocationCallbackInvoker;", "(Lcom/unity3d/services/core/webview/bridge/IWebViewBridge;Lcom/unity3d/services/core/webview/bridge/IInvocationCallbackInvoker;)V", "handleCallback", "", "callbackId", "", "callbackStatus", "rawParameters", "handleInvocation", "data", "onHandleCallback", "view", "Landroid/webkit/WebView;", "message", "Landroidx/webkit/WebMessageCompat;", "sourceOrigin", "Landroid/net/Uri;", "isMainFrame", "", "replyProxy", "Landroidx/webkit/JavaScriptReplyProxy;", "onHandleInvocation", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class WebViewBridgeInterface {
    private final IInvocationCallbackInvoker webViewAppInvocationCallbackInvoker;
    private final IWebViewBridge webViewBridge;

    public WebViewBridgeInterface() {
        this(null, null, 3, null);
    }

    public WebViewBridgeInterface(IWebViewBridge iWebViewBridge, IInvocationCallbackInvoker iInvocationCallbackInvoker) {
        Intrinsics.checkNotNullParameter((Object)iWebViewBridge, (String)"webViewBridge");
        Intrinsics.checkNotNullParameter((Object)iInvocationCallbackInvoker, (String)"webViewAppInvocationCallbackInvoker");
        this.webViewBridge = iWebViewBridge;
        this.webViewAppInvocationCallbackInvoker = iInvocationCallbackInvoker;
    }

    public /* synthetic */ WebViewBridgeInterface(IWebViewBridge iWebViewBridge, IInvocationCallbackInvoker iInvocationCallbackInvoker, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            iWebViewBridge = SharedInstances.INSTANCE.getWebViewBridge();
        }
        if ((n & 2) != 0) {
            iInvocationCallbackInvoker = SharedInstances.INSTANCE.getWebViewAppInvocationCallbackInvoker();
        }
        this(iWebViewBridge, iInvocationCallbackInvoker);
    }

    @JavascriptInterface
    public final void handleCallback(String string, String string2, String string3) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"callbackId");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"callbackStatus");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"rawParameters");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("handleCallback ");
        stringBuilder.append(string);
        stringBuilder.append(' ');
        stringBuilder.append(string2);
        stringBuilder.append(' ');
        stringBuilder.append(string3);
        DeviceLog.debug(stringBuilder.toString());
        JSONArray jSONArray = new JSONArray(string3);
        this.webViewBridge.handleCallback(string, string2, JSONArrayExtensionsKt.toTypedArray((JSONArray)jSONArray));
    }

    @JavascriptInterface
    public final void handleInvocation(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"data");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("handleInvocation ");
        stringBuilder.append(string);
        DeviceLog.debug(stringBuilder.toString());
        JSONArray jSONArray = new JSONArray(string);
        Invocation invocation = new Invocation(this.webViewAppInvocationCallbackInvoker, this.webViewBridge);
        int n = jSONArray.length();
        for (int i = 0; i < n; ++i) {
            Object object = jSONArray.get(i);
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type org.json.JSONArray");
            JSONArray jSONArray2 = (JSONArray)object;
            Object object2 = jSONArray2.get(0);
            Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.String");
            String string2 = (String)object2;
            Object object3 = jSONArray2.get(1);
            Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
            String string3 = (String)object3;
            Object object4 = jSONArray2.get(2);
            Intrinsics.checkNotNull((Object)object4, (String)"null cannot be cast to non-null type org.json.JSONArray");
            JSONArray jSONArray3 = (JSONArray)object4;
            Object object5 = jSONArray2.get(3);
            Intrinsics.checkNotNull((Object)object5, (String)"null cannot be cast to non-null type kotlin.String");
            String string4 = (String)object5;
            invocation.addInvocation(string2, string3, JSONArrayExtensionsKt.toTypedArray((JSONArray)jSONArray3), new WebViewCallback(string4, invocation.getId()));
            invocation.nextInvocation();
        }
        invocation.sendInvocationCallback();
    }

    public final void onHandleCallback(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean bl, JavaScriptReplyProxy javaScriptReplyProxy) {
        Intrinsics.checkNotNullParameter((Object)webView, (String)"view");
        Intrinsics.checkNotNullParameter((Object)webMessageCompat, (String)"message");
        Intrinsics.checkNotNullParameter((Object)uri, (String)"sourceOrigin");
        Intrinsics.checkNotNullParameter((Object)javaScriptReplyProxy, (String)"replyProxy");
        String string = webMessageCompat.getData();
        if (bl) {
            CharSequence charSequence = string;
            boolean bl2 = charSequence == null || StringsKt.isBlank((CharSequence)charSequence);
            if (bl2) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            String string2 = jSONObject.getString("id");
            String string3 = jSONObject.getString("status");
            String string4 = jSONObject.getString("parameters");
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"callbackId");
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"callbackStatus");
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"rawParameters");
            this.handleCallback(string2, string3, string4);
        }
    }

    public final void onHandleInvocation(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean bl, JavaScriptReplyProxy javaScriptReplyProxy) {
        Intrinsics.checkNotNullParameter((Object)webView, (String)"view");
        Intrinsics.checkNotNullParameter((Object)webMessageCompat, (String)"message");
        Intrinsics.checkNotNullParameter((Object)uri, (String)"sourceOrigin");
        Intrinsics.checkNotNullParameter((Object)javaScriptReplyProxy, (String)"replyProxy");
        String string = webMessageCompat.getData();
        if (bl) {
            CharSequence charSequence = string;
            boolean bl2 = charSequence == null || StringsKt.isBlank((CharSequence)charSequence);
            if (bl2) {
                return;
            }
            SpecialsBridge.webViewBridgeInterfaceHandleInvocation((WebViewBridgeInterface)this, (String)string);
        }
    }
}

