/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.MotionEvent
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.unity3d.services.core.configuration.IExperiments
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  java.lang.String
 */
package com.unity3d.services.core.webview;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.bridge.IInvocationCallbackInvoker;
import com.unity3d.services.core.webview.bridge.IWebViewBridge;
import com.unity3d.services.core.webview.bridge.SharedInstances;

public class WebViewWithCache
extends WebView {
    public WebViewWithCache(Context context, boolean bl, IExperiments iExperiments) {
        this(context, bl, SharedInstances.INSTANCE.getWebViewBridge(), SharedInstances.INSTANCE.getWebViewAppInvocationCallbackInvoker(), iExperiments);
    }

    public WebViewWithCache(Context context, boolean bl, IWebViewBridge iWebViewBridge, IInvocationCallbackInvoker iInvocationCallbackInvoker, IExperiments iExperiments) {
        super(context, bl, iWebViewBridge, iInvocationCallbackInvoker, iExperiments);
        WebSettings webSettings = this.getSettings();
        webSettings.setCacheMode(-1);
        webSettings.setDomStorageEnabled(true);
        if (bl) {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.unity3d.services.core", (android.webkit.WebView)this, (MotionEvent)motionEvent);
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

