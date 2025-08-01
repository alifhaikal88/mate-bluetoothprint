/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  com.apm.insight.ICommonParams
 *  com.apm.insight.runtime.ConfigManager
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.Map
 *  java.util.Random
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.apm.insight;

import android.app.Application;
import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.ICommonParams;
import com.apm.insight.a;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.d;
import com.apm.insight.runtime.t;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public final class i {
    private static Context a;
    private static Application b;
    private static long c = 0L;
    private static String d = "default";
    private static boolean e;
    private static d f;
    private static ConfigManager g;
    private static a h;
    private static volatile ConcurrentHashMap<Integer, String> i;
    private static t j;
    private static volatile String k;
    private static Object l;
    private static volatile int m;
    private static volatile String n;
    private static int o;
    private static boolean p;
    private static boolean q;
    private static boolean r;
    private static boolean s;

    static {
        g = new ConfigManager();
        h = new a();
        j = null;
        k = null;
        l = new Object();
        m = 0;
        o = 0;
        p = true;
        q = true;
        r = false;
        s = true;
    }

    public static d a() {
        if (f == null) {
            f = com.apm.insight.runtime.i.a(a);
        }
        return f;
    }

    public static String a(long l2, CrashType crashType, boolean bl, boolean bl2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(l2);
        stringBuilder.append("_");
        stringBuilder.append(crashType.getName());
        stringBuilder.append('_');
        stringBuilder.append(i.f());
        stringBuilder.append('_');
        String string = "normal_";
        String string2 = bl ? "oom_" : string;
        stringBuilder.append(string2);
        stringBuilder.append(i.j());
        stringBuilder.append('_');
        if (bl2) {
            string = "ignore_";
        }
        stringBuilder.append(string);
        stringBuilder.append(Long.toHexString((long)new Random().nextLong()));
        stringBuilder.append("G");
        return stringBuilder.toString();
    }

    public static void a(int n2) {
        o = n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    static void a(int n2, String string) {
        if (i == null) {
            Class<i> class_ = i.class;
            // MONITORENTER : com.apm.insight.i.class
            if (i == null) {
                i = new ConcurrentHashMap();
            }
            // MONITOREXIT : class_
        }
        i.put((Object)n2, (Object)string);
    }

    public static void a(Application application) {
        if (application != null) {
            b = application;
        }
    }

    public static void a(Application application, Context context) {
        if (b == null) {
            c = System.currentTimeMillis();
            a = context;
            b = application;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Long.toHexString((long)new Random().nextLong()));
            stringBuilder.append("G");
            k = stringBuilder.toString();
        }
    }

    static void a(Application application, Context context, ICommonParams iCommonParams) {
        i.a(application, context);
        f = new d(a, iCommonParams, i.a());
    }

    public static void a(d d2) {
        f = d2;
    }

    static void a(String string) {
        d = string;
    }

    static void a(boolean bl) {
        e = bl;
    }

    public static a b() {
        return h;
    }

    static void b(int n2, String string) {
        m = n2;
        n = string;
    }

    public static void b(boolean bl) {
        p = bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static t c() {
        if (j != null) return j;
        Class<i> class_ = i.class;
        synchronized (i.class) {
            j = new t(a);
            // ** MonitorExit[var1] (shouldn't be in output)
            return j;
        }
    }

    public static void c(boolean bl) {
        q = bl;
    }

    public static void d(boolean bl) {
        r = bl;
    }

    public static boolean d() {
        return i.i().isDebugMode() && i.n().contains((CharSequence)"local_test");
    }

    public static String e() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i.f());
        stringBuilder.append('_');
        stringBuilder.append(Long.toHexString((long)new Random().nextLong()));
        stringBuilder.append("G");
        return stringBuilder.toString();
    }

    public static void e(boolean bl) {
        s = bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String f() {
        Object object;
        if (k != null) return k;
        Object object2 = object = l;
        synchronized (object2) {
            if (k != null) return k;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Long.toHexString((long)new Random().nextLong()));
            stringBuilder.append("U");
            k = stringBuilder.toString();
            return k;
        }
    }

    public static Context g() {
        return a;
    }

    public static Application h() {
        return b;
    }

    public static ConfigManager i() {
        return g;
    }

    public static long j() {
        return c;
    }

    public static String k() {
        return d;
    }

    public static int l() {
        return o;
    }

    public static boolean m() {
        return e;
    }

    public static String n() {
        Object object = i.a().a().get((Object)"channel");
        if (object == null) {
            return "unknown";
        }
        return String.valueOf((Object)object);
    }

    public static ConcurrentHashMap<Integer, String> o() {
        return i;
    }

    public static int p() {
        return m;
    }

    public static String q() {
        return n;
    }

    public static boolean r() {
        return p;
    }

    public static boolean s() {
        return q;
    }

    public static boolean t() {
        return r;
    }

    public static boolean u() {
        return s;
    }
}

