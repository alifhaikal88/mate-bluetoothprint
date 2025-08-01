/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.x
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.i
 *  com.applovin.impl.sdk.utils.w
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import java.util.Map;
import org.json.JSONObject;

public class p
extends d {
    private final a a;

    public p(o o2, a a2) {
        super("TaskFetchVariables", o2);
        this.a = a2;
    }

    private Map<String, String> a() {
        if (this.f.M() != null) {
            return w.a(this.f.M().a(null, false, false));
        }
        return w.a(this.f.K().a(null, false, false));
    }

    public void run() {
        Map<String, String> map = this.a();
        x<JSONObject> x2 = new x<JSONObject>(c.a(this.f).a(i.l((o)this.f)).c(i.m((o)this.f)).a(map).b("GET").a(new JSONObject()).b((Integer)this.f.a(b.dJ)).a((JSONObject)r.a.a((Integer)this.f.a(b.fF))).a(), this.f){

            public void a(int n2, String string2, JSONObject jSONObject) {
                if (y.a()) {
                    y y2 = this.h;
                    String string3 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to fetch variables: server returned ");
                    stringBuilder.append(n2);
                    y2.e(string3, stringBuilder.toString());
                }
                y.j("AppLovinVariableService", "Failed to load variables.");
                p.this.a.a();
            }

            public void a(JSONObject jSONObject, int n2) {
                i.e((JSONObject)jSONObject, (o)this.f);
                i.d((JSONObject)jSONObject, (o)this.f);
                i.g((JSONObject)jSONObject, (o)this.f);
                i.f((JSONObject)jSONObject, (o)this.f);
                p.this.a.a();
            }
        };
        x2.a(b.bn);
        x2.b(b.bo);
        this.f.G().a((d)x2);
    }

    public static interface a {
        public void a();
    }

}

