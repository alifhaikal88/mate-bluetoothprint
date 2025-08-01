/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashSet
 */
package com.applovin.exoplayer2;

import android.os.Build;
import java.util.HashSet;

public final class t {
    @Deprecated
    public static final String a;
    private static final HashSet<String> b;
    private static String c;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExoPlayerLib/2.15.1 (Linux; Android ");
        stringBuilder.append(Build.VERSION.RELEASE);
        stringBuilder.append(") ");
        stringBuilder.append("ExoPlayerLib/2.15.1");
        a = stringBuilder.toString();
        b = new HashSet();
        c = "goog.exo.core";
    }

    public static String a() {
        Class<t> class_ = t.class;
        synchronized (t.class) {
            String string = c;
            // ** MonitorExit[var2] (shouldn't be in output)
            return string;
        }
    }

    public static void a(String string) {
        Class<t> class_ = t.class;
        synchronized (t.class) {
            if (b.add((Object)string)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(c);
                stringBuilder.append(", ");
                stringBuilder.append(string);
                c = stringBuilder.toString();
            }
            // ** MonitorExit[var6_1] (shouldn't be in output)
            return;
        }
    }
}

