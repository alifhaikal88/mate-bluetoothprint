/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.thrid.okhttp.Handshake
 *  com.mbridge.msdk.thrid.okhttp.Protocol
 *  com.mbridge.msdk.thrid.okhttp.Route
 *  java.lang.Object
 *  java.net.Socket
 *  javax.annotation.Nullable
 */
package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.Handshake;
import com.mbridge.msdk.thrid.okhttp.Protocol;
import com.mbridge.msdk.thrid.okhttp.Route;
import java.net.Socket;
import javax.annotation.Nullable;

public interface Connection {
    @Nullable
    public Handshake handshake();

    public Protocol protocol();

    public Route route();

    public Socket socket();
}

