/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.batch.BatchRequest
 *  com.google.api.client.googleapis.services.AbstractGoogleClientRequest
 *  com.google.api.client.googleapis.services.GoogleClientRequestInitializer
 *  com.google.api.client.http.GenericUrl
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpTransport
 *  com.google.api.client.util.ObjectParser
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.Strings
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.logging.Logger
 */
package com.google.api.client.googleapis.services;

import com.google.api.client.googleapis.batch.BatchRequest;
import com.google.api.client.googleapis.services.AbstractGoogleClientRequest;
import com.google.api.client.googleapis.services.GoogleClientRequestInitializer;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Strings;
import java.io.IOException;
import java.util.logging.Logger;

public abstract class AbstractGoogleClient {
    private static final Logger logger = Logger.getLogger((String)AbstractGoogleClient.class.getName());
    private final String applicationName;
    private final String batchPath;
    private final GoogleClientRequestInitializer googleClientRequestInitializer;
    private final ObjectParser objectParser;
    private final HttpRequestFactory requestFactory;
    private final String rootUrl;
    private final String servicePath;
    private final boolean suppressPatternChecks;
    private final boolean suppressRequiredParameterChecks;

    protected AbstractGoogleClient(Builder builder) {
        this.googleClientRequestInitializer = builder.googleClientRequestInitializer;
        this.rootUrl = AbstractGoogleClient.normalizeRootUrl(builder.rootUrl);
        this.servicePath = AbstractGoogleClient.normalizeServicePath(builder.servicePath);
        this.batchPath = builder.batchPath;
        if (Strings.isNullOrEmpty((String)builder.applicationName)) {
            logger.warning("Application name is not set. Call Builder#setApplicationName.");
        }
        this.applicationName = builder.applicationName;
        HttpRequestFactory httpRequestFactory = builder.httpRequestInitializer == null ? builder.transport.createRequestFactory() : builder.transport.createRequestFactory(builder.httpRequestInitializer);
        this.requestFactory = httpRequestFactory;
        this.objectParser = builder.objectParser;
        this.suppressPatternChecks = builder.suppressPatternChecks;
        this.suppressRequiredParameterChecks = builder.suppressRequiredParameterChecks;
    }

    static String normalizeRootUrl(String string) {
        Preconditions.checkNotNull((Object)string, (Object)"root URL cannot be null.");
        if (!string.endsWith("/")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append("/");
            string = stringBuilder.toString();
        }
        return string;
    }

    static String normalizeServicePath(String string) {
        Preconditions.checkNotNull((Object)string, (Object)"service path cannot be null");
        if (string.length() == 1) {
            Preconditions.checkArgument((boolean)"/".equals((Object)string), (Object)"service path must equal \"/\" if it is of length 1.");
            return "";
        }
        if (string.length() > 0) {
            if (!string.endsWith("/")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("/");
                string = stringBuilder.toString();
            }
            if (string.startsWith("/")) {
                string = string.substring(1);
            }
        }
        return string;
    }

    public final BatchRequest batch() {
        return this.batch(null);
    }

