/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.j;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.j.a;
import com.bytedance.sdk.openadsdk.j.a.c;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class b {
    private static volatile b a;

    private b() {
    }

    public static long a(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long l2 = 0L;
        File[] arrfile = file.listFiles();
        int n2 = arrfile.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            l2 += b.a(arrfile[i2]);
        }
        return l2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a() {
        if (a != null) return a;
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (a != null) return a;
            a = new b();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    public static void a(long l2, long l3, final String string, final int n2) {
        if (l2 == 0L) {
            return;
        }
        long l4 = SystemClock.elapsedRealtime();
        final long l5 = l4 - l2;
        final long l6 = l4 - l3;
        final long l7 = l3 - l2;
        a a2 = new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", l5);
                jSONObject.put("renderDuration", l6);
                jSONObject.put("showToRenderDuration", l7);
                jSONObject.put("tag", (Object)string);
                jSONObject.put("renderType", n2);
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("ad_show_cost_time").b(jSONObject.toString());
            }
        };
        b.a("ad_show_cost_time", false, a2);
    }

    public static void a(final c c2) {
        b.a("request_monitor", false, new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("request_monitor").b(c2.toString());
            }
        });
    }

    public static void a(String string, boolean bl, a a2) {
        int n2 = com.bytedance.sdk.openadsdk.core.settings.o.ai().b(string);
        Object[] arrobject = new Object[]{"type=", string, "  ", n2};
        com.bytedance.sdk.component.utils.l.b("StatsLogManager", arrobject);
        if (!TextUtils.isEmpty((CharSequence)string) && n2 != 0) {
            if (a2 == null) {
                return;
            }
            boolean bl2 = n2 == 100;
            if (!bl2) {
                int n3 = (int)(1.0 + 100.0 * Math.random());
                boolean bl3 = false;
                if (n3 <= n2) {
                    bl3 = true;
                }
                bl2 = bl3;
            }
            if (bl2) {
                o.e().a(a2, bl);
            }
        }
    }

    public static void b(String string, String string2) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string)) {
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    return;
                }
                Object t2 = com.bytedance.sdk.openadsdk.j.a.b.b().a(string).b(string2);
                o.e().a(new a((com.bytedance.sdk.openadsdk.j.a.b)t2){
                    final /* synthetic */ com.bytedance.sdk.openadsdk.j.a.b a;
                    {
                        this.a = b2;
                    }

                    public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                        return this.a;
                    }
                }, false);
                return;
            }
            return;
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.e("StatsLogManager", throwable.getMessage());
            return;
        }
    }

    public static void c() {
        b.a("disk_log", false, new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                boolean bl = file.exists();
                long l2 = 0L;
                if (bl && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long l3 = b.a(file2);
                        l2 += l3;
                        jSONObject.put(file2.getName(), l3);
                    }
                }
                if (l2 < 524288000L) {
                    return null;
                }
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("disk_log").b(jSONObject.toString());
            }
        });
    }

    private boolean d(com.bytedance.sdk.openadsdk.j.a.b b2) {
        return b2 == null;
    }

    public void a(final long l2, final long l3) {
        final long l4 = l3 - l2;
        a a2 = new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject;
                int n2 = true ^ l.b.get();
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", l2);
                    jSONObject.put("endtime", l3);
                    jSONObject.put("start_type", n2);
                }
                catch (Throwable throwable) {}
                return ((com.bytedance.sdk.openadsdk.j.a.b)com.bytedance.sdk.openadsdk.j.a.b.b().a("general_label").h(String.valueOf((long)l4))).b(jSONObject.toString());
            }
        };
        b.a("general_label", false, a2);
    }

    public void a(final long l2, final String string) {
        b.a("ivrv_activity_finish", false, new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", l2);
                jSONObject.put("activity_name", (Object)string);
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("ivrv_activity_finish").b(jSONObject.toString());
            }
        });
    }

    public void a(final com.bytedance.sdk.openadsdk.j.a.b b2) {
        if (this.d(b2)) {
            return;
        }
        b2.a("express_ad_render");
        o.e().a(new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return b2;
            }
        });
    }

    public void a(final String string) {
        b.a("click_playable_test_tool", false, new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject;
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", (Object)string);
                }
                catch (Throwable throwable) {}
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("click_playable_test_tool").b(jSONObject.toString());
            }
        });
    }

    public void a(final String string, final int n2, final String string2) {
        b.a("use_playable_test_tool_error", false, new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject;
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", (Object)string);
                    jSONObject.put("error_code", n2);
                    jSONObject.put("error_message", (Object)string2);
                }
                catch (Throwable throwable) {}
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("use_playable_test_tool_error").b(jSONObject.toString());
            }
        });
    }

    public void a(final String string, final String string2) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return;
            }
            b.a(string, false, new a(){

                public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                    return com.bytedance.sdk.openadsdk.j.a.b.b().a(string).b(string2);
                }
            });
        }
    }

    public void a(final String string, final JSONObject jSONObject) {
        if (string != null) {
            if (jSONObject == null) {
                return;
            }
            b.a(string, false, new a(){

                public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                    return com.bytedance.sdk.openadsdk.j.a.b.b().a(string).b(jSONObject.toString());
                }
            });
        }
    }

    public void a(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Object object = jSONObject.opt("device_ad_mediation_platform");
        if (object instanceof String) {
            if (TextUtils.isEmpty((CharSequence)((String)object))) {
                return;
            }
            b.a("ad_revenue", true, new a(){

                /*
                 * Unable to fully structure code
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 * Lifted jumps to return sites
                 */
                public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                    jSONObject.put("event", 272);
                    jSONObject.put("uuid", (Object)j.c(o.a()));
                    var4_1 = "";
                    try {
                        if (j.a(o.a()) != null) {
                            var4_1 = j.a(o.a());
                        }
                        ** GOTO lbl12
                    }
                    catch (Throwable var5_2) {
                        try {
                            com.bytedance.sdk.component.utils.l.b("StatsLogManager", var5_2.getMessage());
lbl12: // 2 sources:
                            jSONObject.put("device_id", (Object)var4_1);
                            jSONObject.put("platform", (Object)"android");
                            jSONObject.put("partner", (Object)"PangleSDK");
                            return com.bytedance.sdk.openadsdk.j.a.b.b().a("ad_revenue").b(jSONObject.toString());
                        }
                        catch (Throwable var1_3) {
                            com.bytedance.sdk.component.utils.l.b("StatsLogManager", var1_3.getMessage());
                        }
                    }
                    return com.bytedance.sdk.openadsdk.j.a.b.b().a("ad_revenue").b(jSONObject.toString());
                }
            });
        }
    }

    public void b() {
        b.a("blind_mode_status", true, new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("blind_mode_status");
            }
        });
    }

    public void b(final com.bytedance.sdk.openadsdk.j.a.b b2) {
        if (this.d(b2)) {
            return;
        }
        b2.a("tpl_update_fail");
        o.e().a(new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return b2;
            }
        });
    }

    public void b(final String string) {
        b.a("close_playable_test_tool", false, new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject;
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", (Object)string);
                }
                catch (Throwable throwable) {}
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("close_playable_test_tool").b(jSONObject.toString());
            }
        });
    }

    public void c(final com.bytedance.sdk.openadsdk.j.a.b b2) {
        if (this.d(b2)) {
            return;
        }
        b2.a("show_backup_endcard");
        o.e().a(new a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                return b2;
            }
        });
    }

}

