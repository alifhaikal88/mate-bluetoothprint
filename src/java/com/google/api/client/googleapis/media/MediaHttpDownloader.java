/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Deprecated
 *  java.lang.Double
 *  java.lang.Enum
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 */
package com.google.api.client.googleapis.media;

import com.google.api.client.googleapis.media.MediaHttpDownloaderProgressListener;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.util.IOUtils;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;

public final class MediaHttpDownloader {
    public static final int MAXIMUM_CHUNK_SIZE = 33554432;
    private long bytesDownloaded;
    private int chunkSize = 33554432;
    private boolean directDownloadEnabled = false;
    private DownloadState downloadState = DownloadState.NOT_STARTED;
    private long lastBytePos = -1L;
    private long mediaContentLength;
    private MediaHttpDownloaderProgressListener progressListener;
    private final HttpRequestFactory requestFactory;
    private final HttpTransport transport;

    public MediaHttpDownloader(HttpTransport httpTransport, HttpRequestInitializer httpRequestInitializer) {
        this.transport = Preconditions.checkNotNull(httpTransport);
        HttpRequestFactory httpRequestFactory = httpRequestInitializer == null ? httpTransport.createRequestFactory() : httpTransport.createRequestFactory(httpRequestInitializer);
        this.requestFactory = httpRequestFactory;
    }

