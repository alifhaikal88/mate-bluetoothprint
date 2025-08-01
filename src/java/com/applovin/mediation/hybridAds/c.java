/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Color
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.applovin.mediation.hybridAds;

import android.graphics.Color;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

public class c {
    private final JSONObject a;

    public c(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.a = jSONObject;
    }

    public int a() {
        String string2 = JsonUtils.getString(this.a, "background_color", null);
        if (string2 != null) {
            return Color.parseColor((String)string2);
        }
        return -16777216;
    }

    public int b() {
        return JsonUtils.getInt(this.a, "close_button_top_margin", 20);
    }

    public int c() {
        return JsonUtils.getInt(this.a, "close_button_h_margin", 5);
    }

    public int d() {
        return JsonUtils.getInt(this.a, "close_button_size", 30);
    }

    public int e() {
        return JsonUtils.getInt(this.a, "close_button_extended_touch_area_size", 10);
    }

    public long f() {
        return JsonUtils.getLong(this.a, "close_button_delay_ms", 3000L);
    }
}

