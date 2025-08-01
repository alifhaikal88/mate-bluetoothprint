/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.model.b
 *  com.ironsource.mediationsdk.model.c
 *  com.ironsource.mediationsdk.model.r
 *  com.ironsource.mediationsdk.utils.b
 *  com.ironsource.mediationsdk.utils.i
 *  com.ironsource.mediationsdk.utils.n
 *  com.ironsource.sdk.g.c
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.ironsource.sdk.a;

import com.ironsource.mediationsdk.model.b;
import com.ironsource.mediationsdk.model.c;
import com.ironsource.mediationsdk.model.r;
import com.ironsource.mediationsdk.utils.i;
import com.ironsource.mediationsdk.utils.n;
import com.ironsource.sdk.f.a;
import com.ironsource.sdk.g.d;
import java.util.Map;

public class g {
    private d a;
    private r b;
    private n c;
    private boolean d;
    private a e;
    private com.ironsource.mediationsdk.utils.b f;
    private c g;
    private i h;
    private b i;

    public g() {
        this.a = new d();
    }

    public g(d d2, r r2, n n2, boolean bl, a a2, com.ironsource.mediationsdk.utils.b b2, c c2, i i2, b b3) {
        this.a = d2;
        this.b = r2;
        this.c = n2;
        this.d = bl;
        this.e = a2;
        this.f = b2;
        this.g = c2;
        this.h = i2;
        this.i = b3;
    }

    public static d.e a(com.ironsource.sdk.g.c c2, d.e e2) {
        if (c2 == null) {
            return e2;
        }
        if (c2.d == null) {
            return e2;
        }
        if (c2.d.get((Object)"rewarded") == null) {
            return e2;
        }
        if (Boolean.parseBoolean((String)((String)c2.d.get((Object)"rewarded")))) {
            return d.e.e;
        }
        return d.e.c;
    }

    public static boolean a(com.ironsource.sdk.g.c c2) {
        if (c2 == null) {
            return false;
        }
        if (c2.d.get((Object)"inAppBidding") == null) {
            return false;
        }
        return Boolean.parseBoolean((String)((String)c2.d.get((Object)"inAppBidding")));
    }

    public d a() {
        return this.a;
    }

    public r b() {
        return this.b;
    }

    public n c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public a e() {
        return this.e;
    }

    public com.ironsource.mediationsdk.utils.b f() {
        return this.f;
    }

    public c g() {
        return this.g;
    }

    public i h() {
        return this.h;
    }

    public b i() {
        return this.i;
    }
}

