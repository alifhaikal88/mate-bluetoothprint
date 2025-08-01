/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.multipro.d.a;

public class b {
    public static Boolean a;

    public static void a() {
        Boolean bl;
        a = bl = Boolean.valueOf((boolean)true);
        a.a("sp_multi_info", "is_support_multi_process", bl);
    }

    public static void b() {
        a = false;
        BinderPoolService.a = true;
    }

    public static boolean c() {
        Boolean bl = a;
        if (bl != null) {
            return bl;
        }
        if (!l.e()) {
            return false;
        }
        if (a == null) {
            a = a.a("sp_multi_info", "is_support_multi_process", false);
        }
        return a;
    }
}

