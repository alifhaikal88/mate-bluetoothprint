/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.json.JsonFactory
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Class
 *  java.lang.CloneNotSupportedException
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.charset.Charset
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.google.api.client.googleapis.json;

import com.google.api.client.http.HttpResponse;
import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.util.Data;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class GoogleJsonError
extends GenericJson {
    @Key
    private int code;
    @Key
    private List<ErrorInfo> errors;
    @Key
    private String message;

    static {
        Data.nullOf(ErrorInfo.class);
    }

    public static GoogleJsonError parse(JsonFactory jsonFactory, HttpResponse httpResponse) throws IOException {
        return new JsonObjectParser.Builder(jsonFactory).setWrapperKeys((Collection<String>)Collections.singleton((Object)"error")).build().parseAndClose(httpResponse.getContent(), httpResponse.getContentCharset(), GoogleJsonError.class);
    }

    @Override
    public GoogleJsonError clone() {
        return (GoogleJsonError)super.clone();
    }

    public final int getCode() {
        return this.code;
    }

    public final List<ErrorInfo> getErrors() {
        return this.errors;
    }

    public final String getMessage() {
        return this.message;
    }

    @Override
    public GoogleJsonError set(String string, Object object) {
        return (GoogleJsonError)super.set(string, object);
    }

    public final void setCode(int n2) {
        this.code = n2;
    }

    public final void setErrors(List<ErrorInfo> list) {
        this.errors = list;
    }

    public final void setMessage(String string) {
        this.message = string;
    }

    public static class ErrorInfo
    extends GenericJson {
        @Key
        private String domain;
        @Key
        private String location;
        @Key
        private String locationType;
        @Key
        private String message;
        @Key
        private String reason;

        @Override
        public ErrorInfo clone() {
            return (ErrorInfo)super.clone();
        }

        public final String getDomain() {
            return this.domain;
        }

        public final String getLocation() {
            return this.location;
        }

        public final String getLocationType() {
            return this.locationType;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getReason() {
            return this.reason;
        }

        @Override
        public ErrorInfo set(String string, Object object) {
            return (ErrorInfo)super.set(string, object);
        }

        public final void setDomain(String string) {
            this.domain = string;
        }

        public final void setLocation(String string) {
            this.location = string;
        }

        public final void setLocationType(String string) {
            this.locationType = string;
        }

        public final void setMessage(String string) {
            this.message = string;
        }

        public final void setReason(String string) {
            this.reason = string;
        }
    }

}

