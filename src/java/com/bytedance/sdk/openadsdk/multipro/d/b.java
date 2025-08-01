/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.ref.SoftReference
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.bytedance.sdk.openadsdk.multipro.d;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.b;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.multipro.d.a;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class b {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> a;

    public static SharedPreferences a(Context context, String string) {
        if (context == null) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(b.a(string), 0);
            return sharedPreferences;
        }
        catch (Throwable throwable) {
            Object[] arrobject = new Object[]{"getSharedPreferences error ", throwable.getMessage()};
            l.d("SPMultiHelperImpl", arrobject);
            return null;
        }
    }

    private static Object a(String string, String string2) {
        ConcurrentHashMap concurrentHashMap;
        Map map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = a;
        if (softReference != null && (concurrentHashMap = (ConcurrentHashMap)softReference.get()) != null && (map = (Map)concurrentHashMap.get((Object)b.a(string))) != null) {
            return map.get((Object)string2);
        }
        return null;
    }

    static String a(Context context, String string, String string2, String string3) {
        Object object = b.a(string, string2);
        if (object != null) {
            return String.valueOf((Object)object);
        }
        Object object2 = b.b(context, string, string2, string3);
        b.a(string, string2, object2);
        return String.valueOf((Object)object2);
    }

    private static String a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = "sphelper_ttopenadsdk";
        }
        return string;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static <T> void a(Context context, String string, String string2, T t2) {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            String string3 = a.a(string, string2);
            if (Build.VERSION.SDK_INT >= 19 && h.e(string3)) {
                com.bytedance.sdk.component.b b2 = com.bytedance.sdk.component.b.a(context, string3);
                boolean bl = t2.equals(b.a(string3, string2));
                if (bl) {
                    // ** MonitorExit[var12_4] (shouldn't be in output)
                    return;
                }
                b.c c2 = b2.b();
                b.a(c2, string2, t2);
                c2.apply();
                // ** MonitorExit[var12_4] (shouldn't be in output)
                return;
            }
            SharedPreferences sharedPreferences = b.a(context, string3);
            if (sharedPreferences == null) {
                // ** MonitorExit[var12_4] (shouldn't be in output)
                return;
            }
            boolean bl = t2.equals(b.a(string3, string2));
            if (bl) {
                // ** MonitorExit[var12_4] (shouldn't be in output)
                return;
            }
            SharedPreferences.Editor editor = sharedPreferences.edit();
            b.a(editor, string2, t2);
            editor.apply();
            b.a(string3, string2, t2);
            // ** MonitorExit[var12_4] (shouldn't be in output)
            return;
        }
    }

    protected static <T> void a(SharedPreferences.Editor editor, String string, T t2) {
        if (t2 instanceof Integer) {
            editor.putInt(string, ((Integer)t2).intValue());
        }
        if (t2 instanceof Long) {
            editor.putLong(string, ((Long)t2).longValue());
        }
        if (t2 instanceof Float) {
            editor.putFloat(string, ((Float)t2).floatValue());
        }
        if (t2 instanceof Boolean) {
            editor.putBoolean(string, ((Boolean)t2).booleanValue());
        }
        if (t2 instanceof String) {
            editor.putString(string, (String)t2);
        }
    }

    protected static <T> void a(b.c c2, String string, T t2) {
        if (t2 instanceof Integer) {
            c2.a(string, (Integer)t2);
        }
        if (t2 instanceof Long) {
            c2.a(string, (Long)t2);
        }
        if (t2 instanceof Float) {
            c2.a(string, ((Float)t2).floatValue());
        }
        if (t2 instanceof Boolean) {
            c2.a(string, (Boolean)t2);
        }
        if (t2 instanceof String) {
            c2.a(string, (String)t2);
        }
    }

    private static void a(String string, String string2, Object object) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = a;
        if (softReference == null || softReference.get() == null) {
            a = new SoftReference((Object)new ConcurrentHashMap());
        }
        String string3 = b.a(string);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap)a.get();
        if (concurrentHashMap.get((Object)string3) == null) {
            concurrentHashMap.put((Object)string3, (Object)new HashMap());
        }
        ((Map)concurrentHashMap.get((Object)string3)).put((Object)string2, object);
    }

    static boolean a(Context context, String string, String string2) {
        String string3 = a.a(string, string2);
        if (Build.VERSION.SDK_INT >= 19 && h.e(string3)) {
            return com.bytedance.sdk.component.b.a(context, string3).a(string2);
        }
        SharedPreferences sharedPreferences = b.a(context, string3);
        return sharedPreferences != null && sharedPreferences.contains(string2);
    }

    private static Object b(Context context, String string, String string2, String string3) {
        String string4 = b.a(string);
        if (!b.a(context, string4, string2)) {
            return null;
        }
        if (string3.equalsIgnoreCase("string")) {
            return a.a(context, string4, string2, null);
        }
        if (string3.equalsIgnoreCase("boolean")) {
            return a.a(context, string4, string2, false);
        }
        if (string3.equalsIgnoreCase("int")) {
            return a.a(context, string4, string2, 0);
        }
        if (string3.equalsIgnoreCase("long")) {
            return a.a(context, string4, string2, 0L);
        }
        if (string3.equalsIgnoreCase("float")) {
            return Float.valueOf((float)a.a(context, string4, string2, 0.0f));
        }
        if (string3.equalsIgnoreCase("string_set")) {
            return a.a(context, string4, string2, null);
        }
        return null;
    }

    static void b(Context context, String string) {
        if (Build.VERSION.SDK_INT >= 19 && h.e(string)) {
            com.bytedance.sdk.component.b.a(context, string).b().a().apply();
            b.b(string);
            return;
        }
        SharedPreferences sharedPreferences = b.a(context, string);
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
        b.b(string);
    }

    /*
     * Exception decompiling
     */
    public static void b(Context var0, String var1, String var2) {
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

    private static void b(String string) {
        Map map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = a;
        if (softReference != null && softReference.get() != null && (map = (Map)((ConcurrentHashMap)a.get()).get((Object)b.a(string))) != null) {
            map.clear();
        }
    }

    static Map<String, ?> c(Context context, String string) {
        SharedPreferences sharedPreferences = b.a(context, string);
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.getAll();
    }
}

