/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.services.AbstractGoogleClientRequest
 *  com.google.api.client.googleapis.services.CommonGoogleClientRequestInitializer
 *  com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest
 *  java.io.IOException
 *  java.lang.String
 */
package com.google.api.client.googleapis.services.json;

import com.google.api.client.googleapis.services.AbstractGoogleClientRequest;
import com.google.api.client.googleapis.services.CommonGoogleClientRequestInitializer;
import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest;
import java.io.IOException;

public class CommonGoogleJsonClientRequestInitializer
extends CommonGoogleClientRequestInitializer {
    public CommonGoogleJsonClientRequestInitializer() {
    }

    public CommonGoogleJsonClientRequestInitializer(String string2) {
        super(string2);
    }

    public CommonGoogleJsonClientRequestInitializer(String string2, String string3) {
        super(string2, string3);
    }

    public final void initialize(AbstractGoogleClientRequest<?> abstractGoogleClientRequest) throws IOException {
        super.initialize(abstractGoogleClientRequest);
        this.initializeJsonRequest((AbstractGoogleJsonClientRequest)abstractGoogleClientRequest);
    }

    protected void initializeJsonRequest(AbstractGoogleJsonClientRequest<?> abstractGoogleJsonClientRequest) throws IOException {
    }
}

