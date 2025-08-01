/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.a;

import com.applovin.impl.mediation.a.f;
import com.applovin.impl.sdk.o;
import java.util.Map;
import org.json.JSONObject;

public class h
extends f {
    public h(Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, o o2) {
        super(map, jSONObject, jSONObject2, o2);
    }

    public boolean a() {
        return this.b("only_collect_signal_when_initialized", false);
    }

    public boolean b() {
        return this.b("use_cached_adapter", true);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SignalProviderSpec{adObject=");
        stringBuilder.append((Object)this.aa());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

