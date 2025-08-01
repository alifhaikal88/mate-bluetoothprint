/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.h.a;

import com.bytedance.sdk.component.a.e;
import com.bytedance.sdk.component.a.f;
import com.bytedance.sdk.component.a.r;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.x;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

public class d
extends e<JSONObject, JSONObject> {
    private final WeakReference<x> a;

    public d(x x2) {
        this.a = new WeakReference((Object)x2);
    }

    public static void a(r r2, x x2) {
        r2.a("interactiveFinish", new d(x2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public JSONObject a(JSONObject jSONObject, f f2) throws Exception {
        q q2;
        int n2;
        int n3;
        JSONObject jSONObject2;
        x x2;
        block10 : {
            block9 : {
                jSONObject2 = new JSONObject();
                WeakReference<x> weakReference = this.a;
                if (weakReference != null) {
                    if (weakReference.get() == null) {
                        return jSONObject2;
                    }
                    x2 = (x)this.a.get();
                    q2 = x2.c();
                    n3 = 1;
                    try {
                        if (jSONObject.optInt("finish", n3) != n3) break block9;
                        break block10;
                    }
                    catch (JSONException jSONException) {
                        l.e("InteractiveFinishMethod", jSONException.getMessage());
                    }
                }
                return jSONObject2;
            }
            n3 = 0;
        }
        int n4 = jSONObject.optInt("reduce_duration", -1);
        int n5 = q2 != null ? q2.ax() : 0;
        if (n4 >= 0 && n5 >= 0) {
            n4 = Math.min((int)n4, (int)n5);
        } else if (n4 < 0) {
            n4 = n5 >= 0 ? n5 : 0;
        }
        if (n3 != 0) {
            x2.c(n4);
            n2 = 0;
        } else {
            n2 = -1;
        }
        jSONObject2.put("code", n2);
        jSONObject2.put("reduce_duration", n4);
        return jSONObject2;
    }
}

