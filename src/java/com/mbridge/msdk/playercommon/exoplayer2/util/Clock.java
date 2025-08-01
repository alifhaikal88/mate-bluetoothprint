/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Looper
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.util.HandlerWrapper;
import com.mbridge.msdk.playercommon.exoplayer2.util.SystemClock;

public interface Clock {
    public static final Clock DEFAULT = new SystemClock();

    public HandlerWrapper createHandler(Looper var1, Handler.Callback var2);

    public long elapsedRealtime();

    public void sleep(long var1);

    public long uptimeMillis();
}

