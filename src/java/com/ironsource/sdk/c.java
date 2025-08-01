/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.sdk.utils.SDKUtils
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk;

import com.ironsource.sdk.b;
import com.ironsource.sdk.d;
import com.ironsource.sdk.j.a;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class c {
    public boolean a = false;
    public boolean b = false;
    public com.ironsource.sdk.a c = null;
    public Map<String, String> d;
    public boolean e;
    private String f;
    private final a g;

    public c(String string, a a2) {
        this.f = SDKUtils.requireNonEmptyOrNull((String)string, (String)"Instance name can't be null");
        this.g = (a)SDKUtils.requireNonNull((Object)a2, (String)"AdListener name can't be null");
    }

    public final b a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", (Object)this.f);
            jSONObject.put("rewarded", this.a);
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        String string = !this.b && !this.e ? d.a(jSONObject) : d.a();
        String string2 = string;
        b b2 = new b(string2, this.f, this.a, this.b, this.e, this.d, this.g, this.c);
        return b2;
    }
}

