/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Looper
 *  android.os.Process
 *  android.os.SystemClock
 *  com.apm.insight.b.i
 *  com.apm.insight.runtime.u
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.apm.insight.b.i;
import com.apm.insight.b.k;
import com.apm.insight.runtime.g;
import com.apm.insight.runtime.u;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class h {
    public static boolean b = false;
    private static int t = 2;
    c a = new c(){};
    private int c = 0;
    private volatile int d = 0;
    private int e = 100;
    private int f = 200;
    private f g;
    private b h;
    private long i = -1L;
    private long j = -1L;
    private int k = -1;
    private long l = -1L;
    private String m;
    private String n;
    private com.apm.insight.b.e o;
    private volatile boolean p = false;
    private boolean q = false;
    private final u r;
    private volatile boolean s = false;
    private Runnable u = new Runnable(){
        private long b = 0L;
        private long c;
        private int d = -1;
        private int e = 0;
        private int f = 0;

        public void run() {
            long l2;
            long l3 = SystemClock.uptimeMillis();
            a a2 = h.this.h.a();
            if (this.d == h.this.d) {
                this.e = 1 + this.e;
            } else {
                this.e = 0;
                this.f = 0;
                this.c = l3;
            }
            this.d = h.this.d;
            int n2 = this.e;
            if (n2 > 0 && n2 - this.f >= t && this.b != 0L && l3 - this.c > 700L && h.this.s) {
                a2.f = Looper.getMainLooper().getThread().getStackTrace();
                this.f = this.e;
            }
            a2.d = h.this.s;
            a2.c = l3 - this.b - 300L;
            a2.a = l3;
            this.b = l2 = SystemClock.uptimeMillis();
            a2.b = l2 - l3;
            a2.e = h.this.d;
            h.this.r.a(h.this.u, 300L);
            h.this.h.a(a2);
        }
    };

    public h(int n2) {
        this(n2, false);
    }

    public h(int n2, boolean bl) {
        u u2;
        if (!bl && !b) {
            this.r = null;
            return;
        }
        this.r = u2 = new u("looper_monitor");
        u2.b();
        this.h = new b(300);
        u2.a(this.u, 300L);
    }

    private static long a(int n2) {
        long l2;
        l2 = 0L;
        if (n2 < 0) {
            return l2;
        }
        try {
            l2 = g.a(n2);
        }
        catch (Throwable throwable) {}
        return l2;
    }

    /*
     * Exception decompiling
     */
    public static String a(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl132 : ALOAD_0 : trying to set 0 previously set to 1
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

    private void a(int n2, long l2, String string) {
        this.a(n2, l2, string, true);
    }

    private void a(int n2, long l2, String string, boolean bl) {
        this.q = true;
        e e2 = this.g.a(n2);
        e2.f = l2 - this.i;
        if (bl) {
            long l3 = SystemClock.currentThreadTimeMillis();
            e2.g = l3 - this.l;
            this.l = l3;
        } else {
            e2.g = -1L;
        }
        e2.e = this.c;
        e2.h = string;
        e2.i = this.m;
        e2.a = this.i;
        e2.b = l2;
        e2.c = this.j;
        this.g.a(e2);
        this.c = 0;
        this.i = l2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void a(boolean var1_1, long var2_2) {
        block5 : {
            block6 : {
                block7 : {
                    block8 : {
                        this.d = var4_3 = 1 + this.d;
                        this.d = var4_3 & 65535;
                        this.q = false;
                        if (this.i < 0L) {
                            this.i = var2_2;
                        }
                        if (this.j < 0L) {
                            this.j = var2_2;
                        }
                        if (this.k < 0) {
                            this.k = Process.myTid();
                            this.l = SystemClock.currentThreadTimeMillis();
                        }
                        if ((var5_4 = var2_2 - this.i) <= (long)(var7_5 = this.f)) break block5;
                        var8_6 = this.j;
                        if (var2_2 - var8_6 <= (long)var7_5) break block6;
                        if (!var1_1) break block7;
                        if (this.c != 0) break block8;
                        this.a(1, var2_2, "no message running");
                        break block5;
                    }
                    this.a(9, var8_6, this.m);
                    var12_7 = 1;
                    var13_8 = "no message running";
                    var14_9 = false;
                    ** GOTO lbl29
                }
                if (this.c == 0) {
                    var12_7 = 8;
                    var13_8 = this.n;
                    var14_9 = true;
lbl29: // 2 sources:
                    var11_10 = this;
                } else {
                    var10_11 = this.m;
                    var11_10 = this;
                    var11_10.a(9, var8_6, var10_11, false);
                    var12_7 = 8;
                    var13_8 = this.n;
                    var14_9 = true;
                }
                var11_10.a(var12_7, var2_2, var13_8, var14_9);
                break block5;
            }
            this.a(9, var2_2, this.n);
        }
        this.j = var2_2;
    }

    private void e() {
        this.e = 100;
        this.f = 300;
    }

    static /* synthetic */ int f(h h2) {
        int n2 = h2.c;
        h2.c = n2 + 1;
        return n2;
    }

    public e a(long l2) {
        e e2 = new e();
        e2.h = this.n;
        e2.i = this.m;
        e2.f = l2 - this.j;
        e2.g = h.a(this.k) - this.l;
        e2.e = this.c;
        return e2;
    }

    public void a() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.e();
        this.g = new f(this.e);
        this.o = new com.apm.insight.b.e(){

            @Override
            public void a(String string) {
                h.this.s = true;
                h.this.n = string;
                super.a(string);
                h.this.a(true, com.apm.insight.b.e.a);
            }

            @Override
            public boolean a() {
                return true;
            }

            @Override
            public void b(String string) {
                super.b(string);
                h.f(h.this);
                h.this.a(false, com.apm.insight.b.e.a);
                h h2 = h.this;
                h2.m = h2.n;
                h.this.n = "no message running";
                h.this.s = false;
            }
        };
        i.a();
        i.a((com.apm.insight.b.e)this.o);
        k.a(k.a());
    }

    void b() {
        this.a();
    }

    /*
     * Exception decompiling
     */
    public JSONArray c() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl38.1 : ALOAD_1 : trying to set 0 previously set to 1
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

    private static class a {
        long a;
        long b;
        long c;
        boolean d;
        int e;
        StackTraceElement[] f;

        private a() {
        }

        void a() {
            this.a = -1L;
            this.b = -1L;
            this.c = -1L;
            this.e = -1;
            this.f = null;
        }
    }

    private static class b {
        final int a;
        a b;
        final List<a> c;
        private int d = 0;

        public b(int n2) {
            this.a = n2;
            this.c = new ArrayList(n2);
        }

        a a() {
            a a2 = this.b;
            if (a2 != null) {
                this.b = null;
                return a2;
            }
            return new a();
        }

        void a(a a2) {
            int n2;
            int n3;
            int n4 = this.c.size();
            if (n4 < (n2 = this.a)) {
                this.c.add((Object)a2);
                n3 = this.c.size();
            } else {
                int n5;
                this.d = n5 = this.d % n2;
                a a3 = (a)this.c.set(n5, (Object)a2);
                a3.a();
                this.b = a3;
                n3 = 1 + this.d;
            }
            this.d = n3;
        }
    }

    public static interface c {
    }

    public static class d {
        long a;
        long b;
        long c;
        long d;
        long e;
    }

    public static class e {
        public long a;
        long b;
        long c;
        int d;
        int e;
        long f;
        long g;
        String h;
        public String i;
        String j;
        d k;

        private void a(JSONObject jSONObject) {
            jSONObject.put("block_uuid", (Object)this.j);
            jSONObject.put("sblock_uuid", (Object)this.j);
            boolean bl = this.k != null;
            jSONObject.put("belong_frame", bl);
            d d2 = this.k;
            if (d2 != null) {
                jSONObject.put("vsyncDelayTime", this.c - d2.a / 1000000L);
                jSONObject.put("doFrameTime", this.k.b / 1000000L - this.c);
                jSONObject.put("inputHandlingTime", this.k.c / 1000000L - this.k.b / 1000000L);
                jSONObject.put("animationsTime", this.k.d / 1000000L - this.k.c / 1000000L);
                jSONObject.put("performTraversalsTime", this.k.e / 1000000L - this.k.d / 1000000L);
                jSONObject.put("drawTime", this.b - this.k.e / 1000000L);
            }
        }

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("msg", (Object)h.a(this.h));
                jSONObject.put("cpuDuration", this.g);
                jSONObject.put("duration", this.f);
                jSONObject.put("type", this.d);
                jSONObject.put("count", this.e);
                jSONObject.put("messageCount", this.e);
                jSONObject.put("lastDuration", this.b - this.c);
                jSONObject.put("start", this.a);
                jSONObject.put("end", this.b);
                this.a(jSONObject);
                return jSONObject;
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
                return jSONObject;
            }
        }

        void b() {
            this.d = -1;
            this.e = -1;
            this.f = -1L;
            this.h = null;
            this.j = null;
            this.k = null;
            this.i = null;
        }
    }

    private static class f {
        int a;
        int b;
        e c;
        List<e> d = new ArrayList();

        f(int n2) {
            this.a = n2;
        }

        e a(int n2) {
            e e2 = this.c;
            if (e2 != null) {
                e2.d = n2;
                e e3 = this.c;
                this.c = null;
                return e3;
            }
            e e4 = new e();
            e4.d = n2;
            return e4;
        }

        List<e> a() {
            ArrayList arrayList;
            arrayList = new ArrayList();
            int n2 = this.d.size();
            int n3 = this.a;
            if (n2 == n3) {
                int n4 = this.b;
                do {
                    int n5 = this.d.size();
                    if (n4 >= n5) break;
                    arrayList.add((Object)((e)this.d.get(n4)));
                    ++n4;
                } while (true);
                for (int i2 = 0; i2 < -1 + this.b; ++i2) {
                    arrayList.add((Object)((e)this.d.get(i2)));
                }
            } else {
                for (int i3 = 0; i3 < this.d.size(); ++i3) {
                    arrayList.add(this.d.get(i3));
                }
            }
            return arrayList;
        }

        void a(e e2) {
            int n2;
            int n3;
            int n4 = this.d.size();
            if (n4 < (n2 = this.a)) {
                this.d.add((Object)e2);
                n3 = this.d.size();
            } else {
                int n5;
                this.b = n5 = this.b % n2;
                e e3 = (e)this.d.set(n5, (Object)e2);
                e3.b();
                this.c = e3;
                n3 = 1 + this.b;
            }
            this.b = n3;
        }
    }

}

