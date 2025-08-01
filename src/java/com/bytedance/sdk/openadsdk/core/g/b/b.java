/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.g.b;

import com.bytedance.sdk.openadsdk.core.g.b.c;
import org.json.JSONException;
import org.json.JSONObject;

public class b
extends c
implements Comparable<b> {
    private final float a;

    private b(float f2, String string2, c.c c2, Boolean bl) {
        super(string2, c2, bl);
        this.a = f2;
    }

    public int a(b b2) {
        float f2;
        float f3;
        if (b2 != null && !((f2 = this.a) > (f3 = b2.a))) {
            if (f2 < f3) {
                return -1;
            }
            return 0;
        }
        return 1;
    }

    public boolean a(float f2) {
        return this.a <= f2 && !this.e();
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", (Object)this.c());
        jSONObject.put("trackingFraction", (double)this.a);
        return jSONObject;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.a((b)object);
    }

    @Override
    public void h_() {
        super.h_();
    }

    public static class a {
        private final String a;
        private final float b;
        private c.c c = c.c.a;
        private boolean d = false;

        public a(String string2, float f2) {
            this.a = string2;
            this.b = f2;
        }

        public b a() {
            b b2 = new b(this.b, this.a, this.c, this.d);
            return b2;
        }
    }

}

