/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;

public interface TrackOutput {
    public void format(Format var1);

    public int sampleData(ExtractorInput var1, int var2, boolean var3) throws IOException, InterruptedException;

    public void sampleData(ParsableByteArray var1, int var2);

    public void sampleMetadata(long var1, int var3, int var4, int var5, CryptoData var6);

    public static final class CryptoData {
        public final int clearBlocks;
        public final int cryptoMode;
        public final int encryptedBlocks;
        public final byte[] encryptionKey;

        public CryptoData(int n2, byte[] arrby, int n3, int n4) {
            this.cryptoMode = n2;
            this.encryptionKey = arrby;
            this.encryptedBlocks = n3;
            this.clearBlocks = n4;
        }

        public final boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                CryptoData cryptoData = (CryptoData)object;
                return this.cryptoMode == cryptoData.cryptoMode && this.encryptedBlocks == cryptoData.encryptedBlocks && this.clearBlocks == cryptoData.clearBlocks && Arrays.equals((byte[])this.encryptionKey, (byte[])cryptoData.encryptionKey);
            }
            return false;
        }

        public final int hashCode() {
            return 31 * (31 * (31 * this.cryptoMode + Arrays.hashCode((byte[])this.encryptionKey)) + this.encryptedBlocks) + this.clearBlocks;
        }
    }

}

