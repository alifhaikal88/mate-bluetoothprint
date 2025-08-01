/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.exoplayer2.e.d;

import java.util.List;

final class b {
    public final long a;
    public final List<a> b;

    public b(long l2, List<a> list) {
        this.a = l2;
        this.b = list;
    }

    public com.applovin.exoplayer2.g.f.b a(long l2) {
        long l3;
        long l4;
        long l5;
        if (this.b.size() < 2) {
            return null;
        }
        long l6 = l2;
        long l7 = l4 = (l5 = (l3 = -1L));
        boolean bl = false;
        for (int i2 = -1 + this.b.size(); i2 >= 0; --i2) {
            long l8;
            a a2 = (a)this.b.get(i2);
            boolean bl2 = bl | "video/mp4".equals((Object)a2.a);
            if (i2 == 0) {
                l8 = l6 - a2.d;
                l6 = 0L;
            } else {
                long l9 = l6 - a2.c;
                long l10 = l6;
                l6 = l9;
                l8 = l10;
            }
            if (bl2 && l6 != l8) {
                l7 = l8 - l6;
                l4 = l6;
                bl = false;
            } else {
                bl = bl2;
            }
            if (i2 != 0) continue;
            l3 = l6;
            l5 = l8;
        }
        if (l4 != -1L && l7 != -1L && l3 != -1L) {
            if (l5 == -1L) {
                return null;
            }
            com.applovin.exoplayer2.g.f.b b2 = new com.applovin.exoplayer2.g.f.b(l3, l5, this.a, l4, l7);
            return b2;
        }
        return null;
    }

    public static final class a {
        public final String a;
        public final String b;
        public final long c;
        public final long d;

        public a(String string2, String string3, long l2, long l3) {
            this.a = string2;
            this.b = string3;
            this.c = l2;
            this.d = l3;
        }
    }

}

