/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.exoplayer2.l.q
 *  java.lang.Class
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.List
 */
package com.applovin.exoplayer2.h;

import android.os.Bundle;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.h.ac$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.c;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class ac
implements g {
    public static final g.a<ac> b = ac$$ExternalSyntheticLambda0.INSTANCE;
    public final int a;
    private final v[] c;
    private int d;

    public static /* synthetic */ ac $r8$lambda$3yD5w5X7IYda14ORt2C9iYsbEhQ(Bundle bundle) {
        return ac.a(bundle);
    }

    public /* varargs */ ac(v ... arrv) {
        boolean bl = arrv.length > 0;
        a.a(bl);
        this.c = arrv;
        this.a = arrv.length;
        this.a();
    }

    private static /* synthetic */ ac a(Bundle bundle) {
        return new ac((v[])c.a(v.F, (List<Bundle>)bundle.getParcelableArrayList(ac.b(0)), s.g()).toArray((Object[])new v[0]));
    }

    private static String a(String string2) {
        if (string2 == null || string2.equals((Object)"und")) {
            string2 = "";
        }
        return string2;
    }

    private void a() {
        v[] arrv;
        String string2 = ac.a(this.c[0].c);
        int n2 = ac.c(this.c[0].e);
        for (int i2 = 1; i2 < (arrv = this.c).length; ++i2) {
            if (!string2.equals((Object)ac.a(arrv[i2].c))) {
                ac.a("languages", this.c[0].c, this.c[i2].c, i2);
                return;
            }
            if (n2 == ac.c(this.c[i2].e)) continue;
            ac.a("role flags", Integer.toBinaryString((int)this.c[0].e), Integer.toBinaryString((int)this.c[i2].e), i2);
            return;
        }
    }

    private static void a(String string2, String string3, String string4, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Different ");
        stringBuilder.append(string2);
        stringBuilder.append(" combined in one TrackGroup: '");
        stringBuilder.append(string3);
        stringBuilder.append("' (track 0) and '");
        stringBuilder.append(string4);
        stringBuilder.append("' (track ");
        stringBuilder.append(n2);
        stringBuilder.append(")");
        q.c((String)"TrackGroup", (String)"", (Throwable)new IllegalStateException(stringBuilder.toString()));
    }

    private static String b(int n2) {
        return Integer.toString((int)n2, (int)36);
    }

    private static int c(int n2) {
        return n2 | 16384;
    }

    public int a(v v2) {
        v[] arrv;
        for (int i2 = 0; i2 < (arrv = this.c).length; ++i2) {
            if (v2 != arrv[i2]) continue;
            return i2;
        }
        return -1;
    }

    public v a(int n2) {
        return this.c[n2];
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            ac ac2 = (ac)object;
            return this.a == ac2.a && Arrays.equals((Object[])this.c, (Object[])ac2.c);
        }
        return false;
    }

    public int hashCode() {
        if (this.d == 0) {
            this.d = 527 + Arrays.hashCode((Object[])this.c);
        }
        return this.d;
    }
}

