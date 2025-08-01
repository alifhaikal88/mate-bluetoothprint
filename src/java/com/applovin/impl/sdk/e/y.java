/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.b.c;
import com.applovin.impl.sdk.e.z;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

public class y
extends z {
    private final e a;

    public y(e e2, o o2) {
        super("TaskReportAppLovinReward", o2);
        this.a = e2;
    }

    @Override
    protected String a() {
        return "2.0/cr";
    }

    @Override
    protected void a(int n2) {
        super.a(n2);
        if (com.applovin.impl.sdk.y.a()) {
            com.applovin.impl.sdk.y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to report reward for ad: ");
            stringBuilder.append((Object)this.a);
            stringBuilder.append(" - error code: ");
            stringBuilder.append(n2);
            y2.e(string2, stringBuilder.toString());
        }
    }

    @Override
    protected void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "zone_id", this.a.getAdZone().a());
        JsonUtils.putInt(jSONObject, "fire_percent", this.a.aj());
        String string2 = this.a.getClCode();
        if (!StringUtils.isValidString(string2)) {
            string2 = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", string2);
    }

    @Override
    protected c b() {
        return this.a.aN();
    }

    @Override
    protected void b(JSONObject jSONObject) {
        if (com.applovin.impl.sdk.y.a()) {
            com.applovin.impl.sdk.y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Reported reward successfully for ad: ");
            stringBuilder.append((Object)this.a);
            y2.b(string2, stringBuilder.toString());
        }
    }

    @Override
    protected void c() {
        if (com.applovin.impl.sdk.y.a()) {
            com.applovin.impl.sdk.y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No reward result was found for ad: ");
            stringBuilder.append((Object)this.a);
            y2.e(string2, stringBuilder.toString());
        }
    }
}

