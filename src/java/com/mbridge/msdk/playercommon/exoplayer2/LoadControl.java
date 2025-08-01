/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Renderer
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.Renderer;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;

public interface LoadControl {
    public Allocator getAllocator();

    public long getBackBufferDurationUs();

    public void onPrepared();

    public void onReleased();

    public void onStopped();

    public void onTracksSelected(Renderer[] var1, TrackGroupArray var2, TrackSelectionArray var3);

    public boolean retainBackBufferFromKeyframe();

    public boolean shouldContinueLoading(long var1, float var3);

    public boolean shouldStartPlayback(long var1, float var3, boolean var4);
}

