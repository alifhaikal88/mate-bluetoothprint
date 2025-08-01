/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.EmptyContent
 *  com.google.api.client.http.GenericUrl
 *  com.google.api.client.http.HttpContent
 *  com.google.api.client.http.HttpExecuteInterceptor
 *  com.google.api.client.http.HttpHeaders
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpTransport
 *  com.google.api.client.http.UrlEncodedContent
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.googleapis;

import com.google.api.client.http.EmptyContent;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.UrlEncodedContent;
import java.io.IOException;

public final class MethodOverride
implements HttpExecuteInterceptor,
HttpRequestInitializer {
    public static final String HEADER = "X-HTTP-Method-Override";
    static final int MAX_URL_LENGTH = 2048;
    private final boolean overrideAllMethods;

    public MethodOverride() {
        this(false);
    }

    MethodOverride(boolean bl) {
        this.overrideAllMethods = bl;
    }

    private boolean overrideThisMethod(HttpRequest httpRequest) throws IOException {
        String string2 = httpRequest.getRequestMethod();
        if (string2.equals((Object)"POST")) {
            return false;
        }
        if (string2.equals((Object)"GET") ? httpRequest.getUrl().build().length() > 2048 : this.overrideAllMethods) {
            return true;
        }
        return true ^ httpRequest.getTransport().supportsMethod(string2);
    }

    public void initialize(HttpRequest httpRequest) {
        httpRequest.setInterceptor((HttpExecuteInterceptor)this);
    }

    public void intercept(HttpRequest httpRequest) throws IOException {
        if (this.overrideThisMethod(httpRequest)) {
            String string2 = httpRequest.getRequestMethod();
            httpRequest.setRequestMethod("POST");
            httpRequest.getHeaders().set(HEADER, (Object)string2);
            if (string2.equals((Object)"GET")) {
                httpRequest.setContent((HttpContent)new UrlEncodedContent((Object)httpRequest.getUrl().clone()));
                httpRequest.getUrl().clear();
                return;
            }
            if (httpRequest.getContent() == null) {
                httpRequest.setContent((HttpContent)new EmptyContent());
            }
        }
    }

    public static final class Builder {
        private boolean overrideAllMethods;

        public MethodOverride build() {
            return new MethodOverride(this.overrideAllMethods);
        }

        public boolean getOverrideAllMethods() {
            return this.overrideAllMethods;
        }

        public Builder setOverrideAllMethods(boolean bl) {
            this.overrideAllMethods = bl;
            return this;
        }
    }

}

