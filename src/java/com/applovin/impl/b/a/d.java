/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.b.a;

import com.applovin.impl.b.a.e;
import com.applovin.impl.b.a.g;
import com.applovin.impl.b.a.h;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class d {
    protected final o a;
    protected final JSONObject b;

    public d(JSONObject jSONObject, o o2) {
        this.a = o2;
        this.b = jSONObject;
    }

    public static d a(JSONObject jSONObject, o o2) {
        a a2 = d.b(JsonUtils.getString(jSONObject, "type", null));
        if (a2 == a.a) {
            return new e(jSONObject, o2);
        }
        if (a2 == a.b) {
            return new h(jSONObject, o2);
        }
        if (a2 == a.c) {
            return new g(jSONObject, o2);
        }
        return new d(jSONObject, o2);
    }

    private static a b(String string) {
        if ("alert".equalsIgnoreCase(string)) {
            return a.a;
        }
        if ("gdpr_alert".equalsIgnoreCase(string)) {
            return a.b;
        }
        if ("event".equalsIgnoreCase(string)) {
            return a.c;
        }
        if ("tos".equalsIgnoreCase(string)) {
            return a.d;
        }
        if ("pp".equalsIgnoreCase(string)) {
            return a.e;
        }
        if ("huc".equalsIgnoreCase(string)) {
            return a.f;
        }
        if ("reinit".equalsIgnoreCase(string)) {
            return a.g;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid type provided: ");
        stringBuilder.append(string);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public String a() {
        return JsonUtils.getString(this.b, "id", null);
    }

    protected String a(String string) {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.b, string, null);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "replacements", new JSONArray());
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            String string2 = JsonUtils.getObjectAtIndex(jSONArray, i2, "").toString();
            if ("<APP_NAME>".equalsIgnoreCase(string2)) {
                String string3 = this.a.M() != null ? this.a.L().B().b() : (String)this.a.K().c().get((Object)"app_name");
                if (StringUtils.isValidString(string3)) {
                    arrayList.add((Object)string3);
                    continue;
                }
                arrayList.add((Object)o.a((String)"THIS_APP"));
                continue;
            }
            arrayList.add((Object)string2);
        }
        return o.a((String)JsonUtils.getString(jSONObject, "key", null), (List)arrayList);
    }

    public a b() {
        return d.b(JsonUtils.getString(this.b, "type", null));
    }

    public boolean c() {
        return JsonUtils.getBoolean(this.b, "is_initial_state", false);
    }

    public String d() {
        return JsonUtils.getString(this.b, "destination_state_id", null);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConsentFlowState{id=");
        stringBuilder.append(this.a());
        stringBuilder.append("type=");
        stringBuilder.append((Object)this.b());
        stringBuilder.append("isInitialState=");
        stringBuilder.append(this.c());
        stringBuilder.append("destinationStateId=");
        stringBuilder.append(this.d());
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        public static final /* enum */ a f;
        public static final /* enum */ a g;
        private static final /* synthetic */ a[] h;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a a7;
            a a8;
            a = a3 = new a();
            b = a2 = new a();
            c = a4 = new a();
            d = a6 = new a();
            e = a7 = new a();
            f = a5 = new a();
            g = a8 = new a();
            h = new a[]{a3, a2, a4, a6, a7, a5, a8};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])h.clone();
        }
    }

}

