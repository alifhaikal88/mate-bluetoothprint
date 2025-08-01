/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  android.util.Log
 *  com.apm.insight.a.a
 *  com.apm.insight.a.b
 *  com.apm.insight.a.c
 *  com.apm.insight.d.a
 *  com.apm.insight.g.d
 *  com.apm.insight.l.a
 *  com.apm.insight.l.o
 *  com.apm.insight.l.q
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.apm.insight.runtime;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import com.apm.insight.a.b;
import com.apm.insight.c;
import com.apm.insight.d;
import com.apm.insight.e;
import com.apm.insight.g;
import com.apm.insight.g.a;
import com.apm.insight.i;
import com.apm.insight.j;
import com.apm.insight.k;
import com.apm.insight.k.h;
import com.apm.insight.l.q;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.p;
import com.apm.insight.runtime.r;
import java.io.File;
import java.util.Map;

public class o {
    private static boolean a;
    private static boolean b;
    private static boolean c;
    private static boolean d;
    private static boolean e;
    private static com.apm.insight.runtime.c f;
    private static volatile boolean g;
    private static boolean h;

    static {
        f = new com.apm.insight.runtime.c();
        g = false;
        h = false;
    }

    public static com.apm.insight.runtime.c a() {
        return f;
    }

    public static void a(long l2) {
        NativeImpl.a(l2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Application application, Context context, boolean bl, boolean bl2, boolean bl3, boolean bl4, long l2) {
        Class<o> class_ = o.class;
        synchronized (o.class) {
            long l3 = SystemClock.uptimeMillis();
            boolean bl5 = a;
            if (bl5) {
                // ** MonitorExit[var20_7] (shouldn't be in output)
                return;
            }
            a = true;
            if (context != null && application != null) {
                i.a(application, context);
                if (i.t() && (o.a((Context)application) || o.b((Context)application) || o.q())) {
                    Log.e((String)"apminsight", (String)"Inner npth checked.");
                    // ** MonitorExit[var20_7] (shouldn't be in output)
                    return;
                }
                if (bl || bl2) {
                    a a2 = a.a();
                    if (bl2) {
                        a2.a(new com.apm.insight.i.b(context));
                    }
                    if (bl) {
                        a2.b((com.apm.insight.g.c)new com.apm.insight.g.d(context));
                    }
                    b = true;
                }
                NativeImpl.a();
                if (bl3) {
                    boolean bl6;
                    d = bl6 = NativeImpl.a(context);
                    if (!bl6) {
                        e = true;
                    }
                }
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    g = true;
                    NativeImpl.h();
                }
                o.g(bl4);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Npth.init takes ");
                stringBuilder.append(SystemClock.uptimeMillis() - l3);
                stringBuilder.append(" ms.");
                q.a((Object)stringBuilder.toString());
                // ** MonitorExit[var20_7] (shouldn't be in output)
                return;
            }
            throw new IllegalArgumentException("context or Application must be not null.");
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void a(Context context, boolean bl, boolean bl2, boolean bl3, boolean bl4, long l2) {
        Application application;
        block8 : {
            block9 : {
                Class<o> class_ = o.class;
                // MONITORENTER : com.apm.insight.runtime.o.class
                if (i.h() != null) {
                    application = i.h();
                    break block8;
                }
                if (!(context instanceof Application)) break block9;
                application = (Application)context;
                if (application.getBaseContext() == null) throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");
            }
            application = (Application)context.getApplicationContext();
            if (application == null) throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
            {
                catch (Throwable throwable) {
                    throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                }
            }
            if (application.getBaseContext() != null) {
                context = application.getBaseContext();
            }
        }
        Context context2 = context;
        o.a(application, context2, bl, bl2, bl3, bl4, l2);
        // MONITOREXIT : class_
    }

    public static void a(ICrashCallback iCrashCallback, CrashType crashType) {
        o.a().a(iCrashCallback, crashType);
    }

    public static void a(IOOMCallback iOOMCallback) {
        o.a().a(iOOMCallback);
    }

    public static void a(IOOMCallback iOOMCallback, CrashType crashType) {
        o.a().b(iOOMCallback);
    }

    public static void a(e e2) {
        i.i().setEncryptImpl(e2);
    }

    public static void a(h h2) {
        com.apm.insight.k.e.a(h2);
    }

    public static void a(com.apm.insight.runtime.j j2) {
        com.apm.insight.runtime.k.a(j2);
    }

    public static void a(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            com.apm.insight.d.a.a((String)string2);
        }
    }

    public static void a(String string2, b b2, com.apm.insight.a.c c2) {
        if (!TextUtils.isEmpty((CharSequence)string2) && new File(string2).exists()) {
            com.apm.insight.a.a.a().a(string2, b2, c2);
        }
    }

    public static void a(final String string2, final com.apm.insight.f f2) {
        p.b().a(new Runnable(){

            public void run() {
                if (com.apm.insight.l.a.b((Context)i.g())) {
                    com.apm.insight.b.d.a(string2, f2);
                }
            }
        });
    }

    public static void a(String string2, Map<? extends String, ? extends String> map, Map<String, String> map2, g g2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            com.apm.insight.d.a.a((String)string2, map, map2, (g)g2);
        }
    }

