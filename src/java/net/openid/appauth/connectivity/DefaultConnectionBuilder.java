/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  dalvik.annotation.MethodParameters
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.concurrent.TimeUnit
 */
package net.openid.appauth.connectivity;

import android.net.Uri;
import dalvik.annotation.MethodParameters;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.TimeUnit;
import net.openid.appauth.Preconditions;
import net.openid.appauth.connectivity.ConnectionBuilder;

public final class DefaultConnectionBuilder
implements ConnectionBuilder {
    private static final int CONNECTION_TIMEOUT_MS = 0;
    private static final String HTTPS_SCHEME = "https";
    public static final DefaultConnectionBuilder INSTANCE = new DefaultConnectionBuilder();
    private static final int READ_TIMEOUT_MS;

    static {
        CONNECTION_TIMEOUT_MS = (int)TimeUnit.SECONDS.toMillis(15L);
        READ_TIMEOUT_MS = (int)TimeUnit.SECONDS.toMillis(10L);
    }

    private DefaultConnectionBuilder() {
    }

    @MethodParameters(accessFlags={0}, names={"uri"})
    @Override
    public HttpURLConnection openConnection(Uri uri) throws IOException {
        Preconditions.checkNotNull(uri, "url must not be null");
        Preconditions.checkArgument(HTTPS_SCHEME.equals((Object)uri.getScheme()), "only https connections are permitted");
        HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(uri.toString()).openConnection();
        httpURLConnection.setConnectTimeout(CONNECTION_TIMEOUT_MS);
        httpURLConnection.setReadTimeout(READ_TIMEOUT_MS);
        httpURLConnection.setInstanceFollowRedirects(false);
        return httpURLConnection;
    }
}

