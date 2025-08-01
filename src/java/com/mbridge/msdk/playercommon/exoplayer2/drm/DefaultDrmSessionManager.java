/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DefaultDrmSession
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DefaultDrmSession$ProvisioningManager
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession$DrmSessionException
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.MediaDrmCallback
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.annotation.Annotation
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.UUID
 */
package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DefaultDrmSession;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSession;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSessionManager;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ErrorStateDrmSession;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm;
import com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaDrm;
import com.mbridge.msdk.playercommon.exoplayer2.drm.MediaDrmCallback;
import com.mbridge.msdk.playercommon.exoplayer2.drm.UnsupportedDrmException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

public class DefaultDrmSessionManager<T extends ExoMediaCrypto>
implements DefaultDrmSession.ProvisioningManager<T>,
DrmSessionManager<T> {
    public static final int INITIAL_DRM_REQUEST_RETRY_COUNT = 3;
    public static final int MODE_DOWNLOAD = 2;
    public static final int MODE_PLAYBACK = 0;
    public static final int MODE_QUERY = 1;
    public static final int MODE_RELEASE = 3;
    public static final String PLAYREADY_CUSTOM_DATA_KEY = "PRCustomData";
    private static final String TAG = "DefaultDrmSessionMgr";
    private final MediaDrmCallback callback;
    private final DefaultDrmSessionEventListener.EventDispatcher eventDispatcher;
    private final int initialDrmRequestRetryCount;
    private final ExoMediaDrm<T> mediaDrm;
    volatile DefaultDrmSessionManager<T> mediaDrmHandler;
    private int mode;
    private final boolean multiSession;
    private byte[] offlineLicenseKeySetId;
    private final HashMap<String, String> optionalKeyRequestParameters;
    private Looper playbackLooper;
    private final List<DefaultDrmSession<T>> provisioningSessions;
    private final List<DefaultDrmSession<T>> sessions;
    private final UUID uuid;

    public DefaultDrmSessionManager(UUID uUID, ExoMediaDrm<T> exoMediaDrm, MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap) {
        this(uUID, exoMediaDrm, mediaDrmCallback, hashMap, false, 3);
    }

    public DefaultDrmSessionManager(UUID uUID, ExoMediaDrm<T> exoMediaDrm, MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener defaultDrmSessionEventListener) {
        this(uUID, exoMediaDrm, mediaDrmCallback, hashMap);
        if (handler != null && defaultDrmSessionEventListener != null) {
            this.addListener(handler, defaultDrmSessionEventListener);
        }
    }

    public DefaultDrmSessionManager(UUID uUID, ExoMediaDrm<T> exoMediaDrm, MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener defaultDrmSessionEventListener, boolean bl) {
        this(uUID, exoMediaDrm, mediaDrmCallback, hashMap, bl);
        if (handler != null && defaultDrmSessionEventListener != null) {
            this.addListener(handler, defaultDrmSessionEventListener);
        }
    }

    public DefaultDrmSessionManager(UUID uUID, ExoMediaDrm<T> exoMediaDrm, MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener defaultDrmSessionEventListener, boolean bl, int n2) {
        this(uUID, exoMediaDrm, mediaDrmCallback, hashMap, bl, n2);
        if (handler != null && defaultDrmSessionEventListener != null) {
            this.addListener(handler, defaultDrmSessionEventListener);
        }
    }

    public DefaultDrmSessionManager(UUID uUID, ExoMediaDrm<T> exoMediaDrm, MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap, boolean bl) {
        this(uUID, exoMediaDrm, mediaDrmCallback, hashMap, bl, 3);
    }

    public DefaultDrmSessionManager(UUID uUID, ExoMediaDrm<T> exoMediaDrm, MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap, boolean bl, int n2) {
        Assertions.checkNotNull((Object)uUID);
        Assertions.checkNotNull(exoMediaDrm);
        Assertions.checkArgument((boolean)(true ^ C.COMMON_PSSH_UUID.equals((Object)uUID)), (Object)"Use C.CLEARKEY_UUID instead");
        this.uuid = uUID;
        this.mediaDrm = exoMediaDrm;
        this.callback = mediaDrmCallback;
        this.optionalKeyRequestParameters = hashMap;
        this.eventDispatcher = new DefaultDrmSessionEventListener.EventDispatcher();
        this.multiSession = bl;
        this.initialDrmRequestRetryCount = n2;
        this.mode = 0;
        this.sessions = new ArrayList();
        this.provisioningSessions = new ArrayList();
        if (bl) {
            exoMediaDrm.setPropertyString("sessionSharing", "enable");
        }
        exoMediaDrm.setOnEventListener(new MediaDrmEventListener());
    }

    private static DrmInitData.SchemeData getSchemeData(DrmInitData drmInitData, UUID uUID, boolean bl) {
        int n2;
        ArrayList arrayList = new ArrayList(drmInitData.schemeDataCount);
        int n3 = 0;
        do {
            int n4 = drmInitData.schemeDataCount;
            n2 = 1;
            if (n3 >= n4) break;
            DrmInitData.SchemeData schemeData = drmInitData.get(n3);
            if (!(schemeData.matches(uUID) || C.CLEARKEY_UUID.equals((Object)uUID) && schemeData.matches(C.COMMON_PSSH_UUID))) {
                n2 = 0;
            }
            if (n2 != 0 && (schemeData.data != null || bl)) {
                arrayList.add((Object)schemeData);
            }
            ++n3;
        } while (true);
        if (arrayList.isEmpty()) {
            return null;
        }
        if (C.WIDEVINE_UUID.equals((Object)uUID)) {
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData)arrayList.get(i2);
                int n5 = schemeData.hasData() ? PsshAtomUtil.parseVersion(schemeData.data) : -1;
                if (Util.SDK_INT < 23 && n5 == 0) {
                    return schemeData;
                }
                if (Util.SDK_INT < 23 || n5 != n2) continue;
                return schemeData;
            }
        }
        return (DrmInitData.SchemeData)arrayList.get(0);
    }

    public static DefaultDrmSessionManager<FrameworkMediaCrypto> newFrameworkInstance(UUID uUID, MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        DefaultDrmSessionManager<FrameworkMediaCrypto> defaultDrmSessionManager = new DefaultDrmSessionManager<FrameworkMediaCrypto>(uUID, FrameworkMediaDrm.newInstance(uUID), mediaDrmCallback, hashMap, false, 3);
        return defaultDrmSessionManager;
    }

    public static DefaultDrmSessionManager<FrameworkMediaCrypto> newFrameworkInstance(UUID uUID, MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener defaultDrmSessionEventListener) throws UnsupportedDrmException {
        DefaultDrmSessionManager<FrameworkMediaCrypto> defaultDrmSessionManager = DefaultDrmSessionManager.newFrameworkInstance(uUID, mediaDrmCallback, hashMap);
        if (handler != null && defaultDrmSessionEventListener != null) {
            defaultDrmSessionManager.addListener(handler, defaultDrmSessionEventListener);
        }
        return defaultDrmSessionManager;
    }

    public static DefaultDrmSessionManager<FrameworkMediaCrypto> newPlayReadyInstance(MediaDrmCallback mediaDrmCallback, String string2) throws UnsupportedDrmException {
        HashMap hashMap;
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            hashMap = new HashMap();
            hashMap.put((Object)PLAYREADY_CUSTOM_DATA_KEY, (Object)string2);
        } else {
            hashMap = null;
        }
        return DefaultDrmSessionManager.newFrameworkInstance(C.PLAYREADY_UUID, mediaDrmCallback, (HashMap<String, String>)hashMap);
    }

    public static DefaultDrmSessionManager<FrameworkMediaCrypto> newPlayReadyInstance(MediaDrmCallback mediaDrmCallback, String string2, Handler handler, DefaultDrmSessionEventListener defaultDrmSessionEventListener) throws UnsupportedDrmException {
        DefaultDrmSessionManager<FrameworkMediaCrypto> defaultDrmSessionManager = DefaultDrmSessionManager.newPlayReadyInstance(mediaDrmCallback, string2);
        if (handler != null && defaultDrmSessionEventListener != null) {
            defaultDrmSessionManager.addListener(handler, defaultDrmSessionEventListener);
        }
        return defaultDrmSessionManager;
    }

    public static DefaultDrmSessionManager<FrameworkMediaCrypto> newWidevineInstance(MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap) throws UnsupportedDrmException {
        return DefaultDrmSessionManager.newFrameworkInstance(C.WIDEVINE_UUID, mediaDrmCallback, hashMap);
    }

    public static DefaultDrmSessionManager<FrameworkMediaCrypto> newWidevineInstance(MediaDrmCallback mediaDrmCallback, HashMap<String, String> hashMap, Handler handler, DefaultDrmSessionEventListener defaultDrmSessionEventListener) throws UnsupportedDrmException {
        DefaultDrmSessionManager<FrameworkMediaCrypto> defaultDrmSessionManager = DefaultDrmSessionManager.newWidevineInstance(mediaDrmCallback, hashMap);
        if (handler != null && defaultDrmSessionEventListener != null) {
            defaultDrmSessionManager.addListener(handler, defaultDrmSessionEventListener);
        }
        return defaultDrmSessionManager;
    }

    @Override
    public DrmSession<T> acquireSession(Looper looper, DrmInitData drmInitData) {
        DefaultDrmSession defaultDrmSession;
        DrmInitData.SchemeData schemeData;
        block9 : {
            Looper looper2 = this.playbackLooper;
            boolean bl = looper2 == null || looper2 == looper;
            Assertions.checkState((boolean)bl);
            if (this.sessions.isEmpty()) {
                this.playbackLooper = looper;
                if (this.mediaDrmHandler == null) {
                    this.mediaDrmHandler = new MediaDrmHandler(looper);
                }
            }
            if (this.offlineLicenseKeySetId == null) {
                DrmInitData.SchemeData schemeData2 = DefaultDrmSessionManager.getSchemeData(drmInitData, this.uuid, false);
                if (schemeData2 == null) {
                    MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.uuid);
                    this.eventDispatcher.drmSessionManagerError(missingSchemeDataException);
                    return new ErrorStateDrmSession(new DrmSession.DrmSessionException((Throwable)missingSchemeDataException));
                }
                schemeData = schemeData2;
            } else {
                schemeData = null;
            }
            if (!this.multiSession) {
                defaultDrmSession = this.sessions.isEmpty() ? null : (DefaultDrmSession)this.sessions.get(0);
            } else {
                DefaultDrmSession defaultDrmSession2;
                byte[] arrby = schemeData != null ? schemeData.data : null;
                Iterator iterator = this.sessions.iterator();
                do {
                    boolean bl2 = iterator.hasNext();
                    defaultDrmSession = null;
                    if (!bl2) break block9;
                } while (!(defaultDrmSession2 = (DefaultDrmSession)iterator.next()).hasInitData(arrby));
                defaultDrmSession = defaultDrmSession2;
            }
        }
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSession3 = new DefaultDrmSession(this.uuid, this.mediaDrm, (DefaultDrmSession.ProvisioningManager)this, schemeData, this.mode, this.offlineLicenseKeySetId, this.optionalKeyRequestParameters, this.callback, looper, this.eventDispatcher, this.initialDrmRequestRetryCount);
            this.sessions.add((Object)defaultDrmSession3);
            defaultDrmSession = defaultDrmSession3;
        }
        defaultDrmSession.acquire();
        return defaultDrmSession;
    }

    public final void addListener(Handler handler, DefaultDrmSessionEventListener defaultDrmSessionEventListener) {
        this.eventDispatcher.addListener(handler, defaultDrmSessionEventListener);
    }

    @Override
    public boolean canAcquireSession(DrmInitData drmInitData) {
        String string2;
        byte[] arrby = this.offlineLicenseKeySetId;
        int n2 = 1;
        if (arrby != null) {
            return n2;
        }
        if (DefaultDrmSessionManager.getSchemeData(drmInitData, this.uuid, (boolean)n2) == null) {
            if (drmInitData.schemeDataCount == n2 && drmInitData.get(0).matches(C.COMMON_PSSH_UUID)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
                stringBuilder.append((Object)this.uuid);
                Log.w((String)TAG, (String)stringBuilder.toString());
            } else {
                return false;
            }
        }
        if ((string2 = drmInitData.schemeType) != null) {
            if ("cenc".equals((Object)string2)) {
                return n2;
            }
            if (!("cbc1".equals((Object)string2) || "cbcs".equals((Object)string2) || "cens".equals((Object)string2))) {
                return n2;
            }
            if (Util.SDK_INT >= 25) {
                return n2;
            }
            n2 = 0;
        }
        return n2;
    }

    public final byte[] getPropertyByteArray(String string2) {
        return this.mediaDrm.getPropertyByteArray(string2);
    }

    public final String getPropertyString(String string2) {
        return this.mediaDrm.getPropertyString(string2);
    }

    public void onProvisionCompleted() {
        Iterator iterator = this.provisioningSessions.iterator();
        while (iterator.hasNext()) {
            ((DefaultDrmSession)iterator.next()).onProvisionCompleted();
        }
        this.provisioningSessions.clear();
    }

    public void onProvisionError(Exception exception) {
        Iterator iterator = this.provisioningSessions.iterator();
        while (iterator.hasNext()) {
            ((DefaultDrmSession)iterator.next()).onProvisionError(exception);
        }
        this.provisioningSessions.clear();
    }

    public void provisionRequired(DefaultDrmSession<T> defaultDrmSession) {
        this.provisioningSessions.add(defaultDrmSession);
        if (this.provisioningSessions.size() == 1) {
            defaultDrmSession.provision();
        }
    }

    @Override
    public void releaseSession(DrmSession<T> drmSession) {
        if (drmSession instanceof ErrorStateDrmSession) {
            return;
        }
        DefaultDrmSession defaultDrmSession = (DefaultDrmSession)drmSession;
        if (defaultDrmSession.release()) {
            this.sessions.remove((Object)defaultDrmSession);
            if (this.provisioningSessions.size() > 1 && this.provisioningSessions.get(0) == defaultDrmSession) {
                ((DefaultDrmSession)this.provisioningSessions.get(1)).provision();
            }
            this.provisioningSessions.remove((Object)defaultDrmSession);
        }
    }

    public final void removeListener(DefaultDrmSessionEventListener defaultDrmSessionEventListener) {
        this.eventDispatcher.removeListener(defaultDrmSessionEventListener);
    }

    public void setMode(int n2, byte[] arrby) {
        Assertions.checkState((boolean)this.sessions.isEmpty());
        if (n2 == 1 || n2 == 3) {
            Assertions.checkNotNull((Object)arrby);
        }
        this.mode = n2;
        this.offlineLicenseKeySetId = arrby;
    }

    public final void setPropertyByteArray(String string2, byte[] arrby) {
        this.mediaDrm.setPropertyByteArray(string2, arrby);
    }

    public final void setPropertyString(String string2, String string3) {
        this.mediaDrm.setPropertyString(string2, string3);
    }

    public static interface EventListener
    extends DefaultDrmSessionEventListener {
    }

    private class MediaDrmEventListener
    implements ExoMediaDrm.OnEventListener<T> {
        private MediaDrmEventListener() {
        }

        @Override
        public void onEvent(ExoMediaDrm<? extends T> exoMediaDrm, byte[] arrby, int n2, int n3, byte[] arrby2) {
            if (DefaultDrmSessionManager.this.mode == 0) {
                DefaultDrmSessionManager.this.mediaDrmHandler.obtainMessage(n2, (Object)arrby).sendToTarget();
            }
        }
    }

    private class MediaDrmHandler
    extends Handler {
        public MediaDrmHandler(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            byte[] arrby = (byte[])message.obj;
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.sessions) {
                if (!defaultDrmSession.hasSessionId(arrby)) continue;
                defaultDrmSession.onMediaDrmEvent(message.what);
                break;
            }
        }
    }

    public static final class MissingSchemeDataException
    extends Exception {
        private MissingSchemeDataException(UUID uUID) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media does not support uuid: ");
            stringBuilder.append((Object)uUID);
            super(stringBuilder.toString());
        }
    }

    public static @interface Mode {
    }

}

