/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader$SetupData
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.StreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class OpusReader
extends StreamReader {
    private static final int DEFAULT_SEEK_PRE_ROLL_SAMPLES = 3840;
    private static final int OPUS_CODE = 0;
    private static final byte[] OPUS_SIGNATURE;
    private static final int SAMPLE_RATE = 48000;
    private boolean headerRead;

    static {
        OPUS_CODE = Util.getIntegerCodeForString((String)"Opus");
        OPUS_SIGNATURE = new byte[]{79, 112, 117, 115, 72, 101, 97, 100};
    }

    OpusReader() {
    }

    private long getPacketDurationUs(byte[] arrby) {
        int n2 = 255 & arrby[0];
        int n3 = n2 & 3;
        int n4 = 2;
        if (n3 != 0) {
            if (n3 != 1 && n3 != n4) {
                n4 = 63 & arrby[1];
            }
        } else {
            n4 = 1;
        }
        int n5 = n2 >> 3;
        int n6 = n5 & 3;
        int n7 = n5 >= 16 ? 2500 << n6 : (n5 >= 12 ? 10000 << (n6 & 1) : (n6 == 3 ? 60000 : 10000 << n6));
        return (long)n4 * (long)n7;
    }

    private void putNativeOrderLong(List<byte[]> list, int n2) {
        long l2 = 1000000000L * (long)n2 / 48000L;
        list.add((Object)ByteBuffer.allocate((int)8).order(ByteOrder.nativeOrder()).putLong(l2).array());
    }

    public static boolean verifyBitstreamType(ParsableByteArray parsableByteArray) {
        byte[] arrby;
        int n2 = parsableByteArray.bytesLeft();
        if (n2 < (arrby = OPUS_SIGNATURE).length) {
            return false;
        }
        byte[] arrby2 = new byte[arrby.length];
        parsableByteArray.readBytes(arrby2, 0, arrby.length);
        return Arrays.equals((byte[])arrby2, (byte[])arrby);
    }

    protected final long preparePayload(ParsableByteArray parsableByteArray) {
        return this.convertTimeToGranule(this.getPacketDurationUs(parsableByteArray.data));
    }

    protected final boolean readHeaders(ParsableByteArray parsableByteArray, long l2, StreamReader.SetupData setupData) throws IOException, InterruptedException {
        boolean bl = this.headerRead;
        boolean bl2 = true;
        if (!bl) {
            byte[] arrby = Arrays.copyOf((byte[])parsableByteArray.data, (int)parsableByteArray.limit());
            int n2 = 255 & arrby[9];
            int n3 = (255 & arrby[11]) << 8 | 255 & arrby[10];
            ArrayList arrayList = new ArrayList(3);
            arrayList.add((Object)arrby);
            this.putNativeOrderLong((List<byte[]>)arrayList, n3);
            this.putNativeOrderLong((List<byte[]>)arrayList, 3840);
            setupData.format = Format.createAudioSampleFormat(null, (String)"audio/opus", null, (int)-1, (int)-1, (int)n2, (int)48000, (List)arrayList, null, (int)0, null);
            this.headerRead = bl2;
            return bl2;
        }
        if (parsableByteArray.readInt() != OPUS_CODE) {
            bl2 = false;
        }
        parsableByteArray.setPosition(0);
        return bl2;
    }

    protected final void reset(boolean bl) {
        super.reset(bl);
        if (bl) {
            this.headerRead = false;
        }
    }
}

