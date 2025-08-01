/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.core.e;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

class b {
    private static com.bytedance.sdk.openadsdk.core.e.a a;
    private String b = null;

    private b() {
        a = new com.bytedance.sdk.openadsdk.core.e.a();
    }

    public static b a() {
        return a.a;
    }

    public Map<String, String> a(String string, byte[] arrby) {
        com.bytedance.sdk.openadsdk.core.e.a a2 = a;
        if (a2 != null) {
            return a2.a(string, arrby);
        }
        return new HashMap();
    }

    public void a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.e.a a2 = a;
        if (a2 != null) {
            a2.a(string);
        }
    }

    public void b(String string) {
        com.bytedance.sdk.openadsdk.core.e.a a2 = a;
        if (a2 != null) {
            a2.b(string);
        }
    }

    public boolean b() {
        com.bytedance.sdk.openadsdk.core.e.a a2 = a;
        if (a2 == null) {
            return false;
        }
        return a2.b();
    }

    public String c() {
        String string;
        com.bytedance.sdk.openadsdk.core.e.a a2 = a;
        if (a2 != null && (string = a2.c()) != null) {
            return string;
        }
        return "";
    }

    private static class a {
        private static final b a = new b();
    }

}

