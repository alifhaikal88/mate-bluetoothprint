/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.ConditionVariable
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.util.Pair
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession$DrmSessionException
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.HttpMediaDrmCallback
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.MediaDrmCallback
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.WidevineUtil
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.UUID
 */
package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DefaultDrmSessionManager;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm;
import com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaDrm;
import com.mbridge.msdk.playercommon.exoplayer2.drm.HttpMediaDrmCallback;
import com.mbridge.msdk.playercommon.exoplayer2.drm.KeysExpiredException;
import com.mbridge.msdk.playercommon.exoplayer2.drm.MediaDrmCallback;
import com.mbridge.msdk.playercommon.exoplayer2.drm.UnsupportedDrmException;
import com.mbridge.msdk.playercommon.exoplayer2.drm.WidevineUtil;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.HashMap;
import java.util.UUID;

public final class OfflineLicenseHelper<T extends ExoMediaCrypto> {
    private final ConditionVariable conditionVariable;
    private final DefaultDrmSessionManager<T> drmSessionManager;
    private final HandlerThread handlerThread;

    public OfflineLicenseHelper(UUID uUID, ExoMediaDrm<T> exoMediaDrm, MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap) {
        HandlerThread handlerThread;
        this.handlerThread = handlerThread = new HandlerThread("OfflineLicenseHelper");
        handlerThread.start();
        this.conditionVariable = new ConditionVariable();
        DefaultDrmSessionEventListener defaultDrmSessionEventListener = new DefaultDrmSessionEventListener(){

            @Override
            public void onDrmKeysLoaded() {
                OfflineLicenseHelper.this.conditionVariable.open();
            }

            @Override
            public void onDrmKeysRemoved() {
                OfflineLicenseHelper.this.conditionVariable.open();
            }

            @Override
            public void onDrmKeysRestored() {
                OfflineLicenseHelper.this.conditionVariable.open();
            }

            @Override
            public void onDrmSessionManagerError(Exception exception) {
                OfflineLicenseHelper.this.conditionVariable.open();
            }
        };
        DefaultDrmSessionManager<T> defaultDrmSessionManager = new DefaultDrmSessionManager<T>(uUID, exoMediaDrm, mediaDrmCallback, hashMap);
        this.drmSessionManager = defaultDrmSessionManager;
        defaultDrmSessionManager.addListener(new Handler(handlerThread.getLooper()), defaultDrmSessionEventListener);
    }

    private byte[] blockingKeyRequest(int n2, byte[] arrby, DrmInitData drmInitData) throws DrmSession.DrmSessionException {
        DrmSession<T> drmSession = this.openBlockingKeyRequest(n2, arrby, drmInitData);
        DrmSession.DrmSessionException drmSessionException = drmSession.getError();
        byte[] arrby2 = drmSession.getOfflineLicenseKeySetId();
        this.drmSessionManager.releaseSession(drmSession);
        if (drmSessionException == null) {
            return arrby2;
        }
        throw drmSessionException;
    }

    public static OfflineLicenseHelper<FrameworkMediaCrypto> newWidevineInstance(String string2, HttpDataSource.Factory factory) throws UnsupportedDrmException {
        return OfflineLicenseHelper.newWidevineInstance(string2, false, factory, null);
    }

    public static OfflineLicenseHelper<FrameworkMediaCrypto> newWidevineInstance(String string2, boolean bl, HttpDataSource.Factory factory) throws UnsupportedDrmException {
        return OfflineLicenseHelper.newWidevineInstance(string2, bl, factory, null);
    }

    public static OfflineLicenseHelper<FrameworkMediaCrypto> newWidevineInstance(String string2, boolean bl, HttpDataSource.Factory factory, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return new OfflineLicenseHelper<FrameworkMediaCrypto>(C.WIDEVINE_UUID, FrameworkMediaDrm.newInstance(C.WIDEVINE_UUID), (MediaDrmCallback)new HttpMediaDrmCallback(string2, bl, factory), hashMap);
    }

    private DrmSession<T> openBlockingKeyRequest(int n2, byte[] arrby, DrmInitData drmInitData) {
        this.drmSessionManager.setMode(n2, arrby);
        this.conditionVariable.close();
        DrmSession<T> drmSession = this.drmSessionManager.acquireSession(this.handlerThread.getLooper(), drmInitData);
        this.conditionVariable.block();
        return drmSession;
    }

    public final byte[] downloadLicense(DrmInitData drmInitData) throws DrmSession.DrmSessionException {
        OfflineLicenseHelper offlineLicenseHelper = this;
        synchronized (offlineLicenseHelper) {
            boolean bl = drmInitData != null;
            Assertions.checkArgument((boolean)bl);
            byte[] arrby = this.blockingKeyRequest(2, null, drmInitData);
            return arrby;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Pair<Long, Long> getLicenseDurationRemainingSec(byte[] arrby) throws DrmSession.DrmSessionException {
        OfflineLicenseHelper offlineLicenseHelper = this;
        synchronized (offlineLicenseHelper) {
            DrmSession.DrmSessionException drmSessionException;
            block5 : {
                Assertions.checkNotNull((Object)arrby);
                DrmSession<T> drmSession = this.openBlockingKeyRequest(1, arrby, null);
                drmSessionException = drmSession.getError();
                Pair pair = WidevineUtil.getLicenseDurationRemainingSec(drmSession);
                this.drmSessionManager.releaseSession(drmSession);
                if (drmSessionException == null) return pair;
                if (!(drmSessionException.getCause() instanceof KeysExpiredException)) break block5;
                return Pair.create((Object)0L, (Object)0L);
            }
            throw drmSessionException;
        }
    }

    public final byte[] getPropertyByteArray(String string2) {
        OfflineLicenseHelper offlineLicenseHelper = this;
        synchronized (offlineLicenseHelper) {
            byte[] arrby = this.drmSessionManager.getPropertyByteArray(string2);
            return arrby;
        }
    }

    public final String getPropertyString(String string2) {
        OfflineLicenseHelper offlineLicenseHelper = this;
        synchronized (offlineLicenseHelper) {
            String string3 = this.drmSessionManager.getPropertyString(string2);
            return string3;
        }
    }

    public final void release() {
        this.handlerThread.quit();
    }

    public final void releaseLicense(byte[] arrby) throws DrmSession.DrmSessionException {
        OfflineLicenseHelper offlineLicenseHelper = this;
        synchronized (offlineLicenseHelper) {
            Assertions.checkNotNull((Object)arrby);
            this.blockingKeyRequest(3, arrby, null);
            return;
        }
    }

    public final byte[] renewLicense(byte[] arrby) throws DrmSession.DrmSessionException {
        OfflineLicenseHelper offlineLicenseHelper = this;
        synchronized (offlineLicenseHelper) {
            Assertions.checkNotNull((Object)arrby);
            byte[] arrby2 = this.blockingKeyRequest(2, arrby, null);
            return arrby2;
        }
    }

    public final void setPropertyByteArray(String string2, byte[] arrby) {
        OfflineLicenseHelper offlineLicenseHelper = this;
        synchronized (offlineLicenseHelper) {
            this.drmSessionManager.setPropertyByteArray(string2, arrby);
            return;
        }
    }

    public final void setPropertyString(String string2, String string3) {
        OfflineLicenseHelper offlineLicenseHelper = this;
        synchronized (offlineLicenseHelper) {
            this.drmSessionManager.setPropertyString(string2, string3);
            return;
        }
    }

}

