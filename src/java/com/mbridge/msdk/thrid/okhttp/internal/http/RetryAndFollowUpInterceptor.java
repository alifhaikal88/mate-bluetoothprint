/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.thrid.okhttp.Address
 *  com.mbridge.msdk.thrid.okhttp.Authenticator
 *  com.mbridge.msdk.thrid.okhttp.CertificatePinner
 *  com.mbridge.msdk.thrid.okhttp.ConnectionPool
 *  com.mbridge.msdk.thrid.okhttp.EventListener
 *  com.mbridge.msdk.thrid.okhttp.HttpUrl
 *  com.mbridge.msdk.thrid.okhttp.Interceptor
 *  com.mbridge.msdk.thrid.okhttp.Interceptor$Chain
 *  com.mbridge.msdk.thrid.okhttp.OkHttpClient
 *  com.mbridge.msdk.thrid.okhttp.Request
 *  com.mbridge.msdk.thrid.okhttp.RequestBody
 *  com.mbridge.msdk.thrid.okhttp.Response
 *  com.mbridge.msdk.thrid.okhttp.Response$Builder
 *  com.mbridge.msdk.thrid.okhttp.ResponseBody
 *  com.mbridge.msdk.thrid.okhttp.Route
 *  com.mbridge.msdk.thrid.okhttp.internal.Util
 *  com.mbridge.msdk.thrid.okhttp.internal.connection.RealConnection
 *  com.mbridge.msdk.thrid.okhttp.internal.connection.RouteException
 *  com.mbridge.msdk.thrid.okhttp.internal.connection.StreamAllocation
 *  com.mbridge.msdk.thrid.okhttp.internal.http.HttpCodec
 *  com.mbridge.msdk.thrid.okhttp.internal.http.RealInterceptorChain
 *  com.mbridge.msdk.thrid.okhttp.internal.http.UnrepeatableRequestBody
 *  com.mbridge.msdk.thrid.okhttp.internal.http2.ConnectionShutdownException
 *  java.io.Closeable
 *  java.io.FileNotFoundException
 *  java.io.IOException
 *  java.io.InterruptedIOException
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.HttpRetryException
 *  java.net.ProtocolException
 *  java.net.Proxy
 *  java.net.ProxySelector
 *  java.net.SocketTimeoutException
 *  java.security.cert.CertificateException
 *  java.util.List
 *  javax.net.SocketFactory
 *  javax.net.ssl.HostnameVerifier
 *  javax.net.ssl.SSLHandshakeException
 *  javax.net.ssl.SSLPeerUnverifiedException
 *  javax.net.ssl.SSLSocketFactory
 */
package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.mbridge.msdk.thrid.okhttp.Address;
import com.mbridge.msdk.thrid.okhttp.Authenticator;
import com.mbridge.msdk.thrid.okhttp.Call;
import com.mbridge.msdk.thrid.okhttp.CertificatePinner;
import com.mbridge.msdk.thrid.okhttp.ConnectionPool;
import com.mbridge.msdk.thrid.okhttp.Dns;
import com.mbridge.msdk.thrid.okhttp.EventListener;
import com.mbridge.msdk.thrid.okhttp.HttpUrl;
import com.mbridge.msdk.thrid.okhttp.Interceptor;
import com.mbridge.msdk.thrid.okhttp.OkHttpClient;
import com.mbridge.msdk.thrid.okhttp.Request;
import com.mbridge.msdk.thrid.okhttp.RequestBody;
import com.mbridge.msdk.thrid.okhttp.Response;
import com.mbridge.msdk.thrid.okhttp.ResponseBody;
import com.mbridge.msdk.thrid.okhttp.Route;
import com.mbridge.msdk.thrid.okhttp.internal.Util;
import com.mbridge.msdk.thrid.okhttp.internal.connection.RealConnection;
import com.mbridge.msdk.thrid.okhttp.internal.connection.RouteException;
import com.mbridge.msdk.thrid.okhttp.internal.connection.StreamAllocation;
import com.mbridge.msdk.thrid.okhttp.internal.http.HttpCodec;
import com.mbridge.msdk.thrid.okhttp.internal.http.RealInterceptorChain;
import com.mbridge.msdk.thrid.okhttp.internal.http.UnrepeatableRequestBody;
import com.mbridge.msdk.thrid.okhttp.internal.http2.ConnectionShutdownException;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

