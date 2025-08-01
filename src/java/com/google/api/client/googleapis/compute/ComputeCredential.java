/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.Credential
 *  com.google.api.client.auth.oauth2.Credential$AccessMethod
 *  com.google.api.client.auth.oauth2.Credential$Builder
 *  com.google.api.client.auth.oauth2.CredentialRefreshListener
 *  com.google.api.client.auth.oauth2.TokenResponse
 *  com.google.api.client.http.HttpExecuteInterceptor
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.util.ObjectParser
 *  com.google.api.client.util.Preconditions
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 */
package com.google.api.client.googleapis.compute;

import com.google.api.client.auth.oauth2.BearerToken;
import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.auth.oauth2.CredentialRefreshListener;
import com.google.api.client.auth.oauth2.TokenResponse;
import com.google.api.client.googleapis.auth.oauth2.OAuth2Utils;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.util.Clock;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.util.Collection;

public class ComputeCredential
extends Credential {
    public static final String TOKEN_SERVER_ENCODED_URL;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(OAuth2Utils.getMetadataServerUrl());
        stringBuilder.append("/computeMetadata/v1/instance/service-accounts/default/token");
        TOKEN_SERVER_ENCODED_URL = stringBuilder.toString();
    }

    protected ComputeCredential(Builder builder) {
        super((Credential.Builder)builder);
    }

    public ComputeCredential(HttpTransport httpTransport, JsonFactory jsonFactory) {
        this(new Builder(httpTransport, jsonFactory));
    }

    protected TokenResponse executeRefreshToken() throws IOException {
        GenericUrl genericUrl = new GenericUrl(this.getTokenServerEncodedUrl());
        HttpRequest httpRequest = this.getTransport().createRequestFactory().buildGetRequest(genericUrl);
        httpRequest.setParser((ObjectParser)new JsonObjectParser(this.getJsonFactory()));
        httpRequest.getHeaders().set("Metadata-Flavor", "Google");
        return (TokenResponse)httpRequest.execute().parseAs(TokenResponse.class);
    }

    public static class Builder
    extends Credential.Builder {
        public Builder(HttpTransport httpTransport, JsonFactory jsonFactory) {
            super(BearerToken.authorizationHeaderAccessMethod());
            this.setTransport(httpTransport);
            this.setJsonFactory(jsonFactory);
            this.setTokenServerEncodedUrl(ComputeCredential.TOKEN_SERVER_ENCODED_URL);
        }

        public Builder addRefreshListener(CredentialRefreshListener credentialRefreshListener) {
            return (Builder)super.addRefreshListener(credentialRefreshListener);
        }

        public ComputeCredential build() {
            return new ComputeCredential(this);
        }

        public Builder setClientAuthentication(HttpExecuteInterceptor httpExecuteInterceptor) {
            boolean bl = httpExecuteInterceptor == null;
            Preconditions.checkArgument((boolean)bl);
            return this;
        }

        public Builder setClock(Clock clock) {
            return (Builder)super.setClock(clock);
        }

        public Builder setJsonFactory(JsonFactory jsonFactory) {
            return (Builder)super.setJsonFactory((JsonFactory)Preconditions.checkNotNull((Object)jsonFactory));
        }

        public Builder setRefreshListeners(Collection<CredentialRefreshListener> collection) {
            return (Builder)super.setRefreshListeners(collection);
        }

        public Builder setRequestInitializer(HttpRequestInitializer httpRequestInitializer) {
            return (Builder)super.setRequestInitializer(httpRequestInitializer);
        }

        public Builder setTokenServerEncodedUrl(String string) {
            return (Builder)super.setTokenServerEncodedUrl((String)Preconditions.checkNotNull((Object)string));
        }

        public Builder setTokenServerUrl(GenericUrl genericUrl) {
            return (Builder)super.setTokenServerUrl((GenericUrl)((Object)Preconditions.checkNotNull((Object)((Object)genericUrl))));
        }

        public Builder setTransport(HttpTransport httpTransport) {
            return (Builder)super.setTransport((HttpTransport)Preconditions.checkNotNull((Object)httpTransport));
        }
    }

}

