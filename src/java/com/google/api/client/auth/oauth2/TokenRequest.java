/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.TokenResponse
 *  com.google.api.client.auth.oauth2.TokenResponseException
 *  com.google.api.client.http.GenericUrl
 *  com.google.api.client.http.HttpExecuteInterceptor
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.http.HttpTransport
 *  com.google.api.client.http.UrlEncodedContent
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.util.ObjectParser
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.auth.oauth2.TokenResponse;
import com.google.api.client.auth.oauth2.TokenResponseException;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.UrlEncodedContent;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Joiner;
import com.google.api.client.util.Key;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.util.Collection;

public class TokenRequest
extends GenericData {
    HttpExecuteInterceptor clientAuthentication;
    @Key(value="grant_type")
    private String grantType;
    private final JsonFactory jsonFactory;
    HttpRequestInitializer requestInitializer;
    protected Class<? extends TokenResponse> responseClass;
    @Key(value="scope")
    private String scopes;
    private GenericUrl tokenServerUrl;
    private final HttpTransport transport;

    public TokenRequest(HttpTransport httpTransport, JsonFactory jsonFactory, GenericUrl genericUrl, String string) {
        this(httpTransport, jsonFactory, genericUrl, string, TokenResponse.class);
    }

    public TokenRequest(HttpTransport httpTransport, JsonFactory jsonFactory, GenericUrl genericUrl, String string, Class<? extends TokenResponse> class_) {
        this.transport = (HttpTransport)Preconditions.checkNotNull((Object)httpTransport);
        this.jsonFactory = (JsonFactory)Preconditions.checkNotNull((Object)jsonFactory);
        this.setTokenServerUrl(genericUrl);
        this.setGrantType(string);
        this.setResponseClass(class_);
    }

    public TokenResponse execute() throws IOException {
        return (TokenResponse)this.executeUnparsed().parseAs(this.responseClass);
    }

    public final HttpResponse executeUnparsed() throws IOException {
        HttpRequest httpRequest = this.transport.createRequestFactory(new HttpRequestInitializer(){

            public void initialize(HttpRequest httpRequest) throws IOException {
                if (TokenRequest.this.requestInitializer != null) {
                    TokenRequest.this.requestInitializer.initialize(httpRequest);
                }
                httpRequest.setInterceptor(new HttpExecuteInterceptor(httpRequest.getInterceptor()){
                    final /* synthetic */ HttpExecuteInterceptor val$interceptor;
                    {
                        this.val$interceptor = httpExecuteInterceptor;
                    }

                    public void intercept(HttpRequest httpRequest) throws IOException {
                        HttpExecuteInterceptor httpExecuteInterceptor = this.val$interceptor;
                        if (httpExecuteInterceptor != null) {
                            httpExecuteInterceptor.intercept(httpRequest);
                        }
                        if (TokenRequest.this.clientAuthentication != null) {
                            TokenRequest.this.clientAuthentication.intercept(httpRequest);
                        }
                    }
                });
            }

        }).buildPostRequest(this.tokenServerUrl, (HttpContent)new UrlEncodedContent((Object)this));
        httpRequest.setParser((ObjectParser)new JsonObjectParser(this.jsonFactory));
        httpRequest.setThrowExceptionOnExecuteError(false);
        HttpResponse httpResponse = httpRequest.execute();
        if (httpResponse.isSuccessStatusCode()) {
            return httpResponse;
        }
        throw TokenResponseException.from((JsonFactory)this.jsonFactory, (HttpResponse)httpResponse);
    }

    public final HttpExecuteInterceptor getClientAuthentication() {
        return this.clientAuthentication;
    }

    public final String getGrantType() {
        return this.grantType;
    }

    public final JsonFactory getJsonFactory() {
        return this.jsonFactory;
    }

    public final HttpRequestInitializer getRequestInitializer() {
        return this.requestInitializer;
    }

    public final Class<? extends TokenResponse> getResponseClass() {
        return this.responseClass;
    }

    public final String getScopes() {
        return this.scopes;
    }

    public final GenericUrl getTokenServerUrl() {
        return this.tokenServerUrl;
    }

    public final HttpTransport getTransport() {
        return this.transport;
    }

    @Override
    public TokenRequest set(String string, Object object) {
        return (TokenRequest)super.set(string, object);
    }

    public TokenRequest setClientAuthentication(HttpExecuteInterceptor httpExecuteInterceptor) {
        this.clientAuthentication = httpExecuteInterceptor;
        return this;
    }

    public TokenRequest setGrantType(String string) {
        this.grantType = (String)Preconditions.checkNotNull((Object)string);
        return this;
    }

    public TokenRequest setRequestInitializer(HttpRequestInitializer httpRequestInitializer) {
        this.requestInitializer = httpRequestInitializer;
        return this;
    }

    public TokenRequest setResponseClass(Class<? extends TokenResponse> class_) {
        this.responseClass = class_;
        return this;
    }

    public TokenRequest setScopes(Collection<String> collection) {
        String string = collection == null ? null : Joiner.on(' ').join((Iterable<?>)collection);
        this.scopes = string;
        return this;
    }

    public TokenRequest setTokenServerUrl(GenericUrl genericUrl) {
        this.tokenServerUrl = genericUrl;
        boolean bl = genericUrl.getFragment() == null;
        Preconditions.checkArgument((boolean)bl);
        return this;
    }

}

