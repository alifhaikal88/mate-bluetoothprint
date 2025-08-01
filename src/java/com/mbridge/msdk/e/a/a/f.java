/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.e.a.g
 *  java.io.ByteArrayInputStream
 *  java.io.InputStream
 *  java.lang.Object
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.e.a.a;

import com.mbridge.msdk.e.a.g;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

public final class f {
    private final int a;
    private final List<g> b;
    private final int c;
    private final InputStream d;
    private final byte[] e;

    public f(int n2, List<g> list) {
        this(n2, list, -1, null);
    }

    public f(int n2, List<g> list, int n3, InputStream inputStream) {
        this.a = n2;
        this.b = list;
        this.c = n3;
        this.d = inputStream;
        this.e = null;
    }

    public final int a() {
        return this.a;
    }

    public final List<g> b() {
        return Collections.unmodifiableList(this.b);
    }

    public final int c() {
        return this.c;
    }

    public final InputStream d() {
        InputStream inputStream = this.d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.e != null) {
            return new ByteArrayInputStream(this.e);
        }
        return null;
    }
}

