/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.TokenResponse
 *  com.google.api.client.http.HttpExecuteInterceptor
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.util.Preconditions
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.auth.oauth2.TokenRequest;
import com.google.api.client.auth.oauth2.TokenResponse;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import java.util.Collection;

public class RefreshTokenRequest
extends TokenRequest {
    @Key(value="refresh_token")
    private String refreshToken;

    public RefreshTokenRequest(HttpTransport httpTransport, JsonFactory jsonFactory, GenericUrl genericUrl, String string) {
        super(httpTransport, jsonFactory, genericUrl, "refresh_token");
        this.setRefreshToken(string);
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @Override
    public RefreshTokenRequest set(String string, Object object) {
        return (RefreshTokenRequest)super.set(string, object);
    }

    @Override
    public RefreshTokenRequest setClientAuthentication(HttpExecuteInterceptor httpExecuteInterceptor) {
        return (RefreshTokenRequest)super.setClientAuthentication(httpExecuteInterceptor);
    }

    @Override
    public RefreshTokenRequest setGrantType(String string) {
        return (RefreshTokenRequest)super.setGrantType(string);
    }

    public RefreshTokenRequest setRefreshToken(String string) {
        this.refreshToken = (String)Preconditions.checkNotNull((Object)string);
        return this;
    }

    @Override
    public RefreshTokenRequest setRequestInitializer(HttpRequestInitializer httpRequestInitializer) {
        return (RefreshTokenRequest)super.setRequestInitializer(httpRequestInitializer);
    }

    @Override
    public RefreshTokenRequest setResponseClass(Class<? extends TokenResponse> class_) {
        return (RefreshTokenRequest)super.setResponseClass(class_);
    }

    @Override
    public RefreshTokenRequest setScopes(Collection<String> collection) {
        return (RefreshTokenRequest)super.setScopes(collection);
    }

    @Override
    public RefreshTokenRequest setTokenServerUrl(GenericUrl genericUrl) {
        return (RefreshTokenRequest)super.setTokenServerUrl(genericUrl);
    }
}

