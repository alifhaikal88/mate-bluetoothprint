/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.l.a;

public final class y {
    private final byte[] a;
    private final int b;
    private int c;
    private int d;

    public y(byte[] arrby) {
        this.a = arrby;
        this.b = arrby.length;
    }

    private void c() {
        int n2;
        int n3 = this.c;
        boolean bl = n3 >= 0 && (n3 < (n2 = this.b) || n3 == n2 && this.d == 0);
        a.b(bl);
    }

    public int a(int n2) {
        int n3;
        int n4 = this.c;
        byte[] arrby = this.a;
        int n5 = n4 + 1;
        int n6 = (255 & arrby[n4]) >> this.d & 255 >> 8 - n3;
        for (n3 = java.lang.Math.min((int)n2, (int)(8 - this.d)); n3 < n2; n3 += 8) {
            byte[] arrby2 = this.a;
            int n7 = n5 + 1;
            n6 |= (255 & arrby2[n5]) << n3;
            n5 = n7;
        }
        int n8 = n6 & -1 >>> 32 - n2;
        this.b(n2);
        return n8;
    }

    public boolean a() {
        boolean bl = (1 & (255 & this.a[this.c]) >> this.d) == 1;
        this.b(1);
        return bl;
    }

    public int b() {
        return 8 * this.c + this.d;
    }

    public void b(int n2) {
        int n3;
        int n4;
        int n5 = n2 / 8;
        this.c = n4 = n5 + this.c;
        this.d = n3 = this.d + (n2 - n5 * 8);
        if (n3 > 7) {
            this.c = n4 + 1;
            this.d = n3 - 8;
        }
        this.c();
    }
}

