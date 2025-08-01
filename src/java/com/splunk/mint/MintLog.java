/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.splunk.mint.ActionLog
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.splunk.mint;

import android.util.Log;
import com.splunk.mint.ActionLog;
import com.splunk.mint.MintLogLevel;

public class MintLog {
    public static void d(String string2, String string3) {
        Log.d((String)string2, (String)string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(": ");
        stringBuilder.append(string3);
        ActionLog.createLog((String)stringBuilder.toString(), (MintLogLevel)MintLogLevel.Debug).save();
    }

    public static void e(String string2, String string3) {
        Log.e((String)string2, (String)string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(": ");
        stringBuilder.append(string3);
        ActionLog.createLog((String)stringBuilder.toString(), (MintLogLevel)MintLogLevel.Error).save();
    }

    public static void i(String string2, String string3) {
        Log.i((String)string2, (String)string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(": ");
        stringBuilder.append(string3);
        ActionLog.createLog((String)stringBuilder.toString(), (MintLogLevel)MintLogLevel.Info).save();
    }

    public static void v(String string2, String string3) {
        Log.v((String)string2, (String)string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(": ");
        stringBuilder.append(string3);
        ActionLog.createLog((String)stringBuilder.toString(), (MintLogLevel)MintLogLevel.Verbose).save();
    }

    public static void w(String string2, String string3) {
        Log.w((String)string2, (String)string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(": ");
        stringBuilder.append(string3);
        ActionLog.createLog((String)stringBuilder.toString(), (MintLogLevel)MintLogLevel.Warning).save();
    }
}

