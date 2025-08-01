/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaCodec
 *  android.media.MediaCodec$CryptoInfo
 *  android.media.MediaCodec$CryptoInfo$Pattern
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.decoder;

import android.media.MediaCodec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class CryptoInfo {
    public int clearBlocks;
    public int encryptedBlocks;
    private final MediaCodec.CryptoInfo frameworkCryptoInfo;
    public byte[] iv;
    public byte[] key;
    public int mode;
    public int[] numBytesOfClearData;
    public int[] numBytesOfEncryptedData;
    public int numSubSamples;
    private final PatternHolderV24 patternHolder;

    public CryptoInfo() {
        MediaCodec.CryptoInfo cryptoInfo = Util.SDK_INT >= 16 ? this.newFrameworkCryptoInfoV16() : null;
        this.frameworkCryptoInfo = cryptoInfo;
        int n2 = Util.SDK_INT;
        PatternHolderV24 patternHolderV24 = null;
        if (n2 >= 24) {
            patternHolderV24 = new PatternHolderV24(cryptoInfo);
        }
        this.patternHolder = patternHolderV24;
    }

    private MediaCodec.CryptoInfo newFrameworkCryptoInfoV16() {
        return new MediaCodec.CryptoInfo();
    }

    private void updateFrameworkCryptoInfoV16() {
        this.frameworkCryptoInfo.numSubSamples = this.numSubSamples;
        this.frameworkCryptoInfo.numBytesOfClearData = this.numBytesOfClearData;
        this.frameworkCryptoInfo.numBytesOfEncryptedData = this.numBytesOfEncryptedData;
        this.frameworkCryptoInfo.key = this.key;
        this.frameworkCryptoInfo.iv = this.iv;
        this.frameworkCryptoInfo.mode = this.mode;
        if (Util.SDK_INT >= 24) {
            this.patternHolder.set(this.encryptedBlocks, this.clearBlocks);
        }
    }

    public final MediaCodec.CryptoInfo getFrameworkCryptoInfoV16() {
        return this.frameworkCryptoInfo;
    }

    public final void set(int n2, int[] arrn, int[] arrn2, byte[] arrby, byte[] arrby2, int n3, int n4, int n5) {
        this.numSubSamples = n2;
        this.numBytesOfClearData = arrn;
        this.numBytesOfEncryptedData = arrn2;
        this.key = arrby;
        this.iv = arrby2;
        this.mode = n3;
        this.encryptedBlocks = n4;
        this.clearBlocks = n5;
        if (Util.SDK_INT >= 16) {
            this.updateFrameworkCryptoInfoV16();
        }
    }

    private static final class PatternHolderV24 {
        private final MediaCodec.CryptoInfo frameworkCryptoInfo;
        private final MediaCodec.CryptoInfo.Pattern pattern;

        private PatternHolderV24(MediaCodec.CryptoInfo cryptoInfo) {
            this.frameworkCryptoInfo = cryptoInfo;
            this.pattern = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        private void set(int n2, int n3) {
            this.pattern.set(n2, n3);
            this.frameworkCryptoInfo.setPattern(this.pattern);
        }
    }

}

