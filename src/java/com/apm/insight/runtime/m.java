/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.apm.insight.MonitorCrash
 *  com.apm.insight.MonitorCrash$Config
 *  com.apm.insight.i
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.MonitorCrash;
import com.apm.insight.i;

public class m {
    private static MonitorCrash a;
    private static int b = -1;
    private static int c;

    public static MonitorCrash a() {
        if (a == null) {
            MonitorCrash monitorCrash;
            a = monitorCrash = MonitorCrash.initSDK((Context)i.g(), (String)"239017", (long)1030838L, (String)"1.3.8.nourl-alpha.18", (String)"com.apm.insight");
            monitorCrash.config().setChannel("release");
        }
        return a;
    }

    public static void a(Throwable throwable, String string) {
        if (i.g() == null) {
            return;
        }
        if (!m.b()) {
            return;
        }
        m.a().reportCustomErr(string, "INNER", throwable);
    }

    private static boolean b() {
        int n2;
        if (b == -1) {
            b = 5;
        }
        if ((n2 = c) < b) {
            c = n2 + 1;
            return true;
        }
        return false;
    }
}

