/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Paint
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 */
package com.bytedance.sdk.openadsdk.core.widget.a;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.l;
import java.lang.ref.WeakReference;

public class c {
    private final WeakReference<Context> a;
    private boolean b = true;
    private final boolean c = true;
    private final boolean d = true;
    private final boolean e = false;
    private final boolean f = true;
    private boolean g = true;

    private c(Context context) {
        this.a = new WeakReference((Object)context);
    }

    public static c a(Context context) {
        return new c(context);
    }

    private void a(WebSettings webSettings) {
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                webSettings.setMediaPlaybackRequiresUserGesture(false);
                return;
            }
        }
        catch (Throwable throwable) {
            l.d(throwable.toString());
        }
    }

    public static void b(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
            return;
        }
        catch (Throwable throwable) {
            l.d(throwable.toString());
            return;
        }
    }

    public c a(boolean bl) {
        this.g = bl;
        return this;
    }

    public void a(WebView webView) {
        if (webView != null) {
            if (this.a.get() == null) {
                return;
            }
            c.b(webView);
            WebSettings webSettings = webView.getSettings();
            this.a(webSettings);
            if (webSettings == null) {
                return;
            }
            try {
                webSettings.setJavaScriptEnabled(true);
            }
            catch (Exception exception) {
                l.e("SSWebSettings", exception.getMessage());
            }
            try {
                if (this.b) {
                    webSettings.setSupportZoom(true);
                    webSettings.setBuiltInZoomControls(true);
                } else {
                    webSettings.setSupportZoom(false);
                }
            }
            catch (Throwable throwable) {
                l.e("SSWebSettings", throwable.getMessage());
            }
            webSettings.setLoadWithOverviewMode(true);
            webSettings.setUseWideViewPort(true);
            webSettings.setDomStorageEnabled(true);
            webSettings.setAllowFileAccess(false);
            webSettings.setBlockNetworkImage(false);
            webSettings.setSavePassword(false);
            try {
                if (this.g) {
                    webView.setLayerType(2, null);
                    return;
                }
                webView.setLayerType(0, null);
                return;
            }
            catch (Throwable throwable) {
                l.e("SSWebSettings", throwable.getMessage());
            }
        }
    }

    public c b(boolean bl) {
        this.b = bl;
        return this;
    }
}

