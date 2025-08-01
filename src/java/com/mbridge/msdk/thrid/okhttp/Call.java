/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.thrid.okhttp.Callback
 *  com.mbridge.msdk.thrid.okhttp.Request
 *  com.mbridge.msdk.thrid.okhttp.Response
 *  com.mbridge.msdk.thrid.okio.Timeout
 *  java.io.IOException
 *  java.lang.Cloneable
 *  java.lang.Object
 */
package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.Callback;
import com.mbridge.msdk.thrid.okhttp.Request;
import com.mbridge.msdk.thrid.okhttp.Response;
import com.mbridge.msdk.thrid.okio.Timeout;
import java.io.IOException;

public interface Call
extends Cloneable {
    public void cancel();

    public Call clone();

    public void enqueue(Callback var1);

    public Response execute() throws IOException;

    public boolean isCanceled();

    public boolean isExecuted();

    public Request request();

    public Timeout timeout();

    public static interface Factory {
        public Call newCall(Request var1);
    }

}

