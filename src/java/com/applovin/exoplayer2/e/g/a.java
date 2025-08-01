/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.List
 */
package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

abstract class a {
    public final int a;

    public a(int n2) {
        this.a = n2;
    }

    public static int a(int n2) {
        return 255 & n2 >> 24;
    }

    public static int b(int n2) {
        return n2 & 16777215;
    }

    public static String c(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append((char)(255 & n2 >> 24));
        stringBuilder.append((char)(255 & n2 >> 16));
        stringBuilder.append((char)(255 & n2 >> 8));
        stringBuilder.append((char)(n2 & 255));
        return stringBuilder.toString();
    }

    public String toString() {
        return a.c(this.a);
    }

    static final class a
    extends a {
        public final long b;
        public final List<b> c;
        public final List<a> d;

        public a(int n2, long l2) {
            super(n2);
            this.b = l2;
            this.c = new ArrayList();
            this.d = new ArrayList();
        }

        public void a(a a2) {
            this.d.add((Object)a2);
        }

        public void a(b b2) {
            this.c.add((Object)b2);
        }

        public b d(int n2) {
            int n3 = this.c.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                b b2 = (b)this.c.get(i2);
                if (b2.a != n2) continue;
                return b2;
            }
            return null;
        }

        public a e(int n2) {
            int n3 = this.d.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                a a2 = (a)this.d.get(i2);
                if (a2.a != n2) continue;
                return a2;
            }
            return null;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(a.c(this.a));
            stringBuilder.append(" leaves: ");
            stringBuilder.append(Arrays.toString((Object[])this.c.toArray()));
            stringBuilder.append(" containers: ");
            stringBuilder.append(Arrays.toString((Object[])this.d.toArray()));
            return stringBuilder.toString();
        }
    }

    static final class b
    extends a {
        public final y b;

        public b(int n2, y y2) {
            super(n2);
            this.b = y2;
        }
    }

}

