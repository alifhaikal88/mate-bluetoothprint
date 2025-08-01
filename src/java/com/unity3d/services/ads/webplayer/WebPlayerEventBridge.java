/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.webview.WebViewApp
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  java.lang.Enum
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.webplayer;

import com.unity3d.services.ads.webplayer.WebPlayerEvent;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;

public class WebPlayerEventBridge {
    public static void error(String string, String string2, String string3) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            webViewApp.sendEvent((Enum)WebViewEventCategory.WEBPLAYER, (Enum)WebPlayerEvent.ERROR, new Object[]{string2, string3, string});
        }
    }

    public static void sendFrameUpdate(String string, int n, int n2, int n3, int n4, float f) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
            WebPlayerEvent webPlayerEvent = WebPlayerEvent.FRAME_UPDATE;
            Object[] arrobject = new Object[]{string, n, n2, n3, n4, Float.valueOf((float)f)};
            webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)webPlayerEvent, arrobject);
        }
    }

    public static void sendGetFrameResponse(String string, String string2, int n, int n2, int n3, int n4, float f) {
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.WEBPLAYER;
            WebPlayerEvent webPlayerEvent = WebPlayerEvent.GET_FRAME_RESPONSE;
            Object[] arrobject = new Object[]{string, string2, n, n2, n3, n4, Float.valueOf((float)f)};
            webViewApp.sendEvent((Enum)webViewEventCategory, (Enum)webPlayerEvent, arrobject);
        }
    }
}

