/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.util.Log
 *  android.util.Printer
 *  com.apm.insight.i
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.reflect.Field
 *  java.util.ArrayList
 *  java.util.List
 */
package com.apm.insight.b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import com.apm.insight.i;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public final class j {
    private static int a = 5;
    private static b b;
    private static a c;
    private static boolean d;
    private static Printer e;

    public static void a() {
        Printer printer;
        if (d) {
            return;
        }
        d = true;
        b = new b();
        e = printer = j.d();
        if (printer != null) {
            j.b.a.add((Object)e);
        }
        if (i.r()) {
            Looper.getMainLooper().setMessageLogging((Printer)b);
        }
    }

    public static void a(Printer printer) {
        if (printer != null && !j.b.c.contains((Object)printer)) {
            j.b.c.add((Object)printer);
            j.b.e = true;
        }
    }

    private static Printer d() {
        try {
            Field field = Class.forName((String)"android.os.Looper").getDeclaredField("mLogging");
            field.setAccessible(true);
            Printer printer = (Printer)field.get((Object)Looper.getMainLooper());
            return printer;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static interface a {
        public void a(long var1);
    }

    static class b
    implements Printer {
        List<Printer> a = new ArrayList();
        List<Printer> b = new ArrayList();
        List<Printer> c = new ArrayList();
        boolean d = false;
        boolean e = false;

        b() {
        }

        public void println(String string) {
            if (TextUtils.isEmpty((CharSequence)string)) {
                return;
            }
            long l2 = c != null ? System.currentTimeMillis() : 0L;
            if (string.charAt(0) == '>' && this.e) {
                for (Printer printer : this.c) {
                    if (this.a.contains((Object)printer)) continue;
                    this.a.add((Object)printer);
                }
                this.c.clear();
                this.e = false;
            }
            if (this.a.size() > a) {
                Log.e((String)"LooperPrinterUtils", (String)"wrapper contains too many printer,please check if the useless printer have been removed");
            }
            for (Printer printer : this.a) {
                if (printer == null) continue;
                printer.println(string);
            }
            if (string.charAt(0) == '<' && this.d) {
                for (Printer printer : this.b) {
                    this.a.remove((Object)printer);
                    this.c.remove((Object)printer);
                }
                this.b.clear();
                this.d = false;
            }
            if (c != null && l2 > 0L) {
                c.a(System.currentTimeMillis() - l2);
            }
        }
    }

}

