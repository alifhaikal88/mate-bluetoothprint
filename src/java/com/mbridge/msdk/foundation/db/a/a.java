/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.mbridge.msdk.foundation.same.a.b
 *  com.mbridge.msdk.foundation.same.f.b
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.Iterator
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.db.a;

import android.content.Context;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.m;
import com.mbridge.msdk.foundation.same.a.b;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

public final class a {
    private m a;
    private b b = new b(1000);

    private a() {
        try {
            m m2;
            this.a = m2 = m.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
            this.a(m2.a(), false);
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    public static a a() {
        return a.a;
    }

    public final JSONObject a(String string2) {
        JSONObject jSONObject = this.b.a(string2);
        if (jSONObject != null) {
            return jSONObject;
        }
        m m2 = this.a;
        if (m2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = m2.a(string2);
        if (jSONObject2 != null) {
            this.b.a(string2, jSONObject2);
        }
        return jSONObject2;
    }

    public final void a(JSONObject jSONObject, final boolean bl) {
        if (jSONObject != null) {
            Iterator iterator = jSONObject.keys();
            final b b2 = new b(100);
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                JSONObject jSONObject2 = jSONObject.optJSONObject(string2);
                this.b.a(string2, jSONObject2);
                b2.a(string2, jSONObject2);
            }
            com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable(){

                public final void run() {
                    if (bl && a.this.a != null) {
                        for (String string2 : b2.a()) {
                            a.this.a.a(string2, a.this.b.a(string2));
                        }
                    }
                }
            });
        }
    }

    public final JSONArray b() {
        return new JSONArray(this.b.a());
    }

    private static final class a {
        private static a a = new a();
    }

}

