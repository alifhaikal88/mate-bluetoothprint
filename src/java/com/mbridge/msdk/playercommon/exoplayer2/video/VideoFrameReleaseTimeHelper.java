/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.hardware.display.DisplayManager
 *  android.hardware.display.DisplayManager$DisplayListener
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  android.view.Choreographer
 *  android.view.Choreographer$FrameCallback
 *  android.view.Display
 *  android.view.WindowManager
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class VideoFrameReleaseTimeHelper {
    private static final long CHOREOGRAPHER_SAMPLE_DELAY_MILLIS = 500L;
    private static final long MAX_ALLOWED_DRIFT_NS = 20000000L;
    private static final int MIN_FRAMES_FOR_ADJUSTMENT = 6;
    private static final long VSYNC_OFFSET_PERCENTAGE = 80L;
    private long adjustedLastFrameTimeNs;
    private final DefaultDisplayListener displayListener;
    private long frameCount;
    private boolean haveSync;
    private long lastFramePresentationTimeUs;
    private long pendingAdjustedFrameTimeNs;
    private long syncFramePresentationTimeNs;
    private long syncUnadjustedReleaseTimeNs;
    private long vsyncDurationNs;
    private long vsyncOffsetNs;
    private final VSyncSampler vsyncSampler;
    private final WindowManager windowManager;

    public VideoFrameReleaseTimeHelper() {
        this(null);
    }

    public VideoFrameReleaseTimeHelper(Context context) {
        if (context != null) {
            context = context.getApplicationContext();
            this.windowManager = (WindowManager)context.getSystemService("window");
        } else {
            this.windowManager = null;
        }
        if (this.windowManager != null) {
            int n2 = Util.SDK_INT;
            DefaultDisplayListener defaultDisplayListener = null;
            if (n2 >= 17) {
                defaultDisplayListener = this.maybeBuildDefaultDisplayListenerV17(context);
            }
            this.displayListener = defaultDisplayListener;
            this.vsyncSampler = VSyncSampler.getInstance();
        } else {
            this.displayListener = null;
            this.vsyncSampler = null;
        }
        this.vsyncDurationNs = -9223372036854775807L;
        this.vsyncOffsetNs = -9223372036854775807L;
    }

    private static long closestVsync(long l2, long l3, long l4) {
        long l5;
        long l6 = l3 + l4 * ((l2 - l3) / l4);
        if (l2 <= l6) {
            l5 = l6 - l4;
        } else {
            long l7 = l4 + l6;
            long l8 = l6;
            l6 = l7;
            l5 = l8;
        }
        if (l6 - l2 < l2 - l5) {
            return l6;
        }
        return l5;
    }

    private boolean isDriftTooLarge(long l2, long l3) {
        long l4 = l2 - this.syncFramePresentationTimeNs;
        return Math.abs((long)(l3 - this.syncUnadjustedReleaseTimeNs - l4)) > 20000000L;
    }

    private DefaultDisplayListener maybeBuildDefaultDisplayListenerV17(Context context) {
        DisplayManager displayManager = (DisplayManager)context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        return new DefaultDisplayListener(displayManager);
    }

    private void updateDefaultDisplayRefreshRateParams() {
        Display display = this.windowManager.getDefaultDisplay();
        if (display != null) {
            long l2;
            double d2 = display.getRefreshRate();
            Double.isNaN((double)d2);
            this.vsyncDurationNs = l2 = (long)(1.0E9 / d2);
            this.vsyncOffsetNs = l2 * 80L / 100L;
        }
    }

    public final long adjustReleaseTime(long l2, long l3) {
        long l4;
        long l5;
        long l6;
        block9 : {
            block6 : {
                block7 : {
                    block8 : {
                        long l7;
                        l5 = 1000L * l2;
                        if (!this.haveSync) break block6;
                        if (l2 != this.lastFramePresentationTimeUs) {
                            this.frameCount = 1L + this.frameCount;
                            this.adjustedLastFrameTimeNs = this.pendingAdjustedFrameTimeNs;
                        }
                        if ((l7 = this.frameCount) < 6L) break block7;
                        l4 = (l5 - this.syncFramePresentationTimeNs) / l7 + this.adjustedLastFrameTimeNs;
                        if (!this.isDriftTooLarge(l4, l3)) break block8;
                        this.haveSync = false;
                        break block6;
                    }
                    l6 = l4 + this.syncUnadjustedReleaseTimeNs - this.syncFramePresentationTimeNs;
                    break block9;
                }
                if (this.isDriftTooLarge(l5, l3)) {
                    this.haveSync = false;
                }
            }
            l6 = l3;
            l4 = l5;
        }
        if (!this.haveSync) {
            this.syncFramePresentationTimeNs = l5;
            this.syncUnadjustedReleaseTimeNs = l3;
            this.frameCount = 0L;
            this.haveSync = true;
        }
        this.lastFramePresentationTimeUs = l2;
        this.pendingAdjustedFrameTimeNs = l4;
        VSyncSampler vSyncSampler = this.vsyncSampler;
        if (vSyncSampler != null) {
            if (this.vsyncDurationNs == -9223372036854775807L) {
                return l6;
            }
            long l8 = vSyncSampler.sampledVsyncTimeNs;
            if (l8 == -9223372036854775807L) {
                return l6;
            }
            return VideoFrameReleaseTimeHelper.closestVsync(l6, l8, this.vsyncDurationNs) - this.vsyncOffsetNs;
        }
        return l6;
    }

    public final void disable() {
        if (this.windowManager != null) {
            DefaultDisplayListener defaultDisplayListener = this.displayListener;
            if (defaultDisplayListener != null) {
                defaultDisplayListener.unregister();
            }
            this.vsyncSampler.removeObserver();
        }
    }

    public final void enable() {
        this.haveSync = false;
        if (this.windowManager != null) {
            this.vsyncSampler.addObserver();
            DefaultDisplayListener defaultDisplayListener = this.displayListener;
            if (defaultDisplayListener != null) {
                defaultDisplayListener.register();
            }
            this.updateDefaultDisplayRefreshRateParams();
        }
    }

    private final class DefaultDisplayListener
    implements DisplayManager.DisplayListener {
        private final DisplayManager displayManager;

        public DefaultDisplayListener(DisplayManager displayManager) {
            this.displayManager = displayManager;
        }

        public final void onDisplayAdded(int n2) {
        }

        public final void onDisplayChanged(int n2) {
            if (n2 == 0) {
                VideoFrameReleaseTimeHelper.this.updateDefaultDisplayRefreshRateParams();
            }
        }

        public final void onDisplayRemoved(int n2) {
        }

        public final void register() {
            this.displayManager.registerDisplayListener((DisplayManager.DisplayListener)this, null);
        }

        public final void unregister() {
            this.displayManager.unregisterDisplayListener((DisplayManager.DisplayListener)this);
        }
    }

    private static final class VSyncSampler
    implements Handler.Callback,
    Choreographer.FrameCallback {
        private static final int CREATE_CHOREOGRAPHER = 0;
        private static final VSyncSampler INSTANCE = new VSyncSampler();
        private static final int MSG_ADD_OBSERVER = 1;
        private static final int MSG_REMOVE_OBSERVER = 2;
        private Choreographer choreographer;
        private final HandlerThread choreographerOwnerThread;
        private final Handler handler;
        private int observerCount;
        public volatile long sampledVsyncTimeNs = -9223372036854775807L;

        private VSyncSampler() {
            HandlerThread handlerThread;
            Handler handler;
            this.choreographerOwnerThread = handlerThread = new HandlerThread("ChoreographerOwner:Handler");
            handlerThread.start();
            this.handler = handler = new Handler(handlerThread.getLooper(), (Handler.Callback)this);
            handler.sendEmptyMessage(0);
        }

        private void addObserverInternal() {
            int n2;
            this.observerCount = n2 = 1 + this.observerCount;
            if (n2 == 1) {
                this.choreographer.postFrameCallback((Choreographer.FrameCallback)this);
            }
        }

        private void createChoreographerInstanceInternal() {
            this.choreographer = Choreographer.getInstance();
        }

        public static VSyncSampler getInstance() {
            return INSTANCE;
        }

        private void removeObserverInternal() {
            int n2;
            this.observerCount = n2 = -1 + this.observerCount;
            if (n2 == 0) {
                this.choreographer.removeFrameCallback((Choreographer.FrameCallback)this);
                this.sampledVsyncTimeNs = -9223372036854775807L;
            }
        }

        public final void addObserver() {
            this.handler.sendEmptyMessage(1);
        }

        public final void doFrame(long l2) {
            this.sampledVsyncTimeNs = l2;
            this.choreographer.postFrameCallbackDelayed((Choreographer.FrameCallback)this, 500L);
        }

        public final boolean handleMessage(Message message) {
            int n2 = message.what;
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        return false;
                    }
                    this.removeObserverInternal();
                    return true;
                }
                this.addObserverInternal();
                return true;
            }
            this.createChoreographerInstanceInternal();
            return true;
        }

        public final void removeObserver() {
            this.handler.sendEmptyMessage(2);
        }
    }

}

