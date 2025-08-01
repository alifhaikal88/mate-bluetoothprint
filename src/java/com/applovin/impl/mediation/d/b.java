/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.mediation.c.b
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.d;

import com.applovin.impl.sdk.c.a;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.i;
import org.json.JSONObject;

public class b
extends i {
    private static final String[] a = new String[]{"ads", "settings", "auto_init_adapters", "test_mode_idfas", "test_mode_auto_init_adapters", "ad_unit_signal_providers"};
    private static final String[] b = new String[]{"ads", "settings", "signal_providers", "ad_unit_signal_providers"};

    public static String a(o o2) {
        return i.a((String)o2.a(a.c), "1.0/mediate", o2);
    }

    public static void a(JSONObject jSONObject) {
    }

    public static void a(JSONObject jSONObject, o o2) {
        if (JsonUtils.valueExists(jSONObject, "signal_providers")) {
            JSONObject jSONObject2 = JsonUtils.shallowCopy(jSONObject);
            JsonUtils.removeObjectsForKeys(jSONObject2, a);
            o2.a(d.L, (Object)jSONObject2.toString());
            com.applovin.impl.mediation.c.b.a((JSONObject)jSONObject2);
        }
    }

    public static String b(o o2) {
        return i.a((String)o2.a(a.d), "1.0/mediate", o2);
    }

    public static void b(JSONObject jSONObject, o o2) {
        if (JsonUtils.valueExists(jSONObject, "ad_unit_signal_providers")) {
            com.applovin.impl.mediation.c.b.a((JSONObject)jSONObject, (o)o2);
        }
    }

    public static String c(o o2) {
        return i.a((String)o2.a(a.c), "1.0/mediate_debug", o2);
    }

    public static void c(JSONObject jSONObject, o o2) {
        if (jSONObject.length() == 0) {
            return;
        }
        if (!JsonUtils.valueExists(jSONObject, "auto_init_adapters") && !JsonUtils.valueExists(jSONObject, "test_mode_auto_init_adapters")) {
            o2.b(d.M);
            return;
        }
        JSONObject jSONObject2 = JsonUtils.shallowCopy(jSONObject);
        JsonUtils.removeObjectsForKeys(jSONObject2, b);
        o2.a(d.M, (Object)jSONObject2.toString());
    }

    public static String d(o o2) {
        return i.a((String)o2.a(a.d), "1.0/mediate_debug", o2);
    }
}

