/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.services.GoogleClientRequestInitializer
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.util.ObjectParser
 *  java.lang.String
 */
package com.google.api.client.googleapis.testing.services;

import com.google.api.client.googleapis.services.AbstractGoogleClient;
import com.google.api.client.googleapis.services.GoogleClientRequestInitializer;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.util.ObjectParser;

public class MockGoogleClient
extends AbstractGoogleClient {
    protected MockGoogleClient(Builder builder) {
        super(builder);
    }

    public MockGoogleClient(HttpTransport httpTransport, String string, String string2, ObjectParser objectParser, HttpRequestInitializer httpRequestInitializer) {
        Builder builder = new Builder(httpTransport, string, string2, objectParser, httpRequestInitializer);
        this(builder);
    }

    public static class Builder
    extends AbstractGoogleClient.Builder {
        public Builder(HttpTransport httpTransport, String string, String string2, ObjectParser objectParser, HttpRequestInitializer httpRequestInitializer) {
            super(httpTransport, string, string2, objectParser, httpRequestInitializer);
        }

        @Override
        public MockGoogleClient build() {
            return new MockGoogleClient(this);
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

