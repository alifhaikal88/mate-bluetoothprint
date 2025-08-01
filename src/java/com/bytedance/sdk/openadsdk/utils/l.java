/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.x;

public class l {
    public static String a(WebView webView, int n2) {
        if (webView == null) {
            return "";
        }
        String string = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder(string);
        stringBuilder.append(" open_news");
        stringBuilder.append(" open_news_u_s/");
        stringBuilder.append(n2);
        return stringBuilder.toString();
    }

    public static void a(Uri uri, x x2) {
        if (x2 != null && x2.a(uri)) {
            try {
                x2.b(uri);
                return;
            }
            catch (Exception exception) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("TTAndroidObj handleUri exception: ");
                stringBuilder.append((Object)exception);
                com.bytedance.sdk.component.utils.l.d("WebView", stringBuilder.toString());
            }
        }
    }
}

