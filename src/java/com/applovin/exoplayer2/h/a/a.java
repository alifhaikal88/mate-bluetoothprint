/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.os.Bundle
 *  com.applovin.exoplayer2.g
 *  com.applovin.exoplayer2.g$a
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.h.a;

import android.net.Uri;
import android.os.Bundle;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.h.a.a$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.h.a.a$a$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.l.ai;
import java.util.ArrayList;
import java.util.Arrays;

public final class a
implements g {
    public static final a a;
    public static final g.a<a> g;
    private static final a h;
    public final Object b;
    public final int c;
    public final long d;
    public final long e;
    public final int f;
    private final a[] i;

    public static /* synthetic */ a $r8$lambda$2p1n5BxXRSnKN0UtXAxHS7pCzek(Bundle bundle) {
        return a.a(bundle);
    }

    static {
        a a2;
        a = a2 = new a(null, new a[0], 0L, -9223372036854775807L, 0);
        h = new a(0L).b(0);
        g = a$$ExternalSyntheticLambda0.INSTANCE;
    }

    private a(Object object, a[] arra, long l2, long l3, int n2) {
        this.b = object;
        this.d = l2;
        this.e = l3;
        this.c = n2 + arra.length;
        this.i = arra;
        this.f = n2;
    }

    private static a a(Bundle bundle) {
        a[] arra;
        ArrayList arrayList = bundle.getParcelableArrayList(a.b(1));
        if (arrayList == null) {
            arra = new a[]{};
        } else {
            a[] arra2 = new a[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                arra2[i2] = (a)a.h.fromBundle((Bundle)arrayList.get(i2));
            }
            arra = arra2;
        }
        long l2 = bundle.getLong(a.b(2), 0L);
        long l3 = bundle.getLong(a.b(3), -9223372036854775807L);
        int n2 = bundle.getInt(a.b(4));
        a a2 = new a(null, arra, l2, l3, n2);
        return a2;
    }

    private boolean a(long l2, long l3, int n2) {
        long l4;
        block5 : {
            boolean bl;
            block7 : {
                block6 : {
                    if (l2 == Long.MIN_VALUE) {
                        return false;
                    }
                    l4 = this.a((int)n2).a;
                    if (l4 != Long.MIN_VALUE) break block5;
                    if (l3 == -9223372036854775807L) break block6;
                    long l5 = l2 LCMP l3;
                    bl = false;
                    if (l5 >= 0) break block7;
                }
                bl = true;
            }
            return bl;
        }
        long l6 = l2 LCMP l4;
        boolean bl = false;
        if (l6 < 0) {
            bl = true;
        }
        return bl;
    }

    private static String b(int n2) {
        return Integer.toString((int)n2, (int)36);
    }

    public int a(long l2, long l3) {
        int n2;
        for (n2 = -1 + this.c; n2 >= 0 && this.a(l2, l3, n2); --n2) {
        }
        if (n2 >= 0 && this.a(n2).c()) {
            return n2;
        }
        return -1;
    }

    public a a(int n2) {
        int n3 = this.f;
        if (n2 < n3) {
            return h;
        }
        return this.i[n2 - n3];
    }

    public int b(long l2, long l3) {
        int n2 = -1;
        if (l2 != Long.MIN_VALUE) {
            int n3;
            if (l3 != -9223372036854775807L && l2 >= l3) {
                return n2;
            }
            for (n3 = this.f; n3 < this.c && (this.a((int)n3).a != Long.MIN_VALUE && this.a((int)n3).a <= l2 || !this.a(n3).b()); ++n3) {
            }
            if (n3 < this.c) {
                n2 = n3;
            }
        }
        return n2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            a a2 = (a)object;
            return ai.a((Object)this.b, (Object)a2.b) && this.c == a2.c && this.d == a2.d && this.e == a2.e && this.f == a2.f && Arrays.equals((Object[])this.i, (Object[])a2.i);
        }
        return false;
    }

    public int hashCode() {
        int n2 = 31 * this.c;
        Object object = this.b;
        int n3 = object == null ? 0 : object.hashCode();
        return 31 * (31 * (31 * (31 * (n2 + n3) + (int)this.d) + (int)this.e) + this.f) + Arrays.hashCode((Object[])this.i);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdPlaybackState(adsId=");
        stringBuilder.append(this.b);
        stringBuilder.append(", adResumePositionUs=");
        stringBuilder.append(this.d);
        stringBuilder.append(", adGroups=[");
        for (int i2 = 0; i2 < this.i.length; ++i2) {
            stringBuilder.append("adGroup(timeUs=");
            stringBuilder.append(this.i[i2].a);
            stringBuilder.append(", ads=[");
            for (int i3 = 0; i3 < this.i[i2].d.length; ++i3) {
                stringBuilder.append("ad(state=");
                int n2 = this.i[i2].d[i3];
                if (n2 != 0) {
                    if (n2 != 1) {
                        if (n2 != 2) {
                            if (n2 != 3) {
                                if (n2 != 4) {
                                    stringBuilder.append('?');
                                } else {
                                    stringBuilder.append('!');
                                }
                            } else {
                                stringBuilder.append('P');
                            }
                        } else {
                            stringBuilder.append('S');
                        }
                    } else {
                        stringBuilder.append('R');
                    }
                } else {
                    stringBuilder.append('_');
                }
                stringBuilder.append(", durationUs=");
                stringBuilder.append(this.i[i2].e[i3]);
                stringBuilder.append(')');
                if (i3 >= this.i[i2].d.length - 1) continue;
                stringBuilder.append(", ");
            }
            stringBuilder.append("])");
            if (i2 >= this.i.length - 1) continue;
            stringBuilder.append(", ");
        }
        stringBuilder.append("])");
        return stringBuilder.toString();
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    public static final class a
    implements g {
        public static final g.a<a> h = a$a$$ExternalSyntheticLambda0.INSTANCE;
        public final long a;
        public final int b;
        public final Uri[] c;
        public final int[] d;
        public final long[] e;
        public final long f;
        public final boolean g;

        public static /* synthetic */ a $r8$lambda$OH5TL4FbcMP-W80gUvyJgrWldQw(Bundle bundle) {
            return a.a(bundle);
        }

        public a(long l2) {
            this(l2, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        private a(long l2, int n2, int[] arrn, Uri[] arruri, long[] arrl, long l3, boolean bl) {
            boolean bl2 = arrn.length == arruri.length;
            com.applovin.exoplayer2.l.a.a(bl2);
            this.a = l2;
            this.b = n2;
            this.d = arrn;
            this.c = arruri;
            this.e = arrl;
            this.f = l3;
            this.g = bl;
        }

        private static a a(Bundle bundle) {
            long l2 = bundle.getLong(a.c(0));
            int n2 = bundle.getInt(a.c(1), -1);
            ArrayList arrayList = bundle.getParcelableArrayList(a.c(2));
            int[] arrn = bundle.getIntArray(a.c(3));
            long[] arrl = bundle.getLongArray(a.c(4));
            long l3 = bundle.getLong(a.c(5));
            boolean bl = bundle.getBoolean(a.c(6));
            if (arrn == null) {
                arrn = new int[]{};
            }
            int[] arrn2 = arrn;
            Uri[] arruri = arrayList == null ? new Uri[0] : (Uri[])arrayList.toArray((Object[])new Uri[0]);
            long[] arrl2 = arrl == null ? new long[0] : arrl;
            a a2 = new a(l2, n2, arrn2, arruri, arrl2, l3, bl);
            return a2;
        }

        private static int[] a(int[] arrn, int n2) {
            int n3 = arrn.length;
            int n4 = Math.max((int)n2, (int)n3);
            int[] arrn2 = Arrays.copyOf((int[])arrn, (int)n4);
            Arrays.fill((int[])arrn2, (int)n3, (int)n4, (int)0);
            return arrn2;
        }

        private static long[] a(long[] arrl, int n2) {
            int n3 = arrl.length;
            int n4 = Math.max((int)n2, (int)n3);
            long[] arrl2 = Arrays.copyOf((long[])arrl, (int)n4);
            Arrays.fill((long[])arrl2, (int)n3, (int)n4, (long)-9223372036854775807L);
            return arrl2;
        }

        private static String c(int n2) {
            return Integer.toString((int)n2, (int)36);
        }

        public int a() {
            return this.a(-1);
        }

        public int a(int n2) {
            int n3;
            int[] arrn;
            for (n3 = n2 + 1; n3 < (arrn = this.d).length && !this.g && arrn[n3] != 0; ++n3) {
                if (arrn[n3] != 1) continue;
                return n3;
            }
            return n3;
        }

        public a b(int n2) {
            int[] arrn = a.a(this.d, n2);
            long[] arrl = a.a(this.e, n2);
            Uri[] arruri = (Uri[])Arrays.copyOf((Object[])this.c, (int)n2);
            a a2 = new a(this.a, n2, arrn, arruri, arrl, this.f, this.g);
            return a2;
        }

        public boolean b() {
            return this.b == -1 || this.a() < this.b;
            {
            }
        }

        public boolean c() {
            if (this.b == -1) {
                return true;
            }
            for (int i2 = 0; i2 < this.b; ++i2) {
                int[] arrn = this.d;
                if (arrn[i2] != 0) {
                    if (arrn[i2] != 1) continue;
                    return true;
                }
                return true;
            }
            return false;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                a a2 = (a)object;
                return this.a == a2.a && this.b == a2.b && Arrays.equals((Object[])this.c, (Object[])a2.c) && Arrays.equals((int[])this.d, (int[])a2.d) && Arrays.equals((long[])this.e, (long[])a2.e) && this.f == a2.f && this.g == a2.g;
            }
            return false;
        }

        public int hashCode() {
            int n2 = 31 * this.b;
            long l2 = this.a;
            int n3 = 31 * (31 * (31 * (31 * (n2 + (int)(l2 ^ l2 >>> 32)) + Arrays.hashCode((Object[])this.c)) + Arrays.hashCode((int[])this.d)) + Arrays.hashCode((long[])this.e));
            long l3 = this.f;
            return 31 * (n3 + (int)(l3 ^ l3 >>> 32)) + this.g;
        }
    }

}

