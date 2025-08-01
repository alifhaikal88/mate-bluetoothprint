/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.webview.bridge;

public final class WebViewBridgeError
extends Enum<WebViewBridgeError> {
    private static final /* synthetic */ WebViewBridgeError[] $VALUES;
    public static final /* enum */ WebViewBridgeError CLASS_NOT_EXPOSED;
    public static final /* enum */ WebViewBridgeError CLASS_NOT_FOUND;
    public static final /* enum */ WebViewBridgeError DATA_GET_PARAMETER_VALUE_FAILED;
    public static final /* enum */ WebViewBridgeError DATA_JSON_PARSE_FAILED;
    public static final /* enum */ WebViewBridgeError DATA_PARAMETER_NULL;
    public static final /* enum */ WebViewBridgeError GETALLOWEDMETHODS_INVOCATION_FAILED;
    public static final /* enum */ WebViewBridgeError GETALLOWEDMETHODS_NOT_FOUND;
    public static final /* enum */ WebViewBridgeError INVOCATION_FAILED;
    public static final /* enum */ WebViewBridgeError METHOD_NOT_FOUND;
    public static final /* enum */ WebViewBridgeError METHOD_UNALLOWED;

    static {
        WebViewBridgeError webViewBridgeError;
        WebViewBridgeError webViewBridgeError2;
        WebViewBridgeError webViewBridgeError3;
        WebViewBridgeError webViewBridgeError4;
        WebViewBridgeError webViewBridgeError5;
        WebViewBridgeError webViewBridgeError6;
        WebViewBridgeError webViewBridgeError7;
        WebViewBridgeError webViewBridgeError8;
        WebViewBridgeError webViewBridgeError9;
        WebViewBridgeError webViewBridgeError10;
        CLASS_NOT_FOUND = webViewBridgeError2 = new WebViewBridgeError();
        CLASS_NOT_EXPOSED = webViewBridgeError5 = new WebViewBridgeError();
        GETALLOWEDMETHODS_NOT_FOUND = webViewBridgeError9 = new WebViewBridgeError();
        GETALLOWEDMETHODS_INVOCATION_FAILED = webViewBridgeError4 = new WebViewBridgeError();
        METHOD_NOT_FOUND = webViewBridgeError8 = new WebViewBridgeError();
        METHOD_UNALLOWED = webViewBridgeError6 = new WebViewBridgeError();
        DATA_JSON_PARSE_FAILED = webViewBridgeError = new WebViewBridgeError();
        DATA_GET_PARAMETER_VALUE_FAILED = webViewBridgeError10 = new WebViewBridgeError();
        DATA_PARAMETER_NULL = webViewBridgeError3 = new WebViewBridgeError();
        INVOCATION_FAILED = webViewBridgeError7 = new WebViewBridgeError();
        $VALUES = new WebViewBridgeError[]{webViewBridgeError2, webViewBridgeError5, webViewBridgeError9, webViewBridgeError4, webViewBridgeError8, webViewBridgeError6, webViewBridgeError, webViewBridgeError10, webViewBridgeError3, webViewBridgeError7};
    }

    public static WebViewBridgeError valueOf(String string) {
        return (WebViewBridgeError)Enum.valueOf(WebViewBridgeError.class, (String)string);
    }

    public static WebViewBridgeError[] values() {
        return (WebViewBridgeError[])$VALUES.clone();
    }
}

