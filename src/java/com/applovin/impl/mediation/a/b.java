/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  java.lang.Boolean
 *  java.lang.IllegalStateException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.a;

import com.applovin.impl.mediation.a.a;
import com.applovin.impl.mediation.a.e;
import com.applovin.impl.mediation.g;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.w;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;
import org.json.JSONObject;

public class b
extends e {
    public b(int n2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, o o2) {
        super(n2, map, jSONObject, jSONObject2, null, o2);
    }

    private b(b b2, g g2) {
        super(b2.H(), b2.ak(), b2.aa(), b2.Z(), g2, b2.b);
    }

    public int I() {
        int n2 = this.b("ad_view_width", -2);
        if (n2 == -2) {
            MaxAdFormat maxAdFormat = this.getFormat();
            if (maxAdFormat.isAdViewAd()) {
                return maxAdFormat.getSize().getWidth();
            }
            throw new IllegalStateException("Invalid ad format");
        }
        return n2;
    }

    public int J() {
        int n2 = this.b("ad_view_height", -2);
        if (n2 == -2) {
            MaxAdFormat maxAdFormat = this.getFormat();
            if (maxAdFormat.isAdViewAd()) {
                return maxAdFormat.getSize().getHeight();
            }
            throw new IllegalStateException("Invalid ad format");
        }
        return n2;
    }

    public long K() {
        return this.b("viewability_imp_delay_ms", (Long)this.b.a(com.applovin.impl.sdk.c.b.ca));
    }

    public boolean L() {
        return this.M() >= 0L;
    }

    public long M() {
        long l2 = this.b("ad_refresh_ms", -1L);
        if (l2 >= 0L) {
            return l2;
        }
        return this.a("ad_refresh_ms", (Long)this.b.a(com.applovin.impl.sdk.c.a.l));
    }

    public boolean N() {
        return this.b("proe", (Boolean)this.b.a(com.applovin.impl.sdk.c.a.J));
    }

    public long O() {
        return w.c((String)this.b("bg_color", (String)null));
    }

    @Override
    public a a(g g2) {
        return new b(this, g2);
    }
}

