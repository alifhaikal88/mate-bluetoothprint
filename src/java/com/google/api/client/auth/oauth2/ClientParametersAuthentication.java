/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.UrlEncodedContent
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.UrlEncodedContent;
import com.google.api.client.util.Data;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.util.Map;

public class ClientParametersAuthentication
implements HttpRequestInitializer,
HttpExecuteInterceptor {
    private final String clientId;
    private final String clientSecret;

    public ClientParametersAuthentication(String string, String string2) {
        this.clientId = (String)Preconditions.checkNotNull((Object)string);
        this.clientSecret = string2;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }

    public void initialize(HttpRequest httpRequest) throws IOException {
        httpRequest.setInterceptor((HttpExecuteInterceptor)this);
    }

    @Override
    public void intercept(HttpRequest httpRequest) throws IOException {
        Map<String, Object> map = Data.mapOf(UrlEncodedContent.getContent((HttpRequest)httpRequest).getData());
        map.put((Object)"client_id", (Object)this.clientId);
        String string = this.clientSecret;
        if (string != null) {
            map.put((Object)"client_secret", (Object)string);
        }
    }
}

