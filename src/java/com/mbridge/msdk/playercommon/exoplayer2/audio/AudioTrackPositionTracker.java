/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.AudioTrack
 *  android.os.SystemClock
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.lang.annotation.Annotation
 *  java.lang.reflect.Method
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioTimestampPoller;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

final class AudioTrackPositionTracker {
    private static final long FORCE_RESET_WORKAROUND_TIMEOUT_MS = 200L;
    private static final long MAX_AUDIO_TIMESTAMP_OFFSET_US = 5000000L;
    private static final long MAX_LATENCY_US = 5000000L;
    private static final int MAX_PLAYHEAD_OFFSET_COUNT = 10;
    private static final int MIN_LATENCY_SAMPLE_INTERVAL_US = 500000;
    private static final int MIN_PLAYHEAD_OFFSET_SAMPLE_INTERVAL_US = 30000;
    private static final int PLAYSTATE_PAUSED = 2;
    private static final int PLAYSTATE_PLAYING = 3;
    private static final int PLAYSTATE_STOPPED = 1;
    private AudioTimestampPoller audioTimestampPoller;
    private AudioTrack audioTrack;
    private int bufferSize;
    private long bufferSizeUs;
    private long endPlaybackHeadPosition;
    private long forceResetWorkaroundTimeMs;
    private Method getLatencyMethod;
    private boolean hasData;
    private boolean isOutputPcm;
    private long lastLatencySampleTimeUs;
    private long lastPlayheadSampleTimeUs;
    private long lastRawPlaybackHeadPosition;
    private long latencyUs;
    private final Listener listener;
    private boolean needsPassthroughWorkarounds;
    private int nextPlayheadOffsetIndex;
    private int outputPcmFrameSize;
    private int outputSampleRate;
    private long passthroughWorkaroundPauseOffset;
    private int playheadOffsetCount;
    private final long[] playheadOffsets;
    private long rawPlaybackHeadWrapCount;
    private long smoothedPlayheadOffsetUs;
    private long stopPlaybackHeadPosition;
    private long stopTimestampUs;

