/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.System
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.l.a;
import java.util.Arrays;

final class r {
    public byte[] a;
    public int b;
    private final int c;
    private boolean d;
    private boolean e;

    public r(int n2, int n3) {
        this.c = n2;
        byte[] arrby = new byte[n3 + 3];
        this.a = arrby;
        arrby[2] = 1;
    }

    public void a() {
        this.d = false;
        this.e = false;
    }

    public void a(int n2) {
        boolean bl = this.d;
        boolean bl2 = true;
        a.b(bl ^ bl2);
        if (n2 != this.c) {
            bl2 = false;
        }
        this.d = bl2;
        if (bl2) {
            this.b = 3;
            this.e = false;
        }
    }

    public void a(byte[] arrby, int n2, int n3) {
        if (!this.d) {
            return;
        }
        byte[] arrby2 = this.a;
        int n4 = arrby2.length;
        int n5 = this.b;
        int n6 = n3 - n2;
        if (n4 < n5 + n6) {
            this.a = Arrays.copyOf((byte[])arrby2, (int)(2 * (n5 + n6)));
        }
        System.arraycopy((Object)arrby, (int)n2, (Object)this.a, (int)this.b, (int)n6);
        this.b = n6 + this.b;
    }

    public boolean b() {
        return this.e;
    }

    public boolean b(int n2) {
        if (!this.d) {
            return false;
        }
        this.b -= n2;
        this.d = false;
        this.e = true;
        return true;
    }
}

