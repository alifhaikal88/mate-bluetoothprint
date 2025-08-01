/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.banners.BannerErrorCode
 *  com.unity3d.services.banners.BannerErrorInfo
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  com.unity3d.services.core.webview.bridge.WebViewExposed
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.banners.api;

import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerViewCache;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;

public class BannerListener {
    @WebViewExposed
    public static void sendClickEvent(String string, WebViewCallback webViewCallback) {
        BannerViewCache.getInstance().triggerBannerClickEvent(string);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void sendErrorEvent(String string, Integer n, String string2, WebViewCallback webViewCallback) {
        BannerErrorInfo bannerErrorInfo = new BannerErrorInfo(string2, BannerErrorCode.values()[n]);
        BannerViewCache.getInstance().triggerBannerErrorEvent(string, bannerErrorInfo);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void sendLeaveApplicationEvent(String string, WebViewCallback webViewCallback) {
        BannerViewCache.getInstance().triggerBannerLeftApplicationEvent(string);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void sendLoadEvent(String string, WebViewCallback webViewCallback) {
        BannerViewCache.getInstance().triggerBannerLoadEvent(string);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void sendShowEvent(String string, WebViewCallback webViewCallback) {
        BannerViewCache.getInstance().triggerBannerShowEvent(string);
        webViewCallback.invoke(new Object[0]);
    }
}

