/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.view.Surface
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.video;

import android.os.Handler;
import android.view.Surface;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderCounters;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

public interface VideoRendererEventListener {
    public void onDroppedFrames(int var1, long var2);

    public void onRenderedFirstFrame(Surface var1);

    public void onVideoDecoderInitialized(String var1, long var2, long var4);

    public void onVideoDisabled(DecoderCounters var1);

    public void onVideoEnabled(DecoderCounters var1);

    public void onVideoInputFormatChanged(Format var1);

    public void onVideoSizeChanged(int var1, int var2, int var3, float var4);

    public static final class EventDispatcher {
        private final Handler handler;
        private final VideoRendererEventListener listener;

        public EventDispatcher(Handler handler, VideoRendererEventListener videoRendererEventListener) {
            Handler handler2 = videoRendererEventListener != null ? (Handler)Assertions.checkNotNull((Object)handler) : null;
            this.handler = handler2;
            this.listener = videoRendererEventListener;
        }

        public final void decoderInitialized(final String string, final long l2, final long l3) {
            if (this.listener != null) {
                Handler handler = this.handler;
                Runnable runnable = new Runnable(){

                    public void run() {
                        EventDispatcher.this.listener.onVideoDecoderInitialized(string, l2, l3);
                    }
                };
                handler.post(runnable);
            }
        }

        public final void disabled(final DecoderCounters decoderCounters) {
            if (this.listener != null) {
                this.handler.post(new Runnable(){

                    public void run() {
                        decoderCounters.ensureUpdated();
                        EventDispatcher.this.listener.onVideoDisabled(decoderCounters);
                    }
                });
            }
        }

        public final void droppedFrames(final int n2, final long l2) {
            if (this.listener != null) {
                this.handler.post(new Runnable(){

                    public void run() {
                        EventDispatcher.this.listener.onDroppedFrames(n2, l2);
                    }
                });
            }
        }

        public final void enabled(final DecoderCounters decoderCounters) {
            if (this.listener != null) {
                this.handler.post(new Runnable(){

                    public void run() {
                        EventDispatcher.this.listener.onVideoEnabled(decoderCounters);
                    }
                });
            }
        }

        public final void inputFormatChanged(final Format format) {
            if (this.listener != null) {
                this.handler.post(new Runnable(){

                    public void run() {
                        EventDispatcher.this.listener.onVideoInputFormatChanged(format);
                    }
                });
            }
        }

        public final void renderedFirstFrame(final Surface surface) {
            if (this.listener != null) {
                this.handler.post(new Runnable(){

                    public void run() {
                        EventDispatcher.this.listener.onRenderedFirstFrame(surface);
                    }
                });
            }
        }

        public final void videoSizeChanged(final int n2, final int n3, final int n4, final float f2) {
            if (this.listener != null) {
                Handler handler = this.handler;
                Runnable runnable = new Runnable(){

                    public void run() {
                        EventDispatcher.this.listener.onVideoSizeChanged(n2, n3, n4, f2);
                    }
                };
                handler.post(runnable);
            }
        }

    }

}

