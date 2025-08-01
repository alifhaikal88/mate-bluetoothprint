/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Locale
 */
package com.mbridge.msdk.e.a;

import android.util.Log;
import java.util.List;
import java.util.Locale;

public class v {
    public static String a = "TrackManager_Volley";
    private static final String b = "com.mbridge.msdk.e.a.v";

    public static /* varargs */ void a(String string2, Object ... arrobject) {
    }

    public static /* varargs */ void a(Throwable throwable, String string2, Object ... arrobject) {
        Log.e((String)a, (String)v.d(string2, arrobject), (Throwable)throwable);
    }

    public static /* varargs */ void b(String string2, Object ... arrobject) {
        Log.d((String)a, (String)v.d(string2, arrobject));
    }

    public static /* varargs */ void c(String string2, Object ... arrobject) {
        Log.e((String)a, (String)v.d(string2, arrobject));
    }

    private static /* varargs */ String d(String string2, Object ... arrobject) {
        String string3;
        block2 : {
            if (arrobject != null) {
                string2 = String.format((Locale)Locale.US, (String)string2, (Object[])arrobject);
            }
            StackTraceElement[] arrstackTraceElement = new Throwable().fillInStackTrace().getStackTrace();
            for (int i2 = 2; i2 < arrstackTraceElement.length; ++i2) {
                if (arrstackTraceElement[i2].getClassName().equals((Object)b)) continue;
                String string4 = arrstackTraceElement[i2].getClassName();
                String string5 = string4.substring(1 + string4.lastIndexOf(46));
                String string6 = string5.substring(1 + string5.lastIndexOf(36));
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string6);
                stringBuilder.append(".");
                stringBuilder.append(arrstackTraceElement[i2].getMethodName());
                string3 = stringBuilder.toString();
                break block2;
            }
            string3 = "<unknown>";
        }
        Locale locale = Locale.US;
        Object[] arrobject2 = new Object[]{Thread.currentThread().getId(), string3, string2};
        return String.format((Locale)locale, (String)"[%d] %s: %s", (Object[])arrobject2);
    }

    static final class com.mbridge.msdk.e.a.v$a {
        private final List<a> a;
        private boolean b;

        protected final void finalize() throws Throwable {
            if (!this.b) {
                long l2;
                this.b = true;
                if (this.a.size() == 0) {
                    l2 = 0L;
                } else {
                    long l3 = ((a)this.a.get((int)0)).c;
                    List<a> list = this.a;
                    l2 = ((a)list.get((int)(list.size() - 1))).c - l3;
                }
                if (l2 > 0L) {
                    long l4 = ((a)this.a.get((int)0)).c;
                    Object[] arrobject = new Object[]{l2, "Request on the loose"};
                    v.b("(%-4d ms) %s", arrobject);
                    for (a a2 : this.a) {
                        long l5 = a2.c;
                        Object[] arrobject2 = new Object[]{l5 - l4, a2.b, a2.a};
                        v.b("(+%-4d) [%2d] %s", arrobject2);
                        l4 = l5;
                    }
                }
                v.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
            }
        }

        private static final class a {
            public final String a;
            public final long b;
            public final long c;
        }

    }

}

