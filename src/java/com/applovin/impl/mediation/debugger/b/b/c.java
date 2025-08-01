/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.debugger.b.b;

import android.content.Context;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.d;
import com.applovin.impl.sdk.utils.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class c {
    private final boolean a;
    private final boolean b;
    private final boolean c;
    private final String d;

    public c(JSONObject jSONObject, n n2) {
        this.a = d.a(n2.L()).a();
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "cleartext_traffic", null);
        if (jSONObject2 != null) {
            boolean bl;
            block4 : {
                this.b = true;
                this.d = JsonUtils.getString(jSONObject2, "description", "");
                if (h.a()) {
                    this.c = true;
                    return;
                }
                List list = JsonUtils.getList(jSONObject2, "domains", (List)new ArrayList());
                int n3 = list.size();
                bl = false;
                if (n3 > 0) {
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext()) {
                        if (h.a((String)iterator.next())) continue;
                        bl = false;
                        break block4;
                    }
                    bl = true;
                }
            }
            this.c = bl;
            return;
        }
        this.b = false;
        this.d = "";
        this.c = h.a();
    }

    public boolean a() {
        return this.b;
    }

    public boolean b() {
        boolean bl = this.c;
        return bl && (this.a || bl);
    }

    public String c() {
        if (this.a) {
            return this.d;
        }
        return "You must include an entry in your AndroidManifest.xml to point to your network_security_config.xml.\n\nFor more information, visit: https://developer.android.com/training/articles/security-config";
    }
}

