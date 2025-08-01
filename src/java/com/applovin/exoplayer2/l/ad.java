/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Looper
 *  android.os.SystemClock
 *  com.applovin.exoplayer2.l.ae
 *  java.lang.Object
 */
package com.applovin.exoplayer2.l;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.applovin.exoplayer2.l.ae;
import com.applovin.exoplayer2.l.d;
import com.applovin.exoplayer2.l.o;

public class ad
implements d {
    protected ad() {
    }

    @Override
    public long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public o a(Looper looper, Handler.Callback callback) {
        return new ae(new Handler(looper, callback));
    }

    @Override
    public long b() {
        return SystemClock.uptimeMillis();
    }

    @Override
    public void c() {
    }
}

