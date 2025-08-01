/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ComponentName
 *  android.content.Context
 *  android.content.Intent
 *  android.content.pm.ActivityInfo
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.ResolveInfo
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Environment
 *  android.os.LocaleList
 *  android.os.Looper
 *  android.os.StatFs
 *  android.text.TextUtils
 *  android.util.Log
 *  android.view.View
 *  android.view.accessibility.AccessibilityManager
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.bykv.vk.openvk.component.video.api.a
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.o
 *  com.bytedance.sdk.component.utils.v
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.component.widget.SSWebView$a
 *  com.bytedance.sdk.openadsdk.core.c
 *  com.bytedance.sdk.openadsdk.core.m
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.j.a
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.multipro.c
 *  com.bytedance.sdk.openadsdk.multipro.d.a
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.r
 *  com.bytedance.sdk.openadsdk.utils.z
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.InterruptedException
 *  java.lang.Long
 *  java.lang.NoClassDefFoundError
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Locale
 *  java.util.Random
 *  java.util.TimeZone
 *  java.util.concurrent.Callable
 *  java.util.concurrent.CountDownLatch
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.FutureTask
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicInteger
 *  java.util.concurrent.locks.ReentrantLock
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.o;
import com.bytedance.sdk.component.utils.v;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.m;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.z;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

public class ac {
    private static final ExecutorService a;
    private static volatile boolean b;
    private static final AtomicInteger c;
    private static volatile String d;
    private static final ReentrantLock e;
    private static String f;
    private static String g;
    private static String h;
    private static final HashSet<String> i;
    private static final HashSet<String> j;

    static {
        HashSet hashSet;
        a = Executors.newSingleThreadExecutor();
        b = false;
        c = new AtomicInteger(0);
        d = "";
        e = new ReentrantLock();
        f = null;
        g = null;
        h = null;
        i = new HashSet((Collection)Arrays.asList((Object[])new String[]{"Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"}));
        j = hashSet = new HashSet();
        hashSet.addAll((Collection)Arrays.asList((Object[])new String[]{"America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"}));
    }

    public static int a(String string) {
        string.hashCode();
        int n2 = string.hashCode();
        int n3 = -1;
        switch (n2) {
            default: {
                break;
            }
            case 1844104722: {
                if (!string.equals((Object)"interaction")) break;
                n3 = 5;
                break;
            }
            case 564365438: {
                if (!string.equals((Object)"cache_splash_ad")) break;
                n3 = 4;
                break;
            }
            case -764631662: {
                if (!string.equals((Object)"fullscreen_interstitial_ad")) break;
                n3 = 3;
                break;
            }
            case -1263194568: {
                if (!string.equals((Object)"open_ad")) break;
                n3 = 2;
                break;
            }
            case -1364000502: {
                if (!string.equals((Object)"rewarded_video")) break;
                n3 = 1;
                break;
            }
            case -1695837674: {
                if (!string.equals((Object)"banner_ad")) break;
                n3 = 0;
            }
        }
        switch (n3) {
            default: {
                return 1;
            }
            case 5: {
                return 3;
            }
            case 3: {
                return 5;
            }
            case 2: 
            case 4: {
                return 4;
            }
            case 1: {
                return 7;
            }
            case 0: 
        }
        return 2;
    }

    public static Intent a(Context context, String string) {
        Intent intent = context.getPackageManager().getLaunchIntentForPackage(string);
        if (intent == null) {
            return null;
        }
        if (!intent.hasCategory("android.intent.category.LAUNCHER")) {
            intent.addCategory("android.intent.category.LAUNCHER");
        }
        intent.setPackage(null);
        intent.addFlags(2097152);
        intent.addFlags(268435456);
        return intent;
    }

    public static b a(Context context, Intent intent) {
        List list = context.getPackageManager().queryIntentActivities(intent, 65536);
        if (list != null && !list.isEmpty()) {
            ActivityInfo activityInfo = ((ResolveInfo)list.get((int)0)).activityInfo;
            if (activityInfo != null && !TextUtils.isEmpty((CharSequence)activityInfo.packageName) && !TextUtils.isEmpty((CharSequence)activityInfo.name)) {
                return new b(new ComponentName(activityInfo.packageName, activityInfo.name), list.size());
            }
            return new b(null, list.size());
        }
        return new b(null, 0);
    }

