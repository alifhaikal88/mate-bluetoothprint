/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.JavascriptInterface
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.webplayer;

import android.webkit.JavascriptInterface;
import com.unity3d.services.ads.webplayer.WebPlayerEvent;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;

public class WebPlayerBridgeInterface {
    private final String viewId;

    public WebPlayerBridgeInterface(String string) {
        this.viewId = string;
    }

    @JavascriptInterface
    public void handleEvent(String string) {
        if (WebViewApp.getCurrentApp() != null) {
            WebViewApp webViewApp = WebViewApp.getCurrentApp();
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
            WebPlayerEvent webPlayerEvent = WebPlayerEvent.WEBPLAYER_EVENT;
            Object[] arrobject = new Object[]{string, this.viewId};
            webViewApp.sendEvent(webViewEventCategory, webPlayerEvent, arrobject);
        }
    }
}

