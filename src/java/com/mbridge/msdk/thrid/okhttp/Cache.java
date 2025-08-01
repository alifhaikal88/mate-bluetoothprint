/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.thrid.okhttp.CipherSuite
 *  com.mbridge.msdk.thrid.okhttp.Handshake
 *  com.mbridge.msdk.thrid.okhttp.Headers
 *  com.mbridge.msdk.thrid.okhttp.Headers$Builder
 *  com.mbridge.msdk.thrid.okhttp.HttpUrl
 *  com.mbridge.msdk.thrid.okhttp.MediaType
 *  com.mbridge.msdk.thrid.okhttp.Protocol
 *  com.mbridge.msdk.thrid.okhttp.Request
 *  com.mbridge.msdk.thrid.okhttp.Request$Builder
 *  com.mbridge.msdk.thrid.okhttp.RequestBody
 *  com.mbridge.msdk.thrid.okhttp.Response
 *  com.mbridge.msdk.thrid.okhttp.Response$Builder
 *  com.mbridge.msdk.thrid.okhttp.ResponseBody
 *  com.mbridge.msdk.thrid.okhttp.TlsVersion
 *  com.mbridge.msdk.thrid.okhttp.internal.Util
 *  com.mbridge.msdk.thrid.okhttp.internal.cache.CacheRequest
 *  com.mbridge.msdk.thrid.okhttp.internal.cache.CacheStrategy
 *  com.mbridge.msdk.thrid.okhttp.internal.cache.DiskLruCache
 *  com.mbridge.msdk.thrid.okhttp.internal.cache.DiskLruCache$Editor
 *  com.mbridge.msdk.thrid.okhttp.internal.cache.DiskLruCache$Snapshot
 *  com.mbridge.msdk.thrid.okhttp.internal.cache.InternalCache
 *  com.mbridge.msdk.thrid.okhttp.internal.http.HttpHeaders
 *  com.mbridge.msdk.thrid.okhttp.internal.http.StatusLine
 *  com.mbridge.msdk.thrid.okhttp.internal.io.FileSystem
 *  com.mbridge.msdk.thrid.okhttp.internal.platform.Platform
 *  com.mbridge.msdk.thrid.okio.Buffer
 *  com.mbridge.msdk.thrid.okio.BufferedSink
 *  com.mbridge.msdk.thrid.okio.BufferedSource
 *  com.mbridge.msdk.thrid.okio.ByteString
 *  com.mbridge.msdk.thrid.okio.ForwardingSink
 *  com.mbridge.msdk.thrid.okio.ForwardingSource
 *  com.mbridge.msdk.thrid.okio.Okio
 *  com.mbridge.msdk.thrid.okio.Sink
 *  com.mbridge.msdk.thrid.okio.Source
 *  java.io.Closeable
 *  java.io.File
 *  java.io.Flushable
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.IllegalStateException
 *  java.lang.Long
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.security.cert.Certificate
 *  java.security.cert.CertificateEncodingException
 *  java.security.cert.CertificateException
 *  java.security.cert.CertificateFactory
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 *  java.util.NoSuchElementException
 *  javax.annotation.Nullable
 */
package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.CipherSuite;
import com.mbridge.msdk.thrid.okhttp.Handshake;
import com.mbridge.msdk.thrid.okhttp.Headers;
import com.mbridge.msdk.thrid.okhttp.HttpUrl;
import com.mbridge.msdk.thrid.okhttp.MediaType;
import com.mbridge.msdk.thrid.okhttp.Protocol;
import com.mbridge.msdk.thrid.okhttp.Request;
import com.mbridge.msdk.thrid.okhttp.RequestBody;
import com.mbridge.msdk.thrid.okhttp.Response;
import com.mbridge.msdk.thrid.okhttp.ResponseBody;
import com.mbridge.msdk.thrid.okhttp.TlsVersion;
import com.mbridge.msdk.thrid.okhttp.internal.Util;
import com.mbridge.msdk.thrid.okhttp.internal.cache.CacheRequest;
import com.mbridge.msdk.thrid.okhttp.internal.cache.CacheStrategy;
import com.mbridge.msdk.thrid.okhttp.internal.cache.DiskLruCache;
import com.mbridge.msdk.thrid.okhttp.internal.cache.InternalCache;
import com.mbridge.msdk.thrid.okhttp.internal.http.HttpHeaders;
import com.mbridge.msdk.thrid.okhttp.internal.http.StatusLine;
import com.mbridge.msdk.thrid.okhttp.internal.io.FileSystem;
import com.mbridge.msdk.thrid.okhttp.internal.platform.Platform;
import com.mbridge.msdk.thrid.okio.Buffer;
import com.mbridge.msdk.thrid.okio.BufferedSink;
import com.mbridge.msdk.thrid.okio.BufferedSource;
import com.mbridge.msdk.thrid.okio.ByteString;
import com.mbridge.msdk.thrid.okio.ForwardingSink;
import com.mbridge.msdk.thrid.okio.ForwardingSource;
import com.mbridge.msdk.thrid.okio.Okio;
import com.mbridge.msdk.thrid.okio.Sink;
import com.mbridge.msdk.thrid.okio.Source;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.annotation.Nullable;

