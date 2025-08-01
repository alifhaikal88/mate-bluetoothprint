/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.ConnectivityManager
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.net.ConnectivityManager;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.aa;

public final class s {
    private static ConnectivityManager a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ConnectivityManager a() {
        Class<s> class_ = s.class;
        synchronized (s.class) {
            try {
                try {
                    if (a != null) return a;
                    if (b.d().g() == null) return a;
                    a = (ConnectivityManager)b.d().g().getSystemService("connectivity");
                    return a;
                }
                catch (Exception exception) {
                    aa.d((String)"NetManager", (String)exception.getMessage());
                }
                return a;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }
}

