/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSourceException
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource$RequestProperties
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Predicate
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  java.io.EOFException
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InterruptedIOException
 *  java.io.OutputStream
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.NoRouteToHostException
 *  java.net.ProtocolException
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicReference
 *  java.util.regex.Pattern
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSourceException;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.TransferListener;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Predicate;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

public class DefaultHttpDataSource
implements HttpDataSource {
    private static final Pattern CONTENT_RANGE_HEADER = Pattern.compile((String)"^bytes (\\d+)-(\\d+)/(\\d+)$");
    public static final int DEFAULT_CONNECT_TIMEOUT_MILLIS = 8000;
    public static final int DEFAULT_READ_TIMEOUT_MILLIS = 8000;
    private static final long MAX_BYTES_TO_DRAIN = 2048L;
    private static final int MAX_REDIRECTS = 20;
    private static final String TAG = "DefaultHttpDataSource";
    private static final AtomicReference<byte[]> skipBufferReference = new AtomicReference();
    private final boolean allowCrossProtocolRedirects;
    private long bytesRead;
    private long bytesSkipped;
    private long bytesToRead;
    private long bytesToSkip;
    private final int connectTimeoutMillis;
    private HttpURLConnection connection;
    private final Predicate<String> contentTypePredicate;
    private DataSpec dataSpec;
    private final HttpDataSource.RequestProperties defaultRequestProperties;
    private InputStream inputStream;
    private final TransferListener<? super DefaultHttpDataSource> listener;
    private boolean opened;
    private final int readTimeoutMillis;
    private final HttpDataSource.RequestProperties requestProperties;
    private final String userAgent;

    public DefaultHttpDataSource(String string, Predicate<String> predicate) {
        this(string, predicate, null);
    }

    public DefaultHttpDataSource(String string, Predicate<String> predicate, TransferListener<? super DefaultHttpDataSource> transferListener) {
        this(string, predicate, transferListener, 8000, 8000);
    }

    public DefaultHttpDataSource(String string, Predicate<String> predicate, TransferListener<? super DefaultHttpDataSource> transferListener, int n2, int n3) {
        this(string, predicate, transferListener, n2, n3, false, null);
    }

    public DefaultHttpDataSource(String string, Predicate<String> predicate, TransferListener<? super DefaultHttpDataSource> transferListener, int n2, int n3, boolean bl, HttpDataSource.RequestProperties requestProperties) {
        this.userAgent = Assertions.checkNotEmpty((String)string);
        this.contentTypePredicate = predicate;
        this.listener = transferListener;
        this.requestProperties = new HttpDataSource.RequestProperties();
        this.connectTimeoutMillis = n2;
        this.readTimeoutMillis = n3;
        this.allowCrossProtocolRedirects = bl;
        this.defaultRequestProperties = requestProperties;
    }

    private void closeConnectionQuietly() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            try {
                MintegralNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
            }
            catch (Exception exception) {
                Log.e((String)TAG, (String)"Unexpected error while disconnecting", (Throwable)exception);
            }
            this.connection = null;
        }
    }

    /*
     * Exception decompiling
     */
    private static long getContentLength(HttpURLConnection var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl127 : LLOAD_2 : trying to set 1 previously set to 0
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

    private static URL handleRedirect(URL uRL, String string) throws IOException {
        if (string != null) {
            URL uRL2 = new URL(uRL, string);
            String string2 = uRL2.getProtocol();
            if (!"https".equals((Object)string2)) {
                if ("http".equals((Object)string2)) {
                    return uRL2;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unsupported protocol redirect: ");
                stringBuilder.append(string2);
                throw new ProtocolException(stringBuilder.toString());
            }
            return uRL2;
        }
        throw new ProtocolException("Null location redirect");
    }

    private HttpURLConnection makeConnection(DataSpec dataSpec) throws IOException {
        NoRouteToHostException noRouteToHostException;
        int n2;
        URL uRL = new URL(dataSpec.uri.toString());
        byte[] arrby = dataSpec.postBody;
        long l2 = dataSpec.position;
        long l3 = dataSpec.length;
        boolean bl = dataSpec.isFlagSet(1);
        if (!this.allowCrossProtocolRedirects) {
            return this.makeConnection(uRL, arrby, l2, l3, bl, true);
        }
        int n3 = 0;
        do {
            n2 = n3 + 1;
            if (n3 > 20) break;
            URL uRL2 = uRL;
            byte[] arrby2 = arrby;
            long l4 = l2;
            long l5 = l2;
            HttpURLConnection httpURLConnection = this.makeConnection(uRL2, arrby2, l4, l3, bl, false);
            int n4 = MintegralNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection);
            if (n4 != 300 && n4 != 301 && n4 != 302 && n4 != 303 && (arrby != null || n4 != 307 && n4 != 308)) {
                return httpURLConnection;
            }
            String string = httpURLConnection.getHeaderField("Location");
            MintegralNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
            uRL = DefaultHttpDataSource.handleRedirect(uRL, string);
            n3 = n2;
            l2 = l5;
            arrby = null;
        } while (true);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Too many redirects: ");
        stringBuilder.append(n2);
        noRouteToHostException = new NoRouteToHostException(stringBuilder.toString());
        throw noRouteToHostException;
    }

    private HttpURLConnection makeConnection(URL uRL, byte[] arrby, long l2, long l3, boolean bl, boolean bl2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection)uRL.openConnection();
        httpURLConnection.setConnectTimeout(this.connectTimeoutMillis);
        httpURLConnection.setReadTimeout(this.readTimeoutMillis);
        HttpDataSource.RequestProperties requestProperties = this.defaultRequestProperties;
        if (requestProperties != null) {
            for (Map.Entry entry : requestProperties.getSnapshot().entrySet()) {
                httpURLConnection.setRequestProperty((String)entry.getKey(), (String)entry.getValue());
            }
        }
        for (Map.Entry entry : this.requestProperties.getSnapshot().entrySet()) {
            httpURLConnection.setRequestProperty((String)entry.getKey(), (String)entry.getValue());
        }
        if (l2 != 0L || l3 != -1L) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bytes=");
            stringBuilder.append(l2);
            stringBuilder.append("-");
            String string = stringBuilder.toString();
            if (l3 != -1L) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string);
                stringBuilder2.append(l2 + l3 - 1L);
                string = stringBuilder2.toString();
            }
            httpURLConnection.setRequestProperty("Range", string);
        }
        httpURLConnection.setRequestProperty("User-Agent", this.userAgent);
        if (!bl) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(bl2);
        boolean bl3 = arrby != null;
        httpURLConnection.setDoOutput(bl3);
        if (arrby != null) {
            httpURLConnection.setRequestMethod("POST");
            if (arrby.length != 0) {
                httpURLConnection.setFixedLengthStreamingMode(arrby.length);
                httpURLConnection.connect();
                OutputStream outputStream = MintegralNetworkBridge.urlConnectionGetOutputStream((URLConnection)httpURLConnection);
                outputStream.write(arrby);
                outputStream.close();
                return httpURLConnection;
            }
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    /*
     * Exception decompiling
     */
    private static void maybeTerminateInputStream(HttpURLConnection var0, long var1) {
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

    private int readInternal(byte[] arrby, int n2, int n3) throws IOException {
        int n4;
        if (n3 == 0) {
            return 0;
        }
        long l2 = this.bytesToRead;
        if (l2 != -1L) {
            long l3 = l2 - this.bytesRead;
            if (l3 == 0L) {
                return -1;
            }
            n3 = (int)Math.min((long)n3, (long)l3);
        }
        if ((n4 = this.inputStream.read(arrby, n2, n3)) == -1) {
            if (this.bytesToRead == -1L) {
                return -1;
            }
            throw new EOFException();
        }
        this.bytesRead += (long)n4;
        TransferListener<? super DefaultHttpDataSource> transferListener = this.listener;
        if (transferListener != null) {
            transferListener.onBytesTransferred(this, n4);
        }
        return n4;
    }

    private void skipInternal() throws IOException {
        long l2;
        long l3;
        if (this.bytesSkipped == this.bytesToSkip) {
            return;
        }
        byte[] arrby = (byte[])skipBufferReference.getAndSet(null);
        if (arrby == null) {
            arrby = new byte[4096];
        }
        while ((l3 = this.bytesSkipped) != (l2 = this.bytesToSkip)) {
            int n2 = (int)Math.min((long)(l2 - l3), (long)arrby.length);
            int n3 = this.inputStream.read(arrby, 0, n2);
            if (!Thread.currentThread().isInterrupted()) {
                if (n3 != -1) {
                    this.bytesSkipped += (long)n3;
                    TransferListener<? super DefaultHttpDataSource> transferListener = this.listener;
                    if (transferListener == null) continue;
                    transferListener.onBytesTransferred(this, n3);
                    continue;
                }
                throw new EOFException();
            }
            throw new InterruptedIOException();
        }
        skipBufferReference.set((Object)arrby);
    }

    protected final long bytesRead() {
        return this.bytesRead;
    }

    protected final long bytesRemaining() {
        long l2 = this.bytesToRead;
        if (l2 == -1L) {
            return l2;
        }
        return l2 - this.bytesRead;
    }

    protected final long bytesSkipped() {
        return this.bytesSkipped;
    }

    public void clearAllRequestProperties() {
        this.requestProperties.clear();
    }

    public void clearRequestProperty(String string) {
        Assertions.checkNotNull((Object)string);
        this.requestProperties.remove(string);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            if (this.inputStream == null) return;
            DefaultHttpDataSource.maybeTerminateInputStream(this.connection, this.bytesRemaining());
            try {
                this.inputStream.close();
                return;
            }
            catch (IOException iOException) {
                throw new HttpDataSource.HttpDataSourceException(iOException, this.dataSpec, 3);
            }
        }
        finally {
            this.inputStream = null;
            this.closeConnectionQuietly();
            if (this.opened) {
                this.opened = false;
                TransferListener<? super DefaultHttpDataSource> transferListener = this.listener;
                if (transferListener != null) {
                    transferListener.onTransferEnd(this);
                }
            }
        }
    }

    protected final HttpURLConnection getConnection() {
        return this.connection;
    }

    public Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse((String)httpURLConnection.getURL().toString());
    }

    public long open(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        int n2;
        block15 : {
            long l2;
            HttpURLConnection httpURLConnection;
            this.dataSpec = dataSpec;
            this.bytesRead = l2 = 0L;
            this.bytesSkipped = l2;
            try {
                this.connection = httpURLConnection = this.makeConnection(dataSpec);
            }
            catch (IOException iOException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to connect to ");
                stringBuilder.append(dataSpec.uri.toString());
                throw new HttpDataSource.HttpDataSourceException(stringBuilder.toString(), iOException, dataSpec, 1);
            }
            try {
                n2 = MintegralNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection);
                if (n2 < 200 || n2 > 299) break block15;
            }
            catch (IOException iOException) {
                this.closeConnectionQuietly();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to connect to ");
                stringBuilder.append(dataSpec.uri.toString());
                throw new HttpDataSource.HttpDataSourceException(stringBuilder.toString(), iOException, dataSpec, 1);
            }
            String string = this.connection.getContentType();
            Predicate<String> predicate = this.contentTypePredicate;
            if (predicate != null && !predicate.evaluate((Object)string)) {
                this.closeConnectionQuietly();
                throw new HttpDataSource.InvalidContentTypeException(string, dataSpec);
            }
            if (n2 == 200 && dataSpec.position != l2) {
                l2 = dataSpec.position;
            }
            this.bytesToSkip = l2;
            if (!dataSpec.isFlagSet(1)) {
                long l3 = dataSpec.length;
                long l4 = -1L;
                if (l3 != l4) {
                    this.bytesToRead = dataSpec.length;
                } else {
                    long l5 = DefaultHttpDataSource.getContentLength(this.connection);
                    if (l5 != l4) {
                        l4 = l5 - this.bytesToSkip;
                    }
                    this.bytesToRead = l4;
                }
            } else {
                this.bytesToRead = dataSpec.length;
            }
            try {
                this.inputStream = MintegralNetworkBridge.urlConnectionGetInputStream((URLConnection)this.connection);
            }
            catch (IOException iOException) {
                this.closeConnectionQuietly();
                throw new HttpDataSource.HttpDataSourceException(iOException, dataSpec, 1);
            }
            this.opened = true;
            TransferListener<? super DefaultHttpDataSource> transferListener = this.listener;
            if (transferListener != null) {
                transferListener.onTransferStart(this, dataSpec);
            }
            return this.bytesToRead;
        }
        Map map = this.connection.getHeaderFields();
        this.closeConnectionQuietly();
        HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(n2, map, dataSpec);
        if (n2 == 416) {
            invalidResponseCodeException.initCause((Throwable)new DataSourceException(0));
        }
        throw invalidResponseCodeException;
    }

    public int read(byte[] arrby, int n2, int n3) throws HttpDataSource.HttpDataSourceException {
        try {
            this.skipInternal();
            int n4 = this.readInternal(arrby, n2, n3);
            return n4;
        }
        catch (IOException iOException) {
            throw new HttpDataSource.HttpDataSourceException(iOException, this.dataSpec, 2);
        }
    }

    public void setRequestProperty(String string, String string2) {
        Assertions.checkNotNull((Object)string);
        Assertions.checkNotNull((Object)string2);
        this.requestProperties.set(string, string2);
    }
}

