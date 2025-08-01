/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.utils;

import android.content.SharedPreferences;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.o;

public class s {
    public static boolean a = s.a();

    public static void a(int n2) {
        try {
            SharedPreferences.Editor editor = o.a().getSharedPreferences("pag_sp_prop_switch", 0).edit();
            editor.putInt("perf_con_use_prop", n2);
            editor.apply();
            return;
        }
        catch (Throwable throwable) {
            l.d(throwable.getMessage());
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean a() {
        SharedPreferences sharedPreferences;
        if (o.a() == null || (sharedPreferences = o.a().getSharedPreferences("pag_sp_prop_switch", 0)) == null) return true;
        try {
            int n2 = sharedPreferences.getInt("perf_con_use_prop", 1);
            return n2 == 1;
        }
        catch (Throwable throwable) {
            l.d(throwable.getMessage());
        }
        return true;
    }
}

