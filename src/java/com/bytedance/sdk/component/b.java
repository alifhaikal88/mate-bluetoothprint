/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.text.TextUtils
 *  android.util.ArrayMap
 *  android.util.Log
 *  com.bytedance.sdk.component.c
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.InputStream
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Long
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Properties
 *  java.util.Set
 *  java.util.concurrent.CountDownLatch
 *  java.util.concurrent.ExecutorService
 */
package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

public class b {
    private static boolean a;
    private static ArrayMap<String, File> k;
    private static ArrayMap<File, b> l;
    private static ExecutorService m;
    private final Object b;
    private final Object c;
    private Properties d;
    private volatile boolean e;
    private int f;
    private long g;
    private long h;
    private final File i;
    private final File j;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private b(File file) {
        Object object;
        this.b = object = new Object();
        this.c = new Object();
        this.d = new Properties();
        this.e = false;
        this.f = 0;
        this.i = file;
        this.j = b.a(file);
        Object object2 = object;
        synchronized (object2) {
            this.e = false;
        }
        ExecutorService executorService = m;
        if (executorService == null) {
            new Thread("TTPropHelper"){

                public void run() {
                    b.this.a();
                }
            }.start();
            return;
        }
        executorService.execute(new Runnable(){

            public void run() {
                b.this.a();
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a(Context context, String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = "tt_prop";
        }
        Class<b> class_ = b.class;
        synchronized (b.class) {
            b b2;
            File file;
            if (k == null) {
                k = new ArrayMap();
            }
            if ((file = (File)k.get((Object)string2)) == null) {
                file = new File(context.getFilesDir(), string2);
                k.put((Object)string2, (Object)file);
            }
            if (l == null) {
                l = new ArrayMap();
            }
            if ((b2 = (b)l.get((Object)file)) == null) {
                b b3 = new b(file);
                l.put((Object)file, (Object)b3);
                // ** MonitorExit[var8_2] (shouldn't be in output)
                return b3;
            }
            // ** MonitorExit[var8_2] (shouldn't be in output)
            return b2;
        }
    }

    static File a(File file) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file.getPath());
        stringBuilder.append(".bak");
        return new File(stringBuilder.toString());
    }

    static /* synthetic */ Properties a(b b2, Properties properties) {
        b2.d = properties;
        return properties;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a(final b b2, final boolean bl) {
        Runnable runnable = new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Object object;
                Object object2;
                Object object3 = object = b.this.c;
                synchronized (object3) {
                    b.this.b(b2, bl);
                }
                Object object4 = object2 = b.this.b;
                synchronized (object4) {
                    b.i(b.this);
                    return;
                }
            }
        };
        if (bl) {
            Object object;
            Object object2 = object = this.b;
            // MONITORENTER : object2
            boolean bl2 = this.f == 1;
            // MONITOREXIT : object2
            if (bl2) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.c.a((Runnable)runnable, (boolean)(true ^ bl));
    }

    /*
     * Exception decompiling
     */
    private void b(b var1_1, boolean var2_2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[TRYBLOCK]], but top level block is 17[CATCHBLOCK]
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

    static /* synthetic */ int c(b b2) {
        return b2.f;
    }

    static /* synthetic */ Properties d(b b2) {
        return b2.d;
    }

    /*
     * Exception decompiling
     */
    private void d() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl1 : ALOAD_0 : trying to set 1 previously set to 0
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

    static /* synthetic */ int e(b b2) {
        int n2 = b2.f;
        b2.f = n2 + 1;
        return n2;
    }

    static /* synthetic */ long f(b b2) {
        long l2 = b2.g;
        b2.g = 1L + l2;
        return l2;
    }

    static /* synthetic */ long g(b b2) {
        return b2.g;
    }

    static /* synthetic */ int i(b b2) {
        int n2 = b2.f;
        b2.f = n2 - 1;
        return n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float a(String string2, float f2) {
        Object object;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return f2;
        }
        Object object2 = object = this.b;
        synchronized (object2) {
            try {
                try {
                    this.d();
                    return Float.parseFloat((String)this.d.getProperty(string2, String.valueOf((float)f2)));
                }
                catch (NumberFormatException numberFormatException) {
                    Log.e((String)"TTPropHelper", (String)numberFormatException.getMessage());
                    return f2;
                }
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a(String string2, int n2) {
        Object object;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return n2;
        }
        Object object2 = object = this.b;
        synchronized (object2) {
            try {
                try {
                    this.d();
                    return Integer.parseInt((String)this.d.getProperty(string2, String.valueOf((int)n2)));
                }
                catch (NumberFormatException numberFormatException) {
                    Log.e((String)"TTPropHelper", (String)numberFormatException.getMessage());
                    return n2;
                }
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public long a(String string2, long l2) {
        Object object;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return l2;
        }
        Object object2 = object = this.b;
        synchronized (object2) {
            try {
                try {
                    this.d();
                    return Long.parseLong((String)this.d.getProperty(string2, String.valueOf((long)l2)));
                }
                catch (NumberFormatException numberFormatException) {
                    Log.e((String)"TTPropHelper", (String)numberFormatException.getMessage());
                    return l2;
                }
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(String string2, String string3) {
        Object object;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return string3;
        }
        Object object2 = object = this.b;
        synchronized (object2) {
            this.d();
            return this.d.getProperty(string2, string3);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void a() {
        block24 : {
            block23 : {
                block25 : {
                    block22 : {
                        var32_2 = var1_1 = this.b;
                        // MONITORENTER : var32_2
                        if (this.e) {
                            if (b.a) {
                                Log.d((String)"TTPropHelper", (String)"reload: already loaded, ignore");
                            }
                            // MONITOREXIT : var32_2
                            return;
                        }
                        if (this.j.exists()) {
                            this.i.delete();
                            this.j.renameTo(this.i);
                        }
                        // MONITOREXIT : var32_2
                        if (b.a) {
                            var3_3 = new StringBuilder();
                            var3_3.append("reload: ");
                            var3_3.append(this.i.getAbsolutePath());
                            var3_3.append(", exist? ");
                            var3_3.append(this.i.exists());
                            Log.d((String)"TTPropHelper", (String)var3_3.toString());
                        }
                        var9_4 = this.i.exists();
                        var10_5 = null;
                        if (!var9_4) break block24;
                        var11_6 = new Properties();
                        var12_7 = new FileInputStream(this.i);
                        try {
                            var11_6.load((InputStream)var12_7);
                            if (!b.a) break block22;
                            var22_8 = new StringBuilder();
                            var22_8.append("reload: find ");
                            var22_8.append(var11_6.size());
                            var22_8.append(" ,items from ");
                            var22_8.append(this.i.getAbsolutePath());
                            Log.d((String)"TTPropHelper", (String)var22_8.toString());
                        }
                        catch (Throwable var13_9) {}
                    }
                    var12_7.close();
                    break block25;
                    catch (Throwable var28_11) {
                        var12_7 = null;
                        var13_10 = var28_11;
                    }
                }
                try {
                    Log.e((String)"TTPropHelper", (String)"reload: ", (Throwable)var13_10);
                    ** if (var12_7 == null) goto lbl-1000
                }
                catch (Throwable var14_13) {
                    if (var12_7 == null) throw var14_13;
                    try {
                        var12_7.close();
                        throw var14_13;
                    }
                    catch (Throwable var15_14) {
                        Log.w((String)"TTPropHelper", (String)var15_14.getMessage());
                    }
                    throw var14_13;
                }
lbl-1000: // 1 sources:
                {
                    var12_7.close();
                }
lbl-1000: // 2 sources:
                {
                    break block23;
                }
                catch (Throwable var20_12) {
                    Log.w((String)"TTPropHelper", (String)var20_12.getMessage());
                }
            }
            var10_5 = var11_6;
        }
        var33_16 = var18_15 = this.b;
        // MONITORENTER : var33_16
        if (var10_5 != null && !var10_5.isEmpty()) {
            this.d = var10_5;
        }
        this.e = true;
        this.b.notifyAll();
        // MONITOREXIT : var33_16
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(String string2) {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            try {
                try {
                    this.d();
                    return this.d.containsKey((Object)string2);
                }
                catch (NumberFormatException numberFormatException) {
                    Log.e((String)"TTPropHelper", (String)numberFormatException.getMessage());
                    return false;
                }
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(String string2, boolean bl) {
        Object object;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return bl;
        }
        Object object2 = object = this.b;
        synchronized (object2) {
            try {
                try {
                    this.d();
                    return Boolean.parseBoolean((String)this.d.getProperty(string2, String.valueOf((boolean)bl)));
                }
                catch (NumberFormatException numberFormatException) {
                    Log.e((String)"TTPropHelper", (String)numberFormatException.getMessage());
                    return bl;
                }
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public c b() {
        return new c();
    }

    public static class a {
        public static void a(ExecutorService executorService) {
            m = executorService;
        }
    }

    private static class b {
        final long a;
        final Properties b;
        final CountDownLatch c = new CountDownLatch(1);
        volatile boolean d = false;
        boolean e = false;

        private b(long l2, Properties properties) {
            this.a = l2;
            this.b = properties;
        }

        void a(boolean bl, boolean bl2) {
            this.e = bl;
            this.d = bl2;
            this.c.countDown();
        }
    }

    public class c
    implements SharedPreferences.Editor {
        private final Object b = new Object();
        private final Map<String, Object> c = new HashMap();
        private boolean d = false;

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        private b b() {
            var23_2 = var1_1 = b.b(b.this);
            // MONITORENTER : var23_2
            if (b.c(b.this) > 0) {
                var3_3 = new Properties();
                var3_3.putAll((Map)b.d(b.this));
                b.a(b.this, var3_3);
            }
            var5_4 = b.d(b.this);
            b.e(b.this);
            var24_6 = var7_5 = this.b;
            // MONITORENTER : var24_6
            var9_7 = this.d;
            var10_8 = false;
            ** if (!var9_7) goto lbl-1000
lbl-1000: // 1 sources:
            {
                if (!var5_4.isEmpty()) {
                    var5_4.clear();
                    var11_9 = true;
                } else {
                    var11_9 = false;
                }
                this.d = false;
                var10_8 = var11_9;
            }
lbl-1000: // 2 sources:
            {
            }
            var12_10 = this.c.entrySet().iterator();
            do {
                if (var12_10.hasNext()) {
                    var17_11 = (Map.Entry)var12_10.next();
                    var18_12 = (String)var17_11.getKey();
                    var19_13 = var17_11.getValue();
                    if (var19_13 != this && var19_13 != null) {
                        if (var5_4.containsKey((Object)var18_12) && (var22_14 = var5_4.get((Object)var18_12)) != null && var22_14.equals((Object)String.valueOf((Object)var19_13))) continue;
                        var5_4.put((Object)var18_12, (Object)String.valueOf((Object)var19_13));
                    } else {
                        if (!var5_4.containsKey((Object)var18_12)) continue;
                        var5_4.remove((Object)var18_12);
                    }
                } else {
                    this.c.clear();
                    if (var10_8) {
                        b.f(b.this);
                    }
                    var15_15 = b.g(b.this);
                    // MONITOREXIT : var24_6
                    // MONITOREXIT : var23_2
                    return new b(var15_15, var5_4);
                }
                var10_8 = true;
            } while (true);
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public c a() {
            Object object;
            Object object2 = object = this.b;
            synchronized (object2) {
                this.d = true;
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public c a(String string2) {
            Object object;
            Object object2 = object = this.b;
            synchronized (object2) {
                this.c.put((Object)string2, (Object)this);
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public c a(String string2, float f2) {
            Object object;
            Object object2 = object = this.b;
            synchronized (object2) {
                this.c.put((Object)string2, (Object)Float.valueOf((float)f2));
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public c a(String string2, int n2) {
            Object object;
            Object object2 = object = this.b;
            synchronized (object2) {
                this.c.put((Object)string2, (Object)n2);
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public c a(String string2, long l2) {
            Object object;
            Object object2 = object = this.b;
            synchronized (object2) {
                this.c.put((Object)string2, (Object)l2);
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public c a(String string2, String string3) {
            Object object;
            Object object2 = object = this.b;
            synchronized (object2) {
                this.c.put((Object)string2, (Object)string3);
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public c a(String string2, Set<String> set) {
            Object object;
            Object object2 = object = this.b;
            synchronized (object2) {
                Map<String, Object> map = this.c;
                HashSet hashSet = set == null ? null : new HashSet(set);
                map.put((Object)string2, (Object)hashSet);
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public c a(String string2, boolean bl) {
            Object object;
            Object object2 = object = this.b;
            synchronized (object2) {
                this.c.put((Object)string2, (Object)bl);
                return this;
            }
        }

        public void apply() {
            b b2 = this.b();
            b.this.a(b2, false);
        }

        public /* synthetic */ SharedPreferences.Editor clear() {
            return this.a();
        }

        public boolean commit() {
            long l2 = a ? System.currentTimeMillis() : 0L;
            b b2 = this.b();
            b.this.a(b2, true);
            try {
                b2.c.await();
                return b2.d;
            }
            catch (InterruptedException interruptedException) {
                return false;
            }
            finally {
                if (a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(b.this.i.getName());
                    stringBuilder.append(":");
                    stringBuilder.append(b2.a);
                    stringBuilder.append(" committed after ");
                    stringBuilder.append(System.currentTimeMillis() - l2);
                    stringBuilder.append(" ms");
                    Log.d((String)"TTPropHelper", (String)stringBuilder.toString());
                }
            }
        }

        public /* synthetic */ SharedPreferences.Editor putBoolean(String string2, boolean bl) {
            return this.a(string2, bl);
        }

        public /* synthetic */ SharedPreferences.Editor putFloat(String string2, float f2) {
            return this.a(string2, f2);
        }

        public /* synthetic */ SharedPreferences.Editor putInt(String string2, int n2) {
            return this.a(string2, n2);
        }

        public /* synthetic */ SharedPreferences.Editor putLong(String string2, long l2) {
            return this.a(string2, l2);
        }

        public /* synthetic */ SharedPreferences.Editor putString(String string2, String string3) {
            return this.a(string2, string3);
        }

        public /* synthetic */ SharedPreferences.Editor putStringSet(String string2, Set set) {
            return this.a(string2, (Set<String>)set);
        }

        public /* synthetic */ SharedPreferences.Editor remove(String string2) {
            return this.a(string2);
        }
    }

}

