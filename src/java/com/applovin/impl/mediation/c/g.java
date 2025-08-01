/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.b.c
 *  com.applovin.impl.sdk.e.z
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.c;

import com.applovin.impl.sdk.b.c;
import com.applovin.impl.sdk.e.z;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import org.json.JSONObject;

public class g
extends z {
    private final com.applovin.impl.mediation.a.c a;

    public g(com.applovin.impl.mediation.a.c c2, o o2) {
        super("TaskReportMaxReward", o2);
        this.a = c2;
    }

    protected String a() {
        return "2.0/mcr";
    }

    protected void a(int n2) {
        super.a(n2);
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to report reward for mediated ad: ");
            stringBuilder.append((Object)this.a);
            stringBuilder.append(" - error code: ");
            stringBuilder.append(n2);
            y2.b(string2, stringBuilder.toString());
        }
    }

    protected void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.a.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.a.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.a.aq());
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

    protected c b() {
        return this.a.S();
    }

    protected void b(JSONObject jSONObject) {
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Reported reward successfully for mediated ad: ");
            stringBuilder.append((Object)this.a);
            y2.b(string2, stringBuilder.toString());
        }
    }

    protected void c() {
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No reward result was found for mediated ad: ");
            stringBuilder.append((Object)this.a);
            y2.e(string2, stringBuilder.toString());
        }
    }
}