public final class Cache
implements Closeable,
Flushable {
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;
    final DiskLruCache cache;
    private int hitCount;
    final InternalCache internalCache = new InternalCache(){

        public Response get(Request request) throws IOException {
            return Cache.this.get(request);
        }

        public CacheRequest put(Response response) throws IOException {
            return Cache.this.put(response);
        }

        public void remove(Request request) throws IOException {
            Cache.this.remove(request);
        }

        public void trackConditionalCacheHit() {
            Cache.this.trackConditionalCacheHit();
        }

        public void trackResponse(CacheStrategy cacheStrategy) {
            Cache.this.trackResponse(cacheStrategy);
        }

        public void update(Response response, Response response2) {
            Cache.this.update(response, response2);
        }
    };
    private int networkCount;
    private int requestCount;
    int writeAbortCount;
    int writeSuccessCount;

    public Cache(File file, long l) {
        this(file, l, FileSystem.SYSTEM);
    }

    Cache(File file, long l, FileSystem fileSystem) {
        this.cache = DiskLruCache.create((FileSystem)fileSystem, (File)file, (int)201105, (int)2, (long)l);
    }

    /*
     * Exception decompiling
     */
    private void abortQuietly(@Nullable DiskLruCache.Editor var1) {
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

    public static String key(HttpUrl httpUrl) {
        return ByteString.encodeUtf8((String)httpUrl.toString()).md5().hex();
    }

    static int readInt(BufferedSource bufferedSource) throws IOException {
        long l;
        String string2;
        block4 : {
            try {
                l = bufferedSource.readDecimalLong();
                string2 = bufferedSource.readUtf8LineStrict();
                if (l < 0L || l > Integer.MAX_VALUE) break block4;
            }
            catch (NumberFormatException numberFormatException) {
                throw new IOException(numberFormatException.getMessage());
            }
            if (!string2.isEmpty()) break block4;
            return (int)l;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("expected an int but was \"");
        stringBuilder.append(l);
        stringBuilder.append(string2);
        stringBuilder.append("\"");
        throw new IOException(stringBuilder.toString());
    }

    public void close() throws IOException {
        this.cache.close();
    }

    public void delete() throws IOException {
        this.cache.delete();
    }

    public File directory() {
        return this.cache.getDirectory();
    }

    public void evictAll() throws IOException {
        this.cache.evictAll();
    }

    public void flush() throws IOException {
        this.cache.flush();
    }

    /*
     * Exception decompiling
     */
    @Nullable
    Response get(Request var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl41 : ACONST_NULL : trying to set 0 previously set to 1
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

    public int hitCount() {
        Cache cache = this;
        synchronized (cache) {
            int n = this.hitCount;
            return n;
        }
    }

    public void initialize() throws IOException {
        this.cache.initialize();
    }

    public boolean isClosed() {
        return this.cache.isClosed();
    }

    public long maxSize() {
        return this.cache.getMaxSize();
    }

    public int networkCount() {
        Cache cache = this;
        synchronized (cache) {
            int n = this.networkCount;
            return n;
        }
    }

    /*
     * Exception decompiling
     */
    @Nullable
    CacheRequest put(Response var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl61 : ALOAD_0 : trying to set 1 previously set to 0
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

    void remove(Request request) throws IOException {
        this.cache.remove(Cache.key(request.url()));
    }

    public int requestCount() {
        Cache cache = this;
        synchronized (cache) {
            int n = this.requestCount;
            return n;
        }
    }

    public long size() throws IOException {
        return this.cache.size();
    }

    void trackConditionalCacheHit() {
        Cache cache = this;
        synchronized (cache) {
            this.hitCount = 1 + this.hitCount;
            return;
        }
    }

    void trackResponse(CacheStrategy cacheStrategy) {
        Cache cache = this;
        synchronized (cache) {
            this.requestCount = 1 + this.requestCount;
            if (cacheStrategy.networkRequest != null) {
                this.networkCount = 1 + this.networkCount;
            } else if (cacheStrategy.cacheResponse != null) {
                this.hitCount = 1 + this.hitCount;
            }
            return;
        }
    }

    /*
     * Exception decompiling
     */
    void update(Response var1, Response var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26 : ALOAD_0 : trying to set 1 previously set to 0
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

    public Iterator<String> urls() throws IOException {
        return new Iterator<String>(){
            boolean canRemove;
            final Iterator<DiskLruCache.Snapshot> delegate;
            @Nullable
            String nextUrl;
            {
                this.delegate = Cache.this.cache.snapshots();
            }

            /*
             * Exception decompiling
             */
            public boolean hasNext() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl9 : ALOAD_0 : trying to set 1 previously set to 0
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

            public String next() {
                if (this.hasNext()) {
                    String string2 = this.nextUrl;
                    this.nextUrl = null;
                    this.canRemove = true;
                    return string2;
                }
                throw new NoSuchElementException();
            }

            public void remove() {
                if (this.canRemove) {
                    this.delegate.remove();
                    return;
                }
                throw new IllegalStateException("remove() before next()");
            }
        };
    }

    public int writeAbortCount() {
        Cache cache = this;
        synchronized (cache) {
            int n = this.writeAbortCount;
            return n;
        }
    }

    public int writeSuccessCount() {
        Cache cache = this;
        synchronized (cache) {
            int n = this.writeSuccessCount;
            return n;
        }
    }

    private final class CacheRequestImpl
    implements CacheRequest {
        private Sink body;
        private Sink cacheOut;
        boolean done;
        private final DiskLruCache.Editor editor;

        CacheRequestImpl(final DiskLruCache.Editor editor) {
            Sink sink;
            this.editor = editor;
            this.cacheOut = sink = editor.newSink(1);
            this.body = new ForwardingSink(sink){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public void close() throws IOException {
                    Cache cache;
                    Cache cache2 = cache = Cache.this;
                    synchronized (cache2) {
                        if (CacheRequestImpl.this.done) {
                            return;
                        }
                        CacheRequestImpl.this.done = true;
                        Cache cache3 = Cache.this;
                        cache3.writeSuccessCount = 1 + cache3.writeSuccessCount;
                    }
                    super.close();
                    editor.commit();
                }
            };
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void abort() {
            Cache cache;
            Cache cache2 = cache = Cache.this;
            synchronized (cache2) {
                if (this.done) {
                    return;
                }
                this.done = true;
                Cache cache3 = Cache.this;
                cache3.writeAbortCount = 1 + cache3.writeAbortCount;
            }
            Util.closeQuietly((Closeable)this.cacheOut);
            try {
                this.editor.abort();
                return;
            }
            catch (IOException iOException) {}
        }

        public Sink body() {
            return this.body;
        }

    }

    private static class CacheResponseBody
    extends ResponseBody {
        private final BufferedSource bodySource;
        @Nullable
        private final String contentLength;
        @Nullable
        private final String contentType;
        final DiskLruCache.Snapshot snapshot;

        CacheResponseBody(final DiskLruCache.Snapshot snapshot, String string2, String string3) {
            this.snapshot = snapshot;
            this.contentType = string2;
            this.contentLength = string3;
            this.bodySource = Okio.buffer((Source)new ForwardingSource(snapshot.getSource(1)){

                public void close() throws IOException {
                    snapshot.close();
                    super.close();
                }
            });
        }

        /*
         * Exception decompiling
         */
        public long contentLength() {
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

        public MediaType contentType() {
            String string2 = this.contentType;
            if (string2 != null) {
                return MediaType.parse((String)string2);
            }
            return null;
        }

        public BufferedSource source() {
            return this.bodySource;
        }

    }

    private static final class Entry {
        private static final String RECEIVED_MILLIS;
        private static final String SENT_MILLIS;
        private final int code;
        @Nullable
        private final Handshake handshake;
        private final String message;
        private final Protocol protocol;
        private final long receivedResponseMillis;
        private final String requestMethod;
        private final Headers responseHeaders;
        private final long sentRequestMillis;
        private final String url;
        private final Headers varyHeaders;

        static {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Platform.get().getPrefix());
            stringBuilder.append("-Sent-Millis");
            SENT_MILLIS = stringBuilder.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(Platform.get().getPrefix());
            stringBuilder2.append("-Received-Millis");
            RECEIVED_MILLIS = stringBuilder2.toString();
        }

        Entry(Response response) {
            this.url = response.request().url().toString();
            this.varyHeaders = HttpHeaders.varyHeaders((Response)response);
            this.requestMethod = response.request().method();
            this.protocol = response.protocol();
            this.code = response.code();
            this.message = response.message();
            this.responseHeaders = response.headers();
            this.handshake = response.handshake();
            this.sentRequestMillis = response.sentRequestAtMillis();
            this.receivedResponseMillis = response.receivedResponseAtMillis();
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        Entry(Source source) throws IOException {
            try {
                BufferedSource bufferedSource = Okio.buffer((Source)source);
                this.url = bufferedSource.readUtf8LineStrict();
                this.requestMethod = bufferedSource.readUtf8LineStrict();
                Headers.Builder builder = new Headers.Builder();
                int n = Cache.readInt(bufferedSource);
                int n2 = 0;
                for (int i = 0; i < n; ++i) {
                    builder.addLenient(bufferedSource.readUtf8LineStrict());
                }
                this.varyHeaders = builder.build();
                StatusLine statusLine = StatusLine.parse((String)bufferedSource.readUtf8LineStrict());
                this.protocol = statusLine.protocol;
                this.code = statusLine.code;
                this.message = statusLine.message;
                Headers.Builder builder2 = new Headers.Builder();
                int n3 = Cache.readInt(bufferedSource);
                while (n2 < n3) {
                    builder2.addLenient(bufferedSource.readUtf8LineStrict());
                    ++n2;
                }
                String string2 = SENT_MILLIS;
                String string3 = builder2.get(string2);
                String string4 = RECEIVED_MILLIS;
                String string5 = builder2.get(string4);
                builder2.removeAll(string2);
                builder2.removeAll(string4);
                long l = 0L;
                long l2 = string3 != null ? Long.parseLong((String)string3) : l;
                this.sentRequestMillis = l2;
                if (string5 != null) {
                    l = Long.parseLong((String)string5);
                }
                this.receivedResponseMillis = l;
                this.responseHeaders = builder2.build();
                if (this.isHttps()) {
                    String string6 = bufferedSource.readUtf8LineStrict();
                    if (string6.length() > 0) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("expected \"\" but was \"");
                        stringBuilder.append(string6);
                        stringBuilder.append("\"");
                        throw new IOException(stringBuilder.toString());
                    }
                    CipherSuite cipherSuite = CipherSuite.forJavaName((String)bufferedSource.readUtf8LineStrict());
                    List<Certificate> list = this.readCertificateList(bufferedSource);
                    List<Certificate> list2 = this.readCertificateList(bufferedSource);
                    TlsVersion tlsVersion = !bufferedSource.exhausted() ? TlsVersion.forJavaName((String)bufferedSource.readUtf8LineStrict()) : TlsVersion.SSL_3_0;
                    this.handshake = Handshake.get((TlsVersion)tlsVersion, (CipherSuite)cipherSuite, list, list2);
                    return;
                } else {
                    this.handshake = null;
                }
                return;
            }
            finally {
                source.close();
            }
        }

        private boolean isHttps() {
            return this.url.startsWith("https://");
        }

        private List<Certificate> readCertificateList(BufferedSource bufferedSource) throws IOException {
            CertificateFactory certificateFactory;
            ArrayList arrayList;
            int n = Cache.readInt(bufferedSource);
            if (n == -1) {
                return Collections.emptyList();
            }
            try {
                certificateFactory = CertificateFactory.getInstance((String)"X.509");
                arrayList = new ArrayList(n);
            }
            catch (CertificateException certificateException) {
                IOException iOException;
                iOException = new IOException(certificateException.getMessage());
                throw iOException;
            }
            for (int i = 0; i < n; ++i) {
                String string2 = bufferedSource.readUtf8LineStrict();
                Buffer buffer = new Buffer();
                buffer.write(ByteString.decodeBase64((String)string2));
                arrayList.add((Object)certificateFactory.generateCertificate(buffer.inputStream()));
            }
            return arrayList;
        }

        private void writeCertList(BufferedSink bufferedSink, List<Certificate> list) throws IOException {
            int n;
            bufferedSink.writeDecimalLong((long)list.size()).writeByte(10);
            try {
                n = list.size();
            }
            catch (CertificateEncodingException certificateEncodingException) {
                IOException iOException;
                iOException = new IOException(certificateEncodingException.getMessage());
                throw iOException;
            }
            for (int i = 0; i < n; ++i) {
                bufferedSink.writeUtf8(ByteString.of((byte[])((Certificate)list.get(i)).getEncoded()).base64()).writeByte(10);
            }
            return;
        }

        public boolean matches(Request request, Response response) {
            return this.url.equals((Object)request.url().toString()) && this.requestMethod.equals((Object)request.method()) && HttpHeaders.varyMatches((Response)response, (Headers)this.varyHeaders, (Request)request);
        }

        public Response response(DiskLruCache.Snapshot snapshot) {
            String string2 = this.responseHeaders.get("Content-Type");
            String string3 = this.responseHeaders.get("Content-Length");
            Request request = new Request.Builder().url(this.url).method(this.requestMethod, null).headers(this.varyHeaders).build();
            return new Response.Builder().request(request).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body((ResponseBody)new CacheResponseBody(snapshot, string2, string3)).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
        }

        public void writeTo(DiskLruCache.Editor editor) throws IOException {
            int n = 0;
            BufferedSink bufferedSink = Okio.buffer((Sink)editor.newSink(0));
            bufferedSink.writeUtf8(this.url).writeByte(10);
            bufferedSink.writeUtf8(this.requestMethod).writeByte(10);
            bufferedSink.writeDecimalLong((long)this.varyHeaders.size()).writeByte(10);
            int n2 = this.varyHeaders.size();
            for (int i = 0; i < n2; ++i) {
                bufferedSink.writeUtf8(this.varyHeaders.name(i)).writeUtf8(": ").writeUtf8(this.varyHeaders.value(i)).writeByte(10);
            }
            bufferedSink.writeUtf8(new StatusLine(this.protocol, this.code, this.message).toString()).writeByte(10);
            bufferedSink.writeDecimalLong((long)(2 + this.responseHeaders.size())).writeByte(10);
            int n3 = this.responseHeaders.size();
            while (n < n3) {
                bufferedSink.writeUtf8(this.responseHeaders.name(n)).writeUtf8(": ").writeUtf8(this.responseHeaders.value(n)).writeByte(10);
                ++n;
            }
            bufferedSink.writeUtf8(SENT_MILLIS).writeUtf8(": ").writeDecimalLong(this.sentRequestMillis).writeByte(10);
            bufferedSink.writeUtf8(RECEIVED_MILLIS).writeUtf8(": ").writeDecimalLong(this.receivedResponseMillis).writeByte(10);
            if (this.isHttps()) {
                bufferedSink.writeByte(10);
                bufferedSink.writeUtf8(this.handshake.cipherSuite().javaName()).writeByte(10);
                this.writeCertList(bufferedSink, (List<Certificate>)this.handshake.peerCertificates());
                this.writeCertList(bufferedSink, (List<Certificate>)this.handshake.localCertificates());
                bufferedSink.writeUtf8(this.handshake.tlsVersion().javaName()).writeByte(10);
            }
            bufferedSink.close();
        }
    }

}

