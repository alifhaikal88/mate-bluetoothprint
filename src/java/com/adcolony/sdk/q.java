/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.ActivityManager
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Rect
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.provider.Settings
 *  android.provider.Settings$Secure
 *  android.security.NetworkSecurityPolicy
 *  android.telephony.TelephonyManager
 *  android.util.DisplayMetrics
 *  android.util.Log
 *  com.adcolony.sdk.AdColonyAppOptions
 *  com.adcolony.sdk.a
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.e1
 *  com.adcolony.sdk.f
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.j0
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.m0
 *  com.adcolony.sdk.q0
 *  com.adcolony.sdk.v0
 *  com.adcolony.sdk.y
 *  com.adcolony.sdk.z0
 *  com.google.android.gms.appset.AppSetIdInfo
 *  com.google.android.gms.tasks.OnCompleteListener
 *  com.google.android.gms.tasks.Task
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Date
 *  java.util.List
 *  java.util.Locale
 *  java.util.TimeZone
 *  java.util.concurrent.Callable
 */
package com.adcolony.sdk;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.provider.Settings;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAppOptions;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.m0;
import com.adcolony.sdk.q0;
import com.adcolony.sdk.v0;
import com.adcolony.sdk.y;
import com.adcolony.sdk.z0;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Callable;

class q {
    private final f a = new f();
    private final f b = new f();
    private String c = "";
    private boolean d;
    private String e = "";
    private f1 f = c0.b();
    private String g = "";

    q() {
    }

    boolean A() {
        return this.d;
    }

    String B() {
        return "";
    }

    String C() {
        return Build.MANUFACTURER;
    }

