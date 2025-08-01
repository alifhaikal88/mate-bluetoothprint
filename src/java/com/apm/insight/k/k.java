/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.Log
 *  com.apm.insight.entity.b
 *  com.apm.insight.i
 *  com.apm.insight.k.a
 *  com.apm.insight.l.i
 *  com.apm.insight.l.o
 *  com.apm.insight.l.q
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONArray
 */
package com.apm.insight.k;

import android.content.Context;
import android.util.Log;
import com.apm.insight.entity.b;
import com.apm.insight.i;
import com.apm.insight.k.a;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.runtime.e;
import com.apm.insight.runtime.p;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;

public class k {
    private static File a;
    private static boolean b = false;
    private static boolean c = false;
    private static String d = "exception_modules";
    private static String e = "npth";
    private static Map<String, String> f;

    public static void a(String string) {
        if (f == null) {
            f = new HashMap();
        }
        f.put((Object)string, (Object)String.valueOf((long)System.currentTimeMillis()));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void a(boolean var0, JSONArray var1_1) {
        try {
            com.apm.insight.l.i.a((File)new File(o.j((Context)i.g()), "apminsight/configCrash/configFile"), (JSONArray)var1_1, (boolean)false);
            ** GOTO lbl-1000
        }
        catch (IOException v0) {
            try lbl-1000: // 2 sources:
            {
                com.apm.insight.l.i.a((File)k.g(), k.f);
                return;
            }
            catch (Throwable v1) {}
        }
    }

    static boolean a() {
        return b;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static boolean a(boolean var0) {
        var1_1 = k.g();
        var4_2 = k.f;
        if (var4_2 == null) {
            var4_2 = com.apm.insight.l.i.e((File)var1_1);
        }
        k.f = var4_2;
        if (var4_2 == null) {
            k.f = new HashMap();
            return true;
        }
        if (var4_2.size() < b.c()) {
            return true;
        }
        for (String var17_4 : b.d()) {
            if (k.f.containsKey((Object)var17_4)) continue;
            return true;
        }
        var6_5 = System.currentTimeMillis();
        var8_6 = false;
        ** for (var11_8 : k.f.entrySet())
lbl18: // 1 sources:
        ** GOTO lbl28
lbl-1000: // 1 sources:
        {
            ** try [egrp 1[TRYBLOCK] [10 : 149->182)] { 
lbl20: // 1 sources:
            var13_10 = Long.decode((String)((String)var11_8.getValue()));
            if (var6_5 - var13_10 <= (var15_11 = e.e((String)var11_8.getKey()))) continue;
            var8_6 = true;
            continue;
lbl24: // 1 sources:
            catch (Throwable var12_9) {
                try {
                    q.a((Throwable)var12_9);
                    continue;
lbl28: // 1 sources:
                    var10_12 = var8_6 != false ? "config should be updated" : "config should not be updated";
                    q.a((Object)var10_12);
                    return var8_6;
                }
                catch (Throwable var2_13) {
                    Log.e((String)"npth", (String)"err", (Throwable)var2_13);
                    return true;
lbl34: // 1 sources:
                    ** break;
                }
            }
        }
    }

    static boolean b() {
        return c;
    }

    static void c() {
        if (b) {
            return;
        }
        c = true;
        File file = new File(o.j((Context)i.g()), "apminsight/configCrash/configFile");
        if (!file.exists()) {
            return;
        }
        try {
            com.apm.insight.runtime.a.a(new JSONArray(com.apm.insight.l.i.c((File)file)), false);
            b = true;
            return;
        }
        catch (Throwable throwable) {
            com.apm.insight.runtime.a.a(null, false);
            return;
        }
    }

    public static void d() {
        k.c();
        if (k.a(false)) {
            a.a();
        }
    }

    public static void e() {
        p.b().a(new Runnable(){

            public void run() {
                if (k.a(false)) {
                    a.a();
                }
            }
        });
    }

    public static void f() {
        Map<String, String> map = f;
        if (map != null) {
            map.clear();
        }
    }

    private static File g() {
        if (a == null) {
            a = new File(o.j((Context)i.g()), "apminsight/configCrash/configInvalid");
        }
        return a;
    }

}

