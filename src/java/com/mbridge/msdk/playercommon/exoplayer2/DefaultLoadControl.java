/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.LoadControl
 *  com.mbridge.msdk.playercommon.exoplayer2.Renderer
 *  com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DefaultAllocator
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.PriorityTaskManager
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.LoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.Renderer;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DefaultAllocator;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.PriorityTaskManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public class DefaultLoadControl
implements LoadControl {
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS = 5000;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_MS = 2500;
    public static final int DEFAULT_MAX_BUFFER_MS = 50000;
    public static final int DEFAULT_MIN_BUFFER_MS = 15000;
    public static final boolean DEFAULT_PRIORITIZE_TIME_OVER_SIZE_THRESHOLDS = true;
    public static final int DEFAULT_TARGET_BUFFER_BYTES = -1;
    private final DefaultAllocator allocator;
    private final long bufferForPlaybackAfterRebufferUs;
    private final long bufferForPlaybackUs;
    private boolean isBuffering;
    private final long maxBufferUs;
    private final long minBufferUs;
    private final boolean prioritizeTimeOverSizeThresholds;
    private final PriorityTaskManager priorityTaskManager;
    private final int targetBufferBytesOverwrite;
    private int targetBufferSize;

    public DefaultLoadControl() {
        this(new DefaultAllocator(true, 65536));
    }

    public DefaultLoadControl(DefaultAllocator defaultAllocator) {
        this(defaultAllocator, 15000, 50000, 2500, 5000, -1, true);
    }

    public DefaultLoadControl(DefaultAllocator defaultAllocator, int n2, int n3, int n4, int n5, int n6, boolean bl) {
        this(defaultAllocator, n2, n3, n4, n5, n6, bl, null);
    }

    public DefaultLoadControl(DefaultAllocator defaultAllocator, int n2, int n3, int n4, int n5, int n6, boolean bl, PriorityTaskManager priorityTaskManager) {
        DefaultLoadControl.assertGreaterOrEqual(n4, 0, "bufferForPlaybackMs", "0");
        DefaultLoadControl.assertGreaterOrEqual(n5, 0, "bufferForPlaybackAfterRebufferMs", "0");
        DefaultLoadControl.assertGreaterOrEqual(n2, n4, "minBufferMs", "bufferForPlaybackMs");
        DefaultLoadControl.assertGreaterOrEqual(n2, n5, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        DefaultLoadControl.assertGreaterOrEqual(n3, n2, "maxBufferMs", "minBufferMs");
        this.allocator = defaultAllocator;
        this.minBufferUs = 1000L * (long)n2;
        this.maxBufferUs = 1000L * (long)n3;
        this.bufferForPlaybackUs = 1000L * (long)n4;
        this.bufferForPlaybackAfterRebufferUs = 1000L * (long)n5;
        this.targetBufferBytesOverwrite = n6;
        this.prioritizeTimeOverSizeThresholds = bl;
        this.priorityTaskManager = priorityTaskManager;
    }

    private static void assertGreaterOrEqual(int n2, int n3, String string, String string2) {
        boolean bl = n2 >= n3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" cannot be less than ");
        stringBuilder.append(string2);
        Assertions.checkArgument((boolean)bl, (Object)stringBuilder.toString());
    }

    private void reset(boolean bl) {
        this.targetBufferSize = 0;
        PriorityTaskManager priorityTaskManager = this.priorityTaskManager;
        if (priorityTaskManager != null && this.isBuffering) {
            priorityTaskManager.remove(0);
        }
        this.isBuffering = false;
        if (bl) {
            this.allocator.reset();
        }
    }

    protected int calculateTargetBufferSize(Renderer[] arrrenderer, TrackSelectionArray trackSelectionArray) {
        int n2 = 0;
        for (int i2 = 0; i2 < arrrenderer.length; ++i2) {
            if (trackSelectionArray.get(i2) == null) continue;
            n2 += Util.getDefaultBufferSize((int)arrrenderer[i2].getTrackType());
        }
        return n2;
    }

    public Allocator getAllocator() {
        return this.allocator;
    }

    public long getBackBufferDurationUs() {
        return 0L;
    }

    public void onPrepared() {
        this.reset(false);
    }

    public void onReleased() {
        this.reset(true);
    }

    public void onStopped() {
        this.reset(true);
    }

    public void onTracksSelected(Renderer[] arrrenderer, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        int n2 = this.targetBufferBytesOverwrite;
        if (n2 == -1) {
            n2 = this.calculateTargetBufferSize(arrrenderer, trackSelectionArray);
        }
        this.targetBufferSize = n2;
        this.allocator.setTargetBufferSize(n2);
    }

    public boolean retainBackBufferFromKeyframe() {
        return false;
    }

    public boolean shouldContinueLoading(long l2, float f2) {
        boolean bl;
        int n2 = this.allocator.getTotalBytesAllocated();
        int n3 = this.targetBufferSize;
        boolean bl2 = true;
        boolean bl3 = n2 >= n3;
        boolean bl4 = this.isBuffering;
        long l3 = this.minBufferUs;
        if (f2 > 1.0f) {
            l3 = Math.min((long)Util.getMediaDurationForPlayoutDuration((long)l3, (float)f2), (long)this.maxBufferUs);
        }
        if (l2 < l3) {
            if (!this.prioritizeTimeOverSizeThresholds && bl3) {
                bl2 = false;
            }
            this.isBuffering = bl2;
        } else if (l2 > this.maxBufferUs || bl3) {
            this.isBuffering = false;
        }
        PriorityTaskManager priorityTaskManager = this.priorityTaskManager;
        if (priorityTaskManager != null && (bl = this.isBuffering) != bl4) {
            if (bl) {
                priorityTaskManager.add(0);
            } else {
                priorityTaskManager.remove(0);
            }
        }
        return this.isBuffering;
    }

    public boolean shouldStartPlayback(long l2, float f2, boolean bl) {
        long l3 = Util.getPlayoutDurationForMediaDuration((long)l2, (float)f2);
        long l4 = bl ? this.bufferForPlaybackAfterRebufferUs : this.bufferForPlaybackUs;
        return l4 <= 0L || l3 >= l4 || !this.prioritizeTimeOverSizeThresholds && this.allocator.getTotalBytesAllocated() >= this.targetBufferSize;
        {
        }
    }

    public static final class Builder {
        private DefaultAllocator allocator = null;
        private int bufferForPlaybackAfterRebufferMs = 5000;
        private int bufferForPlaybackMs = 2500;
        private int maxBufferMs = 50000;
        private int minBufferMs = 15000;
        private boolean prioritizeTimeOverSizeThresholds = true;
        private PriorityTaskManager priorityTaskManager = null;
        private int targetBufferBytes = -1;

        public final DefaultLoadControl createDefaultLoadControl() {
            if (this.allocator == null) {
                this.allocator = new DefaultAllocator(true, 65536);
            }
            DefaultLoadControl defaultLoadControl = new DefaultLoadControl(this.allocator, this.minBufferMs, this.maxBufferMs, this.bufferForPlaybackMs, this.bufferForPlaybackAfterRebufferMs, this.targetBufferBytes, this.prioritizeTimeOverSizeThresholds, this.priorityTaskManager);
            return defaultLoadControl;
        }

        public final Builder setAllocator(DefaultAllocator defaultAllocator) {
            this.allocator = defaultAllocator;
            return this;
        }

        public final Builder setBufferDurationsMs(int n2, int n3, int n4, int n5) {
            this.minBufferMs = n2;
            this.maxBufferMs = n3;
            this.bufferForPlaybackMs = n4;
            this.bufferForPlaybackAfterRebufferMs = n5;
            return this;
        }

        public final Builder setPrioritizeTimeOverSizeThresholds(boolean bl) {
            this.prioritizeTimeOverSizeThresholds = bl;
            return this;
        }

        public final Builder setPriorityTaskManager(PriorityTaskManager priorityTaskManager) {
            this.priorityTaskManager = priorityTaskManager;
            return this;
        }

        public final Builder setTargetBufferBytes(int n2) {
            this.targetBufferBytes = n2;
            return this;
        }
    }

}

