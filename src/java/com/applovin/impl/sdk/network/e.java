/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  androidx.core.util.Consumer
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  java.io.IOException
 *  java.lang.Comparable
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.Executor
 *  java.util.concurrent.PriorityBlockingQueue
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.applovin.impl.sdk.network;

import androidx.core.util.Consumer;
import com.applovin.impl.sdk.o;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

class e {
    private final PriorityBlockingQueue<b> a = new PriorityBlockingQueue();
    private final o b;

    e(o o2) {
        this.b = o2;
    }

    void a() {
        for (int i2 = 0; i2 < (Integer)this.b.a(com.applovin.impl.sdk.c.b.av); ++i2) {
            new a((BlockingQueue)this.a, i2, this.b).start();
        }
    }

    void a(b b2) {
        if (b2 != null) {
            this.a.add((Object)b2);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }

    static class a
    extends Thread {
        private final BlockingQueue<b> a;
        private final o b;

        private a(BlockingQueue<b> blockingQueue, int n2, o o2) {
            super("AppLovinSdk:network");
            if (blockingQueue != null) {
                if (o2 != null) {
                    this.a = blockingQueue;
                    this.b = o2;
                    this.setPriority(((Integer)o2.a(com.applovin.impl.sdk.c.b.gF)).intValue());
                    return;
                }
                throw new IllegalArgumentException("No sdk specified");
            }
            throw new IllegalArgumentException("No request queue specified");
        }

        private void a() throws InterruptedException {
            this.a((b)this.a.take());
        }

        /*
         * Exception decompiling
         */
        private void a(b var1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl123 : ACONST_NULL : trying to set 1 previously set to 0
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

        private HttpURLConnection b(b b2) throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(b2.b).openConnection();
            httpURLConnection.setRequestMethod(b2.c);
            httpURLConnection.setConnectTimeout(b2.f);
            httpURLConnection.setReadTimeout(b2.f);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!b2.d.isEmpty()) {
                for (Map.Entry entry : b2.d.entrySet()) {
                    httpURLConnection.setRequestProperty((String)entry.getKey(), (String)entry.getValue());
                }
            }
            return httpURLConnection;
        }

        /*
         * Exception decompiling
         */
        public void run() {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl3 : FAKE_TRY : trying to set 1 previously set to 0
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

    }

    static class b
    implements Comparable<b> {
        private static final AtomicInteger a = new AtomicInteger();
        private final String b;
        private final String c;
        private final Map<String, String> d;
        private final byte[] e;
        private final int f;
        private final Consumer<c> g;
        private final Executor h;
        private final int i;

        private b(a a2) {
            this.b = a2.a;
            this.c = a2.b;
            Map map = a2.c != null ? a2.c : Collections.emptyMap();
            this.d = map;
            this.e = a2.d;
            this.f = a2.e;
            this.g = a2.f;
            this.h = a2.g;
            this.i = a.incrementAndGet();
        }

        static /* synthetic */ byte[] b(b b2) {
            return b2.e;
        }

        static /* synthetic */ Executor d(b b2) {
            return b2.h;
        }

        public int a(b b2) {
            return this.i - b2.i;
        }

        public /* synthetic */ int compareTo(Object object) {
            return this.a((b)object);
        }

        static class a {
            private String a;
            private String b;
            private Map<String, String> c = new HashMap();
            private byte[] d;
            private int e;
            private Consumer<c> f;
            private Executor g;

            a() {
            }

            a a(int n2) {
                this.e = n2;
                return this;
            }

            a a(Consumer<c> consumer) {
                this.f = consumer;
                return this;
            }

            a a(String string) {
                this.a = string;
                return this;
            }

            a a(String string, String string2) {
                this.c.put((Object)string, (Object)string2);
                return this;
            }

            a a(Map<String, String> hashMap) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                this.c = hashMap;
                return this;
            }

            a a(Executor executor) {
                this.g = executor;
                return this;
            }

            a a(byte[] arrby) {
                this.d = arrby;
                return this;
            }

            b a() {
                return new b(this);
            }

            a b(String string) {
                this.b = string;
                return this;
            }
        }

    }

    static class c {
        private final int a;
        private final byte[] b;
        private final byte[] c;
        private final long d;
        private final Throwable e;

        private c(a a2) {
            this.a = a2.a;
            this.b = a2.b;
            this.c = a2.c;
            this.d = a2.d;
            this.e = a2.e;
        }

        static a e() {
            return new a();
        }

        int a() throws Throwable {
            Throwable throwable = this.e;
            if (throwable == null) {
                return this.a;
            }
            throw throwable;
        }

        byte[] b() throws Throwable {
            Throwable throwable = this.e;
            if (throwable == null) {
                return this.b;
            }
            throw throwable;
        }

        byte[] c() {
            return this.c;
        }

        long d() {
            return this.d;
        }

        static class a {
            private int a;
            private byte[] b;
            private byte[] c;
            private long d;
            private Throwable e;

            a() {
            }

            a a(int n2) {
                this.a = n2;
                return this;
            }

            a a(long l2) {
                this.d = l2;
                return this;
            }

            a a(Throwable throwable) {
                this.e = throwable;
                return this;
            }

            a a(byte[] arrby) {
                this.b = arrby;
                return this;
            }

            c a() {
                return new c(this);
            }

            a b(byte[] arrby) {
                this.c = arrby;
                return this;
            }
        }

    }

}

