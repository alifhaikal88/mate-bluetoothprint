/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.e.e.b
 *  com.applovin.exoplayer2.e.e.c
 *  com.applovin.exoplayer2.e.i
 *  java.io.IOException
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayDeque
 */
package com.applovin.exoplayer2.e.e;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.e.b;
import com.applovin.exoplayer2.e.e.c;
import com.applovin.exoplayer2.e.e.f;
import com.applovin.exoplayer2.e.i;
import java.io.IOException;
import java.util.ArrayDeque;

final class a
implements c {
    private final byte[] a = new byte[8];
    private final ArrayDeque<a> b = new ArrayDeque();
    private final f c = new f();
    private b d;
    private int e;
    private int f;
    private long g;

    private long a(i i2, int n2) throws IOException {
        byte[] arrby = this.a;
        i2.b(arrby, 0, n2);
        long l2 = 0L;
        for (int i3 = 0; i3 < n2; ++i3) {
            l2 = l2 << 8 | (long)(255 & this.a[i3]);
        }
        return l2;
    }

    private double b(i i2, int n2) throws IOException {
        long l2 = this.a(i2, n2);
        if (n2 == 4) {
            return Float.intBitsToFloat((int)((int)l2));
        }
        return Double.longBitsToDouble((long)l2);
    }

    private long b(i i2) throws IOException {
        i2.a();
        do {
            int n2;
            i2.d(this.a, 0, 4);
            int n3 = f.a(this.a[0]);
            if (n3 != -1 && n3 <= 4 && this.d.b(n2 = (int)f.a(this.a, n3, false))) {
                i2.b(n3);
                return n2;
            }
            i2.b(1);
        } while (true);
    }

    private static String c(i i2, int n2) throws IOException {
        if (n2 == 0) {
            return "";
        }
        byte[] arrby = new byte[n2];
        i2.b(arrby, 0, n2);
        while (n2 > 0 && arrby[n2 - 1] == 0) {
            --n2;
        }
        return new String(arrby, 0, n2);
    }

    public void a() {
        this.e = 0;
        this.b.clear();
        this.c.a();
    }

    public void a(b b2) {
        this.d = b2;
    }

    public boolean a(i i2) throws IOException {
        com.applovin.exoplayer2.l.a.a(this.d);
        do {
            int n2;
            a a2;
            if ((a2 = (a)this.b.peek()) != null && i2.c() >= a2.b) {
                this.d.c(((a)this.b.pop()).a);
                return true;
            }
            if (this.e == 0) {
                long l2 = this.c.a(i2, true, false, 4);
                if (l2 == -2L) {
                    l2 = this.b(i2);
                }
                if (l2 == -1L) {
                    return false;
                }
                this.f = (int)l2;
                this.e = 1;
            }
            if (this.e == 1) {
                this.g = this.c.a(i2, false, true, 8);
                this.e = 2;
            }
            if ((n2 = this.d.a(this.f)) != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (n2 != 3) {
                            if (n2 != 4) {
                                if (n2 == 5) {
                                    long l3 = this.g;
                                    if (l3 != 4L && l3 != 8L) {
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("Invalid float size: ");
                                        stringBuilder.append(this.g);
                                        throw ai.b((String)stringBuilder.toString(), null);
                                    }
                                    this.d.a(this.f, this.b(i2, (int)l3));
                                    this.e = 0;
                                    return true;
                                }
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Invalid element type ");
                                stringBuilder.append(n2);
                                throw ai.b((String)stringBuilder.toString(), null);
                            }
                            this.d.a(this.f, (int)this.g, i2);
                            this.e = 0;
                            return true;
                        }
                        long l4 = this.g;
                        if (l4 <= Integer.MAX_VALUE) {
                            this.d.a(this.f, a.c(i2, (int)l4));
                            this.e = 0;
                            return true;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("String element size: ");
                        stringBuilder.append(this.g);
                        throw ai.b((String)stringBuilder.toString(), null);
                    }
                    long l5 = this.g;
                    if (l5 <= 8L) {
                        this.d.a(this.f, this.a(i2, (int)l5));
                        this.e = 0;
                        return true;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid integer size: ");
                    stringBuilder.append(this.g);
                    throw ai.b((String)stringBuilder.toString(), null);
                }
                long l6 = i2.c();
                long l7 = l6 + this.g;
                this.b.push((Object)new a(this.f, l7));
                this.d.a(this.f, l6, this.g);
                this.e = 0;
                return true;
            }
            i2.b((int)this.g);
            this.e = 0;
        } while (true);
    }

    private static final class a {
        private final int a;
        private final long b;

        private a(int n2, long l2) {
            this.a = n2;
            this.b = l2;
        }
    }

}

