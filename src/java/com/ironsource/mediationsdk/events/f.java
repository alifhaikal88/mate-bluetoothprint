/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.events;

import com.ironsource.mediationsdk.events.a;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

final class f
extends a {
    private final String d = "https://outcome-ssp.supersonicads.com/mediation?adUnit=2";
    private final String e = "super.dwh.mediation_events";
    private final String f = "table";
    private final String g = "data";

    f(int n2) {
        this.b = n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final String a(ArrayList<com.ironsource.environment.c.a> arrayList, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.a = jSONObject;
        try {
            JSONArray jSONArray = new JSONArray();
            if (!arrayList.isEmpty()) {
                Iterator iterator = arrayList.iterator();
                while (iterator.hasNext()) {
                    JSONObject jSONObject3 = f.a((com.ironsource.environment.c.a)iterator.next());
                    if (jSONObject3 == null) continue;
                    jSONArray.put((Object)jSONObject3);
                }
            }
            jSONObject2.put("table", (Object)"super.dwh.mediation_events");
            jSONObject2.put("data", (Object)this.a(jSONArray));
            return jSONObject2.toString();
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return "";
        }
    }

    @Override
    public final String b() {
        return "https://outcome-ssp.supersonicads.com/mediation?adUnit=2";
    }

    @Override
    public final String c() {
        return "ironbeast";
    }
}

