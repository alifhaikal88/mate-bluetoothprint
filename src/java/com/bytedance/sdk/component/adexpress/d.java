/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.a.a.a;
import com.bytedance.sdk.component.adexpress.a.a.c;

public class d {
    public static Context a() {
        if (a.a().c() == null) {
            return null;
        }
        return a.a().c().b();
    }

    public static boolean b() {
        c c2 = a.a().c();
        if (c2 == null) {
            return false;
        }
        int n2 = c2.i();
        boolean bl = false;
        if (n2 == 1) {
            bl = true;
        }
        return bl;
    }

    public static int c() {
        return a.a().c().k();
    }
}

