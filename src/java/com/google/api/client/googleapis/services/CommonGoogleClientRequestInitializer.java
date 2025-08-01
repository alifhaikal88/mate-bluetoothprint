/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 */
package com.google.api.client.googleapis.services;

import com.google.api.client.googleapis.services.AbstractGoogleClientRequest;
import com.google.api.client.googleapis.services.GoogleClientRequestInitializer;
import java.io.IOException;

public class CommonGoogleClientRequestInitializer
implements GoogleClientRequestInitializer {
    private final String key;
    private final String userIp;

    public CommonGoogleClientRequestInitializer() {
        this(null);
    }

    public CommonGoogleClientRequestInitializer(String string) {
        this(string, null);
    }

    public CommonGoogleClientRequestInitializer(String string, String string2) {
        this.key = string;
        this.userIp = string2;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getUserIp() {
        return this.userIp;
    }

    @Override
    public void initialize(AbstractGoogleClientRequest<?> abstractGoogleClientRequest) throws IOException {
        String string;
        String string2 = this.key;
        if (string2 != null) {
            abstractGoogleClientRequest.put("key", (Object)string2);
        }
        if ((string = this.userIp) != null) {
            abstractGoogleClientRequest.put("userIp", (Object)string);
        }
    }
}

