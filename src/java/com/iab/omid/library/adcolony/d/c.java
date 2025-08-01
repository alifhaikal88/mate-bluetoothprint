/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Log
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.iab.omid.library.adcolony.d;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.adcolony.a;

public final class c {
    public static void a(String string) {
        if (a.a.booleanValue() && !TextUtils.isEmpty((CharSequence)string)) {
            Log.i((String)"OMIDLIB", (String)string);
        }
    }

    public static void a(String string, Exception exception) {
        if (a.a.booleanValue() && !TextUtils.isEmpty((CharSequence)string) || exception != null) {
            Log.e((String)"OMIDLIB", (String)string, (Throwable)exception);
        }
    }
}

