/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.multipro.d.d
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.component.reward;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.multipro.d.d;

class m {
    private final String a;

    m(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = "";
        }
        this.a = string;
    }

    private String e(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = "0";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.a);
        stringBuilder.append("_cache_");
        stringBuilder.append(string);
        return stringBuilder.toString();
    }

    String a(String string) {
        try {
            String string2 = d.b((String)this.e(string), (String)"material_data", null);
            return string2;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    void a(String string, String string2) {
        try {
            d.a((String)this.e(string), (String)"has_played", (Boolean)false);
            d.a((String)this.e(string), (String)"create_time", (Long)System.currentTimeMillis());
            d.a((String)this.e(string), (String)"material_data", (String)string2);
        }
        catch (Throwable throwable) {}
    }

    long b(String string) {
        long l2;
        l2 = 0L;
        try {
            l2 = d.a((String)this.e(string), (String)"create_time", (long)l2);
        }
        catch (Throwable throwable) {}
        return l2;
    }

    boolean c(String string) {
        try {
            boolean bl = d.a((String)this.e(string), (String)"has_played", (boolean)true);
            return bl;
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    void d(String string) {
        try {
            d.a((String)this.e(string));
        }
        catch (Throwable throwable) {}
    }
}

