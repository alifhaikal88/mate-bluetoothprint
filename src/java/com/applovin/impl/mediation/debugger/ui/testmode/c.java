/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.debugger.ui.testmode;

import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.d;
import com.applovin.sdk.AppLovinSdkUtils;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private final o a;
    private boolean b;
    private String c;

    public c(o o2) {
        this.a = o2;
        this.b = (Boolean)o2.b(d.P, (Object)false);
        o2.b(d.P);
    }

    private void e() {
        l l2 = this.a.X();
        if (this.b) {
            l2.b(this.c);
            return;
        }
        l2.a(this.c);
    }

    public void a(String string2) {
        if (string2 == null && this.c == null) {
            return;
        }
        if (string2 != null && string2.equals((Object)this.c)) {
            return;
        }
        this.c = string2;
        this.e();
    }

    public void a(JSONObject jSONObject) {
        String string2;
        boolean bl;
        if (this.b) {
            return;
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "test_mode_idfas", new JSONArray());
        if (this.a.M() != null) {
            string2 = this.a.L().d().b();
            bl = this.a.L().D();
        } else {
            string2 = this.a.K().l().b();
            bl = this.a.K().g();
        }
        boolean bl2 = JsonUtils.containsCaseInsensitiveString(string2, jSONArray) || bl || AppLovinSdkUtils.isEmulator();
        this.b = bl2;
    }

    public boolean a() {
        return this.b;
    }

    public boolean b() {
        return this.c != null;
    }

    public String c() {
        return this.c;
    }

    public void d() {
        this.a.a(d.P, (Object)true);
    }
}

