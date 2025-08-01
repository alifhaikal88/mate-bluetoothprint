/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.ConsoleMessage
 *  android.webkit.JsResult
 *  android.webkit.WebChromeClient
 *  android.webkit.WebView
 *  com.applovin.impl.adview.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.y
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.adview;

import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.applovin.impl.adview.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;

class c
extends WebChromeClient {
    private final y a;
    private final b b;

    public c(b b2, o o2) {
        this.a = o2.F();
        this.b = b2;
    }

    public void onConsoleMessage(String string2, int n2, String string3) {
        if (y.a()) {
            y y2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("console.log[");
            stringBuilder.append(n2);
            stringBuilder.append("] :");
            stringBuilder.append(string2);
            y2.d("AdWebView", stringBuilder.toString());
        }
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(consoleMessage.sourceId());
        stringBuilder.append(": ");
        stringBuilder.append(consoleMessage.lineNumber());
        stringBuilder.append(": ");
        stringBuilder.append(consoleMessage.message());
        String string2 = stringBuilder.toString();
        if (y.a()) {
            this.a.b("AdWebView", string2);
        }
        return true;
    }

    public boolean onJsAlert(WebView webView, String string2, String string3, JsResult jsResult) {
        if (y.a()) {
            y y2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Alert attempted: ");
            stringBuilder.append(string3);
            y2.d("AdWebView", stringBuilder.toString());
        }
        return true;
    }

    public boolean onJsBeforeUnload(WebView webView, String string2, String string3, JsResult jsResult) {
        if (y.a()) {
            y y2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("JS onBeforeUnload attempted: ");
            stringBuilder.append(string3);
            y2.d("AdWebView", stringBuilder.toString());
        }
        return true;
    }

    public boolean onJsConfirm(WebView webView, String string2, String string3, JsResult jsResult) {
        if (y.a()) {
            y y2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("JS confirm attempted: ");
            stringBuilder.append(string3);
            y2.d("AdWebView", stringBuilder.toString());
        }
        return true;
    }

    public void onProgressChanged(WebView webView, int n2) {
        b b2;
        if (n2 == 100 && (b2 = this.b) != null) {
            b2.a(webView);
        }
    }
}

