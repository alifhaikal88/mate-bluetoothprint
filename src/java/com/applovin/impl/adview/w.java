/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.MotionEvent
 *  android.webkit.WebChromeClient
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.lang.String
 */
package com.applovin.impl.adview;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.impl.adview.i;
import com.applovin.impl.adview.x;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;

public class w
extends i {
    public w(x x2, Context context) {
        super(context);
        this.setBackgroundColor(0);
        WebSettings webSettings = this.getSettings();
        webSettings.setSupportMultipleWindows(false);
        webSettings.setJavaScriptEnabled(true);
        this.setWebViewClient((WebViewClient)x2);
        this.setWebChromeClient(new WebChromeClient());
        this.setVerticalScrollBarEnabled(false);
        this.setHorizontalScrollBarEnabled(false);
        this.setScrollBarStyle(33554432);
    }

    public void a(String string2) {
        AppLovinNetworkBridge.webviewLoadDataWithBaseURL((WebView)this, (String)"/", (String)string2, (String)"text/html", null, (String)"");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.applovin", (WebView)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

