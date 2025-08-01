/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.media.MediaUploadErrorHandler
 *  com.google.api.client.http.AbstractInputStreamContent
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.util.ByteStreams
 *  com.google.api.client.util.Preconditions
 *  java.io.BufferedInputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Byte
 *  java.lang.Double
 *  java.lang.Enum
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Map
 */
package com.google.api.client.googleapis.media;

import com.google.api.client.googleapis.MethodOverride;
import com.google.api.client.googleapis.media.MediaHttpUploaderProgressListener;
import com.google.api.client.googleapis.media.MediaUploadErrorHandler;
import com.google.api.client.http.AbstractInputStreamContent;
import com.google.api.client.http.ByteArrayContent;
import com.google.api.client.http.EmptyContent;
import com.google.api.client.http.GZipEncoding;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpEncoding;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.InputStreamContent;
import com.google.api.client.http.MultipartContent;
import com.google.api.client.util.ByteStreams;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sleeper;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

public final class MediaHttpUploader {
    public static final String CONTENT_LENGTH_HEADER = "X-Upload-Content-Length";
    public static final String CONTENT_TYPE_HEADER = "X-Upload-Content-Type";
    public static final int DEFAULT_CHUNK_SIZE = 10485760;
    private static final int KB = 1024;
    static final int MB = 1048576;
    public static final int MINIMUM_CHUNK_SIZE = 262144;
    private Byte cachedByte;
    private int chunkSize = 10485760;
    private InputStream contentInputStream;
    private int currentChunkLength;
    private HttpRequest currentRequest;
    private byte[] currentRequestContentBuffer;
    private boolean directUploadEnabled;
    private boolean disableGZipContent;
    private HttpHeaders initiationHeaders = new HttpHeaders();
    private String initiationRequestMethod = "POST";
    private boolean isMediaContentLengthCalculated;
    private final AbstractInputStreamContent mediaContent;
    private long mediaContentLength;
    String mediaContentLengthStr = "*";
    private HttpContent metadata;
    private MediaHttpUploaderProgressListener progressListener;
    private final HttpRequestFactory requestFactory;
    Sleeper sleeper = Sleeper.DEFAULT;
    private long totalBytesClientSent;
    private long totalBytesServerReceived;
    private final HttpTransport transport;
    private UploadState uploadState = UploadState.NOT_STARTED;

    public MediaHttpUploader(AbstractInputStreamContent abstractInputStreamContent, HttpTransport httpTransport, HttpRequestInitializer httpRequestInitializer) {
        this.mediaContent = (AbstractInputStreamContent)Preconditions.checkNotNull((Object)abstractInputStreamContent);
        this.transport = (HttpTransport)Preconditions.checkNotNull((Object)httpTransport);
        HttpRequestFactory httpRequestFactory = httpRequestInitializer == null ? httpTransport.createRequestFactory() : httpTransport.createRequestFactory(httpRequestInitializer);
        this.requestFactory = httpRequestFactory;
    }

    private HttpResponse directUpload(GenericUrl genericUrl) throws IOException {
        this.updateStateAndNotifyListener(UploadState.MEDIA_IN_PROGRESS);
        Object object = this.mediaContent;
        if (this.metadata != null) {
            MultipartContent multipartContent = new MultipartContent();
            Object[] arrobject = new HttpContent[]{this.metadata, this.mediaContent};
            object = multipartContent.setContentParts((Collection<? extends HttpContent>)Arrays.asList((Object[])arrobject));
            genericUrl.put("uploadType", (Object)"multipart");
        } else {
            genericUrl.put("uploadType", (Object)"media");
        }
        HttpRequest httpRequest = this.requestFactory.buildRequest(this.initiationRequestMethod, genericUrl, (HttpContent)object);
        httpRequest.getHeaders().putAll((Map<? extends String, ?>)this.initiationHeaders);
        HttpResponse httpResponse = this.executeCurrentRequest(httpRequest);
        try {
            if (this.isMediaLengthKnown()) {
                this.totalBytesServerReceived = this.getMediaContentLength();
            }
            this.updateStateAndNotifyListener(UploadState.MEDIA_COMPLETE);
            return httpResponse;
        }
        catch (Throwable throwable) {
            httpResponse.disconnect();
            throw throwable;
        }
    }

    private HttpResponse executeCurrentRequest(HttpRequest httpRequest) throws IOException {
        if (!this.disableGZipContent && !(httpRequest.getContent() instanceof EmptyContent)) {
            httpRequest.setEncoding((HttpEncoding)new GZipEncoding());
        }
        return this.executeCurrentRequestWithoutGZip(httpRequest);
    }

