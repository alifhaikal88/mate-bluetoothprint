/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto.AesFlushingCipher
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto.CryptoUtil
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto.AesFlushingCipher;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto.CryptoUtil;
import java.io.IOException;

public final class AesCipherDataSource
implements DataSource {
    private AesFlushingCipher cipher;
    private final byte[] secretKey;
    private final DataSource upstream;

    public AesCipherDataSource(byte[] arrby, DataSource dataSource) {
        this.upstream = dataSource;
        this.secretKey = arrby;
    }

    @Override
    public final void close() throws IOException {
        this.cipher = null;
        this.upstream.close();
    }

    @Override
    public final Uri getUri() {
        return this.upstream.getUri();
    }

    @Override
    public final long open(DataSpec dataSpec) throws IOException {
        AesFlushingCipher aesFlushingCipher;
        long l2 = this.upstream.open(dataSpec);
        long l3 = CryptoUtil.getFNV64Hash((String)dataSpec.key);
        this.cipher = aesFlushingCipher = new AesFlushingCipher(2, this.secretKey, l3, dataSpec.absoluteStreamPosition);
        return l2;
    }

    @Override
    public final int read(byte[] arrby, int n2, int n3) throws IOException {
        if (n3 == 0) {
            return 0;
        }
        int n4 = this.upstream.read(arrby, n2, n3);
        if (n4 == -1) {
            return -1;
        }
        this.cipher.updateInPlace(arrby, n2, n4);
        return n4;
    }
}

