/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest
 *  com.google.api.client.googleapis.testing.services.json.MockGoogleJsonClient
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.googleapis.testing.services.json;

import com.google.api.client.googleapis.services.AbstractGoogleClient;
import com.google.api.client.googleapis.services.AbstractGoogleClientRequest;
import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClient;
import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest;
import com.google.api.client.googleapis.testing.services.json.MockGoogleJsonClient;
import com.google.api.client.http.HttpHeaders;

public class MockGoogleJsonClientRequest<T>
extends AbstractGoogleJsonClientRequest<T> {
    public MockGoogleJsonClientRequest(AbstractGoogleJsonClient abstractGoogleJsonClient, String string, String string2, Object object, Class<T> class_) {
        super(abstractGoogleJsonClient, string, string2, object, class_);
    }

    public MockGoogleJsonClient getAbstractGoogleClient() {
        return (MockGoogleJsonClient)super.getAbstractGoogleClient();
    }

    public MockGoogleJsonClientRequest<T> setDisableGZipContent(boolean bl) {
        return (MockGoogleJsonClientRequest)super.setDisableGZipContent(bl);
    }

    public MockGoogleJsonClientRequest<T> setRequestHeaders(HttpHeaders httpHeaders) {
        return (MockGoogleJsonClientRequest)super.setRequestHeaders(httpHeaders);
    }
}

