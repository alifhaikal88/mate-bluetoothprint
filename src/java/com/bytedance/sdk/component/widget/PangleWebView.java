/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.webkit.ValueCallback
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.component.widget.SSWebView$a
 *  java.lang.Exception
 *  java.lang.IncompatibleClassChangeError
 *  java.lang.NoClassDefFoundError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashSet
 *  java.util.Map
 */
package com.bytedance.sdk.component.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.widget.SSWebView;
import java.util.HashSet;
import java.util.Map;

public class PangleWebView
extends WebView {
    public long a = System.currentTimeMillis();
    private final HashSet<String> b = new HashSet();
    private boolean c;
    private boolean d;
    private boolean e;

    public PangleWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a();
    }

    public PangleWebView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.a();
    }

    private void a() {
        l.b("TTAD.PangleWebView", "init: ");
        WebSettings webSettings = this.getSettings();
        webSettings.setSupportZoom(false);
        webSettings.setDisplayZoomControls(false);
        webSettings.setBuiltInZoomControls(false);
        webSettings.setSupportMultipleWindows(false);
        webSettings.setAllowFileAccess(false);
        webSettings.setSavePassword(false);
        this.setWebViewClient((WebViewClient)new SSWebView.a());
    }

    private void b() {
        if (this.c) {
            return;
        }
        ViewParent viewParent = this.getParent();
        if (viewParent instanceof ViewGroup) {
            ((ViewGroup)viewParent).removeView((View)this);
        }
        this.setOnClickListener(null);
        this.setOnTouchListener(null);
        for (String string : this.b) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("destroy: auto remove js obj ");
            stringBuilder.append(string);
            l.b("TTAD.PangleWebView", stringBuilder.toString());
            super.removeJavascriptInterface(string);
        }
    }

    public void addJavascriptInterface(Object object, String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("addJavascriptInterface: ");
        stringBuilder.append(string);
        stringBuilder.append(", ");
        stringBuilder.append((Object)this);
        l.b("TTAD.PangleWebView", stringBuilder.toString());
        if (!this.c && !this.e) {
            super.addJavascriptInterface(object, string);
            this.b.add((Object)string);
            return;
        }
        l.e("TTAD.PangleWebView", "addJavascriptInterface: has destroyed or has recycler");
    }

    public void clearCache(boolean bl) {
        if (!this.c && !this.e) {
            super.clearCache(bl);
            return;
        }
        l.e("TTAD.PangleWebView", "clearCache: has destroyed or recycler");
    }

    public void destroy() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("destroy() called, ");
        stringBuilder.append((Object)this);
        l.b("TTAD.PangleWebView", stringBuilder.toString());
        if (this.c) {
            return;
        }
        this.c = true;
        this.b();
        super.destroy();
    }

    public void evaluateJavascript(String string, ValueCallback<String> valueCallback) {
        if (!this.c && !this.e) {
            super.evaluateJavascript(string, valueCallback);
            return;
        }
        if (valueCallback != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("evaluateJavascript: has destroyed or recycler, ");
            stringBuilder.append(string);
            l.e("TTAD.PangleWebView", stringBuilder.toString());
            valueCallback.onReceiveValue((Object)"");
        }
    }

    public void goBack() {
        if (!this.c && !this.e) {
            super.goBack();
            return;
        }
        l.e("TTAD.PangleWebView", "goBack: has destroyed or recycler");
    }

    public void goBackOrForward(int n2) {
        if (!this.c && !this.e) {
            super.goBackOrForward(n2);
            return;
        }
        l.e("TTAD.PangleWebView", "goBackOrForward: has destroyed or recycler");
    }

    public void goForward() {
        if (!this.c && !this.e) {
            super.goForward();
            return;
        }
        l.e("TTAD.PangleWebView", "goForward: has destroyed or recycler");
    }

    public void loadDataWithBaseURL(String string, String string2, String string3, String string4, String string5) {
        if (!this.c && !this.e) {
            super.loadDataWithBaseURL(string, string2, string3, string4, string5);
            return;
        }
        l.e("TTAD.PangleWebView", "loadDataWithBaseURL: has destroyed or recycler");
    }

    public void loadUrl(String string) {
        if (!this.c && !this.e) {
            void var2_5;
            try {
                super.loadUrl(string);
                return;
            }
            catch (Exception exception) {
            }
            catch (IncompatibleClassChangeError incompatibleClassChangeError) {
            }
            catch (NoClassDefFoundError noClassDefFoundError) {
                // empty catch block
            }
            l.c("TTAD.PangleWebView", "loadUrl: ", (Throwable)var2_5);
            return;
        }
        l.e("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
    }

    public void loadUrl(String string, Map<String, String> map) {
        if (!this.c && !this.e) {
            void var3_6;
            try {
                super.loadUrl(string, map);
                return;
            }
            catch (Exception exception) {
            }
            catch (IncompatibleClassChangeError incompatibleClassChangeError) {
            }
            catch (NoClassDefFoundError noClassDefFoundError) {
                // empty catch block
            }
            l.c("TTAD.PangleWebView", "loadUrl: ", (Throwable)var3_6);
            return;
        }
        l.e("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onAttachedToWindow: ");
        stringBuilder.append((Object)this);
        l.b("TTAD.PangleWebView", stringBuilder.toString());
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onDetachedFromWindow: ");
        stringBuilder.append((Object)this);
        l.b("TTAD.PangleWebView", stringBuilder.toString());
        if (this.d) {
            this.destroy();
        }
    }

    protected void onDraw(Canvas canvas) {
        if (!this.c && !this.e) {
            super.onDraw(canvas);
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!this.c && !this.e) {
            super.onMeasure(n2, n3);
            return;
        }
        this.setMeasuredDimension(0, 0);
    }

    public void onPause() {
        if (!this.c && !this.e) {
            try {
                super.onPause();
                return;
            }
            catch (Exception exception) {
                l.c("TTAD.PangleWebView", "onPause: ", exception);
                return;
            }
        }
        l.e("TTAD.PangleWebView", "onPause: has destroyed or recycler");
    }

    public void onResume() {
        if (!this.c && !this.e) {
            try {
                super.onResume();
                return;
            }
            catch (Exception exception) {
                l.c("TTAD.PangleWebView", "onResume: ", exception);
                return;
            }
        }
        l.e("TTAD.PangleWebView", "onResume: has destroyed or recycler");
    }

    public void pauseTimers() {
        l.b("TTAD.PangleWebView", "pauseTimers: ");
        if (!this.c && !this.e) {
            super.pauseTimers();
        }
    }

    public void reload() {
        if (!this.c && !this.e) {
            super.reload();
            return;
        }
        l.e("TTAD.PangleWebView", "reload: has destroyed or recycler");
    }

    public void removeJavascriptInterface(String string) {
        if (!this.c && !this.e) {
            super.removeJavascriptInterface(string);
            this.b.remove((Object)string);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("removeJavascriptInterface: has destroyed or recycler, name=");
        stringBuilder.append(string);
        l.b("TTAD.PangleWebView", stringBuilder.toString());
    }

    public void resumeTimers() {
        l.b("TTAD.PangleWebView", "resumeTimers: ");
        if (!this.c && !this.e) {
            super.resumeTimers();
        }
    }

    public void setDestroyOnDetached(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setDestroyOnDetached() called with: destroyOnDetached = [");
        stringBuilder.append(bl);
        stringBuilder.append("]");
        l.b("TTAD.PangleWebView", stringBuilder.toString());
        this.d = bl;
    }

    public void setRecycler(boolean bl) {
        this.e = bl;
    }

    public void stopLoading() {
        if (!this.c && !this.e) {
            try {
                super.stopLoading();
                return;
            }
            catch (Exception exception) {
                l.c("TTAD.PangleWebView", "stopLoading: ", exception);
                return;
            }
        }
        l.e("TTAD.PangleWebView", "stopLoading: has destroyed or recycler");
    }
}

