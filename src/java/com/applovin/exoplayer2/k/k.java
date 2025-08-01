/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.k.i
 *  java.io.IOException
 *  java.io.InputStream
 */
package com.applovin.exoplayer2.k;

import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.l.a;
import java.io.IOException;
import java.io.InputStream;

public final class k
extends InputStream {
    private final i a;
    private final l b;
    private final byte[] c;
    private boolean d = false;
    private boolean e = false;
    private long f;

    public k(i i2, l l2) {
        this.a = i2;
        this.b = l2;
        this.c = new byte[1];
    }

    private void a() throws IOException {
        if (!this.d) {
            this.a.a(this.b);
            this.d = true;
        }
    }

    public void close() throws IOException {
        if (!this.e) {
            this.a.c();
            this.e = true;
        }
    }

    public int read() throws IOException {
        if (this.read(this.c) == -1) {
            return -1;
        }
        return 255 & this.c[0];
    }

    public int read(byte[] arrby) throws IOException {
        return this.read(arrby, 0, arrby.length);
    }

    public int read(byte[] arrby, int n2, int n3) throws IOException {
        a.b(true ^ this.e);
        this.a();
        int n4 = this.a.a(arrby, n2, n3);
        if (n4 == -1) {
            return -1;
        }
        this.f += (long)n4;
        return n4;
    }
}

