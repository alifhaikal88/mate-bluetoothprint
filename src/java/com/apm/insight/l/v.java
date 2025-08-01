/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.apm.insight.l.e
 *  com.apm.insight.l.e$a
 *  com.apm.insight.l.j
 *  java.io.PrintStream
 *  java.io.PrintWriter
 *  java.io.StringWriter
 *  java.io.Writer
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.IdentityHashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.apm.insight.l;

import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.l.e;
import com.apm.insight.l.j;
import com.apm.insight.nativecrash.NativeImpl;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public final class v {
    private static final StackTraceElement a = new StackTraceElement("", "", "", 0);

    /*
     * Exception decompiling
     */
    public static String a(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl88 : ALOAD : trying to set 1 previously set to 0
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

    public static String a(Throwable throwable) {
        String string2;
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter((Writer)stringWriter);
        try {
            v.a(throwable, printWriter);
            string2 = stringWriter.toString();
        }
        catch (Throwable throwable2) {
            printWriter.close();
            return "";
        }
        printWriter.close();
        return string2;
    }

    /*
     * Exception decompiling
     */
    public static String a(Throwable var0, Thread var1, PrintStream var2, e.a var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl7 : NEW : trying to set 1 previously set to 0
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

    private static String a(byte[] arrby) {
        if (arrby != null && arrby.length > 0) {
            char[] arrc = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
            char[] arrc2 = new char[2 * arrby.length];
            int n2 = arrby.length;
            int n3 = 0;
            for (int i2 = 0; i2 < n2; ++i2) {
                byte by = arrby[i2];
                int n4 = n3 + 1;
                arrc2[n3] = arrc[15 & by >>> 4];
                n3 = n4 + 1;
                arrc2[n4] = arrc[by & 15];
            }
            return new String(arrc2);
        }
        return "";
    }

    public static String a(StackTraceElement[] arrstackTraceElement) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = arrstackTraceElement.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            v.a(arrstackTraceElement[i2], stringBuilder);
        }
        return stringBuilder.toString();
    }

    public static StringBuilder a(StackTraceElement stackTraceElement, StringBuilder stringBuilder) {
        String string2 = stackTraceElement.getClassName();
        stringBuilder.append("  at ");
        stringBuilder.append(string2);
        stringBuilder.append(".");
        stringBuilder.append(stackTraceElement.getMethodName());
        stringBuilder.append("(");
        stringBuilder.append(stackTraceElement.getFileName());
        stringBuilder.append(":");
        stringBuilder.append(stackTraceElement.getLineNumber());
        stringBuilder.append(")\n");
        return stringBuilder;
    }

    public static JSONArray a(StackTraceElement[] arrstackTraceElement, String[] arrstring) {
        a a2 = new a(-1, -1);
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < arrstackTraceElement.length; ++i2) {
            if (a2.a == -1) {
                if (!v.a(arrstackTraceElement[i2].getClassName(), arrstring)) continue;
                a2.a = i2;
                a2.b = i2;
                continue;
            }
            if (v.a(arrstackTraceElement[i2].getClassName(), arrstring)) continue;
            a2.b = i2;
            jSONArray.put((Object)a2.a());
            a2 = new a(-1, -1);
        }
        if (a2.a != -1) {
            a2.b = arrstackTraceElement.length;
            jSONArray.put((Object)a2.a());
        }
        return jSONArray;
    }

    public static JSONArray a(String[] arrstring, String[] arrstring2) {
        a a2 = new a(-1, -1);
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < arrstring.length; ++i2) {
            if (a2.a == -1) {
                if (!v.a(arrstring[i2], arrstring2)) continue;
                a2.a = i2;
                a2.b = i2;
                continue;
            }
            if (v.a(arrstring[i2], arrstring2)) continue;
            a2.b = i2;
            jSONArray.put((Object)a2.a());
            a2 = new a(-1, -1);
        }
        if (a2.a != -1) {
            a2.b = arrstring.length;
            jSONArray.put((Object)a2.a());
        }
        return jSONArray;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static void a(StackTraceElement var0, int var1_1) {
        block9 : {
            block10 : {
                try {
                    v.a("\tat ", var1_1);
                    v.a(var0.getClassName(), var1_1);
                    v.a(".", var1_1);
                    v.a(var0.getMethodName(), var1_1);
                    if (var0.isNativeMethod()) {
                        var3_2 = "(Native Method)";
                        break block9;
                    }
                    var4_3 = var0.getFileName();
                    if (var4_3 != null) {
                        var6_4 = var0.getLineNumber();
                        if (var6_4 >= 0) {
                            v.a("(", var1_1);
                            v.a(var0.getFileName(), var1_1);
                            v.a(":", var1_1);
                            var5_5 = String.valueOf((int)var0.getLineNumber());
                        } else {
                            v.a("(", var1_1);
                            var5_5 = var0.getFileName();
                        }
                    } else {
                        if (var0.getLineNumber() < 0) break block10;
                        v.a("(Unknown Source:", var1_1);
                        var5_5 = String.valueOf((int)var0.getLineNumber());
                    }
                    v.a(var5_5, var1_1);
                    v.a(")", var1_1);
lbl26: // 2 sources:
                    do {
                        v.a("\n", var1_1);
                        return;
                        break;
                    } while (true);
                }
                catch (Throwable v0) {}
                return;
            }
            var3_2 = "(Unknown Source)";
        }
        v.a(var3_2, var1_1);
        ** while (true)
    }

    private static void a(String string2, int n2) {
        NativeImpl.a(n2, string2);
    }

    public static void a(Throwable throwable, int n2) {
        try {
            v.c(throwable, n2);
        }
        catch (Throwable throwable2) {}
    }

    private static void a(Throwable throwable, int n2, String string2, String string3) {
        StackTraceElement[] arrstackTraceElement;
        Throwable throwable2;
        arrstackTraceElement = throwable.getStackTrace();
        try {
            NativeImpl.a(n2, string3);
            NativeImpl.a(n2, string2);
        }
        catch (Throwable throwable3) {}
        v.b(throwable, n2);
        int n3 = arrstackTraceElement.length;
        int n4 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            v.a(arrstackTraceElement[i2], n2);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            Throwable[] arrthrowable = throwable.getSuppressed();
            int n5 = arrthrowable.length;
            while (n4 < n5) {
                Throwable throwable4 = arrthrowable[n4];
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append("\t");
                v.a(throwable4, n2, "Suppressed: ", stringBuilder.toString());
                ++n4;
            }
        }
        if ((throwable2 = throwable.getCause()) != null) {
            v.a(throwable2, n2, "Caused by: ", string3);
        }
    }

    private static void a(Throwable throwable, PrintWriter printWriter) {
        if (throwable != null) {
            Throwable throwable2;
            if (printWriter == null) {
                return;
            }
            Set set = Collections.newSetFromMap((Map)new IdentityHashMap());
            set.add((Object)throwable);
            printWriter.println((Object)throwable);
            StackTraceElement[] arrstackTraceElement = throwable.getStackTrace();
            boolean bl = arrstackTraceElement.length > 384;
            int n2 = arrstackTraceElement.length;
            int n3 = 0;
            for (int i2 = 0; i2 < n2; ++i2) {
                StackTraceElement stackTraceElement = arrstackTraceElement[i2];
                if (bl && n3 > 256) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("\t... skip ");
                    stringBuilder.append(-128 + (arrstackTraceElement.length - n3));
                    stringBuilder.append(" lines");
                    printWriter.println(stringBuilder.toString());
                    break;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("\tat ");
                stringBuilder.append((Object)stackTraceElement);
                printWriter.println(stringBuilder.toString());
                ++n3;
            }
            if (bl) {
                for (int i3 = -128 + arrstackTraceElement.length; i3 < arrstackTraceElement.length; ++i3) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("\tat ");
                    stringBuilder.append((Object)arrstackTraceElement[i3]);
                    printWriter.println(stringBuilder.toString());
                }
            }
            if (Build.VERSION.SDK_INT >= 19) {
                Throwable[] arrthrowable = throwable.getSuppressed();
                int n4 = arrthrowable.length;
                for (int i4 = 0; i4 < n4; ++i4) {
                    v.a(arrthrowable[i4], printWriter, arrstackTraceElement, "Suppressed: ", "\t", (Set<Throwable>)set, 128);
                }
            }
            if ((throwable2 = throwable.getCause()) != null) {
                v.a(throwable2, printWriter, arrstackTraceElement, "Caused by: ", "", (Set<Throwable>)set, 128);
            }
        }
    }

    private static void a(Throwable throwable, PrintWriter printWriter, StackTraceElement[] arrstackTraceElement, String string2, String string3, Set<Throwable> set, int n2) {
        Throwable throwable2;
        if (set.contains((Object)throwable)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\t[CIRCULAR REFERENCE:");
            stringBuilder.append((Object)throwable);
            stringBuilder.append("]");
            printWriter.println(stringBuilder.toString());
            return;
        }
        set.add((Object)throwable);
        StackTraceElement[] arrstackTraceElement2 = throwable.getStackTrace();
        boolean bl = arrstackTraceElement2.length > n2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        stringBuilder.append((Object)throwable);
        printWriter.println(stringBuilder.toString());
        int n3 = arrstackTraceElement2.length;
        int n4 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            StackTraceElement stackTraceElement = arrstackTraceElement2[i2];
            if (bl && n4 > n2) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("\t... skip ");
                stringBuilder2.append(arrstackTraceElement2.length - n4 - n2 / 2);
                stringBuilder2.append(" lines");
                printWriter.println(stringBuilder2.toString());
                break;
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("\tat ");
            stringBuilder3.append((Object)stackTraceElement);
            printWriter.println(stringBuilder3.toString());
            ++n4;
        }
        if (bl) {
            for (int i3 = arrstackTraceElement2.length - n2 / 2; i3 < arrstackTraceElement2.length; ++i3) {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("\tat ");
                stringBuilder4.append((Object)arrstackTraceElement2[i3]);
                printWriter.println(stringBuilder4.toString());
            }
        }
        if (Build.VERSION.SDK_INT >= 19) {
            Throwable[] arrthrowable = throwable.getSuppressed();
            int n5 = arrthrowable.length;
            int n6 = 0;
            while (n6 < n5) {
                Throwable throwable3 = arrthrowable[n6];
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append(string3);
                stringBuilder5.append("\t");
                String string4 = stringBuilder5.toString();
                int n7 = n2 / 2;
                int n8 = n7 > 10 ? n7 : 10;
                int n9 = n6;
                v.a(throwable3, printWriter, arrstackTraceElement2, "Suppressed: ", string4, set, n8);
                n6 = n9 + 1;
            }
        }
        if ((throwable2 = throwable.getCause()) != null) {
            int n10 = n2 / 2;
            int n11 = n10 > 10 ? n10 : 10;
            v.a(throwable2, printWriter, arrstackTraceElement2, "Caused by: ", string3, set, n11);
        }
    }

    private static void a(Throwable throwable, List<StackTraceElement> list) {
        if (throwable != null) {
            Throwable throwable2;
            if (list == null) {
                return;
            }
            Set set = Collections.newSetFromMap((Map)new IdentityHashMap());
            set.add((Object)throwable);
            list.add((Object)a);
            StackTraceElement[] arrstackTraceElement = throwable.getStackTrace();
            boolean bl = arrstackTraceElement.length > 384;
            int n2 = arrstackTraceElement.length;
            int n3 = 0;
            for (int i2 = 0; i2 < n2; ++i2) {
                StackTraceElement stackTraceElement = arrstackTraceElement[i2];
                if (bl && n3 > 256) {
                    list.add((Object)a);
                    break;
                }
                list.add((Object)stackTraceElement);
                ++n3;
            }
            if (bl) {
                for (int i3 = -128 + arrstackTraceElement.length; i3 < arrstackTraceElement.length; ++i3) {
                    list.add((Object)arrstackTraceElement[i3]);
                }
            }
            if (Build.VERSION.SDK_INT >= 19) {
                Throwable[] arrthrowable = throwable.getSuppressed();
                int n4 = arrthrowable.length;
                for (int i4 = 0; i4 < n4; ++i4) {
                    v.a(arrthrowable[i4], list, arrstackTraceElement, "Suppressed: ", "\t", (Set<Throwable>)set, 128);
                }
            }
            if ((throwable2 = throwable.getCause()) != null) {
                v.a(throwable2, list, arrstackTraceElement, "Caused by: ", "", (Set<Throwable>)set, 128);
            }
        }
    }

    private static void a(Throwable throwable, List<StackTraceElement> list, StackTraceElement[] arrstackTraceElement, String string2, String string3, Set<Throwable> set, int n2) {
        Throwable throwable2;
        if (set.contains((Object)throwable)) {
            list.add((Object)a);
            return;
        }
        set.add((Object)throwable);
        StackTraceElement[] arrstackTraceElement2 = throwable.getStackTrace();
        boolean bl = arrstackTraceElement2.length > n2;
        list.add((Object)a);
        int n3 = arrstackTraceElement2.length;
        int n4 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            StackTraceElement stackTraceElement = arrstackTraceElement2[i2];
            if (bl && n4 > n2) {
                list.add((Object)a);
                break;
            }
            list.add((Object)stackTraceElement);
            ++n4;
        }
        if (bl) {
            for (int i3 = arrstackTraceElement2.length - n2 / 2; i3 < arrstackTraceElement2.length; ++i3) {
                list.add((Object)arrstackTraceElement2[i3]);
            }
        }
        if (Build.VERSION.SDK_INT >= 19) {
            for (Throwable throwable3 : throwable.getSuppressed()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append("\t");
                String string4 = stringBuilder.toString();
                int n5 = n2 / 2;
                int n6 = n5 > 10 ? n5 : 10;
                v.a(throwable3, list, arrstackTraceElement2, "Suppressed: ", string4, set, n6);
            }
        }
        if ((throwable2 = throwable.getCause()) != null) {
            int n7 = n2 / 2;
            int n8 = n7 > 10 ? n7 : 10;
            v.a(throwable2, list, arrstackTraceElement2, "Caused by: ", string3, set, n8);
        }
    }

    public static boolean a(String string2, String[] arrstring) {
        if (arrstring != null) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return false;
            }
            int n2 = arrstring.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!string2.contains((CharSequence)arrstring[i2])) continue;
                return true;
            }
        }
        return false;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static JSONObject b(String var0) {
        block10 : {
            block8 : {
                try {
                    var1_1 = Thread.getAllStackTraces();
                    var2_2 = new JSONObject();
                    if (var1_1 == null) {
                        return null;
                    }
                    var2_2.put("thread_all_count", var1_1.size());
                    var4_3 = new JSONArray();
                    var5_4 = var1_1.entrySet().iterator();
lbl9: // 3 sources:
                    do {
                        if (var5_4.hasNext()) {
                            var7_6 = (Map.Entry)var5_4.next();
                            var8_7 = new JSONObject();
                            var9_8 = (Thread)var7_6.getKey();
                            var10_9 = var9_8.getName();
                            if (v.c(var10_9) || var0 != null && (var0.equals((Object)var10_9) || var10_9.startsWith(var0) || var10_9.endsWith(var0))) continue;
                            var11_10 = new StringBuilder();
                            var11_10.append(var9_8.getName());
                            var11_10.append("(");
                            var11_10.append(var9_8.getId());
                            var11_10.append(")");
                            var8_7.put("thread_name", (Object)var11_10.toString());
                            var17_11 = (StackTraceElement[])var7_6.getValue();
                            if (var17_11 == null) break block8;
                            var18_12 = new JSONArray();
                            var19_13 = var17_11.length;
                        } else {
                            var2_2.put("thread_stacks", (Object)var4_3);
                            return var2_2;
                        }
                        for (var20_14 = 0; var20_14 < var19_13; ++var20_14) {
                            var21_15 = var17_11[var20_14];
                            var22_16 = var21_15.getClassName();
                            var23_17 = new StringBuilder();
                            var23_17.append(var22_16);
                            var23_17.append(".");
                            var23_17.append(var21_15.getMethodName());
                            var23_17.append("(");
                            var23_17.append(var21_15.getLineNumber());
                            var23_17.append(")");
                            var18_12.put((Object)var23_17.toString());
                        }
                        var8_7.put("thread_stack", (Object)var18_12);
                        if (var18_12.length() <= 0) break;
                        break block8;
                        break;
                    } while (true);
                }
                catch (Throwable v0) {
                    return null;
                }
                var32_5 = false;
                break block10;
            }
            var32_5 = true;
        }
        if (!var32_5) ** GOTO lbl9
        var4_3.put((Object)var8_7);
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void b(Throwable throwable, int n2) {
        throwable.getClass().getName();
        String string2 = throwable.getLocalizedMessage();
        try {
            v.a(throwable.getClass().getName(), n2);
            if (string2 != null) {
                v.a(": ", n2);
                v.a(string2, n2);
            }
            v.a("\n", n2);
            return;
        }
        catch (Throwable throwable2) {}
    }

    public static StackTraceElement[] b(Throwable throwable) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        try {
            v.a(throwable, (List<StackTraceElement>)arrayList);
        }
        catch (Throwable throwable2) {}
        return (StackTraceElement[])arrayList.toArray((Object[])new StackTraceElement[arrayList.size()]);
    }

    private static void c(Throwable throwable, int n2) {
        if (throwable != null) {
            Throwable throwable2;
            if (n2 <= 0) {
                return;
            }
            v.b(throwable, n2);
            StackTraceElement[] arrstackTraceElement = throwable.getStackTrace();
            int n3 = arrstackTraceElement.length;
            int n4 = 0;
            for (int i2 = 0; i2 < n3; ++i2) {
                v.a(arrstackTraceElement[i2], n2);
            }
            if (Build.VERSION.SDK_INT >= 19) {
                Throwable[] arrthrowable = throwable.getSuppressed();
                int n5 = arrthrowable.length;
                while (n4 < n5) {
                    v.a(arrthrowable[n4], n2, "Suppressed: ", "\t");
                    ++n4;
                }
            }
            if ((throwable2 = throwable.getCause()) != null) {
                v.a(throwable2, n2, "Caused by: ", "");
            }
        }
    }

    private static boolean c(String string2) {
        Set set = j.a();
        if (set.contains((Object)string2)) {
            return true;
        }
        for (String string3 : set) {
            if (TextUtils.isEmpty((CharSequence)string2) || !string2.startsWith(string3)) continue;
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    public static boolean c(Throwable var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19.1 : ICONST_0 : trying to set 0 previously set to 1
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
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static boolean d(Throwable throwable) {
        if (throwable == null) {
            return false;
        }
        int n2 = 0;
        while (throwable != null) {
            if (throwable instanceof OutOfMemoryError) {
                if (throwable.getMessage().contains((CharSequence)"allocate")) return true;
                if (throwable.getMessage().contains((CharSequence)"thrown")) {
                    return true;
                }
            }
            if (n2 > 20) {
                return false;
            }
            ++n2;
            throwable = throwable.getCause();
        }
        return false;
        catch (Throwable throwable2) {
            return true;
        }
    }

    public static class a {
        public int a = -1;
        public int b = -1;

        public a(int n2, int n3) {
            this.a = n2;
            this.b = n3;
        }

        public JSONObject a() {
            JSONObject jSONObject;
            jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.a);
                jSONObject.put("end", this.b);
            }
            catch (Throwable throwable) {}
            return jSONObject;
        }
    }

}