    private HttpResponse executeCurrentRequestWithoutGZip(HttpRequest httpRequest) throws IOException {
        new MethodOverride().intercept(httpRequest);
        httpRequest.setThrowExceptionOnExecuteError(false);
        return httpRequest.execute();
    }

    private HttpResponse executeUploadInitiation(GenericUrl genericUrl) throws IOException {
        this.updateStateAndNotifyListener(UploadState.INITIATION_STARTED);
        genericUrl.put("uploadType", (Object)"resumable");
        HttpContent httpContent = this.metadata;
        if (httpContent == null) {
            httpContent = new EmptyContent();
        }
        HttpRequest httpRequest = this.requestFactory.buildRequest(this.initiationRequestMethod, genericUrl, httpContent);
        this.initiationHeaders.set(CONTENT_TYPE_HEADER, this.mediaContent.getType());
        if (this.isMediaLengthKnown()) {
            this.initiationHeaders.set(CONTENT_LENGTH_HEADER, this.getMediaContentLength());
        }
        httpRequest.getHeaders().putAll((Map<? extends String, ?>)this.initiationHeaders);
        HttpResponse httpResponse = this.executeCurrentRequest(httpRequest);
        try {
            this.updateStateAndNotifyListener(UploadState.INITIATION_COMPLETE);
            return httpResponse;
        }
        catch (Throwable throwable) {
            httpResponse.disconnect();
            throw throwable;
        }
    }

    private long getMediaContentLength() throws IOException {
        if (!this.isMediaContentLengthCalculated) {
            this.mediaContentLength = this.mediaContent.getLength();
            this.isMediaContentLengthCalculated = true;
        }
        return this.mediaContentLength;
    }

    private long getNextByteIndex(String string) {
        if (string == null) {
            return 0L;
        }
        return 1L + Long.parseLong((String)string.substring(1 + string.indexOf(45)));
    }

