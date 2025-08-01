/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.f1
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 */
package com.adcolony.sdk;

import com.adcolony.sdk.a;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import org.json.JSONException;

class h0 {
    private String a;
    private f1 b;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    h0(f1 var1_1) {
        super();
        if (var1_1 != null) ** GOTO lbl5
        try {
            var1_1 = new f1();
lbl5: // 2 sources:
            this.b = var1_1;
            this.a = var1_1.e("m_type");
            return;
        }
        catch (JSONException var2_2) {
            new e0.a().a("JSON Error in ADCMessage constructor: ").a(var2_2.toString()).a(e0.i);
            return;
        }
    }

    h0(String string, int n2) {
        try {
            f1 f12;
            this.a = string;
            this.b = f12 = new f1();
            f12.b("m_target", n2);
            return;
        }
        catch (JSONException jSONException) {
            new e0.a().a("JSON Error in ADCMessage constructor: ").a(jSONException.toString()).a(e0.i);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    h0(String string, int n2, f1 f12) {
        try {
            this.a = string;
            if (f12 == null) {
                f12 = new f1();
            }
            this.b = f12;
            f12.b("m_target", n2);
            return;
        }
        catch (JSONException jSONException) {
            new e0.a().a("JSON Error in ADCMessage constructor: ").a(jSONException.toString()).a(e0.i);
            return;
        }
    }

    f1 a() {
        return this.b;
    }

    h0 a(f1 f12) {
        try {
            h0 h02 = new h0("reply", this.b.b("m_origin"), f12);
            h02.b.b("m_id", this.b.b("m_id"));
            return h02;
        }
        catch (JSONException jSONException) {
            new e0.a().a("JSON error in ADCMessage's createReply(): ").a(jSONException.toString()).a(e0.i);
            return new h0("JSONException", 0);
        }
    }

    String b() {
        return this.a;
    }

    void b(f1 f12) {
        if (f12 == null) {
            f12 = new f1();
        }
        this.b = f12;
    }

    void c() {
        a.a(this.a, this.b);
    }
}

