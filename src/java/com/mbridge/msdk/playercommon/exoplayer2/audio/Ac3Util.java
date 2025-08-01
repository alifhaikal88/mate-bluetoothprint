/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData
 *  com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.nio.ByteBuffer
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;

public final class Ac3Util {
    private static final int AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT = 1536;
    private static final int AUDIO_SAMPLES_PER_AUDIO_BLOCK = 256;
    private static final int[] BITRATE_BY_HALF_FRMSIZECOD;
    private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD;
    private static final int[] CHANNEL_COUNT_BY_ACMOD;
    private static final int[] SAMPLE_RATE_BY_FSCOD;
    private static final int[] SAMPLE_RATE_BY_FSCOD2;
    private static final int[] SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1;
    public static final int TRUEHD_RECHUNK_SAMPLE_COUNT = 16;
    public static final int TRUEHD_SYNCFRAME_PREFIX_LENGTH = 10;

    static {
        BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = new int[]{1, 2, 3, 6};
        SAMPLE_RATE_BY_FSCOD = new int[]{48000, 44100, 32000};
        SAMPLE_RATE_BY_FSCOD2 = new int[]{24000, 22050, 16000};
        CHANNEL_COUNT_BY_ACMOD = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
        BITRATE_BY_HALF_FRMSIZECOD = new int[]{32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
        SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = new int[]{69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    }

    private Ac3Util() {
    }

    public static int findTrueHdSyncframeOffset(ByteBuffer byteBuffer) {
        int n2 = byteBuffer.position();
        int n3 = -10 + byteBuffer.limit();
        for (int i2 = n2; i2 <= n3; ++i2) {
            if ((-16777217 & byteBuffer.getInt(i2 + 4)) != -1167101192) continue;
            return i2 - n2;
        }
        return -1;
    }

    public static int getAc3SyncframeAudioSampleCount() {
        return 1536;
    }

    private static int getAc3SyncframeSize(int n2, int n3) {
        int[] arrn;
        int[] arrn2;
        int n4 = n3 / 2;
        if (n2 >= 0 && n2 < (arrn2 = SAMPLE_RATE_BY_FSCOD).length && n3 >= 0 && n4 < (arrn = SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1).length) {
            int n5 = arrn2[n2];
            if (n5 == 44100) {
                return 2 * (arrn[n4] + n3 % 2);
            }
            int n6 = BITRATE_BY_HALF_FRMSIZECOD[n4];
            if (n5 == 32000) {
                return n6 * 6;
            }
            return n6 * 4;
        }
        return -1;
    }

    public static Format parseAc3AnnexFFormat(ParsableByteArray parsableByteArray, String string, String string2, DrmInitData drmInitData) {
        int n2 = (192 & parsableByteArray.readUnsignedByte()) >> 6;
        int n3 = SAMPLE_RATE_BY_FSCOD[n2];
        int n4 = parsableByteArray.readUnsignedByte();
        int n5 = CHANNEL_COUNT_BY_ACMOD[(n4 & 56) >> 3];
        if ((n4 & 4) != 0) {
            ++n5;
        }
        return Format.createAudioSampleFormat((String)string, (String)"audio/ac3", null, (int)-1, (int)-1, (int)n5, (int)n3, null, (DrmInitData)drmInitData, (int)0, (String)string2);
    }

    public static SyncFrameInfo parseAc3SyncframeInfo(ParsableBitArray parsableBitArray) {
        int n2;
        int n3;
        String string;
        int n4;
        int n5;
        int n6;
        int n7 = parsableBitArray.getPosition();
        parsableBitArray.skipBits(40);
        boolean bl = parsableBitArray.readBits(5) == 16;
        parsableBitArray.setPosition(n7);
        int n8 = -1;
        if (bl) {
            int n9;
            int n10;
            int n11;
            int n12;
            parsableBitArray.skipBits(16);
            int n13 = parsableBitArray.readBits(2);
            if (n13 != 0) {
                if (n13 != 1) {
                    if (n13 == 2) {
                        n8 = 2;
                    }
                } else {
                    n8 = 1;
                }
            } else {
                n8 = 0;
            }
            parsableBitArray.skipBits(3);
            int n14 = 2 * (1 + parsableBitArray.readBits(11));
            int n15 = parsableBitArray.readBits(2);
            if (n15 == 3) {
                n12 = SAMPLE_RATE_BY_FSCOD2[parsableBitArray.readBits(2)];
                n10 = 3;
                n9 = 6;
            } else {
                n10 = parsableBitArray.readBits(2);
                n9 = BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[n10];
                n12 = SAMPLE_RATE_BY_FSCOD[n15];
            }
            int n16 = n9 * 256;
            int n17 = parsableBitArray.readBits(3);
            int n18 = parsableBitArray.readBit();
            int n19 = n18 + CHANNEL_COUNT_BY_ACMOD[n17];
            parsableBitArray.skipBits(10);
            if (parsableBitArray.readBit()) {
                parsableBitArray.skipBits(8);
            }
            if (n17 == 0) {
                parsableBitArray.skipBits(5);
                if (parsableBitArray.readBit()) {
                    parsableBitArray.skipBits(8);
                }
            }
            if (n8 == 1 && parsableBitArray.readBit()) {
                parsableBitArray.skipBits(16);
            }
            if (parsableBitArray.readBit()) {
                if (n17 > 2) {
                    parsableBitArray.skipBits(2);
                }
                if ((n17 & 1) != 0 && n17 > 2) {
                    parsableBitArray.skipBits(6);
                }
                if ((n17 & 4) != 0) {
                    parsableBitArray.skipBits(6);
                }
                if (n18 != 0 && parsableBitArray.readBit()) {
                    parsableBitArray.skipBits(5);
                }
                if (n8 == 0) {
                    int n20;
                    if (parsableBitArray.readBit()) {
                        parsableBitArray.skipBits(6);
                    }
                    if (n17 == 0 && parsableBitArray.readBit()) {
                        parsableBitArray.skipBits(6);
                    }
                    if (parsableBitArray.readBit()) {
                        parsableBitArray.skipBits(6);
                    }
                    if ((n20 = parsableBitArray.readBits(2)) == 1) {
                        parsableBitArray.skipBits(5);
                    } else if (n20 == 2) {
                        parsableBitArray.skipBits(12);
                    } else if (n20 == 3) {
                        int n21 = parsableBitArray.readBits(5);
                        if (parsableBitArray.readBit()) {
                            parsableBitArray.skipBits(5);
                            if (parsableBitArray.readBit()) {
                                parsableBitArray.skipBits(4);
                            }
                            if (parsableBitArray.readBit()) {
                                parsableBitArray.skipBits(4);
                            }
                            if (parsableBitArray.readBit()) {
                                parsableBitArray.skipBits(4);
                            }
                            if (parsableBitArray.readBit()) {
                                parsableBitArray.skipBits(4);
                            }
                            if (parsableBitArray.readBit()) {
                                parsableBitArray.skipBits(4);
                            }
                            if (parsableBitArray.readBit()) {
                                parsableBitArray.skipBits(4);
                            }
                            if (parsableBitArray.readBit()) {
                                parsableBitArray.skipBits(4);
                            }
                            if (parsableBitArray.readBit()) {
                                if (parsableBitArray.readBit()) {
                                    parsableBitArray.skipBits(4);
                                }
                                if (parsableBitArray.readBit()) {
                                    parsableBitArray.skipBits(4);
                                }
                            }
                        }
                        if (parsableBitArray.readBit()) {
                            parsableBitArray.skipBits(5);
                            if (parsableBitArray.readBit()) {
                                parsableBitArray.skipBits(7);
                                if (parsableBitArray.readBit()) {
                                    parsableBitArray.skipBits(8);
                                }
                            }
                        }
                        parsableBitArray.skipBits(8 * (n21 + 2));
                        parsableBitArray.byteAlign();
                    }
                    if (n17 < 2) {
                        if (parsableBitArray.readBit()) {
                            parsableBitArray.skipBits(14);
                        }
                        if (n17 == 0 && parsableBitArray.readBit()) {
                            parsableBitArray.skipBits(14);
                        }
                    }
                    if (parsableBitArray.readBit()) {
                        if (n10 == 0) {
                            parsableBitArray.skipBits(5);
                        } else {
                            for (int i2 = 0; i2 < n9; ++i2) {
                                if (!parsableBitArray.readBit()) continue;
                                parsableBitArray.skipBits(5);
                            }
                        }
                    }
                }
            }
            if (parsableBitArray.readBit()) {
                parsableBitArray.skipBits(5);
                if (n17 == 2) {
                    parsableBitArray.skipBits(4);
                }
                if (n17 >= 6) {
                    parsableBitArray.skipBits(2);
                }
                if (parsableBitArray.readBit()) {
                    parsableBitArray.skipBits(8);
                }
                if (n17 == 0 && parsableBitArray.readBit()) {
                    parsableBitArray.skipBits(8);
                }
                if (n15 < (n11 = 3)) {
                    parsableBitArray.skipBit();
                }
            } else {
                n11 = 3;
            }
            if (n8 == 0 && n10 != n11) {
                parsableBitArray.skipBit();
            }
            if (n8 == 2 && (n10 == n11 || parsableBitArray.readBit())) {
                parsableBitArray.skipBits(6);
            }
            String string2 = parsableBitArray.readBit() && parsableBitArray.readBits(6) == 1 && parsableBitArray.readBits(8) == 1 ? "audio/eac3-joc" : "audio/eac3";
            string = string2;
            n5 = n8;
            n3 = n14;
            n6 = n12;
            n4 = n16;
            n2 = n19;
        } else {
            parsableBitArray.skipBits(32);
            int n22 = parsableBitArray.readBits(2);
            int n23 = Ac3Util.getAc3SyncframeSize(n22, parsableBitArray.readBits(6));
            parsableBitArray.skipBits(8);
            int n24 = parsableBitArray.readBits(3);
            if ((n24 & 1) != 0 && n24 != 1) {
                parsableBitArray.skipBits(2);
            }
            if ((n24 & 4) != 0) {
                parsableBitArray.skipBits(2);
            }
            if (n24 == 2) {
                parsableBitArray.skipBits(2);
            }
            int n25 = SAMPLE_RATE_BY_FSCOD[n22];
            int n26 = parsableBitArray.readBit() + CHANNEL_COUNT_BY_ACMOD[n24];
            string = "audio/ac3";
            n3 = n23;
            n6 = n25;
            n2 = n26;
            n5 = -1;
            n4 = 1536;
        }
        SyncFrameInfo syncFrameInfo = new SyncFrameInfo(string, n5, n2, n6, n3, n4);
        return syncFrameInfo;
    }

    public static int parseAc3SyncframeSize(byte[] arrby) {
        if (arrby.length < 5) {
            return -1;
        }
        return Ac3Util.getAc3SyncframeSize((192 & arrby[4]) >> 6, 63 & arrby[4]);
    }

    public static Format parseEAc3AnnexFFormat(ParsableByteArray parsableByteArray, String string, String string2, DrmInitData drmInitData) {
        parsableByteArray.skipBytes(2);
        int n2 = (192 & parsableByteArray.readUnsignedByte()) >> 6;
        int n3 = SAMPLE_RATE_BY_FSCOD[n2];
        int n4 = parsableByteArray.readUnsignedByte();
        int n5 = CHANNEL_COUNT_BY_ACMOD[(n4 & 14) >> 1];
        if ((n4 & 1) != 0) {
            ++n5;
        }
        if ((30 & parsableByteArray.readUnsignedByte()) >> 1 > 0 && (2 & parsableByteArray.readUnsignedByte()) != 0) {
            n5 += 2;
        }
        int n6 = n5;
        String string3 = parsableByteArray.bytesLeft() > 0 && (1 & parsableByteArray.readUnsignedByte()) != 0 ? "audio/eac3-joc" : "audio/eac3";
        return Format.createAudioSampleFormat((String)string, (String)string3, null, (int)-1, (int)-1, (int)n6, (int)n3, null, (DrmInitData)drmInitData, (int)0, (String)string2);
    }

    public static int parseEAc3SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        int n2;
        int n3 = 192 & byteBuffer.get(4 + byteBuffer.position());
        if (n3 >> (n2 = 6) != 3) {
            n2 = BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[(48 & byteBuffer.get(4 + byteBuffer.position())) >> 4];
        }
        return n2 * 256;
    }

    public static int parseTrueHdSyncframeAudioSampleCount(ByteBuffer byteBuffer, int n2) {
        boolean bl = (255 & byteBuffer.get(7 + (n2 + byteBuffer.position()))) == 187;
        int n3 = n2 + byteBuffer.position();
        int n4 = bl ? 9 : 8;
        return 40 << (7 & byteBuffer.get(n3 + n4) >> 4);
    }

    public static int parseTrueHdSyncframeAudioSampleCount(byte[] arrby) {
        if (arrby[4] == -8 && arrby[5] == 114 && arrby[6] == 111) {
            if ((254 & arrby[7]) != 186) {
                return 0;
            }
            int n2 = 255 & arrby[7];
            boolean bl = false;
            if (n2 == 187) {
                bl = true;
            }
            int n3 = bl ? 9 : 8;
            return 40 << (7 & arrby[n3] >> 4);
        }
        return 0;
    }

    public static final class SyncFrameInfo {
        public static final int STREAM_TYPE_TYPE0 = 0;
        public static final int STREAM_TYPE_TYPE1 = 1;
        public static final int STREAM_TYPE_TYPE2 = 2;
        public static final int STREAM_TYPE_UNDEFINED = -1;
        public final int channelCount;
        public final int frameSize;
        public final String mimeType;
        public final int sampleCount;
        public final int sampleRate;
        public final int streamType;

        private SyncFrameInfo(String string, int n2, int n3, int n4, int n5, int n6) {
            this.mimeType = string;
            this.streamType = n2;
            this.channelCount = n3;
            this.sampleRate = n4;
            this.frameSize = n5;
            this.sampleCount = n6;
        }

        public static @interface StreamType {
        }

    }

}

