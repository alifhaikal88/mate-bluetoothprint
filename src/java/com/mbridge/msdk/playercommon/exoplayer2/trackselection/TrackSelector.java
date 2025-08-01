/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectorResult;

public abstract class TrackSelector {
    private InvalidationListener listener;

    public final void init(InvalidationListener invalidationListener) {
        this.listener = invalidationListener;
    }

    protected final void invalidate() {
        InvalidationListener invalidationListener = this.listener;
        if (invalidationListener != null) {
            invalidationListener.onTrackSelectionsInvalidated();
        }
    }

    public abstract void onSelectionActivated(Object var1);

    public abstract TrackSelectorResult selectTracks(RendererCapabilities[] var1, TrackGroupArray var2) throws ExoPlaybackException;

    public static interface InvalidationListener {
        public void onTrackSelectionsInvalidated();
    }

}

