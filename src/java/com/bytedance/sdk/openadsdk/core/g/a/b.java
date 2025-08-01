/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.j.b
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.g.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.List;
import org.json.JSONObject;

public abstract class b {
    public int a;
    protected final Context b;
    protected int c = 0;
    protected double d = 0.0;
    public int e;
    public a f;

    public b(Context context, int n2, int n3) {
        float f2;
        if (n3 > 0 && n2 > 0) {
            double d2 = n2;
            double d3 = n3;
            Double.isNaN((double)d2);
            Double.isNaN((double)d3);
            this.d = d2 / d3;
        }
        if ((f2 = ad.e(context)) != 0.0f && n2 > 0) {
            this.c = (int)((float)n2 / f2);
        }
        this.b = context.getApplicationContext();
    }

    public abstract com.bytedance.sdk.openadsdk.core.g.a a(String var1, List<c> var2);

    protected void a(Exception exception, int n2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", (Object)exception.getMessage());
            jSONObject.put("error_code", n2);
            com.bytedance.sdk.openadsdk.j.b.a().a("load_vast", jSONObject);
        }
        catch (Exception exception2) {}
    }

    protected boolean a(String string) {
        boolean bl;
        boolean bl2 = TextUtils.isEmpty((CharSequence)string);
        bl = true;
        if (bl2) {
            return bl;
        }
        try {
            int n2 = Integer.parseInt((String)string);
            if (n2 < 2) {
                return bl;
            }
            bl = false;
        }
        catch (NumberFormatException numberFormatException) {}
        return bl;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    protected String b(String string, List<c> list) {
        void var4_9;
        String string2;
        block6 : {
            int n2 = this.a;
            if (n2 >= 5) {
                return null;
            }
            this.a = n2 + 1;
            if (string == null) {
                return null;
            }
            com.bytedance.sdk.component.f.b.b b2 = com.bytedance.sdk.openadsdk.k.c.a().b().c();
            b2.a(string);
            com.bytedance.sdk.component.f.b b3 = b2.a();
            string2 = b3.d();
            try {
                b3.a();
                return string2;
            }
            catch (Exception exception) {}
            break block6;
            catch (Exception exception) {
                string2 = null;
            }
        }
        this.a((Exception)var4_9, 0);
        if (list.isEmpty()) return string2;
        c.b(list, (com.bytedance.sdk.openadsdk.core.g.a.a)com.bytedance.sdk.openadsdk.core.g.a.a.c, (long)-1L, null);
        return string2;
    }

    public static class a {
        public int a;
        public int b;
        public boolean c;
    }

}

