/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$MediaPeriodId
 *  com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource$SourceInfoRefreshListener
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Iterator
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class BaseMediaSource
implements MediaSource {
    private final MediaSourceEventListener.EventDispatcher eventDispatcher = new MediaSourceEventListener.EventDispatcher();
    private Object manifest;
    private ExoPlayer player;
    private final ArrayList<MediaSource.SourceInfoRefreshListener> sourceInfoListeners = new ArrayList(1);
    private Timeline timeline;

    public final void addEventListener(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        this.eventDispatcher.addEventListener(handler, mediaSourceEventListener);
    }

    protected final MediaSourceEventListener.EventDispatcher createEventDispatcher(int n2, MediaSource.MediaPeriodId mediaPeriodId, long l2) {
        return this.eventDispatcher.withParameters(n2, mediaPeriodId, l2);
    }

    protected final MediaSourceEventListener.EventDispatcher createEventDispatcher(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.eventDispatcher.withParameters(0, mediaPeriodId, 0L);
    }

    protected final MediaSourceEventListener.EventDispatcher createEventDispatcher(MediaSource.MediaPeriodId mediaPeriodId, long l2) {
        boolean bl = mediaPeriodId != null;
        Assertions.checkArgument((boolean)bl);
        return this.eventDispatcher.withParameters(0, mediaPeriodId, l2);
    }

    public final void prepareSource(ExoPlayer exoPlayer, boolean bl, MediaSource.SourceInfoRefreshListener sourceInfoRefreshListener) {
        ExoPlayer exoPlayer2 = this.player;
        boolean bl2 = exoPlayer2 == null || exoPlayer2 == exoPlayer;
        Assertions.checkArgument((boolean)bl2);
        this.sourceInfoListeners.add((Object)sourceInfoRefreshListener);
        if (this.player == null) {
            this.player = exoPlayer;
            this.prepareSourceInternal(exoPlayer, bl);
            return;
        }
        Timeline timeline = this.timeline;
        if (timeline != null) {
            sourceInfoRefreshListener.onSourceInfoRefreshed((MediaSource)this, timeline, this.manifest);
        }
    }

    protected abstract void prepareSourceInternal(ExoPlayer var1, boolean var2);

    protected final void refreshSourceInfo(Timeline timeline, Object object) {
        this.timeline = timeline;
        this.manifest = object;
        Iterator iterator = this.sourceInfoListeners.iterator();
        while (iterator.hasNext()) {
            ((MediaSource.SourceInfoRefreshListener)iterator.next()).onSourceInfoRefreshed((MediaSource)this, timeline, object);
        }
    }

    public final void releaseSource(MediaSource.SourceInfoRefreshListener sourceInfoRefreshListener) {
        this.sourceInfoListeners.remove((Object)sourceInfoRefreshListener);
        if (this.sourceInfoListeners.isEmpty()) {
            this.player = null;
            this.timeline = null;
            this.manifest = null;
            this.releaseSourceInternal();
        }
    }

    protected abstract void releaseSourceInternal();

    public final void removeEventListener(MediaSourceEventListener mediaSourceEventListener) {
        this.eventDispatcher.removeEventListener(mediaSourceEventListener);
    }
}

