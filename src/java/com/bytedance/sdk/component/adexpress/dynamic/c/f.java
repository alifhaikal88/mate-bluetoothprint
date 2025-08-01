/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.c.e
 *  com.bytedance.sdk.component.adexpress.dynamic.c.g
 *  com.bytedance.sdk.component.adexpress.dynamic.d.b
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.c;

import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.c.g;
import com.bytedance.sdk.component.adexpress.dynamic.d.b;
import com.bytedance.sdk.component.utils.l;
import org.json.JSONArray;
import org.json.JSONObject;

public class f
implements g {
    private b a;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void b(m var1_1) {
        var3_2 = var1_1.c();
        var4_3 = new JSONObject(var3_2.optString("template_Plugin"));
        var5_4 = var3_2.optJSONObject("creative");
        var6_5 = new e(var4_3, var5_4, var3_2.optJSONObject("AdSize"), new JSONObject(var3_2.optString("diff_template_Plugin"))).a(var1_1.b(), var1_1.j(), var5_4.optDouble("score_exact_i18n"), var5_4.optString("comment_num_i18n"), var1_1);
        {
            catch (Exception var2_7) {
                var2_7.printStackTrace();
                return;
            }
        }
        try {
            var7_6 = new JSONObject(var5_4.optString("dynamic_creative"));
            var6_5.a(var7_6.optString("color"));
            var6_5.a(var7_6.optJSONArray("material_center"));
            ** GOTO lbl-1000
        }
        catch (Throwable v0) {
            this.a.a(var6_5);
            return;
        }
    }

    public void a(final m m2) {
        if (m2.l() == 1) {
            l.b((String)"DynamicNativeParser", (String)"parse on ui thread");
            this.b(m2);
            return;
        }
        com.bytedance.sdk.component.g.f.c().execute(new Runnable(){

            public void run() {
                l.b((String)"DynamicNativeParser", (String)"parse on non ui thread");
                f.this.b(m2);
            }
        });
    }

    public void a(b b2) {
        this.a = b2;
    }

}

