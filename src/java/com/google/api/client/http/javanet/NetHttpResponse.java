/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.FilterInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.HttpURLConnection
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.google.api.client.http.javanet;

import com.google.api.client.http.LowLevelHttpResponse;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class NetHttpResponse
extends LowLevelHttpResponse {
    private final HttpURLConnection connection;
    private final ArrayList<String> headerNames;
    private final ArrayList<String> headerValues;
    private final int responseCode;
    private final String responseMessage;

    NetHttpResponse(HttpURLConnection httpURLConnection) throws IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.headerNames = arrayList2 = new ArrayList();
        this.headerValues = arrayList = new ArrayList();
        this.connection = httpURLConnection;
        int n2 = httpURLConnection.getResponseCode();
        if (n2 == -1) {
            n2 = 0;
        }
        this.responseCode = n2;
        this.responseMessage = httpURLConnection.getResponseMessage();
        for (Map.Entry entry : httpURLConnection.getHeaderFields().entrySet()) {
            String string2 = (String)entry.getKey();
            if (string2 == null) continue;
            for (String string3 : (List)entry.getValue()) {
                if (string3 == null) continue;
                arrayList2.add((Object)string2);
                arrayList.add((Object)string3);
            }
        }
    }

    @Override
    public void disconnect() {
        this.connection.disconnect();
    }

    /*
     * Exception decompiling
     */
    @Override
    public InputStream getContent() throws IOException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10 : ALOAD_1 : trying to set 1 previously set to 0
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

    @Override
    public String getContentEncoding() {
        return this.connection.getContentEncoding();
    }

    @Override
    public long getContentLength() {
        String string2 = this.connection.getHeaderField("Content-Length");
        if (string2 == null) {
            return -1L;
        }
        return Long.parseLong((String)string2);
    }

    @Override
    public String getContentType() {
        return this.connection.getHeaderField("Content-Type");
    }

    @Override
    public int getHeaderCount() {
        return this.headerNames.size();
    }

    @Override
    public String getHeaderName(int n2) {
        return (String)this.headerNames.get(n2);
    }

    @Override
    public String getHeaderValue(int n2) {
        return (String)this.headerValues.get(n2);
    }

    @Override
    public String getReasonPhrase() {
        return this.responseMessage;
    }

    @Override
    public int getStatusCode() {
        return this.responseCode;
    }

    @Override
    public String getStatusLine() {
        String string2 = this.connection.getHeaderField(0);
        if (string2 != null && string2.startsWith("HTTP/1.")) {
            return string2;
        }
        return null;
    }

    private final class SizeValidatingInputStream
    extends FilterInputStream {
        private long bytesRead;

        public SizeValidatingInputStream(InputStream inputStream) {
            super(inputStream);
            this.bytesRead = 0L;
        }

        private void throwIfFalseEOF() throws IOException {
            long l2 = NetHttpResponse.this.getContentLength();
            if (l2 == -1L) {
                return;
            }
            long l3 = this.bytesRead;
            if (l3 != 0L) {
                if (l3 >= l2) {
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Connection closed prematurely: bytesRead = ");
                stringBuilder.append(this.bytesRead);
                stringBuilder.append(", Content-Length = ");
                stringBuilder.append(l2);
                throw new IOException(stringBuilder.toString());
            }
        }

        public int read() throws IOException {
            int n2 = this.in.read();
            if (n2 == -1) {
                this.throwIfFalseEOF();
                return n2;
            }
            this.bytesRead = 1L + this.bytesRead;
            return n2;
        }

        public int read(byte[] arrby, int n2, int n3) throws IOException {
            int n4 = this.in.read(arrby, n2, n3);
            if (n4 == -1) {
                this.throwIfFalseEOF();
                return n4;
            }
            this.bytesRead += (long)n4;
            return n4;
        }

        public long skip(long l2) throws IOException {
            long l3 = this.in.skip(l2);
            this.bytesRead = l3 + this.bytesRead;
            return l3;
        }
    }

}

