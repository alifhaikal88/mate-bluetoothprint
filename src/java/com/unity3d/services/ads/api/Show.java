/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsShowCompletionState
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.api;

import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.operation.show.ShowModule;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;

public class Show {
    @WebViewExposed
    public static void sendShowClickEvent(String string, String string2, WebViewCallback webViewCallback) {
        ShowModule.getInstance().onUnityAdsShowClick(string2);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void sendShowCompleteEvent(String string, String string2, String string3, WebViewCallback webViewCallback) {
        ShowModule.getInstance().onUnityAdsShowComplete(string2, UnityAds.UnityAdsShowCompletionState.valueOf((String)string3));
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void sendShowConsentEvent(String string, String string2, WebViewCallback webViewCallback) {
        ShowModule.getInstance().onUnityAdsShowConsent(string2);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void sendShowFailedEvent(String string, String string2, String string3, String string4, WebViewCallback webViewCallback) {
        ShowModule.getInstance().onUnityAdsShowFailure(string2, UnityAds.UnityAdsShowError.valueOf((String)string3), string4);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void sendShowStartEvent(String string, String string2, WebViewCallback webViewCallback) {
        ShowModule.getInstance().onUnityAdsShowStart(string2);
        webViewCallback.invoke(new Object[0]);
    }
}

