/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.services.GoogleClientRequestInitializer
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpTransport
 *  com.google.api.client.json.JsonFactory
 *  com.google.api.client.util.ObjectParser
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 */
package com.google.api.client.googleapis.services.json;

import com.google.api.client.googleapis.services.AbstractGoogleClient;
import com.google.api.client.googleapis.services.GoogleClientRequestInitializer;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.util.ObjectParser;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public abstract class AbstractGoogleJsonClient
extends AbstractGoogleClient {
    protected AbstractGoogleJsonClient(Builder builder) {
        super(builder);
    }

    public final JsonFactory getJsonFactory() {
        return this.getObjectParser().getJsonFactory();
    }

    @Override
    public JsonObjectParser getObjectParser() {
        return (JsonObjectParser)super.getObjectParser();
    }

    public static abstract class Builder
    extends AbstractGoogleClient.Builder {
        protected Builder(HttpTransport httpTransport, JsonFactory jsonFactory, String string, String string2, HttpRequestInitializer httpRequestInitializer, boolean bl) {
            JsonObjectParser.Builder builder = new JsonObjectParser.Builder(jsonFactory);
            Object object = bl ? Arrays.asList((Object[])new String[]{"data", "error"}) : Collections.emptySet();
            super(httpTransport, string, string2, builder.setWrapperKeys((Collection<String>)object).build(), httpRequestInitializer);
        }

        @Override
        public abstract AbstractGoogleJsonClient build();

        public final JsonFactory getJsonFactory() {
            return this.getObjectParser().getJsonFactory();
        }

        @Override
        public final JsonObjectParser getObjectParser() {
            return (JsonObjectParser)super.getObjectParser();
        }

        @Override
        public Builder setApplicationName(String string) {
            return (Builder)super.setApplicationName(string);
        }

        @Override
        public Builder setGoogleClientRequestInitializer(GoogleClientRequestInitializer googleClientRequestInitializer) {
            return (Builder)super.setGoogleClientRequestInitializer(googleClientRequestInitializer);
        }

        @Override
        public Builder setHttpRequestInitializer(HttpRequestInitializer httpRequestInitializer) {
            return (Builder)super.setHttpRequestInitializer(httpRequestInitializer);
        }

        @Override
        public Builder setRootUrl(String string) {
            return (Builder)super.setRootUrl(string);
        }

        @Override
        public Builder setServicePath(String string) {
            return (Builder)super.setServicePath(string);
        }

        @Override
        public Builder setSuppressAllChecks(boolean bl) {
            return (Builder)super.setSuppressAllChecks(bl);
        }

        @Override
        public Builder setSuppressPatternChecks(boolean bl) {
            return (Builder)super.setSuppressPatternChecks(bl);
        }

        @Override
        public Builder setSuppressRequiredParameterChecks(boolean bl) {
            return (Builder)super.setSuppressRequiredParameterChecks(bl);
        }
    }

}

