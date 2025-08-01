/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.util.Log
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.io.UnsupportedEncodingException
 *  java.lang.Boolean
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.net.URLEncoder
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.applovin.impl.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.applovin.impl.sdk.n;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class f {
    private static final int a = (int)TimeUnit.SECONDS.toMillis(30L);
    private static final f m = new f();
    private final AtomicLong b = new AtomicLong(0L);
    private Handler c;
    private final HandlerThread d = new HandlerThread("applovin-anr-detector");
    private Handler e;
    private final AtomicBoolean f = new AtomicBoolean();
    private final AtomicBoolean g = new AtomicBoolean();
    private n h;
    private Thread i;
    private long j = TimeUnit.SECONDS.toMillis(4L);
    private long k = TimeUnit.SECONDS.toMillis(3L);
    private long l = TimeUnit.SECONDS.toMillis(3L);

    private f() {
    }

    private static String a(String string) {
        try {
            String string2 = URLEncoder.encode((String)string, (String)"UTF-8");
            return string2;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            return "";
        }
    }

    private void a() {
        if (this.g.get()) {
            this.f.set(true);
        }
    }

    public static void a(n n2) {
        if (n2 != null) {
            if (n2.a(com.applovin.impl.sdk.c.b.eP).booleanValue()) {
                m.b(n2);
                return;
            }
            m.a();
        }
    }

    private void b() {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection)this.c().openConnection();
            httpURLConnection.setConnectTimeout(a);
            httpURLConnection.setReadTimeout(a);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoOutput(false);
            int n2 = httpURLConnection.getResponseCode();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ANR reported with code ");
            stringBuilder.append(n2);
            Log.d((String)"applovin-anr-detector", (String)stringBuilder.toString());
            return;
        }
        catch (Throwable throwable) {
            Log.w((String)"applovin-anr-detector", (String)"Failed to report ANR", (Throwable)throwable);
            return;
        }
    }

    private void b(n n2) {
        if (this.g.compareAndSet(false, true)) {
            this.h = n2;
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    f.this.i = Thread.currentThread();
                }
            });
            this.j = n2.a(com.applovin.impl.sdk.c.b.eQ);
            this.k = n2.a(com.applovin.impl.sdk.c.b.eR);
            this.l = n2.a(com.applovin.impl.sdk.c.b.eS);
            this.c = new Handler(n2.L().getMainLooper());
            this.d.start();
            this.c.post((Runnable)new b());
            this.e = new Handler(this.d.getLooper());
            this.e.postDelayed((Runnable)new a(), this.l / 2L);
        }
    }

    /*
     * Exception decompiling
     */
    private URL c() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23 : ACONST_NULL : trying to set 1 previously set to 0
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

    private class a
    implements Runnable {
        private a() {
        }

        public void run() {
            if (!f.this.f.get()) {
                long l2 = System.currentTimeMillis() - f.this.b.get();
                if (l2 < 0L || l2 > f.this.j) {
                    f.this.a();
                    f.this.b();
                }
                f.this.e.postDelayed((Runnable)this, f.this.l);
            }
        }
    }

    private class b
    implements Runnable {
        private b() {
        }

        public void run() {
            if (!f.this.f.get()) {
                f.this.b.set(System.currentTimeMillis());
                f.this.c.postDelayed((Runnable)this, f.this.k);
            }
        }
    }

}

