/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.cea;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class CeaUtil {
    private static final int COUNTRY_CODE = 181;
    private static final int PAYLOAD_TYPE_CC = 4;
    private static final int PROVIDER_CODE_ATSC = 49;
    private static final int PROVIDER_CODE_DIRECTV = 47;
    private static final String TAG = "CeaUtil";
    private static final int USER_DATA_TYPE_CODE = 3;
    private static final int USER_ID_DTG1;
    private static final int USER_ID_GA94;

    static {
        USER_ID_GA94 = Util.getIntegerCodeForString((String)"GA94");
        USER_ID_DTG1 = Util.getIntegerCodeForString((String)"DTG1");
    }

    private CeaUtil() {
    }

    public static void consume(long l, ParsableByteArray parsableByteArray, TrackOutput[] arrtrackOutput) {
        while (parsableByteArray.bytesLeft() > 1) {
            int n = CeaUtil.readNon255TerminatedValue(parsableByteArray);
            int n2 = CeaUtil.readNon255TerminatedValue(parsableByteArray);
            int n3 = n2 + parsableByteArray.getPosition();
            if (n2 != -1 && n2 <= parsableByteArray.bytesLeft()) {
                if (n == 4 && n2 >= 8) {
                    int n4 = parsableByteArray.readUnsignedByte();
                    int n5 = parsableByteArray.readUnsignedShort();
                    int n6 = 0;
                    int n7 = n5 == 49 ? parsableByteArray.readInt() : 0;
                    int n8 = parsableByteArray.readUnsignedByte();
                    if (n5 == 47) {
                        parsableByteArray.skipBytes(1);
                    }
                    boolean bl = n4 == 181 && (n5 == 49 || n5 == 47) && n8 == 3;
                    if (n5 == 49) {
                        boolean bl2 = n7 == USER_ID_GA94 || n7 == USER_ID_DTG1;
                        bl &= bl2;
                    }
                    if (bl) {
                        int n9 = 31 & parsableByteArray.readUnsignedByte();
                        parsableByteArray.skipBytes(1);
                        int n10 = n9 * 3;
                        int n11 = parsableByteArray.getPosition();
                        int n12 = arrtrackOutput.length;
                        while (n6 < n12) {
                            TrackOutput trackOutput = arrtrackOutput[n6];
                            parsableByteArray.setPosition(n11);
                            trackOutput.sampleData(parsableByteArray, n10);
                            trackOutput.sampleMetadata(l, 1, n10, 0, null);
                            ++n6;
                        }
                    }
                }
            } else {
                Log.w((String)TAG, (String)"Skipping remainder of malformed SEI NAL unit.");
                n3 = parsableByteArray.limit();
            }
            parsableByteArray.setPosition(n3);
        }
    }

    private static int readNon255TerminatedValue(ParsableByteArray parsableByteArray) {
        int n;
        int n2 = 0;
        do {
            if (parsableByteArray.bytesLeft() == 0) {
                return -1;
            }
            n = parsableByteArray.readUnsignedByte();
            n2 += n;
        } while (n == 255);
        return n2;
    }
}

