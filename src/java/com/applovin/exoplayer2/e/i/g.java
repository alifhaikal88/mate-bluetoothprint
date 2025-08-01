/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$a
 *  com.applovin.exoplayer2.e.i.ad$b
 *  com.applovin.exoplayer2.e.i.ad$c
 *  com.applovin.exoplayer2.e.i.af
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.exoplayer2.e.i;

import android.util.SparseArray;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.af;
import com.applovin.exoplayer2.e.i.b;
import com.applovin.exoplayer2.e.i.d;
import com.applovin.exoplayer2.e.i.f;
import com.applovin.exoplayer2.e.i.h;
import com.applovin.exoplayer2.e.i.i;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.i.k;
import com.applovin.exoplayer2.e.i.l;
import com.applovin.exoplayer2.e.i.m;
import com.applovin.exoplayer2.e.i.n;
import com.applovin.exoplayer2.e.i.o;
import com.applovin.exoplayer2.e.i.p;
import com.applovin.exoplayer2.e.i.q;
import com.applovin.exoplayer2.e.i.s;
import com.applovin.exoplayer2.e.i.t;
import com.applovin.exoplayer2.e.i.x;
import com.applovin.exoplayer2.e.i.y;
import com.applovin.exoplayer2.e.i.z;
import com.applovin.exoplayer2.l.e;
import com.applovin.exoplayer2.v;
import java.util.ArrayList;
import java.util.List;

public final class g
implements ad.c {
    private final int a;
    private final List<v> b;

    public g() {
        this(0);
    }

    public g(int n2) {
        this(n2, com.applovin.exoplayer2.common.a.s.g());
    }

    public g(int n2, List<v> list) {
        this.a = n2;
        this.b = list;
    }

    private z a(ad.b b2) {
        return new z(this.c(b2));
    }

    private boolean a(int n2) {
        return (n2 & this.a) != 0;
    }

    private af b(ad.b b2) {
        return new af(this.c(b2));
    }

    private List<v> c(ad.b b2) {
        if (this.a(32)) {
            return this.b;
        }
        com.applovin.exoplayer2.l.y y2 = new com.applovin.exoplayer2.l.y(b2.d);
        ArrayList arrayList = this.b;
        while (y2.a() > 0) {
            int n2 = y2.h();
            int n3 = y2.h() + y2.c();
            if (n2 == 134) {
                arrayList = new ArrayList();
                int n4 = 31 & y2.h();
                for (int i2 = 0; i2 < n4; ++i2) {
                    int n5;
                    String string;
                    String string2 = y2.f(3);
                    int n6 = y2.h();
                    int n7 = n6 & 128;
                    boolean bl = true;
                    boolean bl2 = n7 != 0;
                    if (bl2) {
                        n5 = n6 & 63;
                        string = "application/cea-708";
                    } else {
                        string = "application/cea-608";
                        n5 = 1;
                    }
                    byte by = (byte)y2.h();
                    y2.e((int)bl);
                    List<byte[]> list = null;
                    if (bl2) {
                        if ((by & 64) == 0) {
                            bl = false;
                        }
                        list = e.a(bl);
                    }
                    arrayList.add((Object)new v.a().f(string).c(string2).p(n5).a(list).a());
                }
            }
            y2.d(n3);
        }
        return arrayList;
    }

    public SparseArray<ad> a() {
        return new SparseArray();
    }

    public ad a(int n2, ad.b b2) {
        block11 : {
            block12 : {
                block13 : {
                    block14 : {
                        block15 : {
                            block16 : {
                                block17 : {
                                    block18 : {
                                        block19 : {
                                            block20 : {
                                                block21 : {
                                                    block22 : {
                                                        if (n2 == 2) break block11;
                                                        if (n2 == 3 || n2 == 4) break block12;
                                                        if (n2 == 21) break block13;
                                                        if (n2 == 27) break block14;
                                                        if (n2 == 36) break block15;
                                                        if (n2 == 89) break block16;
                                                        if (n2 == 138) break block17;
                                                        if (n2 == 172) break block18;
                                                        if (n2 == 257) break block19;
                                                        if (n2 == 129) break block20;
                                                        if (n2 == 130) break block21;
                                                        if (n2 == 134) break block22;
                                                        if (n2 != 135) {
                                                            switch (n2) {
                                                                default: {
                                                                    return null;
                                                                }
                                                                case 17: {
                                                                    if (this.a(2)) {
                                                                        return null;
                                                                    }
                                                                    return new t(new p(b2.b));
                                                                }
                                                                case 16: {
                                                                    return new t(new l(this.b(b2)));
                                                                }
                                                                case 15: 
                                                            }
                                                            if (this.a(2)) {
                                                                return null;
                                                            }
                                                            return new t(new f(false, b2.b));
                                                        }
                                                        break block20;
                                                    }
                                                    if (this.a(16)) {
                                                        return null;
                                                    }
                                                    return new y(new s("application/x-scte35"));
                                                }
                                                if (!this.a(64)) {
                                                    return null;
                                                }
                                                break block17;
                                            }
                                            return new t(new b(b2.b));
                                        }
                                        return new y(new s("application/vnd.dvb.ait"));
                                    }
                                    return new t(new d(b2.b));
                                }
                                return new t(new h(b2.b));
                            }
                            return new t(new i((List<ad.a>)b2.c));
                        }
                        return new t(new n(this.a(b2)));
                    }
                    if (this.a(4)) {
                        return null;
                    }
                    return new t(new m(this.a(b2), this.a(1), this.a(8)));
                }
                return new t(new o());
            }
            return new t(new q(b2.b));
        }
        return new t(new k(this.b(b2)));
    }
}

