/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Looper
 *  android.os.Message
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.FormatHolder
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mbridge.msdk.playercommon.exoplayer2.BaseRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.FormatHolder;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoderFactory;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.Arrays;

public final class MetadataRenderer
extends BaseRenderer
implements Handler.Callback {
    private static final int MAX_PENDING_METADATA_COUNT = 5;
    private static final int MSG_INVOKE_RENDERER;
    private final MetadataInputBuffer buffer;
    private MetadataDecoder decoder;
    private final MetadataDecoderFactory decoderFactory;
    private final FormatHolder formatHolder;
    private boolean inputStreamEnded;
    private final MetadataOutput output;
    private final Handler outputHandler;
    private final Metadata[] pendingMetadata;
    private int pendingMetadataCount;
    private int pendingMetadataIndex;
    private final long[] pendingMetadataTimestamps;

    public MetadataRenderer(MetadataOutput metadataOutput, Looper looper) {
        this(metadataOutput, looper, MetadataDecoderFactory.DEFAULT);
    }

    public MetadataRenderer(MetadataOutput metadataOutput, Looper looper, MetadataDecoderFactory metadataDecoderFactory) {
        super(4);
        this.output = (MetadataOutput)Assertions.checkNotNull((Object)metadataOutput);
        Handler handler = looper == null ? null : new Handler(looper, (Handler.Callback)this);
        this.outputHandler = handler;
        this.decoderFactory = (MetadataDecoderFactory)Assertions.checkNotNull((Object)metadataDecoderFactory);
        this.formatHolder = new FormatHolder();
        this.buffer = new MetadataInputBuffer();
        this.pendingMetadata = new Metadata[5];
        this.pendingMetadataTimestamps = new long[5];
    }

    private void flushPendingMetadata() {
        Arrays.fill((Object[])this.pendingMetadata, null);
        this.pendingMetadataIndex = 0;
        this.pendingMetadataCount = 0;
    }

    private void invokeRenderer(Metadata metadata) {
        Handler handler = this.outputHandler;
        if (handler != null) {
            handler.obtainMessage(0, (Object)metadata).sendToTarget();
            return;
        }
        this.invokeRendererInternal(metadata);
    }

    private void invokeRendererInternal(Metadata metadata) {
        this.output.onMetadata(metadata);
    }

    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            this.invokeRendererInternal((Metadata)message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    public final boolean isEnded() {
        return this.inputStreamEnded;
    }

    public final boolean isReady() {
        return true;
    }

    @Override
    protected final void onDisabled() {
        this.flushPendingMetadata();
        this.decoder = null;
    }

    @Override
    protected final void onPositionReset(long l2, boolean bl) {
        this.flushPendingMetadata();
        this.inputStreamEnded = false;
    }

    @Override
    protected final void onStreamChanged(Format[] arrformat, long l2) throws ExoPlaybackException {
        this.decoder = this.decoderFactory.createDecoder(arrformat[0]);
    }

    public final void render(long l2, long l3) throws ExoPlaybackException {
        long[] arrl;
        int n2;
        if (!this.inputStreamEnded && this.pendingMetadataCount < 5) {
            this.buffer.clear();
            if (this.readSource(this.formatHolder, this.buffer, false) == -4) {
                if (this.buffer.isEndOfStream()) {
                    this.inputStreamEnded = true;
                } else if (!this.buffer.isDecodeOnly()) {
                    this.buffer.subsampleOffsetUs = this.formatHolder.format.subsampleOffsetUs;
                    this.buffer.flip();
                    try {
                        int n3 = (this.pendingMetadataIndex + this.pendingMetadataCount) % 5;
                        this.pendingMetadata[n3] = this.decoder.decode(this.buffer);
                        this.pendingMetadataTimestamps[n3] = this.buffer.timeUs;
                        this.pendingMetadataCount = 1 + this.pendingMetadataCount;
                    }
                    catch (MetadataDecoderException metadataDecoderException) {
                        throw ExoPlaybackException.createForRenderer(metadataDecoderException, this.getIndex());
                    }
                }
            }
        }
        if (this.pendingMetadataCount > 0 && (arrl = this.pendingMetadataTimestamps)[n2 = this.pendingMetadataIndex] <= l2) {
            this.invokeRenderer(this.pendingMetadata[n2]);
            Metadata[] arrmetadata = this.pendingMetadata;
            int n4 = this.pendingMetadataIndex;
            arrmetadata[n4] = null;
            this.pendingMetadataIndex = (n4 + 1) % 5;
            --this.pendingMetadataCount;
        }
    }

    @Override
    public final int supportsFormat(Format format) {
        if (this.decoderFactory.supportsFormat(format)) {
            if (MetadataRenderer.supportsFormatDrm(null, format.drmInitData)) {
                return 4;
            }
            return 2;
        }
        return 0;
    }

    public static interface Output
    extends MetadataOutput {
    }

}

