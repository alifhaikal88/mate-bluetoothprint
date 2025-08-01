/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.telephony.TelephonyManager
 *  android.text.TextUtils
 *  android.util.DisplayMetrics
 *  com.apm.insight.entity.d
 *  com.apm.insight.i
 *  com.apm.insight.l.d
 *  com.apm.insight.l.p
 *  com.apm.insight.l.q
 *  com.apm.insight.l.t
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.Locale
 *  java.util.Map
 *  java.util.TimeZone
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.entity;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.apm.insight.entity.d;
import com.apm.insight.i;
import com.apm.insight.l.p;
import com.apm.insight.l.q;
import com.apm.insight.l.t;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

public final class Header {
    private static final String[] a = new String[]{"version_code", "manifest_version_code", "aid", "update_version_code"};
    private static String d = null;
    private static int e = -1;
    private static int f = -1;
    private Context b;
    private JSONObject c = new JSONObject();

    public Header(Context context) {
        this.b = context;
    }

    public static Header a(Context context) {
        Header header = new Header(context);
        header.e(header.f());
        return header;
    }

    /*
     * Exception decompiling
     */
    public static Header a(Context var0, long var1) {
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

    public static Header a(Header header) {
        Header.addRuntimeHeader(header.f());
        return header;
    }

    public static boolean a() {
        if (e == -1) {
            e = Header.g().contains((CharSequence)"64") ? 1 : 0;
        }
        return e == 1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void addOtherHeader(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Header.h(jSONObject);
        Header.f(jSONObject);
        Header.g(jSONObject);
        try {
            jSONObject.put("os", (Object)"Android");
            jSONObject.put("device_id", (Object)i.c().a());
            jSONObject.put("os_version", (Object)Header.h());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            String string = Build.MODEL;
            String string2 = Build.BRAND;
            if (string == null) {
                string = string2;
            } else if (string2 != null && !string.contains((CharSequence)string2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(' ');
                stringBuilder.append(string);
                string = stringBuilder.toString();
            }
            jSONObject.put("device_model", (Object)string);
            jSONObject.put("device_brand", (Object)Build.BRAND);
            jSONObject.put("device_manufacturer", (Object)Build.MANUFACTURER);
            jSONObject.put("cpu_abi", (Object)Header.g());
            Context context = i.g();
            String string3 = context.getPackageName();
            jSONObject.put("package", (Object)string3);
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(string3, 0);
            if (packageInfo.applicationInfo != null) {
                int n2 = packageInfo.applicationInfo.labelRes;
                String string4 = n2 > 0 ? context.getString(n2) : context.getPackageManager().getApplicationLabel(packageInfo.applicationInfo);
                jSONObject.put("display_name", (Object)string4);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        d.a((JSONObject)jSONObject);
    }

    public static void addRuntimeHeader(JSONObject jSONObject) {
        Header.i(jSONObject);
        Header.j(jSONObject);
    }

    public static Header b(Context context) {
        Header header = Header.a(context);
        Header.a(header);
        Header.b(header);
        header.c();
        header.d();
        header.e();
        return header;
    }

    public static void b(Header header) {
        if (header == null) {
            return;
        }
        Header.addOtherHeader(header.f());
    }

    public static boolean b() {
        if (f == -1) {
            f = Header.g().contains((CharSequence)"86") ? 1 : 0;
        }
        return f == 1;
    }

    public static boolean b(JSONObject jSONObject) {
        int n2 = jSONObject.optInt("unauthentic_version", 0);
        boolean bl = false;
        if (n2 == 1) {
            bl = true;
        }
        return bl;
    }

    public static boolean c(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0 || jSONObject.opt("app_version") == null && jSONObject.opt("version_name") == null || jSONObject.opt("version_code") == null || jSONObject.opt("update_version_code") == null;
        {
        }
    }

    /*
     * Exception decompiling
     */
    public static boolean d(JSONObject var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26.1 : ICONST_1 : trying to set 0 previously set to 1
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

    private void e(JSONObject jSONObject) {
        try {
            jSONObject.put("sdk_version", 1030838);
            jSONObject.put("sdk_version_name", (Object)"1.3.8.nourl-alpha.18");
        }
        catch (Exception exception) {}
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void f(JSONObject jSONObject) {
        String string;
        int n2;
        DisplayMetrics displayMetrics;
        block4 : {
            block2 : {
                block3 : {
                    try {
                        displayMetrics = i.g().getResources().getDisplayMetrics();
                        n2 = displayMetrics.densityDpi;
                        if (n2 == 120) break block2;
                        if (n2 == 240) break block3;
                        string = n2 != 320 ? "mdpi" : "xhdpi";
                        break block4;
                    }
                    catch (Exception exception) {}
                    return;
                }
                string = "hdpi";
                break block4;
            }
            string = "ldpi";
        }
        jSONObject.put("density_dpi", n2);
        jSONObject.put("display_density", (Object)string);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(displayMetrics.heightPixels);
        stringBuilder.append("x");
        stringBuilder.append(displayMetrics.widthPixels);
        jSONObject.put("resolution", (Object)stringBuilder.toString());
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static String g() {
        block7 : {
            if (Header.d != null) return Header.d;
            try {
                var0 = new StringBuilder();
                if (Build.VERSION.SDK_INT >= 21 && Build.SUPPORTED_ABIS.length > 0) {
                    var2_1 = 0;
                    break block7;
                }
                var0 = new StringBuilder(Build.CPU_ABI);
                do {
                    if (TextUtils.isEmpty((CharSequence)var0.toString())) {
                        Header.d = "unknown";
                    }
                    Header.d = var0.toString();
                    return Header.d;
                    break;
                } while (true);
            }
            catch (Exception var1_2) {
                q.b((Throwable)var1_2);
                Header.d = "unknown";
            }
            return Header.d;
        }
        do {
            if (var2_1 >= Build.SUPPORTED_ABIS.length) ** continue;
            var0.append(Build.SUPPORTED_ABIS[var2_1]);
            if (var2_1 != -1 + Build.SUPPORTED_ABIS.length) {
                var0.append(", ");
            }
            ++var2_1;
        } while (true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void g(JSONObject jSONObject) {
        int n2;
        block6 : {
            try {
                String string;
                String string2 = i.g().getResources().getConfiguration().locale.getLanguage();
                if (!TextUtils.isEmpty((CharSequence)string2)) {
                    jSONObject.put("language", (Object)string2);
                }
                if (!TextUtils.isEmpty((CharSequence)(string = Locale.getDefault().getCountry()))) {
                    jSONObject.put("region", (Object)string);
                }
                if ((n2 = TimeZone.getDefault().getRawOffset() / 3600000) < -12) {
                    n2 = -12;
                }
                break block6;
            }
            catch (Exception exception) {}
            return;
        }
        if (n2 > 12) {
            n2 = 12;
        }
        jSONObject.put("timezone", n2);
    }

    private static String h() {
        String string = Build.VERSION.RELEASE;
        if (string.contains((CharSequence)".")) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(".0");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void h(JSONObject jSONObject) {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            block10 : {
                String string;
                block8 : {
                    block9 : {
                        block7 : {
                            if (!com.apm.insight.l.d.c()) break block7;
                            string = "MIUI-";
                            break block8;
                        }
                        if (!com.apm.insight.l.d.d()) break block9;
                        string = "FLYME-";
                        break block8;
                    }
                    String string2 = com.apm.insight.l.d.a();
                    if (com.apm.insight.l.d.a((String)string2)) {
                        stringBuilder.append("EMUI-");
                    }
                    if (TextUtils.isEmpty((CharSequence)string2)) break block10;
                    stringBuilder.append(string2);
                    string = "-";
                }
                stringBuilder.append(string);
            }
            stringBuilder.append(Build.VERSION.INCREMENTAL);
            if (stringBuilder.length() > 0) {
                jSONObject.put("rom", (Object)stringBuilder.toString());
            }
            jSONObject.put("rom_version", (Object)t.a());
            return;
        }
        catch (Throwable throwable) {}
    }

    private static void i(JSONObject jSONObject) {
        try {
            jSONObject.put("access", (Object)p.a((Context)i.g()));
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void j(JSONObject jSONObject) {
        TelephonyManager telephonyManager = (TelephonyManager)i.g().getSystemService("phone");
        if (telephonyManager == null) return;
        try {
            String string;
            String string2 = telephonyManager.getNetworkOperatorName();
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                jSONObject.put("carrier", (Object)string2);
            }
            if (TextUtils.isEmpty((CharSequence)(string = telephonyManager.getNetworkOperator()))) return;
            jSONObject.put("mcc_mnc", (Object)string);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * Exception decompiling
     */
    public JSONObject a(Map<String, Object> var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl139 : IINC : trying to set 1 previously set to 0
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

    public JSONObject a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return this.c;
        }
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            try {
                this.c.put(string, jSONObject.opt(string));
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
        }
        return this.c;
    }

    public JSONObject c() {
        return this.a((Map<String, Object>)i.a().a());
    }

    public JSONObject d() {
        try {
            this.c.put("device_id", (Object)i.c().a());
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        return this.c;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public JSONObject e() {
        long l2 = i.a().f();
        if (l2 <= 0L) return this.c;
        try {
            this.c.put("user_id", l2);
            return this.c;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        return this.c;
    }

    public JSONObject f() {
        return this.c;
    }
}

