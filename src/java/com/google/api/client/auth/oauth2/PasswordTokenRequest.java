/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.TokenResponse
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

public class PasswordTokenRequest
extends TokenRequest {
    @Key
    private String password;
    @Key
    private String username;

    public PasswordTokenRequest(HttpTransport httpTransport, JsonFactory jsonFactory, GenericUrl genericUrl, String string, String string2) {
        super(httpTransport, jsonFactory, genericUrl, "password");
        this.setUsername(string);
        this.setPassword(string2);
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getUsername() {
        return this.username;
    }

    @Override
    public PasswordTokenRequest set(String string, Object object) {
        return (PasswordTokenRequest)super.set(string, object);
    }

    @Override
    public PasswordTokenRequest setClientAuthentication(HttpExecuteInterceptor httpExecuteInterceptor) {
        return (PasswordTokenRequest)super.setClientAuthentication(httpExecuteInterceptor);
    }

    @Override
    public PasswordTokenRequest setGrantType(String string) {
        return (PasswordTokenRequest)super.setGrantType(string);
    }

    public PasswordTokenRequest setPassword(String string) {
        this.password = (String)Preconditions.checkNotNull((Object)string);
        return this;
    }

    @Override
    public PasswordTokenRequest setRequestInitializer(HttpRequestInitializer httpRequestInitializer) {
        return (PasswordTokenRequest)super.setRequestInitializer(httpRequestInitializer);
    }

    @Override
    public PasswordTokenRequest setResponseClass(Class<? extends TokenResponse> class_) {
        return (PasswordTokenRequest)super.setResponseClass(class_);
    }

    @Override
    public PasswordTokenRequest setScopes(Collection<String> collection) {
        return (PasswordTokenRequest)super.setScopes(collection);
    }

    @Override
    public PasswordTokenRequest setTokenServerUrl(GenericUrl genericUrl) {
        return (PasswordTokenRequest)super.setTokenServerUrl(genericUrl);
    }

    public PasswordTokenRequest setUsername(String string) {
        this.username = (String)Preconditions.checkNotNull((Object)string);
        return this;
    }
}

