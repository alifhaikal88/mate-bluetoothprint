/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.events;

import com.ironsource.mediationsdk.events.a;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

final class g
extends a {
    private final String d = "https://outcome-ssp.supersonicads.com/mediation?adUnit=3";

    g(int n2) {
        this.b = n2;
    }

    @Override
    public final String a(ArrayList<com.ironsource.environment.c.a> arrayList, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.a = jSONObject;
        JSONArray jSONArray = new JSONArray();
        if (!arrayList.isEmpty()) {
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                JSONObject jSONObject2 = g.a((com.ironsource.environment.c.a)iterator.next());
                if (jSONObject2 == null) continue;
                jSONArray.put((Object)jSONObject2);
            }
        }
        return this.a(jSONArray);
    }

    @Override
    public final String b() {
        return "https://outcome-ssp.supersonicads.com/mediation?adUnit=3";
    }

    @Override
    public final String c() {
        return "outcome";
    }
}