public final class RetryAndFollowUpInterceptor
implements Interceptor {
    private static final int MAX_FOLLOW_UPS = 20;
    private Object callStackTrace;
    private volatile boolean canceled;
    private final OkHttpClient client;
    private final boolean forWebSocket;
    private volatile StreamAllocation streamAllocation;

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient, boolean bl) {
        this.client = okHttpClient;
        this.forWebSocket = bl;
    }

    private Address createAddress(HttpUrl httpUrl) {
        CertificatePinner certificatePinner;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory;
        if (httpUrl.isHttps()) {
            SSLSocketFactory sSLSocketFactory2 = this.client.sslSocketFactory();
            HostnameVerifier hostnameVerifier2 = this.client.hostnameVerifier();
            CertificatePinner certificatePinner2 = this.client.certificatePinner();
            hostnameVerifier = hostnameVerifier2;
            sSLSocketFactory = sSLSocketFactory2;
            certificatePinner = certificatePinner2;
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        Address address = new Address(httpUrl.host(), httpUrl.port(), this.client.dns(), this.client.socketFactory(), sSLSocketFactory, hostnameVerifier, certificatePinner, this.client.proxyAuthenticator(), this.client.proxy(), this.client.protocols(), this.client.connectionSpecs(), this.client.proxySelector());
        return address;
    }

    /*
     * Exception decompiling
     */
    private Request followUpRequest(Response var1_1, Route var2_2) throws IOException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    private boolean isRecoverable(IOException iOException, boolean bl) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            boolean bl2 = iOException instanceof SocketTimeoutException;
            boolean bl3 = false;
            if (bl2) {
                bl3 = false;
                if (!bl) {
                    bl3 = true;
                }
            }
            return bl3;
        }
        if (iOException instanceof SSLHandshakeException && iOException.getCause() instanceof CertificateException) {
            return false;
        }
        return !(iOException instanceof SSLPeerUnverifiedException);
    }

    private boolean recover(IOException iOException, StreamAllocation streamAllocation, boolean bl, Request request) {
        streamAllocation.streamFailed(iOException);
        if (!this.client.retryOnConnectionFailure()) {
            return false;
        }
        if (bl && this.requestIsUnrepeatable(iOException, request)) {
            return false;
        }
        if (!this.isRecoverable(iOException, bl)) {
            return false;
        }
        return streamAllocation.hasMoreRoutes();
    }

    private boolean requestIsUnrepeatable(IOException iOException, Request request) {
        return request.body() instanceof UnrepeatableRequestBody || iOException instanceof FileNotFoundException;
        {
        }
    }

    private int retryAfter(Response response, int n2) {
        String string = response.header("Retry-After");
        if (string == null) {
            return n2;
        }
        if (string.matches("\\d+")) {
            return Integer.valueOf((String)string);
        }
        return Integer.MAX_VALUE;
    }

    private boolean sameConnection(Response response, HttpUrl httpUrl) {
        HttpUrl httpUrl2 = response.request().url();
        return httpUrl2.host().equals((Object)httpUrl.host()) && httpUrl2.port() == httpUrl.port() && httpUrl2.scheme().equals((Object)httpUrl.scheme());
    }

    public void cancel() {
        this.canceled = true;
        StreamAllocation streamAllocation = this.streamAllocation;
        if (streamAllocation != null) {
            streamAllocation.cancel();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public Response intercept(Interceptor.Chain var1_1) throws IOException {
        var2_2 = var1_1.request();
        var3_3 = (RealInterceptorChain)var1_1;
        var4_4 = var3_3.call();
        var5_5 = var3_3.eventListener();
        var6_6 = this.client.connectionPool();
        var7_7 = this.createAddress(var2_2.url());
        var8_8 = this.callStackTrace;
        this.streamAllocation = var9_9 = new StreamAllocation(var6_6, var7_7, var4_4, var5_5, var8_8);
        var10_10 = null;
        var11_11 = 0;
        do {
            block15 : {
                block14 : {
                    if (this.canceled) {
                        var9_9.release();
                        var12_25 = new IOException("Canceled");
                        throw var12_25;
                    }
                    var17_15 = var3_3.proceed(var2_2, var9_9, null, null);
                    if (var10_10 == null) break block14;
                    var17_15 = var17_15.newBuilder().priorResponse(var10_10.newBuilder().body(null).build()).build();
                }
                try {
                    var19_16 = this.followUpRequest(var17_15, var9_9.route());
                    if (var19_16 != null) break block15;
                }
                catch (IOException var18_23) {
                    var9_9.release();
                    throw var18_23;
                }
                var9_9.release();
                return var17_15;
            }
            Util.closeQuietly((Closeable)var17_15.body());
            var20_17 = var11_11 + 1;
            if (var20_17 > 20) {
                var9_9.release();
                var21_22 = new StringBuilder();
                var21_22.append("Too many follow-up requests: ");
                var21_22.append(var20_17);
                throw new ProtocolException(var21_22.toString());
            }
            if (var19_16.body() instanceof UnrepeatableRequestBody) {
                var9_9.release();
                throw new HttpRetryException("Cannot retry streamed HTTP body", var17_15.code());
            }
            if (!this.sameConnection(var17_15, var19_16.url())) {
                var9_9.release();
                var28_18 = this.client.connectionPool();
                var29_19 = this.createAddress(var19_16.url());
                var30_20 = this.callStackTrace;
                this.streamAllocation = var9_9 = new StreamAllocation(var28_18, var29_19, var4_4, var5_5, var30_20);
            } else if (var9_9.codec() != null) {
                var24_21 = new StringBuilder();
                var24_21.append("Closing the body of ");
                var24_21.append((Object)var17_15);
                var24_21.append(" didn't close its backing stream. Bad interceptor?");
                throw new IllegalStateException(var24_21.toString());
            }
            var10_10 = var17_15;
            var2_2 = var19_16;
            var11_11 = var20_17;
            continue;
            {
                catch (Throwable var14_24) {
                    ** GOTO lbl65
                }
                catch (IOException var15_13) {}
                {
                    var16_14 = var15_13 instanceof ConnectionShutdownException == false;
                    catch (RouteException var13_12) {
                        if (this.recover(var13_12.getLastConnectException(), var9_9, false, var2_2) == false) throw var13_12.getFirstConnectException();
                        continue;
                    }
lbl65: // 1 sources:
                    var9_9.streamFailed(null);
                    var9_9.release();
                    throw var14_24;
                    if (this.recover(var15_13, var9_9, var16_14, var2_2) == false) throw var15_13;
                    continue;
                }
            }
            break;
        } while (true);
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public void setCallStackTrace(Object object) {
        this.callStackTrace = object;
    }

    public StreamAllocation streamAllocation() {
        return this.streamAllocation;
    }
}

