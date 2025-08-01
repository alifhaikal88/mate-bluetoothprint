/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.same.net.c.b
 *  java.io.InputStream
 *  java.lang.Object
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.foundation.same.net.e;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

public final class b {
    private final int a;
    private final List<com.mbridge.msdk.foundation.same.net.c.b> b;
    private final InputStream c;

    public b(int n2, List<com.mbridge.msdk.foundation.same.net.c.b> list, InputStream inputStream) {
        this.a = n2;
        this.b = list;
        this.c = inputStream;
    }

    public final int a() {
        return this.a;
    }

    public final List<com.mbridge.msdk.foundation.same.net.c.b> b() {
        return Collections.unmodifiableList(this.b);
    }

    public final InputStream c() {
        return this.c;
    }
}

