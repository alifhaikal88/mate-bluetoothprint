/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.os.Looper
 *  android.util.Log
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.ironsource.mediationsdk.logger;

import android.app.Activity;
import android.os.Looper;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronSourceLogger;

public final class a
extends IronSourceLogger {
    private a() {
        super("console");
    }

    public a(int n2) {
        super("console", 0);
    }

    public final void log(IronSourceLogger.IronSourceTag ironSourceTag, String string, int n2) {
        StringBuilder stringBuilder = new StringBuilder("UIThread: ");
        boolean bl = Looper.getMainLooper() == Looper.myLooper();
        stringBuilder.append(bl);
        stringBuilder.append(" ");
        String string2 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder("Activity: ");
        Object object = ContextProvider.getInstance().getCurrentActiveActivity() != null ? (Object)ContextProvider.getInstance().getCurrentActiveActivity().hashCode() : (Object)Boolean.FALSE;
        stringBuilder2.append(object);
        stringBuilder2.append(" ");
        String string3 = stringBuilder2.toString();
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        return;
                    }
                    StringBuilder stringBuilder3 = new StringBuilder("ironSourceSDK: ");
                    stringBuilder3.append((Object)ironSourceTag);
                    Log.e((String)stringBuilder3.toString(), (String)string);
                    return;
                }
                StringBuilder stringBuilder4 = new StringBuilder("ironSourceSDK: ");
                stringBuilder4.append((Object)ironSourceTag);
                Log.w((String)stringBuilder4.toString(), (String)string);
                return;
            }
            StringBuilder stringBuilder5 = new StringBuilder("ironSourceSDK: ");
            stringBuilder5.append((Object)ironSourceTag);
            Log.i((String)stringBuilder5.toString(), (String)string);
            return;
        }
        StringBuilder stringBuilder6 = new StringBuilder("ironSourceSDK: ");
        stringBuilder6.append((Object)ironSourceTag);
        String string4 = stringBuilder6.toString();
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append(string2);
        stringBuilder7.append(string3);
        stringBuilder7.append(string);
        Log.v((String)string4, (String)stringBuilder7.toString());
    }

    public final void logException(IronSourceLogger.IronSourceTag ironSourceTag, String string, Throwable throwable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(":stacktrace[");
        stringBuilder.append(Log.getStackTraceString((Throwable)throwable));
        stringBuilder.append("]");
        this.log(ironSourceTag, stringBuilder.toString(), 3);
    }
}