    public static void a(String string2, Map<? extends String, ? extends String> map, Map<String, String> map2, Map<String, String> map3, g g2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            com.apm.insight.d.a.a((String)string2, map, map2, map3, (g)g2);
        }
    }

    @Deprecated
    public static void a(Throwable throwable) {
        if (!i.i().isReportErrorEnable()) {
            return;
        }
        a.a(throwable);
    }

    public static void a(boolean bl) {
        i.b(bl);
    }

    private static boolean a(Context context) {
        try {
            boolean bl = new File(com.apm.insight.l.o.j((Context)context), "npth").exists();
            return bl;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void b(long l2) {
        NativeImpl.b(l2);
    }

    public static void b(ICrashCallback iCrashCallback, CrashType crashType) {
        o.a().b(iCrashCallback, crashType);
    }

    @Deprecated
    public static void b(String string2) {
        if (!i.i().isReportErrorEnable()) {
            return;
        }
        a.c(string2);
    }

    public static void b(boolean bl) {
        i.c(bl);
    }

    public static boolean b() {
        return b;
    }

    private static boolean b(Context context) {
        try {
            boolean bl = new File(context.getApplicationInfo().nativeLibraryDir, "libnpth.so").exists();
            return bl;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void c(long l2) {
        NativeImpl.c(l2);
    }

    public static void c(String string2) {
        NativeImpl.b(string2);
    }

    public static void c(boolean bl) {
        i.d(bl);
    }

    public static boolean c() {
        return c;
    }

    public static void d(boolean bl) {
        i.e(bl);
    }

    public static boolean d() {
        return d;
    }

    public static boolean e() {
        return a;
    }

    public static void f() {
        if (a && !b) {
            Context context = i.g();
            a a2 = a.a();
            a2.a(new com.apm.insight.i.b(context));
            a2.b((com.apm.insight.g.c)new com.apm.insight.g.d(context));
        }
    }

    public static void g() {
        if (a) {
            com.apm.insight.b.g.a(i.g()).c();
            c = true;
        }
    }

    private static void g(final boolean bl) {
        p.b().a(new Runnable(){

            public void run() {
                if (!g) {
                    new Handler(Looper.getMainLooper()).post(new Runnable(){

                        public void run() {
                            g = true;
                            NativeImpl.h();
                        }
                    });
                }
                o.h(bl);
            }

        }, 0L);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static void h(boolean bl) {
        Context context;
        block6 : {
            d d2;
            String string2;
            block5 : {
                int n2;
                block4 : {
                    context = i.g();
                    f.a();
                    m.a();
                    k.a("Npth.initAsync-createCallbackThread");
                    n2 = NativeImpl.b();
                    k.a();
                    NativeImpl.c();
                    if (!e) break block4;
                    d2 = c.a();
                    string2 = "NativeLibraryLoad faild";
                    break block5;
                }
                if (n2 >= 0) break block6;
                d2 = c.a();
                string2 = "createCallbackThread faild";
            }
            d2.a(string2);
        }
        k.a("Npth.initAsync-NpthDataManager");
        com.apm.insight.e.a.a().a(context);
        k.a();
        c.a();
        k.a("Npth.initAsync-LaunchScanner");
        com.apm.insight.k.i.a(context);
        k.a();
        if (bl) {
            k.a("Npth.initAsync-CrashANRHandler");
            com.apm.insight.b.g.a(context).c();
            k.a();
            c = bl;
        }
        k.a("Npth.initAsync-EventUploadQueue");
        com.apm.insight.k.g.a().b();
        k.a();
        k.a("Npth.initAsync-BlockMonitor");
        k.a();
        k.a("Npth.initAsync-OriginExceptionMonitor");
        k.a();
        NativeImpl.f();
        j.a();
        com.apm.insight.k.k.d();
        NativeImpl.j();
        r.a("afterNpthInitAsync", "noValue");
    }

    public static boolean h() {
        if (a && !d) {
            boolean bl;
            d = bl = NativeImpl.a(i.g());
            if (!bl) {
                e = true;
            }
        }
        return d;
    }

    public static boolean i() {
        return com.apm.insight.b.c.c();
    }

    public static void j() {
        if (a) {
            com.apm.insight.b.g.a(i.g()).d();
            c = false;
        }
    }

    public static boolean k() {
        return a.b() || NativeImpl.d();
        {
        }
    }

    public static boolean l() {
        return a.c() || NativeImpl.d();
        {
        }
    }

    public static boolean m() {
        return a.b();
    }

    public static boolean n() {
        return h;
    }

    public static void o() {
        h = true;
    }

    private static boolean q() {
        return false;
    }

}

