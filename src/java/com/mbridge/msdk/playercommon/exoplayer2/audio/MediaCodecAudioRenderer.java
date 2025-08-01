/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageManager
 *  android.media.MediaCodec
 *  android.media.MediaCrypto
 *  android.media.MediaFormat
 *  android.os.Handler
 *  android.view.Surface
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilities
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener$EventDispatcher
 *  com.mbridge.msdk.playercommon.exoplayer2.audio.DefaultAudioSink
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData$SchemeData
 *  com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo
 *  com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer
 *  com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecSelector
 *  com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.nio.ByteBuffer
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioAttributes;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioSink;
import com.mbridge.msdk.playercommon.exoplayer2.audio.DefaultAudioSink;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSessionManager;
import com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecSelector;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaFormatUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.util.List;

public class MediaCodecAudioRenderer
extends MediaCodecRenderer
implements MediaClock {
    private boolean allowFirstBufferPositionDiscontinuity;
    private boolean allowPositionDiscontinuity;
    private final AudioSink audioSink;
    private int channelCount;
    private int codecMaxInputSize;
    private boolean codecNeedsDiscardChannelsWorkaround;
    private final Context context;
    private long currentPositionUs;
    private int encoderDelay;
    private int encoderPadding;
    private final AudioRendererEventListener.EventDispatcher eventDispatcher;
    private boolean passthroughEnabled;
    private MediaFormat passthroughMediaFormat;
    private int pcmEncoding;

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector) {
        this(context, mediaCodecSelector, null, false);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, Handler handler, AudioRendererEventListener audioRendererEventListener) {
        this(context, mediaCodecSelector, null, false, handler, audioRendererEventListener);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean bl) {
        this(context, mediaCodecSelector, drmSessionManager, bl, null, null);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean bl, Handler handler, AudioRendererEventListener audioRendererEventListener) {
        this(context, mediaCodecSelector, drmSessionManager, bl, handler, audioRendererEventListener, null, new AudioProcessor[0]);
    }

    public /* varargs */ MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean bl, Handler handler, AudioRendererEventListener audioRendererEventListener, AudioCapabilities audioCapabilities, AudioProcessor ... arraudioProcessor) {
        this(context, mediaCodecSelector, drmSessionManager, bl, handler, audioRendererEventListener, (AudioSink)new DefaultAudioSink(audioCapabilities, arraudioProcessor));
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, boolean bl, Handler handler, AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        super(1, mediaCodecSelector, drmSessionManager, bl);
        this.context = context.getApplicationContext();
        this.audioSink = audioSink;
        this.eventDispatcher = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
        audioSink.setListener(new AudioSinkListener());
    }

    private static boolean areAdaptationCompatible(Format format, Format format2) {
        return format.sampleMimeType.equals((Object)format2.sampleMimeType) && format.channelCount == format2.channelCount && format.sampleRate == format2.sampleRate && format.encoderDelay == 0 && format.encoderPadding == 0 && format2.encoderDelay == 0 && format2.encoderPadding == 0 && format.initializationDataEquals(format2);
    }

    private static boolean codecNeedsDiscardChannelsWorkaround(String string) {
        return Util.SDK_INT < 24 && "OMX.SEC.aac.dec".equals((Object)string) && "samsung".equals((Object)Util.MANUFACTURER) && (Util.DEVICE.startsWith("zeroflte") || Util.DEVICE.startsWith("herolte") || Util.DEVICE.startsWith("heroqlte"));
    }

    private int getCodecMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        if (Util.SDK_INT < 24 && "OMX.google.raw.decoder".equals((Object)mediaCodecInfo.name)) {
            PackageManager packageManager;
            boolean bl = true;
            if (Util.SDK_INT == 23 && (packageManager = this.context.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
                bl = false;
            }
            if (bl) {
                return -1;
            }
        }
        return format.maxInputSize;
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

    protected boolean allowPassthrough(String string) {
        int n2 = MimeTypes.getEncoding(string);
        return n2 != 0 && this.audioSink.isEncodingSupported(n2);
    }

    protected int canKeepCodec(MediaCodec mediaCodec, MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        return 0;
    }

    protected void configureCodec(MediaCodecInfo mediaCodecInfo, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.codecMaxInputSize = this.getCodecMaxInputSize(mediaCodecInfo, format, this.getStreamFormats());
        this.codecNeedsDiscardChannelsWorkaround = MediaCodecAudioRenderer.codecNeedsDiscardChannelsWorkaround(mediaCodecInfo.name);
        this.passthroughEnabled = mediaCodecInfo.passthrough;
        String string = mediaCodecInfo.mimeType == null ? "audio/raw" : mediaCodecInfo.mimeType;
        MediaFormat mediaFormat = this.getMediaFormat(format, string, this.codecMaxInputSize);
        mediaCodec.configure(mediaFormat, null, mediaCrypto, 0);
        if (this.passthroughEnabled) {
            this.passthroughMediaFormat = mediaFormat;
            mediaFormat.setString("mime", format.sampleMimeType);
            return;
        }
        this.passthroughMediaFormat = null;
    }

    protected int getCodecMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format, Format[] arrformat) {
        return this.getCodecMaxInputSize(mediaCodecInfo, format);
    }

    protected MediaCodecInfo getDecoderInfo(MediaCodecSelector mediaCodecSelector, Format format, boolean bl) throws MediaCodecUtil.DecoderQueryException {
        MediaCodecInfo mediaCodecInfo;
        if (this.allowPassthrough(format.sampleMimeType) && (mediaCodecInfo = mediaCodecSelector.getPassthroughDecoderInfo()) != null) {
            return mediaCodecInfo;
        }
        return super.getDecoderInfo(mediaCodecSelector, format, bl);
    }

    public MediaClock getMediaClock() {
        return this;
    }

    protected MediaFormat getMediaFormat(Format format, String string, int n2) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", string);
        mediaFormat.setInteger("channel-count", format.channelCount);
        mediaFormat.setInteger("sample-rate", format.sampleRate);
        MediaFormatUtil.setCsdBuffers(mediaFormat, (List<byte[]>)format.initializationData);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", n2);
        if (Util.SDK_INT >= 23) {
            mediaFormat.setInteger("priority", 0);
        }
        return mediaFormat;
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
        return super.isEnded() && this.audioSink.isEnded();
    }

    public boolean isReady() {
        return this.audioSink.hasPendingData() || super.isReady();
        {
        }
    }

    protected void onAudioSessionId(int n2) {
    }

    protected void onAudioTrackPositionDiscontinuity() {
    }

    protected void onAudioTrackUnderrun(int n2, long l2, long l3) {
    }

    protected void onCodecInitialized(String string, long l2, long l3) {
        this.eventDispatcher.decoderInitialized(string, l2, l3);
    }

    protected void onDisabled() {
        try {
            this.audioSink.release();
        }
        catch (Throwable throwable) {
            try {
                super.onDisabled();
                throw throwable;
            }
            finally {
                this.decoderCounters.ensureUpdated();
                this.eventDispatcher.disabled(this.decoderCounters);
            }
        }
        try {
            super.onDisabled();
            return;
        }
        finally {
            this.decoderCounters.ensureUpdated();
            this.eventDispatcher.disabled(this.decoderCounters);
        }
    }

    protected void onEnabled(boolean bl) throws ExoPlaybackException {
        super.onEnabled(bl);
        this.eventDispatcher.enabled(this.decoderCounters);
        int n2 = this.getConfiguration().tunnelingAudioSessionId;
        if (n2 != 0) {
            this.audioSink.enableTunnelingV21(n2);
            return;
        }
        this.audioSink.disableTunneling();
    }

    protected void onInputFormatChanged(Format format) throws ExoPlaybackException {
        super.onInputFormatChanged(format);
        this.eventDispatcher.inputFormatChanged(format);
        int n2 = "audio/raw".equals((Object)format.sampleMimeType) ? format.pcmEncoding : 2;
        this.pcmEncoding = n2;
        this.channelCount = format.channelCount;
        this.encoderDelay = format.encoderDelay;
        this.encoderPadding = format.encoderPadding;
    }

    protected void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
        int n2;
        int n3;
        int[] arrn;
        MediaFormat mediaFormat2 = this.passthroughMediaFormat;
        if (mediaFormat2 != null) {
            n3 = MimeTypes.getEncoding(mediaFormat2.getString("mime"));
            mediaFormat = this.passthroughMediaFormat;
        } else {
            n3 = this.pcmEncoding;
        }
        int n4 = n3;
        int n5 = mediaFormat.getInteger("channel-count");
        int n6 = mediaFormat.getInteger("sample-rate");
        if (this.codecNeedsDiscardChannelsWorkaround && n5 == 6 && (n2 = this.channelCount) < 6) {
            arrn = new int[n2];
            int n7 = 0;
            while (n7 < this.channelCount) {
                arrn[n7] = n7++;
            }
        } else {
            arrn = null;
        }
        int[] arrn2 = arrn;
        try {
            this.audioSink.configure(n4, n5, n6, 0, arrn2, this.encoderDelay, this.encoderPadding);
            return;
        }
        catch (AudioSink.ConfigurationException configurationException) {
            ExoPlaybackException exoPlaybackException;
            exoPlaybackException = ExoPlaybackException.createForRenderer((Exception)configurationException, (int)this.getIndex());
            throw exoPlaybackException;
        }
    }

    protected void onPositionReset(long l2, boolean bl) throws ExoPlaybackException {
        super.onPositionReset(l2, bl);
        this.audioSink.reset();
        this.currentPositionUs = l2;
        this.allowFirstBufferPositionDiscontinuity = true;
        this.allowPositionDiscontinuity = true;
    }

    protected void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        if (this.allowFirstBufferPositionDiscontinuity && !decoderInputBuffer.isDecodeOnly()) {
            if (Math.abs((long)(decoderInputBuffer.timeUs - this.currentPositionUs)) > 500000L) {
                this.currentPositionUs = decoderInputBuffer.timeUs;
            }
            this.allowFirstBufferPositionDiscontinuity = false;
        }
    }

    protected void onStarted() {
        super.onStarted();
        this.audioSink.play();
    }

    protected void onStopped() {
        this.updateCurrentPosition();
        this.audioSink.pause();
        super.onStopped();
    }

    protected boolean processOutputBuffer(long l2, long l3, MediaCodec mediaCodec, ByteBuffer byteBuffer, int n2, int n3, long l4, boolean bl) throws ExoPlaybackException {
        void var12_13;
        if (this.passthroughEnabled && (n3 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(n2, false);
            return true;
        }
        if (bl) {
            mediaCodec.releaseOutputBuffer(n2, false);
            DecoderCounters decoderCounters = this.decoderCounters;
            decoderCounters.skippedOutputBufferCount = 1 + decoderCounters.skippedOutputBufferCount;
            this.audioSink.handleDiscontinuity();
            return true;
        }
        try {
            if (this.audioSink.handleBuffer(byteBuffer, l4)) {
                mediaCodec.releaseOutputBuffer(n2, false);
                DecoderCounters decoderCounters = this.decoderCounters;
                decoderCounters.renderedOutputBufferCount = 1 + decoderCounters.renderedOutputBufferCount;
                return true;
            }
            return false;
        }
        catch (AudioSink.WriteException writeException) {
        }
        catch (AudioSink.InitializationException initializationException) {
            // empty catch block
        }
        throw ExoPlaybackException.createForRenderer((Exception)var12_13, (int)this.getIndex());
    }

    protected void renderToEndOfStream() throws ExoPlaybackException {
        try {
            this.audioSink.playToEndOfStream();
            return;
        }
        catch (AudioSink.WriteException writeException) {
            throw ExoPlaybackException.createForRenderer((Exception)writeException, (int)this.getIndex());
        }
    }

    public PlaybackParameters setPlaybackParameters(PlaybackParameters playbackParameters) {
        return this.audioSink.setPlaybackParameters(playbackParameters);
    }

    protected int supportsFormat(MediaCodecSelector mediaCodecSelector, DrmSessionManager<FrameworkMediaCrypto> drmSessionManager, Format format) throws MediaCodecUtil.DecoderQueryException {
        int n2;
        int n3;
        boolean bl;
        block15 : {
            block13 : {
                MediaCodecInfo mediaCodecInfo;
                block14 : {
                    boolean bl2;
                    String string = format.sampleMimeType;
                    if (!MimeTypes.isAudio(string)) {
                        return 0;
                    }
                    n2 = Util.SDK_INT >= 21 ? 32 : 0;
                    boolean bl3 = MediaCodecAudioRenderer.supportsFormatDrm(drmSessionManager, (DrmInitData)format.drmInitData);
                    n3 = 4;
                    if (bl3 && this.allowPassthrough(string) && mediaCodecSelector.getPassthroughDecoderInfo() != null) {
                        return n3 | (n2 | 8);
                    }
                    boolean bl4 = "audio/raw".equals((Object)string);
                    int n4 = 1;
                    if (bl4 && !this.audioSink.isEncodingSupported(format.pcmEncoding) || !this.audioSink.isEncodingSupported(2)) {
                        return n4;
                    }
                    DrmInitData drmInitData = format.drmInitData;
                    if (drmInitData != null) {
                        bl2 = false;
                        for (int i2 = 0; i2 < drmInitData.schemeDataCount; ++i2) {
                            bl2 |= drmInitData.get((int)i2).requiresSecureDecryption;
                        }
                    } else {
                        bl2 = false;
                    }
                    if ((mediaCodecInfo = mediaCodecSelector.getDecoderInfo(string, bl2)) == null) {
                        if (bl2 && mediaCodecSelector.getDecoderInfo(string, false) != null) {
                            n4 = 2;
                        }
                        return n4;
                    }
                    if (!bl3) {
                        return 2;
                    }
                    if (Util.SDK_INT < 21) break block13;
                    if (format.sampleRate == -1) break block14;
                    boolean bl5 = mediaCodecInfo.isAudioSampleRateSupportedV21(format.sampleRate);
                    bl = false;
                    if (!bl5) break block15;
                }
                if (format.channelCount == -1) break block13;
                boolean bl6 = mediaCodecInfo.isAudioChannelCountSupportedV21(format.channelCount);
                bl = false;
                if (!bl6) break block15;
            }
            bl = true;
        }
        if (!bl) {
            n3 = 3;
        }
        return n3 | (n2 | 8);
    }

    private final class AudioSinkListener
    implements AudioSink.Listener {
        private AudioSinkListener() {
        }

        @Override
        public final void onAudioSessionId(int n2) {
            MediaCodecAudioRenderer.this.eventDispatcher.audioSessionId(n2);
            MediaCodecAudioRenderer.this.onAudioSessionId(n2);
        }

        @Override
        public final void onPositionDiscontinuity() {
            MediaCodecAudioRenderer.this.onAudioTrackPositionDiscontinuity();
            MediaCodecAudioRenderer.this.allowPositionDiscontinuity = true;
        }

        @Override
        public final void onUnderrun(int n2, long l2, long l3) {
            MediaCodecAudioRenderer.this.eventDispatcher.audioTrackUnderrun(n2, l2, l3);
            MediaCodecAudioRenderer.this.onAudioTrackUnderrun(n2, l2, l3);
        }
    }

}

