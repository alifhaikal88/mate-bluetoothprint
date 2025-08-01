/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.webkit.WebView
 *  androidx.webkit.JavaScriptReplyProxy
 *  androidx.webkit.WebMessageCompat
 *  androidx.webkit.WebViewCompat
 *  androidx.webkit.WebViewCompat$WebMessageListener
 *  java.lang.Object
 */
package com.unity3d.services.core.webview;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import com.unity3d.services.core.webview.bridge.WebViewBridgeInterface;

public final class WebView$$ExternalSyntheticLambda1
implements WebViewCompat.WebMessageListener {
    public final /* synthetic */ WebViewBridgeInterface f$0;

    public /* synthetic */ WebView$$ExternalSyntheticLambda1(WebViewBridgeInterface webViewBridgeInterface) {
        this.f$0 = webViewBridgeInterface;
    }

    public final void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean bl, JavaScriptReplyProxy javaScriptReplyProxy) {
        this.f$0.onHandleInvocation(webView, webMessageCompat, uri, bl, javaScriptReplyProxy);
    }
}

