/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.FormatHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.SeekParameters
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod$Callback
 *  com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader$Callback
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader$Loadable
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.ByteBuffer
 *  java.util.ArrayList
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.FormatHolder;
import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

final class SingleSampleMediaPeriod
implements MediaPeriod,
Loader.Callback<SourceLoadable> {
    private static final int INITIAL_SAMPLE_SIZE = 1024;
    private final DataSource.Factory dataSourceFactory;
    private final DataSpec dataSpec;
    private final long durationUs;
    private int errorCount;
    private final MediaSourceEventListener.EventDispatcher eventDispatcher;
    final Format format;
    final Loader loader;
    boolean loadingFinished;
    boolean loadingSucceeded;
    private final int minLoadableRetryCount;
    boolean notifiedReadingStarted;
    byte[] sampleData;
    int sampleSize;
    private final ArrayList<SampleStreamImpl> sampleStreams;
    private final TrackGroupArray tracks;
    final boolean treatLoadErrorsAsEndOfStream;

    public SingleSampleMediaPeriod(DataSpec dataSpec, DataSource.Factory factory, Format format, long l2, int n2, MediaSourceEventListener.EventDispatcher eventDispatcher, boolean bl) {
        this.dataSpec = dataSpec;
        this.dataSourceFactory = factory;
        this.format = format;
        this.durationUs = l2;
        this.minLoadableRetryCount = n2;
        this.eventDispatcher = eventDispatcher;
        this.treatLoadErrorsAsEndOfStream = bl;
        TrackGroup[] arrtrackGroup = new TrackGroup[]{new TrackGroup(format)};
        this.tracks = new TrackGroupArray(arrtrackGroup);
        this.sampleStreams = new ArrayList();
        this.loader = new Loader("Loader:SingleSampleMediaPeriod");
        eventDispatcher.mediaPeriodCreated();
    }

    public final boolean continueLoading(long l2) {
        if (!this.loadingFinished && !this.loader.isLoading()) {
            long l3 = this.loader.startLoading((Loader.Loadable)new SourceLoadable(this.dataSpec, this.dataSourceFactory.createDataSource()), (Loader.Callback)this, this.minLoadableRetryCount);
            this.eventDispatcher.loadStarted(this.dataSpec, 1, -1, this.format, 0, null, 0L, this.durationUs, l3);
            return true;
        }
        return false;
    }

    public final void discardBuffer(long l2, boolean bl) {
    }

    public final long getAdjustedSeekPositionUs(long l2, SeekParameters seekParameters) {
        return l2;
    }

    public final long getBufferedPositionUs() {
        if (this.loadingFinished) {
            return Long.MIN_VALUE;
        }
        return 0L;
    }

    public final long getNextLoadPositionUs() {
        if (!this.loadingFinished && !this.loader.isLoading()) {
            return 0L;
        }
        return Long.MIN_VALUE;
    }

    public final TrackGroupArray getTrackGroups() {
        return this.tracks;
    }

    public final void maybeThrowPrepareError() throws IOException {
    }

    public final void onLoadCanceled(SourceLoadable sourceLoadable, long l2, long l3, boolean bl) {
        this.eventDispatcher.loadCanceled(sourceLoadable.dataSpec, 1, -1, null, 0, null, 0L, this.durationUs, l2, l3, sourceLoadable.sampleSize);
    }

    public final void onLoadCompleted(SourceLoadable sourceLoadable, long l2, long l3) {
        this.eventDispatcher.loadCompleted(sourceLoadable.dataSpec, 1, -1, this.format, 0, null, 0L, this.durationUs, l2, l3, sourceLoadable.sampleSize);
        this.sampleSize = sourceLoadable.sampleSize;
        this.sampleData = sourceLoadable.sampleData;
        this.loadingFinished = true;
        this.loadingSucceeded = true;
    }

    public final int onLoadError(SourceLoadable sourceLoadable, long l2, long l3, IOException iOException) {
        int n2;
        this.errorCount = n2 = 1 + this.errorCount;
        boolean bl = this.treatLoadErrorsAsEndOfStream && n2 >= this.minLoadableRetryCount;
        this.eventDispatcher.loadError(sourceLoadable.dataSpec, 1, -1, this.format, 0, null, 0L, this.durationUs, l2, l3, sourceLoadable.sampleSize, iOException, bl);
        if (bl) {
            this.loadingFinished = true;
            return 2;
        }
        return 0;
    }

    public final void prepare(MediaPeriod.Callback callback, long l2) {
        callback.onPrepared((MediaPeriod)this);
    }

    public final long readDiscontinuity() {
        if (!this.notifiedReadingStarted) {
            this.eventDispatcher.readingStarted();
            this.notifiedReadingStarted = true;
        }
        return -9223372036854775807L;
    }

    public final void reevaluateBuffer(long l2) {
    }

    public final void release() {
        this.loader.release();
        this.eventDispatcher.mediaPeriodReleased();
    }

    public final long seekToUs(long l2) {
        for (int i2 = 0; i2 < this.sampleStreams.size(); ++i2) {
            ((SampleStreamImpl)this.sampleStreams.get(i2)).reset();
        }
        return l2;
    }

    public final long selectTracks(TrackSelection[] arrtrackSelection, boolean[] arrbl, SampleStream[] arrsampleStream, boolean[] arrbl2, long l2) {
        for (int i2 = 0; i2 < arrtrackSelection.length; ++i2) {
            if (!(arrsampleStream[i2] == null || arrtrackSelection[i2] != null && arrbl[i2])) {
                this.sampleStreams.remove((Object)arrsampleStream[i2]);
                arrsampleStream[i2] = null;
            }
            if (arrsampleStream[i2] != null || arrtrackSelection[i2] == null) continue;
            SampleStreamImpl sampleStreamImpl = new SampleStreamImpl();
            this.sampleStreams.add((Object)sampleStreamImpl);
            arrsampleStream[i2] = sampleStreamImpl;
            arrbl2[i2] = true;
        }
        return l2;
    }

    private final class SampleStreamImpl
    implements SampleStream {
        private static final int STREAM_STATE_END_OF_STREAM = 2;
        private static final int STREAM_STATE_SEND_FORMAT = 0;
        private static final int STREAM_STATE_SEND_SAMPLE = 1;
        private boolean formatSent;
        private int streamState;

        private SampleStreamImpl() {
        }

        private void sendFormat() {
            if (!this.formatSent) {
                SingleSampleMediaPeriod.this.eventDispatcher.downstreamFormatChanged(MimeTypes.getTrackType(SingleSampleMediaPeriod.this.format.sampleMimeType), SingleSampleMediaPeriod.this.format, 0, null, 0L);
                this.formatSent = true;
            }
        }

        public final boolean isReady() {
            return SingleSampleMediaPeriod.this.loadingFinished;
        }

        public final void maybeThrowError() throws IOException {
            if (!SingleSampleMediaPeriod.this.treatLoadErrorsAsEndOfStream) {
                SingleSampleMediaPeriod.this.loader.maybeThrowError();
            }
        }

        public final int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean bl) {
            int n2 = this.streamState;
            if (n2 == 2) {
                decoderInputBuffer.addFlag(4);
                return -4;
            }
            if (!bl && n2 != 0) {
                if (SingleSampleMediaPeriod.this.loadingFinished) {
                    if (SingleSampleMediaPeriod.this.loadingSucceeded) {
                        decoderInputBuffer.timeUs = 0L;
                        decoderInputBuffer.addFlag(1);
                        decoderInputBuffer.ensureSpaceForWrite(SingleSampleMediaPeriod.this.sampleSize);
                        decoderInputBuffer.data.put(SingleSampleMediaPeriod.this.sampleData, 0, SingleSampleMediaPeriod.this.sampleSize);
                        this.sendFormat();
                    } else {
                        decoderInputBuffer.addFlag(4);
                    }
                    this.streamState = 2;
                    return -4;
                }
                return -3;
            }
            formatHolder.format = SingleSampleMediaPeriod.this.format;
            this.streamState = 1;
            return -5;
        }

        public final void reset() {
            if (this.streamState == 2) {
                this.streamState = 1;
            }
        }

        public final int skipData(long l2) {
            if (l2 > 0L && this.streamState != 2) {
                this.streamState = 2;
                this.sendFormat();
                return 1;
            }
            return 0;
        }
    }

    static final class SourceLoadable
    implements Loader.Loadable {
        private final DataSource dataSource;
        public final DataSpec dataSpec;
        private byte[] sampleData;
        private int sampleSize;

        public SourceLoadable(DataSpec dataSpec, DataSource dataSource) {
            this.dataSpec = dataSpec;
            this.dataSource = dataSource;
        }

        public final void cancelLoad() {
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void load() throws IOException, InterruptedException {
            int n2 = 0;
            this.sampleSize = 0;
            try {
                this.dataSource.open(this.dataSpec);
                while (n2 != -1) {
                    int n3;
                    this.sampleSize = n3 = n2 + this.sampleSize;
                    byte[] arrby = this.sampleData;
                    if (arrby == null) {
                        this.sampleData = new byte[1024];
                    } else if (n3 == arrby.length) {
                        this.sampleData = Arrays.copyOf((byte[])arrby, (int)(2 * arrby.length));
                    }
                    DataSource dataSource = this.dataSource;
                    byte[] arrby2 = this.sampleData;
                    int n4 = this.sampleSize;
                    n2 = dataSource.read(arrby2, n4, arrby2.length - n4);
                }
                return;
            }
            finally {
                Util.closeQuietly((DataSource)this.dataSource);
            }
        }
    }

}