    private boolean isMediaLengthKnown() throws IOException {
        return this.getMediaContentLength() >= 0L;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private HttpResponse resumableUpload(GenericUrl var1_1) throws IOException {
        block23 : {
            var2_2 = this.executeUploadInitiation(var1_1);
            if (!var2_2.isSuccessStatusCode()) {
                return var2_2;
            }
            try {
                var3_3 = new GenericUrl(var2_2.getHeaders().getLocation());
            }
            catch (Throwable var17_13) {
                var2_2.disconnect();
                throw var17_13;
            }
            var2_2.disconnect();
            this.contentInputStream = var4_4 = this.mediaContent.getInputStream();
            if (!var4_4.markSupported() && this.isMediaLengthKnown()) {
                this.contentInputStream = new BufferedInputStream(this.contentInputStream);
            }
            block12 : do {
                block20 : {
                    block19 : {
                        this.currentRequest = this.requestFactory.buildPutRequest(var3_3, null);
                        this.setContentAndHeadersOnCurrentRequest();
                        new MediaUploadErrorHandler(this, this.currentRequest);
                        var6_5 = this.isMediaLengthKnown() != false ? this.executeCurrentRequestWithoutGZip(this.currentRequest) : this.executeCurrentRequest(this.currentRequest);
                        if (!var6_5.isSuccessStatusCode()) break block19;
                        this.totalBytesServerReceived = this.getMediaContentLength();
                        if (this.mediaContent.getCloseInputStream()) {
                            this.contentInputStream.close();
                        }
                        this.updateStateAndNotifyListener(UploadState.MEDIA_COMPLETE);
                        return var6_5;
                    }
                    if (var6_5.getStatusCode() == 308) break block20;
                    return var6_5;
                }
                var8_6 = var6_5.getHeaders().getLocation();
                if (var8_6 == null) ** GOTO lbl32
                var3_3 = new GenericUrl(var8_6);
lbl32: // 2 sources:
                var9_7 = this.getNextByteIndex(var6_5.getHeaders().getRange());
                var11_8 = var9_7 - this.totalBytesServerReceived;
                var13_9 = true;
                if (var11_8 < 0L) break;
                if (var11_8 > (long)this.currentChunkLength) break;
                var14_10 = true;
lbl39: // 2 sources:
                do {
                    block22 : {
                        Preconditions.checkState((boolean)var14_10);
                        var15_11 = (long)this.currentChunkLength - var11_8;
                        if (!this.isMediaLengthKnown()) break block22;
                        ** if (var15_11 <= 0L) goto lbl51
lbl-1000: // 1 sources:
                        {
                            this.contentInputStream.reset();
                            if (var11_8 != this.contentInputStream.skip(var11_8)) break block23;
lbl48: // 2 sources:
                            do {
                                Preconditions.checkState((boolean)var13_9);
                                ** GOTO lbl56
                                break;
                            } while (true);
                        }
lbl51: // 1 sources:
                        ** GOTO lbl56
                    }
                    if (var15_11 != 0L) ** GOTO lbl56
                    try {
                        this.currentRequestContentBuffer = null;
lbl56: // 4 sources:
                        this.totalBytesServerReceived = var9_7;
                        this.updateStateAndNotifyListener(UploadState.MEDIA_IN_PROGRESS);
                        continue block12;
                    }
                    catch (Throwable var7_12) {
                        throw var7_12;
                    }
                    finally {
                        var6_5.disconnect();
                        continue block12;
                    }
                    break;
                } while (true);
                break;
            } while (true);
            var14_10 = false;
            ** while (true)
        }
        var13_9 = false;
        ** while (true)
    }

    private void setContentAndHeadersOnCurrentRequest() throws IOException {
        AbstractInputStreamContent abstractInputStreamContent;
        int n2 = this.isMediaLengthKnown() ? (int)Math.min((long)this.chunkSize, (long)(this.getMediaContentLength() - this.totalBytesServerReceived)) : this.chunkSize;
        if (this.isMediaLengthKnown()) {
            this.contentInputStream.mark(n2);
            InputStream inputStream = this.contentInputStream;
            long l2 = n2;
            InputStream inputStream2 = ByteStreams.limit((InputStream)inputStream, (long)l2);
            abstractInputStreamContent = new InputStreamContent(this.mediaContent.getType(), inputStream2).setRetrySupported(true).setLength(l2).setCloseInputStream(false);
            this.mediaContentLengthStr = String.valueOf((long)this.getMediaContentLength());
        } else {
            int n3;
            int n4;
            byte[] arrby = this.currentRequestContentBuffer;
            if (arrby == null) {
                Byte by = this.cachedByte;
                n4 = by == null ? n2 + 1 : n2;
                byte[] arrby2 = new byte[n2 + 1];
                this.currentRequestContentBuffer = arrby2;
                if (by != null) {
                    arrby2[0] = by;
                }
                n3 = 0;
            } else {
                n3 = (int)(this.totalBytesClientSent - this.totalBytesServerReceived);
                System.arraycopy((Object)arrby, (int)(this.currentChunkLength - n3), (Object)arrby, (int)0, (int)n3);
                Byte by = this.cachedByte;
                if (by != null) {
                    this.currentRequestContentBuffer[n3] = by;
                }
                n4 = n2 - n3;
            }
            int n5 = ByteStreams.read((InputStream)this.contentInputStream, (byte[])this.currentRequestContentBuffer, (int)(n2 + 1 - n4), (int)n4);
            if (n5 < n4) {
                int n6 = n3 + Math.max((int)0, (int)n5);
                if (this.cachedByte != null) {
                    ++n6;
                    this.cachedByte = null;
                }
                if (this.mediaContentLengthStr.equals((Object)"*")) {
                    this.mediaContentLengthStr = String.valueOf((long)(this.totalBytesServerReceived + (long)n6));
                }
                n2 = n6;
            } else {
                this.cachedByte = this.currentRequestContentBuffer[n2];
            }
            abstractInputStreamContent = new ByteArrayContent(this.mediaContent.getType(), this.currentRequestContentBuffer, 0, n2);
            this.totalBytesClientSent = this.totalBytesServerReceived + (long)n2;
        }
        this.currentChunkLength = n2;
        this.currentRequest.setContent((HttpContent)abstractInputStreamContent);
        if (n2 == 0) {
            HttpHeaders httpHeaders = this.currentRequest.getHeaders();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bytes */");
            stringBuilder.append(this.mediaContentLengthStr);
            httpHeaders.setContentRange(stringBuilder.toString());
            return;
        }
        HttpHeaders httpHeaders = this.currentRequest.getHeaders();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bytes ");
        stringBuilder.append(this.totalBytesServerReceived);
        stringBuilder.append("-");
        stringBuilder.append(this.totalBytesServerReceived + (long)n2 - 1L);
        stringBuilder.append("/");
        stringBuilder.append(this.mediaContentLengthStr);
        httpHeaders.setContentRange(stringBuilder.toString());
    }

    private void updateStateAndNotifyListener(UploadState uploadState) throws IOException {
        this.uploadState = uploadState;
        MediaHttpUploaderProgressListener mediaHttpUploaderProgressListener = this.progressListener;
        if (mediaHttpUploaderProgressListener != null) {
            mediaHttpUploaderProgressListener.progressChanged(this);
        }
    }

    public int getChunkSize() {
        return this.chunkSize;
    }

    public boolean getDisableGZipContent() {
        return this.disableGZipContent;
    }

    public HttpHeaders getInitiationHeaders() {
        return this.initiationHeaders;
    }

    public String getInitiationRequestMethod() {
        return this.initiationRequestMethod;
    }

    public HttpContent getMediaContent() {
        return this.mediaContent;
    }

    public HttpContent getMetadata() {
        return this.metadata;
    }

    public long getNumBytesUploaded() {
        return this.totalBytesServerReceived;
    }

    public double getProgress() throws IOException {
        Preconditions.checkArgument((boolean)this.isMediaLengthKnown(), (Object)"Cannot call getProgress() if the specified AbstractInputStreamContent has no content length. Use  getNumBytesUploaded() to denote progress instead.");
        if (this.getMediaContentLength() == 0L) {
            return 0.0;
        }
        double d2 = this.totalBytesServerReceived;
        double d3 = this.getMediaContentLength();
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        return d2 / d3;
    }

    public MediaHttpUploaderProgressListener getProgressListener() {
        return this.progressListener;
    }

    public Sleeper getSleeper() {
        return this.sleeper;
    }

    public HttpTransport getTransport() {
        return this.transport;
    }

    public UploadState getUploadState() {
        return this.uploadState;
    }

    public boolean isDirectUploadEnabled() {
        return this.directUploadEnabled;
    }

    void serverErrorCallback() throws IOException {
        Preconditions.checkNotNull((Object)this.currentRequest, (Object)"The current request should not be null");
        this.currentRequest.setContent((HttpContent)new EmptyContent());
        HttpHeaders httpHeaders = this.currentRequest.getHeaders();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bytes */");
        stringBuilder.append(this.mediaContentLengthStr);
        httpHeaders.setContentRange(stringBuilder.toString());
    }

    public MediaHttpUploader setChunkSize(int n2) {
        boolean bl = n2 > 0 && n2 % 262144 == 0;
        Preconditions.checkArgument((boolean)bl, (Object)"chunkSize must be a positive multiple of 262144.");
        this.chunkSize = n2;
        return this;
    }

    public MediaHttpUploader setDirectUploadEnabled(boolean bl) {
        this.directUploadEnabled = bl;
        return this;
    }

    public MediaHttpUploader setDisableGZipContent(boolean bl) {
        this.disableGZipContent = bl;
        return this;
    }

    public MediaHttpUploader setInitiationHeaders(HttpHeaders httpHeaders) {
        this.initiationHeaders = httpHeaders;
        return this;
    }

    public MediaHttpUploader setInitiationRequestMethod(String string) {
        boolean bl = string.equals((Object)"POST") || string.equals((Object)"PUT") || string.equals((Object)"PATCH");
        Preconditions.checkArgument((boolean)bl);
        this.initiationRequestMethod = string;
        return this;
    }

    public MediaHttpUploader setMetadata(HttpContent httpContent) {
        this.metadata = httpContent;
        return this;
    }

    public MediaHttpUploader setProgressListener(MediaHttpUploaderProgressListener mediaHttpUploaderProgressListener) {
        this.progressListener = mediaHttpUploaderProgressListener;
        return this;
    }

    public MediaHttpUploader setSleeper(Sleeper sleeper) {
        this.sleeper = sleeper;
        return this;
    }

    public HttpResponse upload(GenericUrl genericUrl) throws IOException {
        boolean bl = this.uploadState == UploadState.NOT_STARTED;
        Preconditions.checkArgument((boolean)bl);
        if (this.directUploadEnabled) {
            return this.directUpload(genericUrl);
        }
        return this.resumableUpload(genericUrl);
    }

    public static final class UploadState
    extends Enum<UploadState> {
        private static final /* synthetic */ UploadState[] $VALUES;
        public static final /* enum */ UploadState INITIATION_COMPLETE;
        public static final /* enum */ UploadState INITIATION_STARTED;
        public static final /* enum */ UploadState MEDIA_COMPLETE;
        public static final /* enum */ UploadState MEDIA_IN_PROGRESS;
        public static final /* enum */ UploadState NOT_STARTED;

        static {
            UploadState uploadState;
            UploadState uploadState2;
            UploadState uploadState3;
            UploadState uploadState4;
            UploadState uploadState5;
            NOT_STARTED = uploadState3 = new UploadState();
            INITIATION_STARTED = uploadState4 = new UploadState();
            INITIATION_COMPLETE = uploadState2 = new UploadState();
            MEDIA_IN_PROGRESS = uploadState = new UploadState();
            MEDIA_COMPLETE = uploadState5 = new UploadState();
            $VALUES = new UploadState[]{uploadState3, uploadState4, uploadState2, uploadState, uploadState5};
        }

        public static UploadState valueOf(String string) {
            return (UploadState)Enum.valueOf(UploadState.class, (String)string);
        }

        public static UploadState[] values() {
            return (UploadState[])$VALUES.clone();
        }
    }

}

