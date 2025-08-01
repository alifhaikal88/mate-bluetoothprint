/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.UiModeManager
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.bytedance2.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.bytedance2.adsession.DeviceCategory;

public final class a {
    private static UiModeManager a;

    public static DeviceCategory a() {
        int n = a.getCurrentModeType();
        if (n != 1) {
            if (n != 4) {
                return DeviceCategory.OTHER;
            }
            return DeviceCategory.CTV;
        }
        return DeviceCategory.MOBILE;
    }

    public static void a(Context context) {
        if (context != null) {
            a = (UiModeManager)context.getSystemService("uimode");
        }
    }
}

