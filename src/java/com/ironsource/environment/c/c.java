/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONObject
 */
package com.ironsource.environment.c;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.c.a;
import com.ironsource.environment.c.b;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public final class c {
    private JSONObject a(Context context, List<String> list) {
        JSONObject jSONObject = b.a.a.a(context);
        Object[] arrobject = new String[list.size()];
        return c.a(c.a(jSONObject), (String[])list.toArray(arrobject));
    }

    private static JSONObject a(JSONObject jSONObject) {
        jSONObject.remove("adunit_data");
        return jSONObject;
    }

    public static JSONObject a(JSONObject jSONObject, String[] arrstring) {
        JSONObject jSONObject2 = new JSONObject();
        for (String string : arrstring) {
            if (!jSONObject.has(string)) continue;
            jSONObject2.put(string, jSONObject.opt(string));
        }
        return jSONObject2;
    }

    public JSONObject a(Context context, a.a a2) {
        String string = a2.name();
        JSONObject jSONObject = b.a.a.a(context);
        JSONObject jSONObject2 = jSONObject.optJSONObject("adunit_data");
        JSONObject jSONObject3 = c.a(jSONObject);
        if (jSONObject2 != null && jSONObject2.optJSONObject(string) != null) {
            JSONObject jSONObject4 = jSONObject2.getJSONObject(string);
            Iterator iterator = jSONObject4.keys();
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                jSONObject3.putOpt(string2, jSONObject4.opt(string2));
            }
        }
        return jSONObject3;
    }

    public final JSONObject a(Context context, String[] arrstring) {
        return c.a(c.a(b.a.a.a(context)), arrstring);
    }

    public final JSONObject a(List<String> list) {
        return this.a(ContextProvider.getInstance().getApplicationContext(), list);
    }

    public final JSONObject a(String[] arrstring) {
        Context context = ContextProvider.getInstance().getApplicationContext();
        return c.a(c.a(b.a.a.a(context)), arrstring);
    }
}

