/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.ActivityManager
 *  android.app.ActivityManager$MemoryInfo
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Looper
 *  android.provider.Settings
 *  android.provider.Settings$Secure
 *  android.provider.Settings$System
 *  android.telephony.TelephonyManager
 *  android.text.TextUtils
 *  android.text.format.Formatter
 *  android.util.DisplayMetrics
 *  android.view.Display
 *  android.view.WindowManager
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.same.a
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ac
 *  com.mbridge.msdk.foundation.tools.ac$a
 *  com.mbridge.msdk.foundation.tools.ai
 *  java.io.BufferedReader
 *  java.io.FileReader
 *  java.io.IOException
 *  java.io.Reader
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.HashMap
 *  java.util.Locale
 *  java.util.TimeZone
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.tools;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.v;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONObject;

public final class w
extends g {
    private static int a = -1;
    private static int b = -1;
    private static volatile int c = -1;
    private static String d = "";
    private static String e = "";
    private static String f = "";
    private static String g = "";
    private static int h = 0;
    private static String i = "";
    private static String j = "";
    private static int k = -1;
    private static String l = "";
    private static int m = 0;
    private static String n = "";
    private static String o;
    private static int p = 0;
    private static int q = -1;
    private static int r = -1;
    private static Object s;
    private static int t = 0;
    private static int u = 0;
    private static int v = -1;
    private static String w = "";
    private static String x = "";
    private static String y = "";
    private static int z;

    static /* synthetic */ String A() {
        return d;
    }

    private static void B() {
        String string = Build.VERSION.RELEASE;
        String string2 = w.i();
        String string3 = Build.DISPLAY;
        if (!TextUtils.isEmpty((CharSequence)string) && !TextUtils.isEmpty((CharSequence)string2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Mozilla/5.0 (Linux; Android ");
            stringBuilder.append(string);
            stringBuilder.append("; ");
            stringBuilder.append(string2);
            stringBuilder.append(" Build/");
            if (TextUtils.isEmpty((CharSequence)string3)) {
                string3 = "";
            }
            stringBuilder.append(string3);
            stringBuilder.append(") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19");
            d = stringBuilder.toString();
            return;
        }
        d = "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
    }

    private static long C() {
        Context context = b.d().g();
        if (context != null) {
            ActivityManager activityManager = (ActivityManager)context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            if (Build.VERSION.SDK_INT >= 16) {
                return memoryInfo.totalMem;
            }
        }
        return 0L;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static String D() {
        if (!TextUtils.isEmpty((CharSequence)w.n)) {
            return w.n;
        }
        var0 = new JSONObject();
        var1_1 = null;
        try {
            var11_2 = Class.forName((String)"com.huawei.system.BuildEx");
            var1_1 = var12_3 = (String)var11_2.getMethod("getOsBrand", new Class[0]).invoke((Object)var11_2, new Object[0]);
        }
        catch (Throwable var2_4) {
            aa.d((String)"SameDiTool", (String)var2_4.getMessage());
        }
        if (TextUtils.isEmpty(var1_1) || !var1_1.equals((Object)"harmony")) ** GOTO lbl32
        var0.put("osType", (Object)var1_1);
        try {
            var9_5 = Class.forName((String)"ohos.system.version.SystemVersion");
            var0.put("version", (Object)((String)var9_5.getMethod("getVersion", new Class[0]).invoke((Object)var9_5, new Object[0])));
            ** GOTO lbl21
        }
        catch (Throwable var5_6) {
            aa.d((String)"SameDiTool", (String)var5_6.getMessage());
lbl21: // 2 sources:
            try {
                var0.put("pure_state", Settings.Secure.getInt((ContentResolver)b.d().g().getContentResolver(), (String)"pure_mode_state", (int)-1));
                ** GOTO lbl27
            }
            catch (Throwable var6_7) {
                try {
                    aa.d((String)"SameDiTool", (String)var6_7.getMessage());
lbl27: // 2 sources:
                    var7_8 = var0.toString();
                    if (!TextUtils.isEmpty((CharSequence)var7_8)) {
                        var7_8 = u.a(var7_8);
                    }
                    w.n = var7_8;
                    return w.n;
lbl32: // 1 sources:
                    w.n = "android";
                    return w.n;
                }
                catch (Throwable var3_9) {
                    aa.d((String)"SameDiTool", (String)var3_9.getMessage());
                }
            }
        }
        return w.n;
    }

    public static String a(Context context, int n2) {
        block5 : {
            if (n2 != 0) {
                TelephonyManager telephonyManager;
                block6 : {
                    if (n2 == 9) {
                        return "";
                    }
                    if (!com.mbridge.msdk.foundation.same.a.c) break block5;
                    telephonyManager = (TelephonyManager)context.getSystemService("phone");
                    if (telephonyManager != null) break block6;
                    return "";
                }
                try {
                    String string = String.valueOf((int)telephonyManager.getNetworkType());
                    return string;
                }
                catch (Throwable throwable) {
                    aa.b((String)"SameDiTool", (String)throwable.getMessage(), (Throwable)throwable);
                }
            }
        }
        return "";
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String a(String string, Context context) {
        if (!TextUtils.isEmpty((CharSequence)l)) {
            return l;
        }
        if (TextUtils.isEmpty((CharSequence)string) || context == null) return l;
        try {
            l = context.getPackageManager().getInstallerPackageName(string);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PKGSource:");
            stringBuilder.append(l);
            aa.a((String)"SameDiTool", (String)stringBuilder.toString());
            return l;
        }
        catch (Exception exception) {
            aa.b((String)"SameDiTool", (String)exception.getMessage(), (Throwable)exception);
        }
        return l;
    }

    public static Object b(String string) {
        if (s == null) {
            s = af.e(string);
        }
        return s;
    }

    public static int c(int n2) {
        switch (n2) {
            default: {
                return 0;
            }
            case 20: {
                return 5;
            }
            case 13: 
            case 18: 
            case 19: {
                return 4;
            }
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
            case 1: 
            case 2: 
            case 4: 
            case 7: 
            case 11: 
            case 16: 
        }
        return 2;
    }

    public static int c(String string) {
        if (t == 0) {
            t = af.f(string);
        }
        return t;
    }

    public static void c(Context context) {
        try {
            g.b(context);
            w.n();
            w.o(context);
            w.j(context);
            w.i(context);
            w.h(context);
            w.i();
            w.k();
            w.g(context);
            w.m();
            com.mbridge.msdk.foundation.same.a.d = false;
            com.mbridge.msdk.foundation.same.a.c = af.a("android.permission.ACCESS_NETWORK_STATE", context);
            w.k(context);
            w.D();
            w.d();
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)"SameDiTool", (String)throwable.getMessage());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String d(Context context) {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
                w = "";
                return w;
            }
            if (!TextUtils.isEmpty((CharSequence)w)) return w;
            if (context == null) {
                w = "";
                return "";
            }
            String string = ((TelephonyManager)context.getSystemService("phone")).getSimOperator();
            if (!af.b(string)) return w;
            w = string.substring(0, Math.min((int)3, (int)string.length()));
            return w;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            w = "";
        }
        return w;
    }

    static /* synthetic */ String d(String string) {
        d = string;
        return string;
    }

    public static void d(int n2) {
        v = n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String e(Context context) {
        try {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
                x = "";
                return x;
            }
            if (!TextUtils.isEmpty((CharSequence)x)) return x;
            if (context == null) {
                x = "";
                return w;
            }
            String string = ((TelephonyManager)context.getSystemService("phone")).getSimOperator();
            if (!af.b(string)) return x;
            x = string.substring(Math.min((int)3, (int)string.length()));
            return x;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            x = "";
        }
        return x;
    }

    public static int f(Context context) {
        if (q == -1) {
            q = af.c(context, "com.tencent.mm") ? 1 : 0;
        }
        return q;
    }

    public static int g() {
        if (r == -1) {
            r = af.d() ? 1 : 0;
        }
        return r;
    }

    public static String g(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return "";
        }
        if (TextUtils.isEmpty((CharSequence)i)) {
            block9 : {
                Locale locale;
                block11 : {
                    block10 : {
                        if (context == null) {
                            return "en-US";
                        }
                        if (context.getResources() == null) break block9;
                        if (context.getResources().getConfiguration() != null) break block10;
                        return "en-US";
                    }
                    locale = context.getResources().getConfiguration().locale;
                    if (locale != null) break block11;
                    return "en-US";
                }
                try {
                    if (Build.VERSION.SDK_INT >= 21) {
                        i = locale.toLanguageTag();
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(locale.getLanguage());
                        stringBuilder.append("-");
                        stringBuilder.append(locale.getCountry());
                        i = stringBuilder.toString();
                    }
                    String string = i;
                    return string;
                }
                catch (Throwable throwable) {
                    aa.a((String)"SameDiTool", (String)throwable.getMessage());
                    i = "en-US";
                }
            }
            return "en-US";
        }
        return i;
    }

    public static int h() {
        if (u == 0) {
            u = af.e();
        }
        return u;
    }

    public static int h(Context context) {
        if (context != null) {
            if (context.getResources() == null) {
                return 1;
            }
            Configuration configuration = context.getResources().getConfiguration();
            if (configuration == null) {
                return 1;
            }
            if (configuration.orientation == 2) {
                return 2;
            }
        }
        return 1;
    }

    public static int i(Context context) {
        if (context == null) {
            return h;
        }
        int n2 = h;
        if (n2 == 0) {
            try {
                int n3;
                h = n3 = context.getPackageManager().getPackageInfo((String)context.getPackageName(), (int)0).versionCode;
                return n3;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return -1;
            }
        }
        return n2;
    }

    public static String i() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return "";
        }
        return Build.MODEL;
    }

    public static String j() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Build.MANUFACTURER);
        stringBuilder.append(" ");
        stringBuilder.append(Build.MODEL);
        return stringBuilder.toString();
    }

    public static String j(Context context) {
        if (context == null) {
            return g;
        }
        try {
            if (TextUtils.isEmpty((CharSequence)g)) {
                String string;
                g = string = context.getPackageManager().getPackageInfo((String)context.getPackageName(), (int)0).versionName;
                return string;
            }
            return g;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "";
        }
    }

    public static int k(Context context) {
        if (context == null) {
            return m;
        }
        if (m == 0) {
            try {
                m = context.getApplicationInfo().targetSdkVersion;
            }
            catch (Exception exception) {
                aa.d((String)"SameDiTool", (String)exception.getMessage());
            }
        }
        return m;
    }

    public static String k() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return "";
        }
        return Build.BRAND;
    }

    public static int l(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return 0;
        }
        if (context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap hashMap = w.n(context);
            if (hashMap.get((Object)"width") == null) {
                return displayMetrics.widthPixels;
            }
            int n2 = (Integer)hashMap.get((Object)"width");
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    public static String l() {
        if (TextUtils.isEmpty((CharSequence)d)) {
            w.q(b.d().g());
        }
        return d;
    }

    public static int m(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return 0;
        }
        if (context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap hashMap = w.n(context);
            if (hashMap.get((Object)"height") == null) {
                return displayMetrics.heightPixels;
            }
            int n2 = (Integer)hashMap.get((Object)"height");
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    public static String m() {
        block4 : {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_other")) break block4;
            return "";
        }
        try {
            if (TextUtils.isEmpty((CharSequence)j)) {
                new Thread(new Runnable(){

                    public final void run() {
                        try {
                            j = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
                            return;
                        }
                        catch (Throwable throwable) {
                            throwable.printStackTrace();
                            return;
                        }
                    }
                }).start();
                String string = j;
                return string;
            }
        }
        catch (Throwable throwable) {
            aa.b((String)"SameDiTool", (String)throwable.getMessage(), (Throwable)throwable);
        }
        return j;
    }

    public static String n() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return "";
        }
        if (TextUtils.isEmpty((CharSequence)e)) {
            int n2 = w.o();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n2);
            stringBuilder.append("");
            e = stringBuilder.toString();
        }
        return e;
    }

    public static HashMap n(Context context) {
        HashMap hashMap = new HashMap();
        if (context == null) {
            return hashMap;
        }
        try {
            Display display = ((WindowManager)context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (Build.VERSION.SDK_INT >= 17) {
                display.getRealMetrics(displayMetrics);
            } else {
                display.getMetrics(displayMetrics);
            }
            hashMap.put((Object)"height", (Object)displayMetrics.heightPixels);
            hashMap.put((Object)"width", (Object)displayMetrics.widthPixels);
            return hashMap;
        }
        catch (Exception exception) {
            aa.b((String)"SameDiTool", (String)exception.getMessage(), (Throwable)exception);
            return hashMap;
        }
    }

    public static int o() {
        try {
            int n2 = Build.VERSION.SDK_INT;
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    public static String o(Context context) {
        if (context == null) {
            return f;
        }
        try {
            if (TextUtils.isEmpty((CharSequence)f)) {
                String string;
                f = string = context.getPackageManager().getPackageInfo((String)context.getPackageName(), (int)0).packageName;
                return string;
            }
            return f;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "";
        }
    }

    public static int p() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return -1;
        }
        return Build.VERSION.SDK_INT;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void p(final Context context) {
        boolean bl;
        if (context == null) {
            return;
        }
        try {
            bl = Looper.myLooper() == Looper.getMainLooper();
        }
        catch (Exception exception) {
            aa.b((String)"SameDiTool", (String)"", (Throwable)exception);
            return;
        }
        if (bl) {
            w.a(context);
            return;
        }
        new Handler(context.getMainLooper()).post(new Runnable(){

            public final void run() {
                g.a(context);
            }
        });
    }

    public static String q() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return "";
        }
        return Build.MANUFACTURER;
    }

    /*
     * Exception decompiling
     */
    public static String q(Context var0) {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static int r(Context var0) {
        var2_1 = b.d().g();
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return w.c;
        }
        if (var2_1 == null) {
            return w.c;
        }
        var3_2 = w.c;
        if (var3_2 == -1) ** GOTO lbl22
        {
            catch (Exception var1_5) {
                aa.b((String)"SameDiTool", (String)var1_5.getMessage(), (Throwable)var1_5);
                w.c = 0;
                return w.c;
            }
        }
        try {
            var4_3 = new Runnable(){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public final void run() {
                    try {
                        ConnectivityManager connectivityManager = (ConnectivityManager)var2_1.getSystemService("connectivity");
                        if (connectivityManager == null) {
                            return;
                        }
                        if (!com.mbridge.msdk.foundation.same.a.c) return;
                        NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
                        if (networkInfo == null) {
                            c = 0;
                            return;
                        }
                        if (networkInfo.getType() == 1) {
                            c = 9;
                            return;
                        }
                        TelephonyManager telephonyManager = (TelephonyManager)var2_1.getSystemService("phone");
                        if (telephonyManager == null) {
                            c = 0;
                            return;
                        }
                        c = w.c(telephonyManager.getNetworkType());
                        return;
                    }
                    catch (Exception exception) {
                        aa.b((String)"SameDiTool", (String)exception.getMessage(), (Throwable)exception);
                        c = 0;
                    }
                }
            };
            if (com.mbridge.msdk.foundation.same.f.b.c().getActiveCount() >= 1) return w.c;
            com.mbridge.msdk.foundation.same.f.b.c().execute(var4_3);
            return w.c;
        }
        catch (Throwable var5_4) {
            aa.d((String)"SameDiTool", (String)var5_4.getMessage());
            return w.c;
lbl22: // 1 sources:
            w.c = 0;
            return w.c;
        }
    }

    /*
     * Exception decompiling
     */
    public static String r() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl100.1 : ALOAD : trying to set 1 previously set to 0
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static String s() {
        block8 : {
            var0 = "";
            var3_1 = b.d().g();
            var4_2 = v.a();
            var6_3 = w.C();
            var8_4 = w.w(var3_1);
            var9_5 = new StringBuilder();
            var9_5.append("app_tki_");
            var9_5.append(var4_2);
            var9_5.append("_");
            var9_5.append(var6_3);
            var9_5.append("_");
            var9_5.append(var8_4);
            var16_6 = var9_5.toString();
            var2_7 = (String)ai.b((Context)var3_1, (String)var16_6, (Object)var0);
            if (TextUtils.isEmpty((CharSequence)var2_7) == false) return var2_7;
            var17_8 = new JSONObject();
            try {
                var17_8.put("1", (Object)var8_4);
                var17_8.put("2", (Object)String.valueOf((long)var6_3));
                var17_8.put("3", (Object)String.valueOf((long)var4_2));
                var17_8.put("4", (Object)var0);
                var17_8.put("5", (Object)var0);
                ** GOTO lbl29
            }
            catch (Exception var18_9) {
                var18_9.printStackTrace();
lbl29: // 2 sources:
                var0 = a.a(var17_8.toString());
                ai.a((Context)var3_1, (String)var16_6, (Object)var0);
                return var0;
                catch (Exception var1_10) {
                    var0 = var2_7;
                }
            }
            break block8;
            catch (Exception var1_11) {
                // empty catch block
            }
        }
        var1_12.printStackTrace();
        return var0;
    }

    public static boolean s(Context context) {
        return (15 & context.getResources().getConfiguration().screenLayout) >= 3;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static int t() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return 0;
        }
        var1 = b.d().g();
        var2_1 = 0L;
        var4_2 = (Long)ai.b((Context)var1, (String)"FreeRamSize", (Object)var2_1);
        var6_3 = System.currentTimeMillis();
        if (var6_3 - var4_2 > 1800000L) ** GOTO lbl11
        try {
            if (w.b != -1) return w.b;
lbl11: // 2 sources:
            if ((var8_4 = b.d().g()) != null) {
                var9_5 = (ActivityManager)var8_4.getSystemService("activity");
                var10_6 = new ActivityManager.MemoryInfo();
                var9_5.getMemoryInfo(var10_6);
                var2_1 = var10_6.availMem;
            }
            w.b = Long.valueOf((long)(var2_1 / 1000L / 1000L)).intValue();
            ai.a((Context)var1, (String)"FreeRamSize", (Object)var6_3);
            return w.b;
        }
        catch (Throwable var0_7) {
            aa.b((String)"SameDiTool", (String)var0_7.getMessage(), (Throwable)var0_7);
        }
        return w.b;
    }

    public static String t(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return "";
        }
        if (context == null) {
            return "";
        }
        try {
            String string = Settings.System.getString((ContentResolver)context.getContentResolver(), (String)"time_12_24");
            return string;
        }
        catch (Throwable throwable) {
            aa.b((String)"SameDiTool", (String)throwable.getMessage(), (Throwable)throwable);
            return "";
        }
        catch (Exception exception) {
            aa.b((String)"SameDiTool", (String)exception.getMessage(), (Throwable)exception);
            return "";
        }
    }

    public static String u() {
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data");
        return "";
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static String u(Context context) {
        FileReader fileReader;
        block34 : {
            void var4_14;
            BufferedReader bufferedReader;
            block32 : {
                block33 : {
                    block31 : {
                        String string;
                        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
                            return "";
                        }
                        if (context == null) {
                            return "";
                        }
                        if (!TextUtils.isEmpty((CharSequence)o)) {
                            return o;
                        }
                        bufferedReader = null;
                        fileReader = new FileReader("/proc/meminfo");
                        BufferedReader bufferedReader2 = new BufferedReader((Reader)fileReader, 8192);
                        o = string = Formatter.formatFileSize((Context)context, (long)(1024L * Long.valueOf((String)bufferedReader2.readLine().split("\\s+")[1])));
                        try {
                            bufferedReader2.close();
                        }
                        catch (IOException iOException) {
                            aa.b((String)"SameDiTool", (String)iOException.getMessage(), (Throwable)iOException);
                        }
                        try {
                            fileReader.close();
                            return string;
                        }
                        catch (IOException iOException) {
                            aa.b((String)"SameDiTool", (String)iOException.getMessage(), (Throwable)iOException);
                            return string;
                        }
                        catch (Throwable throwable) {
                            bufferedReader = bufferedReader2;
                            break block31;
                        }
                        catch (IOException iOException) {
                            bufferedReader = bufferedReader2;
                            break block32;
                        }
                        catch (Throwable throwable) {
                            bufferedReader = null;
                            break block31;
                        }
                        catch (IOException iOException) {
                            bufferedReader = null;
                            break block32;
                        }
                        catch (Throwable throwable) {
                            fileReader = null;
                        }
                    }
                    try {
                        void var10_10;
                        aa.b((String)"SameDiTool", (String)var10_10.getMessage(), (Throwable)var10_10);
                        if (bufferedReader == null) break block33;
                    }
                    catch (Throwable throwable) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            }
                            catch (IOException iOException) {
                                aa.b((String)"SameDiTool", (String)iOException.getMessage(), (Throwable)iOException);
                            }
                        }
                        if (fileReader == null) throw throwable;
                        try {
                            fileReader.close();
                            throw throwable;
                        }
                        catch (IOException iOException) {
                            aa.b((String)"SameDiTool", (String)iOException.getMessage(), (Throwable)iOException);
                        }
                        throw throwable;
                    }
                    try {
                        bufferedReader.close();
                    }
                    catch (IOException iOException) {
                        aa.b((String)"SameDiTool", (String)iOException.getMessage(), (Throwable)iOException);
                    }
                }
                if (fileReader == null) return "";
                fileReader.close();
                return "";
                catch (IOException iOException) {
                    fileReader = null;
                }
            }
            aa.b((String)"SameDiTool", (String)var4_14.getMessage(), (Throwable)var4_14);
            if (bufferedReader == null) break block34;
            try {
                bufferedReader.close();
            }
            catch (IOException iOException) {
                aa.b((String)"SameDiTool", (String)iOException.getMessage(), (Throwable)iOException);
            }
        }
        if (fileReader == null) return "";
        try {
            fileReader.close();
            return "";
        }
        catch (IOException iOException) {
            aa.b((String)"SameDiTool", (String)iOException.getMessage(), (Throwable)iOException);
        }
        return "";
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static int v() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
            return 0;
        }
        if (w.a >= 1) return w.a;
        var1 = b.d().g();
        var2_1 = (Long)ai.b((Context)var1, (String)"TotalRamSize", (Object)0L);
        var4_2 = System.currentTimeMillis();
        if (var4_2 - var2_1 > 1800000L) ** GOTO lbl11
        try {
            if (w.a != -1) return w.a;
lbl11: // 2 sources:
            w.a = Long.valueOf((long)(w.C() / 1000L / 1000L)).intValue();
            ai.a((Context)var1, (String)"TotalRamSize", (Object)var4_2);
            return w.a;
        }
        catch (Throwable var0_3) {
            aa.b((String)"SameDiTool", (String)var0_3.getMessage(), (Throwable)var0_3);
        }
        return w.a;
    }

    static /* synthetic */ void v(Context context) {
        w.y(context);
    }

    public static int w() {
        return k;
    }

    private static String w(Context context) {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_general_data")) {
                if (TextUtils.isEmpty((CharSequence)y)) {
                    y = ((TelephonyManager)context.getSystemService("phone")).getSimOperatorName();
                }
            } else {
                y = "";
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            y = "";
        }
        return y;
    }

    public static int x() {
        return v;
    }

    private static void x(final Context context) {
        try {
            new Thread(new Runnable(){

                /*
                 * Exception decompiling
                 */
                public final void run() {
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
            }).start();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public static int y() {
        block3 : {
            try {
                if (ac.a.a().a("v_a_d_p", false)) {
                    z = af.h() ? 1 : (af.i() ? 2 : 0);
                    break block3;
                }
                return 0;
            }
            catch (Exception exception) {
                z = 0;
                aa.d((String)"SameDiTool", (String)exception.getMessage());
            }
        }
        return z;
    }

    private static void y(Context context) {
        try {
            ai.a((Context)context, (String)"mbridge_ua", (Object)d);
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"SameDiTool", (String)throwable.getMessage(), (Throwable)throwable);
            return;
        }
    }

    public static void z() {
        block5 : {
            try {
                Object object = ai.b((Context)b.d().g(), (String)"ga_id", (Object)"");
                Object object2 = ai.b((Context)b.d().g(), (String)"ga_id_limit", (Object)0);
                if (object instanceof String) {
                    String string = (String)object;
                    if (!TextUtils.isEmpty((CharSequence)string)) {
                        w.a(string);
                    }
                    if (object2 instanceof Integer) {
                        w.a((Integer)object2);
                        return;
                    }
                }
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) break block5;
                aa.d((String)"SameDiTool", (String)exception.getMessage());
            }
        }
    }

}

