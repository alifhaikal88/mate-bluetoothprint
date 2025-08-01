/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.AssetManager
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.v0
 *  com.safedk.android.internal.partials.AdColonyFilesBridge
 *  com.safedk.android.internal.partials.AdColonyNetworkBridge
 *  java.io.ByteArrayOutputStream
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.io.PrintStream
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.nio.charset.Charset
 *  java.util.List
 *  java.util.Map
 */
package com.adcolony.sdk;

import android.content.Context;
import android.content.res.AssetManager;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.g;
import com.adcolony.sdk.h;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.v0;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import com.safedk.android.internal.partials.AdColonyNetworkBridge;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;

class s
implements Runnable {
    private HttpURLConnection a;
    private InputStream b;
    private h0 c;
    private a d;
    private g e = null;
    private String f;
    private int g = 0;
    private boolean h = false;
    private Map<String, List<String>> i;
    private String j = "";
    private String k = "";
    String l = "";
    String m = "";
    boolean n;
    int o;
    int p;

    s(h0 h02, a a2) {
        this.c = h02;
        this.d = a2;
    }

    /*
     * Exception decompiling
     */
    private void a(InputStream var1_1, OutputStream var2_2) throws Exception {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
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

    private void a(String string2, String string3) {
        try {
            String string4 = string3.substring(0, 1 + string3.lastIndexOf("/"));
            if (!(string3.equals((Object)"") || string4.equals((Object)com.adcolony.sdk.a.b().z().d()) || new File(string2).renameTo(new File(string3)))) {
                new e0.a().a("Moving of ").a(string2).a(" failed.").a(e0.g);
                return;
            }
        }
        catch (Exception exception) {
            new e0.a().a("Exception: ").a(exception.toString()).a(e0.h);
            exception.printStackTrace();
        }
    }

    private boolean c() throws IOException {
        int n2;
        f1 f12 = this.c.a();
        String string2 = c0.h((f1)f12, (String)"content_type");
        String string3 = c0.h((f1)f12, (String)"content");
        f1 f13 = f12.n("dictionaries");
        f1 f14 = f12.n("dictionaries_mapping");
        this.l = c0.h((f1)f12, (String)"url");
        if (f13 != null) {
            g.a((Map<String, String>)f13.f());
        }
        if (com.adcolony.sdk.a.b().H() && f14 != null) {
            this.e = g.a(c0.i((f1)f14, (String)"request"), c0.i((f1)f14, (String)"response"));
        }
        String string4 = c0.h((f1)f12, (String)"user_agent");
        int n3 = c0.a((f1)f12, (String)"read_timeout", (int)60000);
        int n4 = c0.a((f1)f12, (String)"connect_timeout", (int)60000);
        boolean bl = c0.b((f1)f12, (String)"no_redirect");
        this.l = c0.h((f1)f12, (String)"url");
        this.j = c0.h((f1)f12, (String)"filepath");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(com.adcolony.sdk.a.b().z().d());
        String string5 = this.j;
        int n5 = string5.lastIndexOf("/");
        boolean bl2 = true;
        stringBuilder.append(string5.substring(n5 + bl2));
        this.k = stringBuilder.toString();
        this.f = c0.h((f1)f12, (String)"encoding");
        this.g = n2 = c0.a((f1)f12, (String)"max_size", (int)0);
        boolean bl3 = n2 != 0;
        this.h = bl3;
        this.o = 0;
        this.b = null;
        this.a = null;
        this.i = null;
        if (this.l.startsWith("file://")) {
            if (this.l.startsWith("file:///android_asset/")) {
                Context context = com.adcolony.sdk.a.a();
                if (context != null) {
                    this.b = context.getAssets().open(this.l.substring(22));
                }
            } else {
                this.b = AdColonyFilesBridge.fileInputStreamCtor((String)this.l.substring(7));
            }
        } else {
            HttpURLConnection httpURLConnection;
            this.a = httpURLConnection = (HttpURLConnection)new URL(this.l).openConnection();
            httpURLConnection.setReadTimeout(n3);
            this.a.setConnectTimeout(n4);
            this.a.setInstanceFollowRedirects(bl ^ true);
            if (string4 != null && !string4.equals((Object)"")) {
                this.a.setRequestProperty("User-Agent", string4);
            }
            if (this.e != null) {
                this.a.setRequestProperty("Content-Type", "application/octet-stream");
                this.a.setRequestProperty("Req-Dict-Id", this.e.b());
                this.a.setRequestProperty("Resp-Dict-Id", this.e.c());
            } else {
                this.a.setRequestProperty("Accept-Charset", h.a.name());
                if (!string2.equals((Object)"")) {
                    this.a.setRequestProperty("Content-Type", string2);
                }
            }
            if (this.c.b().equals((Object)"WebServices.post")) {
                this.a.setDoOutput(bl2);
                g g2 = this.e;
                if (g2 != null) {
                    byte[] arrby = g2.a(string3);
                    this.a.setFixedLengthStreamingMode(arrby.length);
                    AdColonyNetworkBridge.urlConnectionGetOutputStream((URLConnection)this.a).write(arrby);
                    AdColonyNetworkBridge.urlConnectionGetOutputStream((URLConnection)this.a).flush();
                } else {
                    this.a.setFixedLengthStreamingMode(string3.getBytes(h.a).length);
                    new PrintStream(AdColonyNetworkBridge.urlConnectionGetOutputStream((URLConnection)this.a)).print(string3);
                }
            }
        }
        if (this.a == null) {
            if (this.b != null) {
                return bl2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private void d() throws Exception {
        Object object;
        String string2 = this.c.b();
        if (this.b != null) {
            object = this.j.length() == 0 ? new ByteArrayOutputStream(4096) : AdColonyFilesBridge.fileOutputStreamCtor((String)new File(this.j).getAbsolutePath());
        } else if (string2.equals((Object)"WebServices.download")) {
            this.b = AdColonyNetworkBridge.urlConnectionGetInputStream((URLConnection)this.a);
            object = AdColonyFilesBridge.fileOutputStreamCtor((String)this.k);
        } else if (string2.equals((Object)"WebServices.get")) {
            this.b = AdColonyNetworkBridge.urlConnectionGetInputStream((URLConnection)this.a);
            object = new ByteArrayOutputStream(4096);
        } else if (string2.equals((Object)"WebServices.post")) {
            this.a.connect();
            InputStream inputStream = AdColonyNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)this.a) >= 200 && AdColonyNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)this.a) <= 299 ? AdColonyNetworkBridge.urlConnectionGetInputStream((URLConnection)this.a) : this.a.getErrorStream();
            this.b = inputStream;
            object = new ByteArrayOutputStream(4096);
        } else {
            object = null;
        }
        HttpURLConnection httpURLConnection = this.a;
        if (httpURLConnection != null) {
            this.p = AdColonyNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection);
            this.i = this.a.getHeaderFields();
        }
        this.a(this.b, (OutputStream)object);
    }

    h0 b() {
        return this.c;
    }

    /*
     * Exception decompiling
     */
    public void run() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl176 : ICONST_1 : trying to set 1 previously set to 0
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

    static interface a {
        public void a(s var1, h0 var2, Map<String, List<String>> var3);
    }

}

