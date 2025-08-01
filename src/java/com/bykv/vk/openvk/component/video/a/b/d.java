/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Process
 *  android.text.TextUtils
 *  android.util.Log
 *  android.util.SparseArray
 *  com.bykv.vk.openvk.component.video.a.b.a.a
 *  com.bykv.vk.openvk.component.video.a.b.a.b
 *  com.bykv.vk.openvk.component.video.a.b.a.c
 *  com.bykv.vk.openvk.component.video.a.b.b.b
 *  com.bykv.vk.openvk.component.video.a.b.b.c
 *  com.bykv.vk.openvk.component.video.a.b.c
 *  com.bykv.vk.openvk.component.video.a.b.f
 *  com.bykv.vk.openvk.component.video.a.b.i
 *  com.bykv.vk.openvk.component.video.a.b.i$b
 *  com.bykv.vk.openvk.component.video.a.b.l
 *  com.bykv.vk.openvk.component.video.api.f.b
 *  com.bytedance.sdk.component.g.h
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.IllegalStateException
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.LinkedBlockingDeque
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 */
package com.bykv.vk.openvk.component.video.a.b;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.bykv.vk.openvk.component.video.a.b.b;
import com.bykv.vk.openvk.component.video.a.b.b.c;
import com.bykv.vk.openvk.component.video.a.b.e;
import com.bykv.vk.openvk.component.video.a.b.f;
import com.bykv.vk.openvk.component.video.a.b.i;
import com.bykv.vk.openvk.component.video.a.b.l;
import com.bytedance.sdk.component.g.h;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class d {
    private static volatile d e;
    private volatile int a = 163840;
    private final SparseArray<Map<String, com.bykv.vk.openvk.component.video.a.b.b>> b;
    private final b<Runnable> c;
    private final ExecutorService d;
    private volatile c f;
    private volatile com.bykv.vk.openvk.component.video.a.b.a.c g;
    private volatile com.bykv.vk.openvk.component.video.a.b.a.b h;
    private final HashSet<a> i;
    private final b.b j;
    private volatile com.bykv.vk.openvk.component.video.a.b.c k;
    private volatile com.bykv.vk.openvk.component.video.a.b.c l;
    private volatile String m;
    private volatile boolean n;

    private d() {
        ExecutorService executorService;
        SparseArray sparseArray;
        this.b = sparseArray = new SparseArray(2);
        this.i = new HashSet();
        this.j = new b.b(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Converted monitor instructions to comments
             * Lifted jumps to return sites
             */
            @Override
            public void a(com.bykv.vk.openvk.component.video.a.b.b b2) {
                SparseArray sparseArray;
                int n2 = b2.f();
                SparseArray sparseArray2 = sparseArray = d.this.b;
                // MONITORENTER : sparseArray2
                Map map = (Map)d.this.b.get(n2);
                if (map != null) {
                    map.remove((Object)b2.h);
                }
                // MONITOREXIT : sparseArray2
                if (!e.c) return;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("afterExecute, key: ");
                stringBuilder.append(b2.h);
                Log.d((String)"TAG_PROXY_Preloader", (String)stringBuilder.toString());
            }
        };
        b<Runnable> b2 = new b<Runnable>();
        this.c = b2;
        this.d = executorService = d.a(b2);
        b2.a((ThreadPoolExecutor)executorService);
        sparseArray.put(0, (Object)new HashMap());
        sparseArray.put(1, (Object)new HashMap());
    }

    private static ExecutorService a(final b<Runnable> b2) {
        int n2 = com.bykv.vk.openvk.component.video.a.c.a.a();
        int n3 = n2 < 1 ? 1 : (n2 > 4 ? 4 : n2);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, n3, 60L, TimeUnit.SECONDS, b2, new ThreadFactory(){

            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable){

                    public void run() {
                        try {
                            Process.setThreadPriority((int)10);
                        }
                        catch (Throwable throwable) {
                            throwable.printStackTrace();
                        }
                        super.run();
                    }
                };
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("csj_video_preload_");
                stringBuilder.append(thread.getId());
                thread.setName(stringBuilder.toString());
                thread.setDaemon(true);
                if (e.c) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("new preload thead: ");
                    stringBuilder2.append(thread.getName());
                    Log.i((String)"TAG_PROXY_Preloader", (String)stringBuilder2.toString());
                }
                return thread;
            }

        }, new RejectedExecutionHandler(){

            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                try {
                    b2.offerFirst((Object)runnable);
                    if (e.c) {
                        Log.i((String)"TAG_PROXY_TT", (String)"task rejected in preloader, put first!!!");
                        return;
                    }
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }
        });
        return threadPoolExecutor;
    }

    static /* synthetic */ b b(d d2) {
        return d2.c;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static d c() {
        if (e != null) return e;
        Class<d> class_ = d.class;
        synchronized (d.class) {
            if (e != null) return e;
            e = new d();
            // ** MonitorExit[var1] (shouldn't be in output)
            return e;
        }
    }

    com.bykv.vk.openvk.component.video.a.b.c a() {
        return this.k;
    }

    public void a(int n2) {
        if (n2 > 0) {
            this.a = n2;
        }
        if (e.c) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MaxPreloadSize: ");
            stringBuilder.append(n2);
            Log.i((String)"TAG_PROXY_Preloader", (String)stringBuilder.toString());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void a(long l2, long l3, long l4) {
        d d2 = this;
        // MONITORENTER : d2
        // MONITOREXIT : d2
    }

    void a(com.bykv.vk.openvk.component.video.a.b.a.c c2) {
        this.g = c2;
    }

    void a(c c2) {
        this.f = c2;
    }

    public void a(String string2) {
        this.a(false, false, string2);
    }

    /*
     * Exception decompiling
     */
    void a(boolean var1_1, String var2_2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[TRYBLOCK]], but top level block is 13[UNCONDITIONALDOLOOP]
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public /* varargs */ void a(boolean bl, boolean bl2, int n2, String string2, Map<String, String> map, String ... arrstring) {
        a a2;
        c c2;
        String string3;
        int n3;
        Map map2;
        com.bykv.vk.openvk.component.video.a.b.a.b b2;
        ArrayList arrayList;
        block22 : {
            int n4;
            List<i.b> list;
            block23 : {
                block21 : {
                    SparseArray<Map<String, com.bykv.vk.openvk.component.video.a.b.b>> sparseArray;
                    if (e.c) {
                        Log.d((String)"TAG_PROXY_Preloader", (String)"preload start \uff01\uff01\uff01\uff01");
                    }
                    Object object = bl ? this.h : this.g;
                    b2 = object;
                    c2 = this.f;
                    if (b2 == null || c2 == null) break block21;
                    if (TextUtils.isEmpty((CharSequence)string2)) return;
                    if (arrstring == null) return;
                    if (arrstring.length <= 0) {
                        return;
                    }
                    int n5 = n2 <= 0 ? this.a : n2;
                    string3 = bl2 ? string2 : com.bykv.vk.openvk.component.video.api.f.b.a((String)string2);
                    File file = b2.d(string3);
                    if (file != null && file.length() >= (long)n5) {
                        if (!e.c) return;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("no need preload, file size: ");
                        stringBuilder.append(file.length());
                        stringBuilder.append(", need preload size: ");
                        stringBuilder.append(n5);
                        Log.i((String)"TAG_PROXY_Preloader", (String)stringBuilder.toString());
                        return;
                    }
                    if (f.a().a(com.bykv.vk.openvk.component.video.a.b.b.b.a((boolean)bl), string3)) {
                        if (!e.c) return;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("has running proxy task, skip preload for key: ");
                        stringBuilder.append(string2);
                        Log.w((String)"TAG_PROXY_Preloader", (String)stringBuilder.toString());
                        return;
                    }
                    SparseArray<Map<String, com.bykv.vk.openvk.component.video.a.b.b>> sparseArray2 = sparseArray = this.b;
                    // MONITORENTER : sparseArray2
                    SparseArray<Map<String, com.bykv.vk.openvk.component.video.a.b.b>> sparseArray3 = this.b;
                    int n6 = bl ? 1 : 0;
                    map2 = (Map)sparseArray3.get(n6);
                    if (map2.containsKey((Object)string3)) {
                        // MONITOREXIT : sparseArray2
                        return;
                    }
                    int n7 = n5;
                    n3 = n5;
                    a2 = new a(bl, bl2, n7, string2, map, arrstring);
                    String string4 = this.m;
                    if (string4 != null) {
                        int n8 = e.h;
                        if (n8 == 3) {
                            HashSet<a> hashSet;
                            HashSet<a> hashSet2 = hashSet = this.i;
                            // MONITORENTER : hashSet2
                            this.i.add((Object)a2);
                            // MONITOREXIT : hashSet2
                            if (e.c) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("cancel preload: ");
                                stringBuilder.append(string2);
                                stringBuilder.append(", add to pending queue");
                                Log.w((String)"TAG_PROXY_Preloader", (String)stringBuilder.toString());
                            }
                            // MONITOREXIT : sparseArray2
                            return;
                        }
                        if (n8 == 2) {
                            if (e.c) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("cancel preload: ");
                                stringBuilder.append(string2);
                                Log.w((String)"TAG_PROXY_Preloader", (String)stringBuilder.toString());
                            }
                            // MONITOREXIT : sparseArray2
                            return;
                        }
                        if (n8 == 1 && this.n == bl && string4.equals((Object)string3)) {
                            if (e.c) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("cancel preload: ");
                                stringBuilder.append(string2);
                                stringBuilder.append(", it is playing");
                                Log.w((String)"TAG_PROXY_Preloader", (String)stringBuilder.toString());
                            }
                            // MONITOREXIT : sparseArray2
                            return;
                        }
                    }
                    list = com.bykv.vk.openvk.component.video.a.c.a.a(com.bykv.vk.openvk.component.video.a.c.a.a(map));
                    arrayList = null;
                    if (list == null) break block22;
                    arrayList = new ArrayList(list.size());
                    n4 = list.size();
                    break block23;
                }
                if (!e.c) return;
                Log.e((String)"TAG_PROXY_Preloader", (String)"cache or videoProxyDB null in Preloader!!!");
                return;
            }
            for (int i2 = 0; i2 < n4; ++i2) {
                i.b b3 = (i.b)list.get(i2);
                if (b3 == null) continue;
                arrayList.add((Object)new i.b(b3.a, b3.b));
            }
        }
        com.bykv.vk.openvk.component.video.a.b.b b4 = new b.a().a((com.bykv.vk.openvk.component.video.a.b.a.a)b2).a(c2).a(string2).b(string3).a(new l(com.bykv.vk.openvk.component.video.a.c.a.a(arrstring))).a((List<i.b>)arrayList).a(n3).a(this.j).a(a2).a();
        map2.put((Object)string3, (Object)b4);
        // MONITOREXIT : sparseArray2
        this.d.execute((Runnable)b4);
    }

    public /* varargs */ void a(boolean bl, boolean bl2, int n2, String string2, String ... arrstring) {
        this.a(bl, bl2, n2, string2, (Map<String, String>)null, arrstring);
    }

    public void a(final boolean bl, final boolean bl2, final String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        h h2 = new h("cancel b b S"){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                SparseArray sparseArray;
                com.bykv.vk.openvk.component.video.a.b.b b2;
                SparseArray sparseArray2 = sparseArray = d.this.b;
                synchronized (sparseArray2) {
                    Map map = (Map)d.this.b.get(com.bykv.vk.openvk.component.video.a.b.b.b.a((boolean)bl));
                    if (map == null) return;
                    String string22 = bl2 ? string2 : com.bykv.vk.openvk.component.video.api.f.b.a((String)string2);
                    b2 = (com.bykv.vk.openvk.component.video.a.b.b)((Object)map.remove((Object)string22));
                }
                if (b2 == null) return;
                b2.a();
            }
        };
        com.bykv.vk.openvk.component.video.a.c.a.a(h2);
    }

    com.bykv.vk.openvk.component.video.a.b.c b() {
        return this.l;
    }

    public void d() {
        com.bykv.vk.openvk.component.video.a.c.a.a(new h("cancelAll"){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 4[UNCONDITIONALDOLOOP]
                // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
                // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
                // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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
        });
    }

    private static final class a {
        final boolean a;
        final boolean b;
        final int c;
        final String d;
        final Map<String, String> e;
        final String[] f;

        a(boolean bl, boolean bl2, int n2, String string2, Map<String, String> map, String[] arrstring) {
            this.a = bl;
            this.b = bl2;
            this.c = n2;
            this.d = string2;
            this.e = map;
            this.f = arrstring;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                a a2 = (a)object;
                if (this.a != a2.a) {
                    return false;
                }
                if (this.b != a2.b) {
                    return false;
                }
                if (this.c != a2.c) {
                    return false;
                }
                return this.d.equals((Object)a2.d);
            }
            return false;
        }

        public int hashCode() {
            return 31 * (31 * (31 * this.a + this.b) + this.c) + this.d.hashCode();
        }
    }

    private static final class b<T>
    extends LinkedBlockingDeque<T> {
        private ThreadPoolExecutor a;

        private b() {
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void a(ThreadPoolExecutor threadPoolExecutor) {
            b b2 = this;
            synchronized (b2) {
                if (this.a != null) {
                    throw new IllegalStateException("You can only call setExecutor() once!");
                }
                if (threadPoolExecutor != null) {
                    this.a = threadPoolExecutor;
                    return;
                }
                throw new NullPointerException("executor argument can't be null!");
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public boolean offer(T t2) {
            b b2 = this;
            synchronized (b2) {
                int n2 = this.a.getPoolSize();
                int n3 = this.a.getActiveCount();
                int n4 = this.a.getMaximumPoolSize();
                if (n3 >= n2 && n2 < n4) {
                    if (e.c) {
                        Log.i((String)"TAG_PROXY_TT", (String)"create new preloader thread");
                    }
                    return false;
                }
                return this.offerFirst(t2);
            }
        }
    }

}

