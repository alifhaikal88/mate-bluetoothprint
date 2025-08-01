/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.impl.b.a;

import com.applovin.impl.b.a.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

public class g
extends d {
    private Map<String, String> c;

    public g(JSONObject jSONObject, o o2) {
        super(jSONObject, o2);
    }

    public void a(Map<String, String> map) {
        this.c = map;
    }

    public String e() {
        return JsonUtils.getString(this.b, "name", null);
    }

    public Map<String, String> f() {
        return this.c;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConsentFlowState{id=");
        stringBuilder.append(this.a());
        stringBuilder.append("type=");
        stringBuilder.append((Object)this.b());
        stringBuilder.append("isInitialState=");
        stringBuilder.append(this.c());
        stringBuilder.append("name=");
        stringBuilder.append(this.e());
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