    public static String a(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        if (n2 != 5) {
                            if (n2 != 7) {
                                return null;
                            }
                            return "rewarded_video";
                        }
                        return "fullscreen_interstitial_ad";
                    }
                    return "open_ad";
                }
                return "interaction";
            }
            return "banner_ad";
        }
        return "embeded_ad";
    }

    public static String a(Context context) {
        String string = c.a((Context)context).b("total_memory", null);
        if (string == null || ac.b(string) <= 0L) {
            string = ac.c("MemTotal");
            if (ac.b(string) <= 0L) {
                string = ac.h();
            }
            c.a((Context)context).a("total_memory", string);
        }
        return string;
    }

    public static String a(q q2) {
        if (q2 == null) {
            return null;
        }
        try {
            String string = ac.c(q2.aS());
            return string;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static String a(String string, boolean bl) {
        String string2 = com.bytedance.sdk.openadsdk.core.o.d().G();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            String string3;
            int n2 = ac.p();
            if (n2 == 1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("https://");
                stringBuilder.append("pangolin16.sgsnssdk.com");
                stringBuilder.append(string);
                string3 = stringBuilder.toString();
            } else if (n2 == 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("https://");
                stringBuilder.append("pangolin16.sgsnssdk.com");
                stringBuilder.append(string);
                string3 = stringBuilder.toString();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("https://");
                stringBuilder.append("pangolin16.isnssdk.com");
                stringBuilder.append(string);
                string3 = stringBuilder.toString();
            }
            if (!bl) {
                return z.a((String)string3);
            }
            return ac.l(string3);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("https://");
        stringBuilder.append(string2);
        stringBuilder.append(string);
        String string4 = stringBuilder.toString();
        if (z.a() && !bl) {
            string4 = z.a((String)string4);
        }
        if (bl) {
            string4 = ac.l(string4);
        }
        return string4;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONObject a(q q2, long l2, com.bykv.vk.openvk.component.video.api.a a2) {
        if (q2 == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("creative_id", (Object)q2.Y());
            jSONObject.put("buffers_time", l2);
            com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
            if (b2 != null) {
                jSONObject.put("video_size", b2.e());
                jSONObject.put("video_resolution", (Object)b2.i());
            }
            ac.a(jSONObject, a2);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            l.c((String)"TTAD.ToolUtils", (String)"getVideoAction json error", (Throwable)jSONException);
            return jSONObject;
        }
    }

    public static JSONObject a(boolean bl, q q2, long l2, long l3, String string) {
        JSONObject jSONObject;
        block6 : {
            jSONObject = new JSONObject();
            jSONObject.put("creative_id", (Object)q2.Y());
            jSONObject.put("load_time", l2);
            com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
            if (b2 == null) break block6;
            try {
                jSONObject.put("video_size", b2.e());
                jSONObject.put("video_resolution", (Object)b2.i());
            }
            catch (JSONException jSONException) {
                l.c((String)"TTAD.ToolUtils", (String)"getVideoDownload json error", (Throwable)jSONException);
            }
        }
        if (!bl) {
            block7 : {
                jSONObject.put("error_code", l3);
                if (!TextUtils.isEmpty((CharSequence)string)) break block7;
                string = "unknown";
            }
            jSONObject.put("error_message", (Object)string);
            return jSONObject;
        }
        return jSONObject;
    }

    public static void a(q q2, View view) {
    }

    /*
     * Exception decompiling
     */
    public static void a(q var0, String var1) {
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

    public static void a(String string, String string2, Context context) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            int n2;
            if (!ac.j(context)) {
                return;
            }
            int n3 = 3572;
            int n4 = string2.length();
            int n5 = 0;
            int n6 = n4 % 3572;
            int n7 = 1;
            if (n6 == 0) {
                n2 = n4 / 3572;
                n5 = 0;
            } else {
                n2 = n7 + n4 / 3572;
            }
            while (n7 <= n2) {
                if (n3 < n4) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n2);
                    stringBuilder.append("-");
                    stringBuilder.append(n7);
                    stringBuilder.append(":");
                    stringBuilder.append(string2.substring(n5, n3));
                    Log.d((String)string, (String)stringBuilder.toString());
                    int n8 = n3 + 3572;
                    ++n7;
                    n5 = n3;
                    n3 = n8;
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n2);
                stringBuilder.append("-");
                stringBuilder.append(n7);
                stringBuilder.append(":");
                stringBuilder.append(string2.substring(n5));
                Log.d((String)string, (String)stringBuilder.toString());
                break;
            }
        }
    }

    public static void a(StringBuilder stringBuilder, String string, String string2) {
        if (stringBuilder != null) {
            if (TextUtils.isEmpty((CharSequence)string)) {
                return;
            }
            int n2 = stringBuilder.indexOf(string);
            if (n2 > 0) {
                stringBuilder.replace(n2, n2 + string.length(), string2);
            }
        }
    }

    /*
     * Exception decompiling
     */
    private static void a(JSONObject var0, com.bykv.vk.openvk.component.video.api.a var1) {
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

    public static boolean a() {
        return m.a() != null && !m.a().f();
    }

    public static int b(Context context, Intent intent) {
        if (intent == null) {
            return 0;
        }
        try {
            int n2 = context.getPackageManager().queryIntentActivities(intent, 65536).size();
            return n2;
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static long b(String string) {
        try {
            long l2 = Long.parseLong((String)string);
            return l2;
        }
        catch (Throwable throwable) {
            return 0L;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String b() {
        String string;
        string = "unKnow";
        com.bytedance.sdk.openadsdk.multipro.c.a((Context)com.bytedance.sdk.openadsdk.core.o.a());
        try {
            String string2;
            boolean bl = com.bytedance.sdk.openadsdk.multipro.b.c();
            String string3 = bl ? com.bytedance.sdk.openadsdk.multipro.d.a.b((String)"sp_multi_ua_data", (String)"android_system_ua", (String)string) : c.a((Context)com.bytedance.sdk.openadsdk.core.o.a()).b("android_system_ua", string);
            if (string3 != null && !string.equals((Object)string3)) {
                return string3;
            }
            FutureTask futureTask = new FutureTask((Callable)new a(2));
            a.execute((Runnable)futureTask);
            string = string2 = (String)futureTask.get(500L, TimeUnit.MILLISECONDS);
        }
        catch (Exception exception) {}
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" getAndroidSystemUA userAgent");
        stringBuilder.append(string);
        l.e((String)"getUA", (String)stringBuilder.toString());
        return string;
    }

    public static String b(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        if (n2 != 5) {
                            if (n2 != 7) {
                                return null;
                            }
                            return "rewarded_video_landingpage";
                        }
                        return "fullscreen_interstitial_ad";
                    }
                    return "splash_ad_landingpage";
                }
                return "interaction_landingpage";
            }
            return "banner_ad_landingpage";
        }
        return "embeded_ad_landingpage";
    }

    public static String b(Context context) {
        return c.a((Context)context).b("total_memory", "0");
    }

    /*
     * Exception decompiling
     */
    public static boolean b(Context var0, String var1) {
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

    public static boolean b(q q2) {
        boolean bl = true;
        if (q2 == null) {
            return bl;
        }
        int n2 = q2.aZ();
        boolean bl2 = com.bytedance.sdk.openadsdk.core.o.d().b(n2);
        int n3 = o.c((Context)com.bytedance.sdk.openadsdk.core.o.a());
        if (bl2 != bl) {
            if (!bl2) {
                if (!bl2) {
                    if (!bl2) {
                        return bl;
                    }
                    if (!ac.d(n3)) {
                        if (ac.f(n3)) {
                            return bl;
                        }
                        bl = false;
                    }
                    return bl;
                }
                return false;
            }
            if (!ac.e(n3) && !ac.d(n3)) {
                if (ac.f(n3)) {
                    return bl;
                }
                bl = false;
            }
            return bl;
        }
        return ac.d(n3);
    }

    public static long c(Context context) {
        return c.a((Context)context).b("total_internal_storage", 0L);
    }

    /*
     * Exception decompiling
     */
    public static String c() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[CATCHBLOCK]], but top level block is 1[TRYBLOCK]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public static String c(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3 && n2 != 4) {
                    if (n2 != 7) {
                        if (n2 != 8) {
                            return "embeded_ad";
                        }
                        return "fullscreen_interstitial_ad";
                    }
                    return "rewarded_video";
                }
                return "open_ad";
            }
            return "interaction";
        }
        return "banner_ad";
    }

    /*
     * Exception decompiling
     */
    public static String c(String var0) {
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

    /*
     * Exception decompiling
     */
    public static boolean c(Context var0, String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl43.1 : ICONST_0 : trying to set 0 previously set to 1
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

    public static long d(Context context) {
        return c.a((Context)context).b("free_internal_storage", 0L);
    }

    public static String d() {
        return r.a();
    }

    public static String d(String string) {
        return ac.a(string, false);
    }

    public static boolean d(int n2) {
        return n2 == 4;
    }

    public static long e(Context context) {
        return c.a((Context)context).b("total_sdcard_storage", 0L);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String e() {
        Class<ac> class_ = ac.class;
        synchronized (ac.class) {
            if (!TextUtils.isEmpty((CharSequence)f)) return f;
            Context context = com.bytedance.sdk.openadsdk.core.o.a();
            if (context == null) return f;
            try {
                f = context.getPackageName();
                return f;
            }
            catch (Throwable throwable) {
                l.c((String)"TTAD.ToolUtils", (String)"ToolUtils getPackageName throws exception :", (Throwable)throwable);
            }
            return f;
        }
    }

    public static String e(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = com.bytedance.sdk.openadsdk.core.o.d().H();
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            if (ac.p() == 2) {
                return "https://log.sgsnssdk.com/service/2/app_log/";
            }
            return "https://log-mva.isnssdk.com/service/2/app_log/";
        }
        if (!string.startsWith("http")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("https://");
            stringBuilder.append(string);
            string = stringBuilder.toString();
        }
        return string;
    }

    public static boolean e(int n2) {
        return n2 == 5;
    }

    public static int f(Context context) {
        return c.a((Context)context).b("is_root", -1);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String f() {
        Class<ac> class_ = ac.class;
        synchronized (ac.class) {
            if (!TextUtils.isEmpty((CharSequence)g)) return g;
            Context context = com.bytedance.sdk.openadsdk.core.o.a();
            if (context == null) return g;
            try {
                String string = ac.e();
                PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.o.a().getPackageManager().getPackageInfo(string, 0);
                g = String.valueOf((int)packageInfo.versionCode);
                h = packageInfo.versionName;
                return g;
            }
            catch (Throwable throwable) {
                l.c((String)"TTAD.ToolUtils", (String)"ToolUtils getVersionCode throws exception :", (Throwable)throwable);
            }
            return g;
        }
    }

    public static boolean f(int n2) {
        return n2 == 6;
    }

    /*
     * Exception decompiling
     */
    public static boolean f(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl11.1 : ICONST_0 : trying to set 1 previously set to 0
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

    public static int g(int n2) {
        if (n2 != 1) {
            if (n2 != 4) {
                if (n2 != 5) {
                    if (n2 != 6) {
                        return n2;
                    }
                    return 5;
                }
                return 4;
            }
            return 1;
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String g() {
        Class<ac> class_ = ac.class;
        synchronized (ac.class) {
            if (!TextUtils.isEmpty((CharSequence)h)) return h;
            Context context = com.bytedance.sdk.openadsdk.core.o.a();
            if (context == null) return h;
            try {
                String string = ac.e();
                PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.o.a().getPackageManager().getPackageInfo(string, 0);
                g = String.valueOf((int)packageInfo.versionCode);
                h = packageInfo.versionName;
                return h;
            }
            catch (Throwable throwable) {
                l.c((String)"TTAD.ToolUtils", (String)"ToolUtils getVersionName throws exception :", (Throwable)throwable);
            }
            return h;
        }
    }

    public static String g(Context context) {
        try {
            Locale locale = Build.VERSION.SDK_INT >= 24 ? context.getResources().getConfiguration().getLocales().get(0) : Locale.getDefault();
            String string = locale.getLanguage();
            String string2 = locale.getCountry();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append("_");
            stringBuilder.append(string2);
            String string3 = stringBuilder.toString();
            return string3;
        }
        catch (Exception exception) {
            l.e((String)"TTAD.ToolUtils", (String)exception.toString());
            return "";
        }
    }

    public static String g(String string) {
        boolean bl = TextUtils.isEmpty((CharSequence)string);
        String string2 = "";
        if (bl) {
            return string2;
        }
        if (string.contains((CharSequence)"KLLK")) {
            return string.replace((CharSequence)"KLLK", (CharSequence)"OPPO");
        }
        if (string.contains((CharSequence)"kllk")) {
            string2 = string.replace((CharSequence)"kllk", (CharSequence)"oppo");
        }
        return string2;
    }

    /*
     * Exception decompiling
     */
    public static String h() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26.1 : ACONST_NULL : trying to set 1 previously set to 0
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

    public static String h(Context context) {
        try {
            Locale locale = Build.VERSION.SDK_INT >= 24 ? context.getResources().getConfiguration().getLocales().get(0) : Locale.getDefault();
            String string = locale.getLanguage();
            return string;
        }
        catch (Exception exception) {
            l.e((String)"TTAD.ToolUtils", (String)exception.toString());
            return "";
        }
    }

    public static void h(final String string) {
        com.bytedance.sdk.openadsdk.j.b.a();
        com.bytedance.sdk.openadsdk.j.b.a((String)"reportMultiLog", (boolean)false, (com.bytedance.sdk.openadsdk.j.a)new com.bytedance.sdk.openadsdk.j.a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                if (!b && com.bytedance.sdk.openadsdk.core.o.d().W()) {
                    b = true;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("error", (Object)string);
                    return com.bytedance.sdk.openadsdk.j.a.b.b().a("reportMultiLog").b(jSONObject.toString());
                }
                return null;
            }
        });
    }

    public static boolean h(int n2) {
        if (n2 <= 0) {
            return false;
        }
        if (n2 >= 100) {
            return true;
        }
        int n3 = 1 + new Random(System.currentTimeMillis()).nextInt(100);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isMatchProbability: ");
        stringBuilder.append(n3);
        stringBuilder.append("/");
        stringBuilder.append(n2);
        l.b((String)"TTAD.ToolUtils", (String)stringBuilder.toString());
        boolean bl = false;
        if (n3 <= n2) {
            bl = true;
        }
        return bl;
    }

    public static String i() {
        return ac.c("MemTotal");
    }

    public static boolean i(Context context) {
        if (context != null) {
            boolean bl = context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30 && context.checkSelfPermission("android.permission.QUERY_ALL_PACKAGES") != 0;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("can query all package = ");
            stringBuilder.append(bl ^ true);
            l.c((String)"TTAD.ToolUtils", (String)stringBuilder.toString());
            return bl ^ true;
        }
        throw new IllegalArgumentException("params context is null");
    }

    public static boolean i(String string) {
        if (com.bytedance.sdk.openadsdk.core.l.e()) {
            return true;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("You must use method '");
        stringBuilder.append(string);
        stringBuilder.append("' after initialization, please check.");
        l.d((String)stringBuilder.toString());
        return false;
    }

    public static long j() {
        long l2;
        long l3;
        block3 : {
            int n2;
            try {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                if (Build.VERSION.SDK_INT >= 18) {
                    l3 = statFs.getBlockSizeLong();
                    l2 = statFs.getBlockCountLong();
                    break block3;
                }
                l3 = statFs.getBlockSize();
                n2 = statFs.getBlockCount();
            }
            catch (Throwable throwable) {
                return 0L;
            }
            l2 = n2;
        }
        return l2 * l3;
    }

    public static void j(String string) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("You should use method '");
        stringBuilder.append(string);
        stringBuilder.append("' on the asynchronous thread,it may cause anr, please check.");
        l.d((String)stringBuilder.toString());
    }

    /*
     * Exception decompiling
     */
    public static boolean j(Context var0) {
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static long k() {
        long l2;
        int n2;
        try {
            if (!ac.x()) return 0L;
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            l2 = statFs.getBlockSize();
            n2 = statFs.getBlockCount();
        }
        catch (Throwable throwable) {
            l.e((String)"TTAD.ToolUtils", (String)throwable.getMessage());
        }
        return l2 * (long)n2;
        return 0L;
    }

    public static long k(Context context) {
        int n2 = -1;
        try {
            n2 = context.getApplicationInfo().targetSdkVersion;
            Object[] arrobject = new Object[]{"targetSdkVersion = ", n2};
            l.b((String)"TTAD.ToolUtils", (Object[])arrobject);
        }
        catch (Throwable throwable) {
            l.e((String)"TTAD.ToolUtils", (String)throwable.getMessage());
        }
        return n2;
    }

    public static long l(Context context) {
        int n2 = -1;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                n2 = context.getApplicationInfo().minSdkVersion;
                Object[] arrobject = new Object[]{"minSdkVersion = ", n2};
                l.b((String)"TTAD.ToolUtils", (Object[])arrobject);
            }
        }
        catch (Throwable throwable) {
            l.e((String)"TTAD.ToolUtils", (String)throwable.getMessage());
        }
        return n2;
    }

    private static String l(String string) {
        try {
            String string2 = Uri.parse((String)string).buildUpon().appendQueryParameter("aid", "1371").appendQueryParameter("device_platform", "android").appendQueryParameter("version_code", ac.f()).toString();
            return string2;
        }
        catch (Exception exception) {
            l.e((String)"TTAD.ToolUtils", (String)exception.getMessage());
            return string;
        }
    }

    /*
     * Exception decompiling
     */
    public static boolean l() {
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

    public static int m(Context context) {
        return ac.g(v.a((Context)context, (long)0L));
    }

    public static String m() {
        return String.format((String)"https://%s", (Object[])new Object[]{"log.byteoversea.com/service/2/app_log_test/"});
    }

    public static String n() {
        int n2 = ac.p();
        if (n2 == 1) {
            return "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/renderer/package_sg.json";
        }
        if (n2 == 2) {
            return "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/renderer/package_sg.json";
        }
        return "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-va/renderer/package_va.json";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void n(Context context) {
        try {
            AtomicInteger atomicInteger = c;
            if (atomicInteger.get() != 0) {
                return;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager)context.getSystemService("accessibility");
            boolean bl = accessibilityManager.isEnabled();
            boolean bl2 = accessibilityManager.isTouchExplorationEnabled();
            if (bl && bl2) {
                atomicInteger.set(1);
                com.bytedance.sdk.openadsdk.j.b.a().b();
                return;
            }
            atomicInteger.set(2);
            return;
        }
        catch (Exception exception) {
            c.set(2);
            return;
        }
    }

    public static String o() {
        try {
            String string = TimeZone.getDefault().getID();
            return string;
        }
        catch (Exception exception) {
            l.e((String)"TTAD.ToolUtils", (String)exception.toString());
            return "";
        }
    }

    public static int p() {
        block10 : {
            String string;
            block9 : {
                block8 : {
                    try {
                        string = TimeZone.getDefault().getID();
                        if (i.contains((Object)string)) {
                            return 2;
                        }
                        if (string == null) break block8;
                    }
                    catch (Throwable throwable) {
                        l.e((String)"TTAD.ToolUtils", (String)throwable.toString());
                        return 0;
                    }
                    if (!string.startsWith("Asia/")) break block8;
                    return 2;
                }
                if (string != null) {
                    if (!string.startsWith("Europe/")) break block9;
                    return 4;
                }
            }
            if (string != null) {
                boolean bl;
                if (!string.startsWith("America/") || (bl = j.contains((Object)string))) break block10;
                return 5;
            }
        }
        return 3;
    }

    public static int q() {
        int n2 = TimeZone.getDefault().getRawOffset() / 3600000;
        if (n2 < -12) {
            n2 = -12;
        }
        if (n2 > 12) {
            n2 = 12;
        }
        return n2;
    }

    public static String r() {
        int n2 = -ac.q();
        if (n2 >= 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Etc/GMT+");
            stringBuilder.append(n2);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Etc/GMT");
        stringBuilder.append(n2);
        return stringBuilder.toString();
    }

    public static boolean s() {
        return c.get() == 1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String w() {
        try {
            WebView webView = new WebView(com.bytedance.sdk.openadsdk.core.o.a());
            webView.setWebViewClient((WebViewClient)new SSWebView.a());
            String string = webView.getSettings().getUserAgentString();
            if (string == null) return string;
            if ("unKnow".equals((Object)string)) return string;
            boolean bl = com.bytedance.sdk.openadsdk.multipro.b.c();
            if (bl) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a((String)"sp_multi_ua_data", (String)"webview_ua", (String)string);
                return string;
            }
            c.a((Context)com.bytedance.sdk.openadsdk.core.o.a()).a("webview_ua", string);
            return string;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("e:");
            stringBuilder.append(throwable.getMessage());
            l.e((String)"getUA", (String)stringBuilder.toString());
            return "unKnow";
        }
    }

    private static boolean x() {
        try {
            boolean bl = "mounted".equals((Object)Environment.getExternalStorageState());
            return bl;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static class a
    implements Callable<String> {
        private final int a;

        a(int n2) {
            this.a = n2;
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        private String b() {
            Throwable throwable;
            String string;
            block5 : {
                string = System.getProperty((String)"http.agent");
                if (string == null) return string;
                try {
                    if ("unKnow".equals((Object)string)) return string;
                    boolean bl = com.bytedance.sdk.openadsdk.multipro.b.c();
                    if (bl) {
                        com.bytedance.sdk.openadsdk.multipro.d.a.a((String)"sp_multi_ua_data", (String)"android_system_ua", (String)string);
                        return string;
                    }
                    c.a((Context)com.bytedance.sdk.openadsdk.core.o.a()).a("android_system_ua", string);
                    return string;
                }
                catch (Throwable throwable2) {}
                break block5;
                catch (Throwable throwable3) {
                    string = "unKnow";
                    throwable = throwable3;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("e:");
            stringBuilder.append(throwable.getMessage());
            l.e((String)"getUA", (String)stringBuilder.toString());
            return string;
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        private String c() {
            a a2 = this;
            synchronized (a2) {
                final String[] arrstring = new String[]{"unKnow"};
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                aa.a((Runnable)new Runnable(){

                    public void run() {
                        arrstring[0] = ac.w();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("webview ua\uff1a");
                        stringBuilder.append(arrstring[0]);
                        l.b((String)"getUA", (String)stringBuilder.toString());
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await(2L, TimeUnit.SECONDS);
                    return arrstring[0];
                }
                catch (InterruptedException interruptedException) {
                    l.e((String)"TTAD.ToolUtils", (String)interruptedException.getMessage());
                    return arrstring[0];
                }
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public String a() throws Exception {
            a a2 = this;
            synchronized (a2) {
                String string = "unKnow";
                int n2 = this.a;
                if (n2 == 1) {
                    return this.c();
                }
                if (n2 != 2) return string;
                return this.b();
            }
        }

        public /* synthetic */ Object call() throws Exception {
            return this.a();
        }

    }

    public static class b {
        public final ComponentName a;
        public final int b;

        public b(ComponentName componentName, int n2) {
            this.a = componentName;
            this.b = n2;
        }
    }

}