    /*
     * Exception decompiling
     */
    public AudioTrackPositionTracker(Listener var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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

    private boolean forceHasPendingData() {
        return this.needsPassthroughWorkarounds && this.audioTrack.getPlayState() == 2 && this.getPlaybackHeadPosition() == 0L;
    }

    private long framesToDurationUs(long l2) {
        return l2 * 1000000L / (long)this.outputSampleRate;
    }

    private long getPlaybackHeadPosition() {
        if (this.stopTimestampUs != -9223372036854775807L) {
            long l2 = (1000L * SystemClock.elapsedRealtime() - this.stopTimestampUs) * (long)this.outputSampleRate / 1000000L;
            return Math.min((long)this.endPlaybackHeadPosition, (long)(l2 + this.stopPlaybackHeadPosition));
        }
        int n2 = this.audioTrack.getPlayState();
        if (n2 == 1) {
            return 0L;
        }
        long l3 = 0xFFFFFFFFL & (long)this.audioTrack.getPlaybackHeadPosition();
        if (this.needsPassthroughWorkarounds) {
            if (n2 == 2 && l3 == 0L) {
                this.passthroughWorkaroundPauseOffset = this.lastRawPlaybackHeadPosition;
            }
            l3 += this.passthroughWorkaroundPauseOffset;
        }
        if (Util.SDK_INT <= 28) {
            if (l3 == 0L && this.lastRawPlaybackHeadPosition > 0L && n2 == 3) {
                if (this.forceResetWorkaroundTimeMs == -9223372036854775807L) {
                    this.forceResetWorkaroundTimeMs = SystemClock.elapsedRealtime();
                }
                return this.lastRawPlaybackHeadPosition;
            }
            this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        }
        if (this.lastRawPlaybackHeadPosition > l3) {
            this.rawPlaybackHeadWrapCount = 1L + this.rawPlaybackHeadWrapCount;
        }
        this.lastRawPlaybackHeadPosition = l3;
        return l3 + (this.rawPlaybackHeadWrapCount << 32);
    }

    private long getPlaybackHeadPositionUs() {
        return this.framesToDurationUs(this.getPlaybackHeadPosition());
    }

    private void maybePollAndCheckTimestamp(long l2, long l3) {
        if (!this.audioTimestampPoller.maybePollTimestamp(l2)) {
            return;
        }
        long l4 = this.audioTimestampPoller.getTimestampSystemTimeUs();
        long l5 = this.audioTimestampPoller.getTimestampPositionFrames();
        if (Math.abs((long)(l4 - l2)) > 5000000L) {
            this.listener.onSystemTimeUsMismatch(l5, l4, l2, l3);
            this.audioTimestampPoller.rejectTimestamp();
            return;
        }
        if (Math.abs((long)(this.framesToDurationUs(l5) - l3)) > 5000000L) {
            this.listener.onPositionFramesMismatch(l5, l4, l2, l3);
            this.audioTimestampPoller.rejectTimestamp();
            return;
        }
        this.audioTimestampPoller.acceptTimestamp();
    }

    private void maybeSampleSyncParams() {
        long l2 = this.getPlaybackHeadPositionUs();
        if (l2 == 0L) {
            return;
        }
        long l3 = System.nanoTime() / 1000L;
        if (l3 - this.lastPlayheadSampleTimeUs >= 30000L) {
            int n2;
            long[] arrl = this.playheadOffsets;
            int n3 = this.nextPlayheadOffsetIndex;
            arrl[n3] = l2 - l3;
            this.nextPlayheadOffsetIndex = (n3 + 1) % 10;
            int n4 = this.playheadOffsetCount;
            if (n4 < 10) {
                this.playheadOffsetCount = n4 + 1;
            }
            this.lastPlayheadSampleTimeUs = l3;
            this.smoothedPlayheadOffsetUs = 0L;
            for (int i2 = 0; i2 < (n2 = this.playheadOffsetCount); ++i2) {
                this.smoothedPlayheadOffsetUs += this.playheadOffsets[i2] / (long)n2;
            }
        }
        if (this.needsPassthroughWorkarounds) {
            return;
        }
        this.maybePollAndCheckTimestamp(l3, l2);
        this.maybeUpdateLatency(l3);
    }

    /*
     * Exception decompiling
     */
    private void maybeUpdateLatency(long var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl56 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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

    private static boolean needsPassthroughWorkarounds(int n2) {
        return Util.SDK_INT < 23 && (n2 == 5 || n2 == 6);
    }

    private void resetSyncParams() {
        this.smoothedPlayheadOffsetUs = 0L;
        this.playheadOffsetCount = 0;
        this.nextPlayheadOffsetIndex = 0;
        this.lastPlayheadSampleTimeUs = 0L;
    }

    public final int getAvailableBufferSize(long l2) {
        int n2 = (int)(l2 - this.getPlaybackHeadPosition() * (long)this.outputPcmFrameSize);
        return this.bufferSize - n2;
    }

    public final long getCurrentPositionUs(boolean bl) {
        if (this.audioTrack.getPlayState() == 3) {
            this.maybeSampleSyncParams();
        }
        long l2 = System.nanoTime() / 1000L;
        if (this.audioTimestampPoller.hasTimestamp()) {
            long l3 = this.framesToDurationUs(this.audioTimestampPoller.getTimestampPositionFrames());
            if (!this.audioTimestampPoller.isTimestampAdvancing()) {
                return l3;
            }
            return l3 + (l2 - this.audioTimestampPoller.getTimestampSystemTimeUs());
        }
        long l4 = this.playheadOffsetCount == 0 ? this.getPlaybackHeadPositionUs() : l2 + this.smoothedPlayheadOffsetUs;
        if (!bl) {
            l4 -= this.latencyUs;
        }
        return l4;
    }

    public final void handleEndOfStream(long l2) {
        this.stopPlaybackHeadPosition = this.getPlaybackHeadPosition();
        this.stopTimestampUs = 1000L * SystemClock.elapsedRealtime();
        this.endPlaybackHeadPosition = l2;
    }

    public final boolean hasPendingData(long l2) {
        return l2 > this.getPlaybackHeadPosition() || this.forceHasPendingData();
        {
        }
    }

    public final boolean isPlaying() {
        return this.audioTrack.getPlayState() == 3;
    }

    public final boolean isStalled(long l2) {
        return this.forceResetWorkaroundTimeMs != -9223372036854775807L && l2 > 0L && SystemClock.elapsedRealtime() - this.forceResetWorkaroundTimeMs >= 200L;
    }

    public final boolean mayHandleBuffer(long l2) {
        Listener listener;
        boolean bl;
        int n2 = this.audioTrack.getPlayState();
        if (this.needsPassthroughWorkarounds) {
            if (n2 == 2) {
                this.hasData = false;
                return false;
            }
            if (n2 == 1 && this.getPlaybackHeadPosition() == 0L) {
                return false;
            }
        }
        boolean bl2 = this.hasData;
        this.hasData = bl = this.hasPendingData(l2);
        if (bl2 && !bl && n2 != 1 && (listener = this.listener) != null) {
            listener.onUnderrun(this.bufferSize, C.usToMs((long)this.bufferSizeUs));
        }
        return true;
    }

    public final boolean pause() {
        this.resetSyncParams();
        if (this.stopTimestampUs == -9223372036854775807L) {
            this.audioTimestampPoller.reset();
            return true;
        }
        return false;
    }

    public final void reset() {
        this.resetSyncParams();
        this.audioTrack = null;
        this.audioTimestampPoller = null;
    }

    public final void setAudioTrack(AudioTrack audioTrack, int n2, int n3, int n4) {
        boolean bl;
        this.audioTrack = audioTrack;
        this.outputPcmFrameSize = n3;
        this.bufferSize = n4;
        this.audioTimestampPoller = new AudioTimestampPoller(audioTrack);
        this.outputSampleRate = audioTrack.getSampleRate();
        this.needsPassthroughWorkarounds = AudioTrackPositionTracker.needsPassthroughWorkarounds(n2);
        this.isOutputPcm = bl = Util.isEncodingPcm(n2);
        long l2 = bl ? this.framesToDurationUs(n4 / n3) : -9223372036854775807L;
        this.bufferSizeUs = l2;
        this.lastRawPlaybackHeadPosition = 0L;
        this.rawPlaybackHeadWrapCount = 0L;
        this.passthroughWorkaroundPauseOffset = 0L;
        this.hasData = false;
        this.stopTimestampUs = -9223372036854775807L;
        this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        this.latencyUs = 0L;
    }

    public final void start() {
        this.audioTimestampPoller.reset();
    }

    public static interface Listener {
        public void onInvalidLatency(long var1);

        public void onPositionFramesMismatch(long var1, long var3, long var5, long var7);

        public void onSystemTimeUsMismatch(long var1, long var3, long var5, long var7);

        public void onUnderrun(int var1, long var2);
    }

    private static @interface PlayState {
    }

}

