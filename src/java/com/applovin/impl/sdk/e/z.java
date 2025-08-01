/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.b.c;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.ab;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.y;
import java.util.Map;
import org.json.JSONObject;

public abstract class z
extends ab {
    protected z(String string2, o o2) {
        super(string2, o2);
    }

    private JSONObject a(c c2) {
        JSONObject jSONObject = this.i();
        JsonUtils.putString(jSONObject, "result", c2.b());
        Map<String, String> map = c2.a();
        if (map != null) {
            JsonUtils.putJSONObject(jSONObject, "params", new JSONObject(map));
        }
        return jSONObject;
    }

    protected abstract c b();

    protected abstract void b(JSONObject var1);

    protected abstract void c();

    @Override
    protected int h() {
        return (Integer)this.f.a(b.bM);
    }

    public void run() {
        c c2 = this.b();
        if (c2 != null) {
            if (y.a()) {
                y y2 = this.h;
                String string2 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Reporting pending reward: ");
                stringBuilder.append((Object)c2);
                stringBuilder.append("...");
                y2.b(string2, stringBuilder.toString());
            }
            this.a(this.a(c2), new b.d<JSONObject>(){

                @Override
                public void a(int n2, String string2, JSONObject jSONObject) {
                    z.this.a(n2);
                }

                @Override
                public void a(JSONObject jSONObject, int n2) {
                    z.this.b(jSONObject);
                }
            });
            return;
        }
        if (y.a()) {
            this.h.e(this.g, "Pending reward not found");
        }
        this.c();
    }

}

