/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.n.a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

public class f {
    public static boolean a(View view) {
        return f.a(view, false);
    }

    public static boolean a(View view, boolean bl) {
        if (view == null) {
            return false;
        }
        if (!DeviceUtils.a()) {
            return false;
        }
        if (!view.isShown()) {
            return false;
        }
        float f2 = y.a(view);
        float f3 = bl ? 0.3f : 0.5f;
        float f4 = f2 FCMPL f3;
        boolean bl2 = false;
        if (f4 > 0) {
            bl2 = true;
        }
        return bl2;
    }
}

