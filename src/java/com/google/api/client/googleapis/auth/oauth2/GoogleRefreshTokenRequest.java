/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 */
package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.oauth2.ClientParametersAuthentication;
import com.google.api.client.auth.oauth2.RefreshTokenRequest;
import com.google.api.client.auth.oauth2.TokenRequest;
import com.google.api.client.auth.oauth2.TokenResponse;
import com.google.api.client.googleapis.auth.oauth2.GoogleTokenResponse;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.GenericData;
import java.io.IOException;
import java.util.Collection;

public class GoogleRefreshTokenRequest
extends RefreshTokenRequest {
    public GoogleRefreshTokenRequest(HttpTransport httpTransport, JsonFactory jsonFactory, String string, String string2, String string3) {
        super(httpTransport, jsonFactory, new GenericUrl("https://oauth2.googleapis.com/token"), string);
        this.setClientAuthentication(new ClientParametersAuthentication(string2, string3));
    }

    @Override
    public GoogleTokenResponse execute() throws IOException {
        return this.executeUnparsed().parseAs(GoogleTokenResponse.class);
    }

    @Override
    public GoogleRefreshTokenRequest set(String string, Object object) {
        return (GoogleRefreshTokenRequest)super.set(string, object);
    }

    @Override
    public GoogleRefreshTokenRequest setClientAuthentication(HttpExecuteInterceptor httpExecuteInterceptor) {
        return (GoogleRefreshTokenRequest)super.setClientAuthentication(httpExecuteInterceptor);
    }

    @Override
    public GoogleRefreshTokenRequest setGrantType(String string) {
        return (GoogleRefreshTokenRequest)super.setGrantType(string);
    }

    @Override
    public GoogleRefreshTokenRequest setRefreshToken(String string) {
        return (GoogleRefreshTokenRequest)super.setRefreshToken(string);
    }

    @Override
    public GoogleRefreshTokenRequest setRequestInitializer(HttpRequestInitializer httpRequestInitializer) {
        return (GoogleRefreshTokenRequest)super.setRequestInitializer(httpRequestInitializer);
    }

    @Override
    public GoogleRefreshTokenRequest setScopes(Collection<String> collection) {
        return (GoogleRefreshTokenRequest)super.setScopes((Collection)collection);
    }

    @Override
    public GoogleRefreshTokenRequest setTokenServerUrl(GenericUrl genericUrl) {
        return (GoogleRefreshTokenRequest)super.setTokenServerUrl(genericUrl);
    }
}

