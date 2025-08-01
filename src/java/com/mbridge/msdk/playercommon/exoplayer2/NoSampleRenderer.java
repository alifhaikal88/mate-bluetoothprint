/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.Renderer
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration
 *  com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock
 *  java.io.IOException
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.Renderer;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.source.SampleStream;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock;
import java.io.IOException;

public abstract class NoSampleRenderer
implements Renderer,
RendererCapabilities {
    private RendererConfiguration configuration;
    private int index;
    private int state;
    private SampleStream stream;
    private boolean streamIsFinal;

    public final void disable() {
        int n2 = this.state;
        int n3 = 1;
        if (n2 != n3) {
            n3 = 0;
        }
        Assertions.checkState((boolean)n3);
        this.state = 0;
        this.stream = null;
        this.streamIsFinal = false;
        this.onDisabled();
    }

    public final void enable(RendererConfiguration rendererConfiguration, Format[] arrformat, SampleStream sampleStream, long l2, boolean bl, long l3) throws ExoPlaybackException {
        boolean bl2 = this.state == 0;
        Assertions.checkState((boolean)bl2);
        this.configuration = rendererConfiguration;
        this.state = 1;
        this.onEnabled(bl);
        this.replaceStream(arrformat, sampleStream, l3);
        this.onPositionReset(l2, bl);
    }

    public final RendererCapabilities getCapabilities() {
        return this;
    }

    protected final RendererConfiguration getConfiguration() {
        return this.configuration;
    }

    protected final int getIndex() {
        return this.index;
    }

    public MediaClock getMediaClock() {
        return null;
    }

    public final int getState() {
        return this.state;
    }

    public final SampleStream getStream() {
        return this.stream;
    }

    public final int getTrackType() {
        return 5;
    }

    public void handleMessage(int n2, Object object) throws ExoPlaybackException {
    }

    public final boolean hasReadStreamToEnd() {
        return true;
    }

    public final boolean isCurrentStreamFinal() {
        return this.streamIsFinal;
    }

    public boolean isEnded() {
        return true;
    }

    public boolean isReady() {
        return true;
    }

    public final void maybeThrowStreamError() throws IOException {
    }

    protected void onDisabled() {
    }

    protected void onEnabled(boolean bl) throws ExoPlaybackException {
    }

    protected void onPositionReset(long l2, boolean bl) throws ExoPlaybackException {
    }

    protected void onRendererOffsetChanged(long l2) throws ExoPlaybackException {
    }

    protected void onStarted() throws ExoPlaybackException {
    }

    protected void onStopped() throws ExoPlaybackException {
    }

    public final void replaceStream(Format[] arrformat, SampleStream sampleStream, long l2) throws ExoPlaybackException {
        Assertions.checkState((boolean)(true ^ this.streamIsFinal));
        this.stream = sampleStream;
        this.onRendererOffsetChanged(l2);
    }

    public final void resetPosition(long l2) throws ExoPlaybackException {
        this.streamIsFinal = false;
        this.onPositionReset(l2, false);
    }

    public final void setCurrentStreamFinal() {
        this.streamIsFinal = true;
    }

    public final void setIndex(int n2) {
        this.index = n2;
    }

    public final void start() throws ExoPlaybackException {
        int n2 = this.state;
        int n3 = 1;
        if (n2 != n3) {
            n3 = 0;
        }
        Assertions.checkState((boolean)n3);
        this.state = 2;
        this.onStarted();
    }

    public final void stop() throws ExoPlaybackException {
        boolean bl = this.state == 2;
        Assertions.checkState((boolean)bl);
        this.state = 1;
        this.onStopped();
    }

    public int supportsFormat(Format format) throws ExoPlaybackException {
        return 0;
    }

    public int supportsMixedMimeTypeAdaptation() throws ExoPlaybackException {
        return 0;
    }
}

