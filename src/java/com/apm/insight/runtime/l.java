/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  android.util.Printer
 *  com.apm.insight.b.f
 *  com.apm.insight.l.q
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 */
package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import com.apm.insight.b.f;
import com.apm.insight.l.q;
import java.util.ArrayList;
import java.util.List;

public class l {
    private static Printer a;
    private static l b;
    private static final Printer f;
    private long c = -1L;
    private final List<Printer> d = new ArrayList();
    private final List<Printer> e = new ArrayList();
    private boolean g = false;

    static {
        f = new Printer(){

            public void println(String string) {
                if (string == null) {
                    return;
                }
                if (string.charAt(0) == '>') {
                    l.a().a(string);
                } else if (string.charAt(0) == '<') {
                    l.a().b(string);
                }
                if (a != null && a != f) {
                    a.println(string);
                }
            }
        };
    }

    private l() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static l a() {
        if (b != null) return b;
        Class<l> class_ = l.class;
        synchronized (l.class) {
            if (b != null) return b;
            b = new l();
            // ** MonitorExit[var1] (shouldn't be in output)
            return b;
        }
    }

    private static void a(List<? extends Printer> list, String string) {
        if (list != null) {
            if (list.isEmpty()) {
                return;
            }
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                Printer printer;
                block7 : {
                    printer = (Printer)list.get(i2);
                    if (printer != null) break block7;
                    return;
                }
                try {
                    printer.println(string);
                }
                catch (Throwable throwable) {
                    q.a((Throwable)throwable);
                    break;
                }
                continue;
            }
        }
    }

    void a(String string) {
        f.a((boolean)false);
        this.c = -1L;
        try {
            l.a(this.d, string);
            return;
        }
        catch (Exception exception) {
            q.a((Throwable)exception);
            return;
        }
    }

    void b(String string) {
        this.c = SystemClock.uptimeMillis();
        try {
            l.a(this.e, string);
            return;
        }
        catch (Exception exception) {
            q.b((Throwable)exception);
            return;
        }
    }

    public boolean b() {
        return this.c != -1L && SystemClock.uptimeMillis() - this.c > 5000L;
    }

}

