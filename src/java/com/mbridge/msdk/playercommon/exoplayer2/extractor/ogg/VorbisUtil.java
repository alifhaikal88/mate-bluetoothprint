/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.VorbisBitArray
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.VorbisBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;

final class VorbisUtil {
    private static final String TAG = "VorbisUtil";

    private VorbisUtil() {
    }

    public static int iLog(int n2) {
        int n3 = 0;
        while (n2 > 0) {
            ++n3;
            n2 >>>= 1;
        }
        return n3;
    }

    private static long mapType1QuantValues(long l2, long l3) {
        double d2 = l2;
        double d3 = l3;
        Double.isNaN((double)d3);
        return (long)Math.floor((double)Math.pow((double)d2, (double)(1.0 / d3)));
    }

    private static CodeBook readBook(VorbisBitArray vorbisBitArray) throws ParserException {
        ParserException parserException;
        if (vorbisBitArray.readBits(24) == 5653314) {
            int n2;
            int n3 = vorbisBitArray.readBits(16);
            int n4 = vorbisBitArray.readBits(24);
            long[] arrl = new long[n4];
            boolean bl = vorbisBitArray.readBit();
            long l2 = 0L;
            if (!bl) {
                boolean bl2 = vorbisBitArray.readBit();
                for (int i2 = 0; i2 < n4; ++i2) {
                    if (bl2 && !vorbisBitArray.readBit()) {
                        arrl[i2] = l2;
                        continue;
                    }
                    arrl[i2] = 1 + vorbisBitArray.readBits(5);
                }
            } else {
                int n5 = 1 + vorbisBitArray.readBits(5);
                int n6 = 0;
                while (n6 < n4) {
                    int n7 = vorbisBitArray.readBits(VorbisUtil.iLog(n4 - n6));
                    for (int i3 = 0; i3 < n7 && n6 < n4; ++n6, ++i3) {
                        arrl[n6] = n5;
                    }
                    ++n5;
                }
            }
            if ((n2 = vorbisBitArray.readBits(4)) <= 2) {
                if (n2 == 1 || n2 == 2) {
                    vorbisBitArray.skipBits(32);
                    vorbisBitArray.skipBits(32);
                    int n8 = 1 + vorbisBitArray.readBits(4);
                    vorbisBitArray.skipBits(1);
                    if (n2 == 1) {
                        if (n3 != 0) {
                            l2 = VorbisUtil.mapType1QuantValues(n4, n3);
                        }
                    } else {
                        l2 = (long)n4 * (long)n3;
                    }
                    vorbisBitArray.skipBits((int)(l2 * (long)n8));
                }
                CodeBook codeBook = new CodeBook(n3, n4, arrl, n2, bl);
                return codeBook;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("lookup type greater than 2 not decodable: ");
            stringBuilder.append(n2);
            throw new ParserException(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("expected code book to start with [0x56, 0x43, 0x42] at ");
        stringBuilder.append(vorbisBitArray.getPosition());
        parserException = new ParserException(stringBuilder.toString());
        throw parserException;
    }

    private static void readFloors(VorbisBitArray vorbisBitArray) throws ParserException {
        int n2 = 1 + vorbisBitArray.readBits(6);
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = vorbisBitArray.readBits(16);
            if (n3 != 0) {
                if (n3 == 1) {
                    int n4 = vorbisBitArray.readBits(5);
                    int n5 = -1;
                    int[] arrn = new int[n4];
                    for (int i3 = 0; i3 < n4; ++i3) {
                        arrn[i3] = vorbisBitArray.readBits(4);
                        if (arrn[i3] <= n5) continue;
                        n5 = arrn[i3];
                    }
                    int n6 = n5 + 1;
                    int[] arrn2 = new int[n6];
                    for (int i4 = 0; i4 < n6; ++i4) {
                        arrn2[i4] = 1 + vorbisBitArray.readBits(3);
                        int n7 = vorbisBitArray.readBits(2);
                        if (n7 > 0) {
                            vorbisBitArray.skipBits(8);
                        }
                        for (int i5 = 0; i5 < 1 << n7; ++i5) {
                            vorbisBitArray.skipBits(8);
                        }
                    }
                    vorbisBitArray.skipBits(2);
                    int n8 = vorbisBitArray.readBits(4);
                    int n9 = 0;
                    int n10 = 0;
                    for (int i6 = 0; i6 < n4; ++i6) {
                        while (n10 < (n9 += arrn2[arrn[i6]])) {
                            vorbisBitArray.skipBits(n8);
                            ++n10;
                        }
                    }
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("floor type greater than 1 not decodable: ");
                stringBuilder.append(n3);
                throw new ParserException(stringBuilder.toString());
            }
            vorbisBitArray.skipBits(8);
            vorbisBitArray.skipBits(16);
            vorbisBitArray.skipBits(16);
            vorbisBitArray.skipBits(6);
            vorbisBitArray.skipBits(8);
            int n11 = 1 + vorbisBitArray.readBits(4);
            for (int i7 = 0; i7 < n11; ++i7) {
                vorbisBitArray.skipBits(8);
            }
        }
    }

    private static void readMappings(int n2, VorbisBitArray vorbisBitArray) throws ParserException {
        int n3 = 1 + vorbisBitArray.readBits(6);
        for (int i2 = 0; i2 < n3; ++i2) {
            int n4 = vorbisBitArray.readBits(16);
            if (n4 != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("mapping type other than 0 not supported: ");
                stringBuilder.append(n4);
                Log.e((String)TAG, (String)stringBuilder.toString());
                continue;
            }
            int n5 = vorbisBitArray.readBit() ? 1 + vorbisBitArray.readBits(4) : 1;
            if (vorbisBitArray.readBit()) {
                int n6 = 1 + vorbisBitArray.readBits(8);
                for (int i3 = 0; i3 < n6; ++i3) {
                    int n7 = n2 - 1;
                    vorbisBitArray.skipBits(VorbisUtil.iLog(n7));
                    vorbisBitArray.skipBits(VorbisUtil.iLog(n7));
                }
            }
            if (vorbisBitArray.readBits(2) == 0) {
                if (n5 > 1) {
                    for (int i4 = 0; i4 < n2; ++i4) {
                        vorbisBitArray.skipBits(4);
                    }
                }
                for (int i5 = 0; i5 < n5; ++i5) {
                    vorbisBitArray.skipBits(8);
                    vorbisBitArray.skipBits(8);
                    vorbisBitArray.skipBits(8);
                }
                continue;
            }
            throw new ParserException("to reserved bits must be zero after mapping coupling steps");
        }
    }

    private static Mode[] readModes(VorbisBitArray vorbisBitArray) {
        int n2 = 1 + vorbisBitArray.readBits(6);
        Mode[] arrmode = new Mode[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrmode[i2] = new Mode(vorbisBitArray.readBit(), vorbisBitArray.readBits(16), vorbisBitArray.readBits(16), vorbisBitArray.readBits(8));
        }
        return arrmode;
    }

    private static void readResidues(VorbisBitArray vorbisBitArray) throws ParserException {
        int n2 = 1 + vorbisBitArray.readBits(6);
        for (int i2 = 0; i2 < n2; ++i2) {
            if (vorbisBitArray.readBits(16) <= 2) {
                vorbisBitArray.skipBits(24);
                vorbisBitArray.skipBits(24);
                vorbisBitArray.skipBits(24);
                int n3 = 1 + vorbisBitArray.readBits(6);
                vorbisBitArray.skipBits(8);
                int[] arrn = new int[n3];
                for (int i3 = 0; i3 < n3; ++i3) {
                    int n4 = vorbisBitArray.readBits(3);
                    int n5 = vorbisBitArray.readBit() ? vorbisBitArray.readBits(5) : 0;
                    arrn[i3] = n4 + n5 * 8;
                }
                for (int i4 = 0; i4 < n3; ++i4) {
                    for (int i5 = 0; i5 < 8; ++i5) {
                        if ((arrn[i4] & 1 << i5) == 0) continue;
                        vorbisBitArray.skipBits(8);
                    }
                }
                continue;
            }
            throw new ParserException("residueType greater than 2 is not decodable");
        }
    }

    public static CommentHeader readVorbisCommentHeader(ParsableByteArray parsableByteArray) throws ParserException {
        ParserException parserException;
        int n2 = 0;
        VorbisUtil.verifyVorbisHeaderCapturePattern(3, parsableByteArray, false);
        String string2 = parsableByteArray.readString((int)parsableByteArray.readLittleEndianUnsignedInt());
        int n3 = 11 + string2.length();
        long l2 = parsableByteArray.readLittleEndianUnsignedInt();
        String[] arrstring = new String[(int)l2];
        int n4 = n3 + 4;
        while ((long)n2 < l2) {
            int n5 = (int)parsableByteArray.readLittleEndianUnsignedInt();
            int n6 = n4 + 4;
            arrstring[n2] = parsableByteArray.readString(n5);
            n4 = n6 + arrstring[n2].length();
            ++n2;
        }
        if ((1 & parsableByteArray.readUnsignedByte()) != 0) {
            return new CommentHeader(string2, arrstring, n4 + 1);
        }
        parserException = new ParserException("framing bit expected to be set");
        throw parserException;
    }

    public static VorbisIdHeader readVorbisIdentificationHeader(ParsableByteArray parsableByteArray) throws ParserException {
        VorbisUtil.verifyVorbisHeaderCapturePattern(1, parsableByteArray, false);
        long l2 = parsableByteArray.readLittleEndianUnsignedInt();
        int n2 = parsableByteArray.readUnsignedByte();
        long l3 = parsableByteArray.readLittleEndianUnsignedInt();
        int n3 = parsableByteArray.readLittleEndianInt();
        int n4 = parsableByteArray.readLittleEndianInt();
        int n5 = parsableByteArray.readLittleEndianInt();
        int n6 = parsableByteArray.readUnsignedByte();
        int n7 = (int)Math.pow((double)2.0, (double)(n6 & 15));
        int n8 = (int)Math.pow((double)2.0, (double)((n6 & 240) >> 4));
        boolean bl = (1 & parsableByteArray.readUnsignedByte()) > 0;
        byte[] arrby = Arrays.copyOf((byte[])parsableByteArray.data, (int)parsableByteArray.limit());
        VorbisIdHeader vorbisIdHeader = new VorbisIdHeader(l2, n2, l3, n3, n4, n5, n7, n8, bl, arrby);
        return vorbisIdHeader;
    }

    public static Mode[] readVorbisModes(ParsableByteArray parsableByteArray, int n2) throws ParserException {
        ParserException parserException;
        int n3 = 0;
        VorbisUtil.verifyVorbisHeaderCapturePattern(5, parsableByteArray, false);
        int n4 = 1 + parsableByteArray.readUnsignedByte();
        VorbisBitArray vorbisBitArray = new VorbisBitArray(parsableByteArray.data);
        vorbisBitArray.skipBits(8 * parsableByteArray.getPosition());
        for (int i2 = 0; i2 < n4; ++i2) {
            VorbisUtil.readBook(vorbisBitArray);
        }
        int n5 = 1 + vorbisBitArray.readBits(6);
        while (n3 < n5) {
            if (vorbisBitArray.readBits(16) == 0) {
                ++n3;
                continue;
            }
            throw new ParserException("placeholder of time domain transforms not zeroed out");
        }
        VorbisUtil.readFloors(vorbisBitArray);
        VorbisUtil.readResidues(vorbisBitArray);
        VorbisUtil.readMappings(n2, vorbisBitArray);
        Mode[] arrmode = VorbisUtil.readModes(vorbisBitArray);
        if (vorbisBitArray.readBit()) {
            return arrmode;
        }
        parserException = new ParserException("framing bit after modes not set as expected");
        throw parserException;
    }

    public static boolean verifyVorbisHeaderCapturePattern(int n2, ParsableByteArray parsableByteArray, boolean bl) throws ParserException {
        if (parsableByteArray.bytesLeft() < 7) {
            if (bl) {
                return false;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("too short header: ");
            stringBuilder.append(parsableByteArray.bytesLeft());
            throw new ParserException(stringBuilder.toString());
        }
        if (parsableByteArray.readUnsignedByte() != n2) {
            if (bl) {
                return false;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("expected header type ");
            stringBuilder.append(Integer.toHexString((int)n2));
            throw new ParserException(stringBuilder.toString());
        }
        if (parsableByteArray.readUnsignedByte() == 118 && parsableByteArray.readUnsignedByte() == 111 && parsableByteArray.readUnsignedByte() == 114 && parsableByteArray.readUnsignedByte() == 98 && parsableByteArray.readUnsignedByte() == 105 && parsableByteArray.readUnsignedByte() == 115) {
            return true;
        }
        if (bl) {
            return false;
        }
        throw new ParserException("expected characters 'vorbis'");
    }

    public static final class CodeBook {
        public final int dimensions;
        public final int entries;
        public final boolean isOrdered;
        public final long[] lengthMap;
        public final int lookupType;

        public CodeBook(int n2, int n3, long[] arrl, int n4, boolean bl) {
            this.dimensions = n2;
            this.entries = n3;
            this.lengthMap = arrl;
            this.lookupType = n4;
            this.isOrdered = bl;
        }
    }

    public static final class CommentHeader {
        public final String[] comments;
        public final int length;
        public final String vendor;

        public CommentHeader(String string2, String[] arrstring, int n2) {
            this.vendor = string2;
            this.comments = arrstring;
            this.length = n2;
        }
    }

    public static final class Mode {
        public final boolean blockFlag;
        public final int mapping;
        public final int transformType;
        public final int windowType;

        public Mode(boolean bl, int n2, int n3, int n4) {
            this.blockFlag = bl;
            this.windowType = n2;
            this.transformType = n3;
            this.mapping = n4;
        }
    }

    public static final class VorbisIdHeader {
        public final int bitrateMax;
        public final int bitrateMin;
        public final int bitrateNominal;
        public final int blockSize0;
        public final int blockSize1;
        public final int channels;
        public final byte[] data;
        public final boolean framingFlag;
        public final long sampleRate;
        public final long version;

        public VorbisIdHeader(long l2, int n2, long l3, int n3, int n4, int n5, int n6, int n7, boolean bl, byte[] arrby) {
            this.version = l2;
            this.channels = n2;
            this.sampleRate = l3;
            this.bitrateMax = n3;
            this.bitrateNominal = n4;
            this.bitrateMin = n5;
            this.blockSize0 = n6;
            this.blockSize1 = n7;
            this.framingFlag = bl;
            this.data = arrby;
        }

        public final int getApproximateBitrate() {
            int n2 = this.bitrateNominal;
            if (n2 == 0) {
                n2 = (this.bitrateMin + this.bitrateMax) / 2;
            }
            return n2;
        }
    }

}

