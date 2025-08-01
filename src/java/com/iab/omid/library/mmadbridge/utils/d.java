/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Log
 *  com.iab.omid.library.mmadbridge.a
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.iab.omid.library.mmadbridge.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.mmadbridge.a;

public final class d {
    public static void a(String string2) {
        if (a.a.booleanValue() && !TextUtils.isEmpty((CharSequence)string2)) {
            Log.i((String)"OMIDLIB", (String)string2);
        }
    }

    public static void a(String string2, Exception exception) {
        if (a.a.booleanValue() && !TextUtils.isEmpty((CharSequence)string2) || exception != null) {
            Log.e((String)"OMIDLIB", (String)string2, (Throwable)exception);
        }
    }
}

