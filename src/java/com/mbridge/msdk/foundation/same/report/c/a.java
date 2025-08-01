/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.same.report.c;

public class a {
    public static final String a = "a";
    private static a b;

    private a() {
    }

    public static a a() {
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (b == null) {
                b = new a();
            }
            a a2 = b;
            // ** MonitorExit[var2] (shouldn't be in output)
            return a2;
        }
    }
}

