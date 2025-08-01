/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer
 *  com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.CompositeSequenceableLoaderFactory
 *  com.mbridge.msdk.playercommon.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MergingMediaPeriod
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  java.io.IOException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.annotation.Annotation
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.MergingMediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public final class MergingMediaSource
extends CompositeMediaSource<Integer> {
    private static final int PERIOD_COUNT_UNSET = -1;
    private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private final MediaSource[] mediaSources;
    private IllegalMergeException mergeError;
    private final ArrayList<MediaSource> pendingTimelineSources;
    private int periodCount;
    private Object primaryManifest;
    private Timeline primaryTimeline;

    public /* varargs */ MergingMediaSource(CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, MediaSource ... arrmediaSource) {
        this.mediaSources = arrmediaSource;
        this.compositeSequenceableLoaderFactory = compositeSequenceableLoaderFactory;
        this.pendingTimelineSources = new ArrayList((Collection)Arrays.asList((Object[])arrmediaSource));
        this.periodCount = -1;
    }

    public /* varargs */ MergingMediaSource(MediaSource ... arrmediaSource) {
        this((CompositeSequenceableLoaderFactory)new DefaultCompositeSequenceableLoaderFactory(), arrmediaSource);
    }

    private IllegalMergeException checkTimelineMerges(Timeline timeline) {
        if (this.periodCount == -1) {
            this.periodCount = timeline.getPeriodCount();
        } else if (timeline.getPeriodCount() != this.periodCount) {
            return new IllegalMergeException(0);
        }
        return null;
    }

    public final MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator) {
        int n2 = this.mediaSources.length;
        MediaPeriod[] arrmediaPeriod = new MediaPeriod[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrmediaPeriod[i2] = this.mediaSources[i2].createPeriod(mediaPeriodId, allocator);
        }
        return new MergingMediaPeriod(this.compositeSequenceableLoaderFactory, arrmediaPeriod);
    }

    public final void maybeThrowSourceInfoRefreshError() throws IOException {
        IllegalMergeException illegalMergeException = this.mergeError;
        if (illegalMergeException == null) {
            super.maybeThrowSourceInfoRefreshError();
            return;
        }
        throw illegalMergeException;
    }

    protected final void onChildSourceInfoRefreshed(Integer n2, MediaSource mediaSource, Timeline timeline, Object object) {
        if (this.mergeError == null) {
            this.mergeError = this.checkTimelineMerges(timeline);
        }
        if (this.mergeError != null) {
            return;
        }
        this.pendingTimelineSources.remove((Object)mediaSource);
        if (mediaSource == this.mediaSources[0]) {
            this.primaryTimeline = timeline;
            this.primaryManifest = object;
        }
        if (this.pendingTimelineSources.isEmpty()) {
            this.refreshSourceInfo(this.primaryTimeline, this.primaryManifest);
        }
    }

    public final void prepareSourceInternal(ExoPlayer exoPlayer, boolean bl) {
        super.prepareSourceInternal(exoPlayer, bl);
        for (int i2 = 0; i2 < this.mediaSources.length; ++i2) {
            this.prepareChildSource((Object)i2, this.mediaSources[i2]);
        }
    }

    public final void releasePeriod(MediaPeriod mediaPeriod) {
        MediaSource[] arrmediaSource;
        MergingMediaPeriod mergingMediaPeriod = (MergingMediaPeriod)mediaPeriod;
        for (int i2 = 0; i2 < (arrmediaSource = this.mediaSources).length; ++i2) {
            arrmediaSource[i2].releasePeriod(mergingMediaPeriod.periods[i2]);
        }
    }

    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.primaryTimeline = null;
        this.primaryManifest = null;
        this.periodCount = -1;
        this.mergeError = null;
        this.pendingTimelineSources.clear();
        Collections.addAll(this.pendingTimelineSources, (Object[])this.mediaSources);
    }

    public static final class IllegalMergeException
    extends IOException {
        public static final int REASON_PERIOD_COUNT_MISMATCH;
        public final int reason;

        public IllegalMergeException(int n2) {
            this.reason = n2;
        }

        public static @interface Reason {
        }

    }

}

