/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.a;

import com.applovin.impl.mediation.a.a;
import com.applovin.impl.mediation.g;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.mediation.MaxAdFormat;
import java.util.Map;
import org.json.JSONObject;

public abstract class e
extends a {
    protected e(int n2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, g g2, o o2) {
        super(n2, map, jSONObject, jSONObject2, g2, o2);
    }

    public int P() {
        MaxAdFormat maxAdFormat = this.getFormat();
        Object object = maxAdFormat == MaxAdFormat.BANNER ? b.cb : (maxAdFormat == MaxAdFormat.MREC ? b.cd : (maxAdFormat == MaxAdFormat.LEADER ? b.cf : (maxAdFormat == MaxAdFormat.NATIVE ? b.ch : null)));
        if (object != null) {
            return this.b("viewability_min_width", (Integer)this.b.a(object));
        }
        return 0;
    }

    public int Q() {
        MaxAdFormat maxAdFormat = this.getFormat();
        Object object = maxAdFormat == MaxAdFormat.BANNER ? b.cc : (maxAdFormat == MaxAdFormat.MREC ? b.ce : (maxAdFormat == MaxAdFormat.LEADER ? b.cg : (maxAdFormat == MaxAdFormat.NATIVE ? b.ci : null)));
        if (object != null) {
            return this.b("viewability_min_height", (Integer)this.b.a(object));
        }
        return 0;
    }

    public float R() {
        return this.a("viewability_min_alpha", ((Float)this.b.a(com.applovin.impl.sdk.c.a.cj)).floatValue() / 100.0f);
    }

    public int S() {
        return this.b("viewability_min_pixels", -1);
    }

    public float T() {
        return this.a("viewability_min_percentage_dp", -1.0f);
    }

    public float W() {
        return this.a("viewability_min_percentage_pixels", -1.0f);
    }

    public boolean X() {
        return this.S() >= 0 || this.T() >= 0.0f || this.W() >= 0.0f;
        {
        }
    }

    public long Y() {
        return this.b("viewability_timer_min_visible_ms", (Long)this.b.a(com.applovin.impl.sdk.c.a.ck));
    }
}

