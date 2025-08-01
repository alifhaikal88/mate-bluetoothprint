/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.k.g
 *  java.io.EOFException
 *  java.io.IOException
 *  java.io.InterruptedIOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.lang.Thread
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.l.ai;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

public final class e
implements i {
    private final byte[] a;
    private final g b;
    private final long c;
    private long d;
    private byte[] e;
    private int f;
    private int g;

    public e(g g2, long l2, long l3) {
        this.b = g2;
        this.d = l2;
        this.c = l3;
        this.e = new byte[65536];
        this.a = new byte[4096];
    }

    private int a(byte[] arrby, int n2, int n3, int n4, boolean bl) throws IOException {
        if (!Thread.interrupted()) {
            int n5 = this.b.a(arrby, n2 + n4, n3 - n4);
            if (n5 == -1) {
                if (n4 == 0 && bl) {
                    return -1;
                }
                throw new EOFException();
            }
            return n4 + n5;
        }
        throw new InterruptedIOException();
    }

    private void d(int n2) {
        int n3 = n2 + this.f;
        byte[] arrby = this.e;
        if (n3 > arrby.length) {
            int n4 = ai.a(2 * arrby.length, 65536 + n3, n3 + 524288);
            this.e = Arrays.copyOf((byte[])this.e, (int)n4);
        }
    }

    private int e(int n2) {
        int n3 = Math.min((int)this.g, (int)n2);
        this.f(n3);
        return n3;
    }

    private int e(byte[] arrby, int n2, int n3) {
        int n4 = this.g;
        if (n4 == 0) {
            return 0;
        }
        int n5 = Math.min((int)n4, (int)n3);
        System.arraycopy((Object)this.e, (int)0, (Object)arrby, (int)n2, (int)n5);
        this.f(n5);
        return n5;
    }

    private void f(int n2) {
        int n3;
        this.g = n3 = this.g - n2;
        this.f = 0;
        byte[] arrby = this.e;
        byte[] arrby2 = n3 < arrby.length - 524288 ? new byte[65536 + n3] : arrby;
        System.arraycopy((Object)arrby, (int)n2, (Object)arrby2, (int)0, (int)n3);
        this.e = arrby2;
    }

    private void g(int n2) {
        if (n2 != -1) {
            this.d += (long)n2;
        }
    }

    @Override
    public int a(int n2) throws IOException {
        int n3 = this.e(n2);
        if (n3 == 0) {
            byte[] arrby = this.a;
            n3 = this.a(arrby, 0, Math.min((int)n2, (int)arrby.length), 0, true);
        }
        this.g(n3);
        return n3;
    }

    @Override
    public int a(byte[] arrby, int n2, int n3) throws IOException {
        int n4 = this.e(arrby, n2, n3);
        if (n4 == 0) {
            n4 = this.a(arrby, n2, n3, 0, true);
        }
        this.g(n4);
        return n4;
    }

    @Override
    public void a() {
        this.f = 0;
    }

    public boolean a(int n2, boolean bl) throws IOException {
        int n3 = this.e(n2);
        while (n3 < n2 && n3 != -1) {
            int n4 = Math.min((int)n2, (int)(n3 + this.a.length));
            n3 = this.a(this.a, -n3, n4, n3, bl);
        }
        this.g(n3);
        return n3 != -1;
    }

    @Override
    public boolean a(byte[] arrby, int n2, int n3, boolean bl) throws IOException {
        int n4 = this.e(arrby, n2, n3);
        while (n4 < n3 && n4 != -1) {
            n4 = this.a(arrby, n2, n3, n4, bl);
        }
        this.g(n4);
        return n4 != -1;
    }

    @Override
    public long b() {
        return this.d + (long)this.f;
    }

    @Override
    public void b(int n2) throws IOException {
        this.a(n2, false);
    }

    @Override
    public void b(byte[] arrby, int n2, int n3) throws IOException {
        this.a(arrby, n2, n3, false);
    }

    @Override
    public boolean b(int n2, boolean bl) throws IOException {
        this.d(n2);
        int n3 = this.g - this.f;
        while (n3 < n2) {
            if ((n3 = this.a(this.e, this.f, n2, n3, bl)) == -1) {
                return false;
            }
            this.g = n3 + this.f;
        }
        this.f = n2 + this.f;
        return true;
    }

    @Override
    public boolean b(byte[] arrby, int n2, int n3, boolean bl) throws IOException {
        if (!this.b(n3, bl)) {
            return false;
        }
        System.arraycopy((Object)this.e, (int)(this.f - n3), (Object)arrby, (int)n2, (int)n3);
        return true;
    }

    @Override
    public int c(byte[] arrby, int n2, int n3) throws IOException {
        int n4;
        this.d(n3);
        int n5 = this.g;
        int n6 = this.f;
        int n7 = n5 - n6;
        if (n7 == 0) {
            n4 = this.a(this.e, n6, n3, 0, true);
            if (n4 == -1) {
                return -1;
            }
            this.g = n4 + this.g;
        } else {
            n4 = Math.min((int)n3, (int)n7);
        }
        System.arraycopy((Object)this.e, (int)this.f, (Object)arrby, (int)n2, (int)n4);
        this.f = n4 + this.f;
        return n4;
    }

    @Override
    public long c() {
        return this.d;
    }

    @Override
    public void c(int n2) throws IOException {
        this.b(n2, false);
    }

    @Override
    public long d() {
        return this.c;
    }

    @Override
    public void d(byte[] arrby, int n2, int n3) throws IOException {
        this.b(arrby, n2, n3, false);
    }
}

