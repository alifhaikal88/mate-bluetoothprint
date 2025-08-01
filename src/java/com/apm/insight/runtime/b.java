/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.apm.insight.i
 *  com.apm.insight.l.i
 *  com.apm.insight.l.o
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 */
package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.i;
import com.apm.insight.l.o;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class b {
    private static long a = -30000L;
    private static File b;

    public static String a(long l2, String string) {
        try {
            String string2 = o.j((Context)i.g());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("apminsight/TrackInfo/");
            stringBuilder.append((l2 - l2 % 86400000L) / 86400000L);
            stringBuilder.append("/");
            stringBuilder.append(string);
            String string3 = com.apm.insight.l.i.c((File)new File(string2, stringBuilder.toString()));
            return string3;
        }
        catch (Throwable throwable) {
            return throwable.getMessage();
        }
    }

    public static void a() {
        File file = new File(o.j((Context)i.g()), "apminsight/TrackInfo/");
        Object[] arrobject = file.list();
        if (arrobject == null) {
            return;
        }
        if (arrobject.length > 5) {
            Arrays.sort((Object[])arrobject);
            for (int i2 = 0; i2 < arrobject.length - 5; ++i2) {
                com.apm.insight.l.i.a((File)new File(file, (String)arrobject[i2]));
            }
        }
    }

    public static void a(long l2) {
        if (l2 - a < 30000L) {
            return;
        }
        a = l2;
        try {
            com.apm.insight.l.i.a((File)b.b(), (String)String.valueOf((long)System.currentTimeMillis()), (boolean)false);
        }
        catch (IOException iOException) {}
    }

    private static File b() {
        if (b == null) {
            long l2 = System.currentTimeMillis();
            String string = o.j((Context)i.g());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("apminsight/TrackInfo/");
            stringBuilder.append((l2 - l2 % 86400000L) / 86400000L);
            stringBuilder.append("/");
            stringBuilder.append(i.f());
            b = new File(string, stringBuilder.toString());
        }
        return b;
    }
}

