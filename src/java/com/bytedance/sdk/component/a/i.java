/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.a;

import android.util.Log;

class i {
    private static boolean a;

    static void a(RuntimeException runtimeException) {
        if (!a) {
            return;
        }
        throw runtimeException;
    }

    static void a(String string2) {
        if (a) {
            Log.i((String)"JsBridge2", (String)string2);
        }
    }

    static void a(String string2, Throwable throwable) {
        if (a) {
            Log.w((String)"JsBridge2", (String)string2, (Throwable)throwable);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Stacktrace: ");
            stringBuilder.append(Log.getStackTraceString((Throwable)throwable));
            Log.w((String)"JsBridge2", (String)stringBuilder.toString());
        }
    }

    static void a(boolean bl) {
        a = bl;
    }

    static void b(String string2) {
        if (a) {
            Log.w((String)"JsBridge2", (String)string2);
        }
    }

    static void b(String string2, Throwable throwable) {
        if (a) {
            Log.e((String)"JsBridge2", (String)string2, (Throwable)throwable);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Stacktrace: ");
            stringBuilder.append(Log.getStackTraceString((Throwable)throwable));
            Log.e((String)"JsBridge2", (String)stringBuilder.toString());
        }
    }
}

