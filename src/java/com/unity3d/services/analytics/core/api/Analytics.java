/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.analytics.interfaces.AnalyticsError
 *  com.unity3d.services.analytics.interfaces.IAnalytics
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  com.unity3d.services.core.webview.bridge.WebViewExposed
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.unity3d.services.analytics.core.api;

import com.unity3d.services.analytics.interfaces.AnalyticsError;
import com.unity3d.services.analytics.interfaces.IAnalytics;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;

public class Analytics {
    public static IAnalytics analyticsInterface;

    @WebViewExposed
    public static void addExtras(String string, WebViewCallback webViewCallback) {
        if (analyticsInterface != null) {
            Utilities.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    Analytics.analyticsInterface.onAddExtras(String.this);
                }
            });
            webViewCallback.invoke(new Object[0]);
            return;
        }
        webViewCallback.error((Enum)AnalyticsError.API_NOT_FOUND, new Object[]{string});
    }

    public static void setAnalyticsInterface(IAnalytics iAnalytics) {
        analyticsInterface = iAnalytics;
    }

}

