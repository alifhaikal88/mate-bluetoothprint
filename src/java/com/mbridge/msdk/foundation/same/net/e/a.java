/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  com.mbridge.msdk.foundation.same.net.c
 *  com.mbridge.msdk.foundation.same.net.c.b
 *  com.mbridge.msdk.foundation.same.net.g
 *  com.mbridge.msdk.foundation.same.net.i
 *  com.mbridge.msdk.foundation.same.net.l
 *  com.mbridge.msdk.foundation.same.net.stack.a
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.net.ConnectException
 *  java.net.MalformedURLException
 *  java.net.SocketTimeoutException
 *  java.net.UnknownHostException
 *  java.util.List
 *  javax.net.ssl.SSLProtocolException
 *  org.apache.http.conn.ConnectTimeoutException
 */
package com.mbridge.msdk.foundation.same.net.e;

import android.os.SystemClock;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e.b;
import com.mbridge.msdk.foundation.same.net.g;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.l;
import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.List;
import javax.net.ssl.SSLProtocolException;
import org.apache.http.conn.ConnectTimeoutException;

public class a
implements g {
    private static final String a = "a";
    private final com.mbridge.msdk.foundation.same.net.stack.a b;
    private final c c;

    public a(com.mbridge.msdk.foundation.same.net.stack.a a2, c c2) {
        this.b = a2;
        this.c = c2;
    }

    /*
     * Exception decompiling
     */
    private void a(i<?> var1, com.mbridge.msdk.foundation.same.net.a.a var2, long var3) throws com.mbridge.msdk.foundation.same.net.a.a {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl37.1 : ILOAD : trying to set 1 previously set to 0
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

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final com.mbridge.msdk.foundation.same.net.e.c a(i<?> i2) throws com.mbridge.msdk.foundation.same.net.a.a {
        if (i2 == null) {
            return null;
        }
        long l2 = SystemClock.elapsedRealtime();
        l l3 = i2.m();
        int n2 = 0;
        if (l3 != null) {
            n2 = l3.a();
        }
        int n3 = 399;
        int n4 = 200;
        if (n2 <= 0) {
            void var68_13;
            byte[] arrby;
            b b2;
            block40 : {
                if (i2.c()) {
                    i2.a("perform-discard-cancelled");
                    this.c.b(i2);
                    throw new com.mbridge.msdk.foundation.same.net.a.a(-2, null);
                }
                try {
                    int n5;
                    i2.f();
                    b2 = this.b.performRequest(i2);
                    try {
                        n5 = b2.a();
                        arrby = i2.a(b2, this.c);
                    }
                    catch (IOException iOException) {
                        arrby = null;
                        break block40;
                    }
                    try {
                        SystemClock.elapsedRealtime();
                        if (n5 < n4) throw new IOException();
                        if (n5 > n3) throw new IOException();
                        return new com.mbridge.msdk.foundation.same.net.e.c(n5, arrby, b2.b());
                    }
                    catch (IOException iOException) {
                        break block40;
                    }
                    catch (IOException iOException) {
                        arrby = null;
                        b2 = null;
                    }
                }
                catch (UnknownHostException unknownHostException) {
                    SystemClock.elapsedRealtime();
                    unknownHostException.getMessage();
                    throw new com.mbridge.msdk.foundation.same.net.a.a(9, null);
                }
                catch (MalformedURLException malformedURLException) {
                    SystemClock.elapsedRealtime();
                    malformedURLException.getMessage();
                    throw new com.mbridge.msdk.foundation.same.net.a.a(4, null);
                }
                catch (SSLProtocolException sSLProtocolException) {
                    SystemClock.elapsedRealtime();
                    sSLProtocolException.getMessage();
                    throw new com.mbridge.msdk.foundation.same.net.a.a(11, null);
                }
                catch (ConnectException connectException) {
                    SystemClock.elapsedRealtime();
                    connectException.getMessage();
                    throw new com.mbridge.msdk.foundation.same.net.a.a(12, null);
                }
                catch (ConnectTimeoutException connectTimeoutException) {
                    SystemClock.elapsedRealtime();
                    connectTimeoutException.getMessage();
                    throw new com.mbridge.msdk.foundation.same.net.a.a(3, null);
                }
                catch (SocketTimeoutException socketTimeoutException) {
                    SystemClock.elapsedRealtime();
                    socketTimeoutException.getMessage();
                    throw new com.mbridge.msdk.foundation.same.net.a.a(10, null);
                }
            }
            SystemClock.elapsedRealtime();
            var68_13.getMessage();
            if (b2 == null) throw new com.mbridge.msdk.foundation.same.net.a.a(14, null);
            int n6 = b2.a();
            if (arrby == null) throw new com.mbridge.msdk.foundation.same.net.a.a(15, null);
            com.mbridge.msdk.foundation.same.net.e.c c2 = new com.mbridge.msdk.foundation.same.net.e.c(n6, arrby, b2.b());
            if (n6 >= 400) {
                if (n6 <= 499) throw new com.mbridge.msdk.foundation.same.net.a.a(6, c2);
            }
            if (n6 < 500) throw new com.mbridge.msdk.foundation.same.net.a.a(2, c2);
            if (n6 > 599) throw new com.mbridge.msdk.foundation.same.net.a.a(2, c2);
            throw new com.mbridge.msdk.foundation.same.net.a.a(7, c2);
        }
        do {
            b b3;
            byte[] arrby;
            void var33_34;
            block41 : {
                if (i2.c()) {
                    i2.a("perform-discard-cancelled");
                    this.c.b(i2);
                    com.mbridge.msdk.foundation.same.net.a.a a2 = new com.mbridge.msdk.foundation.same.net.a.a(-2, null);
                    throw a2;
                }
                try {
                    block42 : {
                        int n7;
                        i2.f();
                        b3 = this.b.performRequest(i2);
                        try {
                            n7 = b3.a();
                            arrby = i2.a(b3, this.c);
                        }
                        catch (IOException iOException) {}
                        try {
                            SystemClock.elapsedRealtime();
                            if (n7 < n4) throw new IOException();
                            if (n7 > n3) throw new IOException();
                            return new com.mbridge.msdk.foundation.same.net.e.c(n7, arrby, b3.b());
                        }
                        catch (IOException iOException) {
                            break block41;
                        }
                        break block42;
                        catch (IOException iOException) {
                            b3 = null;
                        }
                    }
                    arrby = null;
                }
                catch (UnknownHostException unknownHostException) {
                    long l4 = SystemClock.elapsedRealtime() - l2;
                    unknownHostException.getMessage();
                    this.a(i2, new com.mbridge.msdk.foundation.same.net.a.a(9, null), l4);
                }
                catch (MalformedURLException malformedURLException) {
                    long l5 = SystemClock.elapsedRealtime() - l2;
                    malformedURLException.getMessage();
                    this.a(i2, new com.mbridge.msdk.foundation.same.net.a.a(4, null), l5);
                }
                catch (SSLProtocolException sSLProtocolException) {
                    long l6 = SystemClock.elapsedRealtime() - l2;
                    sSLProtocolException.getMessage();
                    this.a(i2, new com.mbridge.msdk.foundation.same.net.a.a(11, null), l6);
                }
                catch (ConnectException connectException) {
                    long l7 = SystemClock.elapsedRealtime() - l2;
                    connectException.getMessage();
                    this.a(i2, new com.mbridge.msdk.foundation.same.net.a.a(12, null), l7);
                }
                catch (ConnectTimeoutException connectTimeoutException) {
                    long l8 = SystemClock.elapsedRealtime() - l2;
                    connectTimeoutException.getMessage();
                    this.a(i2, new com.mbridge.msdk.foundation.same.net.a.a(3, null), l8);
                }
                catch (SocketTimeoutException socketTimeoutException) {
                    long l9 = SystemClock.elapsedRealtime() - l2;
                    socketTimeoutException.getMessage();
                    this.a(i2, new com.mbridge.msdk.foundation.same.net.a.a(10, null), l9);
                }
            }
            long l10 = SystemClock.elapsedRealtime() - l2;
            var33_34.getMessage();
            if (b3 == null) {
                this.a(i2, new com.mbridge.msdk.foundation.same.net.a.a(14, null), l10);
            } else {
                int n8 = b3.a();
                if (arrby != null) {
                    com.mbridge.msdk.foundation.same.net.e.c c3 = new com.mbridge.msdk.foundation.same.net.e.c(n8, arrby, b3.b());
                    if (n8 >= 400 && n8 <= 499) {
                        this.a(i2, new com.mbridge.msdk.foundation.same.net.a.a(6, null), l10);
                    } else {
                        if (n8 >= 500) {
                            if (n8 <= 599) throw new com.mbridge.msdk.foundation.same.net.a.a(7, c3);
                        }
                        this.a(i2, new com.mbridge.msdk.foundation.same.net.a.a(2, null), l10);
                    }
                } else {
                    this.a(i2, new com.mbridge.msdk.foundation.same.net.a.a(15, null), l10);
                }
            }
            n3 = 399;
            n4 = 200;
        } while (true);
    }
}

