/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.splunk.mint.network.http.HTTPSURLStreamHandler
 *  com.splunk.mint.network.http.HTTPURLStreamHandler
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.String
 *  java.net.URLStreamHandler
 *  java.net.URLStreamHandlerFactory
 *  java.util.HashMap
 *  java.util.Map
 */
package com.splunk.mint.network.http;

import com.splunk.mint.network.MonitorRegistry;
import com.splunk.mint.network.http.HTTPSURLStreamHandler;
import com.splunk.mint.network.http.HTTPURLStreamHandler;
import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.util.HashMap;
import java.util.Map;

public class MonitorableURLStreamHandlerFactory
implements URLStreamHandlerFactory {
    private Map<String, URLStreamHandler> handlers = new HashMap();

    public MonitorableURLStreamHandlerFactory(MonitorRegistry monitorRegistry) throws ClassNotFoundException {
        HTTPURLStreamHandler hTTPURLStreamHandler = new HTTPURLStreamHandler(monitorRegistry);
        this.handlers.put((Object)hTTPURLStreamHandler.getProtocol(), (Object)hTTPURLStreamHandler);
        HTTPSURLStreamHandler hTTPSURLStreamHandler = new HTTPSURLStreamHandler(monitorRegistry);
        this.handlers.put((Object)hTTPSURLStreamHandler.getProtocol(), (Object)hTTPSURLStreamHandler);
    }

    public URLStreamHandler createURLStreamHandler(String string2) {
        return (URLStreamHandler)this.handlers.get((Object)string2);
    }
}

