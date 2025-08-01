/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.mediation.a;

import com.applovin.impl.mediation.a.h;

public class g {
    private final h a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;

    private g(h h2, com.applovin.impl.mediation.g g2, String string2, String string3) {
        this.a = h2;
        this.d = string2;
        this.e = string3;
        if (g2 != null) {
            this.b = g2.h();
            this.c = g2.i();
            return;
        }
        this.b = null;
        this.c = null;
    }

    public static g a(h h2, com.applovin.impl.mediation.g g2, String string2) {
        if (h2 != null) {
            if (g2 != null) {
                return new g(h2, g2, string2, null);
            }
            throw new IllegalArgumentException("No adapterWrapper specified");
        }
        throw new IllegalArgumentException("No spec specified");
    }

    public static g a(h h2, String string2) {
        return g.b(h2, null, string2);
    }

    public static g b(h h2, com.applovin.impl.mediation.g g2, String string2) {
        if (h2 != null) {
            return new g(h2, g2, null, string2);
        }
        throw new IllegalArgumentException("No spec specified");
    }

    public h a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SignalCollectionResult{mSignalProviderSpec=");
        stringBuilder.append((Object)this.a);
        stringBuilder.append(", mSdkVersion='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append(", mAdapterVersion='");
        stringBuilder.append(this.c);
        stringBuilder.append('\'');
        stringBuilder.append(", mSignalDataLength='");
        String string2 = this.d;
        int n2 = string2 != null ? string2.length() : 0;
        stringBuilder.append(n2);
        stringBuilder.append('\'');
        stringBuilder.append(", mErrorMessage=");
        stringBuilder.append(this.e);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static interface a {
        public void a(g var1);
    }

}

