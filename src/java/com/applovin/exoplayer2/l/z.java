/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.a
 *  java.lang.Object
 */
package com.applovin.exoplayer2.l;

import com.applovin.exoplayer2.l.a;

public final class z {
    private byte[] a;
    private int b;
    private int c;
    private int d;

    public z(byte[] arrby, int n2, int n3) {
        this.a(arrby, n2, n3);
    }

    private boolean d(int n2) {
        byte[] arrby;
        return 2 <= n2 && n2 < this.b && (arrby = this.a)[n2] == 3 && arrby[n2 - 2] == 0 && arrby[n2 - 1] == 0;
    }

    private int f() {
        int n2 = 0;
        while (!this.b()) {
            ++n2;
        }
        int n3 = (1 << n2) - 1;
        int n4 = 0;
        if (n2 > 0) {
            n4 = this.c(n2);
        }
        return n3 + n4;
    }

    private void g() {
        int n2;
        int n3 = this.c;
        boolean bl = n3 >= 0 && (n3 < (n2 = this.b) || n3 == n2 && this.d == 0);
        a.b((boolean)bl);
    }

    public void a() {
        int n2;
        int n3 = this.d;
        int n4 = 1;
        this.d = n2 = n3 + n4;
        if (n2 == 8) {
            this.d = 0;
            int n5 = this.c;
            if (this.d(n5 + 1)) {
                n4 = 2;
            }
            this.c = n5 + n4;
        }
        this.g();
    }

    public void a(int n2) {
        int n3;
        int n4;
        int n5 = this.c;
        int n6 = n2 / 8;
        this.c = n4 = n5 + n6;
        this.d = n3 = this.d + (n2 - n6 * 8);
        if (n3 > 7) {
            this.c = n4 + 1;
            this.d = n3 - 8;
        }
        while (++n5 <= this.c) {
            if (!this.d(n5)) continue;
            this.c = 1 + this.c;
            n5 += 2;
        }
        this.g();
    }

    public void a(byte[] arrby, int n2, int n3) {
        this.a = arrby;
        this.c = n2;
        this.b = n3;
        this.d = 0;
        this.g();
    }

    public boolean b() {
        boolean bl = (this.a[this.c] & 128 >> this.d) != 0;
        this.a();
        return bl;
    }

    public boolean b(int n2) {
        int n3 = this.c;
        int n4 = n2 / 8;
        int n5 = n3 + n4;
        int n6 = n2 + this.d - n4 * 8;
        if (n6 > 7) {
            ++n5;
            n6 -= 8;
        }
        boolean bl = true;
        while ((n3 += bl) <= n5 && n5 < this.b) {
            if (!this.d(n3)) continue;
            ++n5;
            n3 += 2;
        }
        int n7 = this.b;
        if (n5 >= n7) {
            if (n5 == n7 && n6 == 0) {
                return bl;
            }
            bl = false;
        }
        return bl;
    }

    public int c(int n2) {
        int n3;
        int n4;
        this.d = n2 + this.d;
        int n5 = 0;
        do {
            int n6;
            n4 = this.d;
            n3 = 2;
            if (n4 <= 8) break;
            this.d = n6 = n4 - 8;
            byte[] arrby = this.a;
            int n7 = this.c;
            n5 |= (255 & arrby[n7]) << n6;
            if (!this.d(n7 + 1)) {
                n3 = 1;
            }
            this.c = n7 + n3;
        } while (true);
        byte[] arrby = this.a;
        int n8 = this.c;
        int n9 = (n5 | (255 & arrby[n8]) >> 8 - n4) & -1 >>> 32 - n2;
        if (n4 == 8) {
            this.d = 0;
            if (!this.d(n8 + 1)) {
                n3 = 1;
            }
            this.c = n8 + n3;
        }
        this.g();
        return n9;
    }

    public boolean c() {
        int n2 = this.c;
        int n3 = this.d;
        int n4 = 0;
        while (this.c < this.b && !this.b()) {
            ++n4;
        }
        boolean bl = this.c == this.b;
        this.c = n2;
        this.d = n3;
        boolean bl2 = false;
        if (!bl) {
            boolean bl3 = this.b(1 + n4 * 2);
            bl2 = false;
            if (bl3) {
                bl2 = true;
            }
        }
        return bl2;
    }

    public int d() {
        return this.f();
    }

    public int e() {
        int n2 = this.f();
        int n3 = n2 % 2 == 0 ? -1 : 1;
        return n3 * ((n2 + 1) / 2);
    }
}

