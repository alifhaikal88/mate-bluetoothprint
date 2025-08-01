/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.System
 *  java.util.NoSuchElementException
 */
package com.applovin.exoplayer2.f;

import java.util.NoSuchElementException;

final class f {
    private int a = 0;
    private int b = -1;
    private int c = 0;
    private int[] d;
    private int e;

    public f() {
        int[] arrn = new int[16];
        this.d = arrn;
        this.e = -1 + arrn.length;
    }

    private void d() {
        int[] arrn = this.d;
        int n2 = arrn.length << 1;
        if (n2 >= 0) {
            int[] arrn2 = new int[n2];
            int n3 = arrn.length;
            int n4 = this.a;
            int n5 = n3 - n4;
            System.arraycopy((Object)arrn, (int)n4, (Object)arrn2, (int)0, (int)n5);
            System.arraycopy((Object)this.d, (int)0, (Object)arrn2, (int)n5, (int)n4);
            this.a = 0;
            this.b = -1 + this.c;
            this.d = arrn2;
            this.e = -1 + arrn2.length;
            return;
        }
        throw new IllegalStateException();
    }

    public int a() {
        int n2 = this.c;
        if (n2 != 0) {
            int[] arrn = this.d;
            int n3 = this.a;
            int n4 = arrn[n3];
            this.a = n3 + 1 & this.e;
            this.c = n2 - 1;
            return n4;
        }
        throw new NoSuchElementException();
    }

    public void a(int n2) {
        int n3;
        if (this.c == this.d.length) {
            this.d();
        }
        this.b = n3 = 1 + this.b & this.e;
        this.d[n3] = n2;
        this.c = 1 + this.c;
    }

    public boolean b() {
        return this.c == 0;
    }

    public void c() {
        this.a = 0;
        this.b = -1;
        this.c = 0;
    }
}

