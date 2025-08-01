/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.AuthorizationCodeTokenRequest
 *  com.google.api.client.auth.oauth2.ClientParametersAuthentication
 *  com.google.api.client.auth.oauth2.TokenResponse
 *  com.google.api.client.googleapis.auth.oauth2.GoogleTokenResponse
 *  com.google.api.client.http.GenericUrl
 *  com.google.api.client.http.HttpExecuteInterceptor
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.http.HttpTransport
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 */
package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.auth.oauth2.AuthorizationCodeTokenRequest;
import com.google.api.client.auth.oauth2.ClientParametersAuthentication;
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
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.util.Collection;

public class GoogleAuthorizationCodeTokenRequest
extends AuthorizationCodeTokenRequest {
    public GoogleAuthorizationCodeTokenRequest(HttpTransport httpTransport, JsonFactory jsonFactory, String string, String string2, String string3, String string4) {
        this(httpTransport, jsonFactory, "https://oauth2.googleapis.com/token", string, string2, string3, string4);
    }

    public GoogleAuthorizationCodeTokenRequest(HttpTransport httpTransport, JsonFactory jsonFactory, String string, String string2, String string3, String string4, String string5) {
        super(httpTransport, jsonFactory, new GenericUrl(string), string4);
        this.setClientAuthentication((HttpExecuteInterceptor)new ClientParametersAuthentication(string2, string3));
        this.setRedirectUri(string5);
    }

    public GoogleTokenResponse execute() throws IOException {
        return (GoogleTokenResponse)this.executeUnparsed().parseAs(GoogleTokenResponse.class);
    }

    public GoogleAuthorizationCodeTokenRequest set(String string, Object object) {
        return (GoogleAuthorizationCodeTokenRequest)super.set(string, object);
    }

    public GoogleAuthorizationCodeTokenRequest setClientAuthentication(HttpExecuteInterceptor httpExecuteInterceptor) {
        Preconditions.checkNotNull((Object)httpExecuteInterceptor);
        return (GoogleAuthorizationCodeTokenRequest)super.setClientAuthentication(httpExecuteInterceptor);
    }

    public GoogleAuthorizationCodeTokenRequest setCode(String string) {
        return (GoogleAuthorizationCodeTokenRequest)super.setCode(string);
    }

    public GoogleAuthorizationCodeTokenRequest setGrantType(String string) {
        return (GoogleAuthorizationCodeTokenRequest)super.setGrantType(string);
    }

    public GoogleAuthorizationCodeTokenRequest setRedirectUri(String string) {
        Preconditions.checkNotNull((Object)string);
        return (GoogleAuthorizationCodeTokenRequest)super.setRedirectUri(string);
    }

    public GoogleAuthorizationCodeTokenRequest setRequestInitializer(HttpRequestInitializer httpRequestInitializer) {
        return (GoogleAuthorizationCodeTokenRequest)super.setRequestInitializer(httpRequestInitializer);
    }

    public GoogleAuthorizationCodeTokenRequest setScopes(Collection<String> collection) {
        return (GoogleAuthorizationCodeTokenRequest)super.setScopes(collection);
    }

    public GoogleAuthorizationCodeTokenRequest setTokenServerUrl(GenericUrl genericUrl) {
        return (GoogleAuthorizationCodeTokenRequest)super.setTokenServerUrl(genericUrl);
    }
}

