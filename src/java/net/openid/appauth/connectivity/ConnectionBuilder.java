/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  dalvik.annotation.MethodParameters
 *  java.io.IOException
 *  java.lang.Object
 *  java.net.HttpURLConnection
 */
package net.openid.appauth.connectivity;

import android.net.Uri;
import dalvik.annotation.MethodParameters;
import java.io.IOException;
import java.net.HttpURLConnection;

public interface ConnectionBuilder {
    @MethodParameters(accessFlags={0}, names={"uri"})
    public HttpURLConnection openConnection(Uri var1) throws IOException;
}

