/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.topics.TopicsStatus
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.api;

import com.unity3d.services.ads.topics.TopicsService;
import com.unity3d.services.ads.topics.TopicsStatus;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;

public class Topics {
    private static final TopicsService topicsService = (TopicsService)Utilities.getService(TopicsService.class);

    @WebViewExposed
    public static void checkAvailability(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{topicsService.checkAvailability()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getTopics(String string, Boolean bl, WebViewCallback webViewCallback) {
        topicsService.getTopics(string, bl);
        webViewCallback.invoke(new Object[0]);
    }
}

