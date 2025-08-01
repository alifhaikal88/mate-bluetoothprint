/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.broadcast.BroadcastError
 *  com.unity3d.services.core.broadcast.BroadcastMonitor
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  com.unity3d.services.core.webview.bridge.WebViewExposed
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONArray
 *  org.json.JSONException
 */
package com.unity3d.services.core.api;

import com.unity3d.services.core.broadcast.BroadcastError;
import com.unity3d.services.core.broadcast.BroadcastMonitor;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import org.json.JSONArray;
import org.json.JSONException;

public class Broadcast {
    @WebViewExposed
    public static void addBroadcastListener(String string, String string2, JSONArray jSONArray, WebViewCallback webViewCallback) {
        block5 : {
            if (jSONArray.length() <= 0) break block5;
            String[] arrstring = new String[jSONArray.length()];
            int n = 0;
            do {
                if (n >= jSONArray.length()) break;
                arrstring[n] = jSONArray.getString(n);
                ++n;
            } while (true);
            try {
                BroadcastMonitor.getInstance().addBroadcastListener(string, string2, arrstring);
            }
            catch (JSONException jSONException) {
                webViewCallback.error((Enum)BroadcastError.JSON_ERROR, new Object[0]);
                return;
            }
        }
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void addBroadcastListener(String string, JSONArray jSONArray, WebViewCallback webViewCallback) {
        Broadcast.addBroadcastListener(string, null, jSONArray, webViewCallback);
    }

    @WebViewExposed
    public static void removeAllBroadcastListeners(WebViewCallback webViewCallback) {
        BroadcastMonitor.getInstance().removeAllBroadcastListeners();
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void removeBroadcastListener(String string, WebViewCallback webViewCallback) {
        BroadcastMonitor.getInstance().removeBroadcastListener(string);
        webViewCallback.invoke(new Object[0]);
    }
}

