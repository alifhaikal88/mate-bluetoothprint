/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.webkit.WebView
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk.utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;

public class z {
    public static void a(WebView webView) {
        if (webView == null) {
            return;
        }
        ViewParent viewParent = webView.getParent();
        if (viewParent instanceof ViewGroup) {
            ((ViewGroup)viewParent).removeView((View)webView);
        }
        webView.removeAllViews();
        AppLovinNetworkBridge.webviewLoadUrl((WebView)webView, (String)"about:blank");
        webView.onPause();
        webView.destroyDrawingCache();
        webView.destroy();
    }
}

