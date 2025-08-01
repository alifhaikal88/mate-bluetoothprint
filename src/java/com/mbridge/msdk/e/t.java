/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  org.json.JSONObject
 */
package com.mbridge.msdk.e;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.e.m;
import com.mbridge.msdk.e.w;
import java.util.HashMap;
import org.json.JSONObject;

public class t {
    private static volatile t d;
    Handler a = new Handler(Looper.getMainLooper()){

        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            try {
                t.this.c();
                t.this.a.removeMessages(1);
                t.this.d();
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return;
            }
        }
    };
    private m b;
    private w c;
    private volatile boolean e = false;
    private int f = 30000;
    private final HashMap<String, String> g = new HashMap();

    private t() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static t a() {
        if (d != null) return d;
        Class<t> class_ = t.class;
        synchronized (t.class) {
            if (d != null) return d;
            d = new t();
            // ** MonitorExit[var1] (shouldn't be in output)
            return d;
        }
    }

    private void d() {
        try {
            this.a.sendEmptyMessageDelayed(1, (long)this.f);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public final void a(Context context, w w2, int n2, JSONObject jSONObject) {
        m m2;
        this.c = w2;
        this.f = n2;
        this.b = m2 = m.a("monitor", context, w2);
        if (m2 != null) {
            m2.a(jSONObject);
            this.b.a();
        }
        this.b();
    }

    public final void b() {
        t t2 = this;
        synchronized (t2) {
            block4 : {
                boolean bl = this.e;
                if (!bl) break block4;
                return;
            }
            this.e = true;
            this.d();
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void c() {
        var1_1 = m.d();
        if (var1_1.length == 0) {
            return;
        }
        var3_2 = var1_1.length;
        for (var4_3 = 0; var4_3 < var3_2; ++var4_3) {
            var5_4 = var1_1[var4_3];
            var6_5 = var5_4.c();
            if ("monitor".equals((Object)var6_5)) continue;
            var7_6 = var5_4.b();
            var8_7 = var5_4.f();
            var9_8 = var8_7[1];
            if (var9_8 == 0L) continue;
            {
                catch (Exception var2_19) {
                    var2_19.printStackTrace();
                    return;
                }
            }
            var11_9 = var8_7[0];
            var13_10 = this.g.containsKey((Object)var6_5);
            if (!var13_10) ** GOTO lbl28
            var28_17 = (String)this.g.get((Object)var6_5);
            var29_18 = new StringBuilder();
            var29_18.append(var11_9);
            var29_18.append("");
            if (var29_18.toString().equals((Object)var28_17)) continue;
lbl28: // 2 sources:
            var14_11 = this.g;
            var15_12 = new StringBuilder();
            var15_12.append(var11_9);
            var15_12.append("");
            var14_11.put((Object)var6_5, (Object)var15_12.toString());
            var19_13 = this.b;
            if (var19_13 == null) continue;
            try {
                var20_14 = new e("event_lib_monitor");
                var20_14.b(1);
                var22_16 = new JSONObject();
                var22_16.put("key", (Object)"m_report_rate");
                var22_16.put("task_name", (Object)var6_5);
                var22_16.put("task_count", var9_8);
                var22_16.put("task_session_id", (Object)var7_6);
                var22_16.put("task_ts", var11_9);
                var20_14.a(var22_16);
                this.b.a(var20_14);
                continue;
            }
            catch (Exception var21_15) {
                var21_15.printStackTrace();
            }
        }
    }

}

