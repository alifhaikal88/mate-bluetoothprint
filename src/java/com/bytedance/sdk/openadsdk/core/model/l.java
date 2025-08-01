/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.core.model.q;
import org.json.JSONException;
import org.json.JSONObject;

public class l {
    private final int a;
    private final int b;
    private final int c;
    private final int d;

    public l(JSONObject jSONObject) {
        this.a = jSONObject.optInt("auto_click", 0);
        this.b = jSONObject.optInt("close_jump_probability", 0);
        this.c = jSONObject.optInt("skip_jump_probability", 0);
        this.d = jSONObject.optInt("hidden_bar", 0);
    }

    public static boolean a(q q2) {
        if (q2 != null && q2.at() && q2.aH() != null) {
            return q2.aH().d();
        }
        return false;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        int n2 = this.b;
        if (n2 >= 0 && n2 <= 100) {
            return n2;
        }
        return 0;
    }

    public int c() {
        int n2 = this.c;
        if (n2 >= 0 && n2 <= 100) {
            return n2;
        }
        return 0;
    }

    public boolean d() {
        return this.d == 1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject e() {
        try {
            int n2;
            int n3;
            JSONObject jSONObject = new JSONObject();
            int n4 = this.a;
            if (n4 == 1) {
                jSONObject.put("auto_click", n4);
            }
            if ((n2 = this.b) > 0 && n2 <= 100) {
                jSONObject.put("close_jump_probability", n2);
            }
            if ((n3 = this.c) > 0 && n3 <= 100) {
                jSONObject.put("skip_jump_probability", n3);
            }
            if (this.d == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        }
        catch (JSONException jSONException) {
            return null;
        }
    }
}

