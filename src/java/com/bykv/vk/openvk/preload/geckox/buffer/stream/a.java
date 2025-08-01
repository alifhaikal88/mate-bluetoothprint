/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  java.io.IOException
 *  java.io.InputStream
 */
package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;
import java.io.InputStream;

public final class a
extends InputStream {
    private com.bykv.vk.openvk.preload.geckox.buffer.a a;
    private long b;

    public a(com.bykv.vk.openvk.preload.geckox.buffer.a a2) {
        this.a = a2;
    }

    public final int available() throws IOException {
        long l2 = this.a.b() - this.a.c();
        if (l2 > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l2;
    }

    public final void close() throws IOException {
    }

    public final void mark(int n2) {
        a a2 = this;
        synchronized (a2) {
            long l2 = n2;
            this.b = l2;
            return;
        }
    }

    public final boolean markSupported() {
        return true;
    }

    public final int read() throws IOException {
        return this.a.d();
    }

    public final int read(byte[] arrby) throws IOException {
        return this.a.b(arrby);
    }

    public final int read(byte[] arrby, int n2, int n3) throws IOException {
        return this.a.b(arrby, n2, n3);
    }

    public final void reset() throws IOException {
        a a2 = this;
        synchronized (a2) {
            this.a.b(this.b);
            return;
        }
    }

    public final long skip(long l2) throws IOException {
        return this.a.a(l2);
    }
}

