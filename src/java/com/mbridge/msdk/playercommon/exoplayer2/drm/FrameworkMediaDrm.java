/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.DeniedByServerException
 *  android.media.MediaCrypto
 *  android.media.MediaCryptoException
 *  android.media.MediaDrm
 *  android.media.MediaDrm$KeyRequest
 *  android.media.MediaDrm$KeyStatus
 *  android.media.MediaDrm$OnEventListener
 *  android.media.MediaDrm$OnKeyStatusChangeListener
 *  android.media.MediaDrm$ProvisionRequest
 *  android.media.MediaDrmException
 *  android.media.NotProvisionedException
 *  android.media.UnsupportedSchemeException
 *  android.os.Handler
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm$DefaultKeyRequest
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm$DefaultKeyStatus
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm$DefaultProvisionRequest
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm$KeyRequest
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm$OnEventListener
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm$OnKeyStatusChangeListener
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm$ProvisionRequest
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.PsshAtomUtil
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.UUID
 */
package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ClearKeyUtil;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm;
import com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.drm.UnsupportedDrmException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class FrameworkMediaDrm
implements ExoMediaDrm<FrameworkMediaCrypto> {
    private static final String CENC_SCHEME_MIME_TYPE = "cenc";
    private final MediaDrm mediaDrm;
    private final UUID uuid;

    private FrameworkMediaDrm(UUID uUID) throws UnsupportedSchemeException {
        MediaDrm mediaDrm;
        Assertions.checkNotNull((Object)uUID);
        Assertions.checkArgument((boolean)(true ^ C.COMMON_PSSH_UUID.equals((Object)uUID)), (Object)"Use C.CLEARKEY_UUID instead");
        if (Util.SDK_INT < 27 && C.CLEARKEY_UUID.equals((Object)uUID)) {
            uUID = C.COMMON_PSSH_UUID;
        }
        this.uuid = uUID;
        this.mediaDrm = mediaDrm = new MediaDrm(uUID);
        if (C.WIDEVINE_UUID.equals((Object)uUID) && FrameworkMediaDrm.needsForceL3Workaround()) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    private static boolean needsForceL3Workaround() {
        return "ASUS_Z00AD".equals((Object)Util.MODEL);
    }

    public static FrameworkMediaDrm newInstance(UUID uUID) throws UnsupportedDrmException {
        try {
            FrameworkMediaDrm frameworkMediaDrm = new FrameworkMediaDrm(uUID);
            return frameworkMediaDrm;
        }
        catch (Exception exception) {
            throw new UnsupportedDrmException(2, exception);
        }
        catch (UnsupportedSchemeException unsupportedSchemeException) {
            throw new UnsupportedDrmException(1, (Exception)((Object)unsupportedSchemeException));
        }
    }

    public final void closeSession(byte[] arrby) {
        this.mediaDrm.closeSession(arrby);
    }

    public final FrameworkMediaCrypto createMediaCrypto(byte[] arrby) throws MediaCryptoException {
        boolean bl = Util.SDK_INT < 21 && C.WIDEVINE_UUID.equals((Object)this.uuid) && "L3".equals((Object)this.getPropertyString("securityLevel"));
        return new FrameworkMediaCrypto(new MediaCrypto(this.uuid, arrby), bl);
    }

    public final ExoMediaDrm.KeyRequest getKeyRequest(byte[] arrby, byte[] arrby2, String string, int n2, HashMap<String, String> hashMap) throws NotProvisionedException {
        byte[] arrby3;
        byte[] arrby4 = (Util.SDK_INT < 21 && C.WIDEVINE_UUID.equals((Object)this.uuid) || C.PLAYREADY_UUID.equals((Object)this.uuid) && "Amazon".equals((Object)Util.MANUFACTURER) && ("AFTB".equals((Object)Util.MODEL) || "AFTS".equals((Object)Util.MODEL) || "AFTM".equals((Object)Util.MODEL))) && (arrby3 = PsshAtomUtil.parseSchemeSpecificData((byte[])arrby2, (UUID)this.uuid)) != null ? arrby3 : arrby2;
        if (Util.SDK_INT < 26 && C.CLEARKEY_UUID.equals((Object)this.uuid) && ("video/mp4".equals((Object)string) || "audio/mp4".equals((Object)string))) {
            string = CENC_SCHEME_MIME_TYPE;
        }
        String string2 = string;
        MediaDrm.KeyRequest keyRequest = this.mediaDrm.getKeyRequest(arrby, arrby4, string2, n2, hashMap);
        byte[] arrby5 = keyRequest.getData();
        if (C.CLEARKEY_UUID.equals((Object)this.uuid)) {
            arrby5 = ClearKeyUtil.adjustRequestData(arrby5);
        }
        return new ExoMediaDrm.DefaultKeyRequest(arrby5, keyRequest.getDefaultUrl());
    }

    public final byte[] getPropertyByteArray(String string) {
        return this.mediaDrm.getPropertyByteArray(string);
    }

    public final String getPropertyString(String string) {
        return this.mediaDrm.getPropertyString(string);
    }

    public final ExoMediaDrm.ProvisionRequest getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.mediaDrm.getProvisionRequest();
        return new ExoMediaDrm.DefaultProvisionRequest(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    public final byte[] openSession() throws MediaDrmException {
        return this.mediaDrm.openSession();
    }

    public final byte[] provideKeyResponse(byte[] arrby, byte[] arrby2) throws NotProvisionedException, DeniedByServerException {
        if (C.CLEARKEY_UUID.equals((Object)this.uuid)) {
            arrby2 = ClearKeyUtil.adjustResponseData(arrby2);
        }
        return this.mediaDrm.provideKeyResponse(arrby, arrby2);
    }

    public final void provideProvisionResponse(byte[] arrby) throws DeniedByServerException {
        this.mediaDrm.provideProvisionResponse(arrby);
    }

    public final Map<String, String> queryKeyStatus(byte[] arrby) {
        return this.mediaDrm.queryKeyStatus(arrby);
    }

    public final void release() {
        this.mediaDrm.release();
    }

    public final void restoreKeys(byte[] arrby, byte[] arrby2) {
        this.mediaDrm.restoreKeys(arrby, arrby2);
    }

    public final void setOnEventListener(final ExoMediaDrm.OnEventListener<? super FrameworkMediaCrypto> onEventListener) {
        MediaDrm mediaDrm = this.mediaDrm;
        MediaDrm.OnEventListener onEventListener2 = onEventListener == null ? null : new MediaDrm.OnEventListener(){

            public void onEvent(MediaDrm mediaDrm, byte[] arrby, int n2, int n3, byte[] arrby2) {
                onEventListener.onEvent((ExoMediaDrm)FrameworkMediaDrm.this, arrby, n2, n3, arrby2);
            }
        };
        mediaDrm.setOnEventListener(onEventListener2);
    }

    public final void setOnKeyStatusChangeListener(final ExoMediaDrm.OnKeyStatusChangeListener<? super FrameworkMediaCrypto> onKeyStatusChangeListener) {
        if (Util.SDK_INT >= 23) {
            MediaDrm mediaDrm = this.mediaDrm;
            MediaDrm.OnKeyStatusChangeListener onKeyStatusChangeListener2 = onKeyStatusChangeListener == null ? null : new MediaDrm.OnKeyStatusChangeListener(){

                public void onKeyStatusChange(MediaDrm mediaDrm, byte[] arrby, List<MediaDrm.KeyStatus> list, boolean bl) {
                    ArrayList arrayList = new ArrayList();
                    for (MediaDrm.KeyStatus keyStatus : list) {
                        arrayList.add((Object)new ExoMediaDrm.DefaultKeyStatus(keyStatus.getStatusCode(), keyStatus.getKeyId()));
                    }
                    onKeyStatusChangeListener.onKeyStatusChange((ExoMediaDrm)FrameworkMediaDrm.this, arrby, (List)arrayList, bl);
                }
            };
            mediaDrm.setOnKeyStatusChangeListener(onKeyStatusChangeListener2, null);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void setPropertyByteArray(String string, byte[] arrby) {
        this.mediaDrm.setPropertyByteArray(string, arrby);
    }

    public final void setPropertyString(String string, String string2) {
        this.mediaDrm.setPropertyString(string, string2);
    }

}

