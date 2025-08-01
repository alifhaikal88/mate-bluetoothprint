/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm$KeyRequest
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm$ProvisionRequest
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.MediaDrmCallback
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 *  java.util.UUID
 */
package com.mbridge.msdk.playercommon.exoplayer2.drm;

import com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaDrm;
import com.mbridge.msdk.playercommon.exoplayer2.drm.MediaDrmCallback;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.UUID;

public final class LocalMediaDrmCallback
implements MediaDrmCallback {
    private final byte[] keyResponse;

    public LocalMediaDrmCallback(byte[] arrby) {
        this.keyResponse = (byte[])Assertions.checkNotNull((Object)arrby);
    }

    public final byte[] executeKeyRequest(UUID uUID, ExoMediaDrm.KeyRequest keyRequest, String string) throws Exception {
        return this.keyResponse;
    }

    public final byte[] executeProvisionRequest(UUID uUID, ExoMediaDrm.ProvisionRequest provisionRequest) throws IOException {
        throw new UnsupportedOperationException();
    }
}

