/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  java.lang.Object
 *  java.lang.String
 */
package com.splunk.mint;

import android.app.Application;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.splunk.mint.MintJavascript;
import com.splunk.mint.MintWebViewClient;

public class MintWebView
extends WebView {
    private MintJavascript mintJavascript;

    public MintWebView(Application application) {
        super((Context)application);
        this.init(application);
    }

    public MintWebView(Application application, AttributeSet attributeSet) {
        super((Context)application, attributeSet);
        this.init(application);
    }

    public MintWebView(Application application, AttributeSet attributeSet, int n) {
        super((Context)application, attributeSet, n);
        this.init(application);
    }

    private void init(Application application) {
        this.mintJavascript = new MintJavascript(application, this);
        this.getSettings().setJavaScriptEnabled(true);
        this.addJavascriptInterface((Object)this.mintJavascript, "mintBridge");
        this.setWebViewClient((WebViewClient)new MintWebViewClient());
    }
}

