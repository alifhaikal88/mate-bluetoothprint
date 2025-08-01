/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.same.net.c.b
 *  com.mbridge.msdk.foundation.same.net.i
 *  com.mbridge.msdk.foundation.same.net.stack.a
 *  com.mbridge.msdk.foundation.same.net.stack.b
 *  com.mbridge.msdk.foundation.same.net.stack.b$a
 *  com.mbridge.msdk.foundation.same.net.stack.b$b
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.thrid.okhttp.Connection
 *  com.mbridge.msdk.thrid.okhttp.EventListener
 *  com.mbridge.msdk.thrid.okhttp.Headers
 *  com.mbridge.msdk.thrid.okhttp.OkHttpClient
 *  com.mbridge.msdk.thrid.okhttp.OkHttpClient$Builder
 *  com.mbridge.msdk.thrid.okhttp.Protocol
 *  com.mbridge.msdk.thrid.okhttp.Request
 *  com.mbridge.msdk.thrid.okhttp.Request$Builder
 *  com.mbridge.msdk.thrid.okhttp.RequestBody
 *  com.mbridge.msdk.thrid.okhttp.Response
 *  com.mbridge.msdk.thrid.okhttp.ResponseBody
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.net.InetAddress
 *  java.net.InetSocketAddress
 *  java.net.Proxy
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.TimeUnit
 */
