/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.webview;

public final class WebViewEventCategory
extends Enum<WebViewEventCategory> {
    private static final /* synthetic */ WebViewEventCategory[] $VALUES;
    public static final /* enum */ WebViewEventCategory ADUNIT;
    public static final /* enum */ WebViewEventCategory ANALYTICS;
    public static final /* enum */ WebViewEventCategory BANNER;
    public static final /* enum */ WebViewEventCategory BROADCAST;
    public static final /* enum */ WebViewEventCategory CACHE;
    public static final /* enum */ WebViewEventCategory CONNECTIVITY;
    public static final /* enum */ WebViewEventCategory DEVICEINFO;
    public static final /* enum */ WebViewEventCategory GMA;
    public static final /* enum */ WebViewEventCategory INIT_GMA;
    public static final /* enum */ WebViewEventCategory LIFECYCLE;
    public static final /* enum */ WebViewEventCategory LOAD_API;
    public static final /* enum */ WebViewEventCategory MEASUREMENTS;
    public static final /* enum */ WebViewEventCategory PERMISSIONS;
    public static final /* enum */ WebViewEventCategory PURCHASING;
    public static final /* enum */ WebViewEventCategory REQUEST;
    public static final /* enum */ WebViewEventCategory RESOLVE;
    public static final /* enum */ WebViewEventCategory STORAGE;
    public static final /* enum */ WebViewEventCategory STORE;
    public static final /* enum */ WebViewEventCategory TOKEN;
    public static final /* enum */ WebViewEventCategory TOPICS;
    public static final /* enum */ WebViewEventCategory VIDEOPLAYER;
    public static final /* enum */ WebViewEventCategory WEBPLAYER;

    static {
        WebViewEventCategory webViewEventCategory;
        WebViewEventCategory webViewEventCategory2;
        WebViewEventCategory webViewEventCategory3;
        WebViewEventCategory webViewEventCategory4;
        WebViewEventCategory webViewEventCategory5;
        WebViewEventCategory webViewEventCategory6;
        WebViewEventCategory webViewEventCategory7;
        WebViewEventCategory webViewEventCategory8;
        WebViewEventCategory webViewEventCategory9;
        WebViewEventCategory webViewEventCategory10;
        WebViewEventCategory webViewEventCategory11;
        WebViewEventCategory webViewEventCategory12;
        WebViewEventCategory webViewEventCategory13;
        WebViewEventCategory webViewEventCategory14;
        WebViewEventCategory webViewEventCategory15;
        WebViewEventCategory webViewEventCategory16;
        WebViewEventCategory webViewEventCategory17;
        WebViewEventCategory webViewEventCategory18;
        WebViewEventCategory webViewEventCategory19;
        WebViewEventCategory webViewEventCategory20;
        WebViewEventCategory webViewEventCategory21;
        WebViewEventCategory webViewEventCategory22;
        ADUNIT = webViewEventCategory20 = new WebViewEventCategory();
        BANNER = webViewEventCategory21 = new WebViewEventCategory();
        VIDEOPLAYER = webViewEventCategory16 = new WebViewEventCategory();
        REQUEST = webViewEventCategory8 = new WebViewEventCategory();
        RESOLVE = webViewEventCategory19 = new WebViewEventCategory();
        CACHE = webViewEventCategory14 = new WebViewEventCategory();
        CONNECTIVITY = webViewEventCategory = new WebViewEventCategory();
        STORAGE = webViewEventCategory13 = new WebViewEventCategory();
        BROADCAST = webViewEventCategory17 = new WebViewEventCategory();
        LIFECYCLE = webViewEventCategory2 = new WebViewEventCategory();
        DEVICEINFO = webViewEventCategory18 = new WebViewEventCategory();
        WEBPLAYER = webViewEventCategory5 = new WebViewEventCategory();
        PURCHASING = webViewEventCategory9 = new WebViewEventCategory();
        ANALYTICS = webViewEventCategory11 = new WebViewEventCategory();
        PERMISSIONS = webViewEventCategory15 = new WebViewEventCategory();
        STORE = webViewEventCategory22 = new WebViewEventCategory();
        LOAD_API = webViewEventCategory4 = new WebViewEventCategory();
        TOKEN = webViewEventCategory12 = new WebViewEventCategory();
        INIT_GMA = webViewEventCategory7 = new WebViewEventCategory();
        GMA = webViewEventCategory3 = new WebViewEventCategory();
        MEASUREMENTS = webViewEventCategory10 = new WebViewEventCategory();
        TOPICS = webViewEventCategory6 = new WebViewEventCategory();
        $VALUES = new WebViewEventCategory[]{webViewEventCategory20, webViewEventCategory21, webViewEventCategory16, webViewEventCategory8, webViewEventCategory19, webViewEventCategory14, webViewEventCategory, webViewEventCategory13, webViewEventCategory17, webViewEventCategory2, webViewEventCategory18, webViewEventCategory5, webViewEventCategory9, webViewEventCategory11, webViewEventCategory15, webViewEventCategory22, webViewEventCategory4, webViewEventCategory12, webViewEventCategory7, webViewEventCategory3, webViewEventCategory10, webViewEventCategory6};
    }

    public static WebViewEventCategory valueOf(String string) {
        return (WebViewEventCategory)Enum.valueOf(WebViewEventCategory.class, (String)string);
    }

    public static WebViewEventCategory[] values() {
        return (WebViewEventCategory[])$VALUES.clone();
    }
}

