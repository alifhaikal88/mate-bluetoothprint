/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.SecurityManager
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.dycreator.e;

import android.util.Log;

public final class g {
    public static boolean a;

    public static void a(String string2) {
        if (a) {
            new SecurityManager();
            Log.e((String)new Throwable().getStackTrace()[1].getFileName(), (String)string2);
        }
    }
}

