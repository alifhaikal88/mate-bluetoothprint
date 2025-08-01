/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
 */
package com.iab.omid.library.bytedance2.publisher;

import android.webkit.WebSettings;
import android.webkit.WebView;
import com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher;

public class a
extends AdSessionStatePublisher {
    public a(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        this.a(webView);
    }
}

