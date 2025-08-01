/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.webkit.JavascriptInterface
 *  android.webkit.ValueCallback
 *  android.webkit.WebView
 *  java.lang.AssertionError
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.a;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.sdk.component.a.a;
import com.bytedance.sdk.component.a.i;
import com.bytedance.sdk.component.a.j;
import com.bytedance.sdk.component.a.q;

public class z
extends a {
    static final /* synthetic */ boolean j = true;
    protected String h;
    protected WebView i;

    private void a(String string2, final String string3) {
        if (this.f) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence)string3)) {
            return;
        }
        Runnable runnable = new Runnable(){

            public void run() {
                if (z.this.f) {
                    return;
                }
                try {
                    if (Build.VERSION.SDK_INT >= 19) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Invoking Jsb using evaluateJavascript: ");
                        stringBuilder.append(string3);
                        i.a(stringBuilder.toString());
                        z.this.i.evaluateJavascript(string3, null);
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invoking Jsb using loadUrl: ");
                    stringBuilder.append(string3);
                    i.a(stringBuilder.toString());
                    z.this.i.loadUrl(string3);
                    return;
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                    return;
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received call on sub-thread, posting to main thread: ");
            stringBuilder.append(string3);
            i.a(stringBuilder.toString());
            this.d.post(runnable);
            return;
        }
        runnable.run();
    }

    @Override
    protected Context a(j j2) {
        if (j2.e != null) {
            return j2.e;
        }
        if (j2.a != null) {
            return j2.a.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override
    protected String a() {
        return this.i.getUrl();
    }

    @Override
    protected void a(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("javascript:");
        stringBuilder.append(this.h);
        stringBuilder.append("._handleMessageFromToutiao(");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        this.a(string2, stringBuilder.toString());
    }

    @Override
    protected void a(String string2, q q2) {
        if (q2 != null && !TextUtils.isEmpty((CharSequence)q2.h)) {
            String string3 = q2.h;
            String string4 = Base64.encodeToString((byte[])string3.getBytes(), (int)2);
            this.a(string2, String.format((String)"javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", (Object[])new Object[]{Base64.encodeToString((byte[])String.format((String)"iframe[src=\"%s\"", (Object[])new Object[]{string3}).getBytes(), (int)2), string2, string4}));
            return;
        }
        super.a(string2, q2);
    }

    @Override
    protected void b() {
        super.b();
        this.d();
    }

    @Override
    protected void b(j j2) {
        this.i = j2.a;
        this.h = j2.c;
        if (Build.VERSION.SDK_INT >= 17 && !j2.n) {
            this.c();
        }
    }

    protected void c() {
        if (!j && this.i == null) {
            throw new AssertionError();
        }
        this.i.addJavascriptInterface((Object)this, this.h);
    }

    protected void d() {
        this.i.removeJavascriptInterface(this.h);
    }

    @JavascriptInterface
    @Override
    public void invokeMethod(String string2) {
        super.invokeMethod(string2);
    }

}

