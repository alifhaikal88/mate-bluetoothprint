/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.b.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.c;

import com.applovin.impl.sdk.b.c;
import com.applovin.impl.sdk.e.ae;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONObject;

public class h
extends ae {
    private final com.applovin.impl.mediation.a.c a;

    public h(com.applovin.impl.mediation.a.c c2, o o2) {
        super("TaskValidateMaxReward", o2);
        this.a = c2;
    }

    protected String a() {
        return "2.0/mvr";
    }

    protected void a(int n2) {
        super.a(n2);
        String string2 = n2 >= 400 && n2 < 500 ? "rejected" : "network_timeout";
        this.a.a(c.a((String)string2));
    }

    @Override
    protected void a(c c2) {
        this.a.a(c2);
    }

    protected void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.a.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.a.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.a.aq());
        JsonUtils.putString(jSONObject, "ad_format", this.a.getFormat().getLabel());
        String string2 = this.a.P();
        if (!StringUtils.isValidString(string2)) {
            string2 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", string2);
        String string3 = this.a.a();
        if (!StringUtils.isValidString(string3)) {
            string3 = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", string3);
    }

    @Override
    protected boolean b() {
        return this.a.Q();
    }
}

