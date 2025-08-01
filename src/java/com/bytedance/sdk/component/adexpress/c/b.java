/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  java.lang.Object
 *  java.util.Locale
 */
package com.bytedance.sdk.component.adexpress.c;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;

public class b {
    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        boolean bl = Build.VERSION.SDK_INT >= 17 && TextUtils.getLayoutDirectionFromLocale((Locale)context.getResources().getConfiguration().locale) == 1;
        if (!bl) {
            return false;
        }
        int n2 = 4194304 & context.getApplicationInfo().flags;
        boolean bl2 = false;
        if (n2 == 4194304) {
            bl2 = true;
        }
        return bl2;
    }
}

