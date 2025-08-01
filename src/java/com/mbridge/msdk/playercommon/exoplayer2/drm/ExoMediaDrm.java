/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.DeniedByServerException
 *  android.media.MediaCryptoException
 *  android.media.MediaDrmException
 *  android.media.NotProvisionedException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaCrypto;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface ExoMediaDrm<T extends ExoMediaCrypto> {
    public static final int EVENT_KEY_EXPIRED = 3;
    public static final int EVENT_KEY_REQUIRED = 2;
    public static final int EVENT_PROVISION_REQUIRED = 1;
    public static final int KEY_TYPE_OFFLINE = 2;
    public static final int KEY_TYPE_RELEASE = 3;
    public static final int KEY_TYPE_STREAMING = 1;

    public void closeSession(byte[] var1);

    public T createMediaCrypto(byte[] var1) throws MediaCryptoException;

    public KeyRequest getKeyRequest(byte[] var1, byte[] var2, String var3, int var4, HashMap<String, String> var5) throws NotProvisionedException;

    public byte[] getPropertyByteArray(String var1);

    public String getPropertyString(String var1);

    public ProvisionRequest getProvisionRequest();

    public byte[] openSession() throws MediaDrmException;

    public byte[] provideKeyResponse(byte[] var1, byte[] var2) throws NotProvisionedException, DeniedByServerException;

    public void provideProvisionResponse(byte[] var1) throws DeniedByServerException;

    public Map<String, String> queryKeyStatus(byte[] var1);

    public void release();

    public void restoreKeys(byte[] var1, byte[] var2);

    public void setOnEventListener(OnEventListener<? super T> var1);

    public void setOnKeyStatusChangeListener(OnKeyStatusChangeListener<? super T> var1);

    public void setPropertyByteArray(String var1, byte[] var2);

    public void setPropertyString(String var1, String var2);

    public static final class DefaultKeyRequest
    implements KeyRequest {
        private final byte[] data;
        private final String defaultUrl;

        public DefaultKeyRequest(byte[] arrby, String string2) {
            this.data = arrby;
            this.defaultUrl = string2;
        }

        @Override
        public final byte[] getData() {
            return this.data;
        }

        @Override
        public final String getDefaultUrl() {
            return this.defaultUrl;
        }
    }

    public static final class DefaultKeyStatus
    implements KeyStatus {
        private final byte[] keyId;
        private final int statusCode;

        DefaultKeyStatus(int n2, byte[] arrby) {
            this.statusCode = n2;
            this.keyId = arrby;
        }

        @Override
        public final byte[] getKeyId() {
            return this.keyId;
        }

        @Override
        public final int getStatusCode() {
            return this.statusCode;
        }
    }

    public static final class DefaultProvisionRequest
    implements ProvisionRequest {
        private final byte[] data;
        private final String defaultUrl;

        public DefaultProvisionRequest(byte[] arrby, String string2) {
            this.data = arrby;
            this.defaultUrl = string2;
        }

        @Override
        public final byte[] getData() {
            return this.data;
        }

        @Override
        public final String getDefaultUrl() {
            return this.defaultUrl;
        }
    }

    public static interface KeyRequest {
        public byte[] getData();

        public String getDefaultUrl();
    }

    public static interface KeyStatus {
        public byte[] getKeyId();

        public int getStatusCode();
    }

    public static interface OnEventListener<T extends ExoMediaCrypto> {
        public void onEvent(ExoMediaDrm<? extends T> var1, byte[] var2, int var3, int var4, byte[] var5);
    }

    public static interface OnKeyStatusChangeListener<T extends ExoMediaCrypto> {
        public void onKeyStatusChange(ExoMediaDrm<? extends T> var1, byte[] var2, List<KeyStatus> var3, boolean var4);
    }

    public static interface ProvisionRequest {
        public byte[] getData();

        public String getDefaultUrl();
    }

}

