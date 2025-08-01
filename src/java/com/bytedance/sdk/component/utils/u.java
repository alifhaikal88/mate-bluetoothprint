/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;

public class u {
    private static volatile String a;

    public static String a() {
        if (!TextUtils.isEmpty((CharSequence)a)) {
            return a;
        }
        a = Build.MODEL;
        return a;
    }
}

