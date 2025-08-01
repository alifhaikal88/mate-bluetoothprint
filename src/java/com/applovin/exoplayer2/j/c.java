/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Point
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.util.Pair
 *  android.util.SparseArray
 *  android.util.SparseBooleanArray
 *  com.applovin.exoplayer2.as
 *  com.applovin.exoplayer2.as$-CC
 *  com.applovin.exoplayer2.at
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.common.a.ai
 *  com.applovin.exoplayer2.common.a.n
 *  com.applovin.exoplayer2.common.a.w
 *  com.applovin.exoplayer2.common.b.c
 *  com.applovin.exoplayer2.g
 *  com.applovin.exoplayer2.g$a
 *  com.applovin.exoplayer2.h.ac
 *  com.applovin.exoplayer2.h.ad
 *  com.applovin.exoplayer2.j.a
 *  com.applovin.exoplayer2.j.a$b
 *  com.applovin.exoplayer2.j.c$
 *  com.applovin.exoplayer2.j.c$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.j.c$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.j.c$e$
 *  com.applovin.exoplayer2.j.c$e$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.j.d
 *  com.applovin.exoplayer2.j.d$a
 *  com.applovin.exoplayer2.j.d$b
 *  com.applovin.exoplayer2.j.f
 *  com.applovin.exoplayer2.j.f$a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.p
 *  com.applovin.exoplayer2.v
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Comparable
 *  java.lang.Deprecated
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Comparator
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.applovin.exoplayer2.j;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.at;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.common.a.ai;
import com.applovin.exoplayer2.common.a.n;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.common.a.w;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.h.ac;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.j.a;
import com.applovin.exoplayer2.j.c$;
import com.applovin.exoplayer2.j.c$c$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.j.c$e$;
import com.applovin.exoplayer2.j.d;
import com.applovin.exoplayer2.j.f;
import com.applovin.exoplayer2.j.i;
import com.applovin.exoplayer2.p;
import com.applovin.exoplayer2.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class c
extends com.applovin.exoplayer2.j.f {
    private static final int[] a = new int[0];
    private static final ai<Integer> b = ai.a((Comparator)$ExternalSyntheticLambda1.INSTANCE);
    private static final ai<Integer> c = ai.a((Comparator)$ExternalSyntheticLambda0.INSTANCE);
    private final d.b d;
    private final AtomicReference<c> e;

    public static /* synthetic */ int $r8$lambda$fV9XSeKZsRL3bCJLlJqpk07YzGk(Integer n2, Integer n3) {
        return c.a(n2, n3);
    }

    public static /* synthetic */ int $r8$lambda$iCZ5CiGxqs-WTL2dqbiNKhIxk1g(Integer n2, Integer n3) {
        return c.b(n2, n3);
    }

    @Deprecated
    public c() {
        this(c.a, (d.b)new a.b());
    }

    public c(Context context) {
        this(context, (d.b)new a.b());
    }

    public c(Context context, d.b b2) {
        this(c.a(context), b2);
    }

    public c(c c2, d.b b2) {
        this.d = b2;
        this.e = new AtomicReference((Object)c2);
    }

    private static int a(ac ac2, int[] arrn, int n2, String string, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, List<Integer> list) {
        int n11 = 0;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            int n12 = (Integer)list.get(i2);
            if (!c.a(ac2.a(n12), string, arrn[n12], n2, n3, n4, n5, n6, n7, n8, n9, n10)) continue;
            ++n11;
        }
        return n11;
    }

    protected static int a(v v2, String string, boolean bl) {
        if (!TextUtils.isEmpty((CharSequence)string) && string.equals((Object)v2.c)) {
            return 4;
        }
        String string2 = c.a(string);
        String string3 = c.a(v2.c);
        if (string3 != null && string2 != null) {
            if (!string3.startsWith(string2) && !string2.startsWith(string3)) {
                if (com.applovin.exoplayer2.l.ai.b((String)string3, (String)"-")[0].equals((Object)com.applovin.exoplayer2.l.ai.b((String)string2, (String)"-")[0])) {
                    return 2;
                }
                return 0;
            }
            return 3;
        }
        int n2 = 0;
        if (bl) {
            n2 = 0;
            if (string3 == null) {
                n2 = 1;
            }
        }
        return n2;
    }

    private static /* synthetic */ int a(Integer n2, Integer n3) {
        return 0;
    }

    private static Point a(boolean bl, int n2, int n3, int n4, int n5) {
        block6 : {
            block5 : {
                if (!bl) break block5;
                boolean bl2 = true;
                boolean bl3 = n4 > n5;
                if (n2 <= n3) {
                    bl2 = false;
                }
                if (bl3 != bl2) break block6;
            }
            int n6 = n3;
            n3 = n2;
            n2 = n6;
        }
        int n7 = n4 * n2;
        int n8 = n5 * n3;
        if (n7 >= n8) {
            return new Point(n3, com.applovin.exoplayer2.l.ai.a((int)n8, (int)n4));
        }
        return new Point(com.applovin.exoplayer2.l.ai.a((int)n7, (int)n5), n2);
    }

    private static d.a a(ad ad2, int[][] arrn, int n2, c c2) {
        ad ad3 = ad2;
        c c3 = c2;
        int n3 = c3.f ? 24 : 16;
        boolean bl = c3.e && (n2 & n3) != 0;
        int n4 = 0;
        while (n4 < ad3.b) {
            ac ac2 = ad3.a(n4);
            int[] arrn2 = arrn[n4];
            int n5 = c3.q;
            int n6 = c3.r;
            int n7 = c3.s;
            int n8 = c3.t;
            int n9 = c3.u;
            int n10 = c3.v;
            int n11 = c3.w;
            int n12 = c3.x;
            int n13 = c3.y;
            int n14 = c3.z;
            boolean bl2 = c3.A;
            boolean bl3 = bl;
            int n15 = n3;
            int n16 = n4;
            int[] arrn3 = c.a(ac2, arrn2, bl3, n15, n5, n6, n7, n8, n9, n10, n11, n12, n13, n14, bl2);
            if (arrn3.length > 0) {
                return new d.a(ac2, arrn3);
            }
            n4 = n16 + 1;
            ad3 = ad2;
            c3 = c2;
        }
        return null;
    }

    private static d.a a(ad ad2, int[][] arrn, c c2) {
        int n2 = -1;
        ac ac2 = null;
        g g2 = null;
        for (int i2 = 0; i2 < ad2.b; ++i2) {
            ac ac3 = ad2.a(i2);
            List<Integer> list = c.a(ac3, c2.y, c2.z, c2.A);
            int[] arrn2 = arrn[i2];
            for (int i3 = 0; i3 < ac3.a; ++i3) {
                v v2 = ac3.a(i3);
                if ((16384 & v2.e) != 0 || !c.a(arrn2[i3], c2.k)) continue;
                g g3 = new g(v2, c2, arrn2[i3], list.contains((Object)i3));
                if (!g3.a && !c2.d || g2 != null && g3.a(g2) <= 0) continue;
                ac2 = ac3;
                n2 = i3;
                g2 = g3;
            }
        }
        if (ac2 == null) {
            return null;
        }
        return new d.a(ac2, new int[]{n2});
    }

    protected static String a(String string) {
        if (TextUtils.isEmpty((CharSequence)string) || TextUtils.equals((CharSequence)string, (CharSequence)"und")) {
            string = null;
        }
        return string;
    }

    private static List<Integer> a(ac ac2, int n2, int n3, boolean bl) {
        ArrayList arrayList = new ArrayList(ac2.a);
        int n4 = 0;
        for (int i2 = 0; i2 < ac2.a; ++i2) {
            arrayList.add((Object)i2);
        }
        if (n2 != Integer.MAX_VALUE) {
            if (n3 == Integer.MAX_VALUE) {
                return arrayList;
            }
            int n5 = Integer.MAX_VALUE;
            while (n4 < ac2.a) {
                v v2 = ac2.a(n4);
                if (v2.q > 0 && v2.r > 0) {
                    Point point = c.a(bl, n2, n3, v2.q, v2.r);
                    int n6 = v2.q * v2.r;
                    if (v2.q >= (int)(0.98f * (float)point.x) && v2.r >= (int)(0.98f * (float)point.y) && n6 < n5) {
                        n5 = n6;
                    }
                }
                ++n4;
            }
            if (n5 != Integer.MAX_VALUE) {
                for (int i3 = -1 + arrayList.size(); i3 >= 0; --i3) {
                    int n7 = ac2.a(((Integer)arrayList.get(i3)).intValue()).b();
                    if (n7 != -1 && n7 <= n5) continue;
                    arrayList.remove(i3);
                }
            }
        }
        return arrayList;
    }

    private static void a(f.a a2, int[][][] arrn, at[] arrat, com.applovin.exoplayer2.j.d[] arrd) {
        boolean bl;
        int n2;
        int n3;
        block6 : {
            n2 = -1;
            n3 = -1;
            for (int i2 = 0; i2 < a2.a(); ++i2) {
                block9 : {
                    block8 : {
                        block7 : {
                            int n4 = a2.a(i2);
                            com.applovin.exoplayer2.j.d d2 = arrd[i2];
                            if (n4 != 1 && n4 != 2 || d2 == null || !c.a(arrn[i2], a2.b(i2), d2)) continue;
                            if (n4 != 1) break block7;
                            if (n3 == -1) {
                                n3 = i2;
                                continue;
                            }
                            break block8;
                        }
                        if (n2 == -1) break block9;
                    }
                    bl = false;
                    break block6;
                }
                n2 = i2;
            }
            bl = true;
        }
        boolean bl2 = false;
        if (n3 != -1) {
            bl2 = false;
            if (n2 != -1) {
                bl2 = true;
            }
        }
        if (bl & bl2) {
            at at2;
            arrat[n3] = at2 = new at(true);
            arrat[n2] = at2;
        }
    }

    protected static boolean a(int n2, boolean bl) {
        int n3 = as.-CC.c((int)n2);
        return n3 == 4 || bl && n3 == 3;
        {
        }
    }

    private static boolean a(v v2, int n2, v v3, int n3, boolean bl, boolean bl2, boolean bl3) {
        boolean bl4;
        block2 : {
            block5 : {
                block4 : {
                    block3 : {
                        boolean bl5 = c.a(n2, false);
                        bl4 = false;
                        if (!bl5) break block2;
                        int n4 = v2.h;
                        bl4 = false;
                        if (n4 == -1) break block2;
                        int n5 = v2.h;
                        bl4 = false;
                        if (n5 > n3) break block2;
                        if (bl3) break block3;
                        int n6 = v2.y;
                        bl4 = false;
                        if (n6 == -1) break block2;
                        int n7 = v2.y;
                        int n8 = v3.y;
                        bl4 = false;
                        if (n7 != n8) break block2;
                    }
                    if (bl) break block4;
                    String string = v2.l;
                    bl4 = false;
                    if (string == null) break block2;
                    boolean bl6 = TextUtils.equals((CharSequence)v2.l, (CharSequence)v3.l);
                    bl4 = false;
                    if (!bl6) break block2;
                }
                if (bl2) break block5;
                int n9 = v2.z;
                bl4 = false;
                if (n9 == -1) break block2;
                int n10 = v2.z;
                int n11 = v3.z;
                bl4 = false;
                if (n10 != n11) break block2;
            }
            bl4 = true;
        }
        return bl4;
    }

    private static boolean a(v v2, String string, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11) {
        boolean bl;
        block7 : {
            block11 : {
                block10 : {
                    block9 : {
                        block8 : {
                            if ((16384 & v2.e) != 0) {
                                return false;
                            }
                            boolean bl2 = c.a(n2, false);
                            bl = false;
                            if (!bl2) break block7;
                            int n12 = n2 & n3;
                            bl = false;
                            if (n12 == 0) break block7;
                            if (string == null) break block8;
                            boolean bl3 = com.applovin.exoplayer2.l.ai.a((Object)v2.l, (Object)string);
                            bl = false;
                            if (!bl3) break block7;
                        }
                        if (v2.q == -1) break block9;
                        int n13 = v2.q;
                        bl = false;
                        if (n8 > n13) break block7;
                        int n14 = v2.q;
                        bl = false;
                        if (n14 > n4) break block7;
                    }
                    if (v2.r == -1) break block10;
                    int n15 = v2.r;
                    bl = false;
                    if (n9 > n15) break block7;
                    int n16 = v2.r;
                    bl = false;
                    if (n16 > n5) break block7;
                }
                if (v2.s == -1.0f) break block11;
                float f2 = (float)n10 FCMPG v2.s;
                bl = false;
                if (f2 > 0) break block7;
                float f3 = v2.s FCMPG (float)n6;
                bl = false;
                if (f3 > 0) break block7;
            }
            int n17 = v2.h;
            bl = false;
            if (n17 != -1) {
                int n18 = v2.h;
                bl = false;
                if (n11 <= n18) {
                    int n19 = v2.h;
                    bl = false;
                    if (n19 <= n7) {
                        bl = true;
                    }
                }
            }
        }
        return bl;
    }

    private static boolean a(int[][] arrn, ad ad2, com.applovin.exoplayer2.j.d d2) {
        if (d2 == null) {
            return false;
        }
        int n2 = ad2.a(d2.d());
        for (int i2 = 0; i2 < d2.e(); ++i2) {
            if (as.-CC.d((int)arrn[n2][d2.b(i2)]) == 32) continue;
            return false;
        }
        return true;
    }

    private static int[] a(ac ac2, int[] arrn, int n2, int n3, boolean bl, boolean bl2, boolean bl3) {
        v v2 = ac2.a(n2);
        int[] arrn2 = new int[ac2.a];
        int n4 = 0;
        for (int i2 = 0; i2 < ac2.a; ++i2) {
            if (i2 != n2 && !c.a(ac2.a(i2), arrn[i2], v2, n3, bl, bl2, bl3)) continue;
            int n5 = n4 + 1;
            arrn2[n4] = i2;
            n4 = n5;
        }
        return Arrays.copyOf((int[])arrn2, (int)n4);
    }

    private static int[] a(ac ac2, int[] arrn, boolean bl, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, boolean bl2) {
        List<Integer> list;
        String string;
        block8 : {
            block4 : {
                if (ac2.a < 2) {
                    return a;
                }
                list = c.a(ac2, n11, n12, bl2);
                if (list.size() < 2) {
                    return a;
                }
                if (bl) break block4;
                HashSet hashSet = new HashSet();
                String string2 = null;
                int n13 = 0;
                int n14 = 0;
                while (n14 < list.size()) {
                    HashSet hashSet2;
                    int n15;
                    block7 : {
                        int n16;
                        block6 : {
                            block5 : {
                                String string3 = ac2.a((int)((Integer)list.get((int)n14)).intValue()).l;
                                if (!hashSet.add((Object)string3)) break block5;
                                n16 = n13;
                                n15 = n14;
                                hashSet2 = hashSet;
                                int n17 = c.a(ac2, arrn, n2, string3, n3, n4, n5, n6, n7, n8, n9, n10, list);
                                if (n17 <= n16) break block6;
                                n13 = n17;
                                string2 = string3;
                                break block7;
                            }
                            n16 = n13;
                            n15 = n14;
                            hashSet2 = hashSet;
                        }
                        n13 = n16;
                    }
                    n14 = n15 + 1;
                    hashSet = hashSet2;
                }
                string = string2;
                break block8;
            }
            string = null;
        }
        c.b(ac2, arrn, n2, string, n3, n4, n5, n6, n7, n8, n9, n10, list);
        if (list.size() < 2) {
            return a;
        }
        return com.applovin.exoplayer2.common.b.c.a(list);
    }

    private static /* synthetic */ int b(Integer n2, Integer n3) {
        int n4;
        int n5 = n2;
        if (n5 == (n4 = -1)) {
            if (n3 == n4) {
                return 0;
            }
        } else {
            if (n3 == n4) {
                return 1;
            }
            n4 = n2 - n3;
        }
        return n4;
    }

    private static void b(ac ac2, int[] arrn, int n2, String string, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, List<Integer> list) {
        for (int i2 = -1 + list.size(); i2 >= 0; --i2) {
            int n11 = (Integer)list.get(i2);
            if (c.a(ac2.a(n11), string, arrn[n11], n2, n3, n4, n5, n6, n7, n8, n9, n10)) continue;
            list.remove(i2);
        }
    }

    protected Pair<d.a, f> a(ad ad2, int[][] arrn, c c2, String string) throws p {
        int n2 = -1;
        ac ac2 = null;
        f f2 = null;
        for (int i2 = 0; i2 < ad2.b; ++i2) {
            ac ac3 = ad2.a(i2);
            int[] arrn2 = arrn[i2];
            for (int i3 = 0; i3 < ac3.a; ++i3) {
                if (!c.a(arrn2[i3], c2.k)) continue;
                f f3 = new f(ac3.a(i3), c2, arrn2[i3], string);
                if (!f3.a || f2 != null && f3.a(f2) <= 0) continue;
                ac2 = ac3;
                n2 = i3;
                f2 = f3;
            }
        }
        if (ac2 == null) {
            return null;
        }
        return Pair.create((Object)new d.a(ac2, new int[]{n2}), (Object)com.applovin.exoplayer2.l.a.b(f2));
    }

    protected final Pair<at[], com.applovin.exoplayer2.j.d[]> a(f.a a2, int[][][] arrn, int[] arrn2, p.a a3, ba ba2) throws p {
        c c2 = (c)this.e.get();
        int n2 = a2.a();
        d.a[] arra = this.a(a2, arrn, arrn2, c2);
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = a2.a(i2);
            if (!c2.a(i2) && !c2.M.contains((Object)n3)) {
                ad ad2 = a2.b(i2);
                if (!c2.a(i2, ad2)) continue;
                e e2 = c2.b(i2, ad2);
                d.a a4 = e2 == null ? null : new d.a(ad2.a(e2.a), e2.b, e2.d);
                arra[i2] = a4;
                continue;
            }
            arra[i2] = null;
        }
        com.applovin.exoplayer2.j.d[] arrd = this.d.a(arra, this.d(), a3, ba2);
        at[] arrat = new at[n2];
        for (int i3 = 0; i3 < n2; ++i3) {
            int n4 = a2.a(i3);
            boolean bl = c2.a(i3);
            boolean bl2 = true;
            boolean bl3 = bl || c2.M.contains((Object)n4);
            if (bl3 || a2.a(i3) != -2 && arrd[i3] == null) {
                bl2 = false;
            }
            Object object = bl2 ? at.a : null;
            arrat[i3] = object;
        }
        if (c2.l) {
            c.a(a2, arrn, arrat, arrd);
        }
        return Pair.create((Object)arrat, (Object)arrd);
    }

    protected d.a a(int n2, ad ad2, int[][] arrn, c c2) throws p {
        ac ac2 = null;
        b b2 = null;
        int n3 = 0;
        for (int i2 = 0; i2 < ad2.b; ++i2) {
            ac ac3 = ad2.a(i2);
            int[] arrn2 = arrn[i2];
            for (int i3 = 0; i3 < ac3.a; ++i3) {
                if (!c.a(arrn2[i3], c2.k)) continue;
                b b3 = new b(ac3.a(i3), arrn2[i3]);
                if (b2 != null && b3.a(b2) <= 0) continue;
                ac2 = ac3;
                n3 = i3;
                b2 = b3;
            }
        }
        if (ac2 == null) {
            return null;
        }
        return new d.a(ac2, new int[]{n3});
    }

    protected d.a a(ad ad2, int[][] arrn, int n2, c c2, boolean bl) throws p {
        d.a a2 = !c2.L && !c2.K && bl ? c.a(ad2, arrn, n2, c2) : null;
        if (a2 == null) {
            a2 = c.a(ad2, arrn, c2);
        }
        return a2;
    }

    public boolean a() {
        return true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    protected d.a[] a(f.a var1_1, int[][][] var2_2, int[] var3_3, c var4_4) throws p {
        var5_5 = var1_1.a();
        var6_6 = new d.a[var5_5];
        var7_7 = 0;
        var8_8 = false;
        var9_9 = 0;
        var10_10 = false;
        do {
            var11_11 = 1;
            if (var9_9 >= var5_5) break;
            if (2 == var1_1.a(var9_9)) {
                if (!var8_8) {
                    var6_6[var9_9] = this.a(var1_1.b(var9_9), var2_2[var9_9], var3_3[var9_9], var4_4, true);
                    var8_8 = var6_6[var9_9] != null;
                }
                if (var1_1.b((int)var9_9).b <= 0) {
                    var11_11 = 0;
                }
                var10_10 |= var11_11;
            }
            ++var9_9;
        } while (true);
        var12_12 = null;
        var13_13 = null;
        var14_14 = -1;
        var15_15 = 0;
        while (var15_15 < var5_5) {
            block13 : {
                block12 : {
                    block11 : {
                        if (var11_11 != var1_1.a(var15_15)) break block11;
                        var28_20 = var4_4.m || !var10_10;
                        var29_21 = var1_1.b(var15_15);
                        var30_22 = var2_2[var15_15];
                        var31_23 = var3_3[var15_15];
                        var24_16 = var14_14;
                        var25_17 = var12_12;
                        var26_18 = var13_13;
                        var27_19 = var15_15;
                        var32_24 = this.b(var29_21, var30_22, var31_23, var4_4, var28_20);
                        if (var32_24 == null || var25_17 != null && ((a)var32_24.second).a(var25_17) <= 0) break block12;
                        if (var24_16 != -1) {
                            var6_6[var24_16] = null;
                        }
                        var6_6[var27_19] = var33_25 = (d.a)var32_24.first;
                        var13_13 = var33_25.a.a((int)var33_25.b[0]).c;
                        var12_12 = (a)var32_24.second;
                        var14_14 = var27_19;
                        break block13;
                    }
                    var24_16 = var14_14;
                    var25_17 = var12_12;
                    var26_18 = var13_13;
                    var27_19 = var15_15;
                }
                var14_14 = var24_16;
                var12_12 = var25_17;
                var13_13 = var26_18;
            }
            var15_15 = var27_19 + 1;
            var11_11 = 1;
        }
        var16_26 = var13_13;
        var17_27 = null;
        var18_28 = -1;
        while (var7_7 < var5_5) {
            block15 : {
                block14 : {
                    var19_29 = var1_1.a(var7_7);
                    if (var19_29 == 1) break block14;
                    if (var19_29 == 2) ** GOTO lbl73
                    if (var19_29 == 3) {
                        var21_31 = var1_1.b(var7_7);
                        var23_33 = this.a(var21_31, var22_32 = var2_2[var7_7], var4_4, var20_30 = var16_26);
                        if (var23_33 != null && (var17_27 == null || ((f)var23_33.second).a(var17_27) > 0)) {
                            if (var18_28 != -1) {
                                var6_6[var18_28] = null;
                            }
                            var6_6[var7_7] = (d.a)var23_33.first;
                            var17_27 = (f)var23_33.second;
                            var18_28 = var7_7;
                        }
                    } else {
                        var6_6[var7_7] = this.a(var19_29, var1_1.b(var7_7), var2_2[var7_7], var4_4);
lbl73: // 2 sources:
                        var20_30 = var16_26;
                    }
                    break block15;
                }
                var20_30 = var16_26;
            }
            ++var7_7;
            var16_26 = var20_30;
        }
        return var6_6;
    }

    protected Pair<d.a, a> b(ad ad2, int[][] arrn, int n2, c c2, boolean bl) throws p {
        a a2 = null;
        int n3 = -1;
        int n4 = -1;
        for (int i2 = 0; i2 < ad2.b; ++i2) {
            ac ac2 = ad2.a(i2);
            int[] arrn2 = arrn[i2];
            for (int i3 = 0; i3 < ac2.a; ++i3) {
                if (!c.a(arrn2[i3], c2.k)) continue;
                a a3 = new a(ac2.a(i3), c2, arrn2[i3]);
                if (!a3.a && !c2.g || a2 != null && a3.a(a2) <= 0) continue;
                n3 = i2;
                n4 = i3;
                a2 = a3;
            }
        }
        if (n3 == -1) {
            return null;
        }
        ac ac3 = ad2.a(n3);
        boolean bl2 = c2.L;
        d.a a4 = null;
        if (!bl2) {
            boolean bl3 = c2.K;
            a4 = null;
            if (!bl3) {
                a4 = null;
                if (bl) {
                    int[] arrn3 = arrn[n3];
                    int n5 = c2.F;
                    boolean bl4 = c2.h;
                    boolean bl5 = c2.i;
                    boolean bl6 = c2.j;
                    int[] arrn4 = c.a(ac3, arrn3, n4, n5, bl4, bl5, bl6);
                    int n6 = arrn4.length;
                    a4 = null;
                    if (n6 > 1) {
                        a4 = new d.a(ac3, arrn4);
                    }
                }
            }
        }
        if (a4 == null) {
            a4 = new d.a(ac3, new int[]{n4});
        }
        return Pair.create(a4, (Object)com.applovin.exoplayer2.l.a.b(a2));
    }

    protected static final class a
    implements Comparable<a> {
        public final boolean a;
        private final String b;
        private final c c;
        private final boolean d;
        private final int e;
        private final int f;
        private final int g;
        private final int h;
        private final int i;
        private final boolean j;
        private final int k;
        private final int l;
        private final int m;
        private final int n;

        public a(v v2, c c2, int n2) {
            int n3;
            int n4;
            int n5;
            int n6;
            block8 : {
                int n7;
                int n8;
                block7 : {
                    this.c = c2;
                    this.b = c.a(v2.c);
                    n3 = 0;
                    this.d = c.a(n2, false);
                    n8 = 0;
                    do {
                        int n9 = c2.C.size();
                        n6 = Integer.MAX_VALUE;
                        if (n8 >= n9) break;
                        n7 = c.a(v2, (String)c2.C.get(n8), false);
                        if (n7 <= 0) {
                            ++n8;
                            continue;
                        }
                        break block7;
                        break;
                    } while (true);
                    n8 = Integer.MAX_VALUE;
                    n7 = 0;
                }
                this.f = n8;
                this.e = n7;
                this.g = Integer.bitCount((int)(v2.e & c2.D));
                int n10 = v2.d;
                int n11 = 1;
                boolean bl = (n10 & n11) != 0;
                this.j = bl;
                this.k = v2.y;
                this.l = v2.z;
                this.m = v2.h;
                if (v2.h != -1 && v2.h > c2.F || v2.y != -1 && v2.y > c2.E) {
                    n11 = 0;
                }
                this.a = n11;
                String[] arrstring = com.applovin.exoplayer2.l.ai.d();
                for (n5 = 0; n5 < arrstring.length; ++n5) {
                    n4 = c.a(v2, arrstring[n5], false);
                    if (n4 <= 0) {
                        continue;
                    }
                    break block8;
                }
                n5 = Integer.MAX_VALUE;
                n4 = 0;
            }
            this.h = n5;
            this.i = n4;
            while (n3 < c2.G.size()) {
                if (v2.l != null && v2.l.equals(c2.G.get(n3))) {
                    n6 = n3;
                    break;
                }
                ++n3;
            }
            this.n = n6;
        }

        public int a(a a2) {
            ai ai2 = this.a && this.d ? b : b.a();
            n n2 = n.a().b(this.d, a2.d).a((Object)this.f, (Object)a2.f, (Comparator)ai.b().a()).a(this.e, a2.e).a(this.g, a2.g).b(this.a, a2.a).a((Object)this.n, (Object)a2.n, (Comparator)ai.b().a());
            Integer n3 = this.m;
            Integer n4 = a2.m;
            ai ai3 = this.c.K ? b.a() : c;
            n n5 = n2.a((Object)n3, (Object)n4, (Comparator)ai3).b(this.j, a2.j).a((Object)this.h, (Object)a2.h, (Comparator)ai.b().a()).a(this.i, a2.i).a((Object)this.k, (Object)a2.k, (Comparator)ai2).a((Object)this.l, (Object)a2.l, (Comparator)ai2);
            Integer n6 = this.m;
            Integer n7 = a2.m;
            if (!com.applovin.exoplayer2.l.ai.a((Object)this.b, (Object)a2.b)) {
                ai2 = c;
            }
            return n5.a((Object)n6, (Object)n7, (Comparator)ai2).b();
        }

        public /* synthetic */ int compareTo(Object object) {
            return this.a((a)object);
        }
    }

    protected static final class b
    implements Comparable<b> {
        private final boolean a;
        private final boolean b;

        public b(v v2, int n2) {
            int n3 = v2.d;
            int n4 = 1;
            if ((n3 & n4) == 0) {
                n4 = 0;
            }
            this.a = n4;
            this.b = c.a(n2, false);
        }

        public int a(b b2) {
            return n.a().b(this.b, b2.b).b(this.a, b2.a).b();
        }

        public /* synthetic */ int compareTo(Object object) {
            return this.a((b)object);
        }
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    public static final class c
    extends i
    implements com.applovin.exoplayer2.g {
        public static final c a;
        @Deprecated
        public static final c b;
        public static final g.a<c> n;
        private final SparseArray<Map<ad, e>> O;
        private final SparseBooleanArray P;
        public final int c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        public final boolean g;
        public final boolean h;
        public final boolean i;
        public final boolean j;
        public final boolean k;
        public final boolean l;
        public final boolean m;

        public static /* synthetic */ c $r8$lambda$szfW1-C-Ed18AggPwCRcowvVwdM(Bundle bundle) {
            return c.a(bundle);
        }

        static {
            c c2;
            a = c2 = new d().a();
            b = c2;
            n = c$c$$ExternalSyntheticLambda0.INSTANCE;
        }

        private c(d d2) {
            super(d2);
            this.d = d2.a;
            this.e = d2.b;
            this.f = d2.c;
            this.g = d2.d;
            this.h = d2.e;
            this.i = d2.f;
            this.j = d2.g;
            this.c = d2.h;
            this.k = d2.i;
            this.l = d2.j;
            this.m = d2.k;
            this.O = d2.l;
            this.P = d2.m;
        }

        public static c a(Context context) {
            return new d(context).a();
        }

        private static /* synthetic */ c a(Bundle bundle) {
            return new d(bundle).a();
        }

        private static boolean a(SparseArray<Map<ad, e>> sparseArray, SparseArray<Map<ad, e>> sparseArray2) {
            int n2 = sparseArray.size();
            if (sparseArray2.size() != n2) {
                return false;
            }
            for (int i2 = 0; i2 < n2; ++i2) {
                int n3 = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                if (n3 >= 0) {
                    if (c.a((Map<ad, e>)((Map)sparseArray.valueAt(i2)), (Map<ad, e>)((Map)sparseArray2.valueAt(n3)))) continue;
                    return false;
                }
                return false;
            }
            return true;
        }

        private static boolean a(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int n2 = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != n2) {
                return false;
            }
            for (int i2 = 0; i2 < n2; ++i2) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i2)) >= 0) continue;
                return false;
            }
            return true;
        }

        private static boolean a(Map<ad, e> map, Map<ad, e> map2) {
            int n2 = map.size();
            if (map2.size() != n2) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                ad ad2 = (ad)entry.getKey();
                if (map2.containsKey((Object)ad2) && com.applovin.exoplayer2.l.ai.a((Object)entry.getValue(), (Object)map2.get((Object)ad2))) continue;
                return false;
            }
            return true;
        }

        private static String d(int n2) {
            return Integer.toString((int)n2, (int)36);
        }

        public final boolean a(int n2) {
            return this.P.get(n2);
        }

        public final boolean a(int n2, ad ad2) {
            Map map = (Map)this.O.get(n2);
            return map != null && map.containsKey((Object)ad2);
        }

        public final e b(int n2, ad ad2) {
            Map map = (Map)this.O.get(n2);
            if (map != null) {
                return (e)map.get((Object)ad2);
            }
            return null;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                c c2 = (c)object;
                return super.equals(c2) && this.d == c2.d && this.e == c2.e && this.f == c2.f && this.g == c2.g && this.h == c2.h && this.i == c2.i && this.j == c2.j && this.c == c2.c && this.k == c2.k && this.l == c2.l && this.m == c2.m && c.a(this.P, c2.P) && c.a(this.O, c2.O);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return 31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 + super.hashCode()) + this.d) + this.e) + this.f) + this.g) + this.h) + this.i) + this.j) + this.c) + this.k) + this.l) + this.m;
        }
    }

    public static final class d
    extends i.a {
        private boolean a;
        private boolean b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean f;
        private boolean g;
        private int h;
        private boolean i;
        private boolean j;
        private boolean k;
        private final SparseArray<Map<ad, e>> l;
        private final SparseBooleanArray m;

        @Deprecated
        public d() {
            this.l = new SparseArray();
            this.m = new SparseBooleanArray();
            this.c();
        }

        public d(Context context) {
            super(context);
            this.l = new SparseArray();
            this.m = new SparseBooleanArray();
            this.c();
        }

        private d(Bundle bundle) {
            super(bundle);
            c c2 = c.a;
            this.a(bundle.getBoolean(c.d(1000), c2.d));
            this.b(bundle.getBoolean(c.d(1001), c2.e));
            this.c(bundle.getBoolean(c.d(1002), c2.f));
            this.d(bundle.getBoolean(c.d(1003), c2.g));
            this.e(bundle.getBoolean(c.d(1004), c2.h));
            this.f(bundle.getBoolean(c.d(1005), c2.i));
            this.g(bundle.getBoolean(c.d(1006), c2.j));
            this.a(bundle.getInt(c.d(1007), c2.c));
            this.h(bundle.getBoolean(c.d(1008), c2.k));
            this.i(bundle.getBoolean(c.d(1009), c2.l));
            this.j(bundle.getBoolean(c.d(1010), c2.m));
            this.l = new SparseArray();
            this.a(bundle);
            this.m = this.a(bundle.getIntArray(c.d(1014)));
        }

        private SparseBooleanArray a(int[] arrn) {
            if (arrn == null) {
                return new SparseBooleanArray();
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(arrn.length);
            int n2 = arrn.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                sparseBooleanArray.append(arrn[i2], true);
            }
            return sparseBooleanArray;
        }

        private void a(Bundle bundle) {
            int[] arrn = bundle.getIntArray(c.d(1011));
            List list = com.applovin.exoplayer2.l.c.a(ad.c, (List<Bundle>)bundle.getParcelableArrayList(c.d(1012)), s.g());
            SparseArray<e> sparseArray = com.applovin.exoplayer2.l.c.a(e.e, (SparseArray<Bundle>)bundle.getSparseParcelableArray(c.d(1013)), new SparseArray());
            if (arrn != null) {
                if (arrn.length != list.size()) {
                    return;
                }
                for (int i2 = 0; i2 < arrn.length; ++i2) {
                    this.a(arrn[i2], (ad)list.get(i2), (e)sparseArray.get(i2));
                }
            }
        }

        private void c() {
            this.a = true;
            this.b = false;
            this.c = true;
            this.d = true;
            this.e = false;
            this.f = false;
            this.g = false;
            this.h = 0;
            this.i = true;
            this.j = false;
            this.k = true;
        }

        public c a() {
            return new c(this);
        }

        public d a(int n2) {
            this.h = n2;
            return this;
        }

        public d a(int n2, int n3, boolean bl) {
            super.b(n2, n3, bl);
            return this;
        }

        public final d a(int n2, ad ad2, e e2) {
            Map map = (Map)this.l.get(n2);
            if (map == null) {
                map = new HashMap();
                this.l.put(n2, (Object)map);
            }
            if (map.containsKey((Object)ad2) && com.applovin.exoplayer2.l.ai.a((Object)map.get((Object)ad2), (Object)e2)) {
                return this;
            }
            map.put((Object)ad2, (Object)e2);
            return this;
        }

        public d a(Context context) {
            super.b(context);
            return this;
        }

        public d a(Context context, boolean bl) {
            super.b(context, bl);
            return this;
        }

        public d a(boolean bl) {
            this.a = bl;
            return this;
        }

        public d b(boolean bl) {
            this.b = bl;
            return this;
        }

        @Override
        public /* synthetic */ i.a b(int n2, int n3, boolean bl) {
            return this.a(n2, n3, bl);
        }

        @Override
        public /* synthetic */ i.a b(Context context) {
            return this.a(context);
        }

        @Override
        public /* synthetic */ i.a b(Context context, boolean bl) {
            return this.a(context, bl);
        }

        @Override
        public /* synthetic */ i b() {
            return this.a();
        }

        public d c(boolean bl) {
            this.c = bl;
            return this;
        }

        public d d(boolean bl) {
            this.d = bl;
            return this;
        }

        public d e(boolean bl) {
            this.e = bl;
            return this;
        }

        public d f(boolean bl) {
            this.f = bl;
            return this;
        }

        public d g(boolean bl) {
            this.g = bl;
            return this;
        }

        public d h(boolean bl) {
            this.i = bl;
            return this;
        }

        public d i(boolean bl) {
            this.j = bl;
            return this;
        }

        public d j(boolean bl) {
            this.k = bl;
            return this;
        }
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    public static final class e
    implements com.applovin.exoplayer2.g {
        public static final g.a<e> e = e$$ExternalSyntheticLambda0.INSTANCE;
        public final int a;
        public final int[] b;
        public final int c;
        public final int d;

        public static /* synthetic */ e $r8$lambda$ZNxdCMDEzayXrMfZvRd9IJ5-6g0(Bundle bundle) {
            return e.a(bundle);
        }

        public e(int n2, int[] arrn, int n3) {
            this.a = n2;
            int[] arrn2 = Arrays.copyOf((int[])arrn, (int)arrn.length);
            this.b = arrn2;
            this.c = arrn.length;
            this.d = n3;
            Arrays.sort((int[])arrn2);
        }

        private static /* synthetic */ e a(Bundle bundle) {
            int n2 = bundle.getInt(e.a(0), -1);
            int[] arrn = bundle.getIntArray(e.a(1));
            int n3 = bundle.getInt(e.a(2), -1);
            boolean bl = false;
            if (n2 >= 0) {
                bl = false;
                if (n3 >= 0) {
                    bl = true;
                }
            }
            com.applovin.exoplayer2.l.a.a(bl);
            com.applovin.exoplayer2.l.a.b(arrn);
            return new e(n2, arrn, n3);
        }

        private static String a(int n2) {
            return Integer.toString((int)n2, (int)36);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                e e2 = (e)object;
                return this.a == e2.a && Arrays.equals((int[])this.b, (int[])e2.b) && this.d == e2.d;
            }
            return false;
        }

        public int hashCode() {
            return 31 * (31 * this.a + Arrays.hashCode((int[])this.b)) + this.d;
        }
    }

    protected static final class f
    implements Comparable<f> {
        public final boolean a;
        private final boolean b;
        private final boolean c;
        private final boolean d;
        private final int e;
        private final int f;
        private final int g;
        private final int h;
        private final boolean i;

        public f(v v2, c c2, int n2, String string) {
            boolean bl;
            block5 : {
                block4 : {
                    int n3;
                    int n4;
                    int n5;
                    int n6;
                    block3 : {
                        this.b = c.a(n2, false);
                        int n7 = v2.d & (-1 ^ c2.c);
                        boolean bl2 = (n7 & 1) != 0;
                        this.c = bl2;
                        boolean bl3 = (n7 & 2) != 0;
                        this.d = bl3;
                        n3 = Integer.MAX_VALUE;
                        s s2 = c2.H.isEmpty() ? s.a("") : c2.H;
                        for (int i2 = 0; i2 < s2.size(); ++i2) {
                            n5 = c.a(v2, (String)s2.get(i2), c2.J);
                            if (n5 <= 0) continue;
                            n3 = i2;
                            break block3;
                        }
                        n5 = 0;
                    }
                    this.e = n3;
                    this.f = n5;
                    this.g = n4 = Integer.bitCount((int)(v2.e & c2.I));
                    boolean bl4 = (1088 & v2.e) != 0;
                    this.i = bl4;
                    boolean bl5 = c.a(string) == null;
                    this.h = n6 = c.a(v2, string, bl5);
                    if (n5 > 0 || c2.H.isEmpty() && n4 > 0 || this.c) break block4;
                    boolean bl6 = this.d;
                    bl = false;
                    if (!bl6) break block5;
                    bl = false;
                    if (n6 <= 0) break block5;
                }
                bl = true;
            }
            this.a = bl;
        }

        public int a(f f2) {
            n n2 = n.a().b(this.b, f2.b).a((Object)this.e, (Object)f2.e, (Comparator)ai.b().a()).a(this.f, f2.f).a(this.g, f2.g).b(this.c, f2.c);
            Boolean bl = this.d;
            Boolean bl2 = f2.d;
            ai ai2 = this.f == 0 ? ai.b() : ai.b().a();
            n n3 = n2.a((Object)bl, (Object)bl2, (Comparator)ai2).a(this.h, f2.h);
            if (this.g == 0) {
                n3 = n3.a(this.i, f2.i);
            }
            return n3.b();
        }

        public /* synthetic */ int compareTo(Object object) {
            return this.a((f)object);
        }
    }

    protected static final class g
    implements Comparable<g> {
        public final boolean a;
        private final c b;
        private final boolean c;
        private final boolean d;
        private final int e;
        private final int f;
        private final int g;

        public g(v v2, c c2, int n2, boolean bl) {
            this.b = c2;
            boolean bl2 = true;
            int n3 = 0;
            boolean bl3 = !(!bl || v2.q != -1 && v2.q > c2.q || v2.r != -1 && v2.r > c2.r || v2.s != -1.0f && !(v2.s <= (float)c2.s) || v2.h != -1 && v2.h > c2.t);
            this.a = bl3;
            if (!bl || v2.q != -1 && v2.q < c2.u || v2.r != -1 && v2.r < c2.v || v2.s != -1.0f && !(v2.s >= (float)c2.w) || v2.h != -1 && v2.h < c2.x) {
                bl2 = false;
            }
            this.c = bl2;
            this.d = c.a(n2, false);
            this.e = v2.h;
            this.f = v2.b();
            int n4 = Integer.MAX_VALUE;
            while (n3 < c2.B.size()) {
                if (v2.l != null && v2.l.equals(c2.B.get(n3))) {
                    n4 = n3;
                    break;
                }
                ++n3;
            }
            this.g = n4;
        }

        public int a(g g2) {
            ai ai2 = this.a && this.d ? b : b.a();
            n n2 = n.a().b(this.d, g2.d).b(this.a, g2.a).b(this.c, g2.c).a((Object)this.g, (Object)g2.g, (Comparator)ai.b().a());
            Integer n3 = this.e;
            Integer n4 = g2.e;
            ai ai3 = this.b.K ? b.a() : c;
            return n2.a((Object)n3, (Object)n4, (Comparator)ai3).a((Object)this.f, (Object)g2.f, (Comparator)ai2).a((Object)this.e, (Object)g2.e, (Comparator)ai2).b();
        }

        public /* synthetic */ int compareTo(Object object) {
            return this.a((g)object);
        }
    }

}

