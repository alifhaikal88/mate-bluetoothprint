/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.webkit.ConsoleMessage
 *  android.webkit.ConsoleMessage$MessageLevel
 *  android.webkit.JsPromptResult
 *  android.webkit.WebChromeClient
 *  android.webkit.WebView
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  java.lang.CharSequence
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.c;
import com.mbridge.msdk.mbsignalcommon.windvane.d;

public final class k
extends WebChromeClient {
    WindVaneWebView a;
    private d b;

    public k(WindVaneWebView windVaneWebView) {
        this.a = windVaneWebView;
    }

    public final void a(d d2) {
        this.b = d2;
    }

    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.LOG) {
            return super.onConsoleMessage(consoleMessage);
        }
        c c2 = this.a.getSignalCommunication();
        if (c2 != null && consoleMessage != null) {
            String string = consoleMessage.message();
            if (!TextUtils.isEmpty((CharSequence)string) && string.startsWith("mv://")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onConsoleMessage: message.length() = ");
                stringBuilder.append(string.length());
                stringBuilder.append(" ");
                stringBuilder.append(string);
                aa.a((String)"H5_ENTRY", (String)stringBuilder.toString());
                if (string.contains((CharSequence)"wv_hybrid:") && c2.a("wv_hybrid:")) {
                    String string2 = string.substring(0, 1 + string.lastIndexOf(" "));
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("message = ");
                    stringBuilder2.append(string2);
                    aa.a((String)"H5_ENTRY", (String)stringBuilder2.toString());
                    c2.b(string2);
                    return true;
                }
            } else {
                return false;
            }
        }
        return super.onConsoleMessage(consoleMessage);
    }

    public final boolean onJsPrompt(WebView webView, String string, String string2, String string3, JsPromptResult jsPromptResult) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("");
        aa.d((String)"H5_ENTRY", (String)stringBuilder.toString());
        c c2 = this.a.getSignalCommunication();
        if (c2 != null && string3 != null && c2.a(string3)) {
            c2.b(string2);
            jsPromptResult.confirm("");
            return true;
        }
        return false;
    }

    public final void onProgressChanged(WebView webView, int n2) {
        super.onProgressChanged(webView, n2);
        d d2 = this.b;
        if (d2 != null) {
            d2.b(webView, n2);
        }
    }
}

