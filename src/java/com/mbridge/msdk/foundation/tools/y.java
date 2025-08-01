/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.controller.c
 *  com.mbridge.msdk.foundation.same.b.c
 *  com.mbridge.msdk.foundation.same.b.e
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.al
 *  com.mbridge.msdk.foundation.tools.h
 *  com.safedk.android.internal.partials.MintegralFilesBridge
 *  java.io.File
 *  java.io.FileFilter
 *  java.io.FileInputStream
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Comparator
 *  java.util.Enumeration
 *  java.util.List
 *  java.util.zip.ZipEntry
 *  java.util.zip.ZipFile
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.same.c.f;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.foundation.tools.h;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class y
extends h {
    /*
     * Exception decompiling
     */
    public static String a(File var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl64 : ALOAD_2 : trying to set 1 previously set to 0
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
    public static String a(String var0, String var1_1) {
        block52 : {
            block58 : {
                block53 : {
                    if (var0 == null) return "unzip srcFile or destDir is null ";
                    if (var1_1 == null) {
                        return "unzip srcFile or destDir is null ";
                    }
                    if (!var1_1.endsWith("/")) {
                        var2_2 = new StringBuilder();
                        var2_2.append(var1_1);
                        var2_2.append("/");
                        var1_1 = var2_2.toString();
                    }
                    if (!(var5_3 = new File(var0)).exists()) {
                        return "unzip file not exists";
                    }
                    var6_4 = null;
                    try {
                        var7_5 = new ZipFile(var5_3);
                        var16_6 = var7_5.entries();
                        var9_7 = null;
                    }
                    catch (Throwable var10_20) {
                        var9_7 = null;
                        var6_4 = null;
                        break block52;
                    }
                    catch (IOException var8_25) {
                        var9_7 = null;
                        break block53;
                    }
                    do {
                        block54 : {
                            block55 : {
                                var17_11 = var16_6.hasMoreElements();
                                var18_12 = "";
                                if (!var17_11) ** GOTO lbl106
                                var21_13 = (ZipEntry)var16_6.nextElement();
                                if (var21_13 != null) break block54;
                                if (var6_4 == null) break block55;
                                try {
                                    var6_4.close();
                                }
                                catch (IOException var38_17) {
                                    var38_17.printStackTrace();
                                }
                            }
                            if (var9_7 == null) return "unzip zipEntry is null";
                            try {
                                var9_7.close();
                                return "unzip zipEntry is null";
                            }
                            catch (IOException var37_18) {
                                var37_18.printStackTrace();
                            }
                            return "unzip zipEntry is null";
                        }
                        var22_14 = var21_13.getName();
                        if (TextUtils.isEmpty((CharSequence)var22_14) || var22_14.startsWith("..") || var22_14.startsWith("../")) ** GOTO lbl92
                        var25_15 = new StringBuilder();
                        var25_15.append(var1_1);
                        var25_15.append(var22_14);
                        var28_16 = new File(var25_15.toString());
                        try {
                            var18_12 = var28_16.getCanonicalPath();
                            ** GOTO lbl-1000
                        }
                        catch (IOException v0) {
                            block57 : {
                                block56 : {
                                    if (TextUtils.isEmpty((CharSequence)var18_12) || !var18_12.startsWith(var1_1) || var18_12.startsWith("..") || var18_12.startsWith("../")) break block56;
                                    if (var21_13.isDirectory()) {
                                        var28_16.mkdirs();
                                        continue;
                                    }
                                    if (!var28_16.getParentFile().exists()) {
                                        var28_16.getParentFile().mkdirs();
                                    }
                                    var32_8 = MintegralFilesBridge.fileOutputStreamCtor((File)var28_16);
                                    try {
                                        var6_4 = var7_5.getInputStream(var21_13);
                                        var33_9 = new byte[1024];
                                        while ((var34_10 = var6_4.read(var33_9, 0, 1024)) != -1) {
                                            var32_8.write(var33_9, 0, var34_10);
                                            var32_8.flush();
                                        }
                                    }
                                    catch (IOException var8_23) {}
                                    finally {
                                        var9_7 = var32_8;
                                        continue;
                                    }
                                }
                                if (var6_4 != null) {
                                    try {
                                        var6_4.close();
                                    }
                                    catch (IOException var31_27) {
                                        var31_27.printStackTrace();
                                    }
                                }
                                if (var9_7 == null) return "unzip zipEntry canonicalPath is not available";
                                try {
                                    var9_7.close();
                                    return "unzip zipEntry canonicalPath is not available";
                                }
                                catch (IOException var30_28) {
                                    var30_28.printStackTrace();
                                }
                                return "unzip zipEntry canonicalPath is not available";
lbl92: // 1 sources:
                                if (var6_4 != null) {
                                    try {
                                        var6_4.close();
                                    }
                                    catch (IOException var24_29) {
                                        var24_29.printStackTrace();
                                    }
                                }
                                if (var9_7 == null) return "unzip zipEntry name is not available";
                                try {
                                    var9_7.close();
                                    return "unzip zipEntry name is not available";
                                }
                                catch (IOException var23_30) {
                                    var23_30.printStackTrace();
                                }
                                return "unzip zipEntry name is not available";
lbl106: // 2 sources:
                                var7_5.close();
                                if (var6_4 == null) break block57;
                                try {
                                    var6_4.close();
                                }
                                catch (IOException var20_31) {
                                    var20_31.printStackTrace();
                                }
                            }
                            if (var9_7 == null) return var18_12;
                            try {
                                var9_7.close();
                                return var18_12;
                            }
                            catch (IOException var19_32) {
                                var19_32.printStackTrace();
                            }
                            return var18_12;
                            catch (IOException var8_24) {}
                        }
                        break;
                    } while (true);
                }
                if (MBridgeConstans.DEBUG) {
                    var8_26.printStackTrace();
                }
                var13_33 = var8_26.getMessage();
                if (var6_4 == null) break block58;
                try {
                    var6_4.close();
                }
                catch (IOException var15_34) {
                    var15_34.printStackTrace();
                }
            }
            if (var9_7 == null) return var13_33;
            try {
                var9_7.close();
                return var13_33;
            }
            catch (IOException var14_35) {
                var14_35.printStackTrace();
            }
            return var13_33;
            catch (Throwable var10_21) {
                // empty catch block
            }
        }
        if (var6_4 != null) {
            try {
                var6_4.close();
            }
            catch (IOException var12_36) {
                var12_36.printStackTrace();
            }
        }
        if (var9_7 == null) throw var10_22;
        try {
            var9_7.close();
            throw var10_22;
        }
        catch (IOException var11_37) {
            var11_37.printStackTrace();
        }
        throw var10_22;
    }

    public static void a() {
        new Thread(new Runnable(){

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final void run() {
                if (b.d().g() == null) return;
                String string = e.b((com.mbridge.msdk.foundation.same.b.c)com.mbridge.msdk.foundation.same.b.c.c);
                File file = new File(string);
                if (!file.exists() || !file.isDirectory()) return;
                File[] arrfile = y.b(string);
                int n2 = arrfile.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    try {
                        File file2 = arrfile[i2];
                        if (!file2.exists() || !file2.isFile()) continue;
                        file2.delete();
                    }
                    catch (Exception exception) {
                        try {
                            exception.printStackTrace();
                            return;
                        }
                        catch (Exception exception2) {
                            if (!MBridgeConstans.DEBUG) return;
                            exception2.printStackTrace();
                            return;
                        }
                    }
                }
            }
        }).start();
    }

    public static void a(long l2) {
        try {
            for (File file : y.e(new File(e.b((com.mbridge.msdk.foundation.same.b.c)com.mbridge.msdk.foundation.same.b.c.j)))) {
                if (file.lastModified() >= l2 || !file.exists() || !file.isFile()) continue;
                file.delete();
            }
        }
        catch (Throwable throwable) {
            aa.b((String)"SameFileTool", (String)throwable.getMessage(), (Throwable)throwable);
        }
    }

    static /* synthetic */ void a(String string, int n2) {
        File file = new File(string);
        try {
            if (y.d(file) > (long)(n2 * 1048576)) {
                y.e(string);
                return;
            }
        }
        catch (Throwable throwable) {
            aa.d((String)"SameFileTool", (String)"clean memory failed");
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static boolean a(String string) {
        if (f.a(string)) {
            return false;
        }
        File file = new File(string);
        boolean bl = file.exists();
        boolean bl2 = false;
        if (bl) {
            boolean bl3 = file.isFile();
            bl2 = false;
            if (bl3) {
                bl2 = true;
            }
        }
        return bl2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static boolean a(byte[] var0, File var1_1) {
        block15 : {
            var2_2 = null;
            var7_3 = var1_1.getParentFile();
            var2_2 = null;
            if (var7_3 != null) {
                var8_4 = var1_1.exists();
                var2_2 = null;
                if (!var8_4) {
                    var1_1.getParentFile().mkdirs();
                }
            }
            var10_5 = MintegralFilesBridge.fileOutputStreamCtor((File)var1_1);
            var10_5.write(var0);
            try {
                var10_5.close();
                return true;
            }
            catch (IOException var11_6) {
                var11_6.printStackTrace();
            }
            return true;
            catch (Throwable var5_7) {
                var2_2 = var10_5;
                break block15;
            }
            catch (Exception var3_10) {
                var2_2 = var10_5;
                ** GOTO lbl-1000
            }
            catch (Throwable var5_8) {
                break block15;
            }
            catch (Exception var3_11) {
                // empty catch block
            }
lbl-1000: // 2 sources:
            {
                var3_12.printStackTrace();
                if (var2_2 == null) return false;
            }
            try {
                var2_2.close();
                return false;
            }
            catch (IOException var4_13) {
                var4_13.printStackTrace();
            }
            return false;
        }
        if (var2_2 == null) throw var5_9;
        try {
            var2_2.close();
            throw var5_9;
        }
        catch (IOException var6_14) {
            var6_14.printStackTrace();
        }
        throw var5_9;
    }

    public static String b(File file) {
        String string;
        block9 : {
            block10 : {
                block8 : {
                    string = "";
                    if (!file.isFile()) break block8;
                    file.delete();
                    return string;
                }
                if (!file.isDirectory()) break block9;
                File[] arrfile = file.listFiles();
                if (arrfile == null) break block10;
                if (arrfile.length == 0) break block10;
                int n2 = arrfile.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    y.b(arrfile[i2]);
                }
                file.delete();
                return string;
            }
            try {
                file.delete();
                return string;
            }
            catch (Exception exception) {
                string = exception.getMessage();
            }
        }
        return string;
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static List<String> b(String string, String string2) {
        ArrayList arrayList;
        block11 : {
            int n2;
            String string3;
            JSONArray jSONArray;
            block12 : {
                block10 : {
                    arrayList = new ArrayList();
                    if (TextUtils.isEmpty((CharSequence)string)) return arrayList;
                    if (!TextUtils.isEmpty((CharSequence)string2)) break block10;
                    return arrayList;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append(File.separator);
                stringBuilder.append("template_config.json");
                File file = new File(stringBuilder.toString());
                if (!file.isFile() || !file.exists()) break block11;
                string3 = y.a(file);
                boolean bl = TextUtils.isEmpty((CharSequence)string3);
                if (!bl) break block12;
                return arrayList;
            }
            try {
                jSONArray = new JSONArray(string3);
                n2 = 0;
            }
            catch (JSONException jSONException) {
                aa.d((String)"SameFileTool", (String)jSONException.getMessage());
                return arrayList;
            }
            do {
                block13 : {
                    if (n2 >= jSONArray.length()) return arrayList;
                    JSONObject jSONObject = jSONArray.getJSONObject(n2);
                    if (jSONObject == null) break block13;
                    if (!string2.equals((Object)jSONObject.optString("xml_type"))) break block13;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    stringBuilder.append(File.separator);
                    stringBuilder.append(jSONObject.optString("name"));
                    arrayList.add((Object)stringBuilder.toString());
                    if (!jSONObject.has("ext_template")) break block13;
                    jSONObject.put("folder_dir", (Object)string);
                    arrayList.add((Object)jSONObject.toString());
                }
                ++n2;
            } while (true);
        }
        arrayList.add((Object)string);
        return arrayList;
        {
            catch (Exception exception) {
                aa.d((String)"SameFileTool", (String)exception.getMessage());
            }
        }
        return arrayList;
    }

    public static void b() {
        Runnable runnable = new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final void run() {
                try {
                    com.mbridge.msdk.c.c c2 = d.a().b(b.d().h());
                    if (c2 == null) {
                        c2 = d.a().b();
                    }
                    y.a(e.b((com.mbridge.msdk.foundation.same.b.c)com.mbridge.msdk.foundation.same.b.c.j), c2.d());
                    int n2 = c2.R();
                    y.a(System.currentTimeMillis() - (long)(n2 * 1000));
                    return;
                }
                catch (Exception exception) {
                    if (MBridgeConstans.DEBUG) {
                        exception.printStackTrace();
                    }
                    return;
                }
            }
        };
        c.a();
        com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
    }

    /*
     * Exception decompiling
     */
    public static File[] b(String var0) {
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static long c(File var0) throws Exception {
        block14 : {
            block15 : {
                block13 : {
                    var1_1 = 0L;
                    var3_2 = null;
                    var8_3 = var0.exists();
                    var3_2 = null;
                    if (!var8_3) break block13;
                    var9_4 = new FileInputStream(var0);
                    try {
                        var10_5 = var9_4.available();
                    }
                    catch (Throwable var6_6) {
                        var3_2 = var9_4;
                        break block14;
                    }
                    catch (Exception var4_9) {
                        var3_2 = var9_4;
                        ** GOTO lbl-1000
                    }
                    var1_1 = var10_5;
                    var3_2 = var9_4;
                    break block15;
                }
                var0.createNewFile();
                aa.d((String)"\u83b7\u53d6\u6587\u4ef6\u5927\u5c0f", (String)"\u6587\u4ef6\u4e0d\u5b58\u5728!");
            }
            if (var3_2 == null) return var1_1;
            try {
                var3_2.close();
                return var1_1;
            }
            catch (Exception var5_12) {
                var5_12.printStackTrace();
                return var1_1;
            }
            catch (Throwable var6_7) {
                break block14;
            }
            catch (Exception var4_10) {
                // empty catch block
            }
lbl-1000: // 2 sources:
            {
                var4_11.printStackTrace();
                if (var3_2 == null) return var1_1;
            }
            {
                var3_2.close();
            }
            return var1_1;
        }
        if (var3_2 == null) throw var6_8;
        try {
            var3_2.close();
            throw var6_8;
        }
        catch (Exception var7_13) {
            var7_13.printStackTrace();
        }
        throw var6_8;
    }

    /*
     * Exception decompiling
     */
    public static void c(String var0) {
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

    private static long d(File file) throws Exception {
        File[] arrfile = file.listFiles();
        long l2 = 0L;
        if (arrfile != null) {
            for (int i2 = 0; i2 < arrfile.length; ++i2) {
                long l3 = arrfile[i2].isDirectory() ? y.d(arrfile[i2]) : y.c(arrfile[i2]);
                l2 += l3;
            }
        }
        return l2;
    }

    public static String d(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            return SameMD5.getMD5(al.a((String)string.trim()));
        }
        return "";
    }

    private static ArrayList<File> e(File file) {
        ArrayList arrayList = new ArrayList();
        for (File file2 : file.listFiles(new FileFilter(){

            public final boolean accept(File file) {
                if (file.isHidden()) {
                    return file.isDirectory();
                }
                return true;
            }
        })) {
            if (!file2.isDirectory()) {
                arrayList.add((Object)file2);
                continue;
            }
            arrayList.addAll(y.e(file2));
        }
        return arrayList;
    }

    /*
     * Exception decompiling
     */
    private static void e(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl43 : RETURN : trying to set 1 previously set to 0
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

}

