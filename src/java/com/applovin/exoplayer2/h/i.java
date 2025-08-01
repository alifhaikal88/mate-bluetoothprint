/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.k.i
 *  com.applovin.exoplayer2.k.l
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.y
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.h;

import android.net.Uri;
import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;
import java.util.List;
import java.util.Map;

final class i
implements com.applovin.exoplayer2.k.i {
    private final com.applovin.exoplayer2.k.i a;
    private final int b;
    private final a c;
    private final byte[] d;
    private int e;

    public i(com.applovin.exoplayer2.k.i i2, int n2, a a2) {
        boolean bl = n2 > 0;
        com.applovin.exoplayer2.l.a.a((boolean)bl);
        this.a = i2;
        this.b = n2;
        this.c = a2;
        this.d = new byte[1];
        this.e = n2;
    }

    private boolean d() throws IOException {
        int n2;
        if (this.a.a(this.d, 0, 1) == -1) {
            return false;
        }
        int n3 = (255 & this.d[0]) << 4;
        if (n3 == 0) {
            return true;
        }
        byte[] arrby = new byte[n3];
        int n4 = 0;
        for (int i2 = n3; i2 > 0; i2 -= n2) {
            n2 = this.a.a(arrby, n4, i2);
            if (n2 == -1) {
                return false;
            }
            n4 += n2;
        }
        while (n3 > 0 && arrby[n3 - 1] == 0) {
            --n3;
        }
        if (n3 > 0) {
            this.c.a(new y(arrby, n3));
        }
        return true;
    }

    public int a(byte[] arrby, int n2, int n3) throws IOException {
        int n4;
        if (this.e == 0) {
            if (this.d()) {
                this.e = this.b;
            } else {
                return -1;
            }
        }
        if ((n4 = this.a.a(arrby, n2, Math.min((int)this.e, (int)n3))) != -1) {
            this.e -= n4;
        }
        return n4;
    }

    public long a(l l2) {
        throw new UnsupportedOperationException();
    }

    public Uri a() {
        return this.a.a();
    }

    public void a(aa aa2) {
        com.applovin.exoplayer2.l.a.b((Object)aa2);
        this.a.a(aa2);
    }

    public Map<String, List<String>> b() {
        return this.a.b();
    }

    public void c() {
        throw new UnsupportedOperationException();
    }

    public static interface a {
        public void a(y var1);
    }

}

