/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Unit
 *  org.json.JSONArray
 *  org.json.JSONException
 */
package com.unity3d.services.ads.api;

import com.unity3d.services.ads.token.TokenError;
import com.unity3d.services.ads.token.TokenStorage;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;

public class Token {
    private static final TokenStorage tokenStorage = (TokenStorage)Utilities.getService(TokenStorage.class);

    @WebViewExposed
    public static void appendTokens(JSONArray jSONArray, WebViewCallback webViewCallback) {
        try {
            tokenStorage.appendTokens(jSONArray);
        }
        catch (JSONException jSONException) {
            TokenError tokenError = TokenError.JSON_EXCEPTION;
            Object[] arrobject = new Object[]{jSONException.getMessage()};
            webViewCallback.error((Enum)tokenError, arrobject);
            return;
        }
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void createTokens(JSONArray jSONArray, WebViewCallback webViewCallback) {
        try {
            tokenStorage.createTokens(jSONArray);
        }
        catch (JSONException jSONException) {
            TokenError tokenError = TokenError.JSON_EXCEPTION;
            Object[] arrobject = new Object[]{jSONException.getMessage()};
            webViewCallback.error((Enum)tokenError, arrobject);
            return;
        }
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void deleteTokens(WebViewCallback webViewCallback) {
        tokenStorage.deleteTokens();
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void getNativeGeneratedToken(WebViewCallback webViewCallback) {
        tokenStorage.getNativeGeneratedToken();
        webViewCallback.invoke(new Object[0]);
    }
}

