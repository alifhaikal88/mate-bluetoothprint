/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.com.bytedance.overseas.sdk.b;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.o;

public class a {
    private static volatile a b;
    private String a = "";

    private a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a a() {
        if (b != null) return b;
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (b != null) return b;
            b = new a();
            // ** MonitorExit[var1] (shouldn't be in output)
            return b;
        }
    }

    public static void a(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            c.a(o.a()).a("gaid", string);
        }
    }

    public String b() {
        if (o.d().A("gaid")) {
            String string;
            if (!TextUtils.isEmpty((CharSequence)this.a)) {
                return this.a;
            }
            this.a = string = c.a(o.a()).b("gaid", "");
            return string;
        }
        return "";
    }

    public void b(String string) {
        this.a = string;
    }
}

