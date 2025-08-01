/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.i
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.r;
import java.util.Map;
import org.json.JSONObject;

public abstract class ab
extends d {
    protected ab(String string, o o2) {
        super(string, o2);
    }

    protected abstract String a();

    protected void a(int n2) {
        i.a((int)n2, (o)this.f);
    }

    protected abstract void a(JSONObject var1);

    void a(JSONObject jSONObject, final b.d<JSONObject> d2) {
        Map map = i.e((o)this.f);
        if (((Boolean)this.f.a(b.fS)).booleanValue() || ((Boolean)this.f.a(b.fL)).booleanValue()) {
            JsonUtils.putAll(jSONObject, map);
            map = null;
        }
        x<JSONObject> x2 = new x<JSONObject>(c.a(this.f).a(i.a((String)this.a(), (o)this.f)).c(i.b((String)this.a(), (o)this.f)).a((Map<String, String>)map).a(jSONObject).b("POST").f((Boolean)this.f.a(b.gb)).a(new JSONObject()).a((JSONObject)this.h()).a((JSONObject)r.a.a((Integer)this.f.a(b.fK))).a(), this.f){

            @Override
            public void a(int n2, String string, JSONObject jSONObject) {
                d2.a(n2, string, jSONObject);
            }

            @Override
            public void a(JSONObject jSONObject, int n2) {
                d2.a(jSONObject, n2);
            }
        };
        x2.a((b<String>)b.bj);
        x2.b((b<String>)b.bk);
        this.f.G().a((d)x2);
    }

    protected abstract int h();

    protected JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        String string = this.f.q();
        if (((Boolean)this.f.a(b.ef)).booleanValue() && StringUtils.isValidString(string)) {
            JsonUtils.putString(jSONObject, "cuid", string);
        }
        if (((Boolean)this.f.a(b.eh)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.f.r());
        }
        if (((Boolean)this.f.a(b.ej)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.f.s());
        }
        this.a(jSONObject);
        return jSONObject;
    }

}

