/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.AudioAttributes
 *  android.media.AudioAttributes$Builder
 *  android.media.AudioFormat
 *  android.media.AudioFormat$Builder
 *  android.media.AudioTrack
 *  android.os.ConditionVariable
 *  android.os.SystemClock
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilities
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.ChannelMappingAudioProcessor
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.FloatResamplingAudioProcessor
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.TrimmingAudioProcessor
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.annotation.Annotation
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.util.ArrayDeque
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.audio.Ac3Util;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioAttributes;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioSink;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioTrackPositionTracker;
import com.mbridge.msdk.playercommon.exoplayer2.audio.ChannelMappingAudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.DtsUtil;
import com.mbridge.msdk.playercommon.exoplayer2.audio.FloatResamplingAudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.ResamplingAudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.SonicAudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.TrimmingAudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Annotation;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public final class DefaultAudioSink
implements AudioSink {
    private static final int BUFFER_MULTIPLICATION_FACTOR = 4;
    private static final int ERROR_BAD_VALUE = -2;
    private static final long MAX_BUFFER_DURATION_US = 750000L;
    private static final long MIN_BUFFER_DURATION_US = 250000L;
    private static final int MODE_STATIC = 0;
    private static final int MODE_STREAM = 1;
    private static final long PASSTHROUGH_BUFFER_DURATION_US = 250000L;
    private static final int START_IN_SYNC = 1;
    private static final int START_NEED_SYNC = 2;
    private static final int START_NOT_SET = 0;
    private static final int STATE_INITIALIZED = 1;
    private static final String TAG = "AudioTrack";
    private static final int WRITE_NON_BLOCKING = 1;
    public static boolean enablePreV21AudioSessionWorkaround;
    public static boolean failOnSpuriousAudioTimestamp;
    private AudioProcessor[] activeAudioProcessors;
    private PlaybackParameters afterDrainPlaybackParameters;
    private AudioAttributes audioAttributes;
    private final AudioCapabilities audioCapabilities;
    private final AudioProcessorChain audioProcessorChain;
    private int audioSessionId;
    private AudioTrack audioTrack;
    private final AudioTrackPositionTracker audioTrackPositionTracker;
    private ByteBuffer avSyncHeader;
    private int bufferSize;
    private int bytesUntilNextAvSync;
    private boolean canApplyPlaybackParameters;
    private final ChannelMappingAudioProcessor channelMappingAudioProcessor;
    private int drainingAudioProcessorIndex;
    private final boolean enableConvertHighResIntPcmToFloat;
    private int framesPerEncodedSample;
    private boolean handledEndOfStream;
    private ByteBuffer inputBuffer;
    private int inputSampleRate;
    private boolean isInputPcm;
    private AudioTrack keepSessionIdAudioTrack;
    private long lastFeedElapsedRealtimeMs;
    private AudioSink.Listener listener;
    private ByteBuffer outputBuffer;
    private ByteBuffer[] outputBuffers;
    private int outputChannelConfig;
    private int outputEncoding;
    private int outputPcmFrameSize;
    private int outputSampleRate;
    private int pcmFrameSize;
    private PlaybackParameters playbackParameters;
    private final ArrayDeque<PlaybackParametersCheckpoint> playbackParametersCheckpoints;
    private long playbackParametersOffsetUs;
    private long playbackParametersPositionUs;
    private boolean playing;
    private byte[] preV21OutputBuffer;
    private int preV21OutputBufferOffset;
    private boolean processingEnabled;
    private final ConditionVariable releasingConditionVariable;
    private boolean shouldConvertHighResIntPcmToFloat;
    private int startMediaTimeState;
    private long startMediaTimeUs;
    private long submittedEncodedFrames;
    private long submittedPcmBytes;
    private final AudioProcessor[] toFloatPcmAvailableAudioProcessors;
    private final AudioProcessor[] toIntPcmAvailableAudioProcessors;
    private final TrimmingAudioProcessor trimmingAudioProcessor;
    private boolean tunneling;
    private float volume;
    private long writtenEncodedFrames;
    private long writtenPcmBytes;

    public DefaultAudioSink(AudioCapabilities audioCapabilities, AudioProcessorChain audioProcessorChain, boolean bl) {
        ChannelMappingAudioProcessor channelMappingAudioProcessor;
        TrimmingAudioProcessor trimmingAudioProcessor;
        this.audioCapabilities = audioCapabilities;
        this.audioProcessorChain = (AudioProcessorChain)Assertions.checkNotNull((Object)audioProcessorChain);
        this.enableConvertHighResIntPcmToFloat = bl;
        this.releasingConditionVariable = new ConditionVariable(true);
        this.audioTrackPositionTracker = new AudioTrackPositionTracker(new PositionTrackerListener());
        this.channelMappingAudioProcessor = channelMappingAudioProcessor = new ChannelMappingAudioProcessor();
        this.trimmingAudioProcessor = trimmingAudioProcessor = new TrimmingAudioProcessor();
        ArrayList arrayList = new ArrayList();
        Object[] arrobject = new AudioProcessor[]{new ResamplingAudioProcessor(), channelMappingAudioProcessor, trimmingAudioProcessor};
        Collections.addAll((Collection)arrayList, (Object[])arrobject);
        Collections.addAll((Collection)arrayList, (Object[])audioProcessorChain.getAudioProcessors());
        this.toIntPcmAvailableAudioProcessors = (AudioProcessor[])arrayList.toArray((Object[])new AudioProcessor[arrayList.size()]);
        AudioProcessor[] arraudioProcessor = new AudioProcessor[]{new FloatResamplingAudioProcessor()};
        this.toFloatPcmAvailableAudioProcessors = arraudioProcessor;
        this.volume = 1.0f;
        this.startMediaTimeState = 0;
        this.audioAttributes = AudioAttributes.DEFAULT;
        this.audioSessionId = 0;
        this.playbackParameters = PlaybackParameters.DEFAULT;
        this.drainingAudioProcessorIndex = -1;
        this.activeAudioProcessors = new AudioProcessor[0];
        this.outputBuffers = new ByteBuffer[0];
        this.playbackParametersCheckpoints = new ArrayDeque();
    }

    public DefaultAudioSink(AudioCapabilities audioCapabilities, AudioProcessor[] arraudioProcessor) {
        this(audioCapabilities, arraudioProcessor, false);
    }

    public DefaultAudioSink(AudioCapabilities audioCapabilities, AudioProcessor[] arraudioProcessor, boolean bl) {
        this(audioCapabilities, new DefaultAudioProcessorChain(arraudioProcessor), bl);
    }

    private long applySkipping(long l2) {
        return l2 + this.framesToDurationUs(this.audioProcessorChain.getSkippedOutputFrameCount());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private long applySpeedup(long l2) {
        long l3;
        long l4;
        PlaybackParametersCheckpoint playbackParametersCheckpoint = null;
        while (!this.playbackParametersCheckpoints.isEmpty() && l2 >= ((PlaybackParametersCheckpoint)this.playbackParametersCheckpoints.getFirst()).positionUs) {
            playbackParametersCheckpoint = (PlaybackParametersCheckpoint)this.playbackParametersCheckpoints.remove();
        }
        if (playbackParametersCheckpoint != null) {
            this.playbackParameters = playbackParametersCheckpoint.playbackParameters;
            this.playbackParametersPositionUs = playbackParametersCheckpoint.positionUs;
            this.playbackParametersOffsetUs = playbackParametersCheckpoint.mediaTimeUs - this.startMediaTimeUs;
        }
        if (this.playbackParameters.speed == 1.0f) {
            return l2 + this.playbackParametersOffsetUs - this.playbackParametersPositionUs;
        }
        if (this.playbackParametersCheckpoints.isEmpty()) {
            l3 = this.playbackParametersOffsetUs;
            l4 = this.audioProcessorChain.getMediaDuration(l2 - this.playbackParametersPositionUs);
            do {
                return l3 + l4;
                break;
            } while (true);
        }
        l3 = this.playbackParametersOffsetUs;
        l4 = Util.getMediaDurationForPlayoutDuration(l2 - this.playbackParametersPositionUs, this.playbackParameters.speed);
        return l3 + l4;
    }

    private AudioTrack createAudioTrackV21() {
        android.media.AudioAttributes audioAttributes = this.tunneling ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : this.audioAttributes.getAudioAttributesV21();
        android.media.AudioAttributes audioAttributes2 = audioAttributes;
        AudioFormat audioFormat = new AudioFormat.Builder().setChannelMask(this.outputChannelConfig).setEncoding(this.outputEncoding).setSampleRate(this.outputSampleRate).build();
        int n2 = this.audioSessionId;
        int n3 = n2 != 0 ? n2 : 0;
        AudioTrack audioTrack = new AudioTrack(audioAttributes2, audioFormat, this.bufferSize, 1, n3);
        return audioTrack;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private boolean drainAudioProcessorsToEndOfStream() throws AudioSink.WriteException {
        block5 : {
            if (this.drainingAudioProcessorIndex == -1) break block5;
            var1_2 = false;
            ** GOTO lbl9
        }
        var6_1 = this.processingEnabled != false ? 0 : this.activeAudioProcessors.length;
        this.drainingAudioProcessorIndex = var6_1;
        do {
            var1_2 = true;
lbl9: // 2 sources:
            var2_3 = this.drainingAudioProcessorIndex;
            var3_4 = this.activeAudioProcessors;
            if (var2_3 >= var3_4.length) break;
            var5_5 = var3_4[var2_3];
            if (var1_2) {
                var5_5.queueEndOfStream();
            }
            this.processBuffers(-9223372036854775807L);
            if (!var5_5.isEnded()) {
                return false;
            }
            this.drainingAudioProcessorIndex = 1 + this.drainingAudioProcessorIndex;
        } while (true);
        var4_6 = this.outputBuffer;
        if (var4_6 != null) {
            this.writeBuffer(var4_6, -9223372036854775807L);
            if (this.outputBuffer != null) {
                return false;
            }
        }
        this.drainingAudioProcessorIndex = -1;
        return true;
    }

    private long durationUsToFrames(long l2) {
        return l2 * (long)this.outputSampleRate / 1000000L;
    }

    private void flushAudioProcessors() {
        AudioProcessor[] arraudioProcessor;
        for (int i2 = 0; i2 < (arraudioProcessor = this.activeAudioProcessors).length; ++i2) {
            AudioProcessor audioProcessor = arraudioProcessor[i2];
            audioProcessor.flush();
            this.outputBuffers[i2] = audioProcessor.getOutput();
        }
    }

    private long framesToDurationUs(long l2) {
        return l2 * 1000000L / (long)this.outputSampleRate;
    }

    private AudioProcessor[] getAvailableAudioProcessors() {
        if (this.shouldConvertHighResIntPcmToFloat) {
            return this.toFloatPcmAvailableAudioProcessors;
        }
        return this.toIntPcmAvailableAudioProcessors;
    }

    private static int getFramesPerEncodedSample(int n2, ByteBuffer byteBuffer) {
        if (n2 != 7 && n2 != 8) {
            if (n2 == 5) {
                return Ac3Util.getAc3SyncframeAudioSampleCount();
            }
            if (n2 == 6) {
                return Ac3Util.parseEAc3SyncframeAudioSampleCount(byteBuffer);
            }
            if (n2 == 14) {
                int n3 = Ac3Util.findTrueHdSyncframeOffset(byteBuffer);
                if (n3 == -1) {
                    return 0;
                }
                return 16 * Ac3Util.parseTrueHdSyncframeAudioSampleCount(byteBuffer, n3);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unexpected audio encoding: ");
            stringBuilder.append(n2);
            throw new IllegalStateException(stringBuilder.toString());
        }
        return DtsUtil.parseDtsAudioSampleCount(byteBuffer);
    }

    private long getSubmittedFrames() {
        if (this.isInputPcm) {
            return this.submittedPcmBytes / (long)this.pcmFrameSize;
        }
        return this.submittedEncodedFrames;
    }

    private long getWrittenFrames() {
        if (this.isInputPcm) {
            return this.writtenPcmBytes / (long)this.outputPcmFrameSize;
        }
        return this.writtenEncodedFrames;
    }

    private void initialize() throws AudioSink.InitializationException {
        AudioTrack audioTrack;
        this.releasingConditionVariable.block();
        this.audioTrack = audioTrack = this.initializeAudioTrack();
        int n2 = audioTrack.getAudioSessionId();
        if (enablePreV21AudioSessionWorkaround && Util.SDK_INT < 21) {
            AudioTrack audioTrack2 = this.keepSessionIdAudioTrack;
            if (audioTrack2 != null && n2 != audioTrack2.getAudioSessionId()) {
                this.releaseKeepSessionIdAudioTrack();
            }
            if (this.keepSessionIdAudioTrack == null) {
                this.keepSessionIdAudioTrack = this.initializeKeepSessionIdAudioTrack(n2);
            }
        }
        if (this.audioSessionId != n2) {
            this.audioSessionId = n2;
            AudioSink.Listener listener = this.listener;
            if (listener != null) {
                listener.onAudioSessionId(n2);
            }
        }
        PlaybackParameters playbackParameters = this.canApplyPlaybackParameters ? this.audioProcessorChain.applyPlaybackParameters(this.playbackParameters) : PlaybackParameters.DEFAULT;
        this.playbackParameters = playbackParameters;
        this.setupAudioProcessors();
        this.audioTrackPositionTracker.setAudioTrack(this.audioTrack, this.outputEncoding, this.outputPcmFrameSize, this.bufferSize);
        this.setVolumeInternal();
    }

    private AudioTrack initializeAudioTrack() throws AudioSink.InitializationException {
        int n2;
        AudioTrack audioTrack;
        if (Util.SDK_INT >= 21) {
            audioTrack = this.createAudioTrackV21();
        } else {
            int n3 = Util.getStreamTypeForAudioUsage(this.audioAttributes.usage);
            if (this.audioSessionId == 0) {
                int n4 = this.outputSampleRate;
                int n5 = this.outputChannelConfig;
                int n6 = this.outputEncoding;
                int n7 = this.bufferSize;
                audioTrack = new AudioTrack(n3, n4, n5, n6, n7, 1);
            } else {
                int n8 = this.outputSampleRate;
                int n9 = this.outputChannelConfig;
                int n10 = this.outputEncoding;
                int n11 = this.bufferSize;
                int n12 = this.audioSessionId;
                audioTrack = new AudioTrack(n3, n8, n9, n10, n11, 1, n12);
            }
        }
        n2 = audioTrack.getState();
        if (n2 == 1) {
            return audioTrack;
        }
        try {
            audioTrack.release();
        }
        catch (Exception exception) {}
        throw new AudioSink.InitializationException(n2, this.outputSampleRate, this.outputChannelConfig, this.bufferSize);
    }

    private AudioTrack initializeKeepSessionIdAudioTrack(int n2) {
        AudioTrack audioTrack = new AudioTrack(3, 4000, 4, 2, 2, 0, n2);
        return audioTrack;
    }

    private long inputFramesToDurationUs(long l2) {
        return l2 * 1000000L / (long)this.inputSampleRate;
    }

    private boolean isInitialized() {
        return this.audioTrack != null;
    }

    private void processBuffers(long l2) throws AudioSink.WriteException {
        int n2;
        int n3 = n2 = this.activeAudioProcessors.length;
        while (n3 >= 0) {
            ByteBuffer byteBuffer;
            if (n3 > 0) {
                byteBuffer = this.outputBuffers[n3 - 1];
            } else {
                byteBuffer = this.inputBuffer;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.EMPTY_BUFFER;
                }
            }
            if (n3 == n2) {
                this.writeBuffer(byteBuffer, l2);
            } else {
                ByteBuffer byteBuffer2;
                AudioProcessor audioProcessor = this.activeAudioProcessors[n3];
                audioProcessor.queueInput(byteBuffer);
                this.outputBuffers[n3] = byteBuffer2 = audioProcessor.getOutput();
                if (byteBuffer2.hasRemaining()) {
                    ++n3;
                    continue;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            }
            --n3;
        }
    }

    private void releaseKeepSessionIdAudioTrack() {
        final AudioTrack audioTrack = this.keepSessionIdAudioTrack;
        if (audioTrack == null) {
            return;
        }
        this.keepSessionIdAudioTrack = null;
        new Thread(){

            public void run() {
                audioTrack.release();
            }
        }.start();
    }

    private void setVolumeInternal() {
        if (!this.isInitialized()) {
            return;
        }
        if (Util.SDK_INT >= 21) {
            DefaultAudioSink.setVolumeInternalV21(this.audioTrack, this.volume);
            return;
        }
        DefaultAudioSink.setVolumeInternalV3(this.audioTrack, this.volume);
    }

    private static void setVolumeInternalV21(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }

    private static void setVolumeInternalV3(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }

    private void setupAudioProcessors() {
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : this.getAvailableAudioProcessors()) {
            if (audioProcessor.isActive()) {
                arrayList.add((Object)audioProcessor);
                continue;
            }
            audioProcessor.flush();
        }
        int n2 = arrayList.size();
        this.activeAudioProcessors = (AudioProcessor[])arrayList.toArray((Object[])new AudioProcessor[n2]);
        this.outputBuffers = new ByteBuffer[n2];
        this.flushAudioProcessors();
    }

    private void writeBuffer(ByteBuffer byteBuffer, long l2) throws AudioSink.WriteException {
        int n2;
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ByteBuffer byteBuffer2 = this.outputBuffer;
        boolean bl = true;
        if (byteBuffer2 != null) {
            boolean bl2 = byteBuffer2 == byteBuffer;
            Assertions.checkArgument((boolean)bl2);
        } else {
            this.outputBuffer = byteBuffer;
            if (Util.SDK_INT < 21) {
                int n3 = byteBuffer.remaining();
                byte[] arrby = this.preV21OutputBuffer;
                if (arrby == null || arrby.length < n3) {
                    this.preV21OutputBuffer = new byte[n3];
                }
                int n4 = byteBuffer.position();
                byteBuffer.get(this.preV21OutputBuffer, 0, n3);
                byteBuffer.position(n4);
                this.preV21OutputBufferOffset = 0;
            }
        }
        int n5 = byteBuffer.remaining();
        if (Util.SDK_INT < 21) {
            int n6;
            int n7 = this.audioTrackPositionTracker.getAvailableBufferSize(this.writtenPcmBytes);
            n2 = 0;
            if (n7 > 0 && (n2 = this.audioTrack.write(this.preV21OutputBuffer, this.preV21OutputBufferOffset, n6 = Math.min((int)n5, (int)n7))) > 0) {
                this.preV21OutputBufferOffset = n2 + this.preV21OutputBufferOffset;
                byteBuffer.position(n2 + byteBuffer.position());
            }
        } else if (this.tunneling) {
            if (l2 == -9223372036854775807L) {
                bl = false;
            }
            Assertions.checkState((boolean)bl);
            n2 = this.writeNonBlockingWithAvSyncV21(this.audioTrack, byteBuffer, n5, l2);
        } else {
            n2 = DefaultAudioSink.writeNonBlockingV21(this.audioTrack, byteBuffer, n5);
        }
        this.lastFeedElapsedRealtimeMs = SystemClock.elapsedRealtime();
        if (n2 >= 0) {
            boolean bl3 = this.isInputPcm;
            if (bl3) {
                this.writtenPcmBytes += (long)n2;
            }
            if (n2 == n5) {
                if (!bl3) {
                    this.writtenEncodedFrames += (long)this.framesPerEncodedSample;
                }
                this.outputBuffer = null;
            }
            return;
        }
        throw new AudioSink.WriteException(n2);
    }

    private static int writeNonBlockingV21(AudioTrack audioTrack, ByteBuffer byteBuffer, int n2) {
        return audioTrack.write(byteBuffer, n2, 1);
    }

    private int writeNonBlockingWithAvSyncV21(AudioTrack audioTrack, ByteBuffer byteBuffer, int n2, long l2) {
        int n3;
        int n4;
        if (this.avSyncHeader == null) {
            ByteBuffer byteBuffer2;
            this.avSyncHeader = byteBuffer2 = ByteBuffer.allocate((int)16);
            byteBuffer2.order(ByteOrder.BIG_ENDIAN);
            this.avSyncHeader.putInt(1431633921);
        }
        if (this.bytesUntilNextAvSync == 0) {
            this.avSyncHeader.putInt(4, n2);
            this.avSyncHeader.putLong(8, l2 * 1000L);
            this.avSyncHeader.position(0);
            this.bytesUntilNextAvSync = n2;
        }
        if ((n4 = this.avSyncHeader.remaining()) > 0) {
            int n5 = audioTrack.write(this.avSyncHeader, n4, 1);
            if (n5 < 0) {
                this.bytesUntilNextAvSync = 0;
                return n5;
            }
            if (n5 < n4) {
                return 0;
            }
        }
        if ((n3 = DefaultAudioSink.writeNonBlockingV21(audioTrack, byteBuffer, n2)) < 0) {
            this.bytesUntilNextAvSync = 0;
            return n3;
        }
        this.bytesUntilNextAvSync -= n3;
        return n3;
    }

    /*
     * Exception decompiling
     */
    @Override
    public final void configure(int var1_1, int var2_2, int var3_3, int var4_4, int[] var5_5, int var6_6, int var7_7) throws AudioSink.ConfigurationException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
        // org.benf.cfr.reader.b.a.a.i.b(Op03SimpleStatement.java:414)
        // org.benf.cfr.reader.b.a.a.b.ad.a(Misc.java:226)
        // org.benf.cfr.reader.b.a.a.b.l.a(ConditionalRewriter.java:623)
        // org.benf.cfr.reader.b.a.a.b.l.a(ConditionalRewriter.java:52)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:576)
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

    @Override
    public final void disableTunneling() {
        if (this.tunneling) {
            this.tunneling = false;
            this.audioSessionId = 0;
            this.reset();
        }
    }

    @Override
    public final void enableTunnelingV21(int n2) {
        boolean bl = Util.SDK_INT >= 21;
        Assertions.checkState((boolean)bl);
        if (!this.tunneling || this.audioSessionId != n2) {
            this.tunneling = true;
            this.audioSessionId = n2;
            this.reset();
        }
    }

    @Override
    public final long getCurrentPositionUs(boolean bl) {
        if (this.isInitialized() && this.startMediaTimeState != 0) {
            long l2 = Math.min((long)this.audioTrackPositionTracker.getCurrentPositionUs(bl), (long)this.framesToDurationUs(this.getWrittenFrames()));
            return this.startMediaTimeUs + this.applySkipping(this.applySpeedup(l2));
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final PlaybackParameters getPlaybackParameters() {
        return this.playbackParameters;
    }

    @Override
    public final boolean handleBuffer(ByteBuffer byteBuffer, long l2) throws AudioSink.InitializationException, AudioSink.WriteException {
        ByteBuffer byteBuffer2 = this.inputBuffer;
        boolean bl = byteBuffer2 == null || byteBuffer == byteBuffer2;
        Assertions.checkArgument((boolean)bl);
        if (!this.isInitialized()) {
            this.initialize();
            if (this.playing) {
                this.play();
            }
        }
        if (!this.audioTrackPositionTracker.mayHandleBuffer(this.getWrittenFrames())) {
            return false;
        }
        if (this.inputBuffer == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.isInputPcm && this.framesPerEncodedSample == 0) {
                int n2;
                this.framesPerEncodedSample = n2 = DefaultAudioSink.getFramesPerEncodedSample(this.outputEncoding, byteBuffer);
                if (n2 == 0) {
                    return true;
                }
            }
            if (this.afterDrainPlaybackParameters != null) {
                if (!this.drainAudioProcessorsToEndOfStream()) {
                    return false;
                }
                PlaybackParameters playbackParameters = this.afterDrainPlaybackParameters;
                this.afterDrainPlaybackParameters = null;
                PlaybackParameters playbackParameters2 = this.audioProcessorChain.applyPlaybackParameters(playbackParameters);
                ArrayDeque<PlaybackParametersCheckpoint> arrayDeque = this.playbackParametersCheckpoints;
                PlaybackParametersCheckpoint playbackParametersCheckpoint = new PlaybackParametersCheckpoint(playbackParameters2, Math.max((long)0L, (long)l2), this.framesToDurationUs(this.getWrittenFrames()));
                arrayDeque.add((Object)playbackParametersCheckpoint);
                this.setupAudioProcessors();
            }
            if (this.startMediaTimeState == 0) {
                this.startMediaTimeUs = Math.max((long)0L, (long)l2);
                this.startMediaTimeState = 1;
            } else {
                long l3 = this.startMediaTimeUs + this.inputFramesToDurationUs(this.getSubmittedFrames());
                if (this.startMediaTimeState == 1 && Math.abs((long)(l3 - l2)) > 200000L) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Discontinuity detected [expected ");
                    stringBuilder.append(l3);
                    stringBuilder.append(", got ");
                    stringBuilder.append(l2);
                    stringBuilder.append("]");
                    Log.e((String)TAG, (String)stringBuilder.toString());
                    this.startMediaTimeState = 2;
                }
                if (this.startMediaTimeState == 2) {
                    this.startMediaTimeUs += l2 - l3;
                    this.startMediaTimeState = 1;
                    AudioSink.Listener listener = this.listener;
                    if (listener != null) {
                        listener.onPositionDiscontinuity();
                    }
                }
            }
            if (this.isInputPcm) {
                this.submittedPcmBytes += (long)byteBuffer.remaining();
            } else {
                this.submittedEncodedFrames += (long)this.framesPerEncodedSample;
            }
            this.inputBuffer = byteBuffer;
        }
        if (this.processingEnabled) {
            this.processBuffers(l2);
        } else {
            this.writeBuffer(this.inputBuffer, l2);
        }
        if (!this.inputBuffer.hasRemaining()) {
            this.inputBuffer = null;
            return true;
        }
        if (this.audioTrackPositionTracker.isStalled(this.getWrittenFrames())) {
            Log.w((String)TAG, (String)"Resetting stalled audio track");
            this.reset();
            return true;
        }
        return false;
    }

    @Override
    public final void handleDiscontinuity() {
        if (this.startMediaTimeState == 1) {
            this.startMediaTimeState = 2;
        }
    }

    @Override
    public final boolean hasPendingData() {
        return this.isInitialized() && this.audioTrackPositionTracker.hasPendingData(this.getWrittenFrames());
    }

    @Override
    public final boolean isEncodingSupported(int n2) {
        boolean bl = Util.isEncodingPcm(n2);
        boolean bl2 = true;
        if (bl) {
            if (n2 == 4) {
                if (Util.SDK_INT >= 21) {
                    return bl2;
                }
                bl2 = false;
            }
            return bl2;
        }
        AudioCapabilities audioCapabilities = this.audioCapabilities;
        if (audioCapabilities != null && audioCapabilities.supportsEncoding(n2)) {
            return bl2;
        }
        return false;
    }

    @Override
    public final boolean isEnded() {
        return !this.isInitialized() || this.handledEndOfStream && !this.hasPendingData();
        {
        }
    }

    @Override
    public final void pause() {
        this.playing = false;
        if (this.isInitialized() && this.audioTrackPositionTracker.pause()) {
            this.audioTrack.pause();
        }
    }

    @Override
    public final void play() {
        this.playing = true;
        if (this.isInitialized()) {
            this.audioTrackPositionTracker.start();
            this.audioTrack.play();
        }
    }

    @Override
    public final void playToEndOfStream() throws AudioSink.WriteException {
        if (!this.handledEndOfStream) {
            if (!this.isInitialized()) {
                return;
            }
            if (this.drainAudioProcessorsToEndOfStream()) {
                this.audioTrackPositionTracker.handleEndOfStream(this.getWrittenFrames());
                this.audioTrack.stop();
                this.bytesUntilNextAvSync = 0;
                this.handledEndOfStream = true;
            }
        }
    }

    @Override
    public final void release() {
        this.reset();
        this.releaseKeepSessionIdAudioTrack();
        AudioProcessor[] arraudioProcessor = this.toIntPcmAvailableAudioProcessors;
        int n2 = arraudioProcessor.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arraudioProcessor[i2].reset();
        }
        AudioProcessor[] arraudioProcessor2 = this.toFloatPcmAvailableAudioProcessors;
        int n3 = arraudioProcessor2.length;
        for (int i3 = 0; i3 < n3; ++i3) {
            arraudioProcessor2[i3].reset();
        }
        this.audioSessionId = 0;
        this.playing = false;
    }

    @Override
    public final void reset() {
        if (this.isInitialized()) {
            this.submittedPcmBytes = 0L;
            this.submittedEncodedFrames = 0L;
            this.writtenPcmBytes = 0L;
            this.writtenEncodedFrames = 0L;
            this.framesPerEncodedSample = 0;
            PlaybackParameters playbackParameters = this.afterDrainPlaybackParameters;
            if (playbackParameters != null) {
                this.playbackParameters = playbackParameters;
                this.afterDrainPlaybackParameters = null;
            } else if (!this.playbackParametersCheckpoints.isEmpty()) {
                this.playbackParameters = ((PlaybackParametersCheckpoint)this.playbackParametersCheckpoints.getLast()).playbackParameters;
            }
            this.playbackParametersCheckpoints.clear();
            this.playbackParametersOffsetUs = 0L;
            this.playbackParametersPositionUs = 0L;
            this.inputBuffer = null;
            this.outputBuffer = null;
            this.flushAudioProcessors();
            this.handledEndOfStream = false;
            this.drainingAudioProcessorIndex = -1;
            this.avSyncHeader = null;
            this.bytesUntilNextAvSync = 0;
            this.startMediaTimeState = 0;
            if (this.audioTrackPositionTracker.isPlaying()) {
                this.audioTrack.pause();
            }
            final AudioTrack audioTrack = this.audioTrack;
            this.audioTrack = null;
            this.audioTrackPositionTracker.reset();
            this.releasingConditionVariable.close();
            new Thread(){

                public void run() {
                    try {
                        audioTrack.flush();
                        audioTrack.release();
                        return;
                    }
                    finally {
                        DefaultAudioSink.this.releasingConditionVariable.open();
                    }
                }
            }.start();
        }
    }

    @Override
    public final void setAudioAttributes(AudioAttributes audioAttributes) {
        if (this.audioAttributes.equals(audioAttributes)) {
            return;
        }
        this.audioAttributes = audioAttributes;
        if (this.tunneling) {
            return;
        }
        this.reset();
        this.audioSessionId = 0;
    }

    @Override
    public final void setAudioSessionId(int n2) {
        if (this.audioSessionId != n2) {
            this.audioSessionId = n2;
            this.reset();
        }
    }

    @Override
    public final void setListener(AudioSink.Listener listener) {
        this.listener = listener;
    }

    @Override
    public final PlaybackParameters setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (this.isInitialized() && !this.canApplyPlaybackParameters) {
            PlaybackParameters playbackParameters2;
            this.playbackParameters = playbackParameters2 = PlaybackParameters.DEFAULT;
            return playbackParameters2;
        }
        PlaybackParameters playbackParameters3 = this.afterDrainPlaybackParameters;
        if (playbackParameters3 == null) {
            playbackParameters3 = !this.playbackParametersCheckpoints.isEmpty() ? ((PlaybackParametersCheckpoint)this.playbackParametersCheckpoints.getLast()).playbackParameters : this.playbackParameters;
        }
        if (!playbackParameters.equals(playbackParameters3)) {
            if (this.isInitialized()) {
                this.afterDrainPlaybackParameters = playbackParameters;
            } else {
                this.playbackParameters = this.audioProcessorChain.applyPlaybackParameters(playbackParameters);
            }
        }
        return this.playbackParameters;
    }

    @Override
    public final void setVolume(float f2) {
        if (this.volume != f2) {
            this.volume = f2;
            this.setVolumeInternal();
        }
    }

    public static interface AudioProcessorChain {
        public PlaybackParameters applyPlaybackParameters(PlaybackParameters var1);

        public AudioProcessor[] getAudioProcessors();

        public long getMediaDuration(long var1);

        public long getSkippedOutputFrameCount();
    }

    public static class DefaultAudioProcessorChain
    implements AudioProcessorChain {
        private final AudioProcessor[] audioProcessors;
        private final SilenceSkippingAudioProcessor silenceSkippingAudioProcessor;
        private final SonicAudioProcessor sonicAudioProcessor;

        public /* varargs */ DefaultAudioProcessorChain(AudioProcessor ... arraudioProcessor) {
            SonicAudioProcessor sonicAudioProcessor;
            SilenceSkippingAudioProcessor silenceSkippingAudioProcessor;
            AudioProcessor[] arraudioProcessor2 = (AudioProcessor[])Arrays.copyOf((Object[])arraudioProcessor, (int)(2 + arraudioProcessor.length));
            this.audioProcessors = arraudioProcessor2;
            this.silenceSkippingAudioProcessor = silenceSkippingAudioProcessor = new SilenceSkippingAudioProcessor();
            this.sonicAudioProcessor = sonicAudioProcessor = new SonicAudioProcessor();
            arraudioProcessor2[arraudioProcessor.length] = silenceSkippingAudioProcessor;
            arraudioProcessor2[1 + arraudioProcessor.length] = sonicAudioProcessor;
        }

        @Override
        public PlaybackParameters applyPlaybackParameters(PlaybackParameters playbackParameters) {
            this.silenceSkippingAudioProcessor.setEnabled(playbackParameters.skipSilence);
            return new PlaybackParameters(this.sonicAudioProcessor.setSpeed(playbackParameters.speed), this.sonicAudioProcessor.setPitch(playbackParameters.pitch), playbackParameters.skipSilence);
        }

        @Override
        public AudioProcessor[] getAudioProcessors() {
            return this.audioProcessors;
        }

        @Override
        public long getMediaDuration(long l2) {
            return this.sonicAudioProcessor.scaleDurationForSpeedup(l2);
        }

        @Override
        public long getSkippedOutputFrameCount() {
            return this.silenceSkippingAudioProcessor.getSkippedFrames();
        }
    }

    public static final class InvalidAudioTrackTimestampException
    extends RuntimeException {
        private InvalidAudioTrackTimestampException(String string2) {
            super(string2);
        }
    }

    private static final class PlaybackParametersCheckpoint {
        private final long mediaTimeUs;
        private final PlaybackParameters playbackParameters;
        private final long positionUs;

        private PlaybackParametersCheckpoint(PlaybackParameters playbackParameters, long l2, long l3) {
            this.playbackParameters = playbackParameters;
            this.mediaTimeUs = l2;
            this.positionUs = l3;
        }
    }

    private final class PositionTrackerListener
    implements AudioTrackPositionTracker.Listener {
        private PositionTrackerListener() {
        }

        @Override
        public final void onInvalidLatency(long l2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring impossibly large audio latency: ");
            stringBuilder.append(l2);
            Log.w((String)DefaultAudioSink.TAG, (String)stringBuilder.toString());
        }

        @Override
        public final void onPositionFramesMismatch(long l2, long l3, long l4, long l5) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Spurious audio timestamp (frame position mismatch): ");
            stringBuilder.append(l2);
            stringBuilder.append(", ");
            stringBuilder.append(l3);
            stringBuilder.append(", ");
            stringBuilder.append(l4);
            stringBuilder.append(", ");
            stringBuilder.append(l5);
            stringBuilder.append(", ");
            stringBuilder.append(DefaultAudioSink.this.getSubmittedFrames());
            stringBuilder.append(", ");
            stringBuilder.append(DefaultAudioSink.this.getWrittenFrames());
            String string2 = stringBuilder.toString();
            if (!DefaultAudioSink.failOnSpuriousAudioTimestamp) {
                Log.w((String)DefaultAudioSink.TAG, (String)string2);
                return;
            }
            throw new InvalidAudioTrackTimestampException(string2);
        }

        @Override
        public final void onSystemTimeUsMismatch(long l2, long l3, long l4, long l5) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Spurious audio timestamp (system clock mismatch): ");
            stringBuilder.append(l2);
            stringBuilder.append(", ");
            stringBuilder.append(l3);
            stringBuilder.append(", ");
            stringBuilder.append(l4);
            stringBuilder.append(", ");
            stringBuilder.append(l5);
            stringBuilder.append(", ");
            stringBuilder.append(DefaultAudioSink.this.getSubmittedFrames());
            stringBuilder.append(", ");
            stringBuilder.append(DefaultAudioSink.this.getWrittenFrames());
            String string2 = stringBuilder.toString();
            if (!DefaultAudioSink.failOnSpuriousAudioTimestamp) {
                Log.w((String)DefaultAudioSink.TAG, (String)string2);
                return;
            }
            throw new InvalidAudioTrackTimestampException(string2);
        }

        @Override
        public final void onUnderrun(int n2, long l2) {
            if (DefaultAudioSink.this.listener != null) {
                long l3 = SystemClock.elapsedRealtime() - DefaultAudioSink.this.lastFeedElapsedRealtimeMs;
                DefaultAudioSink.this.listener.onUnderrun(n2, l2, l3);
            }
        }
    }

    private static @interface StartMediaTimeState {
    }

}

