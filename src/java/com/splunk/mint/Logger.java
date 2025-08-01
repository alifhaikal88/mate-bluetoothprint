/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.String
 */
package com.splunk.mint;

import android.util.Log;
import com.splunk.mint.Mint;

public class Logger {
    public static void logError(String string2) {
        if (string2 != null) {
            Log.e((String)"Mint", (String)string2);
        }
    }

    public static void logInfo(String string2) {
        if (Mint.DEBUG && string2 != null) {
            Log.i((String)"Mint", (String)string2);
        }
    }

    public static void logWarning(String string2) {
        if (string2 != null) {
            Log.w((String)"Mint", (String)string2);
        }
    }
}

