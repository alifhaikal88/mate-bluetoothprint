/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper;

final class SystemHandlerWrapper
implements HandlerWrapper {
    private final Handler handler;

    public SystemHandlerWrapper(Handler handler) {
        this.handler = handler;
    }

    public final Looper getLooper() {
        return this.handler.getLooper();
    }

    public final Message obtainMessage(int n2) {
        return this.handler.obtainMessage(n2);
    }

    public final Message obtainMessage(int n2, int n3, int n4) {
        return this.handler.obtainMessage(n2, n3, n4);
    }

    public final Message obtainMessage(int n2, int n3, int n4, Object object) {
        return this.handler.obtainMessage(n2, n3, n4, object);
    }

    public final Message obtainMessage(int n2, Object object) {
        return this.handler.obtainMessage(n2, object);
    }

    public final boolean post(Runnable runnable) {
        return this.handler.post(runnable);
    }

    public final boolean postDelayed(Runnable runnable, long l2) {
        return this.handler.postDelayed(runnable, l2);
    }

    public final void removeCallbacksAndMessages(Object object) {
        this.handler.removeCallbacksAndMessages(object);
    }

    public final void removeMessages(int n2) {
        this.handler.removeMessages(n2);
    }

    public final boolean sendEmptyMessage(int n2) {
        return this.handler.sendEmptyMessage(n2);
    }

    public final boolean sendEmptyMessageAtTime(int n2, long l2) {
        return this.handler.sendEmptyMessageAtTime(n2, l2);
    }
}

