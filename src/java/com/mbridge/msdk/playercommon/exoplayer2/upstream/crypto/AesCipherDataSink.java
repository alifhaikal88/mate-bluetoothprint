/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto.AesFlushingCipher
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto.CryptoUtil
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto.AesFlushingCipher;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto.CryptoUtil;
import java.io.IOException;

public final class AesCipherDataSink
implements DataSink {
    private AesFlushingCipher cipher;
    private final byte[] scratch;
    private final byte[] secretKey;
    private final DataSink wrappedDataSink;

    public AesCipherDataSink(byte[] arrby, DataSink dataSink) {
        this(arrby, dataSink, null);
    }

    public AesCipherDataSink(byte[] arrby, DataSink dataSink, byte[] arrby2) {
        this.wrappedDataSink = dataSink;
        this.secretKey = arrby;
        this.scratch = arrby2;
    }

    public final void close() throws IOException {
        this.cipher = null;
        this.wrappedDataSink.close();
    }

    public final void open(DataSpec dataSpec) throws IOException {
        AesFlushingCipher aesFlushingCipher;
        this.wrappedDataSink.open(dataSpec);
        long l2 = CryptoUtil.getFNV64Hash((String)dataSpec.key);
        this.cipher = aesFlushingCipher = new AesFlushingCipher(1, this.secretKey, l2, dataSpec.absoluteStreamPosition);
    }

    public final void write(byte[] arrby, int n2, int n3) throws IOException {
        int n4;
        if (this.scratch == null) {
            this.cipher.updateInPlace(arrby, n2, n3);
            this.wrappedDataSink.write(arrby, n2, n3);
            return;
        }
        for (int i2 = 0; i2 < n3; i2 += n4) {
            n4 = Math.min((int)(n3 - i2), (int)this.scratch.length);
            this.cipher.update(arrby, n2 + i2, n4, this.scratch, 0);
            this.wrappedDataSink.write(this.scratch, 0, n4);
        }
    }
}

