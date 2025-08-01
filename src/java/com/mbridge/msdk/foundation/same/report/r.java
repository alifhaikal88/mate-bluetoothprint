/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.Executor
 *  java.util.concurrent.Executors
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.s;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public final class r {
    private static AtomicBoolean c;
    private final Executor a = Executors.newSingleThreadExecutor();
    private Boolean b;

    private r() {
    }

    public static r a() {
        return a.a;
    }

    public static void a(String string2, String string3, String string4, String string5, int n2) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"hb", (Object)"0");
            m m2 = m.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n2);
            stringBuilder.append("");
            m2.a(string2, string4, string5, string3, stringBuilder.toString(), (Map<String, String>)hashMap);
            return;
        }
        catch (Exception exception) {
            aa.d("RewardVideoReportManager", exception.getMessage());
            return;
        }
    }

    public static void a(String string2, String string3, String string4, String string5, String string6, int n2) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"bid_tk", (Object)string2);
            hashMap.put((Object)"hb", (Object)"1");
            m m2 = m.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n2);
            stringBuilder.append("");
            m2.a(string3, string5, string6, string4, stringBuilder.toString(), (Map<String, String>)hashMap);
            return;
        }
        catch (Exception exception) {
            aa.d("RewardVideoReportManager", exception.getMessage());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static s b(String string2, String string3, String string4, boolean bl, String string5) {
        String string6;
        String string7;
        s.a a2;
        block8 : {
            block7 : {
                try {
                    if (c == null) {
                        int n2 = ac.a().a("c_r_a_l_c", 0);
                        boolean bl2 = false;
                        if (n2 == 0) {
                            bl2 = true;
                        }
                        c = new AtomicBoolean(bl2);
                    }
                    s.a a3 = new s.a("2000119").a("event", string2);
                    boolean bl3 = TextUtils.isEmpty((CharSequence)string3);
                    if (bl3) {
                        string3 = "";
                    }
                    a2 = a3.a("message", string3);
                    boolean bl4 = c.get();
                    string6 = "1";
                    if (!bl4) break block7;
                    string7 = b.d().e() >= 1 ? string6 : "0";
                    break block8;
                }
                catch (Throwable throwable) {
                    if (!MBridgeConstans.DEBUG) return null;
                    aa.d("RewardVideoReportManager", throwable.getMessage());
                    return null;
                }
            }
            string7 = "-1";
        }
        s.a a4 = a2.a("background", string7);
        if (TextUtils.isEmpty((CharSequence)string4)) {
            string4 = "";
        }
        s.a a5 = a4.a("ad_type", string4);
        if (!bl) {
            string6 = "0";
        }
        s.a a6 = a5.a("hb", string6);
        if (!TextUtils.isEmpty((CharSequence)string5)) return a6.a("unit_id", string5).a();
        string5 = "";
        return a6.a("unit_id", string5).a();
    }

    private boolean b() {
        Boolean bl = this.b;
        Boolean bl2 = false;
        if (bl == null) {
            try {
                this.b = ac.a().a("r_v_r_i_a", false);
            }
            catch (Throwable throwable) {
                if (MBridgeConstans.DEBUG) {
                    aa.d("RewardVideoReportManager", throwable.getMessage());
                }
                this.b = bl2;
            }
        }
        if (this.b == null) {
            this.b = bl2;
        }
        return this.b;
    }

    private Runnable c(final String string2, final String string3, final String string4, final boolean bl, final String string5) {
        Runnable runnable = new Runnable(){

            public final void run() {
                block3 : {
                    s s2 = r.b(string2, string3, string4, bl, string5);
                    if (s2 != null) {
                        try {
                            s2.a(string5);
                            return;
                        }
                        catch (Throwable throwable) {
                            if (!MBridgeConstans.DEBUG) break block3;
                            aa.d("RewardVideoReportManager", throwable.getMessage());
                        }
                    }
                }
            }
        };
        return runnable;
    }

    public final void a(String string2, String string3, String string4, boolean bl) {
        if (this.b() && !TextUtils.isEmpty((CharSequence)string2)) {
            if (this.a == null) {
                return;
            }
            Runnable runnable = this.c("load_failed", string3, string4, bl, string2);
            this.a.execute(runnable);
        }
    }

    public final void a(String string2, String string3, boolean bl) {
        if (this.b() && !TextUtils.isEmpty((CharSequence)string2)) {
            if (this.a == null) {
                return;
            }
            Runnable runnable = this.c("load", "", string3, bl, string2);
            this.a.execute(runnable);
        }
    }

    public final void b(String string2, String string3, String string4, boolean bl) {
        if (this.b() && !TextUtils.isEmpty((CharSequence)string2)) {
            if (this.a == null) {
                return;
            }
            Runnable runnable = this.c("show_failed", string3, string4, bl, string2);
            this.a.execute(runnable);
        }
    }

    public final void b(String string2, String string3, boolean bl) {
        if (this.b() && !TextUtils.isEmpty((CharSequence)string2)) {
            if (this.a == null) {
                return;
            }
            Runnable runnable = this.c("campaign_success", "", string3, bl, string2);
            this.a.execute(runnable);
        }
    }

    public final void c(String string2, String string3, boolean bl) {
        if (this.b() && !TextUtils.isEmpty((CharSequence)string2)) {
            if (this.a == null) {
                return;
            }
            Runnable runnable = this.c("load_success", "", string3, bl, string2);
            this.a.execute(runnable);
        }
    }

    public final void d(String string2, String string3, boolean bl) {
        if (this.b() && !TextUtils.isEmpty((CharSequence)string2)) {
            if (this.a == null) {
                return;
            }
            Runnable runnable = this.c("is_ready_true", "", string3, bl, string2);
            this.a.execute(runnable);
        }
    }

    public final void e(String string2, String string3, boolean bl) {
        if (this.b() && !TextUtils.isEmpty((CharSequence)string2)) {
            if (this.a == null) {
                return;
            }
            Runnable runnable = this.c("is_ready_false", "", string3, bl, string2);
            this.a.execute(runnable);
        }
    }

    public final void f(String string2, String string3, boolean bl) {
        if (this.b() && !TextUtils.isEmpty((CharSequence)string2)) {
            if (this.a == null) {
                return;
            }
            Runnable runnable = this.c("show", "", string3, bl, string2);
            this.a.execute(runnable);
        }
    }

    public final void g(String string2, String string3, boolean bl) {
        if (this.b() && !TextUtils.isEmpty((CharSequence)string2)) {
            if (this.a == null) {
                return;
            }
            Runnable runnable = this.c("show_success", "", string3, bl, string2);
            this.a.execute(runnable);
        }
    }

    private static final class a {
        private static final r a = new r();
    }

}

