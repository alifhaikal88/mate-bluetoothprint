/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.webkit.WebView
 *  com.safedk.android.internal.partials.UnityAdsNetworkBridge
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.unity3d.services.ads.api;

import android.os.Build;
import android.webkit.WebView;
import com.safedk.android.internal.partials.UnityAdsNetworkBridge;
import com.unity3d.services.ads.webplayer.WebPlayerError;
import com.unity3d.services.ads.webplayer.WebPlayerEventBridge;
import com.unity3d.services.ads.webplayer.WebPlayerSettingsCache;
import com.unity3d.services.ads.webplayer.WebPlayerView;
import com.unity3d.services.ads.webplayer.WebPlayerViewCache;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class WebPlayer {
    @WebViewExposed
    public static void clearSettings(String string2, WebViewCallback webViewCallback) {
        WebPlayerSettingsCache webPlayerSettingsCache = WebPlayerSettingsCache.getInstance();
        webPlayerSettingsCache.removeWebSettings(string2);
        webPlayerSettingsCache.removeWebPlayerSettings(string2);
        webPlayerSettingsCache.removeWebPlayerEventSettings(string2);
        WebPlayerView webPlayerView = WebPlayerViewCache.getInstance().getWebPlayer(string2);
        if (webPlayerView != null) {
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    WebPlayerView.this.setSettings(new JSONObject(), new JSONObject());
                    WebPlayerView.this.setEventSettings(new JSONObject());
                }
            });
            webViewCallback.invoke(new Object[0]);
            return;
        }
        webViewCallback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void getErroredSettings(String string2, WebViewCallback webViewCallback) {
        WebPlayerView webPlayerView = WebPlayerViewCache.getInstance().getWebPlayer(string2);
        if (webPlayerView != null) {
            Map<String, String> map = webPlayerView.getErroredSettings();
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String)entry.getKey(), entry.getValue());
                }
            }
            catch (Exception exception) {
                DeviceLog.exception("Error forming JSON object", exception);
            }
            webViewCallback.invoke(new Object[]{jSONObject});
            webViewCallback.invoke(new Object[0]);
            return;
        }
        webViewCallback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void getFrame(final String string2, final String string3, WebViewCallback webViewCallback) {
        webViewCallback.invoke(new Object[0]);
        WebPlayerView webPlayerView = WebPlayerViewCache.getInstance().getWebPlayer(string3);
        if (webPlayerView != null) {
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    int[] arrn = new int[2];
                    WebPlayerView.this.getLocationOnScreen(arrn);
                    int n2 = arrn[0];
                    int n3 = arrn[1];
                    int n4 = WebPlayerView.this.getWidth();
                    int n5 = WebPlayerView.this.getHeight();
                    float f2 = Build.VERSION.SDK_INT >= 11 ? WebPlayerView.this.getAlpha() : 1.0f;
                    WebPlayerEventBridge.sendGetFrameResponse(string2, string3, n2, n3, n4, n5, f2);
                }
            });
        }
    }

    @WebViewExposed
    public static void sendEvent(JSONArray jSONArray, String string2, WebViewCallback webViewCallback) {
        WebPlayerView webPlayerView = WebPlayerViewCache.getInstance().getWebPlayer(string2);
        if (webPlayerView != null) {
            webPlayerView.sendEvent(jSONArray);
            webViewCallback.invoke(new Object[0]);
            return;
        }
        webViewCallback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void setData(final String string2, final String string3, final String string4, String string5, WebViewCallback webViewCallback) {
        WebPlayerView webPlayerView = WebPlayerViewCache.getInstance().getWebPlayer(string5);
        if (webPlayerView != null) {
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    UnityAdsNetworkBridge.webviewLoadData((WebView)WebPlayerView.this, (String)string2, (String)string3, (String)string4);
                }
            });
            webViewCallback.invoke(new Object[0]);
            return;
        }
        webViewCallback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void setDataWithUrl(final String string2, final String string3, final String string4, final String string5, String string6, WebViewCallback webViewCallback) {
        WebPlayerView webPlayerView = WebPlayerViewCache.getInstance().getWebPlayer(string6);
        if (webPlayerView != null) {
            Runnable runnable = new Runnable(){

                public void run() {
                    UnityAdsNetworkBridge.webviewLoadDataWithBaseURL((WebView)WebPlayerView.this, (String)string2, (String)string3, (String)string4, (String)string5, null);
                }
            };
            Utilities.runOnUiThread(runnable);
            webViewCallback.invoke(new Object[0]);
            return;
        }
        webViewCallback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void setEventSettings(final JSONObject jSONObject, String string2, WebViewCallback webViewCallback) {
        WebPlayerSettingsCache.getInstance().addWebPlayerEventSettings(string2, jSONObject);
        WebPlayerView webPlayerView = WebPlayerViewCache.getInstance().getWebPlayer(string2);
        if (webPlayerView != null) {
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    WebPlayerView.this.setEventSettings(jSONObject);
                }
            });
            webViewCallback.invoke(new Object[0]);
            return;
        }
        webViewCallback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void setSettings(final JSONObject jSONObject, final JSONObject jSONObject2, String string2, WebViewCallback webViewCallback) {
        WebPlayerSettingsCache.getInstance().addWebSettings(string2, jSONObject);
        WebPlayerSettingsCache.getInstance().addWebPlayerSettings(string2, jSONObject2);
        WebPlayerView webPlayerView = WebPlayerViewCache.getInstance().getWebPlayer(string2);
        if (webPlayerView != null) {
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    WebPlayerView.this.setSettings(jSONObject, jSONObject2);
                }
            });
            webViewCallback.invoke(new Object[0]);
            return;
        }
        webViewCallback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void setUrl(final String string2, String string3, WebViewCallback webViewCallback) {
        WebPlayerView webPlayerView = WebPlayerViewCache.getInstance().getWebPlayer(string3);
        if (webPlayerView != null) {
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    UnityAdsNetworkBridge.webviewLoadUrl((WebView)WebPlayerView.this, (String)string2);
                }
            });
            webViewCallback.invoke(new Object[0]);
            return;
        }
        webViewCallback.error(WebPlayerError.WEBPLAYER_NULL, new Object[0]);
    }

}

