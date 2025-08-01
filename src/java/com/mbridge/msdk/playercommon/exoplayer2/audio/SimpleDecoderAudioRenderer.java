/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.SystemClock
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.FormatHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilities
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioDecoderException
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener$EventDispatcher
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleOutputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession$DrmSessionException
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.annotation.Annotation
 *  java.nio.ByteBuffer
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.FormatHolder;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioAttributes;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioSink;
import com.mbridge.msdk.playercommon.exoplayer2.audio.DefaultAudioSink;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.SimpleOutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSessionManager;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock;
import com.mbridge.msdk.playercommon.exoplayer2.util.TraceUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;

public abstract class SimpleDecoderAudioRenderer
extends BaseRenderer
implements MediaClock {
    private static final int REINITIALIZATION_STATE_NONE = 0;
    private static final int REINITIALIZATION_STATE_SIGNAL_END_OF_STREAM = 1;
    private static final int REINITIALIZATION_STATE_WAIT_END_OF_STREAM = 2;
    private boolean allowFirstBufferPositionDiscontinuity;
    private boolean allowPositionDiscontinuity;
    private final AudioSink audioSink;
    private boolean audioTrackNeedsConfigure;
    private long currentPositionUs;
    private SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> decoder;
    private DecoderCounters decoderCounters;
    private boolean decoderReceivedBuffers;
    private int decoderReinitializationState;
    private DrmSession<ExoMediaCrypto> drmSession;
    private final DrmSessionManager<ExoMediaCrypto> drmSessionManager;
    private int encoderDelay;
    private int encoderPadding;
    private final AudioRendererEventListener.EventDispatcher eventDispatcher;
    private final DecoderInputBuffer flagsOnlyBuffer;
    private final FormatHolder formatHolder;
    private DecoderInputBuffer inputBuffer;
    private Format inputFormat;
    private boolean inputStreamEnded;
    private SimpleOutputBuffer outputBuffer;
    private boolean outputStreamEnded;
    private DrmSession<ExoMediaCrypto> pendingDrmSession;
    private final boolean playClearSamplesWithoutKeys;
    private boolean waitingForKeys;

    public SimpleDecoderAudioRenderer() {
        this(null, null, new AudioProcessor[0]);
    }

    public SimpleDecoderAudioRenderer(Handler handler, AudioRendererEventListener audioRendererEventListener, AudioCapabilities audioCapabilities) {
        this(handler, audioRendererEventListener, audioCapabilities, null, false, new AudioProcessor[0]);
    }

    public /* varargs */ SimpleDecoderAudioRenderer(Handler handler, AudioRendererEventListener audioRendererEventListener, AudioCapabilities audioCapabilities, DrmSessionManager<ExoMediaCrypto> drmSessionManager, boolean bl, AudioProcessor ... arraudioProcessor) {
        this(handler, audioRendererEventListener, drmSessionManager, bl, new DefaultAudioSink(audioCapabilities, arraudioProcessor));
    }

    public SimpleDecoderAudioRenderer(Handler handler, AudioRendererEventListener audioRendererEventListener, DrmSessionManager<ExoMediaCrypto> drmSessionManager, boolean bl, AudioSink audioSink) {
        super(1);
        this.drmSessionManager = drmSessionManager;
        this.playClearSamplesWithoutKeys = bl;
        this.eventDispatcher = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
        this.audioSink = audioSink;
        audioSink.setListener(new AudioSinkListener());
        this.formatHolder = new FormatHolder();
        this.flagsOnlyBuffer = DecoderInputBuffer.newFlagsOnlyInstance();
        this.decoderReinitializationState = 0;
        this.audioTrackNeedsConfigure = true;
    }

    public /* varargs */ SimpleDecoderAudioRenderer(Handler handler, AudioRendererEventListener audioRendererEventListener, AudioProcessor ... arraudioProcessor) {
        this(handler, audioRendererEventListener, null, null, false, arraudioProcessor);
    }

    private boolean drainOutputBuffer() throws ExoPlaybackException, AudioDecoderException, AudioSink.ConfigurationException, AudioSink.InitializationException, AudioSink.WriteException {
        if (this.outputBuffer == null) {
            SimpleOutputBuffer simpleOutputBuffer;
            this.outputBuffer = simpleOutputBuffer = (SimpleOutputBuffer)this.decoder.dequeueOutputBuffer();
            if (simpleOutputBuffer == null) {
                return false;
            }
            DecoderCounters decoderCounters = this.decoderCounters;
            decoderCounters.skippedOutputBufferCount += this.outputBuffer.skippedOutputBufferCount;
        }
        if (this.outputBuffer.isEndOfStream()) {
            if (this.decoderReinitializationState == 2) {
                this.releaseDecoder();
                this.maybeInitDecoder();
                this.audioTrackNeedsConfigure = true;
                return false;
            }
            this.outputBuffer.release();
            this.outputBuffer = null;
            this.processEndOfStream();
            return false;
        }
        if (this.audioTrackNeedsConfigure) {
            Format format = this.getOutputFormat();
            this.audioSink.configure(format.pcmEncoding, format.channelCount, format.sampleRate, 0, null, this.encoderDelay, this.encoderPadding);
            this.audioTrackNeedsConfigure = false;
        }
        if (this.audioSink.handleBuffer(this.outputBuffer.data, this.outputBuffer.timeUs)) {
            DecoderCounters decoderCounters = this.decoderCounters;
            decoderCounters.renderedOutputBufferCount = 1 + decoderCounters.renderedOutputBufferCount;
            this.outputBuffer.release();
            this.outputBuffer = null;
            return true;
        }
        return false;
    }

    private boolean feedInputBuffer() throws AudioDecoderException, ExoPlaybackException {
        SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> simpleDecoder = this.decoder;
        if (simpleDecoder != null && this.decoderReinitializationState != 2) {
            boolean bl;
            if (this.inputStreamEnded) {
                return false;
            }
            if (this.inputBuffer == null) {
                DecoderInputBuffer decoderInputBuffer;
                this.inputBuffer = decoderInputBuffer = simpleDecoder.dequeueInputBuffer();
                if (decoderInputBuffer == null) {
                    return false;
                }
            }
            if (this.decoderReinitializationState == 1) {
                this.inputBuffer.setFlags(4);
                this.decoder.queueInputBuffer(this.inputBuffer);
                this.inputBuffer = null;
                this.decoderReinitializationState = 2;
                return false;
            }
            int n2 = this.waitingForKeys ? -4 : this.readSource(this.formatHolder, this.inputBuffer, false);
            if (n2 == -3) {
                return false;
            }
            if (n2 == -5) {
                this.onInputFormatChanged(this.formatHolder.format);
                return true;
            }
            if (this.inputBuffer.isEndOfStream()) {
                this.inputStreamEnded = true;
                this.decoder.queueInputBuffer(this.inputBuffer);
                this.inputBuffer = null;
                return false;
            }
            this.waitingForKeys = bl = this.shouldWaitForKeys(this.inputBuffer.isEncrypted());
            if (bl) {
                return false;
            }
            this.inputBuffer.flip();
            this.onQueueInputBuffer(this.inputBuffer);
            this.decoder.queueInputBuffer(this.inputBuffer);
            this.decoderReceivedBuffers = true;
            DecoderCounters decoderCounters = this.decoderCounters;
            decoderCounters.inputBufferCount = 1 + decoderCounters.inputBufferCount;
            this.inputBuffer = null;
            return true;
        }
        return false;
    }

    private void flushDecoder() throws ExoPlaybackException {
        this.waitingForKeys = false;
        if (this.decoderReinitializationState != 0) {
            this.releaseDecoder();
            this.maybeInitDecoder();
            return;
        }
        this.inputBuffer = null;
        SimpleOutputBuffer simpleOutputBuffer = this.outputBuffer;
        if (simpleOutputBuffer != null) {
            simpleOutputBuffer.release();
            this.outputBuffer = null;
        }
        this.decoder.flush();
        this.decoderReceivedBuffers = false;
    }

    private void maybeInitDecoder() throws ExoPlaybackException {
        if (this.decoder != null) {
            return;
        }
        DrmSession<ExoMediaCrypto> drmSession = this.pendingDrmSession;
        this.drmSession = drmSession;
        ExoMediaCrypto exoMediaCrypto = null;
        if (drmSession != null && (exoMediaCrypto = drmSession.getMediaCrypto()) == null && this.drmSession.getError() == null) {
            return;
        }
        try {
            long l2 = SystemClock.elapsedRealtime();
            TraceUtil.beginSection("createAudioDecoder");
            this.decoder = this.createDecoder(this.inputFormat, exoMediaCrypto);
            TraceUtil.endSection();
            long l3 = SystemClock.elapsedRealtime();
            this.eventDispatcher.decoderInitialized(this.decoder.getName(), l3, l3 - l2);
            DecoderCounters decoderCounters = this.decoderCounters;
            decoderCounters.decoderInitCount = 1 + decoderCounters.decoderInitCount;
            return;
        }
        catch (AudioDecoderException audioDecoderException) {
            throw ExoPlaybackException.createForRenderer((Exception)((Object)audioDecoderException), this.getIndex());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void onInputFormatChanged(Format format) throws ExoPlaybackException {
        Format format2 = this.inputFormat;
        this.inputFormat = format;
        DrmInitData drmInitData = format.drmInitData;
        DrmInitData drmInitData2 = format2 == null ? null : format2.drmInitData;
        if (true ^ Util.areEqual(drmInitData, drmInitData2)) {
            if (this.inputFormat.drmInitData != null) {
                DrmSessionManager<ExoMediaCrypto> drmSessionManager = this.drmSessionManager;
                if (drmSessionManager == null) throw ExoPlaybackException.createForRenderer((Exception)new IllegalStateException("Media requires a DrmSessionManager"), this.getIndex());
                DrmSession<ExoMediaCrypto> drmSession = drmSessionManager.acquireSession(Looper.myLooper(), this.inputFormat.drmInitData);
                this.pendingDrmSession = drmSession;
                if (drmSession == this.drmSession) {
                    this.drmSessionManager.releaseSession(drmSession);
                }
            } else {
                this.pendingDrmSession = null;
            }
        }
        if (this.decoderReceivedBuffers) {
            this.decoderReinitializationState = 1;
        } else {
            this.releaseDecoder();
            this.maybeInitDecoder();
            this.audioTrackNeedsConfigure = true;
        }
        this.encoderDelay = format.encoderDelay;
        this.encoderPadding = format.encoderPadding;
        this.eventDispatcher.inputFormatChanged(format);
    }

    private void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        if (this.allowFirstBufferPositionDiscontinuity && !decoderInputBuffer.isDecodeOnly()) {
            if (Math.abs((long)(decoderInputBuffer.timeUs - this.currentPositionUs)) > 500000L) {
                this.currentPositionUs = decoderInputBuffer.timeUs;
            }
            this.allowFirstBufferPositionDiscontinuity = false;
        }
    }

    private void processEndOfStream() throws ExoPlaybackException {
        this.outputStreamEnded = true;
        try {
            this.audioSink.playToEndOfStream();
            return;
        }
        catch (AudioSink.WriteException writeException) {
            throw ExoPlaybackException.createForRenderer(writeException, this.getIndex());
        }
    }

    private void releaseDecoder() {
        SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> simpleDecoder = this.decoder;
        if (simpleDecoder == null) {
            return;
        }
        this.inputBuffer = null;
        this.outputBuffer = null;
        simpleDecoder.release();
        this.decoder = null;
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.decoderReleaseCount = 1 + decoderCounters.decoderReleaseCount;
        this.decoderReinitializationState = 0;
        this.decoderReceivedBuffers = false;
    }

    private boolean shouldWaitForKeys(boolean bl) throws ExoPlaybackException {
        DrmSession<ExoMediaCrypto> drmSession = this.drmSession;
        if (drmSession != null) {
            if (!bl && this.playClearSamplesWithoutKeys) {
                return false;
            }
            int n2 = drmSession.getState();
            if (n2 != 1) {
                boolean bl2 = false;
                if (n2 != 4) {
                    bl2 = true;
                }
                return bl2;
            }
            throw ExoPlaybackException.createForRenderer((Exception)this.drmSession.getError(), this.getIndex());
        }
        return false;
    }

    private void updateCurrentPosition() {
        long l2 = this.audioSink.getCurrentPositionUs(this.isEnded());
        if (l2 != Long.MIN_VALUE) {
            if (!this.allowPositionDiscontinuity) {
                l2 = Math.max((long)this.currentPositionUs, (long)l2);
            }
            this.currentPositionUs = l2;
            this.allowPositionDiscontinuity = false;
        }
    }

    protected abstract SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> createDecoder(Format var1, ExoMediaCrypto var2) throws AudioDecoderException;

    @Override
    public MediaClock getMediaClock() {
        return this;
    }

    protected Format getOutputFormat() {
        return Format.createAudioSampleFormat(null, (String)"audio/raw", null, (int)-1, (int)-1, (int)this.inputFormat.channelCount, (int)this.inputFormat.sampleRate, (int)2, null, null, (int)0, null);
    }

    public PlaybackParameters getPlaybackParameters() {
        return this.audioSink.getPlaybackParameters();
    }

    public long getPositionUs() {
        if (this.getState() == 2) {
            this.updateCurrentPosition();
        }
        return this.currentPositionUs;
    }

    @Override
    public void handleMessage(int n2, Object object) throws ExoPlaybackException {
        if (n2 != 2) {
            if (n2 != 3) {
                super.handleMessage(n2, object);
                return;
            }
            AudioAttributes audioAttributes = (AudioAttributes)object;
            this.audioSink.setAudioAttributes(audioAttributes);
            return;
        }
        this.audioSink.setVolume(((Float)object).floatValue());
    }

    public boolean isEnded() {
        return this.outputStreamEnded && this.audioSink.isEnded();
    }

    public boolean isReady() {
        return this.audioSink.hasPendingData() || this.inputFormat != null && !this.waitingForKeys && (this.isSourceReady() || this.outputBuffer != null);
        {
        }
    }

    protected void onAudioSessionId(int n2) {
    }

    protected void onAudioTrackPositionDiscontinuity() {
    }

    protected void onAudioTrackUnderrun(int n2, long l2, long l3) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    protected void onDisabled() {
        block18 : {
            this.inputFormat = null;
            this.audioTrackNeedsConfigure = true;
            this.waitingForKeys = false;
            try {
                this.releaseDecoder();
                this.audioSink.release();
            }
            catch (Throwable throwable) {
                block19 : {
                    try {
                        DrmSession<ExoMediaCrypto> drmSession = this.drmSession;
                        if (drmSession == null) break block19;
                        this.drmSessionManager.releaseSession(drmSession);
                    }
                    catch (Throwable throwable2) {
                        try {
                            DrmSession<ExoMediaCrypto> drmSession3 = this.pendingDrmSession;
                            if (drmSession3 == null) throw throwable2;
                            if (drmSession3 == this.drmSession) throw throwable2;
                            this.drmSessionManager.releaseSession(drmSession3);
                            throw throwable2;
                        }
                        finally {
                            this.drmSession = null;
                            this.pendingDrmSession = null;
                            this.decoderCounters.ensureUpdated();
                            this.eventDispatcher.disabled(this.decoderCounters);
                        }
                    }
                }
                try {
                    DrmSession<ExoMediaCrypto> drmSession = this.pendingDrmSession;
                    if (drmSession == null) throw throwable;
                    if (drmSession == this.drmSession) throw throwable;
                    this.drmSessionManager.releaseSession(drmSession);
                    throw throwable;
                }
                finally {
                    this.drmSession = null;
                    this.pendingDrmSession = null;
                    this.decoderCounters.ensureUpdated();
                    this.eventDispatcher.disabled(this.decoderCounters);
                }
            }
            try {
                DrmSession<ExoMediaCrypto> drmSession = this.drmSession;
                if (drmSession == null) break block18;
                this.drmSessionManager.releaseSession(drmSession);
            }
            catch (Throwable throwable) {
                try {
                    DrmSession<ExoMediaCrypto> drmSession2 = this.pendingDrmSession;
                    if (drmSession2 == null) throw throwable;
                    if (drmSession2 == this.drmSession) throw throwable;
                    this.drmSessionManager.releaseSession(drmSession2);
                    throw throwable;
                }
                finally {
                    this.drmSession = null;
                    this.pendingDrmSession = null;
                    this.decoderCounters.ensureUpdated();
                    this.eventDispatcher.disabled(this.decoderCounters);
                }
            }
        }
        try {
            DrmSession<ExoMediaCrypto> drmSession = this.pendingDrmSession;
            if (drmSession == null) return;
            if (drmSession == this.drmSession) return;
            this.drmSessionManager.releaseSession(drmSession);
            return;
        }
        finally {
            this.drmSession = null;
            this.pendingDrmSession = null;
            this.decoderCounters.ensureUpdated();
            this.eventDispatcher.disabled(this.decoderCounters);
        }
    }

    @Override
    protected void onEnabled(boolean bl) throws ExoPlaybackException {
        DecoderCounters decoderCounters;
        this.decoderCounters = decoderCounters = new DecoderCounters();
        this.eventDispatcher.enabled(decoderCounters);
        int n2 = this.getConfiguration().tunnelingAudioSessionId;
        if (n2 != 0) {
            this.audioSink.enableTunnelingV21(n2);
            return;
        }
        this.audioSink.disableTunneling();
    }

    @Override
    protected void onPositionReset(long l2, boolean bl) throws ExoPlaybackException {
        this.audioSink.reset();
        this.currentPositionUs = l2;
        this.allowFirstBufferPositionDiscontinuity = true;
        this.allowPositionDiscontinuity = true;
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
        if (this.decoder != null) {
            this.flushDecoder();
        }
    }

    @Override
    protected void onStarted() {
        this.audioSink.play();
    }

    @Override
    protected void onStopped() {
        this.updateCurrentPosition();
        this.audioSink.pause();
    }

    public void render(long l2, long l3) throws ExoPlaybackException {
        if (this.outputStreamEnded) {
            try {
                this.audioSink.playToEndOfStream();
                return;
            }
            catch (AudioSink.WriteException writeException) {
                throw ExoPlaybackException.createForRenderer(writeException, this.getIndex());
            }
        }
        if (this.inputFormat == null) {
            this.flagsOnlyBuffer.clear();
            int n2 = this.readSource(this.formatHolder, this.flagsOnlyBuffer, true);
            if (n2 == -5) {
                this.onInputFormatChanged(this.formatHolder.format);
            } else {
                if (n2 == -4) {
                    Assertions.checkState((boolean)this.flagsOnlyBuffer.isEndOfStream());
                    this.inputStreamEnded = true;
                    this.processEndOfStream();
                }
                return;
            }
        }
        this.maybeInitDecoder();
        if (this.decoder != null) {
            void var5_9;
            try {
                TraceUtil.beginSection("drainAndFeed");
                while (this.drainOutputBuffer()) {
                }
                while (this.feedInputBuffer()) {
                }
                TraceUtil.endSection();
            }
            catch (AudioSink.WriteException writeException) {
            }
            catch (AudioSink.InitializationException initializationException) {
            }
            catch (AudioSink.ConfigurationException configurationException) {
            }
            catch (AudioDecoderException audioDecoderException) {
                // empty catch block
            }
            this.decoderCounters.ensureUpdated();
            return;
            throw ExoPlaybackException.createForRenderer((Exception)var5_9, this.getIndex());
        }
    }

    public PlaybackParameters setPlaybackParameters(PlaybackParameters playbackParameters) {
        return this.audioSink.setPlaybackParameters(playbackParameters);
    }

    @Override
    public final int supportsFormat(Format format) {
        int n2 = this.supportsFormatInternal(this.drmSessionManager, format);
        if (n2 <= 2) {
            return n2;
        }
        int n3 = Util.SDK_INT >= 21 ? 32 : 0;
        return n2 | (n3 | 8);
    }

    protected abstract int supportsFormatInternal(DrmSessionManager<ExoMediaCrypto> var1, Format var2);

    protected final boolean supportsOutputEncoding(int n2) {
        return this.audioSink.isEncodingSupported(n2);
    }

    private final class AudioSinkListener
    implements AudioSink.Listener {
        private AudioSinkListener() {
        }

        @Override
        public final void onAudioSessionId(int n2) {
            SimpleDecoderAudioRenderer.this.eventDispatcher.audioSessionId(n2);
            SimpleDecoderAudioRenderer.this.onAudioSessionId(n2);
        }

        @Override
        public final void onPositionDiscontinuity() {
            SimpleDecoderAudioRenderer.this.onAudioTrackPositionDiscontinuity();
            SimpleDecoderAudioRenderer.this.allowPositionDiscontinuity = true;
        }

        @Override
        public final void onUnderrun(int n2, long l2, long l3) {
            SimpleDecoderAudioRenderer.this.eventDispatcher.audioTrackUnderrun(n2, l2, l3);
            SimpleDecoderAudioRenderer.this.onAudioTrackUnderrun(n2, l2, l3);
        }
    }

    private static @interface ReinitializationState {
    }

}

