/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.f.d;

import android.util.Log;
import com.bytedance.sdk.component.utils.l;

public class d {
    private static boolean a = false;
    private static int b = 4;

    public static void a(String string) {
        d.a("NetLog", string);
    }

    public static void a(String string, String string2) {
        if (!a) {
            return;
        }
        if (string2 == null) {
            return;
        }
        if (b <= 2) {
            Log.v((String)l.e((String)string), (String)string2);
        }
    }

    public static boolean a() {
        return a;
    }

    public static void b(String string, String string2) {
        if (!a) {
            return;
        }
        if (string2 == null) {
            return;
        }
        if (b <= 4) {
            Log.i((String)l.e((String)string), (String)string2);
        }
    }
}

