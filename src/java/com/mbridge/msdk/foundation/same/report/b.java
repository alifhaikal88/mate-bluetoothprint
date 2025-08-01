/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.report.j
 *  com.mbridge.msdk.foundation.same.report.v
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Thread
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Objects
 *  java.util.Set
 *  java.util.UUID
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.Executor
 *  java.util.concurrent.Executors
 *  java.util.concurrent.ThreadFactory
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.foundation.same.report.d;
import com.mbridge.msdk.foundation.same.report.e;
import com.mbridge.msdk.foundation.same.report.f;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.same.report.v;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public final class b
implements Serializable {
    private final String a;
    private final String b;
    private final String c;
    private final Executor d;
    private final d e;
    private final o f;
    private final long g;
    private final boolean h;
    private final ConcurrentHashMap<String, Object> i;
    private final ConcurrentHashMap<String, String> j;
    private final Context k;
    private final a l;
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final boolean q;
    private final l r;
    private String s;
    private final CampaignEx t;
    private final long u;
    private boolean v = false;
    private String w;

    public b(a a2) {
        this.l = a2;
        this.a = a2.a;
        this.b = a2.b;
        this.c = a2.c;
        this.d = a2.g;
        this.i = a2.e;
        this.j = a2.f;
        this.e = a2.h;
        this.f = a2.k;
        this.g = a2.i;
        this.h = a2.j;
        this.k = a2.l;
        this.m = a2.m;
        this.n = a2.n;
        this.o = a2.o;
        this.p = a2.p;
        this.q = a2.q;
        this.r = a2.r;
        this.t = a2.s;
        this.u = a2.t;
        this.v = a2.u;
        this.w = a2.v;
    }

    public static a a(String string2, String string3) {
        a a2 = new a(string2, string3, "", 1, 1);
        return a2;
    }

    public final a a() {
        return this.l;
    }

    public final void a(String string2) {
        this.s = string2;
    }

    public final void b() {
        Runnable runnable = new Runnable(null){
            final /* synthetic */ b b;
            {
                this.b = b4;
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final void run() {
                b b2 = this;
                if (b2 == null) {
                    aa.d("CommonReport", "reportEvent is null !!!");
                    return;
                }
                d d2 = b2.e;
                if (d2 == null) {
                    aa.d("CommonReport", "decorate is null !!!");
                    return;
                }
                o o2 = this.f;
                if (o2 == null) {
                    aa.d("CommonReport", "report is null !!!");
                    return;
                }
                try {
                    b b3;
                    com.mbridge.msdk.foundation.same.net.g.d d3 = d2.a(this);
                    if (d3 != null) {
                        o2.a(this.k, this.b, this, d3);
                        return;
                    }
                    if (MBridgeConstans.DEBUG) {
                        aa.d("CommonReport", "requestParams is null !!!");
                    }
                    if ((b3 = this.b) == null) return;
                    b3.a(this, 0, "requestParams is null");
                    return;
                }
                catch (Exception exception) {
                    b b4;
                    if (MBridgeConstans.DEBUG) {
                        aa.b("CommonReport", "report error", exception);
                    }
                    if ((b4 = this.b) == null) return;
                    b4.a(this, 0, exception.getMessage());
                }
            }
        };
        this.d.execute(runnable);
    }

    public final Executor c() {
        return this.d;
    }

    public final Context d() {
        return this.k;
    }

    public final String e() {
        return this.m;
    }

    public final String f() {
        return this.w;
    }

    public final String g() {
        return this.n;
    }

    public final String h() {
        return this.p;
    }

    public final int hashCode() {
        return this.l.hashCode();
    }

    public final String i() {
        return this.a;
    }

    public final boolean j() {
        return this.v;
    }

    public final boolean k() {
        return this.q;
    }

    public final l l() {
        return this.r;
    }

    public final ConcurrentHashMap<String, String> m() {
        return this.j;
    }

    public final long n() {
        return this.g;
    }

    public final boolean o() {
        return this.h;
    }

    public final String p() {
        return this.s;
    }

    public final long q() {
        return this.u;
    }

    public static final class a {
        private String a;
        private final String b;
        private final String c;
        private final String d;
        private final ConcurrentHashMap<String, Object> e;
        private final ConcurrentHashMap<String, String> f;
        private Executor g;
        private d h;
        private long i;
        private boolean j = false;
        private o k;
        private Context l;
        private String m = "";
        private String n = "";
        private String o = "";
        private String p = "";
        private boolean q = false;
        private l r;
        private CampaignEx s;
        private long t;
        private boolean u = false;
        private String v = "";

        public a(String string2, String string3, String string4, int n2, int n3) {
            this.a = string2;
            this.b = string3;
            this.c = TextUtils.isEmpty((CharSequence)string4) ? UUID.randomUUID().toString() : string4;
            this.t = System.currentTimeMillis();
            this.d = UUID.randomUUID().toString();
            this.e = new ConcurrentHashMap(v.a((int)n2));
            this.f = new ConcurrentHashMap(v.a((int)n3));
        }

        public final a a(long l2) {
            this.i = l2;
            this.j = true;
            return this;
        }

        public final a a(Context context) {
            this.l = context;
            return this;
        }

        public final a a(String string2) {
            this.a = string2;
            return this;
        }

        public final a a(Map<String, String> map) {
            if (map != null) {
                if (map.isEmpty()) {
                    return this;
                }
                for (Map.Entry entry : map.entrySet()) {
                    if (entry == null || TextUtils.isEmpty((CharSequence)((CharSequence)entry.getKey())) || TextUtils.isEmpty((CharSequence)((CharSequence)entry.getValue()))) continue;
                    if (((String)entry.getKey()).equals((Object)"b")) {
                        aa.d("CommonReport", (String)entry.getValue());
                    }
                    this.f.put(entry.getKey(), entry.getValue());
                }
            }
            return this;
        }

        public final a a(Executor executor) {
            this.g = executor;
            return this;
        }

        public final a a(boolean bl) {
            this.q = bl;
            return this;
        }

        public final b a() {
            if (this.g == null) {
                this.g = Executors.newSingleThreadExecutor((ThreadFactory)new ThreadFactory(){

                    public final Thread newThread(Runnable runnable) {
                        return new Thread(runnable, "mb-common-report-thread");
                    }
                });
            }
            if (this.l == null) {
                this.l = com.mbridge.msdk.foundation.controller.b.d().g();
            }
            if (this.h == null) {
                this.h = new e();
            }
            if (this.k == null) {
                int n2 = ac.a().a("e_t_l", 0);
                this.k = ac.a().a("metrics", "e_t_l", n2) == 1 ? new j() : new f();
            }
            if (this.r == null) {
                this.r = new com.mbridge.msdk.foundation.same.net.b(30000, 1);
            }
            return new b(this);
        }

        public final a b(long l2) {
            this.t = l2;
            return this;
        }

        public final a b(String string2) {
            this.m = string2;
            return this;
        }

        public final a b(boolean bl) {
            this.u = bl;
            return this;
        }

        public final a c(String string2) {
            this.v = string2;
            return this;
        }

        public final a d(String string2) {
            this.n = string2;
            return this;
        }

        public final a e(String string2) {
            this.p = string2;
            return this;
        }

        /*
         * Exception decompiling
         */
        public final boolean equals(Object var1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36.1 : ICONST_0 : trying to set 0 previously set to 1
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

        public final int hashCode() {
            Object[] arrobject = new Object[]{this.c, this.d};
            return Objects.hash((Object[])arrobject);
        }

    }

    public static interface b {
        public void a(b var1);

        public void a(b var1, int var2, String var3);
    }

}

