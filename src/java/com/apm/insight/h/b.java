/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.apm.insight.l.i
 *  com.apm.insight.l.q
 *  java.io.File
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 */
package com.apm.insight.h;

import com.apm.insight.c;
import com.apm.insight.i;
import com.apm.insight.l.q;
import com.apm.insight.runtime.p;
import com.apm.insight.runtime.r;
import java.io.File;
import java.util.HashMap;

public class b {
    private static HashMap<String, String> a;

    public static String a() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)i.g().getFilesDir());
        stringBuilder.append("/apminsight/selflib/");
        return stringBuilder.toString();
    }

    public static String a(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)i.g().getFilesDir());
        stringBuilder.append("/apminsight/selflib/");
        stringBuilder.append("lib");
        stringBuilder.append(string2);
        stringBuilder.append(".so");
        return stringBuilder.toString();
    }

    public static void b(final String string2) {
        p.b().a(new Runnable(){
            boolean a = false;

            public void run() {
                b.d();
                if (!b.f(string2)) {
                    String string22;
                    String string3;
                    r.a("updateSo", string2);
                    File file = new File(b.a(string2));
                    file.getParentFile().mkdirs();
                    if (file.exists()) {
                        file.delete();
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("doUnpackLibrary: ");
                    stringBuilder.append(string2);
                    q.a((String)stringBuilder.toString());
                    String string4 = null;
                    try {
                        string4 = com.apm.insight.h.c.a(i.g(), string2, file);
                    }
                    catch (Throwable throwable) {
                        r.a("updateSoError", string2);
                        c.a().a("NPTH_CATCH", throwable);
                    }
                    if (string4 == null) {
                        a.put((Object)file.getName(), (Object)"1.3.8.nourl-alpha.18");
                        try {
                            com.apm.insight.l.i.a((File)new File(b.e(string2)), (String)"1.3.8.nourl-alpha.18", (boolean)false);
                        }
                        catch (Throwable throwable) {}
                        string3 = string2;
                        string22 = "updateSoSuccess";
                    } else {
                        if (!this.a) {
                            this.a = true;
                            r.a("updateSoPostRetry", string2);
                            p.b().a((Runnable)this, 3000L);
                            return;
                        }
                        string3 = string2;
                        string22 = "updateSoFailed";
                    }
                    r.a(string22, string3);
                }
            }
        });
    }

    private static void d() {
        if (a != null) {
            return;
        }
        a = new HashMap();
        File file = new File(i.g().getFilesDir(), "/apminsight/selflib/");
        String[] arrstring = file.list();
        if (arrstring == null) {
            return;
        }
        for (String string2 : arrstring) {
            if (string2.endsWith(".ver")) {
                String string3 = string2.substring(0, -4 + string2.length());
                try {
                    HashMap<String, String> hashMap = a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(file.getAbsolutePath());
                    stringBuilder.append("/");
                    stringBuilder.append(string2);
                    hashMap.put((Object)string3, (Object)com.apm.insight.l.i.c((String)stringBuilder.toString()));
                }
                catch (Throwable throwable) {
                    c.a().a("NPTH_CATCH", throwable);
                }
                continue;
            }
            if (string2.endsWith(".so")) continue;
            com.apm.insight.l.i.a((File)new File(file, string2));
        }
    }

    private static String e(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)i.g().getFilesDir());
        stringBuilder.append("/apminsight/selflib/");
        stringBuilder.append(string2);
        stringBuilder.append(".ver");
        return stringBuilder.toString();
    }

    private static boolean f(String string2) {
        if (!"1.3.8.nourl-alpha.18".equals((Object)((String)a.get((Object)string2)))) {
            return false;
        }
        return new File(b.a(string2)).exists();
    }

}