    public final BatchRequest batch(HttpRequestInitializer httpRequestInitializer) {
        BatchRequest batchRequest = new BatchRequest(this.getRequestFactory().getTransport(), httpRequestInitializer);
        if (Strings.isNullOrEmpty((String)this.batchPath)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.getRootUrl());
            stringBuilder.append("batch");
            batchRequest.setBatchUrl(new GenericUrl(stringBuilder.toString()));
            return batchRequest;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getRootUrl());
        stringBuilder.append(this.batchPath);
        batchRequest.setBatchUrl(new GenericUrl(stringBuilder.toString()));
        return batchRequest;
    }

    public final String getApplicationName() {
        return this.applicationName;
    }

    public final String getBaseUrl() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.rootUrl);
        stringBuilder.append(this.servicePath);
        return stringBuilder.toString();
    }

    public final GoogleClientRequestInitializer getGoogleClientRequestInitializer() {
        return this.googleClientRequestInitializer;
    }

    public ObjectParser getObjectParser() {
        return this.objectParser;
    }

    public final HttpRequestFactory getRequestFactory() {
        return this.requestFactory;
    }

    public final String getRootUrl() {
        return this.rootUrl;
    }

    public final String getServicePath() {
        return this.servicePath;
    }

    public final boolean getSuppressPatternChecks() {
        return this.suppressPatternChecks;
    }

    public final boolean getSuppressRequiredParameterChecks() {
        return this.suppressRequiredParameterChecks;
    }

    protected void initialize(AbstractGoogleClientRequest<?> abstractGoogleClientRequest) throws IOException {
        if (this.getGoogleClientRequestInitializer() != null) {
            this.getGoogleClientRequestInitializer().initialize(abstractGoogleClientRequest);
        }
    }

    public static abstract class Builder {
        String applicationName;
        String batchPath;
        GoogleClientRequestInitializer googleClientRequestInitializer;
        HttpRequestInitializer httpRequestInitializer;
        final ObjectParser objectParser;
        String rootUrl;
        String servicePath;
        boolean suppressPatternChecks;
        boolean suppressRequiredParameterChecks;
        final HttpTransport transport;

        protected Builder(HttpTransport httpTransport, String string, String string2, ObjectParser objectParser, HttpRequestInitializer httpRequestInitializer) {
            this.transport = (HttpTransport)Preconditions.checkNotNull((Object)httpTransport);
            this.objectParser = objectParser;
            this.setRootUrl(string);
            this.setServicePath(string2);
            this.httpRequestInitializer = httpRequestInitializer;
        }

        public abstract AbstractGoogleClient build();

        public final String getApplicationName() {
            return this.applicationName;
        }

        public final GoogleClientRequestInitializer getGoogleClientRequestInitializer() {
            return this.googleClientRequestInitializer;
        }

        public final HttpRequestInitializer getHttpRequestInitializer() {
            return this.httpRequestInitializer;
        }

        public ObjectParser getObjectParser() {
            return this.objectParser;
        }

        public final String getRootUrl() {
            return this.rootUrl;
        }

        public final String getServicePath() {
            return this.servicePath;
        }

        public final boolean getSuppressPatternChecks() {
            return this.suppressPatternChecks;
        }

        public final boolean getSuppressRequiredParameterChecks() {
            return this.suppressRequiredParameterChecks;
        }

        public final HttpTransport getTransport() {
            return this.transport;
        }

        public Builder setApplicationName(String string) {
            this.applicationName = string;
            return this;
        }

        public Builder setBatchPath(String string) {
            this.batchPath = string;
            return this;
        }

        public Builder setGoogleClientRequestInitializer(GoogleClientRequestInitializer googleClientRequestInitializer) {
            this.googleClientRequestInitializer = googleClientRequestInitializer;
            return this;
        }

        public Builder setHttpRequestInitializer(HttpRequestInitializer httpRequestInitializer) {
            this.httpRequestInitializer = httpRequestInitializer;
            return this;
        }

        public Builder setRootUrl(String string) {
            this.rootUrl = AbstractGoogleClient.normalizeRootUrl(string);
            return this;
        }

        public Builder setServicePath(String string) {
            this.servicePath = AbstractGoogleClient.normalizeServicePath(string);
            return this;
        }

        public Builder setSuppressAllChecks(boolean bl) {
            return this.setSuppressPatternChecks(true).setSuppressRequiredParameterChecks(true);
        }

        public Builder setSuppressPatternChecks(boolean bl) {
            this.suppressPatternChecks = bl;
            return this;
        }

        public Builder setSuppressRequiredParameterChecks(boolean bl) {
            this.suppressRequiredParameterChecks = bl;
            return this;
        }
    }

}

