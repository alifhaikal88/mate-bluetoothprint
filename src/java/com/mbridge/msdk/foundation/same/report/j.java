/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.foundation.same.report.b;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.tools.aa;
import org.json.JSONObject;

public final class j
implements o {
    private com.mbridge.msdk.e.m a;

    private static JSONObject a(String string2) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return jSONObject;
        }
        String[] arrstring = string2.split("&");
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                String[] arrstring2 = arrstring[i2].split("=");
                if (arrstring2.length != 2) continue;
                jSONObject.put(arrstring2[0], (Object)arrstring2[1]);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                break;
            }
            continue;
        }
        return jSONObject;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public final void a(Context var1_1, b.b var2_2, b var3_3, com.mbridge.msdk.foundation.same.net.g.d var4_4) throws Exception {
        block9 : {
            if (this.a == null) {
                this.a = m.a().d();
            }
            if (this.a == null) {
                return;
            }
            if (var3_3 == null) {
                aa.d("EventLibraryReport", "reportEvent is null, report failed");
                if (var2_2 == null) return;
                var2_2.a(null, 0, "reportEvent is null");
                return;
            }
            var9_5 = var3_3.p();
            var10_6 = new e(var3_3.i());
            var11_7 = j.a(var9_5);
            if (var11_7 != null) break block9;
            var11_7 = new JSONObject();
        }
        try {
            var16_8 = this.a.f();
            var11_7.put("track_time", var16_8[0]);
            var11_7.put("track_count", var16_8[1]);
            var11_7.put("session_id", (Object)this.a.b());
            ** GOTO lbl-1000
        }
        catch (Exception v0) {
            try lbl-1000: // 2 sources:
            {
                var13_9 = var3_3.g();
                if (!TextUtils.isEmpty((CharSequence)var13_9) && (var14_10 = d.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), var13_9)) != null && !TextUtils.isEmpty((CharSequence)var14_10.a())) {
                    var11_7.put("u_stid", (Object)var14_10.a());
                }
                var10_6.a(var11_7);
                var10_6.b(0);
                var10_6.a(0);
                this.a.a(var10_6);
                if (var2_2 == null) return;
                var2_2.a(var3_3);
                return;
            }
            catch (Exception var5_11) {
                var6_12 = new StringBuilder();
                var6_12.append("report failed, exception: ");
                var6_12.append(var5_11.getMessage());
                aa.d("EventLibraryReport", var6_12.toString());
                if (var2_2 == null) return;
                var2_2.a(var3_3, 0, var5_11.getMessage());
            }
        }
    }
}

