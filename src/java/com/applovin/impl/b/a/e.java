/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.b.a;

import com.applovin.impl.b.a.d;
import com.applovin.impl.b.a.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class e
extends d {
    public e(JSONObject jSONObject, o o2) {
        super(jSONObject, o2);
    }

    public String e() {
        return this.a("title");
    }

    public String f() {
        return this.a("message");
    }

    public List<f> g() {
        JSONArray jSONArray = JsonUtils.getJSONArray(this.b, "transitions", null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            f f2;
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i2, null);
            if (jSONObject == null || (f2 = f.a(jSONObject, this.a)) == null) continue;
            arrayList.add((Object)f2);
        }
        return arrayList;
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
        stringBuilder.append("title=");
        stringBuilder.append(this.e());
        stringBuilder.append("message=");
        stringBuilder.append(this.f());
        stringBuilder.append("actions=");
        stringBuilder.append(this.g());
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

