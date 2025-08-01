/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.ClassNotFoundException
 *  java.lang.String
 *  java.net.Proxy
 *  java.net.URL
 *  java.net.URLConnection
 */
package com.splunk.mint.network.http;

import com.splunk.mint.network.MonitorRegistry;
import com.splunk.mint.network.http.MonitorableHttpsURLConnection;
import com.splunk.mint.network.http.URLStreamHandlerBase;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

public class HTTPSURLStreamHandler
extends URLStreamHandlerBase {
    private static final int PORT = 443;
    private static final String PROTOCOL = "https";
    private static final String[] SYSTEM_CLASSES = new String[]{"libcore.net.http.HttpsURLConnectionImpl", "org.apache.harmony.luni.internal.net.www.protocol.http.HttpsURLConnectionImpl", "org.apache.harmony.luni.internal.net.www.protocol.http.HttpsURLConnection"};
    private final MonitorRegistry registry;

    public HTTPSURLStreamHandler(MonitorRegistry monitorRegistry) throws ClassNotFoundException {
        super(SYSTEM_CLASSES);
        this.registry = monitorRegistry;
    }

    @Override
    public int getDefaultPort() {
        return 443;
    }

    @Override
    public String getProtocol() {
        return PROTOCOL;
    }

    @Override
    protected URLConnection openConnection(URL uRL) throws IOException {
        URLConnection uRLConnection = super.openConnection(uRL);
        return new MonitorableHttpsURLConnection(this.registry, uRLConnection);
    }

    @Override
    protected URLConnection openConnection(URL uRL, Proxy proxy) throws IOException {
        URLConnection uRLConnection = super.openConnection(uRL, proxy);
        return new MonitorableHttpsURLConnection(this.registry, uRLConnection);
    }
}

