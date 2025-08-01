/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  com.applovin.impl.sdk.b.c
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicReference
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.a;

import android.os.SystemClock;
import com.applovin.impl.mediation.a.a;
import com.applovin.impl.mediation.g;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

public class c
extends a
implements com.applovin.impl.sdk.ad.g {
    private final AtomicReference<com.applovin.impl.sdk.b.c> c;
    private final AtomicBoolean d;
    private final AtomicBoolean e = new AtomicBoolean();
    private boolean f;
    private boolean g;

    public c(int n2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, o o2) {
        super(n2, map, jSONObject, jSONObject2, null, o2);
        this.c = new AtomicReference();
        this.d = new AtomicBoolean();
    }

    private c(c c2, g g2) {
        super(c2.H(), c2.ak(), c2.aa(), c2.Z(), g2, c2.b);
        this.c = c2.c;
        this.d = c2.d;
    }

    private long X() {
        long l2 = this.b("ad_expiration_ms", -1L);
        if (l2 < 0L) {
            return this.a("ad_expiration_ms", (Long)this.b.a(com.applovin.impl.sdk.c.a.C));
        }
        return l2;
    }

    public long I() {
        long l2 = this.b("ad_hidden_timeout_ms", -1L);
        if (l2 >= 0L) {
            return l2;
        }
        return this.a("ad_hidden_timeout_ms", (Long)this.b.a(com.applovin.impl.sdk.c.a.G));
    }

    public boolean J() {
        if (this.b("schedule_ad_hidden_on_ad_dismiss", false).booleanValue()) {
            return true;
        }
        return this.a("schedule_ad_hidden_on_ad_dismiss", (Boolean)this.b.a(com.applovin.impl.sdk.c.a.H));
    }

    public long K() {
        long l2 = this.b("ad_hidden_on_ad_dismiss_callback_delay_ms", -1L);
        if (l2 >= 0L) {
            return l2;
        }
        return this.a("ad_hidden_on_ad_dismiss_callback_delay_ms", (Long)this.b.a(com.applovin.impl.sdk.c.a.I));
    }

    public long L() {
        if (this.C() > 0L) {
            return SystemClock.elapsedRealtime() - this.C();
        }
        return -1L;
    }

    public long M() {
        long l2 = this.b("fullscreen_display_delay_ms", -1L);
        if (l2 >= 0L) {
            return l2;
        }
        return (Long)this.b.a(com.applovin.impl.sdk.c.a.u);
    }

    public long N() {
        return this.b("ahdm", (Long)this.b.a(com.applovin.impl.sdk.c.a.w));
    }

    public boolean O() {
        return this.b("susaode", (Boolean)this.b.a(com.applovin.impl.sdk.c.a.v));
    }

    public String P() {
        return this.a("mcode", "");
    }

    public boolean Q() {
        return this.d.get();
    }

    public void R() {
        this.d.set(true);
    }

    public com.applovin.impl.sdk.b.c S() {
        return (com.applovin.impl.sdk.b.c)this.c.getAndSet(null);
    }

    public AtomicBoolean T() {
        return this.e;
    }

    @Override
    public long U() {
        long l2 = SystemClock.elapsedRealtime() - this.C();
        return this.X() - l2;
    }

    @Override
    public void V() {
        this.g = true;
    }

    public boolean W() {
        return this.f;
    }

    @Override
    public a a(g g2) {
        return new c(this, g2);
    }

    public void a(com.applovin.impl.sdk.b.c c2) {
        this.c.set((Object)c2);
    }

    public void a(boolean bl) {
        this.f = bl;
    }
}

