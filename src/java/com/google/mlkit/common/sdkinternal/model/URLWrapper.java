/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.net.MalformedURLException
 *  java.net.URL
 *  java.net.URLConnection
 */
package com.google.mlkit.common.sdkinternal.model;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

public class URLWrapper {
    private final URL zza;

    public URLWrapper(String string) throws MalformedURLException {
        this.zza = new URL(string);
    }

    public URLConnection openConnection() throws IOException {
        return this.zza.openConnection();
    }
}