    private HttpResponse executeCurrentRequest(long l2, GenericUrl genericUrl, HttpHeaders httpHeaders, OutputStream outputStream) throws IOException {
        HttpRequest httpRequest = this.requestFactory.buildGetRequest(genericUrl);
        if (httpHeaders != null) {
            httpRequest.getHeaders().putAll((Map<? extends String, ?>)httpHeaders);
        }
        if (this.bytesDownloaded != 0L || l2 != -1L) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bytes=");
            stringBuilder.append(this.bytesDownloaded);
            stringBuilder.append("-");
            if (l2 != -1L) {
                stringBuilder.append(l2);
            }
            httpRequest.getHeaders().setRange(stringBuilder.toString());
        }
        HttpResponse httpResponse = httpRequest.execute();
        try {
            IOUtils.copy(httpResponse.getContent(), outputStream);
            return httpResponse;
        }
        finally {
            httpResponse.disconnect();
        }
    }

    private long getNextByteIndex(String string2) {
        if (string2 == null) {
            return 0L;
        }
        return 1L + Long.parseLong((String)string2.substring(1 + string2.indexOf(45), string2.indexOf(47)));
    }

    private void setMediaContentLength(String string2) {
        if (string2 == null) {
            return;
        }
        if (this.mediaContentLength == 0L) {
            this.mediaContentLength = Long.parseLong((String)string2.substring(1 + string2.indexOf(47)));
        }
    }

    private void updateStateAndNotifyListener(DownloadState downloadState) throws IOException {
        this.downloadState = downloadState;
        MediaHttpDownloaderProgressListener mediaHttpDownloaderProgressListener = this.progressListener;
        if (mediaHttpDownloaderProgressListener != null) {
            mediaHttpDownloaderProgressListener.progressChanged(this);
        }
    }

    public void download(GenericUrl genericUrl, HttpHeaders httpHeaders, OutputStream outputStream) throws IOException {
        boolean bl = this.downloadState == DownloadState.NOT_STARTED;
        Preconditions.checkArgument(bl);
        genericUrl.put("alt", (Object)"media");
        if (this.directDownloadEnabled) {
            long l2;
            this.updateStateAndNotifyListener(DownloadState.MEDIA_IN_PROGRESS);
            this.mediaContentLength = l2 = this.executeCurrentRequest(this.lastBytePos, genericUrl, httpHeaders, outputStream).getHeaders().getContentLength().longValue();
            this.bytesDownloaded = l2;
            this.updateStateAndNotifyListener(DownloadState.MEDIA_COMPLETE);
            return;
        }
        do {
            long l3 = this.bytesDownloaded + (long)this.chunkSize - 1L;
            long l4 = this.lastBytePos;
            if (l4 != -1L) {
                l3 = Math.min((long)l4, (long)l3);
            }
            String string2 = this.executeCurrentRequest(l3, genericUrl, httpHeaders, outputStream).getHeaders().getContentRange();
            long l5 = this.getNextByteIndex(string2);
            this.setMediaContentLength(string2);
            long l6 = this.mediaContentLength;
            if (l6 <= l5) {
                this.bytesDownloaded = l6;
                this.updateStateAndNotifyListener(DownloadState.MEDIA_COMPLETE);
                return;
            }
            this.bytesDownloaded = l5;
            this.updateStateAndNotifyListener(DownloadState.MEDIA_IN_PROGRESS);
        } while (true);
    }

    public void download(GenericUrl genericUrl, OutputStream outputStream) throws IOException {
        this.download(genericUrl, null, outputStream);
    }

    public int getChunkSize() {
        return this.chunkSize;
    }

    public DownloadState getDownloadState() {
        return this.downloadState;
    }

    public long getLastBytePosition() {
        return this.lastBytePos;
    }

    public long getNumBytesDownloaded() {
        return this.bytesDownloaded;
    }

    public double getProgress() {
        long l2 = this.mediaContentLength;
        if (l2 == 0L) {
            return 0.0;
        }
        double d2 = this.bytesDownloaded;
        double d3 = l2;
        Double.isNaN((double)d2);
        Double.isNaN((double)d3);
        return d2 / d3;
    }

    public MediaHttpDownloaderProgressListener getProgressListener() {
        return this.progressListener;
    }

    public HttpTransport getTransport() {
        return this.transport;
    }

    public boolean isDirectDownloadEnabled() {
        return this.directDownloadEnabled;
    }

    public MediaHttpDownloader setBytesDownloaded(long l2) {
        boolean bl = l2 >= 0L;
        Preconditions.checkArgument(bl);
        this.bytesDownloaded = l2;
        return this;
    }

    public MediaHttpDownloader setChunkSize(int n2) {
        boolean bl = n2 > 0 && n2 <= 33554432;
        Preconditions.checkArgument(bl);
        this.chunkSize = n2;
        return this;
    }

    @Deprecated
    public MediaHttpDownloader setContentRange(long l2, int n2) {
        return this.setContentRange(l2, (long)n2);
    }

    public MediaHttpDownloader setContentRange(long l2, long l3) {
        boolean bl = l3 >= l2;
        Preconditions.checkArgument(bl);
        this.setBytesDownloaded(l2);
        this.lastBytePos = l3;
        return this;
    }

    public MediaHttpDownloader setDirectDownloadEnabled(boolean bl) {
        this.directDownloadEnabled = bl;
        return this;
    }

    public MediaHttpDownloader setProgressListener(MediaHttpDownloaderProgressListener mediaHttpDownloaderProgressListener) {
        this.progressListener = mediaHttpDownloaderProgressListener;
        return this;
    }

    public static final class DownloadState
    extends Enum<DownloadState> {
        private static final /* synthetic */ DownloadState[] $VALUES;
        public static final /* enum */ DownloadState MEDIA_COMPLETE;
        public static final /* enum */ DownloadState MEDIA_IN_PROGRESS;
        public static final /* enum */ DownloadState NOT_STARTED;

        static {
            DownloadState downloadState;
            DownloadState downloadState2;
            DownloadState downloadState3;
            NOT_STARTED = downloadState = new DownloadState();
            MEDIA_IN_PROGRESS = downloadState3 = new DownloadState();
            MEDIA_COMPLETE = downloadState2 = new DownloadState();
            $VALUES = new DownloadState[]{downloadState, downloadState3, downloadState2};
        }

        public static DownloadState valueOf(String string2) {
            return (DownloadState)Enum.valueOf(DownloadState.class, (String)string2);
        }

        public static DownloadState[] values() {
            return (DownloadState[])$VALUES.clone();
        }
    }

}

