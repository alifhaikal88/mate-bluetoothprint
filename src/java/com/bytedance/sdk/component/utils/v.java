/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.os.SystemClock
 *  android.telephony.TelephonyManager
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.h
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.p;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class v {
    private static final Object a = new Object();
    private static final Map<a, Object> b = new ConcurrentHashMap();
    private static AtomicBoolean c = new AtomicBoolean(false);
    private static volatile int d = -1;
    private static volatile long e = 0L;
    private static volatile int f = 60000;
    private static p g = null;
    private static final AtomicBoolean h = new AtomicBoolean(false);

    public static int a(Context context, long l2) {
        long l3 = SystemClock.elapsedRealtime();
        if (l2 + e <= l3) {
            return v.b(context);
        }
        if (d == -1) {
            return v.b(context);
        }
        if (l3 - e >= (long)f) {
            v.b(context, null, false, false);
        }
        return d;
    }

    public static void a(a a2) {
        if (a2 == null) {
            return;
        }
        b.remove((Object)a2);
    }

    /*
     * Exception decompiling
     */
    public static void a(a var0, Context var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private static int b(Context context) {
        d = v.c(context);
        e = SystemClock.elapsedRealtime();
        return d;
    }

    private static void b(Context context, Intent intent, int n2, boolean bl) {
        Map<a, Object> map = b;
        if (map != null) {
            if (map.size() <= 0) {
                return;
            }
            for (a a2 : map.keySet()) {
                if (a2 == null) continue;
                a2.a(context, intent, bl ^ true, n2);
            }
        }
    }

    private static void b(final Context context, final Intent intent, final boolean bl, final boolean bl2) {
        if (!bl && bl2) {
            d = 0;
            return;
        }
        if (h.compareAndSet(false, true)) {
            h h2 = new h("getNetworkType"){

                public void run() {
                    int n2 = bl2 ? 0 : v.b(context);
                    d = n2;
                    h.set(false);
                    if (bl) {
                        v.b(context, intent, d, bl2);
                    }
                }
            };
            f.b((h)h2);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive exception aggregation
     */
    private static int c(Context var0) {
        block12 : {
            try {
                var1_1 = ((ConnectivityManager)var0.getSystemService("connectivity")).getActiveNetworkInfo();
                if (var1_1 != null && var1_1.isAvailable()) {
                    var2_2 = var1_1.getType();
                    if (var2_2 != 0) {
                        if (var2_2 != 1) {
                            return 1;
                        }
                        break block12;
                    }
                    var3_3 = (TelephonyManager)var0.getSystemService("phone");
                    switch (var1_1.getSubtype()) {
                        default: {
                            var5_4 = var1_1.getSubtypeName();
                            break;
                        }
                        case 13: 
                        case 18: 
                        case 19: {
                            var4_5 = v.g;
                            if (var4_5 == null || !var4_5.a(var0, var3_3)) break;
                            return 6;
                        }
                    }
                    if (!TextUtils.isEmpty((CharSequence)var5_4) && (var5_4.equalsIgnoreCase("TD-SCDMA") || var5_4.equalsIgnoreCase("WCDMA") || (var6_6 = var5_4.equalsIgnoreCase("CDMA2000")))) {
                        return 3;
                    }
                    return 1;
                }
                return 0;
            }
            catch (Throwable v0) {
                return 1;
            }
        }
        return 4;
        {
            case 20: {
                return 6;
            }
        }
        return 5;
        {
            case 3: 
            case 5: 
            case 6: 
            case 8: 
            case 9: 
            case 10: 
            case 12: 
            case 14: 
            case 15: 
            case 17: {
                return 3;
            }
            ** case 1:
            ** case 2:
            ** case 4:
            ** case 7:
            ** case 11:
            ** case 16:
        }
lbl32: // 1 sources:
        return 2;
    }

    public static interface a {
        public void a(Context var1, Intent var2, boolean var3, int var4);
    }

    private static class b
    extends BroadcastReceiver {
        private b() {
        }

        public void onReceive(Context context, Intent intent) {
            boolean bl = intent.getBooleanExtra("noConnectivity", false);
            Map map = b;
            boolean bl2 = false;
            if (map != null) {
                int n2 = b.size();
                bl2 = false;
                if (n2 > 0) {
                    bl2 = true;
                }
            }
            v.b(context, intent, bl2, bl);
        }
    }

}

