/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.os.Handler
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.FormatHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.SeekParameters
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod$Callback
 *  com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  com.mbridge.msdk.playercommon.exoplayer2.source.UnrecognizedInputFormatException
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.ConditionVariable
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.FormatHolder;
import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.DefaultExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.PositionHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.source.SampleQueue;
import com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream;
import com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.source.UnrecognizedInputFormatException;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ConditionVariable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Arrays;

final class ExtractorMediaPeriod
implements ExtractorOutput,
MediaPeriod,
SampleQueue.UpstreamFormatChangedListener,
Loader.Callback<ExtractingLoadable>,
Loader.ReleaseCallback {
    private static final long DEFAULT_LAST_SAMPLE_DURATION_US = 10000L;
    private int actualMinLoadableRetryCount;
    private final Allocator allocator;
    private MediaPeriod.Callback callback;
    private final long continueLoadingCheckIntervalBytes;
    private final String customCacheKey;
    private final DataSource dataSource;
    private long durationUs;
    private int enabledTrackCount;
    private final MediaSourceEventListener.EventDispatcher eventDispatcher;
    private int extractedSamplesCountAtStartOfLoad;
    private final ExtractorHolder extractorHolder;
    private final Handler handler;
    private boolean haveAudioVideoTracks;
    private long lastSeekPositionUs;
    private long length;
    private final Listener listener;
    private final ConditionVariable loadCondition;
    private final Loader loader;
    private boolean loadingFinished;
    private final Runnable maybeFinishPrepareRunnable;
    private final int minLoadableRetryCount;
    private boolean notifiedReadingStarted;
    private boolean notifyDiscontinuity;
    private final Runnable onContinueLoadingRequestedRunnable;
    private boolean pendingDeferredRetry;
    private long pendingResetPositionUs;
    private boolean prepared;
    private boolean released;
    private int[] sampleQueueTrackIds;
    private SampleQueue[] sampleQueues;
    private boolean sampleQueuesBuilt;
    private SeekMap seekMap;
    private boolean seenFirstTrackSelection;
    private boolean[] trackEnabledStates;
    private boolean[] trackFormatNotificationSent;
    private boolean[] trackIsAudioVideoFlags;
    private TrackGroupArray tracks;
    private final Uri uri;

    public ExtractorMediaPeriod(Uri uri, DataSource dataSource, Extractor[] arrextractor, int n2, MediaSourceEventListener.EventDispatcher eventDispatcher, Listener listener, Allocator allocator, String string2, int n3) {
        this.uri = uri;
        this.dataSource = dataSource;
        this.minLoadableRetryCount = n2;
        this.eventDispatcher = eventDispatcher;
        this.listener = listener;
        this.allocator = allocator;
        this.customCacheKey = string2;
        this.continueLoadingCheckIntervalBytes = n3;
        this.loader = new Loader("Loader:ExtractorMediaPeriod");
        this.extractorHolder = new ExtractorHolder(arrextractor, this);
        this.loadCondition = new ConditionVariable();
        this.maybeFinishPrepareRunnable = new Runnable(){

            public void run() {
                ExtractorMediaPeriod.this.maybeFinishPrepare();
            }
        };
        this.onContinueLoadingRequestedRunnable = new Runnable(){

            public void run() {
                if (!ExtractorMediaPeriod.this.released) {
                    ExtractorMediaPeriod.this.callback.onContinueLoadingRequested((SequenceableLoader)((Object)ExtractorMediaPeriod.this));
                }
            }
        };
        this.handler = new Handler();
        this.sampleQueueTrackIds = new int[0];
        this.sampleQueues = new SampleQueue[0];
        this.pendingResetPositionUs = -9223372036854775807L;
        this.length = -1L;
        this.durationUs = -9223372036854775807L;
        if (n2 == -1) {
            n2 = 3;
        }
        this.actualMinLoadableRetryCount = n2;
        eventDispatcher.mediaPeriodCreated();
    }

    private boolean configureRetry(ExtractingLoadable extractingLoadable, int n2) {
        SeekMap seekMap;
        if (this.length == -1L && ((seekMap = this.seekMap) == null || seekMap.getDurationUs() == -9223372036854775807L)) {
            boolean bl = this.prepared;
            if (bl && !this.suppressRead()) {
                this.pendingDeferredRetry = true;
                return false;
            }
            this.notifyDiscontinuity = this.prepared;
            this.lastSeekPositionUs = 0L;
            this.extractedSamplesCountAtStartOfLoad = 0;
            SampleQueue[] arrsampleQueue = this.sampleQueues;
            int n3 = arrsampleQueue.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                arrsampleQueue[i2].reset();
            }
            extractingLoadable.setLoadPosition(0L, 0L);
            return true;
        }
        this.extractedSamplesCountAtStartOfLoad = n2;
        return true;
    }

    private void copyLengthFromLoader(ExtractingLoadable extractingLoadable) {
        if (this.length == -1L) {
            this.length = extractingLoadable.length;
        }
    }

    private int getExtractedSamplesCount() {
        SampleQueue[] arrsampleQueue = this.sampleQueues;
        int n2 = arrsampleQueue.length;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            n3 += arrsampleQueue[i2].getWriteIndex();
        }
        return n3;
    }

    private long getLargestQueuedTimestampUs() {
        SampleQueue[] arrsampleQueue = this.sampleQueues;
        int n2 = arrsampleQueue.length;
        long l2 = Long.MIN_VALUE;
        for (int i2 = 0; i2 < n2; ++i2) {
            l2 = Math.max((long)l2, (long)arrsampleQueue[i2].getLargestQueuedTimestampUs());
        }
        return l2;
    }

    private static boolean isLoadableExceptionFatal(IOException iOException) {
        return iOException instanceof UnrecognizedInputFormatException;
    }

    private boolean isPendingReset() {
        return this.pendingResetPositionUs != -9223372036854775807L;
    }

    private void maybeFinishPrepare() {
        if (!this.released && !this.prepared && this.seekMap != null) {
            int n2;
            if (!this.sampleQueuesBuilt) {
                return;
            }
            SampleQueue[] arrsampleQueue = this.sampleQueues;
            int n3 = arrsampleQueue.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (arrsampleQueue[i2].getUpstreamFormat() != null) continue;
                return;
            }
            this.loadCondition.close();
            int n4 = this.sampleQueues.length;
            TrackGroup[] arrtrackGroup = new TrackGroup[n4];
            this.trackIsAudioVideoFlags = new boolean[n4];
            this.trackEnabledStates = new boolean[n4];
            this.trackFormatNotificationSent = new boolean[n4];
            this.durationUs = this.seekMap.getDurationUs();
            int n5 = 0;
            do {
                n2 = 1;
                if (n5 >= n4) break;
                Format format = this.sampleQueues[n5].getUpstreamFormat();
                Format[] arrformat = new Format[n2];
                arrformat[0] = format;
                arrtrackGroup[n5] = new TrackGroup(arrformat);
                String string2 = format.sampleMimeType;
                if (!MimeTypes.isVideo(string2) && !MimeTypes.isAudio(string2)) {
                    n2 = 0;
                }
                this.trackIsAudioVideoFlags[n5] = n2;
                this.haveAudioVideoTracks = n2 | this.haveAudioVideoTracks;
                ++n5;
            } while (true);
            this.tracks = new TrackGroupArray(arrtrackGroup);
            if (this.minLoadableRetryCount == -1 && this.length == -1L && this.seekMap.getDurationUs() == -9223372036854775807L) {
                this.actualMinLoadableRetryCount = 6;
            }
            this.prepared = n2;
            this.listener.onSourceInfoRefreshed(this.durationUs, this.seekMap.isSeekable());
            this.callback.onPrepared((MediaPeriod)this);
        }
    }

    private void maybeNotifyTrackFormat(int n2) {
        if (!this.trackFormatNotificationSent[n2]) {
            Format format = this.tracks.get(n2).getFormat(0);
            this.eventDispatcher.downstreamFormatChanged(MimeTypes.getTrackType(format.sampleMimeType), format, 0, null, this.lastSeekPositionUs);
            this.trackFormatNotificationSent[n2] = true;
        }
    }

    private void maybeStartDeferredRetry(int n2) {
        if (this.pendingDeferredRetry && this.trackIsAudioVideoFlags[n2]) {
            if (this.sampleQueues[n2].hasNextSample()) {
                return;
            }
            this.pendingResetPositionUs = 0L;
            this.pendingDeferredRetry = false;
            this.notifyDiscontinuity = true;
            this.lastSeekPositionUs = 0L;
            this.extractedSamplesCountAtStartOfLoad = 0;
            SampleQueue[] arrsampleQueue = this.sampleQueues;
            int n3 = arrsampleQueue.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                arrsampleQueue[i2].reset();
            }
            this.callback.onContinueLoadingRequested((SequenceableLoader)((Object)this));
        }
    }

    private boolean seekInsideBufferUs(long l2) {
        boolean bl;
        int n2 = this.sampleQueues.length;
        int n3 = 0;
        do {
            bl = true;
            if (n3 >= n2) break;
            SampleQueue sampleQueue = this.sampleQueues[n3];
            sampleQueue.rewind();
            if (sampleQueue.advanceTo(l2, bl, false) == -1) {
                bl = false;
            }
            if (!(bl || !this.trackIsAudioVideoFlags[n3] && this.haveAudioVideoTracks)) {
                return false;
            }
            ++n3;
        } while (true);
        return bl;
    }

    private void startLoading() {
        ExtractingLoadable extractingLoadable = new ExtractingLoadable(this.uri, this.dataSource, this.extractorHolder, this.loadCondition);
        if (this.prepared) {
            Assertions.checkState((boolean)this.isPendingReset());
            long l2 = this.durationUs;
            if (l2 != -9223372036854775807L && this.pendingResetPositionUs >= l2) {
                this.loadingFinished = true;
                this.pendingResetPositionUs = -9223372036854775807L;
                return;
            }
            extractingLoadable.setLoadPosition(this.seekMap.getSeekPoints((long)this.pendingResetPositionUs).first.position, this.pendingResetPositionUs);
            this.pendingResetPositionUs = -9223372036854775807L;
        }
        this.extractedSamplesCountAtStartOfLoad = this.getExtractedSamplesCount();
        long l3 = this.loader.startLoading(extractingLoadable, this, this.actualMinLoadableRetryCount);
        this.eventDispatcher.loadStarted(extractingLoadable.dataSpec, 1, -1, null, 0, null, extractingLoadable.seekTimeUs, this.durationUs, l3);
    }

    private boolean suppressRead() {
        return this.notifyDiscontinuity || this.isPendingReset();
        {
        }
    }

    public final boolean continueLoading(long l2) {
        if (!(this.loadingFinished || this.pendingDeferredRetry || this.prepared && this.enabledTrackCount == 0)) {
            boolean bl = this.loadCondition.open();
            if (!this.loader.isLoading()) {
                this.startLoading();
                bl = true;
            }
            return bl;
        }
        return false;
    }

    public final void discardBuffer(long l2, boolean bl) {
        int n2 = this.sampleQueues.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.sampleQueues[i2].discardTo(l2, bl, this.trackEnabledStates[i2]);
        }
    }

    public final void endTracks() {
        this.sampleQueuesBuilt = true;
        this.handler.post(this.maybeFinishPrepareRunnable);
    }

    public final long getAdjustedSeekPositionUs(long l2, SeekParameters seekParameters) {
        if (!this.seekMap.isSeekable()) {
            return 0L;
        }
        SeekMap.SeekPoints seekPoints = this.seekMap.getSeekPoints(l2);
        return Util.resolveSeekPositionUs(l2, seekParameters, seekPoints.first.timeUs, seekPoints.second.timeUs);
    }

    public final long getBufferedPositionUs() {
        long l2;
        if (this.loadingFinished) {
            return Long.MIN_VALUE;
        }
        if (this.isPendingReset()) {
            return this.pendingResetPositionUs;
        }
        if (this.haveAudioVideoTracks) {
            l2 = Long.MAX_VALUE;
            int n2 = this.sampleQueues.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.trackIsAudioVideoFlags[i2]) continue;
                l2 = Math.min((long)l2, (long)this.sampleQueues[i2].getLargestQueuedTimestampUs());
            }
        } else {
            l2 = this.getLargestQueuedTimestampUs();
        }
        if (l2 == Long.MIN_VALUE) {
            l2 = this.lastSeekPositionUs;
        }
        return l2;
    }

    public final long getNextLoadPositionUs() {
        if (this.enabledTrackCount == 0) {
            return Long.MIN_VALUE;
        }
        return this.getBufferedPositionUs();
    }

    public final TrackGroupArray getTrackGroups() {
        return this.tracks;
    }

    final boolean isReady(int n2) {
        return !this.suppressRead() && (this.loadingFinished || this.sampleQueues[n2].hasNextSample());
    }

    final void maybeThrowError() throws IOException {
        this.loader.maybeThrowError(this.actualMinLoadableRetryCount);
    }

    public final void maybeThrowPrepareError() throws IOException {
        this.maybeThrowError();
    }

    @Override
    public final void onLoadCanceled(ExtractingLoadable extractingLoadable, long l2, long l3, boolean bl) {
        this.eventDispatcher.loadCanceled(extractingLoadable.dataSpec, 1, -1, null, 0, null, extractingLoadable.seekTimeUs, this.durationUs, l2, l3, extractingLoadable.bytesLoaded);
        if (!bl) {
            this.copyLengthFromLoader(extractingLoadable);
            SampleQueue[] arrsampleQueue = this.sampleQueues;
            int n2 = arrsampleQueue.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                arrsampleQueue[i2].reset();
            }
            if (this.enabledTrackCount > 0) {
                this.callback.onContinueLoadingRequested((SequenceableLoader)((Object)this));
            }
        }
    }

    @Override
    public final void onLoadCompleted(ExtractingLoadable extractingLoadable, long l2, long l3) {
        if (this.durationUs == -9223372036854775807L) {
            long l4 = this.getLargestQueuedTimestampUs();
            long l5 = l4 == Long.MIN_VALUE ? 0L : l4 + 10000L;
            this.durationUs = l5;
            this.listener.onSourceInfoRefreshed(l5, this.seekMap.isSeekable());
        }
        this.eventDispatcher.loadCompleted(extractingLoadable.dataSpec, 1, -1, null, 0, null, extractingLoadable.seekTimeUs, this.durationUs, l2, l3, extractingLoadable.bytesLoaded);
        this.copyLengthFromLoader(extractingLoadable);
        this.loadingFinished = true;
        this.callback.onContinueLoadingRequested((SequenceableLoader)((Object)this));
    }

    @Override
    public final int onLoadError(ExtractingLoadable extractingLoadable, long l2, long l3, IOException iOException) {
        boolean bl;
        ExtractingLoadable extractingLoadable2;
        boolean bl2 = ExtractorMediaPeriod.isLoadableExceptionFatal(iOException);
        this.eventDispatcher.loadError(extractingLoadable.dataSpec, 1, -1, null, 0, null, extractingLoadable.seekTimeUs, this.durationUs, l2, l3, extractingLoadable.bytesLoaded, iOException, bl2);
        this.copyLengthFromLoader(extractingLoadable);
        if (bl2) {
            return 3;
        }
        int n2 = this.getExtractedSamplesCount();
        if (n2 > this.extractedSamplesCountAtStartOfLoad) {
            extractingLoadable2 = extractingLoadable;
            bl = true;
        } else {
            extractingLoadable2 = extractingLoadable;
            bl = false;
        }
        if (this.configureRetry(extractingLoadable2, n2)) {
            return bl;
        }
        return 2;
    }

    @Override
    public final void onLoaderReleased() {
        SampleQueue[] arrsampleQueue = this.sampleQueues;
        int n2 = arrsampleQueue.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arrsampleQueue[i2].reset();
        }
        this.extractorHolder.release();
    }

    @Override
    public final void onUpstreamFormatChanged(Format format) {
        this.handler.post(this.maybeFinishPrepareRunnable);
    }

    public final void prepare(MediaPeriod.Callback callback, long l2) {
        this.callback = callback;
        this.loadCondition.open();
        this.startLoading();
    }

    final int readData(int n2, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean bl) {
        if (this.suppressRead()) {
            return -3;
        }
        int n3 = this.sampleQueues[n2].read(formatHolder, decoderInputBuffer, bl, this.loadingFinished, this.lastSeekPositionUs);
        if (n3 == -4) {
            this.maybeNotifyTrackFormat(n2);
            return n3;
        }
        if (n3 == -3) {
            this.maybeStartDeferredRetry(n2);
        }
        return n3;
    }

    public final long readDiscontinuity() {
        if (!this.notifiedReadingStarted) {
            this.eventDispatcher.readingStarted();
            this.notifiedReadingStarted = true;
        }
        if (this.notifyDiscontinuity && (this.loadingFinished || this.getExtractedSamplesCount() > this.extractedSamplesCountAtStartOfLoad)) {
            this.notifyDiscontinuity = false;
            return this.lastSeekPositionUs;
        }
        return -9223372036854775807L;
    }

    public final void reevaluateBuffer(long l2) {
    }

    public final void release() {
        if (this.prepared) {
            SampleQueue[] arrsampleQueue = this.sampleQueues;
            int n2 = arrsampleQueue.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                arrsampleQueue[i2].discardToEnd();
            }
        }
        this.loader.release(this);
        this.handler.removeCallbacksAndMessages(null);
        this.callback = null;
        this.released = true;
        this.eventDispatcher.mediaPeriodReleased();
    }

    public final void seekMap(SeekMap seekMap) {
        this.seekMap = seekMap;
        this.handler.post(this.maybeFinishPrepareRunnable);
    }

    public final long seekToUs(long l2) {
        if (!this.seekMap.isSeekable()) {
            l2 = 0L;
        }
        this.lastSeekPositionUs = l2;
        this.notifyDiscontinuity = false;
        if (!this.isPendingReset() && this.seekInsideBufferUs(l2)) {
            return l2;
        }
        this.pendingDeferredRetry = false;
        this.pendingResetPositionUs = l2;
        this.loadingFinished = false;
        if (this.loader.isLoading()) {
            this.loader.cancelLoading();
            return l2;
        }
        SampleQueue[] arrsampleQueue = this.sampleQueues;
        int n2 = arrsampleQueue.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arrsampleQueue[i2].reset();
        }
        return l2;
    }

    public final long selectTracks(TrackSelection[] arrtrackSelection, boolean[] arrbl, SampleStream[] arrsampleStream, boolean[] arrbl2, long l2) {
        Assertions.checkState((boolean)this.prepared);
        int n2 = this.enabledTrackCount;
        int n3 = 0;
        for (int i2 = 0; i2 < arrtrackSelection.length; ++i2) {
            if (arrsampleStream[i2] == null || arrtrackSelection[i2] != null && arrbl[i2]) continue;
            int n4 = ((SampleStreamImpl)arrsampleStream[i2]).track;
            Assertions.checkState((boolean)this.trackEnabledStates[n4]);
            --this.enabledTrackCount;
            this.trackEnabledStates[n4] = false;
            arrsampleStream[i2] = null;
        }
        boolean bl = this.seenFirstTrackSelection ? n2 == 0 : l2 != 0L;
        for (int i3 = 0; i3 < arrtrackSelection.length; ++i3) {
            if (arrsampleStream[i3] != null || arrtrackSelection[i3] == null) continue;
            TrackSelection trackSelection = arrtrackSelection[i3];
            boolean bl2 = trackSelection.length() == 1;
            Assertions.checkState((boolean)bl2);
            boolean bl3 = trackSelection.getIndexInTrackGroup(0) == 0;
            Assertions.checkState((boolean)bl3);
            int n5 = this.tracks.indexOf(trackSelection.getTrackGroup());
            Assertions.checkState((boolean)(true ^ this.trackEnabledStates[n5]));
            this.enabledTrackCount = 1 + this.enabledTrackCount;
            this.trackEnabledStates[n5] = true;
            arrsampleStream[i3] = new SampleStreamImpl(n5);
            arrbl2[i3] = true;
            if (bl) continue;
            SampleQueue sampleQueue = this.sampleQueues[n5];
            sampleQueue.rewind();
            bl = sampleQueue.advanceTo(l2, true, true) == -1 && sampleQueue.getReadIndex() != 0;
        }
        if (this.enabledTrackCount == 0) {
            this.pendingDeferredRetry = false;
            this.notifyDiscontinuity = false;
            if (this.loader.isLoading()) {
                SampleQueue[] arrsampleQueue = this.sampleQueues;
                int n6 = arrsampleQueue.length;
                while (n3 < n6) {
                    arrsampleQueue[n3].discardToEnd();
                    ++n3;
                }
                this.loader.cancelLoading();
            } else {
                SampleQueue[] arrsampleQueue = this.sampleQueues;
                int n7 = arrsampleQueue.length;
                while (n3 < n7) {
                    arrsampleQueue[n3].reset();
                    ++n3;
                }
            }
        } else if (bl) {
            l2 = this.seekToUs(l2);
            while (n3 < arrsampleStream.length) {
                if (arrsampleStream[n3] != null) {
                    arrbl2[n3] = true;
                }
                ++n3;
            }
        }
        this.seenFirstTrackSelection = true;
        return l2;
    }

    final int skipData(int n2, long l2) {
        int n3;
        if (this.suppressRead()) {
            return 0;
        }
        SampleQueue sampleQueue = this.sampleQueues[n2];
        int n4 = this.loadingFinished && l2 > sampleQueue.getLargestQueuedTimestampUs() ? sampleQueue.advanceToEnd() : ((n3 = sampleQueue.advanceTo(l2, true, true)) == -1 ? 0 : n3);
        if (n4 > 0) {
            this.maybeNotifyTrackFormat(n2);
            return n4;
        }
        this.maybeStartDeferredRetry(n2);
        return n4;
    }

    public final TrackOutput track(int n2, int n3) {
        int n4 = this.sampleQueues.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            if (this.sampleQueueTrackIds[i2] != n2) continue;
            return this.sampleQueues[i2];
        }
        SampleQueue sampleQueue = new SampleQueue(this.allocator);
        sampleQueue.setUpstreamFormatChangeListener(this);
        int[] arrn = this.sampleQueueTrackIds;
        int n5 = n4 + 1;
        int[] arrn2 = Arrays.copyOf((int[])arrn, (int)n5);
        this.sampleQueueTrackIds = arrn2;
        arrn2[n4] = n2;
        SampleQueue[] arrsampleQueue = (SampleQueue[])Arrays.copyOf((Object[])this.sampleQueues, (int)n5);
        this.sampleQueues = arrsampleQueue;
        arrsampleQueue[n4] = sampleQueue;
        return sampleQueue;
    }

    final class ExtractingLoadable
    implements Loader.Loadable {
        private long bytesLoaded;
        private final DataSource dataSource;
        private DataSpec dataSpec;
        private final ExtractorHolder extractorHolder;
        private long length;
        private volatile boolean loadCanceled;
        private final ConditionVariable loadCondition;
        private boolean pendingExtractorSeek;
        private final PositionHolder positionHolder;
        private long seekTimeUs;
        private final Uri uri;

        public ExtractingLoadable(Uri uri, DataSource dataSource, ExtractorHolder extractorHolder, ConditionVariable conditionVariable) {
            this.uri = (Uri)Assertions.checkNotNull((Object)uri);
            this.dataSource = (DataSource)Assertions.checkNotNull((Object)dataSource);
            this.extractorHolder = (ExtractorHolder)Assertions.checkNotNull((Object)extractorHolder);
            this.loadCondition = conditionVariable;
            this.positionHolder = new PositionHolder();
            this.pendingExtractorSeek = true;
            this.length = -1L;
        }

        @Override
        public final void cancelLoad() {
            this.loadCanceled = true;
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        @Override
        public final void load() throws IOException, InterruptedException {
            ExtractorInput extractorInput;
            void var3_14;
            int n2;
            block11 : {
                DefaultExtractorInput defaultExtractorInput;
                n2 = 0;
                while (n2 == 0) {
                    block10 : {
                        block9 : {
                            DataSpec dataSpec;
                            long l2;
                            if (this.loadCanceled) return;
                            extractorInput = null;
                            long l3 = this.positionHolder.position;
                            Uri uri = this.uri;
                            String string2 = ExtractorMediaPeriod.this.customCacheKey;
                            this.dataSpec = dataSpec = new DataSpec(uri, l3, -1L, string2);
                            this.length = l2 = this.dataSource.open(dataSpec);
                            if (l2 != -1L) {
                                this.length = l2 + l3;
                            }
                            DataSource dataSource = this.dataSource;
                            long l4 = this.length;
                            defaultExtractorInput = new DefaultExtractorInput(dataSource, l3, l4);
                            Extractor extractor = this.extractorHolder.selectExtractor(defaultExtractorInput, this.dataSource.getUri());
                            if (this.pendingExtractorSeek) {
                                extractor.seek(l3, this.seekTimeUs);
                                this.pendingExtractorSeek = false;
                            }
                            while (n2 == 0 && !this.loadCanceled) {
                                this.loadCondition.block();
                                n2 = extractor.read((ExtractorInput)defaultExtractorInput, this.positionHolder);
                                if (defaultExtractorInput.getPosition() <= l3 + ExtractorMediaPeriod.this.continueLoadingCheckIntervalBytes) continue;
                                l3 = defaultExtractorInput.getPosition();
                                this.loadCondition.close();
                                ExtractorMediaPeriod.this.handler.post(ExtractorMediaPeriod.this.onContinueLoadingRequestedRunnable);
                            }
                            if (n2 != true) break block9;
                            n2 = 0;
                            break block10;
                        }
                        this.positionHolder.position = defaultExtractorInput.getPosition();
                        this.bytesLoaded = this.positionHolder.position - this.dataSpec.absoluteStreamPosition;
                    }
                    Util.closeQuietly(this.dataSource);
                }
                return;
                catch (Throwable throwable) {
                    extractorInput = defaultExtractorInput;
                    break block11;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            if (n2 != 1 && extractorInput != null) {
                this.positionHolder.position = extractorInput.getPosition();
                this.bytesLoaded = this.positionHolder.position - this.dataSpec.absoluteStreamPosition;
            }
            Util.closeQuietly(this.dataSource);
            throw var3_14;
        }

        public final void setLoadPosition(long l2, long l3) {
            this.positionHolder.position = l2;
            this.seekTimeUs = l3;
            this.pendingExtractorSeek = true;
        }
    }

    private static final class ExtractorHolder {
        private Extractor extractor;
        private final ExtractorOutput extractorOutput;
        private final Extractor[] extractors;

        public ExtractorHolder(Extractor[] arrextractor, ExtractorOutput extractorOutput) {
            this.extractors = arrextractor;
            this.extractorOutput = extractorOutput;
        }

        public final void release() {
            Extractor extractor = this.extractor;
            if (extractor != null) {
                extractor.release();
                this.extractor = null;
            }
        }

        /*
         * Exception decompiling
         */
        public final Extractor selectExtractor(ExtractorInput var1, Uri var2) throws IOException, InterruptedException {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl38.1 : ALOAD_1 : trying to set 1 previously set to 0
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
    }

    static interface Listener {
        public void onSourceInfoRefreshed(long var1, boolean var3);
    }

    private final class SampleStreamImpl
    implements SampleStream {
        private final int track;

        public SampleStreamImpl(int n2) {
            this.track = n2;
        }

        public final boolean isReady() {
            return ExtractorMediaPeriod.this.isReady(this.track);
        }

        public final void maybeThrowError() throws IOException {
            ExtractorMediaPeriod.this.maybeThrowError();
        }

        public final int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean bl) {
            return ExtractorMediaPeriod.this.readData(this.track, formatHolder, decoderInputBuffer, bl);
        }

        public final int skipData(long l2) {
            return ExtractorMediaPeriod.this.skipData(this.track, l2);
        }
    }

}

