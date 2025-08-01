/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.media.AudioManager
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.VibrationEffect
 *  android.os.Vibrator
 *  android.view.View
 *  android.widget.Toast
 *  androidx.preference.PreferenceManager
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassCastException
 *  java.lang.ClassNotFoundException
 *  java.lang.Deprecated
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.text.SimpleDateFormat
 *  java.util.Date
 *  java.util.Locale
 *  java.util.UUID
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.RejectedExecutionException
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 *  java.util.zip.CRC32
 *  org.json.JSONException
 */
package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.widget.Toast;
import androidx.preference.PreferenceManager;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.d1;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.p0;
import com.adcolony.sdk.q;
import com.adcolony.sdk.v0;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.CRC32;
import org.json.JSONException;

class z0 {
    private static ExecutorService a = z0.h();
    static Handler b;

    static double a(AudioManager audioManager) {
        double d2;
        int n2;
        if (audioManager == null) {
            new e0.a().a("getAudioVolume() called with a null AudioManager").a(e0.i);
            return 0.0;
        }
        try {
            d2 = audioManager.getStreamVolume(3);
            n2 = audioManager.getStreamMaxVolume(3);
        }
        catch (Exception exception) {
            new e0.a().a("Exception occurred when accessing AudioManager: ").a(exception.toString()).a(e0.i);
            return 0.0;
        }
        double d3 = n2;
        if (d3 == 0.0) {
            return 0.0;
        }
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        return d2 / d3;
    }

    static int a(Context context, String string) {
        return z0.a(z0.c(context), string);
    }

    static int a(SharedPreferences sharedPreferences, String string) {
        try {
            int n2 = sharedPreferences.getInt(string, -1);
            return n2;
        }
        catch (ClassCastException classCastException) {
            e0.a a2 = new e0.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Key ");
            stringBuilder.append(string);
            stringBuilder.append(" in SharedPreferences ");
            a2.a(stringBuilder.toString()).a("does not have an int value.").a(e0.g);
            return -1;
        }
    }

    static int a(View view) {
        if (view == null) {
            return 0;
        }
        int[] arrn = new int[]{0, 0};
        view.getLocationOnScreen(arrn);
        return (int)((float)arrn[0] / com.adcolony.sdk.a.b().n().s());
    }

