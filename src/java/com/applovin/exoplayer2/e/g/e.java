/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  android.util.SparseArray
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.common.base.Function
 *  com.applovin.exoplayer2.e.g.b
 *  com.applovin.exoplayer2.g.b.a
 *  com.applovin.exoplayer2.g.b.c
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.v
 *  java.io.IOException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.ArrayDeque
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 *  java.util.UUID
 */
package com.applovin.exoplayer2.e.g;

import android.util.Pair;
import android.util.SparseArray;
import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.e.c;
import com.applovin.exoplayer2.e.g.a;
import com.applovin.exoplayer2.e.g.e$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.e.g.e$$ExternalSyntheticLambda1;
import com.applovin.exoplayer2.e.g.k;
import com.applovin.exoplayer2.e.g.m;
import com.applovin.exoplayer2.e.g.n;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.r;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class e
implements h {
    public static final l a = e$$ExternalSyntheticLambda1.INSTANCE;
    private static final byte[] b = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final com.applovin.exoplayer2.v c = new v.a().f("application/x-emsg").a();
    private long A;
    private long B;
    private b C;
    private int D;
    private int E;
    private int F;
    private boolean G;
    private j H;
    private x[] I;
    private x[] J;
    private boolean K;
    private final int d;
    private final k e;
    private final List<com.applovin.exoplayer2.v> f;
    private final SparseArray<b> g;
    private final y h;
    private final y i;
    private final y j;
    private final byte[] k;
    private final y l;
    private final ag m;
    private final com.applovin.exoplayer2.g.b.c n;
    private final y o;
    private final ArrayDeque<a.a> p;
    private final ArrayDeque<a> q;
    private final x r;
    private int s;
    private int t;
    private long u;
    private int v;
    private y w;
    private long x;
    private int y;
    private long z;

    public static /* synthetic */ h[] $r8$lambda$-q0GsbEyNeW1bfYlp9ijmJpJOOU() {
        return arrh = new h[]{new e()};
    }

    public e() {
        this(0);
    }

    public e(int n2) {
        this(n2, null);
    }

    public e(int n2, ag ag2) {
        this(n2, ag2, null, (List<com.applovin.exoplayer2.v>)Collections.emptyList());
    }

    public e(int n2, ag ag2, k k2, List<com.applovin.exoplayer2.v> list) {
        this(n2, ag2, k2, list, null);
    }

    public e(int n2, ag ag2, k k2, List<com.applovin.exoplayer2.v> list, x x2) {
        this.d = n2;
        this.m = ag2;
        this.e = k2;
        this.f = Collections.unmodifiableList(list);
        this.r = x2;
        this.n = new com.applovin.exoplayer2.g.b.c();
        this.o = new y(16);
        this.h = new y(com.applovin.exoplayer2.l.v.a);
        this.i = new y(5);
        this.j = new y();
        byte[] arrby = new byte[16];
        this.k = arrby;
        this.l = new y(arrby);
        this.p = new ArrayDeque();
        this.q = new ArrayDeque();
        this.g = new SparseArray();
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.H = j.a;
        this.I = new x[0];
        this.J = new x[0];
    }

    private static int a(int n2) throws ai {
        if (n2 >= 0) {
            return n2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected negative value: ");
        stringBuilder.append(n2);
        throw ai.b((String)stringBuilder.toString(), null);
    }

    private static int a(b b2, int n2, int n3, y y2, int n4) throws ai {
        b b3 = b2;
        y2.d(8);
        int n5 = com.applovin.exoplayer2.e.g.a.b(y2.q());
        k k2 = b3.d.a;
        m m2 = b3.b;
        com.applovin.exoplayer2.e.g.c c2 = com.applovin.exoplayer2.l.ai.a(m2.a);
        m2.h[n2] = y2.w();
        m2.g[n2] = m2.c;
        if ((n5 & 1) != 0) {
            long[] arrl = m2.g;
            arrl[n2] = arrl[n2] + (long)y2.q();
        }
        boolean bl = (n5 & 4) != 0;
        int n6 = c2.d;
        if (bl) {
            n6 = y2.q();
        }
        boolean bl2 = (n5 & 256) != 0;
        boolean bl3 = (n5 & 512) != 0;
        boolean bl4 = (n5 & 1024) != 0;
        boolean bl5 = (n5 & 2048) != 0;
        long[] arrl = k2.h;
        long l2 = 0L;
        if (arrl != null && k2.h.length == 1 && k2.h[0] == l2) {
            l2 = com.applovin.exoplayer2.l.ai.d(com.applovin.exoplayer2.l.ai.a(k2.i)[0], 1000000L, k2.c);
        }
        int[] arrn = m2.i;
        int[] arrn2 = m2.j;
        long[] arrl2 = m2.k;
        boolean[] arrbl = m2.l;
        int n7 = n6;
        boolean bl6 = k2.b == 2 && (n3 & 1) != 0;
        int n8 = n4 + m2.h[n2];
        boolean bl7 = bl6;
        long l3 = k2.c;
        long l4 = l2;
        long l5 = m2.r;
        for (int i2 = n4; i2 < n8; ++i2) {
            boolean bl8;
            int n9;
            boolean bl9;
            boolean bl10;
            boolean bl11;
            int n10;
            boolean bl12;
            int n11 = bl2 ? y2.q() : c2.b;
            int n12 = e.a(n11);
            if (bl3) {
                int n13 = y2.q();
                bl12 = bl2;
                n9 = n13;
            } else {
                bl12 = bl2;
                n9 = c2.c;
            }
            int n14 = e.a(n9);
            if (bl4) {
                int n15 = y2.q();
                bl10 = bl;
                n10 = n15;
            } else if (i2 == 0 && bl) {
                bl10 = bl;
                n10 = n7;
            } else {
                bl10 = bl;
                n10 = c2.d;
            }
            if (bl5) {
                bl11 = bl5;
                int n16 = y2.q();
                bl9 = bl3;
                bl8 = bl4;
                arrn2[i2] = (int)(1000000L * (long)n16 / l3);
            } else {
                bl11 = bl5;
                bl9 = bl3;
                bl8 = bl4;
                arrn2[i2] = 0;
            }
            arrl2[i2] = com.applovin.exoplayer2.l.ai.d(l5, 1000000L, l3) - l4;
            if (!m2.s) {
                arrl2[i2] = arrl2[i2] + b3.d.h;
            }
            arrn[i2] = n14;
            boolean bl13 = (1 & n10 >> 16) == 0 && (!bl7 || i2 == 0);
            arrbl[i2] = bl13;
            long l6 = n12;
            long l7 = l3;
            l5 = l6 + l5;
            b3 = b2;
            bl2 = bl12;
            l3 = l7;
            bl = bl10;
            bl5 = bl11;
            bl3 = bl9;
            bl4 = bl8;
        }
        m2.r = l5;
        return n8;
    }

    private static Pair<Long, c> a(y y2, long l2) throws ai {
        long l3;
        long l4;
        y2.d(8);
        int n2 = com.applovin.exoplayer2.e.g.a.a(y2.q());
        y2.e(4);
        long l5 = y2.o();
        if (n2 == 0) {
            l4 = y2.o();
            l3 = y2.o();
        } else {
            l4 = y2.y();
            l3 = y2.y();
        }
        long l6 = l2 + l3;
        long l7 = l4;
        long l8 = l6;
        long l9 = com.applovin.exoplayer2.l.ai.d(l7, 1000000L, l5);
        y2.e(2);
        int n3 = y2.i();
        int[] arrn = new int[n3];
        long[] arrl = new long[n3];
        long[] arrl2 = new long[n3];
        long[] arrl3 = new long[n3];
        long l10 = l7;
        long l11 = l9;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n4 = y2.q();
            if ((n4 & Integer.MIN_VALUE) == 0) {
                long l12 = y2.o();
                arrn[i2] = n4 & Integer.MAX_VALUE;
                arrl[i2] = l8;
                arrl3[i2] = l11;
                long l13 = l10 + l12;
                long[] arrl4 = arrl2;
                long[] arrl5 = arrl3;
                int n5 = n3;
                int[] arrn2 = arrn;
                long[] arrl6 = arrl;
                long l14 = com.applovin.exoplayer2.l.ai.d(l13, 1000000L, l5);
                arrl4[i2] = l14 - arrl5[i2];
                y2.e(4);
                l8 += (long)arrn2[i2];
                arrn = arrn2;
                arrl3 = arrl5;
                arrl2 = arrl4;
                arrl = arrl6;
                n3 = n5;
                l10 = l13;
                l11 = l14;
                continue;
            }
            throw ai.b((String)"Unhandled indirect reference", null);
        }
        long[] arrl7 = arrl2;
        long[] arrl8 = arrl3;
        int[] arrn3 = arrn;
        long[] arrl9 = arrl;
        return Pair.create((Object)l9, (Object)new c(arrn3, arrl9, arrl7, arrl8));
    }

    private static com.applovin.exoplayer2.d.e a(List<a.b> list) {
        int n2 = list.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < n2; ++i2) {
            UUID uUID;
            byte[] arrby;
            a.b b2 = (a.b)list.get(i2);
            if (b2.a != 1886614376) continue;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if ((uUID = com.applovin.exoplayer2.e.g.h.b(arrby = b2.b.d())) == null) {
                q.c((String)"FragmentedMp4Extractor", (String)"Skipped pssh atom (failed to extract uuid)");
                continue;
            }
            arrayList.add((Object)new e.a(uUID, "video/mp4", arrby));
        }
        if (arrayList == null) {
            return null;
        }
        return new com.applovin.exoplayer2.d.e((List<e.a>)arrayList);
    }

    private com.applovin.exoplayer2.e.g.c a(SparseArray<com.applovin.exoplayer2.e.g.c> sparseArray, int n2) {
        if (sparseArray.size() == 1) {
            return (com.applovin.exoplayer2.e.g.c)sparseArray.valueAt(0);
        }
        return com.applovin.exoplayer2.l.a.b((com.applovin.exoplayer2.e.g.c)sparseArray.get(n2));
    }

    private static b a(SparseArray<b> sparseArray) {
        int n2 = sparseArray.size();
        b b2 = null;
        long l2 = Long.MAX_VALUE;
        for (int i2 = 0; i2 < n2; ++i2) {
            long l3;
            b b3 = (b)sparseArray.valueAt(i2);
            if (!b3.l && b3.f == b3.d.b || b3.l && b3.h == b3.b.e || (l3 = b3.c()) >= l2) continue;
            b2 = b3;
            l2 = l3;
        }
        return b2;
    }

    private static b a(y y2, SparseArray<b> sparseArray, boolean bl) {
        y2.d(8);
        int n2 = com.applovin.exoplayer2.e.g.a.b(y2.q());
        int n3 = y2.q();
        Object object = bl ? sparseArray.valueAt(0) : sparseArray.get(n3);
        b b2 = (b)object;
        if (b2 == null) {
            return null;
        }
        if ((n2 & 1) != 0) {
            long l2;
            b2.b.c = l2 = y2.y();
            b2.b.d = l2;
        }
        com.applovin.exoplayer2.e.g.c c2 = b2.e;
        int n4 = (n2 & 2) != 0 ? -1 + y2.q() : c2.a;
        int n5 = (n2 & 8) != 0 ? y2.q() : c2.b;
        int n6 = (n2 & 16) != 0 ? y2.q() : c2.c;
        int n7 = (n2 & 32) != 0 ? y2.q() : c2.d;
        b2.b.a = new com.applovin.exoplayer2.e.g.c(n4, n5, n6, n7);
        return b2;
    }

    private void a() {
        this.s = 0;
        this.v = 0;
    }

    private void a(long l2) throws ai {
        while (!this.p.isEmpty() && ((a.a)this.p.peek()).b == l2) {
            this.a((a.a)this.p.pop());
        }
        this.a();
    }

    private void a(a.a a2) throws ai {
        if (a2.a == 1836019574) {
            this.b(a2);
            return;
        }
        if (a2.a == 1836019558) {
            this.c(a2);
            return;
        }
        if (!this.p.isEmpty()) {
            ((a.a)this.p.peek()).a(a2);
        }
    }

    private static void a(a.a a2, SparseArray<b> sparseArray, boolean bl, int n2, byte[] arrby) throws ai {
        int n3 = a2.d.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            a.a a3 = (a.a)a2.d.get(i2);
            if (a3.a != 1953653094) continue;
            e.b(a3, sparseArray, bl, n2, arrby);
        }
    }

    private static void a(a.a a2, b b2, int n2) throws ai {
        List<a.b> list = a2.c;
        int n3 = list.size();
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            a.b b3 = (a.b)list.get(i2);
            if (b3.a != 1953658222) continue;
            y y2 = b3.b;
            y2.d(12);
            int n7 = y2.w();
            if (n7 <= 0) continue;
            n6 += n7;
            ++n5;
        }
        b2.h = 0;
        b2.g = 0;
        b2.f = 0;
        b2.b.a(n5, n6);
        int n8 = 0;
        int n9 = 0;
        while (n4 < n3) {
            a.b b4 = (a.b)list.get(n4);
            if (b4.a == 1953658222) {
                int n10 = n8 + 1;
                n9 = e.a(b2, n8, n2, b4.b, n9);
                n8 = n10;
            }
            ++n4;
        }
    }

    private static void a(a.a a2, String string2, m m2) throws ai {
        y y2 = null;
        y y3 = null;
        for (int i2 = 0; i2 < a2.c.size(); ++i2) {
            a.b b2 = (a.b)a2.c.get(i2);
            y y4 = b2.b;
            if (b2.a == 1935828848) {
                y4.d(12);
                if (y4.q() != 1936025959) continue;
                y2 = y4;
                continue;
            }
            if (b2.a != 1936158820) continue;
            y4.d(12);
            if (y4.q() != 1936025959) continue;
            y3 = y4;
        }
        if (y2 != null) {
            if (y3 == null) {
                return;
            }
            y2.d(8);
            int n2 = com.applovin.exoplayer2.e.g.a.a(y2.q());
            y2.e(4);
            if (n2 == 1) {
                y2.e(4);
            }
            if (y2.q() == 1) {
                y3.d(8);
                int n3 = com.applovin.exoplayer2.e.g.a.a(y3.q());
                y3.e(4);
                if (n3 == 1) {
                    if (y3.o() == 0L) {
                        throw ai.a((String)"Variable length description in sgpd found (unsupported)");
                    }
                } else if (n3 >= 2) {
                    y3.e(4);
                }
                if (y3.o() == 1L) {
                    com.applovin.exoplayer2.e.g.l l2;
                    y3.e(1);
                    int n4 = y3.h();
                    int n5 = (n4 & 240) >> 4;
                    int n6 = n4 & 15;
                    boolean bl = y3.h() == 1;
                    if (!bl) {
                        return;
                    }
                    int n7 = y3.h();
                    byte[] arrby = new byte[16];
                    y3.a(arrby, 0, 16);
                    byte[] arrby2 = null;
                    if (n7 == 0) {
                        int n8 = y3.h();
                        arrby2 = new byte[n8];
                        y3.a(arrby2, 0, n8);
                    }
                    byte[] arrby3 = arrby2;
                    m2.m = true;
                    m2.o = l2 = new com.applovin.exoplayer2.e.g.l(bl, string2, n7, arrby, n5, n6, arrby3);
                    return;
                }
                throw ai.a((String)"Entry count in sgpd != 1 (unsupported).");
            }
            throw ai.a((String)"Entry count in sbgp != 1 (unsupported).");
        }
    }

    private void a(a.b b2, long l2) throws ai {
        if (!this.p.isEmpty()) {
            ((a.a)this.p.peek()).a(b2);
            return;
        }
        if (b2.a == 1936286840) {
            Pair<Long, c> pair = e.a(b2.b, l2);
            this.B = (Long)pair.first;
            this.H.a((v)pair.second);
            this.K = true;
            return;
        }
        if (b2.a == 1701671783) {
            this.a(b2.b);
        }
    }

    private static void a(com.applovin.exoplayer2.e.g.l l2, y y2, m m2) throws ai {
        ai ai2;
        int n2 = l2.d;
        y2.d(8);
        int n3 = com.applovin.exoplayer2.e.g.a.b(y2.q());
        int n4 = 1;
        if ((n3 & n4) == n4) {
            y2.e(8);
        }
        int n5 = y2.h();
        int n6 = y2.w();
        if (n6 <= m2.f) {
            int n7;
            if (n5 == 0) {
                boolean[] arrbl = m2.n;
                n7 = 0;
                for (int i2 = 0; i2 < n6; ++i2) {
                    int n8 = y2.h();
                    n7 += n8;
                    boolean bl = n8 > n2;
                    arrbl[i2] = bl;
                }
            } else {
                if (n5 <= n2) {
                    n4 = 0;
                }
                n7 = 0 + n5 * n6;
                Arrays.fill((boolean[])m2.n, (int)0, (int)n6, (boolean)n4);
            }
            Arrays.fill((boolean[])m2.n, (int)n6, (int)m2.f, (boolean)false);
            if (n7 > 0) {
                m2.a(n7);
            }
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Saiz sample count ");
        stringBuilder.append(n6);
        stringBuilder.append(" is greater than fragment sample count");
        stringBuilder.append(m2.f);
        ai2 = ai.b((String)stringBuilder.toString(), null);
        throw ai2;
    }

    private void a(y y2) {
        long l2;
        long l3;
        long l4;
        long l5;
        String string2;
        String string3;
        if (this.I.length == 0) {
            return;
        }
        y2.d(8);
        int n2 = com.applovin.exoplayer2.e.g.a.a(y2.q());
        if (n2 != 0) {
            if (n2 != 1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Skipping unsupported emsg version: ");
                stringBuilder.append(n2);
                q.c((String)"FragmentedMp4Extractor", (String)stringBuilder.toString());
                return;
            }
            long l6 = y2.o();
            l4 = com.applovin.exoplayer2.l.ai.d(y2.y(), 1000000L, l6);
            long l7 = com.applovin.exoplayer2.l.ai.d(y2.o(), 1000L, l6);
            long l8 = y2.o();
            String string4 = com.applovin.exoplayer2.l.a.b(y2.B());
            String string5 = com.applovin.exoplayer2.l.a.b(y2.B());
            string3 = string4;
            l3 = l7;
            l2 = l8;
            string2 = string5;
            l5 = -9223372036854775807L;
        } else {
            String string6 = com.applovin.exoplayer2.l.a.b(y2.B());
            String string7 = com.applovin.exoplayer2.l.a.b(y2.B());
            long l9 = y2.o();
            l5 = com.applovin.exoplayer2.l.ai.d(y2.o(), 1000000L, l9);
            long l10 = this.B;
            long l11 = l10 != -9223372036854775807L ? l10 + l5 : -9223372036854775807L;
            long l12 = com.applovin.exoplayer2.l.ai.d(y2.o(), 1000L, l9);
            long l13 = y2.o();
            string3 = string6;
            l3 = l12;
            string2 = string7;
            l2 = l13;
            l4 = l11;
        }
        byte[] arrby = new byte[y2.a()];
        int n3 = y2.a();
        int n4 = 0;
        y2.a(arrby, 0, n3);
        com.applovin.exoplayer2.g.b.a a2 = new com.applovin.exoplayer2.g.b.a(string3, string2, l3, l2, arrby);
        y y3 = new y(this.n.a(a2));
        int n5 = y3.a();
        for (x x2 : this.I) {
            y3.d(0);
            x2.a(y3, n5);
        }
        if (l4 == -9223372036854775807L) {
            this.q.addLast((Object)new a(l5, n5));
            this.y = n5 + this.y;
            return;
        }
        ag ag2 = this.m;
        if (ag2 != null) {
            l4 = ag2.c(l4);
        }
        x[] arrx = this.I;
        int n6 = arrx.length;
        while (n4 < n6) {
            arrx[n4].a(l4, 1, n5, 0, null);
            ++n4;
        }
    }

    private static void a(y y2, int n2, m m2) throws ai {
        y2.d(n2 + 8);
        int n3 = com.applovin.exoplayer2.e.g.a.b(y2.q());
        if ((n3 & 1) == 0) {
            boolean bl = (n3 & 2) != 0;
            int n4 = y2.w();
            if (n4 == 0) {
                Arrays.fill((boolean[])m2.n, (int)0, (int)m2.f, (boolean)false);
                return;
            }
            if (n4 == m2.f) {
                Arrays.fill((boolean[])m2.n, (int)0, (int)n4, (boolean)bl);
                m2.a(y2.a());
                m2.a(y2);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Senc sample count ");
            stringBuilder.append(n4);
            stringBuilder.append(" is different from fragment sample count");
            stringBuilder.append(m2.f);
            throw ai.b((String)stringBuilder.toString(), null);
        }
        throw ai.a((String)"Overriding TrackEncryptionBox parameters is unsupported.");
    }

    private static void a(y y2, m m2) throws ai {
        int n2;
        y2.d(8);
        int n3 = y2.q();
        if ((1 & com.applovin.exoplayer2.e.g.a.b(n3)) == 1) {
            y2.e(8);
        }
        if ((n2 = y2.w()) == 1) {
            int n4 = com.applovin.exoplayer2.e.g.a.a(n3);
            long l2 = m2.d;
            long l3 = n4 == 0 ? y2.o() : y2.y();
            m2.d = l2 + l3;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected saio entry count: ");
        stringBuilder.append(n2);
        throw ai.b((String)stringBuilder.toString(), null);
    }

    private static void a(y y2, m m2, byte[] arrby) throws ai {
        y2.d(8);
        y2.a(arrby, 0, 16);
        if (!Arrays.equals((byte[])arrby, (byte[])b)) {
            return;
        }
        e.a(y2, 16, m2);
    }

    private static Pair<Integer, com.applovin.exoplayer2.e.g.c> b(y y2) {
        y2.d(12);
        int n2 = y2.q();
        int n3 = -1 + y2.q();
        int n4 = y2.q();
        int n5 = y2.q();
        int n6 = y2.q();
        return Pair.create((Object)n2, (Object)new com.applovin.exoplayer2.e.g.c(n3, n4, n5, n6));
    }

    private void b() {
        int n2;
        x[] arrx = new x[2];
        this.I = arrx;
        x x2 = this.r;
        int n3 = 0;
        if (x2 != null) {
            arrx[0] = x2;
            n2 = 1;
        } else {
            n2 = 0;
        }
        int n4 = 4 & this.d;
        int n5 = 100;
        if (n4 != 0) {
            int n6 = n2 + 1;
            arrx[n2] = this.H.a(n5, 5);
            n2 = n6;
            n5 = 101;
        }
        x[] arrx2 = com.applovin.exoplayer2.l.ai.a(this.I, n2);
        this.I = arrx2;
        int n7 = arrx2.length;
        for (int i2 = 0; i2 < n7; ++i2) {
            arrx2[i2].a(c);
        }
        this.J = new x[this.f.size()];
        while (n3 < this.J.length) {
            j j2 = this.H;
            int n8 = n5 + 1;
            x x3 = j2.a(n5, 3);
            x3.a((com.applovin.exoplayer2.v)this.f.get(n3));
            this.J[n3] = x3;
            ++n3;
            n5 = n8;
        }
    }

    private void b(long l2) {
        while (!this.q.isEmpty()) {
            a a2 = (a)this.q.removeFirst();
            this.y -= a2.b;
            long l3 = l2 + a2.a;
            ag ag2 = this.m;
            if (ag2 != null) {
                l3 = ag2.c(l3);
            }
            for (x x2 : this.I) {
                int n2 = a2.b;
                int n3 = this.y;
                x2.a(l3, 1, n2, n3, null);
            }
        }
    }

    private void b(a.a a2) throws ai {
        int n2;
        k k2 = this.e;
        boolean bl = true;
        boolean bl2 = k2 == null;
        com.applovin.exoplayer2.l.a.b(bl2, "Unexpected moov box.");
        com.applovin.exoplayer2.d.e e2 = e.a(a2.c);
        a.a a3 = com.applovin.exoplayer2.l.a.b(a2.e(1836475768));
        SparseArray sparseArray = new SparseArray();
        int n3 = a3.c.size();
        long l2 = -9223372036854775807L;
        for (int i2 = 0; i2 < n3; ++i2) {
            a.b b2 = (a.b)a3.c.get(i2);
            if (b2.a == 1953654136) {
                Pair<Integer, com.applovin.exoplayer2.e.g.c> pair = e.b(b2.b);
                sparseArray.put(((Integer)pair.first).intValue(), (Object)((com.applovin.exoplayer2.e.g.c)pair.second));
                continue;
            }
            if (b2.a != 1835362404) continue;
            l2 = e.c(b2.b);
        }
        r r2 = new r();
        boolean bl3 = (16 & this.d) != 0;
        e$$ExternalSyntheticLambda0 e$$ExternalSyntheticLambda0 = new e$$ExternalSyntheticLambda0(this);
        List list = com.applovin.exoplayer2.e.g.b.a((a.a)a2, (r)r2, (long)l2, (com.applovin.exoplayer2.d.e)e2, (boolean)bl3, (boolean)false, (Function)e$$ExternalSyntheticLambda0);
        int n4 = list.size();
        int n5 = this.g.size();
        if (n5 == 0) {
            for (n2 = 0; n2 < n4; ++n2) {
                n n6 = (n)list.get(n2);
                k k3 = n6.a;
                b b3 = new b(this.H.a(n2, k3.b), n6, this.a((SparseArray<com.applovin.exoplayer2.e.g.c>)sparseArray, k3.a));
                this.g.put(k3.a, (Object)b3);
                this.A = Math.max((long)this.A, (long)k3.e);
            }
            this.H.a();
            return;
        }
        if (this.g.size() != n4) {
            bl = false;
        }
        com.applovin.exoplayer2.l.a.b(bl);
        while (n2 < n4) {
            n n7 = (n)list.get(n2);
            k k4 = n7.a;
            ((b)this.g.get(k4.a)).a(n7, this.a((SparseArray<com.applovin.exoplayer2.e.g.c>)sparseArray, k4.a));
            ++n2;
        }
    }

    private static void b(a.a a2, SparseArray<b> sparseArray, boolean bl, int n2, byte[] arrby) throws ai {
        a.b b2;
        a.b b3;
        b b4 = e.a(com.applovin.exoplayer2.l.a.b(a2.d((int)1952868452)).b, sparseArray, bl);
        if (b4 == null) {
            return;
        }
        m m2 = b4.b;
        long l2 = m2.r;
        boolean bl2 = m2.s;
        b4.a();
        b4.l = true;
        a.b b5 = a2.d(1952867444);
        if (b5 != null && (n2 & 2) == 0) {
            m2.r = e.d(b5.b);
            m2.s = true;
        } else {
            m2.r = l2;
            m2.s = bl2;
        }
        e.a(a2, b4, n2);
        com.applovin.exoplayer2.e.g.l l3 = b4.d.a.a(com.applovin.exoplayer2.l.a.b(m2.a).a);
        a.b b6 = a2.d(1935763834);
        if (b6 != null) {
            e.a(com.applovin.exoplayer2.l.a.b(l3), b6.b, m2);
        }
        if ((b2 = a2.d(1935763823)) != null) {
            e.a(b2.b, m2);
        }
        if ((b3 = a2.d(1936027235)) != null) {
            e.b(b3.b, m2);
        }
        String string2 = l3 != null ? l3.b : null;
        e.a(a2, string2, m2);
        int n3 = a2.c.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            a.b b7 = (a.b)a2.c.get(i2);
            if (b7.a != 1970628964) continue;
            e.a(b7.b, m2, arrby);
        }
    }

    private static void b(y y2, m m2) throws ai {
        e.a(y2, 0, m2);
    }

    private static boolean b(int n2) {
        return n2 == 1751411826 || n2 == 1835296868 || n2 == 1836476516 || n2 == 1936286840 || n2 == 1937011556 || n2 == 1937011827 || n2 == 1668576371 || n2 == 1937011555 || n2 == 1937011578 || n2 == 1937013298 || n2 == 1937007471 || n2 == 1668232756 || n2 == 1937011571 || n2 == 1952867444 || n2 == 1952868452 || n2 == 1953196132 || n2 == 1953654136 || n2 == 1953658222 || n2 == 1886614376 || n2 == 1935763834 || n2 == 1935763823 || n2 == 1936027235 || n2 == 1970628964 || n2 == 1935828848 || n2 == 1936158820 || n2 == 1701606260 || n2 == 1835362404 || n2 == 1701671783;
        {
        }
    }

    private boolean b(i i2) throws IOException {
        ai ai2;
        long l2;
        if (this.v == 0) {
            if (!i2.a(this.o.d(), 0, 8, true)) {
                return false;
            }
            this.v = 8;
            this.o.d(0);
            this.u = this.o.o();
            this.t = this.o.q();
        }
        if ((l2 = this.u) == 1L) {
            i2.b(this.o.d(), 8, 8);
            this.v = 8 + this.v;
            this.u = this.o.y();
        } else if (l2 == 0L) {
            long l3 = i2.d();
            if (l3 == -1L && !this.p.isEmpty()) {
                l3 = ((a.a)this.p.peek()).b;
            }
            if (l3 != -1L) {
                this.u = l3 - i2.c() + (long)this.v;
            }
        }
        if (this.u >= (long)this.v) {
            int n2;
            long l4 = i2.c() - (long)this.v;
            int n3 = this.t;
            if (!(n3 != 1836019558 && n3 != 1835295092 || this.K)) {
                this.H.a(new v.b(this.A, l4));
                this.K = true;
            }
            if (this.t == 1836019558) {
                int n4 = this.g.size();
                for (int i3 = 0; i3 < n4; ++i3) {
                    m m2 = ((b)this.g.valueAt((int)i3)).b;
                    m2.b = l4;
                    m2.d = l4;
                    m2.c = l4;
                }
            }
            if ((n2 = this.t) == 1835295092) {
                this.C = null;
                this.x = l4 + this.u;
                this.s = 2;
                return true;
            }
            if (e.c(n2)) {
                long l5 = i2.c() + this.u - 8L;
                this.p.push((Object)new a.a(this.t, l5));
                if (this.u == (long)this.v) {
                    this.a(l5);
                    return true;
                }
                this.a();
                return true;
            }
            if (e.b(this.t)) {
                if (this.v == 8) {
                    long l6 = this.u;
                    if (l6 <= Integer.MAX_VALUE) {
                        y y2 = new y((int)l6);
                        System.arraycopy((Object)this.o.d(), (int)0, (Object)y2.d(), (int)0, (int)8);
                        this.w = y2;
                        this.s = 1;
                        return true;
                    }
                    throw ai.a((String)"Leaf atom with length > 2147483647 (unsupported).");
                }
                throw ai.a((String)"Leaf atom defines extended atom size (unsupported).");
            }
            if (this.u <= Integer.MAX_VALUE) {
                this.w = null;
                this.s = 1;
                return true;
            }
            throw ai.a((String)"Skipping atom with length > 2147483647 (unsupported).");
        }
        ai2 = ai.a((String)"Atom size less than header length (unsupported).");
        throw ai2;
    }

    private static long c(y y2) {
        y2.d(8);
        if (com.applovin.exoplayer2.e.g.a.a(y2.q()) == 0) {
            return y2.o();
        }
        return y2.y();
    }

    private void c(a.a a2) throws ai {
        SparseArray<b> sparseArray = this.g;
        k k2 = this.e;
        int n2 = 0;
        boolean bl = k2 != null;
        e.a(a2, sparseArray, bl, this.d, this.k);
        com.applovin.exoplayer2.d.e e2 = e.a(a2.c);
        if (e2 != null) {
            int n3 = this.g.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                ((b)this.g.valueAt(i2)).a(e2);
            }
        }
        if (this.z != -9223372036854775807L) {
            int n4 = this.g.size();
            while (n2 < n4) {
                ((b)this.g.valueAt(n2)).a(this.z);
                ++n2;
            }
            this.z = -9223372036854775807L;
        }
    }

    private void c(i i2) throws IOException {
        int n2 = (int)this.u - this.v;
        y y2 = this.w;
        if (y2 != null) {
            i2.b(y2.d(), 8, n2);
            this.a(new a.b(this.t, y2), i2.c());
        } else {
            i2.b(n2);
        }
        this.a(i2.c());
    }

    private static boolean c(int n2) {
        return n2 == 1836019574 || n2 == 1953653099 || n2 == 1835297121 || n2 == 1835626086 || n2 == 1937007212 || n2 == 1836019558 || n2 == 1953653094 || n2 == 1836475768 || n2 == 1701082227;
        {
        }
    }

    private static long d(y y2) {
        y2.d(8);
        if (com.applovin.exoplayer2.e.g.a.a(y2.q()) == 1) {
            return y2.y();
        }
        return y2.o();
    }

    private void d(i i2) throws IOException {
        ai ai2;
        int n2 = this.g.size();
        long l2 = Long.MAX_VALUE;
        b b2 = null;
        for (int i3 = 0; i3 < n2; ++i3) {
            m m2 = ((b)this.g.valueAt((int)i3)).b;
            if (!m2.q || m2.d >= l2) continue;
            l2 = m2.d;
            b2 = (b)this.g.valueAt(i3);
        }
        if (b2 == null) {
            this.s = 3;
            return;
        }
        int n3 = (int)(l2 - i2.c());
        if (n3 >= 0) {
            i2.b(n3);
            b2.b.a(i2);
            return;
        }
        ai2 = ai.b((String)"Offset to encryption data was negative.", null);
        throw ai2;
    }

    private boolean e(i i2) throws IOException {
        b b2 = this.C;
        if (b2 == null) {
            b2 = e.a(this.g);
            if (b2 == null) {
                int n2 = (int)(this.x - i2.c());
                if (n2 >= 0) {
                    i2.b(n2);
                    this.a();
                    return false;
                }
                throw ai.b((String)"Offset to end of mdat was negative.", null);
            }
            int n3 = (int)(b2.c() - i2.c());
            if (n3 < 0) {
                q.c((String)"FragmentedMp4Extractor", (String)"Ignoring negative offset to sample data.");
                n3 = 0;
            }
            i2.b(n3);
            this.C = b2;
        }
        int n4 = this.s;
        int n5 = 4;
        int n6 = 1;
        if (n4 == 3) {
            this.D = b2.d();
            if (b2.f < b2.i) {
                i2.b(this.D);
                b2.g();
                if (!b2.f()) {
                    this.C = null;
                }
                this.s = 3;
                return (boolean)n6;
            }
            if (b2.d.a.g == n6) {
                this.D -= 8;
                i2.b(8);
            }
            if ("audio/ac4".equals((Object)b2.d.a.f.l)) {
                this.E = b2.a(this.D, 7);
                com.applovin.exoplayer2.b.c.a(this.D, this.l);
                b2.a.a(this.l, 7);
                this.E = 7 + this.E;
            } else {
                this.E = b2.a(this.D, 0);
            }
            this.D += this.E;
            this.s = n5;
            this.F = 0;
        }
        k k2 = b2.d.a;
        x x2 = b2.a;
        long l2 = b2.b();
        ag ag2 = this.m;
        if (ag2 != null) {
            l2 = ag2.c(l2);
        }
        long l3 = l2;
        if (k2.j != 0) {
            byte[] arrby = this.i.d();
            arrby[0] = 0;
            arrby[n6] = 0;
            arrby[2] = 0;
            int n7 = n6 + k2.j;
            int n8 = 4 - k2.j;
            while (this.E < this.D) {
                int n9;
                int n10 = this.F;
                if (n10 == 0) {
                    i2.b(arrby, n8, n7);
                    this.i.d(0);
                    int n11 = this.i.q();
                    if (n11 >= n6) {
                        this.F = n11 - 1;
                        this.h.d(0);
                        x2.a(this.h, n5);
                        x2.a(this.i, n6);
                        boolean bl = this.J.length > 0 && com.applovin.exoplayer2.l.v.a((String)k2.f.l, (byte)arrby[n5]);
                        this.G = bl;
                        this.E = 5 + this.E;
                        this.D = n8 + this.D;
                        continue;
                    }
                    throw ai.b((String)"Invalid NAL length", null);
                }
                if (this.G) {
                    this.j.a(n10);
                    i2.b(this.j.d(), 0, this.F);
                    x2.a(this.j, this.F);
                    n9 = this.F;
                    int n12 = com.applovin.exoplayer2.l.v.a((byte[])this.j.d(), (int)this.j.b());
                    this.j.d((int)"video/hevc".equals((Object)k2.f.l));
                    this.j.c(n12);
                    com.applovin.exoplayer2.e.b.a(l3, this.j, this.J);
                } else {
                    n9 = x2.a(i2, n10, false);
                }
                this.E = n9 + this.E;
                this.F -= n9;
                n5 = 4;
                n6 = 1;
            }
        } else {
            int n13;
            int n14;
            while ((n14 = this.E) < (n13 = this.D)) {
                this.E = x2.a(i2, n13 - n14, false) + this.E;
            }
        }
        int n15 = b2.e();
        com.applovin.exoplayer2.e.g.l l4 = b2.h();
        x.a a2 = l4 != null ? l4.c : null;
        x2.a(l3, n15, this.D, 0, a2);
        this.b(l3);
        if (!b2.f()) {
            this.C = null;
        }
        this.s = 3;
        return true;
    }

    @Override
    public int a(i i2, u u2) throws IOException {
        do {
            int n2;
            if ((n2 = this.s) != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        if (!this.e(i2)) continue;
                        return 0;
                    }
                    this.d(i2);
                    continue;
                }
                this.c(i2);
                continue;
            }
            if (!this.b(i2)) break;
        } while (true);
        return -1;
    }

    protected k a(k k2) {
        return k2;
    }

    @Override
    public void a(long l2, long l3) {
        int n2 = this.g.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ((b)this.g.valueAt(i2)).a();
        }
        this.q.clear();
        this.y = 0;
        this.z = l3;
        this.p.clear();
        this.a();
    }

    @Override
    public void a(j j2) {
        this.H = j2;
        this.a();
        this.b();
        k k2 = this.e;
        if (k2 != null) {
            x x2 = j2.a(0, k2.b);
            n n2 = new n(this.e, new long[0], new int[0], 0, new long[0], new int[0], 0L);
            b b2 = new b(x2, n2, new com.applovin.exoplayer2.e.g.c(0, 0, 0, 0));
            this.g.put(0, (Object)b2);
            this.H.a();
        }
    }

    @Override
    public boolean a(i i2) throws IOException {
        return com.applovin.exoplayer2.e.g.j.a(i2);
    }

    @Override
    public void c() {
    }

    private static final class a {
        public final long a;
        public final int b;

        public a(long l2, int n2) {
            this.a = l2;
            this.b = n2;
        }
    }

    private static final class b {
        public final x a;
        public final m b;
        public final y c;
        public n d;
        public com.applovin.exoplayer2.e.g.c e;
        public int f;
        public int g;
        public int h;
        public int i;
        private final y j;
        private final y k;
        private boolean l;

        public b(x x2, n n2, com.applovin.exoplayer2.e.g.c c2) {
            this.a = x2;
            this.d = n2;
            this.e = c2;
            this.b = new m();
            this.c = new y();
            this.j = new y(1);
            this.k = new y();
            this.a(n2, c2);
        }

        public int a(int n2, int n3) {
            int n4;
            y y2;
            com.applovin.exoplayer2.e.g.l l2 = this.h();
            if (l2 == null) {
                return 0;
            }
            if (l2.d != 0) {
                y2 = this.b.p;
                n4 = l2.d;
            } else {
                byte[] arrby = com.applovin.exoplayer2.l.ai.a(l2.e);
                this.k.a(arrby, arrby.length);
                y2 = this.k;
                n4 = arrby.length;
            }
            boolean bl = this.b.c(this.f);
            boolean bl2 = bl || n3 != 0;
            byte[] arrby = this.j.d();
            int n5 = bl2 ? 128 : 0;
            arrby[0] = (byte)(n5 | n4);
            this.j.d(0);
            this.a.a(this.j, 1, 1);
            this.a.a(y2, n4, 1);
            if (!bl2) {
                return n4 + 1;
            }
            if (!bl) {
                this.c.a(8);
                byte[] arrby2 = this.c.d();
                arrby2[0] = 0;
                arrby2[1] = 1;
                arrby2[2] = (byte)(255 & n3 >> 8);
                arrby2[3] = (byte)(n3 & 255);
                arrby2[4] = (byte)(255 & n2 >> 24);
                arrby2[5] = (byte)(255 & n2 >> 16);
                arrby2[6] = (byte)(255 & n2 >> 8);
                arrby2[7] = (byte)(n2 & 255);
                this.a.a(this.c, 8, 1);
                return 8 + (n4 + 1);
            }
            y y3 = this.b.p;
            int n6 = y3.i();
            y3.e(-2);
            int n7 = 2 + n6 * 6;
            if (n3 != 0) {
                this.c.a(n7);
                byte[] arrby3 = this.c.d();
                y3.a(arrby3, 0, n7);
                int n8 = n3 + ((255 & arrby3[2]) << 8 | 255 & arrby3[3]);
                arrby3[2] = (byte)(255 & n8 >> 8);
                arrby3[3] = (byte)(n8 & 255);
                y3 = this.c;
            }
            this.a.a(y3, n7, 1);
            return n7 + (n4 + 1);
        }

        public void a() {
            this.b.a();
            this.f = 0;
            this.h = 0;
            this.g = 0;
            this.i = 0;
            this.l = false;
        }

        public void a(long l2) {
            for (int i2 = this.f; i2 < this.b.f && this.b.b(i2) < l2; ++i2) {
                if (!this.b.l[i2]) continue;
                this.i = i2;
            }
        }

        public void a(com.applovin.exoplayer2.d.e e2) {
            com.applovin.exoplayer2.e.g.l l2 = this.d.a.a(com.applovin.exoplayer2.l.ai.a(this.b.a).a);
            String string2 = l2 != null ? l2.b : null;
            com.applovin.exoplayer2.d.e e3 = e2.a(string2);
            com.applovin.exoplayer2.v v2 = this.d.a.f.a().a(e3).a();
            this.a.a(v2);
        }

        public void a(n n2, com.applovin.exoplayer2.e.g.c c2) {
            this.d = n2;
            this.e = c2;
            this.a.a(n2.a.f);
            this.a();
        }

        public long b() {
            if (!this.l) {
                return this.d.f[this.f];
            }
            return this.b.b(this.f);
        }

        public long c() {
            if (!this.l) {
                return this.d.c[this.f];
            }
            return this.b.g[this.h];
        }

        public int d() {
            if (!this.l) {
                return this.d.d[this.f];
            }
            return this.b.i[this.f];
        }

        public int e() {
            int n2 = !this.l ? this.d.g[this.f] : (this.b.l[this.f] ? 1 : 0);
            if (this.h() != null) {
                n2 |= 1073741824;
            }
            return n2;
        }

        public boolean f() {
            int n2;
            this.f = 1 + this.f;
            if (!this.l) {
                return false;
            }
            this.g = n2 = 1 + this.g;
            int[] arrn = this.b.h;
            int n3 = this.h;
            if (n2 == arrn[n3]) {
                this.h = n3 + 1;
                this.g = 0;
                return false;
            }
            return true;
        }

        public void g() {
            com.applovin.exoplayer2.e.g.l l2 = this.h();
            if (l2 == null) {
                return;
            }
            y y2 = this.b.p;
            if (l2.d != 0) {
                y2.e(l2.d);
            }
            if (this.b.c(this.f)) {
                y2.e(6 * y2.i());
            }
        }

        public com.applovin.exoplayer2.e.g.l h() {
            if (!this.l) {
                return null;
            }
            int n2 = com.applovin.exoplayer2.l.ai.a(this.b.a).a;
            com.applovin.exoplayer2.e.g.l l2 = this.b.o != null ? this.b.o : this.d.a.a(n2);
            com.applovin.exoplayer2.e.g.l l3 = null;
            if (l2 != null) {
                boolean bl = l2.a;
                l3 = null;
                if (bl) {
                    l3 = l2;
                }
            }
            return l3;
        }
    }

}

