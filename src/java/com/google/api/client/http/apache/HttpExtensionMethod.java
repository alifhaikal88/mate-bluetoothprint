/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  java.net.URI
 *  org.apache.http.client.methods.HttpEntityEnclosingRequestBase
 */
package com.google.api.client.http.apache;

import com.google.api.client.util.Preconditions;
import java.net.URI;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;

final class HttpExtensionMethod
extends HttpEntityEnclosingRequestBase {
    private final String methodName;

    public HttpExtensionMethod(String string, String string2) {
        this.methodName = Preconditions.checkNotNull(string);
        this.setURI(URI.create((String)string2));
    }

    public String getMethod() {
        return this.methodName;
    }
}