    int D() {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return 0;
        }
        ActivityManager activityManager = (ActivityManager)context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        return activityManager.getMemoryClass();
    }

    long E() {
        Runtime runtime = Runtime.getRuntime();
        return (runtime.totalMemory() - runtime.freeMemory()) / (long)1048576;
    }

    String F() {
        return Build.MODEL;
    }

    int G() {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return 2;
        }
        int n = context.getResources().getConfiguration().orientation;
        if (n != 1) {
            if (n != 2) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    String H() {
        return Build.VERSION.RELEASE;
    }

    String I() {
        return "4.8.0";
    }

    String J() {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return "";
        }
        TelephonyManager telephonyManager = (TelephonyManager)context.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        return telephonyManager.getSimCountryIso();
    }

    int K() {
        return TimeZone.getDefault().getOffset(15L) / 60000;
    }

    String L() {
        return TimeZone.getDefault().getID();
    }

    void M() {
        this.a(false);
        this.b(false);
        com.adcolony.sdk.a.a((String)"Device.get_info", (j0)new j0(this){

            public void a(final h0 h02) {
                if (!z0.a((Runnable)new Runnable(this){

                    public void run() {
                        z0.b((Runnable)new Runnable(com.adcolony.sdk.a.b().n().c(2000L)){
                            final /* synthetic */ f1 a;
                            {
                                this.a = f12;
                            }

                            public void run() {
                                h02.a(this.a).c();
                            }
                        });
                    }

                })) {
                    new e0.a().a("Error retrieving device info, disabling AdColony.").a(e0.i);
                    AdColony.disable();
                }
            }

        });
    }

    boolean N() {
        return this.a.a();
    }

    boolean O() {
        return this.b.a();
    }

    boolean P() {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return false;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f2 = (float)displayMetrics.widthPixels / displayMetrics.xdpi;
        float f3 = (float)displayMetrics.heightPixels / displayMetrics.ydpi;
        double d2 = Math.sqrt((double)(f2 * f2 + f3 * f3)) DCMPL 6.0;
        boolean bl = false;
        if (d2 >= 0) {
            bl = true;
        }
        return bl;
    }

    String a() {
        return System.getProperty((String)"os.arch").toLowerCase(Locale.ENGLISH);
    }

    Callable<f1> a(final long l2) {
        return new Callable<f1>(){

            public f1 b() {
                if (!q.this.N() && l2 > 0L) {
                    q.this.a.a(l2);
                }
                return q.this.b();
            }
        };
    }

    void a(Context context) {
        this.a(context, null);
    }

    void a(final Context context, final y<String> y2) {
        if (context == null) {
            if (y2 != null) {
                y2.a(new Throwable("Context cannot be null."));
            }
        } else {
            if (this.f().isEmpty()) {
                this.a(false);
            }
            if (z0.a((Runnable)new Runnable(){

                /*
                 * Exception decompiling
                 */
                public void run() {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl54 : ALOAD_1 : trying to set 1 previously set to 0
                    // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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
            })) {
                return;
            }
            new e0.a().a("Executing Query Advertising ID failed.").a(e0.i);
            if (y2 != null) {
                y2.a(new Throwable("Query Advertising ID failed on execute."));
            }
        }
        this.a(true);
    }

    void a(f1 f12) {
        this.f = f12;
    }

    void a(String string) {
        this.c = string;
    }

    void a(boolean bl) {
        this.a.a(bl);
    }

    f1 b() {
        f1 f12 = c0.b();
        String string = this.f();
        c0.a((f1)f12, (String)"advertiser_id", (String)string);
        c0.b((f1)f12, (String)"limit_tracking", (boolean)this.A());
        if (string == null || string.isEmpty()) {
            c0.a((f1)f12, (String)"android_id_sha1", (String)z0.b((String)this.i()));
        }
        return f12;
    }

    Callable<f1> b(final long l2) {
        return new Callable<f1>(){

            public f1 b() {
                if (!q.this.O() && l2 > 0L) {
                    q.this.b.a(l2);
                }
                return q.this.c();
            }
        };
    }

    void b(Context context) {
        this.b(context, null);
    }

    /*
     * Exception decompiling
     */
    void b(Context var1, y<String> var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl57 : NEW : trying to set 1 previously set to 0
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

    public void b(String string) {
        this.e = string;
    }

    void b(boolean bl) {
        this.b.a(bl);
    }

    f1 c() {
        f1 f12 = c0.b();
        c0.a((f1)f12, (String)"app_set_id", (String)this.k());
        return f12;
    }

    f1 c(long l2) {
        if (l2 <= 0L) {
            f1[] arrf1 = new f1[]{this.d(), this.b(), this.c()};
            return c0.a((f1[])arrf1);
        }
        ArrayList arrayList = new ArrayList((Collection)Collections.singletonList((Object)this.d()));
        q0 q02 = new q0();
        if (this.N()) {
            arrayList.add((Object)this.b());
        } else {
            q02.a(this.a(l2));
        }
        if (this.O()) {
            arrayList.add((Object)this.c());
        } else {
            q02.a(this.b(l2));
        }
        if (!q02.b()) {
            arrayList.addAll((Collection)q02.a());
        }
        return c0.a((f1[])((f1[])arrayList.toArray((Object[])new f1[0])));
    }

    void c(String string) {
        this.g = string;
    }

    void c(boolean bl) {
        this.d = bl;
    }

    f1 d() {
        f1 f12 = c0.b();
        k k2 = com.adcolony.sdk.a.b();
        c0.a((f1)f12, (String)"carrier_name", (String)this.m());
        c0.a((f1)f12, (String)"data_path", (String)k2.z().b());
        c0.b((f1)f12, (String)"device_api", (int)this.j());
        Rect rect = this.w();
        c0.b((f1)f12, (String)"screen_width", (int)rect.width());
        c0.b((f1)f12, (String)"screen_height", (int)rect.height());
        c0.b((f1)f12, (String)"display_dpi", (int)this.v());
        c0.a((f1)f12, (String)"device_type", (String)this.u());
        c0.a((f1)f12, (String)"locale_language_code", (String)this.y());
        c0.a((f1)f12, (String)"ln", (String)this.y());
        c0.a((f1)f12, (String)"locale_country_code", (String)this.p());
        c0.a((f1)f12, (String)"locale", (String)this.p());
        c0.a((f1)f12, (String)"mac_address", (String)this.B());
        c0.a((f1)f12, (String)"manufacturer", (String)this.C());
        c0.a((f1)f12, (String)"device_brand", (String)this.C());
        c0.a((f1)f12, (String)"media_path", (String)k2.z().c());
        c0.a((f1)f12, (String)"temp_storage_path", (String)k2.z().d());
        c0.b((f1)f12, (String)"memory_class", (int)this.D());
        c0.b((f1)f12, (String)"memory_used_mb", (long)this.E());
        c0.a((f1)f12, (String)"model", (String)this.F());
        c0.a((f1)f12, (String)"device_model", (String)this.F());
        c0.a((f1)f12, (String)"sdk_type", (String)"android_native");
        c0.a((f1)f12, (String)"sdk_version", (String)this.I());
        c0.a((f1)f12, (String)"network_type", (String)k2.s().e());
        c0.a((f1)f12, (String)"os_version", (String)this.H());
        c0.a((f1)f12, (String)"os_name", (String)"android");
        c0.a((f1)f12, (String)"platform", (String)"android");
        c0.a((f1)f12, (String)"arch", (String)this.a());
        c0.a((f1)f12, (String)"user_id", (String)c0.h((f1)k2.u().b(), (String)"user_id"));
        c0.a((f1)f12, (String)"app_id", (String)k2.u().a());
        c0.a((f1)f12, (String)"app_bundle_name", (String)z0.b());
        c0.a((f1)f12, (String)"app_bundle_version", (String)z0.c());
        c0.a((f1)f12, (String)"battery_level", (double)this.l());
        c0.a((f1)f12, (String)"cell_service_country_code", (String)this.J());
        c0.a((f1)f12, (String)"timezone_ietf", (String)this.L());
        c0.b((f1)f12, (String)"timezone_gmt_m", (int)this.K());
        c0.b((f1)f12, (String)"timezone_dst_m", (int)this.q());
        c0.a((f1)f12, (String)"launch_metadata", (f1)this.z());
        c0.a((f1)f12, (String)"controller_version", (String)k2.f());
        c0.b((f1)f12, (String)"current_orientation", (int)this.G());
        c0.b((f1)f12, (String)"cleartext_permitted", (boolean)this.n());
        c0.a((f1)f12, (String)"density", (double)this.s());
        c0.b((f1)f12, (String)"dark_mode", (boolean)this.r());
        c0.a((f1)f12, (String)"adc_alt_id", (String)this.e());
        e1 e12 = c0.a();
        if (z0.c((String)"com.android.vending")) {
            e12.b("google");
        }
        if (z0.c((String)"com.amazon.venezia")) {
            e12.b("amazon");
        }
        if (z0.c((String)"com.huawei.appmarket")) {
            e12.b("huawei");
        }
        if (z0.c((String)"com.sec.android.app.samsungapps")) {
            e12.b("samsung");
        }
        c0.a((f1)f12, (String)"available_stores", (e1)e12);
        return f12;
    }

    String e() {
        return z0.a((v0)com.adcolony.sdk.a.b().z());
    }

    String f() {
        return this.c;
    }

    String g() {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return null;
        }
        return Settings.Secure.getString((ContentResolver)context.getContentResolver(), (String)"advertising_id");
    }

    /*
     * Exception decompiling
     */
    boolean h() {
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

    String i() {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return "";
        }
        return Settings.Secure.getString((ContentResolver)context.getContentResolver(), (String)"android_id");
    }

    int j() {
        return Build.VERSION.SDK_INT;
    }

    public String k() {
        return this.e;
    }

    /*
     * Exception decompiling
     */
    double l() {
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

    String m() {
        Context context = com.adcolony.sdk.a.a();
        String string = "";
        if (context == null) {
            return string;
        }
        TelephonyManager telephonyManager = (TelephonyManager)context.getSystemService("phone");
        if (telephonyManager != null) {
            string = telephonyManager.getNetworkOperatorName();
        }
        if (string.length() == 0) {
            string = "unknown";
        }
        return string;
    }

    boolean n() {
        return Build.VERSION.SDK_INT < 23 || NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        {
        }
    }

    String o() {
        return this.g;
    }

    String p() {
        return Locale.getDefault().getCountry();
    }

    int q() {
        TimeZone timeZone = TimeZone.getDefault();
        if (!timeZone.inDaylightTime(new Date())) {
            return 0;
        }
        return timeZone.getDSTSavings() / 60000;
    }

    boolean r() {
        Context context = com.adcolony.sdk.a.a();
        boolean bl = false;
        if (context != null) {
            if (Build.VERSION.SDK_INT < 29) {
                return false;
            }
            int n = 48 & context.getResources().getConfiguration().uiMode;
            bl = false;
            if (n != 16) {
                if (n != 32) {
                    return false;
                }
                bl = true;
            }
        }
        return bl;
    }

    float s() {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return 0.0f;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    /*
     * Exception decompiling
     */
    f1 t() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26.1 : ICONST_2 : trying to set 0 previously set to 1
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

    String u() {
        if (this.P()) {
            return "tablet";
        }
        return "phone";
    }

    /*
     * Exception decompiling
     */
    int v() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33.1 : ICONST_0 : trying to set 1 previously set to 0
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

    /*
     * Exception decompiling
     */
    Rect w() {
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
    Rect x() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl210 : ALOAD : trying to set 1 previously set to 0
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

    String y() {
        return Locale.getDefault().getLanguage();
    }

    f1 z() {
        return this.f;
    }

}

