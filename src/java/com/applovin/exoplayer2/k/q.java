/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.common.base.Predicate
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.k.e
 *  com.applovin.exoplayer2.k.i
 *  com.applovin.exoplayer2.k.t
 *  com.applovin.exoplayer2.k.t$b
 *  com.applovin.exoplayer2.k.t$c
 *  com.applovin.exoplayer2.k.t$f
 *  com.applovin.exoplayer2.k.u
 *  com.applovin.exoplayer2.l.q
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InterruptedIOException
 *  java.io.OutputStream
 *  java.lang.Deprecated
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.MalformedURLException
 *  java.net.NoRouteToHostException
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.applovin.exoplayer2.k;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Predicate;
import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.k.e;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.k.t;
import com.applovin.exoplayer2.k.u;
import com.applovin.exoplayer2.l.ai;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class q
extends e
implements t {
    private final boolean b;
    private final int c;
    private final int d;
    private final String e;
    private final t.f f;
    private final t.f g;
    private final boolean h;
    private Predicate<String> i;
    private l j;
    private HttpURLConnection k;
    private InputStream l;
    private boolean m;
    private int n;
    private long o;
    private long p;

    @Deprecated
    public q() {
        this(null, 8000, 8000);
    }

    @Deprecated
    public q(String string, int n2, int n3) {
        this(string, n2, n3, false, null);
    }

    @Deprecated
    public q(String string, int n2, int n3, boolean bl, t.f f2) {
        this(string, n2, n3, bl, f2, null, false);
    }

    private q(String string, int n2, int n3, boolean bl, t.f f2, Predicate<String> predicate, boolean bl2) {
        super(true);
        this.e = string;
        this.c = n2;
        this.d = n3;
        this.b = bl;
        this.f = f2;
        this.i = predicate;
        this.g = new t.f();
        this.h = bl2;
    }

    private HttpURLConnection a(URL uRL, int n2, byte[] arrby, long l2, long l3, boolean bl, boolean bl2, Map<String, String> map) throws IOException {
        String string;
        HttpURLConnection httpURLConnection = this.a(uRL);
        httpURLConnection.setConnectTimeout(this.c);
        httpURLConnection.setReadTimeout(this.d);
        HashMap hashMap = new HashMap();
        t.f f2 = this.f;
        if (f2 != null) {
            hashMap.putAll(f2.a());
        }
        hashMap.putAll(this.g.a());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String)entry.getKey(), (String)entry.getValue());
        }
        String string2 = u.a((long)l2, (long)l3);
        if (string2 != null) {
            httpURLConnection.setRequestProperty("Range", string2);
        }
        if ((string = this.e) != null) {
            httpURLConnection.setRequestProperty("User-Agent", string);
        }
        String string3 = bl ? "gzip" : "identity";
        httpURLConnection.setRequestProperty("Accept-Encoding", string3);
        httpURLConnection.setInstanceFollowRedirects(bl2);
        boolean bl3 = arrby != null;
        httpURLConnection.setDoOutput(bl3);
        httpURLConnection.setRequestMethod(l.a(n2));
        if (arrby != null) {
            httpURLConnection.setFixedLengthStreamingMode(arrby.length);
            httpURLConnection.connect();
            OutputStream outputStream = AppLovinNetworkBridge.urlConnectionGetOutputStream((URLConnection)httpURLConnection);
            outputStream.write(arrby);
            outputStream.close();
            return httpURLConnection;
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    private URL a(URL uRL, String string, l l2) throws t.c {
        if (string != null) {
            URL uRL2;
            try {
                uRL2 = new URL(uRL, string);
            }
            catch (MalformedURLException malformedURLException) {
                throw new t.c((IOException)((Object)malformedURLException), l2, 2001, 1);
            }
            String string2 = uRL2.getProtocol();
            if (!"https".equals((Object)string2) && !"http".equals((Object)string2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unsupported protocol redirect: ");
                stringBuilder.append(string2);
                throw new t.c(stringBuilder.toString(), l2, 2001, 1);
            }
            if (!this.b) {
                if (string2.equals((Object)uRL.getProtocol())) {
                    return uRL2;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Disallowed cross-protocol redirect (");
                stringBuilder.append(uRL.getProtocol());
                stringBuilder.append(" to ");
                stringBuilder.append(string2);
                stringBuilder.append(")");
                throw new t.c(stringBuilder.toString(), l2, 2001, 1);
            }
            return uRL2;
        }
        throw new t.c("Null location redirect", l2, 2001, 1);
    }

    private void a(long l2, l l3) throws IOException {
        if (l2 == 0L) {
            return;
        }
        byte[] arrby = new byte[4096];
        while (l2 > 0L) {
            int n2 = (int)Math.min((long)l2, (long)4096);
            int n3 = ai.a(this.l).read(arrby, 0, n2);
            if (!Thread.currentThread().isInterrupted()) {
                if (n3 != -1) {
                    l2 -= (long)n3;
                    this.a(n3);
                    continue;
                }
                throw new t.c(l3, 2008, 1);
            }
            throw new t.c((IOException)new InterruptedIOException(), l3, 2000, 1);
        }
    }

    /*
     * Exception decompiling
     */
    private static void a(HttpURLConnection var0, long var1) {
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

    private static boolean a(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private int b(byte[] arrby, int n2, int n3) throws IOException {
        int n4;
        if (n3 == 0) {
            return 0;
        }
        long l2 = this.o;
        if (l2 != -1L) {
            long l3 = l2 - this.p;
            if (l3 == 0L) {
                return -1;
            }
            n3 = (int)Math.min((long)n3, (long)l3);
        }
        if ((n4 = ai.a(this.l).read(arrby, n2, n3)) == -1) {
            return -1;
        }
        this.p += (long)n4;
        this.a(n4);
        return n4;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private HttpURLConnection d(l l2) throws IOException {
        int n2;
        URL uRL = new URL(l2.a.toString());
        int n3 = l2.c;
        byte[] arrby = l2.d;
        long l3 = l2.g;
        long l4 = l2.h;
        boolean bl = l2.b(1);
        if (!this.b && !this.h) {
            Map<String, String> map = l2.e;
            return this.a(uRL, n3, arrby, l3, l4, bl, true, map);
        }
        URL uRL2 = uRL;
        int n4 = n3;
        byte[] arrby2 = arrby;
        int n5 = 0;
        do {
            n2 = n5 + 1;
            if (n5 > 20) break;
            Map<String, String> map = l2.e;
            URL uRL3 = uRL2;
            int n6 = n4;
            byte[] arrby3 = arrby2;
            long l5 = l3;
            int n7 = n4;
            long l6 = l3;
            long l7 = l4;
            URL uRL4 = uRL2;
            long l8 = l4;
            HttpURLConnection httpURLConnection = this.a(uRL3, n6, arrby3, l5, l7, bl, false, map);
            int n8 = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection);
            String string = httpURLConnection.getHeaderField("Location");
            if (n7 != 1 && n7 != 3 || n8 != 300 && n8 != 301 && n8 != 302 && n8 != 303 && n8 != 307 && n8 != 308) {
                if (n7 != 2 || n8 != 300 && n8 != 301 && n8 != 302 && n8 != 303) return httpURLConnection;
                AppLovinNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
                boolean bl2 = this.h && n8 == 302;
                if (!bl2) {
                    n4 = 1;
                    arrby2 = null;
                } else {
                    n4 = n7;
                }
                uRL2 = this.a(uRL4, string, l2);
            } else {
                AppLovinNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
                uRL2 = this.a(uRL4, string, l2);
                n4 = n7;
            }
            n5 = n2;
            l3 = l6;
            l4 = l8;
        } while (true);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Too many redirects: ");
        stringBuilder.append(n2);
        t.c c2 = new t.c((IOException)new NoRouteToHostException(stringBuilder.toString()), l2, 2001, 1);
        throw c2;
    }

    private void e() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection != null) {
            try {
                AppLovinNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
            }
            catch (Exception exception) {
                com.applovin.exoplayer2.l.q.c((String)"DefaultHttpDataSource", (String)"Unexpected error while disconnecting", (Throwable)exception);
            }
            this.k = null;
        }
    }

    public int a(byte[] arrby, int n2, int n3) throws t.c {
        try {
            int n4 = this.b(arrby, n2, n3);
            return n4;
        }
        catch (IOException iOException) {
            throw t.c.a((IOException)iOException, (l)ai.a(this.j), (int)2);
        }
    }

    /*
     * Exception decompiling
     */
    public long a(l var1) throws t.c {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl211 : ALOAD : trying to set 1 previously set to 0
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

    public Uri a() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse((String)httpURLConnection.getURL().toString());
    }

    HttpURLConnection a(URL uRL) throws IOException {
        return (HttpURLConnection)uRL.openConnection();
    }

    public Map<String, List<String>> b() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection == null) {
            return Collections.emptyMap();
        }
        return httpURLConnection.getHeaderFields();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c() throws t.c {
        try {
            InputStream inputStream = this.l;
            if (inputStream == null) return;
            long l2 = this.o;
            long l3 = -1L;
            if (l2 != l3) {
                l3 = l2 - this.p;
            }
            q.a(this.k, l3);
            try {
                inputStream.close();
                return;
            }
            catch (IOException iOException) {
                throw new t.c(iOException, ai.a(this.j), 2000, 3);
            }
        }
        finally {
            this.l = null;
            this.e();
            if (this.m) {
                this.m = false;
                this.d();
            }
        }
    }

    public static final class a
    implements t.b {
        private final t.f a = new t.f();
        private aa b;
        private Predicate<String> c;
        private String d;
        private int e = 8000;
        private int f = 8000;
        private boolean g;
        private boolean h;

        public /* synthetic */ i a() {
            return this.b();
        }

        public a a(String string) {
            this.d = string;
            return this;
        }

        public q b() {
            q q2 = new q(this.d, this.e, this.f, this.g, this.a, this.c, this.h);
            aa aa2 = this.b;
            if (aa2 != null) {
                q2.a(aa2);
            }
            return q2;
        }

        public /* synthetic */ t c() {
            return this.b();
        }
    }

}

