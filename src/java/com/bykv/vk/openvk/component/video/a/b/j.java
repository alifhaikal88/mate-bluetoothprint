/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.net.Proxy
 *  java.net.ProxySelector
 *  java.net.SocketAddress
 *  java.net.URI
 *  java.util.Collections
 *  java.util.List
 */
package com.bykv.vk.openvk.component.video.a.b;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

class j
extends ProxySelector {
    private static final List<Proxy> a = Collections.singletonList((Object)Proxy.NO_PROXY);
    private final ProxySelector b = ProxySelector.getDefault();
    private final String c;
    private final int d;

    private j(String string2, int n2) {
        this.c = string2;
        this.d = n2;
    }

    static void a(String string2, int n2) {
        ProxySelector.setDefault((ProxySelector)new j(string2, n2));
    }

    public void connectFailed(URI uRI, SocketAddress socketAddress, IOException iOException) {
        this.b.connectFailed(uRI, socketAddress, iOException);
    }

    public List<Proxy> select(URI uRI) {
        if (uRI != null) {
            if (this.c.equalsIgnoreCase(uRI.getHost()) && this.d == uRI.getPort()) {
                return a;
            }
            return this.b.select(uRI);
        }
        throw new IllegalArgumentException("URI can't be null");
    }
}

