/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.HttpRequest
 *  java.io.IOException
 *  java.lang.Object
 */
package com.google.api.client.http;

import com.google.api.client.http.HttpRequest;
import java.io.IOException;

public interface HttpIOExceptionHandler {
    public boolean handleIOException(HttpRequest var1, boolean var2) throws IOException;
}

