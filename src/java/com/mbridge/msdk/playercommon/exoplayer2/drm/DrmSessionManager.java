/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Looper
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaCrypto;

public interface DrmSessionManager<T extends ExoMediaCrypto> {
    public DrmSession<T> acquireSession(Looper var1, DrmInitData var2);

    public boolean canAcquireSession(DrmInitData var1);

    public void releaseSession(DrmSession<T> var1);
}

