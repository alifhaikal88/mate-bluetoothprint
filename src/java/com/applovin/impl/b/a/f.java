/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.impl.sdk.o
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.b.a;

import android.net.Uri;
import com.applovin.impl.b.a.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONArray;
import org.json.JSONObject;

public class f {
    private final o a;
    private final JSONObject b;

    private f(JSONObject jSONObject, o o2) {
        this.a = o2;
        this.b = jSONObject;
    }

    public static f a(JSONObject jSONObject, o o2) {
        String string2 = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "title", null), "key", null);
        if ("TOS".equalsIgnoreCase(string2) && o2.aa().e() == null) {
            return null;
        }
        if ("PP".equalsIgnoreCase(string2) && o2.aa().d() == null) {
            return null;
        }
        return new f(jSONObject, o2);
    }

    public String a() {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.b, "title", null);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "replacements", null);
        return o.a((String)JsonUtils.getString(jSONObject, "key", ""), JsonUtils.optList(jSONArray, null));
    }

    public a b() {
        String string2 = JsonUtils.getString(this.b, "style", null);
        if ("default".equalsIgnoreCase(string2)) {
            return a.b;
        }
        if (!"destructive".equalsIgnoreCase(string2) && !"cancel".equalsIgnoreCase(string2)) {
            return a.a;
        }
        return a.c;
    }

    public String c() {
        return JsonUtils.getString(this.b, "destination_state_id", null);
    }

    public String d() {
        return JsonUtils.getString(this.b, "event", null);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConsentFlowStateAlertAction{title=");
        stringBuilder.append(this.a());
        stringBuilder.append("destinationStateId=");
        stringBuilder.append(this.c());
        stringBuilder.append("event=");
        stringBuilder.append(this.d());
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        private static final /* synthetic */ a[] d;

        static {
            a a2;
            a a3;
            a a4;
            a = a3 = new a();
            b = a2 = new a();
            c = a4 = new a();
            d = new a[]{a3, a2, a4};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])d.clone();
        }
    }

}