    static int a(String string) {
        CRC32 cRC32 = new CRC32();
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            cRC32.update((int)string.charAt(i2));
        }
        return (int)cRC32.getValue();
    }

    static AudioManager a(Context context) {
        if (context == null) {
            new e0.a().a("getAudioManager called with a null Context").a(e0.i);
            return null;
        }
        return (AudioManager)context.getSystemService("audio");
    }

    static e1 a(int n2) {
        e1 e12 = c0.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            c0.a(e12, z0.a());
        }
        return e12;
    }

    static f1 a(f1 f12) {
        f12.a(new String[]{"data_path", "media_path", "temp_storage_path", "device_api", "display_dpi", "mac_address", "memory_class", "memory_used_mb", "model", "arch", "timezone_ietf", "timezone_gmt_m", "timezone_dst_m", "density", "dark_mode", "launch_metadata"});
        return f12;
    }

    static String a() {
        return UUID.randomUUID().toString();
    }

    static String a(e1 e12) throws JSONException {
        String string = "";
        block9 : for (int i2 = 0; i2 < e12.b(); ++i2) {
            if (i2 > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append(",");
                string = stringBuilder.toString();
            }
            switch (e12.b(i2)) {
                default: {
                    continue block9;
                }
                case 7: {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("SU");
                    string = stringBuilder.toString();
                    continue block9;
                }
                case 6: {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("SA");
                    string = stringBuilder.toString();
                    continue block9;
                }
                case 5: {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("FR");
                    string = stringBuilder.toString();
                    continue block9;
                }
                case 4: {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("TH");
                    string = stringBuilder.toString();
                    continue block9;
                }
                case 3: {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("WE");
                    string = stringBuilder.toString();
                    continue block9;
                }
                case 2: {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("TU");
                    string = stringBuilder.toString();
                    continue block9;
                }
                case 1: {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append("MO");
                    string = stringBuilder.toString();
                }
            }
        }
        return string;
    }

    static String a(v0 v02) {
        f1 f12 = v02.g();
        String string = c0.h(f12, "adc_alt_id");
        if (string.isEmpty()) {
            string = z0.a();
            c0.a(f12, "adc_alt_id", string);
            v02.a(f12);
        }
        return string;
    }

    private static void a(Vibrator vibrator, long l2) {
        vibrator.vibrate(VibrationEffect.createOneShot((long)l2, (int)-1));
    }

    /*
     * Exception decompiling
     */
    static boolean a(Context var0, long var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23 : ICONST_0 : trying to set 1 previously set to 0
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

    static boolean a(Intent intent) {
        return z0.a(intent, false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static boolean a(Intent intent, boolean bl) {
        try {
            AdColonyInterstitial adColonyInterstitial;
            Context context = com.adcolony.sdk.a.a();
            if (context == null) {
                return false;
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            if ((adColonyInterstitial = com.adcolony.sdk.a.b().j()) != null && adColonyInterstitial.i()) {
                adColonyInterstitial.e().f();
            }
            if (bl) {
                z0.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, Intent.createChooser((Intent)intent, (CharSequence)"Handle this via..."));
                return true;
            }
            z0.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            return true;
        }
        catch (Exception exception) {
            new e0.a().a(exception.toString()).a(e0.g);
            return false;
        }
    }

    static boolean a(b b2) {
        if (b2 == null) {
            return false;
        }
        Handler handler = z0.e();
        if (handler != null) {
            handler.removeCallbacks((Runnable)b2);
            if (!b2.a()) {
                if (handler.getLooper() == Looper.myLooper()) {
                    b2.run();
                } else {
                    handler.post((Runnable)b2);
                }
            }
            return true;
        }
        return false;
    }

    static boolean a(Runnable runnable) {
        return z0.a(a, runnable);
    }

    static boolean a(Runnable runnable, long l2) {
        if (runnable == null) {
            return false;
        }
        if (l2 <= 0L) {
            return z0.b(runnable);
        }
        Handler handler = z0.e();
        if (handler != null) {
            return handler.postDelayed(runnable, l2);
        }
        return false;
    }

    static boolean a(final String string, final int n2) {
        Context context = com.adcolony.sdk.a.a();
        if (context != null) {
            z0.b(new Runnable(){

                public void run() {
                    Toast.makeText((Context)Context.this, (CharSequence)string, (int)n2).show();
                }
            });
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    static boolean a(String var0, File var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl77 : ALOAD : trying to set 1 previously set to 0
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

    static boolean a(ExecutorService executorService, Runnable runnable) {
        try {
            executorService.execute(runnable);
            return true;
        }
        catch (RejectedExecutionException rejectedExecutionException) {
            return false;
        }
    }

    static int b(Context context) {
        if (context == null) {
            return 0;
        }
        int n2 = context.getResources().getConfiguration().orientation == 1 ? context.getResources().getIdentifier("navigation_bar_height", "dimen", "android") : context.getResources().getIdentifier("navigation_bar_height_landscape", "dimen", "android");
        if (n2 > 0) {
            return context.getResources().getDimensionPixelSize(n2);
        }
        return 0;
    }

    static int b(View view) {
        if (view == null) {
            return 0;
        }
        int[] arrn = new int[]{0, 0};
        view.getLocationOnScreen(arrn);
        return (int)((float)arrn[1] / com.adcolony.sdk.a.b().n().s());
    }

    /*
     * Exception decompiling
     */
    static int b(v0 var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl62.1 : ICONST_0 : trying to set 1 previously set to 0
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

    static f1 b(f1 f12) {
        f12.r("launch_metadata");
        return f12;
    }

    static String b() {
        CharSequence charSequence;
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return "";
        }
        Application application = context instanceof Application ? (Application)context : ((Activity)context).getApplication();
        PackageManager packageManager = application.getPackageManager();
        try {
            charSequence = packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0));
        }
        catch (Exception exception) {
            new e0.a().a("Failed to retrieve application label.").a(e0.i);
            return "";
        }
        return charSequence.toString();
    }

    static String b(Context context, String string) {
        return z0.b(z0.c(context), string);
    }

    static String b(SharedPreferences sharedPreferences, String string) {
        try {
            String string2 = sharedPreferences.getString(string, null);
            return string2;
        }
        catch (ClassCastException classCastException) {
            e0.a a2 = new e0.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Key ");
            stringBuilder.append(string);
            stringBuilder.append(" in SharedPreferences ");
            a2.a(stringBuilder.toString()).a("does not have a String value.").a(e0.g);
            return null;
        }
    }

    static String b(e1 e12) throws JSONException {
        String string = "";
        for (int i2 = 0; i2 < e12.b(); ++i2) {
            if (i2 > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append(",");
                string = stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(e12.b(i2));
            string = stringBuilder.toString();
        }
        return string;
    }

    static String b(String string) {
        try {
            String string2 = d1.a(string);
            return string2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    private static void b(Vibrator vibrator, long l2) {
        if (Build.VERSION.SDK_INT >= 26) {
            z0.a(vibrator, l2);
            return;
        }
        vibrator.vibrate(l2);
    }

    static boolean b(AudioManager audioManager) {
        if (audioManager == null) {
            new e0.a().a("isAudioEnabled() called with a null AudioManager").a(e0.i);
            return false;
        }
        try {
            int n2 = audioManager.getStreamVolume(3);
            boolean bl = false;
            if (n2 > 0) {
                bl = true;
            }
            return bl;
        }
        catch (Exception exception) {
            new e0.a().a("Exception occurred when accessing AudioManager.getStreamVolume: ").a(exception.toString()).a(e0.i);
            return false;
        }
    }

    static boolean b(Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        Handler handler = z0.e();
        if (handler != null) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
                return true;
            }
            return handler.post(runnable);
        }
        return false;
    }

    static SharedPreferences c(Context context) {
        try {
            Class.forName((String)"androidx.preference.PreferenceManager");
            SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)context);
            return sharedPreferences;
        }
        catch (ClassNotFoundException classNotFoundException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(context.getPackageName());
            stringBuilder.append("_preferences");
            return context.getSharedPreferences(stringBuilder.toString(), 0);
        }
    }

    static f1 c(f1 f12) {
        f12.a(new String[]{"ads_to_restore"});
        return f12;
    }

    static String c() {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return "1.0";
        }
        try {
            String string = context.getPackageManager().getPackageInfo((String)context.getPackageName(), (int)0).versionName;
            return string;
        }
        catch (Exception exception) {
            new e0.a().a("Failed to retrieve package info.").a(e0.i);
            return "1.0";
        }
    }

    static boolean c(Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        Handler handler = z0.e();
        if (handler != null) {
            handler.removeCallbacks(runnable);
            return true;
        }
        return false;
    }

    static boolean c(String string) {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return false;
        }
        try {
            Application application = context instanceof Application ? (Application)context : ((Activity)context).getApplication();
            application.getPackageManager().getApplicationInfo(string, 0);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    @Deprecated
    static int d() {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return 0;
        }
        try {
            int n2 = context.getPackageManager().getPackageInfo((String)context.getPackageName(), (int)0).versionCode;
            return n2;
        }
        catch (Exception exception) {
            new e0.a().a("Failed to retrieve package info.").a(e0.i);
            return 0;
        }
    }

    static int d(String string) {
        string.hashCode();
        if (!string.equals((Object)"portrait")) {
            if (!string.equals((Object)"landscape")) {
                return -1;
            }
            return 1;
        }
        return 0;
    }

    static String d(Context context) {
        try {
            String string = context.getPackageName();
            return string;
        }
        catch (Exception exception) {
            return "unknown";
        }
    }

    private static Handler e() {
        Looper looper = Looper.getMainLooper();
        if (looper == null) {
            return null;
        }
        if (b == null) {
            b = new Handler(looper);
        }
        return b;
    }

    /*
     * Exception decompiling
     */
    static e1 e(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl34.1 : ALOAD_1 : trying to set 1 previously set to 0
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

    static boolean e(String string) {
        if (string != null && string.length() <= 128) {
            return true;
        }
        new e0.a().a("String must be non-null and the max length is 128 characters.").a(e0.f);
        return false;
    }

    static int f(Context context) {
        if (context == null) {
            return 0;
        }
        int n2 = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (n2 > 0) {
            return context.getResources().getDimensionPixelSize(n2);
        }
        return 0;
    }

    static int f(String string) {
        long l2;
        try {
            l2 = Long.parseLong((String)string, (int)16);
        }
        catch (NumberFormatException numberFormatException) {
            new e0.a().a("Unable to parse '").a(string).a("' as a color.").a(e0.g);
            return -16777216;
        }
        return (int)l2;
    }

    static String f() {
        Context context = com.adcolony.sdk.a.a();
        if (context instanceof Activity && context.getResources().getConfiguration().orientation == 1) {
            return "portrait";
        }
        return "landscape";
    }

    static Date g(String string) {
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mmZ", locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", locale);
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("yyyy-MM-dd", locale);
        try {
            Date date = simpleDateFormat.parse(string);
            return date;
        }
        catch (Exception exception) {
            try {
                Date date = simpleDateFormat2.parse(string);
                return date;
            }
            catch (Exception exception2) {
                try {
                    Date date = simpleDateFormat3.parse(string);
                    return date;
                }
                catch (Exception exception3) {
                    return null;
                }
            }
        }
    }

    static boolean g() {
        Context context = com.adcolony.sdk.a.a();
        return context != null && Build.VERSION.SDK_INT >= 24 && context instanceof Activity && ((Activity)context).isInMultiWindowMode();
    }

    static ExecutorService h() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingQueue());
        return threadPoolExecutor;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.jirbo.adcolony");
        context.startActivity(intent);
    }

    static interface b
    extends Runnable {
        public boolean a();
    }

    static class c {
        private long a;
        private long b = System.currentTimeMillis();

        c(long l2) {
            this.a(l2);
        }

        void a(long l2) {
            this.a = l2;
            this.b = System.currentTimeMillis() + this.a;
        }

        boolean a() {
            return this.d() == 0L;
        }

        long b() {
            return this.a;
        }

        long c() {
            return this.b - this.a;
        }

        long d() {
            long l2 = this.b - System.currentTimeMillis();
            if (l2 <= 0L) {
                return 0L;
            }
            return l2;
        }

        public String toString() {
            double d2 = this.d();
            Double.isNaN((double)d2);
            return String.valueOf((double)(d2 / 1000.0));
        }
    }

}

