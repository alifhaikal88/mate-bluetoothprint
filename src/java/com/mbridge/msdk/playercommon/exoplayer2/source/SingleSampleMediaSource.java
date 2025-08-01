/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.os.Handler
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.source.DefaultMediaSourceEventListener
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.BaseMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.DefaultMediaSourceEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.source.SinglePeriodTimeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.SingleSampleMediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;

public final class SingleSampleMediaSource
extends BaseMediaSource {
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT = 3;
    private final DataSource.Factory dataSourceFactory;
    private final DataSpec dataSpec;
    private final long durationUs;
    private final Format format;
    private final int minLoadableRetryCount;
    private final Timeline timeline;
    private final boolean treatLoadErrorsAsEndOfStream;

    public SingleSampleMediaSource(Uri uri, DataSource.Factory factory, Format format, long l2) {
        this(uri, factory, format, l2, 3);
    }

    public SingleSampleMediaSource(Uri uri, DataSource.Factory factory, Format format, long l2, int n2) {
        this(uri, factory, format, l2, n2, false, null);
    }

    public SingleSampleMediaSource(Uri uri, DataSource.Factory factory, Format format, long l2, int n2, Handler handler, EventListener eventListener, int n3, boolean bl) {
        this(uri, factory, format, l2, n2, bl, null);
        if (handler != null && eventListener != null) {
            this.addEventListener(handler, (MediaSourceEventListener)((Object)new EventListenerWrapper(eventListener, n3)));
            return;
        }
    }

    private SingleSampleMediaSource(Uri uri, DataSource.Factory factory, Format format, long l2, int n2, boolean bl, Object object) {
        this.dataSourceFactory = factory;
        this.format = format;
        this.durationUs = l2;
        this.minLoadableRetryCount = n2;
        this.treatLoadErrorsAsEndOfStream = bl;
        this.dataSpec = new DataSpec(uri);
        SinglePeriodTimeline singlePeriodTimeline = new SinglePeriodTimeline(l2, true, false, object);
        this.timeline = singlePeriodTimeline;
    }

    public final MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator) {
        boolean bl = mediaPeriodId.periodIndex == 0;
        Assertions.checkArgument((boolean)bl);
        SingleSampleMediaPeriod singleSampleMediaPeriod = new SingleSampleMediaPeriod(this.dataSpec, this.dataSourceFactory, this.format, this.durationUs, this.minLoadableRetryCount, this.createEventDispatcher(mediaPeriodId), this.treatLoadErrorsAsEndOfStream);
        return singleSampleMediaPeriod;
    }

    public final void maybeThrowSourceInfoRefreshError() throws IOException {
    }

    @Override
    public final void prepareSourceInternal(ExoPlayer exoPlayer, boolean bl) {
        this.refreshSourceInfo(this.timeline, null);
    }

    public final void releasePeriod(MediaPeriod mediaPeriod) {
        ((SingleSampleMediaPeriod)mediaPeriod).release();
    }

    @Override
    public final void releaseSourceInternal() {
    }

    public static interface EventListener {
        public void onLoadError(int var1, IOException var2);
    }

    private static final class EventListenerWrapper
    extends DefaultMediaSourceEventListener {
        private final EventListener eventListener;
        private final int eventSourceId;

        public EventListenerWrapper(EventListener eventListener, int n2) {
            this.eventListener = (EventListener)Assertions.checkNotNull((Object)eventListener);
            this.eventSourceId = n2;
        }

        public final void onLoadError(int n2, MediaSource.MediaPeriodId mediaPeriodId, MediaSourceEventListener.LoadEventInfo loadEventInfo, MediaSourceEventListener.MediaLoadData mediaLoadData, IOException iOException, boolean bl) {
            this.eventListener.onLoadError(this.eventSourceId, iOException);
        }
    }

    public static final class Factory {
        private final DataSource.Factory dataSourceFactory;
        private boolean isCreateCalled;
        private int minLoadableRetryCount;
        private Object tag;
        private boolean treatLoadErrorsAsEndOfStream;

        public Factory(DataSource.Factory factory) {
            this.dataSourceFactory = (DataSource.Factory)Assertions.checkNotNull((Object)factory);
            this.minLoadableRetryCount = 3;
        }

        public final SingleSampleMediaSource createMediaSource(Uri uri, Format format, long l2) {
            this.isCreateCalled = true;
            SingleSampleMediaSource singleSampleMediaSource = new SingleSampleMediaSource(uri, this.dataSourceFactory, format, l2, this.minLoadableRetryCount, this.treatLoadErrorsAsEndOfStream, this.tag);
            return singleSampleMediaSource;
        }

        public final SingleSampleMediaSource createMediaSource(Uri uri, Format format, long l2, Handler handler, MediaSourceEventListener mediaSourceEventListener) {
            SingleSampleMediaSource singleSampleMediaSource = this.createMediaSource(uri, format, l2);
            if (handler != null && mediaSourceEventListener != null) {
                singleSampleMediaSource.addEventListener(handler, mediaSourceEventListener);
            }
            return singleSampleMediaSource;
        }

        public final Factory setMinLoadableRetryCount(int n2) {
            Assertions.checkState((boolean)(true ^ this.isCreateCalled));
            this.minLoadableRetryCount = n2;
            return this;
        }

        public final Factory setTag(Object object) {
            Assertions.checkState((boolean)(true ^ this.isCreateCalled));
            this.tag = object;
            return this;
        }

        public final Factory setTreatLoadErrorsAsEndOfStream(boolean bl) {
            Assertions.checkState((boolean)(true ^ this.isCreateCalled));
            this.treatLoadErrorsAsEndOfStream = bl;
            return this;
        }
    }

}