package com.mbridge.msdk.foundation.same.net.stack;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.stack.a;
import com.mbridge.msdk.foundation.same.net.stack.b;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.thrid.okhttp.Call;
import com.mbridge.msdk.thrid.okhttp.Connection;
import com.mbridge.msdk.thrid.okhttp.EventListener;
import com.mbridge.msdk.thrid.okhttp.Headers;
import com.mbridge.msdk.thrid.okhttp.OkHttpClient;
import com.mbridge.msdk.thrid.okhttp.Protocol;
import com.mbridge.msdk.thrid.okhttp.Request;
import com.mbridge.msdk.thrid.okhttp.RequestBody;
import com.mbridge.msdk.thrid.okhttp.Response;
import com.mbridge.msdk.thrid.okhttp.ResponseBody;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class OkHttpStack
implements a {
    private final OkHttpClient mClient = b.a.a().b();

    private static RequestBody createRequestBody(i i2) {
        byte[] arrby = i2.e();
        if (arrby == null) {
            return null;
        }
        return RequestBody.create(null, (byte[])arrby);
    }

    private static void setConnectionParametersForRequest(Request.Builder builder, i<?> i2) throws IOException {
        switch (i2.a()) {
            default: {
                throw new IllegalStateException("Unknown method type.");
            }
            case 7: {
                builder.patch(OkHttpStack.createRequestBody(i2));
                return;
            }
            case 6: {
                builder.method("TRACE", null);
                return;
            }
            case 5: {
                builder.method("OPTIONS", null);
                return;
            }
            case 4: {
                builder.head();
                return;
            }
            case 3: {
                builder.delete();
                return;
            }
            case 2: {
                builder.put(OkHttpStack.createRequestBody(i2));
                return;
            }
            case 1: {
                builder.post(OkHttpStack.createRequestBody(i2));
                return;
            }
            case 0: 
        }
        builder.get();
    }

    public com.mbridge.msdk.foundation.same.net.e.b performRequest(i<?> i2) throws IOException {
        int n2 = i2.h();
        int n3 = i2.i();
        int n4 = i2.j();
        int n5 = i2.k();
        int n6 = i2.l();
        if (n3 == 0) {
            n3 = n2;
        }
        if (n4 == 0) {
            n4 = n2;
        }
        if (n5 != 0) {
            n2 = n5;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)Protocol.HTTP_1_1);
        arrayList.add((Object)Protocol.HTTP_2);
        OkHttpClient.Builder builder = this.mClient.newBuilder().protocols((List)arrayList).readTimeout((long)n4, TimeUnit.MILLISECONDS).connectTimeout((long)n3, TimeUnit.MILLISECONDS).writeTimeout((long)n2, TimeUnit.MILLISECONDS).eventListener((EventListener)new DefaultEventListener(i2.b()));
        if (n6 > 0) {
            builder.callTimeout((long)n6, TimeUnit.MILLISECONDS);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("connectTimeout: ");
        stringBuilder.append(n3);
        stringBuilder.append(" readTimeout: ");
        stringBuilder.append(n4);
        stringBuilder.append(" writeTimeout: ");
        stringBuilder.append(n2);
        stringBuilder.append(" callTimeout: ");
        String string = n6 == 0 ? "not set" : Integer.valueOf((int)n6);
        stringBuilder.append((Object)string);
        aa.a((String)"OkHttpStack", (String)stringBuilder.toString());
        Request.Builder builder2 = new Request.Builder();
        for (Map.Entry entry : i2.d().entrySet()) {
            builder2.addHeader((String)entry.getKey(), (String)entry.getValue());
        }
        OkHttpStack.setConnectionParametersForRequest(builder2, i2);
        Request request = builder2.url(i2.b()).build();
        Response response = builder.build().newCall(request).execute();
        Headers headers = response.headers();
        ArrayList arrayList2 = new ArrayList();
        int n7 = headers.size();
        for (int i3 = 0; i3 < n7; ++i3) {
            String string2 = headers.name(i3);
            String string3 = headers.value(i3);
            if (string2 == null) continue;
            arrayList2.add((Object)new com.mbridge.msdk.foundation.same.net.c.b(string2, string3));
        }
        return new com.mbridge.msdk.foundation.same.net.e.b(response.code(), (List<com.mbridge.msdk.foundation.same.net.c.b>)arrayList2, response.body().byteStream());
    }

    private static class DefaultEventListener
    extends EventListener {
        private long callDuring;
        private long callStart;
        private long connectDuring;
        private String connectErrorMessage;
        private long connectStart;
        private long connectionDuring;
        private long connectionStart;
        private long dnsDuring;
        private String dnsResult;
        private long dnsStart;
        private String hostName;
        private b.b httpStatus;
        private boolean isReportHttpStatus;
        private String method;

        /*
         * Exception decompiling
         */
        public DefaultEventListener(String var1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23 : RETURN : trying to set 1 previously set to 0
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

        /*
         * Exception decompiling
         */
        public void callEnd(Call var1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl7.1 : ALOAD_0 : trying to set 1 previously set to 0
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

        /*
         * Exception decompiling
         */
        public void callFailed(Call var1, IOException var2) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl8.1 : ALOAD_0 : trying to set 1 previously set to 0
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

        /*
         * Exception decompiling
         */
        public void callStart(Call var1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27 : RETURN : trying to set 0 previously set to 1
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

        public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
            super.connectEnd(call, inetSocketAddress, proxy, protocol);
            if (this.isReportHttpStatus && this.httpStatus != null) {
                this.connectDuring = System.currentTimeMillis() - this.connectStart;
                this.connectErrorMessage = "";
            }
        }

        public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
            super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
            if (this.isReportHttpStatus && this.httpStatus != null) {
                this.connectDuring = System.currentTimeMillis() - this.connectStart;
                String string = iOException != null ? iOException.getMessage() : "IO Exception";
                this.connectErrorMessage = string;
            }
        }

        public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
            super.connectStart(call, inetSocketAddress, proxy);
            if (this.isReportHttpStatus && this.httpStatus != null) {
                this.connectStart = System.currentTimeMillis();
            }
        }

        public void connectionAcquired(Call call, Connection connection) {
            super.connectionAcquired(call, connection);
            if (this.isReportHttpStatus && this.httpStatus != null) {
                this.connectionStart = System.currentTimeMillis();
            }
        }

        public void connectionReleased(Call call, Connection connection) {
            super.connectionReleased(call, connection);
            if (this.isReportHttpStatus && this.httpStatus != null) {
                this.connectionDuring = System.currentTimeMillis() - this.connectionStart;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void dnsEnd(Call call, String string, List<InetAddress> list) {
            super.dnsEnd(call, string, list);
            if (this.isReportHttpStatus && this.httpStatus != null) {
                try {
                    this.dnsDuring = System.currentTimeMillis() - this.dnsStart;
                    boolean bl = TextUtils.isEmpty((CharSequence)string);
                    this.hostName = bl ? "unKnown" : string;
                    if (list != null && list.size() != 0) {
                        InetAddress inetAddress = (InetAddress)list.get(0);
                        if (inetAddress != null && !TextUtils.isEmpty((CharSequence)inetAddress.getHostAddress())) {
                            this.dnsResult = inetAddress.getHostAddress();
                            return;
                        }
                        this.dnsResult = "unKnown";
                        return;
                    }
                    this.dnsResult = "unKnown";
                    return;
                }
                catch (Exception exception) {
                    aa.d((String)"OkHttpStack", (String)exception.getMessage());
                    this.hostName = "";
                    this.dnsResult = "";
                }
            }
        }

        public void dnsStart(Call call, String string) {
            super.dnsStart(call, string);
            if (this.isReportHttpStatus && this.httpStatus != null) {
                this.dnsStart = System.currentTimeMillis();
            }
        }
    }

}

