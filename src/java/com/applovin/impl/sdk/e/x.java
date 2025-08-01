/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.c
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.e.x$1
 *  com.applovin.impl.sdk.network.b
 *  com.applovin.impl.sdk.network.b$a
 *  com.applovin.impl.sdk.o
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import android.text.TextUtils;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.c.c;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import org.json.JSONObject;

public abstract class x<T>
extends d
implements b.d<T> {
    private final com.applovin.impl.sdk.network.c<T> a;
    private final b.d<T> b;
    private r.b c = r.b.c;
    private b<String> d = null;
    protected b.a e;
    private b<String> i = null;

    public x(com.applovin.impl.sdk.network.c<T> c2, o o2) {
        this(c2, o2, false);
    }

    public x(com.applovin.impl.sdk.network.c<T> c2, o o2, boolean bl) {
        super("TaskRepeatRequest", o2, bl);
        if (c2 != null) {
            this.a(c2.a());
            this.a = c2;
            this.e = new b.a();
            this.b = new 1(this, o2);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }

    static /* synthetic */ com.applovin.impl.sdk.network.c a(x x2) {
        return x2.a;
    }

    static /* synthetic */ void a(x x2, b b2) {
        x2.c(b2);
    }

    static /* synthetic */ b b(x x2) {
        return x2.d;
    }

    static /* synthetic */ r.b c(x x2) {
        return x2.c;
    }

    private <ST> void c(b<ST> b2) {
        if (b2 != null) {
            this.d().H().a(b2, b2.b());
        }
    }

    static /* synthetic */ b d(x x2) {
        return x2.i;
    }

    @Override
    public abstract void a(int var1, String var2, T var3);

    public void a(b<String> b2) {
        this.d = b2;
    }

    public void a(r.b b2) {
        this.c = b2;
    }

    @Override
    public abstract void a(T var1, int var2);

    public void b(b<String> b2) {
        this.i = b2;
    }

    public void run() {
        com.applovin.impl.sdk.network.b b2 = this.d().I();
        if (!this.d().c() && !this.d().d()) {
            y.j("AppLovinSdk", "AppLovin SDK is disabled");
            this.a(-22, null, null);
            return;
        }
        if (StringUtils.isValidString(this.a.a()) && this.a.a().length() >= 4) {
            if (TextUtils.isEmpty((CharSequence)this.a.b())) {
                String string2 = this.a.e() != null ? "POST" : "GET";
                this.a.b(string2);
            }
            b2.a(this.a, this.e, this.b);
            return;
        }
        if (y.a()) {
            this.h.e(this.g, "Task has an invalid or null request endpoint.");
        }
        this.a(-900, null, null);
    }
}

