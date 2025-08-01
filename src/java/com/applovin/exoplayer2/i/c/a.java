/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  com.applovin.exoplayer2.i.d
 *  com.applovin.exoplayer2.i.f
 *  com.applovin.exoplayer2.i.h
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.y
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 *  java.util.zip.Inflater
 */
package com.applovin.exoplayer2.i.c;

import android.graphics.Bitmap;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.c.b;
import com.applovin.exoplayer2.i.d;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.zip.Inflater;

public final class a
extends d {
    private final y a = new y();
    private final y b = new y();
    private final a c = new a();
    private Inflater d;

    public a() {
        super("PgsDecoder");
    }

    private static com.applovin.exoplayer2.i.a a(y y2, a a2) {
        com.applovin.exoplayer2.i.a a3;
        int n2 = y2.b();
        int n3 = y2.h();
        int n4 = y2.i();
        int n5 = n4 + y2.c();
        if (n5 > n2) {
            y2.d(n2);
            return null;
        }
        if (n3 != 128) {
            switch (n3) {
                default: {
                    a3 = null;
                    break;
                }
                case 22: {
                    a2.c(y2, n4);
                    a3 = null;
                    break;
                }
                case 21: {
                    a2.b(y2, n4);
                    a3 = null;
                    break;
                }
                case 20: {
                    a2.a(y2, n4);
                    a3 = null;
                    break;
                }
            }
        } else {
            a3 = a2.a();
            a2.b();
        }
        y2.d(n5);
        return a3;
    }

    private void a(y y2) {
        if (y2.a() > 0 && y2.f() == 120) {
            if (this.d == null) {
                this.d = new Inflater();
            }
            if (ai.a((y)y2, (y)this.b, (Inflater)this.d)) {
                y2.a(this.b.d(), this.b.b());
            }
        }
    }

    protected f a(byte[] arrby, int n2, boolean bl) throws h {
        this.a.a(arrby, n2);
        this.a(this.a);
        this.c.b();
        ArrayList arrayList = new ArrayList();
        while (this.a.a() >= 3) {
            com.applovin.exoplayer2.i.a a2 = a.a(this.a, this.c);
            if (a2 == null) continue;
            arrayList.add((Object)a2);
        }
        return new b((List<com.applovin.exoplayer2.i.a>)Collections.unmodifiableList((List)arrayList));
    }

    private static final class a {
        private final y a = new y();
        private final int[] b = new int[256];
        private boolean c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;

        private void a(y y2, int n2) {
            if (n2 % 5 != 2) {
                return;
            }
            y2.e(2);
            Arrays.fill((int[])this.b, (int)0);
            int n3 = n2 / 5;
            int n4 = 0;
            while (n4 < n3) {
                int n5 = y2.h();
                int n6 = y2.h();
                int n7 = y2.h();
                int n8 = y2.h();
                int n9 = y2.h();
                double d2 = n6;
                double d3 = n7 - 128;
                Double.isNaN((double)d3);
                double d4 = 1.402 * d3;
                Double.isNaN((double)d2);
                int n10 = (int)(d4 + d2);
                int n11 = n8 - 128;
                int n12 = n4;
                double d5 = n11;
                Double.isNaN((double)d5);
                double d6 = 0.34414 * d5;
                Double.isNaN((double)d2);
                double d7 = d2 - d6;
                Double.isNaN((double)d3);
                int n13 = (int)(d7 - d3 * 0.71414);
                Double.isNaN((double)d5);
                double d8 = d5 * 1.772;
                Double.isNaN((double)d2);
                int n14 = (int)(d2 + d8);
                this.b[n5] = n9 << 24 | ai.a((int)n10, (int)0, (int)255) << 16 | ai.a((int)n13, (int)0, (int)255) << 8 | ai.a((int)n14, (int)0, (int)255);
                n4 = n12 + 1;
            }
            this.c = true;
        }

        private void b(y y2, int n2) {
            int n3;
            int n4;
            if (n2 < 4) {
                return;
            }
            y2.e(3);
            boolean bl = (128 & y2.h()) != 0;
            int n5 = n2 - 4;
            if (bl) {
                if (n5 < 7) {
                    return;
                }
                int n6 = y2.m();
                if (n6 < 4) {
                    return;
                }
                this.h = y2.i();
                this.i = y2.i();
                this.a.a(n6 - 4);
                n5 -= 7;
            }
            if ((n3 = this.a.c()) < (n4 = this.a.b()) && n5 > 0) {
                int n7 = Math.min((int)n5, (int)(n4 - n3));
                y2.a(this.a.d(), n3, n7);
                this.a.d(n3 + n7);
            }
        }

        private void c(y y2, int n2) {
            if (n2 < 19) {
                return;
            }
            this.d = y2.i();
            this.e = y2.i();
            y2.e(11);
            this.f = y2.i();
            this.g = y2.i();
        }

        /*
         * Enabled aggressive block sorting
         */
        public com.applovin.exoplayer2.i.a a() {
            if (this.d == 0) return null;
            if (this.e == 0) return null;
            if (this.h == 0) return null;
            if (this.i == 0) return null;
            if (this.a.b() == 0) return null;
            if (this.a.c() != this.a.b()) return null;
            if (!this.c) {
                return null;
            }
            this.a.d(0);
            int n2 = this.h * this.i;
            int[] arrn = new int[n2];
            int n3 = 0;
            do {
                int n4;
                if (n3 >= n2) {
                    Bitmap bitmap = Bitmap.createBitmap((int[])arrn, (int)this.h, (int)this.i, (Bitmap.Config)Bitmap.Config.ARGB_8888);
                    return new a.a().a(bitmap).a((float)this.f / (float)this.d).b(0).a((float)this.g / (float)this.e, 0).a(0).b((float)this.h / (float)this.d).c((float)this.i / (float)this.e).e();
                }
                int n5 = this.a.h();
                if (n5 != 0) {
                    n4 = n3 + 1;
                    arrn[n3] = this.b[n5];
                } else {
                    int n6 = this.a.h();
                    if (n6 == 0) continue;
                    int n7 = (n6 & 64) == 0 ? n6 & 63 : (n6 & 63) << 8 | this.a.h();
                    int n8 = (n6 & 128) == 0 ? 0 : this.b[this.a.h()];
                    n4 = n7 + n3;
                    Arrays.fill((int[])arrn, (int)n3, (int)n4, (int)n8);
                }
                n3 = n4;
            } while (true);
        }

        public void b() {
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.a.a(0);
            this.c = false;
        }
    }

}

