/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.x
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.c.b;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public final class p {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final a k;
    private final com.applovin.exoplayer2.g.a l;

    private p(int n2, int n3, int n4, int n5, int n6, int n7, int n8, long l2, a a2, com.applovin.exoplayer2.g.a a3) {
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.d = n5;
        this.e = n6;
        this.f = p.a(n6);
        this.g = n7;
        this.h = n8;
        this.i = p.b(n8);
        this.j = l2;
        this.k = a2;
        this.l = a3;
    }

    public p(byte[] arrby, int n2) {
        int n3;
        int n4;
        x x2 = new x(arrby);
        x2.a(n2 * 8);
        this.a = x2.c(16);
        this.b = x2.c(16);
        this.c = x2.c(24);
        this.d = x2.c(24);
        this.e = n4 = x2.c(20);
        this.f = p.a(n4);
        this.g = 1 + x2.c(3);
        this.h = n3 = 1 + x2.c(5);
        this.i = p.b(n3);
        this.j = x2.d(36);
        this.k = null;
        this.l = null;
    }

    private static int a(int n2) {
        switch (n2) {
            default: {
                return -1;
            }
            case 192000: {
                return 3;
            }
            case 176400: {
                return 2;
            }
            case 96000: {
                return 11;
            }
            case 88200: {
                return 1;
            }
            case 48000: {
                return 10;
            }
            case 44100: {
                return 9;
            }
            case 32000: {
                return 8;
            }
            case 24000: {
                return 7;
            }
            case 22050: {
                return 6;
            }
            case 16000: {
                return 5;
            }
            case 8000: 
        }
        return 4;
    }

    private static com.applovin.exoplayer2.g.a a(List<String> list, List<com.applovin.exoplayer2.g.c.a> list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string = (String)list.get(i2);
            String[] arrstring = ai.b(string, "=");
            if (arrstring.length != 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to parse Vorbis comment: ");
                stringBuilder.append(string);
                q.c((String)"FlacStreamMetadata", (String)stringBuilder.toString());
                continue;
            }
            arrayList.add((Object)new b(arrstring[0], arrstring[1]));
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new com.applovin.exoplayer2.g.a((List<? extends a.a>)arrayList);
    }

    private static int b(int n2) {
        if (n2 != 8) {
            if (n2 != 12) {
                if (n2 != 16) {
                    if (n2 != 20) {
                        if (n2 != 24) {
                            return -1;
                        }
                        return 6;
                    }
                    return 5;
                }
                return 4;
            }
            return 2;
        }
        return 1;
    }

    public long a() {
        long l2 = this.j;
        if (l2 == 0L) {
            return -9223372036854775807L;
        }
        return l2 * 1000000L / (long)this.e;
    }

    public long a(long l2) {
        return ai.a(l2 * (long)this.e / 1000000L, 0L, this.j - 1L);
    }

    public p a(a a2) {
        p p2 = new p(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, a2, this.l);
        return p2;
    }

    public p a(List<String> list) {
        com.applovin.exoplayer2.g.a a2 = this.a(p.a(list, (List<com.applovin.exoplayer2.g.c.a>)Collections.emptyList()));
        p p2 = new p(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, a2);
        return p2;
    }

    public com.applovin.exoplayer2.g.a a(com.applovin.exoplayer2.g.a a2) {
        com.applovin.exoplayer2.g.a a3 = this.l;
        if (a3 == null) {
            return a2;
        }
        return a3.a(a2);
    }

    public v a(byte[] arrby, com.applovin.exoplayer2.g.a a2) {
        arrby[4] = -128;
        int n2 = this.d;
        if (n2 <= 0) {
            n2 = -1;
        }
        com.applovin.exoplayer2.g.a a3 = this.a(a2);
        return new v.a().f("audio/flac").f(n2).k(this.g).l(this.e).a((List<byte[]>)Collections.singletonList((Object)arrby)).a(a3).a();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public long b() {
        long l2;
        long l3;
        int n2 = this.d;
        if (n2 > 0) {
            l3 = ((long)n2 + (long)this.c) / 2L;
            l2 = 1L;
            do {
                return l3 + l2;
                break;
            } while (true);
        }
        int n3 = this.a;
        long l4 = n3 == this.b && n3 > 0 ? (long)n3 : 4096L;
        l3 = l4 * (long)this.g * (long)this.h / 8L;
        l2 = 64L;
        return l3 + l2;
    }

    public p b(List<com.applovin.exoplayer2.g.c.a> list) {
        com.applovin.exoplayer2.g.a a2 = this.a(p.a((List<String>)Collections.emptyList(), list));
        p p2 = new p(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, a2);
        return p2;
    }

    public static class a {
        public final long[] a;
        public final long[] b;

        public a(long[] arrl, long[] arrl2) {
            this.a = arrl;
            this.b = arrl2;
        }
    }

}

