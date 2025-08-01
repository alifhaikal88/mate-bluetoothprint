/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.HandlerThread
 *  android.os.Looper
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.util.Locale
 */
package com.pgl.ssdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.pgl.ssdk.k;
import java.net.HttpURLConnection;
import java.util.Locale;

public abstract class l {
    private String a;
    public String b = "";
    private int c;
    private int d;
    private byte[] e;
    private int f = -1;
    private byte[] g = null;
    private int h = 10000;
    private int i = 2;
    private int j = 0;
    private boolean k = false;
    private HandlerThread l;
    private Handler m;
    private boolean n = false;
    private HttpURLConnection o = null;

    public l(Context context, String string) {
        if (string == null || string.length() <= 0) {
            string = "";
        }
        this.a = string;
    }

    static /* synthetic */ int a(l l2) {
        return l2.j;
    }

    static /* synthetic */ int a(l l2, int n2) {
        l2.j = n2;
        return n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(int n2) {
        String string = n2 != 1 ? (n2 != 2 ? "" : "application/octet-stream") : "application/json; charset=utf-8";
        if (string.length() > 0) {
            this.o.addRequestProperty("Content-Type", string);
        }
        HttpURLConnection httpURLConnection = this.o;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sessionid=");
        stringBuilder.append(this.a);
        httpURLConnection.addRequestProperty("Cookie", stringBuilder.toString());
        try {
            StringBuilder stringBuilder2;
            String string2;
            HttpURLConnection httpURLConnection2;
            String string3 = Locale.getDefault().getLanguage();
            boolean bl = string3.equalsIgnoreCase("zh");
            if (bl) {
                httpURLConnection2 = this.o;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(Locale.getDefault().toString());
                stringBuilder2.append(",");
                stringBuilder2.append(string3);
                string2 = ";q=0.9";
            } else {
                httpURLConnection2 = this.o;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(Locale.getDefault().toString());
                stringBuilder2.append(",");
                stringBuilder2.append(string3);
                string2 = ";q=0.9,en-US;q=0.6,en;q=0.4";
            }
            stringBuilder2.append(string2);
            String string4 = stringBuilder2.toString();
            httpURLConnection2.addRequestProperty("Accept-Language", string4);
            return;
        }
        catch (Throwable throwable) {}
    }

    /*
     * Exception decompiling
     */
    private boolean a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl208 : ILOAD : trying to set 1 previously set to 0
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

    static /* synthetic */ boolean a(l l2, boolean bl) {
        l2.k = bl;
        return bl;
    }

    static /* synthetic */ int b(l l2) {
        int n2 = l2.j;
        l2.j = n2 + 1;
        return n2;
    }

    static /* synthetic */ int c(l l2) {
        return l2.i;
    }

    static /* synthetic */ HandlerThread d(l l2) {
        return l2.l;
    }

    static /* synthetic */ boolean e(l l2) {
        return l2.a();
    }

    static /* synthetic */ int f(l l2) {
        return l2.h;
    }

    static /* synthetic */ Handler g(l l2) {
        return l2.m;
    }

    public void a(int n2, int n3, byte[] arrby) {
        Handler handler;
        HandlerThread handlerThread;
        if (this.k) {
            return;
        }
        this.c = n2;
        this.d = n3;
        this.e = arrby;
        this.k = true;
        this.j = 0;
        this.l = handlerThread = new HandlerThread("request");
        handlerThread.start();
        this.m = handler = new Handler(this.l.getLooper(), (Handler.Callback)new k(this));
        handler.sendEmptyMessage(1);
    }
}

