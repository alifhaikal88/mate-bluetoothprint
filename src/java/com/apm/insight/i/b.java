/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Process
 *  android.os.SystemClock
 *  com.apm.insight.b.g
 *  com.apm.insight.b.h
 *  com.apm.insight.b.h$e
 *  com.apm.insight.b.k
 *  com.apm.insight.c
 *  com.apm.insight.c.b
 *  com.apm.insight.entity.a
 *  com.apm.insight.i
 *  com.apm.insight.i.a
 *  com.apm.insight.l.a
 *  com.apm.insight.l.i
 *  com.apm.insight.l.o
 *  com.apm.insight.l.r
 *  com.apm.insight.l.v
 *  com.apm.insight.runtime.a
 *  com.apm.insight.runtime.a.c
 *  com.apm.insight.runtime.a.c$a
 *  com.apm.insight.runtime.k
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.apm.insight.i;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.b.g;
import com.apm.insight.b.h;
import com.apm.insight.c;
import com.apm.insight.i;
import com.apm.insight.i.a;
import com.apm.insight.l.o;
import com.apm.insight.l.r;
import com.apm.insight.l.v;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.a.c;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.k;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

public class b
implements com.apm.insight.g.c {
    private Context a;

    public b(Context context) {
        this.a = context;
    }

    static /* synthetic */ Context a(b b2) {
        return b2.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(final long l2, final Thread thread, final Throwable throwable, final String string, File file, final String string2, final boolean bl) {
        b b2 = this;
        synchronized (b2) {
            boolean bl2;
            final File file2 = new File(o.a((Context)this.a), string);
            com.apm.insight.g.a.a().a(file2.getName());
            file2.mkdirs();
            com.apm.insight.l.i.f((File)file2);
            final boolean bl3 = v.c((Throwable)throwable);
            f f2 = f.a();
            CrashType crashType = CrashType.LAUNCH;
            c.a a2 = new c.a(){
                long a = 0L;

                /*
                 * Unable to fully structure code
                 * Enabled aggressive block sorting
                 * Lifted jumps to return sites
                 */
                public com.apm.insight.entity.a a(int var1_1, com.apm.insight.entity.a var2_2) {
                    this.a = SystemClock.uptimeMillis();
                    if (var1_1 == 0) ** GOTO lbl52
                    if (var1_1 != 1) {
                        if (var1_1 != 2) {
                            if (var1_1 != 3) {
                                if (var1_1 == 4) {
                                    if (bl3 != false) return var2_2;
                                    com.apm.insight.l.a.a((Context)b.a(b.this), (JSONObject)var2_2.h());
                                    return var2_2;
                                }
                                if (var1_1 != 5) {
                                    return var2_2;
                                }
                                var23_3 = string;
                                var24_4 = "crash_uuid";
                            } else {
                                var22_5 = v.b((String)Thread.currentThread().getName());
                                if (var22_5 != null) {
                                    var2_2.a("all_thread_stacks", (Object)var22_5);
                                }
                                var23_3 = k.b((String)i.f());
                                var24_4 = "logcat";
                            }
                            var2_2.a(var24_4, (Object)var23_3);
                            return var2_2;
                        }
                        if (bl3) {
                            com.apm.insight.l.a.a((Context)b.a(b.this), (JSONObject)var2_2.h());
                        }
                        var2_2.a("launch_did", (Object)a.a((Context)b.a(b.this)));
                        var16_6 = g.b().c();
                        var17_7 = SystemClock.uptimeMillis();
                        var19_8 = g.b().a(var17_7).a();
                        var20_9 = com.apm.insight.b.k.a((int)100, (long)var17_7);
                        var2_2.a("history_message", (Object)var16_6);
                        var2_2.a("current_message", (Object)var19_8);
                        var2_2.a("pending_messages", (Object)var20_9);
                        var2_2.a("disable_looper_monitor", String.valueOf((boolean)com.apm.insight.runtime.a.d()));
                        var6_10 = String.valueOf((boolean)com.apm.insight.c.b.a());
                        var7_11 = "npth_force_apm_crash";
                    } else {
                        var2_2.a("timestamp", (Object)l2);
                        var2_2.a("main_process", (Object)com.apm.insight.l.a.b((Context)b.a(b.this)));
                        var2_2.a("crash_type", (Object)CrashType.JAVA);
                        var9_12 = thread;
                        var10_13 = var9_12 != null ? var9_12.getName() : "";
                        var2_2.a("crash_thread_name", (Object)var10_13);
                        var2_2.a("tid", (Object)Process.myTid());
                        var11_14 = Npth.hasCrashWhenJavaCrash();
                        var12_15 = "true";
                        var13_16 = var11_14 != false ? var12_15 : "false";
                        var2_2.a("crash_after_crash", var13_16);
                        if (!NativeImpl.d()) {
                            var12_15 = "false";
                        }
                        var2_2.a("crash_after_native", var12_15);
                        com.apm.insight.g.a.a().a(thread, throwable, true, var2_2);
                        return var2_2;
lbl52: // 1 sources:
                        var2_2.a("stack", (Object)v.a((Throwable)throwable));
                        var2_2.a("event_type", (Object)"start_crash");
                        var2_2.a("isOOM", (Object)bl3);
                        var2_2.a("crash_time", (Object)l2);
                        var2_2.a("launch_mode", (Object)com.apm.insight.runtime.a.b.b());
                        var2_2.a("launch_time", (Object)com.apm.insight.runtime.a.b.c());
                        var3_17 = string2;
                        if (var3_17 == null) return var2_2;
                        var2_2.a("crash_md5", (Object)var3_17);
                        var2_2.a("crash_md5", string2);
                        var5_18 = bl;
                        if (var5_18 == false) return var2_2;
                        var6_10 = String.valueOf((boolean)var5_18);
                        var7_11 = "has_ignore";
                    }
                    var2_2.a(var7_11, var6_10);
                    return var2_2;
                }

                public com.apm.insight.entity.a a(int n2, com.apm.insight.entity.a a2, boolean bl2) {
                    if (r.a((int)r.b((int)n2))) {
                        return a2;
                    }
                    try {
                        File file = file2;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(file2.getName());
                        stringBuilder.append(".");
                        stringBuilder.append(n2);
                        com.apm.insight.l.i.a((File)new File(file, stringBuilder.toString()), (JSONObject)a2.h(), (boolean)false);
                        return a2;
                    }
                    catch (IOException iOException) {
                        iOException.printStackTrace();
                        return a2;
                    }
                }

                public void a(Throwable throwable2) {
                }
            };
            com.apm.insight.entity.a a3 = f2.a(crashType, null, a2, true);
            long l3 = System.currentTimeMillis();
            long l4 = l3 - l2;
            try {
                a3.a("crash_type", "normal");
                a3.b("crash_cost", String.valueOf((long)l4));
                a3.a("crash_cost", String.valueOf((long)(l4 / 1000L)));
            }
            catch (Throwable throwable2) {
                c.a().a("NPTH_CATCH", throwable2);
            }
            boolean bl4 = r.a((int)4);
            if (bl4) {
                return;
            }
            if (!Npth.isStopUpload() && !(bl2 = r.a((int)2048))) {
                return;
            }
            return;
        }
    }

    @Override
    public void a(long l2, Thread thread, Throwable throwable, String string, File file, String string2, boolean bl) {
        this.b(l2, thread, throwable, string, file, string2, bl);
    }

    @Override
    public boolean a(Throwable throwable) {
        return true;
    }

}

