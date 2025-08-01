/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import com.bytedance.sdk.openadsdk.core.model.q;

public class v {
    public static boolean a(q q2) {
        if (q2 == null) {
            return false;
        }
        int n2 = q2.aS();
        boolean bl = false;
        if (n2 != 8) {
            if (n2 == 7) {
                return false;
            }
            q.a a2 = q2.I();
            bl = false;
            if (a2 != null) {
                int n3 = Build.VERSION.SDK_INT;
                bl = false;
                if (n3 <= 27) {
                    bl = true;
                }
            }
        }
        return bl;
    }
}

