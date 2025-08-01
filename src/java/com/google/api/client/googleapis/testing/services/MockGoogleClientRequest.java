/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.googleapis.testing.services;

import com.google.api.client.googleapis.services.AbstractGoogleClient;
import com.google.api.client.googleapis.services.AbstractGoogleClientRequest;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.util.GenericData;

public class MockGoogleClientRequest<T>
extends AbstractGoogleClientRequest<T> {
    public MockGoogleClientRequest(AbstractGoogleClient abstractGoogleClient, String string, String string2, HttpContent httpContent, Class<T> class_) {
        super(abstractGoogleClient, string, string2, httpContent, class_);
    }

    @Override
    public MockGoogleClientRequest<T> set(String string, Object object) {
        return (MockGoogleClientRequest)super.set(string, object);
    }

    @Override
    public MockGoogleClientRequest<T> setDisableGZipContent(boolean bl) {
        return (MockGoogleClientRequest)super.setDisableGZipContent(bl);
    }

    @Override
    public MockGoogleClientRequest<T> setRequestHeaders(HttpHeaders httpHeaders) {
        return (MockGoogleClientRequest)super.setRequestHeaders(httpHeaders);
    }
}

