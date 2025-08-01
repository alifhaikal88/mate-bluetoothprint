/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.exoplayer2.h.ad$
 *  com.applovin.exoplayer2.h.ad$$ExternalSyntheticLambda0
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.List
 */
package com.applovin.exoplayer2.h;

import android.os.Bundle;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.h.ac;
import com.applovin.exoplayer2.h.ad$;
import com.applovin.exoplayer2.l.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class ad
implements g {
    public static final ad a = new ad(new ac[0]);
    public static final g.a<ad> c = $ExternalSyntheticLambda0.INSTANCE;
    public final int b;
    private final ac[] d;
    private int e;

    public static /* synthetic */ ad $r8$lambda$DNrkjcj_HLADYiu2jRBWhzfe3Bs(Bundle bundle) {
        return ad.a(bundle);
    }

    public /* varargs */ ad(ac ... arrac) {
        this.d = arrac;
        this.b = arrac.length;
    }

    private static /* synthetic */ ad a(Bundle bundle) {
        return new ad((ac[])c.a(ac.b, (List<Bundle>)bundle.getParcelableArrayList(ad.b(0)), s.g()).toArray((Object[])new ac[0]));
    }

    private static String b(int n2) {
        return Integer.toString((int)n2, (int)36);
    }

    public int a(ac ac2) {
        for (int i2 = 0; i2 < this.b; ++i2) {
            if (this.d[i2] != ac2) continue;
            return i2;
        }
        return -1;
    }

    public ac a(int n2) {
        return this.d[n2];
    }

    public boolean a() {
        return this.b == 0;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            ad ad2 = (ad)object;
            return this.b == ad2.b && Arrays.equals((Object[])this.d, (Object[])ad2.d);
        }
        return false;
    }

    public int hashCode() {
        if (this.e == 0) {
            this.e = Arrays.hashCode((Object[])this.d);
        }
        return this.e;
    }
}

