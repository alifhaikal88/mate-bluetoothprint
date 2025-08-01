/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Paint
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.l;

import android.graphics.Paint;
import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.l.f;

public class h {
    private static void a(WebSettings webSettings) {
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                webSettings.setMediaPlaybackRequiresUserGesture(false);
                return;
            }
        }
        catch (Throwable throwable) {
            f.a("WebViewSettings", "allowMediaPlayWithoutUserGesture error", throwable);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(WebView webView) {
        h.b(webView);
        WebSettings webSettings = webView.getSettings();
        h.a(webSettings);
        if (webSettings == null) {
            return;
        }
        boolean bl = true;
        try {
            webSettings.setJavaScriptEnabled(bl);
        }
        catch (Throwable throwable) {
            f.a("WebViewSettings", "setJavaScriptEnabled error", throwable);
        }
        try {
            webSettings.setSupportZoom(false);
        }
        catch (Throwable throwable) {
            f.a("WebViewSettings", "setSupportZoom error", throwable);
        }
        webSettings.setLoadWithOverviewMode(bl);
        webSettings.setUseWideViewPort(bl);
        webSettings.setDomStorageEnabled(bl);
        webSettings.setAllowFileAccess(false);
        webSettings.setBlockNetworkImage(false);
        webSettings.setDisplayZoomControls(false);
        if (Build.VERSION.SDK_INT >= 16) {
            webSettings.setAllowFileAccessFromFileURLs(false);
            webSettings.setAllowUniversalAccessFromFileURLs(false);
        }
        webSettings.setSavePassword(false);
        if (Build.VERSION.SDK_INT < 28) {
            bl = false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 11 && !bl) {
                webView.setLayerType(0, null);
            } else if (Build.VERSION.SDK_INT >= 16 && bl) {
                webView.setLayerType(2, null);
            }
        }
        catch (Throwable throwable) {
            f.a("WebViewSettings", "setLayerType error", throwable);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            webView.getSettings().setMixedContentMode(0);
        }
    }

    private static void b(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
            return;
        }
        catch (Throwable throwable) {
            f.a("WebViewSettings", "removeJavascriptInterfacesSafe error", throwable);
            return;
        }
    }
}

