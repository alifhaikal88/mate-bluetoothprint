/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.Layout
 *  android.text.Layout$Alignment
 *  android.text.SpannableString
 *  android.text.SpannableStringBuilder
 *  android.text.style.ForegroundColorSpan
 *  android.text.style.StyleSpan
 *  android.text.style.UnderlineSpan
 *  com.applovin.exoplayer2.c.f
 *  com.applovin.exoplayer2.l.q
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.i.a;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.a.c;
import com.applovin.exoplayer2.i.a.d;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.i.j;
import com.applovin.exoplayer2.i.k;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class a
extends c {
    private static final int[] a = new int[]{11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] b = new int[]{0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] c = new int[]{-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int[] d = new int[]{32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] e = new int[]{174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] f = new int[]{193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    private static final int[] g = new int[]{195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] h = new boolean[]{false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private final y i = new y();
    private final int j;
    private final int k;
    private final int l;
    private final long m;
    private final ArrayList<a> n = new ArrayList();
    private a o = new a(0, 4);
    private List<com.applovin.exoplayer2.i.a> p;
    private List<com.applovin.exoplayer2.i.a> q;
    private int r;
    private int s;
    private boolean t;
    private boolean u;
    private byte v;
    private byte w;
    private int x = 0;
    private boolean y;
    private long z;

    public a(String string2, int n2, long l2) {
        long l3 = l2 > 0L ? l2 * 1000L : -9223372036854775807L;
        this.m = l3;
        int n3 = "application/x-mp4-cea-608".equals((Object)string2) ? 2 : 3;
        this.j = n3;
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        q.c((String)"Cea608Decoder", (String)"Invalid channel. Defaulting to CC1.");
                        this.l = 0;
                        this.k = 0;
                    } else {
                        this.l = 1;
                        this.k = 1;
                    }
                } else {
                    this.l = 0;
                    this.k = 1;
                }
            } else {
                this.l = 1;
                this.k = 0;
            }
        } else {
            this.l = 0;
            this.k = 0;
        }
        this.a(0);
        this.m();
        this.y = true;
        this.z = -9223372036854775807L;
    }

    private void a(byte by, byte by2) {
        int n2 = a[by & 7];
        boolean bl = (by2 & 32) != 0;
        if (bl) {
            ++n2;
        }
        if (n2 != this.o.d) {
            if (this.r != 1 && !this.o.a()) {
                a a2;
                this.o = a2 = new a(this.r, this.s);
                this.n.add((Object)a2);
            }
            this.o.d = n2;
        }
        boolean bl2 = (by2 & 16) == 16;
        int n3 = by2 & 1;
        boolean bl3 = false;
        if (n3 == 1) {
            bl3 = true;
        }
        int n4 = 7 & by2 >> 1;
        a a3 = this.o;
        int n5 = bl2 ? 8 : n4;
        a3.a(n5, bl3);
        if (bl2) {
            this.o.e = a.b[n4];
        }
    }

    private void a(int n2) {
        int n3 = this.r;
        if (n3 == n2) {
            return;
        }
        this.r = n2;
        if (n2 == 3) {
            for (int i2 = 0; i2 < this.n.size(); ++i2) {
                ((a)this.n.get(i2)).b(n2);
            }
            return;
        }
        this.m();
        if (n3 == 3 || n2 == 1 || n2 == 0) {
            this.p = Collections.emptyList();
        }
    }

    private boolean a(byte by) {
        if (a.h(by)) {
            this.x = a.i(by);
        }
        return this.x == this.l;
    }

    private boolean a(boolean bl, byte by, byte by2) {
        if (bl && a.j(by)) {
            if (this.u && this.v == by && this.w == by2) {
                this.u = false;
                return true;
            }
            this.u = true;
            this.v = by;
            this.w = by2;
            return false;
        }
        this.u = false;
        return false;
    }

    private void b(byte by) {
        this.o.a(' ');
        boolean bl = (by & 1) == 1;
        int n2 = 7 & by >> 1;
        this.o.a(n2, bl);
    }

    private void b(byte by, byte by2) {
        if (a.k(by)) {
            this.y = false;
            return;
        }
        if (a.l(by)) {
            if (by2 != 32 && by2 != 47) {
                switch (by2) {
                    default: {
                        switch (by2) {
                            default: {
                                return;
                            }
                            case 42: 
                            case 43: {
                                this.y = false;
                                return;
                            }
                            case 41: 
                        }
                    }
                    case 37: 
                    case 38: 
                    case 39: 
                }
            }
            this.y = true;
        }
    }

    private void b(int n2) {
        this.s = n2;
        this.o.c(n2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void c(byte by) {
        if (by != 32) {
            if (by != 41) {
                switch (by) {
                    default: {
                        int n2 = this.r;
                        if (n2 == 0) {
                            return;
                        }
                        if (by != 33) {
                            switch (by) {
                                default: {
                                    return;
                                }
                                case 47: {
                                    this.p = this.l();
                                    this.m();
                                    return;
                                }
                                case 46: {
                                    this.m();
                                    return;
                                }
                                case 45: {
                                    if (n2 != 1 || this.o.a()) return;
                                    this.o.c();
                                    return;
                                }
                                case 44: {
                                    this.p = Collections.emptyList();
                                    int n3 = this.r;
                                    if (n3 != 1 && n3 != 3) return;
                                    this.m();
                                    return;
                                }
                            }
                        }
                        this.o.b();
                        return;
                    }
                    case 39: {
                        this.a(1);
                        this.b(4);
                        return;
                    }
                    case 38: {
                        this.a(1);
                        this.b(3);
                        return;
                    }
                    case 37: 
                }
                this.a(1);
                this.b(2);
                return;
            }
            this.a(3);
            return;
        }
        this.a(2);
    }

    private static boolean c(byte by, byte by2) {
        return (by & 247) == 17 && (by2 & 240) == 48;
    }

    private static char d(byte by) {
        int n2 = -32 + (by & 127);
        return (char)d[n2];
    }

    private static boolean d(byte by, byte by2) {
        return (by & 246) == 18 && (by2 & 224) == 32;
    }

    private static char e(byte by) {
        int n2 = by & 15;
        return (char)e[n2];
    }

    private static char e(byte by, byte by2) {
        if ((by & 1) == 0) {
            return a.f(by2);
        }
        return a.g(by2);
    }

    private static char f(byte by) {
        int n2 = by & 31;
        return (char)f[n2];
    }

    private static boolean f(byte by, byte by2) {
        return (by & 247) == 17 && (by2 & 240) == 32;
    }

    private static char g(byte by) {
        int n2 = by & 31;
        return (char)g[n2];
    }

    private static boolean g(byte by, byte by2) {
        return (by & 240) == 16 && (by2 & 192) == 64;
    }

    private static boolean h(byte by) {
        return (by & 224) == 0;
    }

    private static boolean h(byte by, byte by2) {
        return (by & 247) == 23 && by2 >= 33 && by2 <= 35;
    }

    private static int i(byte by) {
        return 1 & by >> 3;
    }

    private static boolean i(byte by, byte by2) {
        return (by & 246) == 20 && (by2 & 240) == 32;
    }

    private static boolean j(byte by) {
        return (by & 240) == 16;
    }

    private static boolean k(byte by) {
        return 1 <= by && by <= 15;
    }

    private List<com.applovin.exoplayer2.i.a> l() {
        int n2 = this.n.size();
        ArrayList arrayList = new ArrayList(n2);
        int n3 = 0;
        int n4 = 2;
        for (int i2 = 0; i2 < n2; ++i2) {
            com.applovin.exoplayer2.i.a a2 = ((a)this.n.get(i2)).d(Integer.MIN_VALUE);
            arrayList.add((Object)a2);
            if (a2 == null) continue;
            n4 = Math.min((int)n4, (int)a2.j);
        }
        ArrayList arrayList2 = new ArrayList(n2);
        while (n3 < n2) {
            com.applovin.exoplayer2.i.a a3 = (com.applovin.exoplayer2.i.a)arrayList.get(n3);
            if (a3 != null) {
                if (a3.j != n4) {
                    a3 = com.applovin.exoplayer2.l.a.b(((a)this.n.get(n3)).d(n4));
                }
                arrayList2.add((Object)a3);
            }
            ++n3;
        }
        return arrayList2;
    }

    private static boolean l(byte by) {
        return (by & 247) == 20;
    }

    private void m() {
        this.o.a(this.r);
        this.n.clear();
        this.n.add((Object)this.o);
    }

    private boolean n() {
        long l2 = this.m LCMP -9223372036854775807L;
        boolean bl = false;
        if (l2 != false) {
            if (this.z == -9223372036854775807L) {
                return false;
            }
            long l3 = this.k() - this.z LCMP this.m;
            bl = false;
            if (l3 >= 0) {
                bl = true;
            }
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    protected void a(j j2) {
        int n2;
        int n3;
        int n4;
        ByteBuffer byteBuffer = com.applovin.exoplayer2.l.a.b(j2.b);
        this.i.a(byteBuffer.array(), byteBuffer.limit());
        boolean bl = false;
        while ((n4 = this.i.a()) >= (n2 = this.j)) {
            boolean[] arrbl;
            int n5 = n2 == 2 ? -4 : (int)((byte)this.i.h());
            int n6 = this.i.h();
            int n7 = this.i.h();
            if ((n5 & 2) != 0 || (n5 & 1) != this.k) continue;
            byte by = (byte)(n6 & 127);
            byte by2 = (byte)(n7 & 127);
            if (by == 0 && by2 == 0) continue;
            boolean bl2 = this.t;
            boolean bl3 = (n5 & 4) == 4 && (arrbl = h)[n6] && arrbl[n7];
            this.t = bl3;
            if (this.a(bl3, by, by2)) continue;
            if (!this.t) {
                if (!bl2) continue;
                this.m();
            } else {
                this.b(by, by2);
                if (!this.y || !this.a(by)) continue;
                if (a.h(by)) {
                    if (a.c(by, by2)) {
                        this.o.a(a.e(by2));
                    } else if (a.d(by, by2)) {
                        this.o.b();
                        this.o.a(a.e(by, by2));
                    } else if (a.f(by, by2)) {
                        this.b(by2);
                    } else if (a.g(by, by2)) {
                        this.a(by, by2);
                    } else if (a.h(by, by2)) {
                        this.o.f = by2 - 32;
                    } else if (a.i(by, by2)) {
                        this.c(by2);
                    }
                } else {
                    this.o.a(a.d(by));
                    if ((by2 & 224) != 0) {
                        this.o.a(a.d(by2));
                    }
                }
            }
            bl = true;
        }
        if (bl && ((n3 = this.r) == 1 || n3 == 3)) {
            this.p = this.l();
            this.z = this.k();
        }
    }

    @Override
    public /* synthetic */ Object b() throws com.applovin.exoplayer2.c.f {
        return this.e();
    }

    @Override
    public void c() {
        super.c();
        this.p = null;
        this.q = null;
        this.a(0);
        this.b(4);
        this.m();
        this.t = false;
        this.u = false;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = true;
        this.z = -9223372036854775807L;
    }

    @Override
    public void d() {
    }

    @Override
    public k e() throws h {
        k k2;
        k k3 = super.e();
        if (k3 != null) {
            return k3;
        }
        if (this.n() && (k2 = this.j()) != null) {
            this.p = Collections.emptyList();
            this.z = -9223372036854775807L;
            f f2 = this.g();
            k2.a(this.k(), f2, Long.MAX_VALUE);
            return k2;
        }
        return null;
    }

    @Override
    protected boolean f() {
        return this.p != this.q;
    }

    @Override
    protected f g() {
        List<com.applovin.exoplayer2.i.a> list = this.p;
        this.q = list;
        return new d(com.applovin.exoplayer2.l.a.b(list));
    }

    private static final class com.applovin.exoplayer2.i.a.a$a {
        private final List<a> a = new ArrayList();
        private final List<SpannableString> b = new ArrayList();
        private final StringBuilder c = new StringBuilder();
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;

        public com.applovin.exoplayer2.i.a.a$a(int n2, int n3) {
            this.a(n2);
            this.h = n3;
        }

        private static void a(SpannableStringBuilder spannableStringBuilder, int n2, int n3) {
            spannableStringBuilder.setSpan((Object)new UnderlineSpan(), n2, n3, 33);
        }

        private static void a(SpannableStringBuilder spannableStringBuilder, int n2, int n3, int n4) {
            if (n4 == -1) {
                return;
            }
            spannableStringBuilder.setSpan((Object)new ForegroundColorSpan(n4), n2, n3, 33);
        }

        private static void b(SpannableStringBuilder spannableStringBuilder, int n2, int n3) {
            spannableStringBuilder.setSpan((Object)new StyleSpan(2), n2, n3, 33);
        }

        private SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)this.c);
            int n2 = spannableStringBuilder.length();
            int n3 = 0;
            int n4 = -1;
            int n5 = -1;
            int n6 = 0;
            int n7 = -1;
            int n8 = -1;
            boolean bl = false;
            while (n3 < this.a.size()) {
                int n9;
                int n10;
                a a2 = (a)this.a.get(n3);
                boolean bl2 = a2.b;
                int n11 = a2.a;
                if (n11 != 8) {
                    boolean bl3 = n11 == 7;
                    if (n11 != 7) {
                        n8 = c[n11];
                    }
                    bl = bl3;
                }
                if ((n9 = a2.c) == (n10 = ++n3 < this.a.size() ? ((a)this.a.get((int)n3)).c : n2)) continue;
                if (n4 != -1 && !bl2) {
                    com.applovin.exoplayer2.i.a.a$a.a(spannableStringBuilder, n4, n9);
                    n4 = -1;
                } else if (n4 == -1 && bl2) {
                    n4 = n9;
                }
                if (n5 != -1 && !bl) {
                    com.applovin.exoplayer2.i.a.a$a.b(spannableStringBuilder, n5, n9);
                    n5 = -1;
                } else if (n5 == -1 && bl) {
                    n5 = n9;
                }
                if (n8 == n7) continue;
                com.applovin.exoplayer2.i.a.a$a.a(spannableStringBuilder, n6, n9, n7);
                n7 = n8;
                n6 = n9;
            }
            if (n4 != -1 && n4 != n2) {
                com.applovin.exoplayer2.i.a.a$a.a(spannableStringBuilder, n4, n2);
            }
            if (n5 != -1 && n5 != n2) {
                com.applovin.exoplayer2.i.a.a$a.b(spannableStringBuilder, n5, n2);
            }
            if (n6 != n2) {
                com.applovin.exoplayer2.i.a.a$a.a(spannableStringBuilder, n6, n2, n7);
            }
            return new SpannableString((CharSequence)spannableStringBuilder);
        }

        public void a(char c2) {
            if (this.c.length() < 32) {
                this.c.append(c2);
            }
        }

        public void a(int n2) {
            this.g = n2;
            this.a.clear();
            this.b.clear();
            this.c.setLength(0);
            this.d = 15;
            this.e = 0;
            this.f = 0;
        }

        public void a(int n2, boolean bl) {
            this.a.add((Object)new a(n2, bl, this.c.length()));
        }

        public boolean a() {
            return this.a.isEmpty() && this.b.isEmpty() && this.c.length() == 0;
        }

        public void b() {
            int n2 = this.c.length();
            if (n2 > 0) {
                this.c.delete(n2 - 1, n2);
                for (int i2 = -1 + this.a.size(); i2 >= 0; --i2) {
                    a a2 = (a)this.a.get(i2);
                    if (a2.c != n2) break;
                    a2.c = -1 + a2.c;
                }
            }
        }

        public void b(int n2) {
            this.g = n2;
        }

        public void c() {
            this.b.add((Object)this.d());
            this.c.setLength(0);
            this.a.clear();
            int n2 = Math.min((int)this.h, (int)this.d);
            while (this.b.size() >= n2) {
                this.b.remove(0);
            }
        }

        public void c(int n2) {
            this.h = n2;
        }

        /*
         * Enabled aggressive block sorting
         */
        public com.applovin.exoplayer2.i.a d(int n2) {
            float f2;
            int n3 = this.e + this.f;
            int n4 = 32 - n3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < this.b.size(); ++i2) {
                spannableStringBuilder.append(ai.a((CharSequence)this.b.get(i2), n4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(ai.a((CharSequence)this.d(), n4));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int n5 = n4 - spannableStringBuilder.length();
            int n6 = n3 - n5;
            if (n2 == Integer.MIN_VALUE) {
                n2 = this.g == 2 && (Math.abs((int)n6) < 3 || n5 < 0) ? 1 : (this.g == 2 && n6 > 0 ? 2 : 0);
            }
            if (n2 != 1) {
                if (n2 == 2) {
                    n3 = 32 - n5;
                }
                f2 = 0.1f + 0.8f * ((float)n3 / 32.0f);
            } else {
                f2 = 0.5f;
            }
            int n7 = this.d;
            if (n7 > 7) {
                n7 = -2 + (n7 - 15);
                return new a.a().a((CharSequence)spannableStringBuilder).a(Layout.Alignment.ALIGN_NORMAL).a(n7, 1).a(f2).b(n2).e();
            }
            if (this.g != 1) return new a.a().a((CharSequence)spannableStringBuilder).a(Layout.Alignment.ALIGN_NORMAL).a(n7, 1).a(f2).b(n2).e();
            n7 -= this.h - 1;
            return new a.a().a((CharSequence)spannableStringBuilder).a(Layout.Alignment.ALIGN_NORMAL).a(n7, 1).a(f2).b(n2).e();
        }

        private static class a {
            public final int a;
            public final boolean b;
            public int c;

            public a(int n2, boolean bl, int n3) {
                this.a = n2;
                this.b = bl;
                this.c = n3;
            }
        }

    }

}

