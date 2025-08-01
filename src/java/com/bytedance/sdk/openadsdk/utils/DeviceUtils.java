/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.content.res.Resources
 *  android.database.ContentObserver
 *  android.media.AudioManager
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.PowerManager
 *  android.os.SystemClock
 *  android.provider.Settings
 *  android.provider.Settings$Global
 *  android.provider.Settings$Secure
 *  android.provider.Settings$System
 *  android.text.TextUtils
 *  android.util.DisplayMetrics
 *  android.view.accessibility.AccessibilityManager
 *  com.bytedance.JProtect
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.core.c
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.i.g
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.com.bytedance.overseas.sdk.b.a
 *  com.google.android.gms.ads.identifier.AdvertisingIdClient
 *  com.google.android.gms.ads.identifier.AdvertisingIdClient$Info
 *  com.safedk.android.utils.Logger
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Locale
 *  java.util.concurrent.CopyOnWriteArrayList
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.i.g;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

public class DeviceUtils {
    public static String a = "";
    private static volatile boolean b = false;
    private static volatile boolean c = false;
    private static volatile boolean d = true;
    private static long e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;

    /*
     * Exception decompiling
     */
    @JProtect
    public static JSONObject a(Context var0, boolean var1) {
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

    private static void a(JSONObject jSONObject) throws JSONException {
        DeviceUtils.b(jSONObject);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @JProtect
    public static boolean a() {
        if (SystemClock.elapsedRealtime() - e < 20000L) return d;
        e = SystemClock.elapsedRealtime();
        try {
            PowerManager powerManager = (PowerManager)o.a().getSystemService("power");
            if (powerManager == null) return d;
            boolean bl = Build.VERSION.SDK_INT >= 20 ? powerManager.isInteractive() : powerManager.isScreenOn();
            d = bl;
            return d;
        }
        catch (Throwable throwable) {
            l.e((String)"TTAD.DeviceUtils", (String)throwable.getMessage());
        }
        return d;
    }

    /*
     * Exception decompiling
     */
    public static boolean a(Context var0) {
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

    static /* synthetic */ boolean a(boolean bl) {
        b = bl;
        return bl;
    }

    public static int b() {
        return c.a((Context)o.a()).b("limit_ad_track", -1);
    }

    static /* synthetic */ int b(int n2) {
        h = n2;
        return n2;
    }

    private static void b(JSONObject jSONObject) throws JSONException {
        jSONObject.put("model", (Object)Build.MODEL);
        if (o.d().A("gaid")) {
            jSONObject.put("gaid", (Object)com.com.bytedance.overseas.sdk.b.a.a().b());
        }
    }

    /*
     * Exception decompiling
     */
    public static boolean b(Context var0) {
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

    static /* synthetic */ int c(int n2) {
        i = n2;
        return n2;
    }

    public static int c(Context context) {
        if (DeviceUtils.b(context)) {
            return 3;
        }
        if (DeviceUtils.a(context)) {
            return 2;
        }
        return 1;
    }

    public static String c() {
        if (Build.VERSION.SDK_INT >= 21) {
            String string2 = Locale.getDefault().toLanguageTag();
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                return string2;
            }
            return "";
        }
        return Locale.getDefault().getLanguage();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float d() {
        int n2 = -1;
        try {
            Context context = o.a();
            if (context != null) {
                n2 = Settings.System.getInt((ContentResolver)context.getContentResolver(), (String)"screen_brightness", (int)n2);
            }
        }
        catch (Throwable throwable) {
            l.e((String)"TTAD.DeviceUtils", (String)throwable.getMessage());
        }
        if (n2 < 0) {
            return -1.0f;
        }
        return (float)Math.round((float)(10.0f * ((float)n2 / 255.0f))) / 10.0f;
    }

    static /* synthetic */ int d(int n2) {
        j = n2;
        return n2;
    }

    public static JSONObject d(Context context) {
        return DeviceUtils.a(context, false);
    }

    public static int e() {
        AccessibilityManager accessibilityManager = (AccessibilityManager)o.a().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        return (int)accessibilityManager.isEnabled();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int e(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            int n2 = Build.VERSION.SDK_INT;
            ContentResolver contentResolver = n2 >= 17 ? context.getContentResolver() : context.getContentResolver();
            return Settings.Secure.getInt((ContentResolver)contentResolver, (String)"adb_enabled", (int)-1);
        }
        catch (Throwable throwable) {
            l.e((String)"TTAD.DeviceUtils", (String)throwable.getMessage());
            return -1;
        }
    }

    public static int f() {
        return h;
    }

    public static int f(Context context) {
        block4 : {
            try {
                int n2 = Build.VERSION.SDK_INT;
                if (n2 < 17) break block4;
            }
            catch (Throwable throwable) {
                return -1;
            }
            return Settings.Global.getInt((ContentResolver)context.getContentResolver(), (String)"airplane_mode_on", (int)0) != 0;
        }
        int n3 = Settings.System.getInt((ContentResolver)context.getContentResolver(), (String)"airplane_mode_on", (int)0);
        return n3 != 0;
    }

    public static int g() {
        return i;
    }

    public static int g(Context context) {
        return f;
    }

    public static int h() {
        return g;
    }

    public static String h(Context context) {
        if (TextUtils.isEmpty((CharSequence)a)) {
            a = c.a((Context)context).b("framework_name", "");
        }
        return a;
    }

    /*
     * Exception decompiling
     */
    @JProtect
    public static void i() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl82 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    public static void i(Context context) {
        AudioInfoReceiver.b(context);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void j() {
        try {
            int n2 = ((AudioManager)o.a().getSystemService("audio")).getRingerMode();
            if (n2 == 2) {
                f = 1;
                return;
            }
            if (n2 == 1) {
                f = 2;
                return;
            }
            f = 0;
            return;
        }
        catch (Throwable throwable) {}
    }

    /*
     * Exception decompiling
     */
    public static void j(Context var0) {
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

    static /* synthetic */ int k() {
        return h;
    }

    static /* synthetic */ int l() {
        return g;
    }

    /*
     * Exception decompiling
     */
    private static int m(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl21.1 : ICONST_M1 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    static /* synthetic */ boolean m() {
        return b;
    }

    private static int n(Context context) {
        return j;
    }

    private static float o(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    private static int p(Context context) {
        return k;
    }

    private static void q(Context context) {
        int n2;
        try {
            AudioManager audioManager = (AudioManager)context.getSystemService("audio");
            g = audioManager.getStreamMaxVolume(3);
            h = n2 = audioManager.getStreamVolume(3);
        }
        catch (Throwable throwable) {}
        double d2 = n2;
        int n3 = g;
        double d3 = n3;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        int n4 = (int)(100.0 * (d2 / d3));
        i = n4;
    }

    private static void r(Context context) {
        if (context == null) {
            return;
        }
        aa.b((h)new h("DeviceUtils_get_low_power_mode", context.getApplicationContext()){
            final /* synthetic */ Context a;
            {
                this.a = context;
                super(string2);
            }

            public void run() {
                k = DeviceUtils.s(this.a);
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int s(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI") && !Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
                PowerManager powerManager = (PowerManager)context.getSystemService("power");
                if (Build.VERSION.SDK_INT < 21) {
                }
                if (powerManager.isPowerSaveMode()) {
                    return 1;
                }
            } else {
                int n2 = DeviceUtils.t(context);
                return n2;
            }
        }
        finally {
            return 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int t(Context context) {
        try {
            boolean bl = Build.MANUFACTURER.equalsIgnoreCase("XIAOMI");
            int n2 = 1;
            if (bl) {
                if (Settings.System.getInt((ContentResolver)context.getContentResolver(), (String)"POWER_SAVE_MODE_OPEN") != n2) return 0;
                return n2;
            }
            if (!Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) return 0;
            int n3 = Settings.System.getInt((ContentResolver)context.getContentResolver(), (String)"SmartModeStatus");
            if (n3 != 4) return 0;
            return n2;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private static void u(Context context) {
        final Context context2 = context.getApplicationContext();
        if (context2 == null) {
            return;
        }
        ContentObserver contentObserver = new ContentObserver(null){

            public void onChange(boolean bl) {
                super.onChange(bl);
                DeviceUtils.r(context2);
            }
        };
        context.getContentResolver().registerContentObserver(Uri.parse((String)"content://settings/system/POWER_SAVE_MODE_OPEN"), false, contentObserver);
    }

    public static class AudioInfoReceiver
    extends BroadcastReceiver {
        static final CopyOnWriteArrayList<g> a = new CopyOnWriteArrayList();

        public static void a(g g2) {
            if (g2 != null) {
                CopyOnWriteArrayList<g> copyOnWriteArrayList = a;
                if (copyOnWriteArrayList.contains((Object)g2)) {
                    return;
                }
                copyOnWriteArrayList.add((Object)g2);
            }
        }

        /*
         * Exception decompiling
         */
        private static void b(Context var0) {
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
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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

        public static void b(g g2) {
            if (g2 == null) {
                return;
            }
            a.remove((Object)g2);
        }

        public void onReceive(Context context, Intent intent) {
            Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/utils/DeviceUtils$AudioInfoReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            this.safedk_DeviceUtils$AudioInfoReceiver_onReceive_6ed9f25278ee34db49bb78426f1b13f9(context, intent);
        }

        /*
         * Exception decompiling
         */
        public void safedk_DeviceUtils$AudioInfoReceiver_onReceive_6ed9f25278ee34db49bb78426f1b13f9(Context var1, Intent var2) {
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
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
    }

    private static class a
    extends BroadcastReceiver {
        private a() {
        }

        static /* synthetic */ void a(Context context) {
            a.b(context);
        }

        private static void b(Context context) {
            if (Build.VERSION.SDK_INT >= 21 && context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                intentFilter.addAction("huawei.intent.action.POWER_MODE_CHANGED_ACTION");
                if (Build.VERSION.SDK_INT >= 33) {
                    context.registerReceiver((BroadcastReceiver)new a(), intentFilter, 2);
                    return;
                }
                context.registerReceiver((BroadcastReceiver)new a(), intentFilter);
            }
        }

        public void onReceive(Context context, Intent intent) {
            Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/utils/DeviceUtils$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            this.safedk_DeviceUtils$a_onReceive_b0f1b5e8d1a370be1660b6d76deba669(context, intent);
        }

        public void safedk_DeviceUtils$a_onReceive_b0f1b5e8d1a370be1660b6d76deba669(Context context, Intent intent) {
            if (intent != null) {
                if (context == null) {
                    return;
                }
                if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals((Object)intent.getAction())) {
                    DeviceUtils.r(context);
                    return;
                }
                if ("huawei.intent.action.POWER_MODE_CHANGED_ACTION".equals((Object)intent.getAction())) {
                    int n2 = intent.getIntExtra("state", 0);
                    int n3 = 0;
                    if (n2 == 1) {
                        n3 = 1;
                    }
                    k = n3;
                }
            }
        }
    }

    public static class b
    implements Runnable {
        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void run() {
            int n2;
            block3 : {
                try {
                    String string2;
                    AdvertisingIdClient.Info info = AdvertisingIdClient.getAdvertisingIdInfo((Context)o.a());
                    if (info == null) return;
                    n2 = info.isLimitAdTrackingEnabled() ? 1 : 0;
                    if (!o.d().A("gaid") || TextUtils.isEmpty((CharSequence)(string2 = info.getId()))) break block3;
                    com.com.bytedance.overseas.sdk.b.a.a().b(string2);
                    com.com.bytedance.overseas.sdk.b.a.a((String)string2);
                }
                catch (Throwable throwable) {
                    l.e((String)"TTAD.DeviceUtils", (String)throwable.getMessage());
                    return;
                }
                catch (IOException iOException) {
                    l.c((String)"TTAD.DeviceUtils", (String)"getLmtTask error : signaling connection to Google Play Services failed.", (Throwable)iOException);
                    return;
                }
            }
            if (n2 == -1) return;
            c.a((Context)o.a()).a("limit_ad_track", n2);
        }
    }

}

