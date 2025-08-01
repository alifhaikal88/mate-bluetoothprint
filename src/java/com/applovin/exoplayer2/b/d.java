/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.AudioAttributes
 *  android.media.AudioAttributes$Builder
 *  android.os.Bundle
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.b;

import android.media.AudioAttributes;
import android.os.Bundle;
import com.applovin.exoplayer2.b.d$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.l.ai;

public final class d
implements g {
    public static final d a = new a().a();
    public static final g.a<d> f = d$$ExternalSyntheticLambda0.INSTANCE;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    private AudioAttributes g;

    public static /* synthetic */ d $r8$lambda$NANoQ9eKmDGd6z_rIxyYJixHRKo(Bundle bundle) {
        return d.a(bundle);
    }

    private d(int n2, int n3, int n4, int n5) {
        this.b = n2;
        this.c = n3;
        this.d = n4;
        this.e = n5;
    }

    private static /* synthetic */ d a(Bundle bundle) {
        a a2 = new a();
        if (bundle.containsKey(d.a(0))) {
            a2.a(bundle.getInt(d.a(0)));
        }
        if (bundle.containsKey(d.a(1))) {
            a2.b(bundle.getInt(d.a(1)));
        }
        if (bundle.containsKey(d.a(2))) {
            a2.c(bundle.getInt(d.a(2)));
        }
        if (bundle.containsKey(d.a(3))) {
            a2.d(bundle.getInt(d.a(3)));
        }
        return a2.a();
    }

    private static String a(int n2) {
        return Integer.toString((int)n2, (int)36);
    }

    public AudioAttributes a() {
        if (this.g == null) {
            AudioAttributes.Builder builder = new AudioAttributes.Builder().setContentType(this.b).setFlags(this.c).setUsage(this.d);
            if (ai.a >= 29) {
                builder.setAllowedCapturePolicy(this.e);
            }
            this.g = builder.build();
        }
        return this.g;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            d d2 = (d)object;
            return this.b == d2.b && this.c == d2.c && this.d == d2.d && this.e == d2.e;
        }
        return false;
    }

    public int hashCode() {
        return 31 * (31 * (31 * (527 + this.b) + this.c) + this.d) + this.e;
    }

    public static final class a {
        private int a = 0;
        private int b = 0;
        private int c = 1;
        private int d = 1;

        public a a(int n2) {
            this.a = n2;
            return this;
        }

        public d a() {
            d d2 = new d(this.a, this.b, this.c, this.d);
            return d2;
        }

        public a b(int n2) {
            this.b = n2;
            return this;
        }

        public a c(int n2) {
            this.c = n2;
            return this;
        }

        public a d(int n2) {
            this.d = n2;
            return this;
        }
    }

}

