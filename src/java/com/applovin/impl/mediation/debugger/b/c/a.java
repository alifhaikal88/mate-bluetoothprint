/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.debugger.b.c;

import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.w;
import java.util.List;
import org.json.JSONObject;

public class a {
    private final String a;
    private final String b;
    private final boolean c;

    a(JSONObject jSONObject, o o2) {
        this.a = JsonUtils.getString(jSONObject, "name", "");
        this.b = JsonUtils.getString(jSONObject, "description", "");
        List list = JsonUtils.getList(jSONObject, "existence_classes", null);
        if (list != null) {
            this.c = w.a((List)list);
            return;
        }
        this.c = w.b((String)JsonUtils.getString(jSONObject, "existence_class", ""));
    }

    public static boolean a(String string2, String string3, String string4) {
        if (string2 == null) {
            return true;
        }
        if (string3 != null && w.b((String)string3, (String)string2) == 1) {
            return false;
        }
        return string4 == null || w.b((String)string4, (String)string2) != -1;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }
}

