/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.d
 *  com.ironsource.mediationsdk.f
 *  com.ironsource.mediationsdk.f$a
 *  com.ironsource.sdk.controller.h
 *  java.lang.Exception
 *  java.lang.String
 *  java.net.URL
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.a;

import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.f;
import com.ironsource.sdk.controller.h;
import java.net.URL;
import org.json.JSONObject;

public final class b
extends f.a {
    public b(d d2, URL uRL, JSONObject jSONObject, boolean bl, int n2, long l2, boolean bl2, boolean bl3, int n3) {
        super(d2, uRL, jSONObject, bl, n2, l2, bl2, bl3, n3);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final void a(boolean var1_1, d var2_2, long var3_3) {
        if (!var1_1) ** GOTO lbl5
        try {
            ((h)var2_2).a(this.a, var3_3, this.g, this.f);
            return;
lbl5: // 1 sources:
            var2_2.a(this.b, this.c, 1 + this.d, this.e, var3_3);
            return;
        }
        catch (Exception var5_4) {
            var2_2.a(1000, var5_4.getMessage(), 1 + this.d, this.e, var3_3);
            return;
        }
    }
}

