/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;

public interface TransferListener<S> {
    public void onBytesTransferred(S var1, int var2);

    public void onTransferEnd(S var1);

    public void onTransferStart(S var1, DataSpec var2);
}

