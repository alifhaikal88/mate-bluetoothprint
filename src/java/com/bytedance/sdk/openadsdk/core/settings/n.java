/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.h
 *  com.safedk.android.internal.partials.PangleFilesBridge
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileOutputStream
 *  java.io.OutputStream
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Long
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Properties
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CountDownLatch
 */
package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.d;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

public abstract class n
implements d {
    private final ConcurrentHashMap<String, Object> c = new ConcurrentHashMap();
    private final Object d = new Object();
    private final Object e = new Object();
    private final CountDownLatch f = new CountDownLatch(1);
    private Properties g = new Properties();
    private volatile boolean h = false;
    private final String i;

    public n(String string) {
        this.i = string;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SetL_");
        stringBuilder.append(string);
        aa.b((h)new h(stringBuilder.toString()){

            public void run() {
                n.this.a(false);
            }
        });
    }

    static /* synthetic */ Properties a(n n2) {
        return n2.g;
    }

    static /* synthetic */ void a(n n2, Properties properties) {
        n2.a(properties);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a(Properties var1_1) {
        block12 : {
            block13 : {
                var10_3 = var2_2 = this.e;
                // MONITORENTER : var10_3
                var4_4 = this.e();
                var5_5 = null;
                var8_6 = PangleFilesBridge.fileOutputStreamCtor((File)var4_4);
                try {
                    var1_1.store((OutputStream)var8_6, null);
                    var9_7 = new Object[]{"saveToLocal: save to", var4_4.getAbsolutePath(), "success"};
                    l.a((String)"SdkSettings.Prop", (Object[])var9_7);
                }
                catch (Throwable var7_8) {
                    var5_5 = var8_6;
                    break block12;
                }
                catch (Exception var6_11) {
                    var5_5 = var8_6;
                    ** GOTO lbl-1000
                }
                com.bytedance.sdk.openadsdk.utils.h.a((Closeable)var8_6);
                break block13;
                catch (Throwable var7_9) {
                    break block12;
                }
                catch (Exception var6_12) {
                    // empty catch block
                }
lbl-1000: // 2 sources:
                {
                    l.c((String)"SdkSettings.Prop", (String)"saveToLocal: ", (Throwable)var6_13);
                    if (var5_5 == null) break block13;
                }
                com.bytedance.sdk.openadsdk.utils.h.a((Closeable)var5_5);
            }
            // MONITOREXIT : var10_3
            com.bytedance.sdk.openadsdk.core.settings.o.ak();
            return;
        }
        if (var5_5 == null) throw var7_10;
        com.bytedance.sdk.openadsdk.utils.h.a(var5_5);
        throw var7_10;
    }

    static /* synthetic */ Properties b(n n2, Properties properties) {
        n2.g = properties;
        return properties;
    }

    private void d() {
        while (!this.h) {
            try {
                this.f.await();
            }
            catch (InterruptedException interruptedException) {
                l.c((String)"SdkSettings.Prop", (String)"awaitLoadedLocked: ", (Throwable)interruptedException);
            }
        }
    }

    private File e() {
        return new File(o.a().getFilesDir(), this.i);
    }

    public float a(String string, float f2) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return f2;
        }
        this.d();
        try {
            float f3 = Float.parseFloat((String)this.g.getProperty(string, String.valueOf((float)f2)));
            return f3;
        }
        catch (NumberFormatException numberFormatException) {
            l.c((String)"SdkSettings.Prop", (String)"", (Throwable)numberFormatException);
            return f2;
        }
    }

    public int a(String string, int n2) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return n2;
        }
        this.d();
        try {
            int n3 = Integer.parseInt((String)this.g.getProperty(string, String.valueOf((int)n2)));
            return n3;
        }
        catch (NumberFormatException numberFormatException) {
            l.c((String)"SdkSettings.Prop", (String)"", (Throwable)numberFormatException);
            return n2;
        }
    }

    public long a(String string, long l2) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return l2;
        }
        this.d();
        try {
            long l3 = Long.parseLong((String)this.g.getProperty(string, String.valueOf((long)l2)));
            return l3;
        }
        catch (NumberFormatException numberFormatException) {
            l.c((String)"SdkSettings.Prop", (String)"", (Throwable)numberFormatException);
            return l2;
        }
    }

    public d.a a() {
        return new a();
    }

    public <T> T a(String string, T t2, d.b<T> b2) {
        T t3;
        if (TextUtils.isEmpty((CharSequence)string)) {
            return t2;
        }
        if (this.c.containsKey((Object)string)) {
            Object object;
            try {
                object = this.c.get((Object)string);
            }
            catch (Exception exception) {
                l.c((String)"SdkSettings.Prop", (String)"", (Throwable)exception);
                return t2;
            }
            return (T)object;
        }
        this.d();
        String string2 = this.g.getProperty(string, null);
        if (string2 == null) {
            return t2;
        }
        if (b2 != null && (t3 = b2.b(string2)) != null) {
            this.c.put((Object)string, t3);
            return t3;
        }
        return t2;
    }

    public String a(String string, String string2) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return string2;
        }
        this.d();
        return this.g.getProperty(string, string2);
    }

    /*
     * Exception decompiling
     */
    public void a(boolean var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[TRYBLOCK]], but top level block is 15[UNCONDITIONALDOLOOP]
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

    public boolean a(String string, boolean bl) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return bl;
        }
        this.d();
        try {
            boolean bl2 = Boolean.parseBoolean((String)this.g.getProperty(string, String.valueOf((boolean)bl)));
            return bl2;
        }
        catch (Exception exception) {
            l.c((String)"SdkSettings.Prop", (String)"", (Throwable)exception);
            return bl;
        }
    }

    public boolean b() {
        return this.h;
    }

    public void c() {
        File file = this.e();
        if (file.exists()) {
            file.delete();
        }
    }

    public class a
    implements d.a {
        private final Map<String, Object> b = new HashMap();
        private final Object c = new Object();

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        @Override
        public d.a a(String string) {
            Object object;
            Object object2 = object = this.c;
            synchronized (object2) {
                this.b.put((Object)string, (Object)this);
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        @Override
        public d.a a(String string, float f2) {
            Object object;
            Object object2 = object = this.c;
            synchronized (object2) {
                this.b.put((Object)string, (Object)Float.valueOf((float)f2));
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        @Override
        public d.a a(String string, int n2) {
            Object object;
            Object object2 = object = this.c;
            synchronized (object2) {
                this.b.put((Object)string, (Object)n2);
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        @Override
        public d.a a(String string, long l2) {
            Object object;
            Object object2 = object = this.c;
            synchronized (object2) {
                this.b.put((Object)string, (Object)l2);
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        @Override
        public d.a a(String string, String string2) {
            Object object;
            Object object2 = object = this.c;
            synchronized (object2) {
                this.b.put((Object)string, (Object)string2);
                return this;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        @Override
        public d.a a(String string, boolean bl) {
            Object object;
            Object object2 = object = this.c;
            synchronized (object2) {
                this.b.put((Object)string, (Object)bl);
                return this;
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
        @Override
        public void a() {
            var1_1 = new Object[2];
            var2_2 = false;
            var1_1[0] = "commit: ";
            var1_1[1] = this.b;
            l.a((String)"SdkSettings.Prop", (Object[])var1_1);
            var3_3 = new Properties();
            var14_5 = var4_4 = this.c;
            // MONITORENTER : var14_5
            var3_3.putAll((Map)n.a(n.this));
            var6_6 = this.b.entrySet().iterator();
lbl12: // 2 sources:
            do {
                if (var6_6.hasNext()) {
                    var8_7 = (Map.Entry)var6_6.next();
                    var9_8 = (String)var8_7.getKey();
                    var10_9 = var8_7.getValue();
                    if (var10_9 != this && var10_9 != null) {
                        if (var3_3.containsKey((Object)var9_8) && (var13_10 = var3_3.get((Object)var9_8)) != null && var13_10.equals(var10_9)) continue;
                        var3_3.put((Object)var9_8, (Object)String.valueOf((Object)var10_9));
                    } else {
                        if (!var3_3.containsKey((Object)var9_8)) continue;
                        var3_3.remove((Object)var9_8);
                    }
                    break;
                }
                this.b.clear();
                if (var2_2) {
                    n.a(n.this, var3_3);
                    n.b(n.this, var3_3);
                }
                // MONITOREXIT : var14_5
                return;
                break;
            } while (true);
            var2_2 = true;
            ** while (true)
        }
    }

}

