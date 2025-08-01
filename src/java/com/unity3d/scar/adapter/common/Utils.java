/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.unity3d.scar.adapter.common;

import android.os.Handler;
import android.os.Looper;

public class Utils {
    public static void runOnUiThread(Runnable runnable) {
        Utils.runOnUiThread(runnable, 0L);
    }

    public static void runOnUiThread(Runnable runnable, long l2) {
        new Handler(Looper.getMainLooper()).postDelayed(runnable, l2);
    }
}

