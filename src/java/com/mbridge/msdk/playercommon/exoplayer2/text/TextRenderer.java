/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Looper
 *  android.os.Message
 *  com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.FormatHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder
 *  com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderFactory
 *  com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleOutputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.FormatHolder;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderFactory;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleOutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.text.TextOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.List;

public final class TextRenderer
extends BaseRenderer
implements Handler.Callback {
    private static final int MSG_UPDATE_OUTPUT = 0;
    private static final int REPLACEMENT_STATE_NONE = 0;
    private static final int REPLACEMENT_STATE_SIGNAL_END_OF_STREAM = 1;
    private static final int REPLACEMENT_STATE_WAIT_END_OF_STREAM = 2;
    private SubtitleDecoder decoder;
    private final SubtitleDecoderFactory decoderFactory;
    private int decoderReplacementState;
    private final FormatHolder formatHolder;
    private boolean inputStreamEnded;
    private SubtitleInputBuffer nextInputBuffer;
    private SubtitleOutputBuffer nextSubtitle;
    private int nextSubtitleEventIndex;
    private final TextOutput output;
    private final Handler outputHandler;
    private boolean outputStreamEnded;
    private Format streamFormat;
    private SubtitleOutputBuffer subtitle;

    public TextRenderer(TextOutput textOutput, Looper looper) {
        this(textOutput, looper, SubtitleDecoderFactory.DEFAULT);
    }

    public TextRenderer(TextOutput textOutput, Looper looper, SubtitleDecoderFactory subtitleDecoderFactory) {
        super(3);
        this.output = (TextOutput)Assertions.checkNotNull((Object)textOutput);
        Handler handler = looper == null ? null : new Handler(looper, (Handler.Callback)this);
        this.outputHandler = handler;
        this.decoderFactory = subtitleDecoderFactory;
        this.formatHolder = new FormatHolder();
    }

    private void clearOutput() {
        this.updateOutput((List<Cue>)Collections.emptyList());
    }

    private long getNextEventTime() {
        int n = this.nextSubtitleEventIndex;
        if (n != -1 && n < this.subtitle.getEventTimeCount()) {
            return this.subtitle.getEventTime(this.nextSubtitleEventIndex);
        }
        return Long.MAX_VALUE;
    }

    private void invokeUpdateOutputInternal(List<Cue> list) {
        this.output.onCues(list);
    }

    private void releaseBuffers() {
        SubtitleOutputBuffer subtitleOutputBuffer;
        this.nextInputBuffer = null;
        this.nextSubtitleEventIndex = -1;
        SubtitleOutputBuffer subtitleOutputBuffer2 = this.subtitle;
        if (subtitleOutputBuffer2 != null) {
            subtitleOutputBuffer2.release();
            this.subtitle = null;
        }
        if ((subtitleOutputBuffer = this.nextSubtitle) != null) {
            subtitleOutputBuffer.release();
            this.nextSubtitle = null;
        }
    }

    private void releaseDecoder() {
        this.releaseBuffers();
        this.decoder.release();
        this.decoder = null;
        this.decoderReplacementState = 0;
    }

    private void replaceDecoder() {
        this.releaseDecoder();
        this.decoder = this.decoderFactory.createDecoder(this.streamFormat);
    }

    private void updateOutput(List<Cue> list) {
        Handler handler = this.outputHandler;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
            return;
        }
        this.invokeUpdateOutputInternal(list);
    }

    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            this.invokeUpdateOutputInternal((List<Cue>)((List)message.obj));
            return true;
        }
        throw new IllegalStateException();
    }

    public final boolean isEnded() {
        return this.outputStreamEnded;
    }

    public final boolean isReady() {
        return true;
    }

    protected final void onDisabled() {
        this.streamFormat = null;
        this.clearOutput();
        this.releaseDecoder();
    }

    protected final void onPositionReset(long l, boolean bl) {
        this.clearOutput();
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
        if (this.decoderReplacementState != 0) {
            this.replaceDecoder();
            return;
        }
        this.releaseBuffers();
        this.decoder.flush();
    }

    protected final void onStreamChanged(Format[] arrformat, long l) throws ExoPlaybackException {
        Format format;
        this.streamFormat = format = arrformat[0];
        if (this.decoder != null) {
            this.decoderReplacementState = 1;
            return;
        }
        this.decoder = this.decoderFactory.createDecoder(format);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void render(long l, long l2) throws ExoPlaybackException {
        SubtitleOutputBuffer subtitleOutputBuffer;
        boolean bl;
        if (this.outputStreamEnded) {
            return;
        }
        if (this.nextSubtitle == null) {
            this.decoder.setPositionUs(l);
            try {
                this.nextSubtitle = (SubtitleOutputBuffer)this.decoder.dequeueOutputBuffer();
            }
            catch (SubtitleDecoderException subtitleDecoderException) {
                throw ExoPlaybackException.createForRenderer((Exception)subtitleDecoderException, (int)this.getIndex());
            }
        }
        if (this.getState() != 2) {
            return;
        }
        if (this.subtitle != null) {
            long l3 = this.getNextEventTime();
            bl = false;
            while (l3 <= l) {
                this.nextSubtitleEventIndex = 1 + this.nextSubtitleEventIndex;
                l3 = this.getNextEventTime();
                bl = true;
            }
        } else {
            bl = false;
        }
        if ((subtitleOutputBuffer = this.nextSubtitle) != null) {
            if (subtitleOutputBuffer.isEndOfStream()) {
                if (!bl && this.getNextEventTime() == Long.MAX_VALUE) {
                    if (this.decoderReplacementState == 2) {
                        this.replaceDecoder();
                    } else {
                        this.releaseBuffers();
                        this.outputStreamEnded = true;
                    }
                }
            } else if (this.nextSubtitle.timeUs <= l) {
                SubtitleOutputBuffer subtitleOutputBuffer2;
                SubtitleOutputBuffer subtitleOutputBuffer3 = this.subtitle;
                if (subtitleOutputBuffer3 != null) {
                    subtitleOutputBuffer3.release();
                }
                this.subtitle = subtitleOutputBuffer2 = this.nextSubtitle;
                this.nextSubtitle = null;
                this.nextSubtitleEventIndex = subtitleOutputBuffer2.getNextEventTimeIndex(l);
                bl = true;
            }
        }
        if (bl) {
            this.updateOutput((List<Cue>)this.subtitle.getCues(l));
        }
        if (this.decoderReplacementState == 2) {
            return;
        }
        try {
            while (!this.inputStreamEnded) {
                if (this.nextInputBuffer == null) {
                    SubtitleInputBuffer subtitleInputBuffer;
                    this.nextInputBuffer = subtitleInputBuffer = (SubtitleInputBuffer)this.decoder.dequeueInputBuffer();
                    if (subtitleInputBuffer == null) {
                        return;
                    }
                }
                if (this.decoderReplacementState == 1) {
                    this.nextInputBuffer.setFlags(4);
                    this.decoder.queueInputBuffer((Object)this.nextInputBuffer);
                    this.nextInputBuffer = null;
                    this.decoderReplacementState = 2;
                    return;
                }
                int n = this.readSource(this.formatHolder, (DecoderInputBuffer)this.nextInputBuffer, false);
                if (n == -4) {
                    if (this.nextInputBuffer.isEndOfStream()) {
                        this.inputStreamEnded = true;
                    } else {
                        this.nextInputBuffer.subsampleOffsetUs = this.formatHolder.format.subsampleOffsetUs;
                        this.nextInputBuffer.flip();
                    }
                    this.decoder.queueInputBuffer((Object)this.nextInputBuffer);
                    this.nextInputBuffer = null;
                    continue;
                }
                if (n == -3) return;
                {
                }
            }
            return;
        }
        catch (SubtitleDecoderException subtitleDecoderException) {
            ExoPlaybackException exoPlaybackException = ExoPlaybackException.createForRenderer((Exception)subtitleDecoderException, (int)this.getIndex());
            throw exoPlaybackException;
        }
    }

    public final int supportsFormat(Format format) {
        if (this.decoderFactory.supportsFormat(format)) {
            if (TextRenderer.supportsFormatDrm(null, (DrmInitData)format.drmInitData)) {
                return 4;
            }
            return 2;
        }
        return MimeTypes.isText(format.sampleMimeType);
    }

    public static interface Output
    extends TextOutput {
    }

    private static @interface ReplacementState {
    }

}

