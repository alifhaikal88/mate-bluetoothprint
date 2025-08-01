/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Object
 */
package com.google.api.client.http;

import com.google.api.client.http.HttpResponse;
import java.io.IOException;

public interface HttpResponseInterceptor {
    public void interceptResponse(HttpResponse var1) throws IOException;
}

