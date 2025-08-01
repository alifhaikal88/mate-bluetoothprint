/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  android.util.Pair
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom$ContainerAtom
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom$LeafAtom
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.FixedSampleSizeRechunker
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.FixedSampleSizeRechunker$Results
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.MetadataUtil
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Track
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackEncryptionBox
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.CodecSpecificDataUtil
 *  com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.audio.Ac3Util;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.GaplessInfoHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.FixedSampleSizeRechunker;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.MetadataUtil;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Track;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.TrackSampleTable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.CodecSpecificDataUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig;
import com.mbridge.msdk.playercommon.exoplayer2.video.HevcConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 3;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_clcp;
    private static final int TYPE_meta;
    private static final int TYPE_sbtl;
    private static final int TYPE_soun;
    private static final int TYPE_subt;
    private static final int TYPE_text;
    private static final int TYPE_vide;

    static {
        TYPE_vide = Util.getIntegerCodeForString("vide");
        TYPE_soun = Util.getIntegerCodeForString("soun");
        TYPE_text = Util.getIntegerCodeForString("text");
        TYPE_sbtl = Util.getIntegerCodeForString("sbtl");
        TYPE_subt = Util.getIntegerCodeForString("subt");
        TYPE_clcp = Util.getIntegerCodeForString("clcp");
        TYPE_meta = Util.getIntegerCodeForString("meta");
    }

    private AtomParsers() {
    }

    private static boolean canApplyEditWithGaplessInfo(long[] arrl, long l2, long l3, long l4) {
        int n2 = arrl.length - 1;
        int n3 = Util.constrainValue(3, 0, n2);
        int n4 = Util.constrainValue(arrl.length - 3, 0, n2);
        return arrl[0] <= l3 && l3 < arrl[n3] && arrl[n4] < l4 && l4 <= l2;
    }

    private static int findEsdsPosition(ParsableByteArray parsableByteArray, int n2, int n3) {
        int n4 = parsableByteArray.getPosition();
        while (n4 - n2 < n3) {
            parsableByteArray.setPosition(n4);
            int n5 = parsableByteArray.readInt();
            boolean bl = n5 > 0;
            Assertions.checkArgument((boolean)bl, (Object)"childAtomSize should be positive");
            if (parsableByteArray.readInt() == Atom.TYPE_esds) {
                return n4;
            }
            n4 += n5;
        }
        return -1;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static void parseAudioSampleEntry(ParsableByteArray var0, int var1_1, int var2_2, int var3_3, int var4_4, String var5_5, boolean var6_6, DrmInitData var7_7, StsdData var8_8, int var9_9) throws ParserException {
        var10_10 = var2_2;
        var11_11 = var7_7;
        var0.setPosition(8 + (var10_10 + 8));
        if (var6_6) {
            var12_16 = var0.readUnsignedShort();
            var0.skipBytes(6);
        } else {
            var0.skipBytes(8);
            var12_16 = 0;
        }
        if (var12_16 != 0 && var12_16 != 1) {
            if (var12_16 != 2) return;
            var0.skipBytes(16);
            var15_17 = (int)Math.round((double)var0.readDouble());
            var16_18 = var0.readUnsignedIntToInt();
            var0.skipBytes(20);
        } else {
            var13_19 = var0.readUnsignedShort();
            var0.skipBytes(6);
            var14_20 = var0.readUnsignedFixedPoint1616();
            if (var12_16 == 1) {
                var0.skipBytes(16);
            }
            var15_17 = var14_20;
            var16_18 = var13_19;
        }
        var17_21 = var0.getPosition();
        var18_22 = Atom.TYPE_enca;
        var19_23 = var1_1;
        if (var19_23 == var18_22) {
            var53_24 = AtomParsers.parseSampleEntryEncryptionData(var0, var10_10, var3_3);
            if (var53_24 != null) {
                var19_23 = (Integer)var53_24.first;
                if (var11_11 == null) {
                    var11_12 = null;
                } else {
                    var11_13 = var11_11.copyWithSchemeType(((TrackEncryptionBox)var53_24.second).schemeType);
                }
                var8_8.trackEncryptionBoxes[var9_9] = (TrackEncryptionBox)var53_24.second;
            }
            var0.setPosition(var17_21);
        }
        var20_25 = var11_15;
        var21_26 = Atom.TYPE_ac_3;
        var22_27 = "audio/raw";
        var23_28 = var19_23 == var21_26 ? "audio/ac3" : (var19_23 == Atom.TYPE_ec_3 ? "audio/eac3" : (var19_23 == Atom.TYPE_dtsc ? "audio/vnd.dts" : (var19_23 != Atom.TYPE_dtsh && var19_23 != Atom.TYPE_dtsl ? (var19_23 == Atom.TYPE_dtse ? "audio/vnd.dts.hd;profile=lbr" : (var19_23 == Atom.TYPE_samr ? "audio/3gpp" : (var19_23 == Atom.TYPE_sawb ? "audio/amr-wb" : (var19_23 != Atom.TYPE_lpcm && var19_23 != Atom.TYPE_sowt ? (var19_23 == Atom.TYPE__mp3 ? "audio/mpeg" : (var19_23 == Atom.TYPE_alac ? "audio/alac" : null)) : var22_27)))) : "audio/vnd.dts.hd")));
        var24_29 = var23_28;
        var25_30 = var16_18;
        var26_31 = var15_17;
        var27_32 = var17_21;
        var28_33 = null;
        while (var27_32 - var10_10 < var3_3) {
            block15 : {
                block19 : {
                    block18 : {
                        block17 : {
                            block16 : {
                                var0.setPosition(var27_32);
                                var35_34 = var0.readInt();
                                var36_35 = var35_34 > 0;
                                Assertions.checkArgument((boolean)var36_35, (Object)"childAtomSize should be positive");
                                var37_36 = var0.readInt();
                                if (var37_36 == Atom.TYPE_esds || var6_6 && var37_36 == Atom.TYPE_wave) break block15;
                                if (var37_36 != Atom.TYPE_dac3) break block16;
                                var0.setPosition(var27_32 + 8);
                                var8_8.format = Ac3Util.parseAc3AnnexFFormat(var0, Integer.toString((int)var4_4), var5_5, (DrmInitData)var20_25);
                                break block17;
                            }
                            if (var37_36 != Atom.TYPE_dec3) break block18;
                            var0.setPosition(var27_32 + 8);
                            var8_8.format = Ac3Util.parseEAc3AnnexFFormat(var0, Integer.toString((int)var4_4), var5_5, (DrmInitData)var20_25);
                        }
                        var38_37 = var35_34;
                        var39_38 = var27_32;
                        var40_39 = var24_29;
                        var41_40 = var22_27;
                        var42_41 = var20_25;
                        ** GOTO lbl-1000
                    }
                    if (var37_36 != Atom.TYPE_ddts) break block19;
                    var49_48 = Integer.toString((int)var4_4);
                    var50_49 = var24_29;
                    var46_45 = var27_32;
                    var40_39 = var24_29;
                    var51_50 = var25_30;
                    var41_40 = var22_27;
                    var52_51 = var26_31;
                    var42_41 = var20_25;
                    var8_8.format = Format.createAudioSampleFormat((String)var49_48, (String)var50_49, null, (int)-1, (int)-1, (int)var51_50, (int)var52_51, null, (DrmInitData)var42_41, (int)0, (String)var5_5);
                    var38_37 = var35_34;
                    ** GOTO lbl-1000
                }
                var46_45 = var27_32;
                var40_39 = var24_29;
                var41_40 = var22_27;
                var42_41 = var20_25;
                var47_46 = Atom.TYPE_alac;
                var38_37 = var35_34;
                if (var37_36 == var47_46) {
                    var48_47 = new byte[var38_37];
                    var39_38 = var46_45;
                    var0.setPosition(var39_38);
                    var0.readBytes(var48_47, 0, var38_37);
                    var28_33 = var48_47;
                } else lbl-1000: // 2 sources:
                {
                    var39_38 = var46_45;
                }
                ** GOTO lbl-1000
            }
            var38_37 = var35_34;
            var39_38 = var27_32;
            var40_39 = var24_29;
            var41_40 = var22_27;
            var42_41 = var20_25;
            var43_42 = var37_36 == Atom.TYPE_esds ? var39_38 : AtomParsers.findEsdsPosition(var0, var39_38, var38_37);
            if (var43_42 != -1) {
                var44_43 = AtomParsers.parseEsdsFromParent(var0, var43_42);
                var24_29 = (String)var44_43.first;
                var28_33 = (byte[])var44_43.second;
                if ("audio/mp4a-latm".equals((Object)var24_29)) {
                    var45_44 = CodecSpecificDataUtil.parseAacAudioSpecificConfig((byte[])var28_33);
                    var26_31 = (Integer)var45_44.first;
                    var25_30 = (Integer)var45_44.second;
                }
            } else lbl-1000: // 4 sources:
            {
                var24_29 = var40_39;
            }
            var27_32 = var39_38 + var38_37;
            var10_10 = var2_2;
            var20_25 = var42_41;
            var22_27 = var41_40;
        }
        var29_52 = var24_29;
        var30_53 = var22_27;
        var31_54 = var20_25;
        if (var8_8.format != null) return;
        if (var29_52 == null) return;
        var32_55 = var30_53.equals((Object)var29_52) != false ? 2 : -1;
        var33_56 = Integer.toString((int)var4_4);
        var34_57 = var28_33 == null ? null : Collections.singletonList(var28_33);
        var8_8.format = Format.createAudioSampleFormat((String)var33_56, (String)var29_52, null, (int)-1, (int)-1, (int)var25_30, (int)var26_31, (int)var32_55, (List)var34_57, (DrmInitData)var31_54, (int)0, (String)var5_5);
    }

    static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int n2, int n3) {
        int n4 = n2 + 8;
        String string2 = null;
        Integer n5 = null;
        int n6 = -1;
        int n7 = 0;
        while (n4 - n2 < n3) {
            parsableByteArray.setPosition(n4);
            int n8 = parsableByteArray.readInt();
            int n9 = parsableByteArray.readInt();
            if (n9 == Atom.TYPE_frma) {
                n5 = parsableByteArray.readInt();
            } else if (n9 == Atom.TYPE_schm) {
                parsableByteArray.skipBytes(4);
                string2 = parsableByteArray.readString(4);
            } else if (n9 == Atom.TYPE_schi) {
                n6 = n4;
                n7 = n8;
            }
            n4 += n8;
        }
        if (!("cenc".equals(string2) || "cbc1".equals(string2) || "cens".equals(string2) || "cbcs".equals(string2))) {
            return null;
        }
        boolean bl = n5 != null;
        Assertions.checkArgument((boolean)bl, (Object)"frma atom is mandatory");
        boolean bl2 = n6 != -1;
        Assertions.checkArgument((boolean)bl2, (Object)"schi atom is mandatory");
        TrackEncryptionBox trackEncryptionBox = AtomParsers.parseSchiFromParent(parsableByteArray, n6, n7, string2);
        boolean bl3 = false;
        if (trackEncryptionBox != null) {
            bl3 = true;
        }
        Assertions.checkArgument((boolean)bl3, (Object)"tenc atom is mandatory");
        return Pair.create((Object)n5, (Object)trackEncryptionBox);
    }

    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtom;
        if (containerAtom != null && (leafAtom = containerAtom.getLeafAtomOfType(Atom.TYPE_elst)) != null) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            parsableByteArray.setPosition(8);
            int n2 = Atom.parseFullAtomVersion((int)parsableByteArray.readInt());
            int n3 = parsableByteArray.readUnsignedIntToInt();
            long[] arrl = new long[n3];
            long[] arrl2 = new long[n3];
            for (int i2 = 0; i2 < n3; ++i2) {
                long l2 = n2 == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
                arrl[i2] = l2;
                long l3 = n2 == 1 ? parsableByteArray.readLong() : (long)parsableByteArray.readInt();
                arrl2[i2] = l3;
                if (parsableByteArray.readShort() == 1) {
                    parsableByteArray.skipBytes(2);
                    continue;
                }
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            return Pair.create((Object)arrl, (Object)arrl2);
        }
        return Pair.create(null, null);
    }

    private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray parsableByteArray, int n2) {
        parsableByteArray.setPosition(4 + (n2 + 8));
        parsableByteArray.skipBytes(1);
        AtomParsers.parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int n3 = parsableByteArray.readUnsignedByte();
        if ((n3 & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((n3 & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((n3 & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        AtomParsers.parseExpandableClassSize(parsableByteArray);
        String string2 = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (!("audio/mpeg".equals((Object)string2) || "audio/vnd.dts".equals((Object)string2) || "audio/vnd.dts.hd".equals((Object)string2))) {
            parsableByteArray.skipBytes(12);
            parsableByteArray.skipBytes(1);
            int n4 = AtomParsers.parseExpandableClassSize(parsableByteArray);
            byte[] arrby = new byte[n4];
            parsableByteArray.readBytes(arrby, 0, n4);
            return Pair.create((Object)string2, (Object)arrby);
        }
        return Pair.create((Object)string2, null);
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int n2 = parsableByteArray.readUnsignedByte();
        int n3 = n2 & 127;
        while ((n2 & 128) == 128) {
            n2 = parsableByteArray.readUnsignedByte();
            n3 = n3 << 7 | n2 & 127;
        }
        return n3;
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        int n2 = parsableByteArray.readInt();
        if (n2 == TYPE_soun) {
            return 1;
        }
        if (n2 == TYPE_vide) {
            return 2;
        }
        if (n2 != TYPE_text && n2 != TYPE_sbtl && n2 != TYPE_subt && n2 != TYPE_clcp) {
            if (n2 == TYPE_meta) {
                return 4;
            }
            return -1;
        }
        return 3;
    }

    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int n2) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < n2) {
            Metadata.Entry entry = MetadataUtil.parseIlstElement((ParsableByteArray)parsableByteArray);
            if (entry == null) continue;
            arrayList.add((Object)entry);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata((List<? extends Metadata.Entry>)arrayList);
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray parsableByteArray) {
        int n2 = 8;
        parsableByteArray.setPosition(n2);
        int n3 = Atom.parseFullAtomVersion((int)parsableByteArray.readInt());
        int n4 = n3 == 0 ? 8 : 16;
        parsableByteArray.skipBytes(n4);
        long l2 = parsableByteArray.readUnsignedInt();
        if (n3 == 0) {
            n2 = 4;
        }
        parsableByteArray.skipBytes(n2);
        int n5 = parsableByteArray.readUnsignedShort();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append((char)(96 + (31 & n5 >> 10)));
        stringBuilder.append((char)(96 + (31 & n5 >> 5)));
        stringBuilder.append((char)(96 + (n5 & 31)));
        String string2 = stringBuilder.toString();
        return Pair.create((Object)l2, (Object)string2);
    }

    private static Metadata parseMetaAtom(ParsableByteArray parsableByteArray, int n2) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < n2) {
            int n3 = parsableByteArray.getPosition();
            int n4 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_ilst) {
                parsableByteArray.setPosition(n3);
                return AtomParsers.parseIlst(parsableByteArray, n3 + n4);
            }
            parsableByteArray.skipBytes(n4 - 8);
        }
        return null;
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray) {
        int n2 = 8;
        parsableByteArray.setPosition(n2);
        if (Atom.parseFullAtomVersion((int)parsableByteArray.readInt()) != 0) {
            n2 = 16;
        }
        parsableByteArray.skipBytes(n2);
        return parsableByteArray.readUnsignedInt();
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int n2) {
        parsableByteArray.setPosition(n2 + 8);
        int n3 = parsableByteArray.readUnsignedIntToInt();
        int n4 = parsableByteArray.readUnsignedIntToInt();
        return (float)n3 / (float)n4;
    }

    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int n2, int n3) {
        int n4 = n2 + 8;
        while (n4 - n2 < n3) {
            parsableByteArray.setPosition(n4);
            int n5 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_proj) {
                return Arrays.copyOfRange((byte[])parsableByteArray.data, (int)n4, (int)(n5 + n4));
            }
            n4 += n5;
        }
        return null;
    }

    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int n2, int n3) {
        int n4 = parsableByteArray.getPosition();
        while (n4 - n2 < n3) {
            Pair<Integer, TrackEncryptionBox> pair;
            parsableByteArray.setPosition(n4);
            int n5 = parsableByteArray.readInt();
            boolean bl = n5 > 0;
            Assertions.checkArgument((boolean)bl, (Object)"childAtomSize should be positive");
            if (parsableByteArray.readInt() == Atom.TYPE_sinf && (pair = AtomParsers.parseCommonEncryptionSinfFromParent(parsableByteArray, n4, n5)) != null) {
                return pair;
            }
            n4 += n5;
        }
        return null;
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int n2, int n3, String string2) {
        int n4 = n2 + 8;
        while (n4 - n2 < n3) {
            parsableByteArray.setPosition(n4);
            int n5 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_tenc) {
                int n6;
                int n7;
                int n8 = Atom.parseFullAtomVersion((int)parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (n8 == 0) {
                    parsableByteArray.skipBytes(1);
                    n7 = 0;
                    n6 = 0;
                } else {
                    int n9 = parsableByteArray.readUnsignedByte();
                    int n10 = (n9 & 240) >> 4;
                    n6 = n9 & 15;
                    n7 = n10;
                }
                boolean bl = parsableByteArray.readUnsignedByte() == 1;
                int n11 = parsableByteArray.readUnsignedByte();
                byte[] arrby = new byte[16];
                parsableByteArray.readBytes(arrby, 0, 16);
                byte[] arrby2 = null;
                if (bl) {
                    arrby2 = null;
                    if (n11 == 0) {
                        int n12 = parsableByteArray.readUnsignedByte();
                        arrby2 = new byte[n12];
                        parsableByteArray.readBytes(arrby2, 0, n12);
                    }
                }
                byte[] arrby3 = arrby2;
                TrackEncryptionBox trackEncryptionBox = new TrackEncryptionBox(bl, string2, n11, arrby, n7, n6, arrby3);
                return trackEncryptionBox;
            }
            n4 += n5;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        long[] arrl;
        Track track2;
        long l2;
        String string2;
        long[] arrl2;
        int[] arrn;
        int n2;
        int[] arrn2;
        int n3;
        long l3;
        block49 : {
            long l4;
            int n4;
            block45 : {
                long l5;
                block48 : {
                    block47 : {
                        String string3;
                        block46 : {
                            block41 : {
                                long[] arrl3;
                                int n5;
                                int[] arrn3;
                                long[] arrl4;
                                int[] arrn4;
                                block44 : {
                                    int n6;
                                    int n7;
                                    int n8;
                                    int n9;
                                    block43 : {
                                        int n10;
                                        block42 : {
                                            int n11;
                                            int n12;
                                            long l6;
                                            int n13;
                                            ParsableByteArray parsableByteArray;
                                            SampleSizeBox sampleSizeBox;
                                            ChunkIterator chunkIterator;
                                            int n14;
                                            int n15;
                                            int n16;
                                            ParsableByteArray parsableByteArray2;
                                            int n17;
                                            ParsableByteArray parsableByteArray3;
                                            block40 : {
                                                boolean bl;
                                                Atom.LeafAtom leafAtom = containerAtom.getLeafAtomOfType(Atom.TYPE_stsz);
                                                if (leafAtom != null) {
                                                    sampleSizeBox = new StszSampleSizeBox(leafAtom);
                                                } else {
                                                    Atom.LeafAtom leafAtom2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stz2);
                                                    if (leafAtom2 == null) {
                                                        ParserException parserException = new ParserException("Track has no sample table size information");
                                                        throw parserException;
                                                    }
                                                    sampleSizeBox = new Stz2SampleSizeBox(leafAtom2);
                                                }
                                                n3 = sampleSizeBox.getSampleCount();
                                                if (n3 == 0) {
                                                    return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], -9223372036854775807L);
                                                }
                                                Atom.LeafAtom leafAtom3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stco);
                                                if (leafAtom3 == null) {
                                                    leafAtom3 = containerAtom.getLeafAtomOfType(Atom.TYPE_co64);
                                                    bl = true;
                                                } else {
                                                    bl = false;
                                                }
                                                ParsableByteArray parsableByteArray4 = leafAtom3.data;
                                                ParsableByteArray parsableByteArray5 = containerAtom.getLeafAtomOfType((int)Atom.TYPE_stsc).data;
                                                parsableByteArray3 = containerAtom.getLeafAtomOfType((int)Atom.TYPE_stts).data;
                                                Atom.LeafAtom leafAtom4 = containerAtom.getLeafAtomOfType(Atom.TYPE_stss);
                                                ParsableByteArray parsableByteArray6 = leafAtom4 != null ? leafAtom4.data : null;
                                                Atom.LeafAtom leafAtom5 = containerAtom.getLeafAtomOfType(Atom.TYPE_ctts);
                                                parsableByteArray2 = leafAtom5 != null ? leafAtom5.data : null;
                                                chunkIterator = new ChunkIterator(parsableByteArray5, parsableByteArray4, bl);
                                                parsableByteArray3.setPosition(12);
                                                n15 = parsableByteArray3.readUnsignedIntToInt() - 1;
                                                n14 = parsableByteArray3.readUnsignedIntToInt();
                                                n17 = parsableByteArray3.readUnsignedIntToInt();
                                                if (parsableByteArray2 != null) {
                                                    parsableByteArray2.setPosition(12);
                                                    n12 = parsableByteArray2.readUnsignedIntToInt();
                                                } else {
                                                    n12 = 0;
                                                }
                                                n13 = -1;
                                                if (parsableByteArray6 != null) {
                                                    parsableByteArray6.setPosition(12);
                                                    n11 = parsableByteArray6.readUnsignedIntToInt();
                                                    parsableByteArray = null;
                                                    if (n11 > 0) {
                                                        n13 = -1 + parsableByteArray6.readUnsignedIntToInt();
                                                        parsableByteArray = parsableByteArray6;
                                                    }
                                                } else {
                                                    parsableByteArray = parsableByteArray6;
                                                    n11 = 0;
                                                }
                                                boolean bl2 = sampleSizeBox.isFixedSampleSize() && "audio/raw".equals((Object)track.format.sampleMimeType) && n15 == 0 && n12 == 0 && n11 == 0;
                                                l2 = 0L;
                                                if (!bl2) break block40;
                                                track2 = track;
                                                string3 = TAG;
                                                long[] arrl5 = new long[chunkIterator.length];
                                                int[] arrn5 = new int[chunkIterator.length];
                                                while (chunkIterator.moveNext()) {
                                                    arrl5[chunkIterator.index] = chunkIterator.offset;
                                                    arrn5[chunkIterator.index] = chunkIterator.numSamples;
                                                }
                                                FixedSampleSizeRechunker.Results results = FixedSampleSizeRechunker.rechunk((int)Util.getPcmFrameSize(track2.format.pcmEncoding, track2.format.channelCount), (long[])arrl5, (int[])arrn5, (long)n17);
                                                arrl = results.offsets;
                                                arrn = results.sizes;
                                                n4 = results.maximumSize;
                                                long[] arrl6 = results.timestamps;
                                                int[] arrn6 = results.flags;
                                                long l7 = results.duration;
                                                arrl2 = arrl6;
                                                arrn2 = arrn6;
                                                l5 = l7;
                                                break block41;
                                            }
                                            long[] arrl7 = new long[n3];
                                            arrn3 = new int[n3];
                                            int n18 = n11;
                                            arrl4 = new long[n3];
                                            arrn4 = new int[n3];
                                            int n19 = n17;
                                            long l8 = l6 = l2;
                                            int n20 = n15;
                                            n5 = 0;
                                            int n21 = 0;
                                            int n22 = 0;
                                            n10 = 0;
                                            n6 = n18;
                                            int n23 = n13;
                                            int n24 = n12;
                                            int n25 = n14;
                                            for (int i2 = 0; i2 < n3; l8 += (long)n16, --n10, ++i2) {
                                                while (n10 == 0) {
                                                    Assertions.checkState((boolean)chunkIterator.moveNext());
                                                    int n26 = n20;
                                                    int n27 = n25;
                                                    l8 = chunkIterator.offset;
                                                    n10 = chunkIterator.numSamples;
                                                    n20 = n26;
                                                    n25 = n27;
                                                }
                                                int n28 = n20;
                                                int n29 = n25;
                                                if (parsableByteArray2 != null) {
                                                    while (n21 == 0 && n24 > 0) {
                                                        n21 = parsableByteArray2.readUnsignedIntToInt();
                                                        n22 = parsableByteArray2.readInt();
                                                        --n24;
                                                    }
                                                    --n21;
                                                }
                                                int n30 = n22;
                                                arrl7[i2] = l8;
                                                arrn3[i2] = sampleSizeBox.readNextSampleSize();
                                                if (arrn3[i2] > n5) {
                                                    n5 = arrn3[i2];
                                                }
                                                SampleSizeBox sampleSizeBox2 = sampleSizeBox;
                                                long[] arrl8 = arrl7;
                                                arrl4[i2] = l6 + (long)n30;
                                                int n31 = parsableByteArray == null ? 1 : 0;
                                                arrn4[i2] = n31;
                                                if (i2 == n23) {
                                                    arrn4[i2] = 1;
                                                    if (--n6 > 0) {
                                                        n23 = parsableByteArray.readUnsignedIntToInt() - 1;
                                                    }
                                                }
                                                l6 += (long)n19;
                                                int n32 = n29 - 1;
                                                if (n32 == 0 && n28 > 0) {
                                                    int n33 = parsableByteArray3.readUnsignedIntToInt();
                                                    int n34 = parsableByteArray3.readInt();
                                                    n32 = n33;
                                                    n19 = n34;
                                                }
                                                n16 = arrn3[i2];
                                                int n35 = n32;
                                                sampleSizeBox = sampleSizeBox2;
                                                arrl7 = arrl8;
                                                n25 = n35;
                                                n22 = n30;
                                                n20 = --n28;
                                            }
                                            n7 = n20;
                                            n9 = n25;
                                            int n36 = n22;
                                            arrl3 = arrl7;
                                            l5 = l6 + (long)n36;
                                            boolean bl = n21 == 0;
                                            Assertions.checkArgument((boolean)bl);
                                            while (n24 > 0) {
                                                boolean bl3 = parsableByteArray2.readUnsignedIntToInt() == 0;
                                                Assertions.checkArgument((boolean)bl3);
                                                parsableByteArray2.readInt();
                                                --n24;
                                            }
                                            if (n6 != 0 || n9 != 0) break block42;
                                            n8 = n10;
                                            if (n8 != 0 || n7 != 0) break block43;
                                            track2 = track;
                                            string3 = TAG;
                                            break block44;
                                        }
                                        n8 = n10;
                                    }
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Inconsistent stbl box for track ");
                                    track2 = track;
                                    stringBuilder.append(track2.id);
                                    stringBuilder.append(": remainingSynchronizationSamples ");
                                    stringBuilder.append(n6);
                                    stringBuilder.append(", remainingSamplesAtTimestampDelta ");
                                    stringBuilder.append(n9);
                                    stringBuilder.append(", remainingSamplesInChunk ");
                                    stringBuilder.append(n8);
                                    stringBuilder.append(", remainingTimestampDeltaChanges ");
                                    stringBuilder.append(n7);
                                    String string4 = stringBuilder.toString();
                                    string3 = TAG;
                                    Log.w((String)string3, (String)string4);
                                }
                                arrl2 = arrl4;
                                arrn = arrn3;
                                arrn2 = arrn4;
                                n4 = n5;
                                arrl = arrl3;
                            }
                            long l9 = track2.timescale;
                            l4 = Util.scaleLargeTimestamp(l5, 1000000L, l9);
                            if (track2.editListDurations == null || gaplessInfoHolder.hasGaplessInfo()) break block45;
                            if (track2.editListDurations.length != 1 || track2.type != 1 || arrl2.length < 2) break block46;
                            long l10 = track2.editListMediaTimes[0];
                            long l11 = l10 + Util.scaleLargeTimestamp(track2.editListDurations[0], track2.timescale, track2.movieTimescale);
                            long[] arrl9 = arrl2;
                            long l12 = l5;
                            string2 = string3;
                            if (!AtomParsers.canApplyEditWithGaplessInfo(arrl9, l12, l10, l11)) break block47;
                            long l13 = l5 - l11;
                            long l14 = Util.scaleLargeTimestamp(l10 - arrl2[0], track2.format.sampleRate, track2.timescale);
                            long l15 = track2.format.sampleRate;
                            long l16 = track2.timescale;
                            n2 = n4;
                            long l17 = Util.scaleLargeTimestamp(l13, l15, l16);
                            if ((l14 != l2 || l17 != l2) && l14 <= Integer.MAX_VALUE && l17 <= Integer.MAX_VALUE) {
                                gaplessInfoHolder.encoderDelay = (int)l14;
                                gaplessInfoHolder.encoderPadding = (int)l17;
                                Util.scaleLargeTimestampsInPlace(arrl2, 1000000L, track2.timescale);
                                return new TrackSampleTable(track, arrl, arrn, n2, arrl2, arrn2, l4);
                            }
                            break block48;
                        }
                        string2 = string3;
                    }
                    n2 = n4;
                }
                if (track2.editListDurations.length == 1 && track2.editListDurations[0] == l2) {
                    long l18 = track2.editListMediaTimes[0];
                    int n37 = 0;
                    do {
                        if (n37 >= arrl2.length) {
                            long l19 = Util.scaleLargeTimestamp(l5 - l18, 1000000L, track2.timescale);
                            return new TrackSampleTable(track, arrl, arrn, n2, arrl2, arrn2, l19);
                        }
                        arrl2[n37] = Util.scaleLargeTimestamp(arrl2[n37] - l18, 1000000L, track2.timescale);
                        ++n37;
                    } while (true);
                }
                break block49;
            }
            long[] arrl10 = arrl;
            int[] arrn7 = arrn;
            int n38 = n4;
            Util.scaleLargeTimestampsInPlace(arrl2, 1000000L, track2.timescale);
            return new TrackSampleTable(track, arrl10, arrn7, n38, arrl2, arrn2, l4);
        }
        boolean bl = track2.type == 1;
        boolean bl4 = false;
        int n39 = 0;
        int n40 = 0;
        int n41 = 0;
        do {
            int[] arrn8;
            long[] arrl11;
            int n42 = track2.editListDurations.length;
            l3 = -1L;
            if (n40 >= n42) break;
            long l20 = track2.editListMediaTimes[n40];
            if (l20 != l3) {
                long l21 = track2.editListDurations[n40];
                long l22 = track2.timescale;
                arrl11 = arrl;
                arrn8 = arrn;
                long l23 = Util.scaleLargeTimestamp(l21, l22, track2.movieTimescale);
                int n43 = Util.binarySearchCeil(arrl2, l20, true, true);
                int n44 = Util.binarySearchCeil(arrl2, l20 + l23, bl, false);
                n39 += n44 - n43;
                boolean bl5 = n41 != n43;
                bl4 |= bl5;
                n41 = n44;
            } else {
                arrl11 = arrl;
                arrn8 = arrn;
            }
            ++n40;
            arrl = arrl11;
            arrn = arrn8;
        } while (true);
        long[] arrl12 = arrl;
        int[] arrn9 = arrn;
        boolean bl6 = n39 != n3;
        boolean bl7 = bl4 | bl6;
        long[] arrl13 = bl7 ? new long[n39] : arrl12;
        int[] arrn10 = bl7 ? new int[n39] : arrn9;
        if (bl7) {
            n2 = 0;
        }
        int[] arrn11 = bl7 ? new int[n39] : arrn2;
        long[] arrl14 = new long[n39];
        int n45 = 0;
        int n46 = 0;
        do {
            long[] arrl15;
            int[] arrn12;
            int n47;
            String string5;
            boolean bl8;
            if (n45 >= track2.editListDurations.length) {
                long l24 = track2.timescale;
                long l25 = Util.scaleLargeTimestamp(l2, 1000000L, l24);
                return new TrackSampleTable(track, arrl13, arrn10, n2, arrl14, arrn11, l25);
            }
            long l26 = track2.editListMediaTimes[n45];
            long l27 = track2.editListDurations[n45];
            if (l26 != l3) {
                String string6;
                long l28 = track2.timescale;
                arrl15 = arrl14;
                n47 = n45;
                long l29 = l26 + Util.scaleLargeTimestamp(l27, l28, track2.movieTimescale);
                int n48 = Util.binarySearchCeil(arrl2, l26, true, true);
                int n49 = Util.binarySearchCeil(arrl2, l29, bl, false);
                if (bl7) {
                    int n50 = n49 - n48;
                    System.arraycopy((Object)arrl12, (int)n48, (Object)arrl13, (int)n46, (int)n50);
                    arrn12 = arrn9;
                    System.arraycopy((Object)arrn12, (int)n48, (Object)arrn10, (int)n46, (int)n50);
                    System.arraycopy((Object)arrn2, (int)n48, (Object)arrn11, (int)n46, (int)n50);
                } else {
                    arrn12 = arrn9;
                }
                if (n48 < n49) {
                    if ((1 & arrn11[n46]) == 0) {
                        Log.w((String)string2, (String)"Ignoring edit list: edit does not start with a sync sample.");
                        throw new UnhandledEditListException();
                    }
                    string6 = string2;
                } else {
                    string6 = string2;
                }
                bl8 = bl;
                int n51 = n2;
                while (n48 < n49) {
                    int n52 = n49;
                    String string7 = string6;
                    long l30 = track2.movieTimescale;
                    long l31 = Util.scaleLargeTimestamp(l2, 1000000L, l30);
                    long l32 = arrl2[n48] - l26;
                    long l33 = l26;
                    arrl15[n46] = l31 + Util.scaleLargeTimestamp(l32, 1000000L, track2.timescale);
                    if (bl7 && arrn10[n46] > n51) {
                        n51 = arrn12[n48];
                    }
                    ++n46;
                    ++n48;
                    n49 = n52;
                    l26 = l33;
                    string6 = string7;
                }
                string5 = string6;
                n2 = n51;
            } else {
                string5 = string2;
                arrl15 = arrl14;
                n47 = n45;
                arrn12 = arrn9;
                bl8 = bl;
            }
            l2 += l27;
            n45 = n47 + 1;
            arrl14 = arrl15;
            bl = bl8;
            string2 = string5;
            arrn9 = arrn12;
            l3 = -1L;
        } while (true);
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int n2, int n3, String string2, DrmInitData drmInitData, boolean bl) throws ParserException {
        parsableByteArray.setPosition(12);
        int n4 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(n4);
        for (int i2 = 0; i2 < n4; ++i2) {
            int n5 = parsableByteArray.getPosition();
            int n6 = parsableByteArray.readInt();
            boolean bl2 = n6 > 0;
            Assertions.checkArgument((boolean)bl2, (Object)"childAtomSize should be positive");
            int n7 = parsableByteArray.readInt();
            if (n7 != Atom.TYPE_avc1 && n7 != Atom.TYPE_avc3 && n7 != Atom.TYPE_encv && n7 != Atom.TYPE_mp4v && n7 != Atom.TYPE_hvc1 && n7 != Atom.TYPE_hev1 && n7 != Atom.TYPE_s263 && n7 != Atom.TYPE_vp08 && n7 != Atom.TYPE_vp09) {
                if (n7 != Atom.TYPE_mp4a && n7 != Atom.TYPE_enca && n7 != Atom.TYPE_ac_3 && n7 != Atom.TYPE_ec_3 && n7 != Atom.TYPE_dtsc && n7 != Atom.TYPE_dtse && n7 != Atom.TYPE_dtsh && n7 != Atom.TYPE_dtsl && n7 != Atom.TYPE_samr && n7 != Atom.TYPE_sawb && n7 != Atom.TYPE_lpcm && n7 != Atom.TYPE_sowt && n7 != Atom.TYPE__mp3 && n7 != Atom.TYPE_alac) {
                    if (n7 != Atom.TYPE_TTML && n7 != Atom.TYPE_tx3g && n7 != Atom.TYPE_wvtt && n7 != Atom.TYPE_stpp && n7 != Atom.TYPE_c608) {
                        if (n7 == Atom.TYPE_camm) {
                            stsdData.format = Format.createSampleFormat((String)Integer.toString((int)n2), (String)"application/x-camera-motion", null, (int)-1, null);
                        }
                    } else {
                        AtomParsers.parseTextSampleEntry(parsableByteArray, n7, n5, n6, n2, string2, stsdData);
                    }
                } else {
                    AtomParsers.parseAudioSampleEntry(parsableByteArray, n7, n5, n6, n2, string2, bl, drmInitData, stsdData, i2);
                }
            } else {
                AtomParsers.parseVideoSampleEntry(parsableByteArray, n7, n5, n6, n2, n3, drmInitData, stsdData, i2);
            }
            parsableByteArray.setPosition(n5 + n6);
        }
        return stsdData;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int n2, int n3, int n4, int n5, String string2, StsdData stsdData) throws ParserException {
        parsableByteArray.setPosition(8 + (n3 + 8));
        int n6 = Atom.TYPE_TTML;
        String string3 = "application/ttml+xml";
        long l2 = Long.MAX_VALUE;
        List list = null;
        if (n2 != n6) {
            if (n2 == Atom.TYPE_tx3g) {
                int n7 = -8 + (n4 - 8);
                byte[] arrby = new byte[n7];
                parsableByteArray.readBytes(arrby, 0, n7);
                list = Collections.singletonList((Object)arrby);
                string3 = "application/x-quicktime-tx3g";
            } else if (n2 == Atom.TYPE_wvtt) {
                string3 = "application/x-mp4-vtt";
                list = null;
            } else if (n2 == Atom.TYPE_stpp) {
                l2 = 0L;
                list = null;
            } else {
                if (n2 != Atom.TYPE_c608) {
                    IllegalStateException illegalStateException = new IllegalStateException();
                    throw illegalStateException;
                }
                stsdData.requiredSampleTransformation = 1;
                string3 = "application/x-mp4-cea-608";
                list = null;
            }
        }
        String string4 = string3;
        List list2 = list;
        long l3 = l2;
        stsdData.format = Format.createTextSampleFormat((String)Integer.toString((int)n5), (String)string4, null, (int)-1, (int)0, (String)string2, (int)-1, null, (long)l3, list2);
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        int n2;
        boolean bl;
        int n3;
        int n4;
        int n5;
        block13 : {
            n3 = 8;
            parsableByteArray.setPosition(n3);
            n2 = Atom.parseFullAtomVersion((int)parsableByteArray.readInt());
            int n6 = n2 == 0 ? 8 : 16;
            parsableByteArray.skipBytes(n6);
            n4 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            int n7 = parsableByteArray.getPosition();
            if (n2 == 0) {
                n3 = 4;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                if (parsableByteArray.data[n7 + i2] == -1) continue;
                bl = false;
                break block13;
            }
            bl = true;
        }
        long l2 = -9223372036854775807L;
        if (bl) {
            parsableByteArray.skipBytes(n3);
        } else {
            long l3 = n2 == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
            if (l3 != 0L) {
                l2 = l3;
            }
        }
        parsableByteArray.skipBytes(16);
        int n8 = parsableByteArray.readInt();
        int n9 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int n10 = parsableByteArray.readInt();
        int n11 = parsableByteArray.readInt();
        if (n8 == 0 && n9 == 65536 && n10 == -65536 && n11 == 0) {
            n5 = 90;
        } else if (n8 == 0 && n9 == -65536 && n10 == 65536 && n11 == 0) {
            n5 = 270;
        } else {
            n5 = 0;
            if (n8 == -65536) {
                n5 = 0;
                if (n9 == 0) {
                    n5 = 0;
                    if (n10 == 0) {
                        n5 = 0;
                        if (n11 == -65536) {
                            n5 = 180;
                        }
                    }
                }
            }
        }
        return new TkhdData(n4, l2, n5);
    }

    public static Track parseTrak(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long l2, DrmInitData drmInitData, boolean bl, boolean bl2) throws ParserException {
        long l3;
        Atom.LeafAtom leafAtom2;
        long[] arrl;
        long[] arrl2;
        Atom.ContainerAtom containerAtom2 = containerAtom.getContainerAtomOfType(Atom.TYPE_mdia);
        int n2 = AtomParsers.parseHdlr(containerAtom2.getLeafAtomOfType((int)Atom.TYPE_hdlr).data);
        if (n2 == -1) {
            return null;
        }
        TkhdData tkhdData = AtomParsers.parseTkhd(containerAtom.getLeafAtomOfType((int)Atom.TYPE_tkhd).data);
        long l4 = -9223372036854775807L;
        if (l2 == l4) {
            long l5 = tkhdData.duration;
            leafAtom2 = leafAtom;
            l3 = l5;
        } else {
            leafAtom2 = leafAtom;
            l3 = l2;
        }
        long l6 = AtomParsers.parseMvhd(leafAtom2.data);
        if (l3 != l4) {
            l4 = Util.scaleLargeTimestamp(l3, 1000000L, l6);
        }
        long l7 = l4;
        Atom.ContainerAtom containerAtom3 = containerAtom2.getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl);
        Pair<Long, String> pair = AtomParsers.parseMdhd(containerAtom2.getLeafAtomOfType((int)Atom.TYPE_mdhd).data);
        StsdData stsdData = AtomParsers.parseStsd(containerAtom3.getLeafAtomOfType((int)Atom.TYPE_stsd).data, tkhdData.id, tkhdData.rotationDegrees, (String)pair.second, drmInitData, bl2);
        if (!bl) {
            Pair<long[], long[]> pair2 = AtomParsers.parseEdts(containerAtom.getContainerAtomOfType(Atom.TYPE_edts));
            long[] arrl3 = (long[])pair2.first;
            arrl = (long[])pair2.second;
            arrl2 = arrl3;
        } else {
            arrl2 = null;
            arrl = null;
        }
        if (stsdData.format == null) {
            return null;
        }
        Track track = new Track(tkhdData.id, n2, ((Long)pair.first).longValue(), l6, l7, stsdData.format, stsdData.requiredSampleTransformation, stsdData.trackEncryptionBoxes, stsdData.nalUnitLengthFieldLength, arrl2, arrl);
        return track;
    }

    public static Metadata parseUdta(Atom.LeafAtom leafAtom, boolean bl) {
        if (bl) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        while (parsableByteArray.bytesLeft() >= 8) {
            int n2 = parsableByteArray.getPosition();
            int n3 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_meta) {
                parsableByteArray.setPosition(n2);
                return AtomParsers.parseMetaAtom(parsableByteArray, n2 + n3);
            }
            parsableByteArray.skipBytes(n3 - 8);
        }
        return null;
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int n2, int n3, int n4, int n5, int n6, DrmInitData drmInitData, StsdData stsdData, int n7) throws ParserException {
        DrmInitData drmInitData2 = drmInitData;
        parsableByteArray.setPosition(8 + (n3 + 8));
        parsableByteArray.skipBytes(16);
        int n8 = parsableByteArray.readUnsignedShort();
        int n9 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int n10 = parsableByteArray.getPosition();
        int n11 = Atom.TYPE_encv;
        String string2 = null;
        int n12 = n2;
        if (n12 == n11) {
            Pair<Integer, TrackEncryptionBox> pair = AtomParsers.parseSampleEntryEncryptionData(parsableByteArray, n3, n4);
            if (pair != null) {
                n12 = (Integer)pair.first;
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.copyWithSchemeType(((TrackEncryptionBox)pair.second).schemeType);
                stsdData.trackEncryptionBoxes[n7] = (TrackEncryptionBox)pair.second;
            }
            parsableByteArray.setPosition(n10);
        }
        DrmInitData drmInitData3 = drmInitData2;
        List list = null;
        byte[] arrby = null;
        boolean bl = false;
        float f2 = 1.0f;
        int n13 = -1;
        while (n10 - n3 < n4) {
            parsableByteArray.setPosition(n10);
            int n14 = parsableByteArray.getPosition();
            int n15 = parsableByteArray.readInt();
            if (n15 == 0 && parsableByteArray.getPosition() - n3 == n4) break;
            boolean bl2 = n15 > 0;
            Assertions.checkArgument((boolean)bl2, (Object)"childAtomSize should be positive");
            int n16 = parsableByteArray.readInt();
            if (n16 == Atom.TYPE_avcC) {
                boolean bl3 = string2 == null;
                Assertions.checkState((boolean)bl3);
                parsableByteArray.setPosition(n14 + 8);
                AvcConfig avcConfig = AvcConfig.parse((ParsableByteArray)parsableByteArray);
                list = avcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!bl) {
                    f2 = avcConfig.pixelWidthAspectRatio;
                }
                string2 = "video/avc";
            } else if (n16 == Atom.TYPE_hvcC) {
                boolean bl4 = string2 == null;
                Assertions.checkState((boolean)bl4);
                parsableByteArray.setPosition(n14 + 8);
                HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                list = hevcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                string2 = "video/hevc";
            } else if (n16 == Atom.TYPE_vpcC) {
                boolean bl5 = string2 == null;
                Assertions.checkState((boolean)bl5);
                String string3 = n12 == Atom.TYPE_vp08 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                string2 = string3;
            } else if (n16 == Atom.TYPE_d263) {
                boolean bl6 = string2 == null;
                Assertions.checkState((boolean)bl6);
                string2 = "video/3gpp";
            } else if (n16 == Atom.TYPE_esds) {
                boolean bl7 = string2 == null;
                Assertions.checkState((boolean)bl7);
                Pair<String, byte[]> pair = AtomParsers.parseEsdsFromParent(parsableByteArray, n14);
                string2 = (String)pair.first;
                list = Collections.singletonList((Object)pair.second);
            } else if (n16 == Atom.TYPE_pasp) {
                f2 = AtomParsers.parsePaspFromParent(parsableByteArray, n14);
                bl = true;
            } else if (n16 == Atom.TYPE_sv3d) {
                arrby = AtomParsers.parseProjFromParent(parsableByteArray, n14, n15);
            } else if (n16 == Atom.TYPE_st3d) {
                int n17 = parsableByteArray.readUnsignedByte();
                parsableByteArray.skipBytes(3);
                if (n17 == 0) {
                    int n18 = parsableByteArray.readUnsignedByte();
                    if (n18 != 0) {
                        if (n18 != 1) {
                            if (n18 != 2) {
                                if (n18 == 3) {
                                    n13 = 3;
                                }
                            } else {
                                n13 = 2;
                            }
                        } else {
                            n13 = 1;
                        }
                    } else {
                        n13 = 0;
                    }
                }
            }
            n10 += n15;
        }
        if (string2 == null) {
            return;
        }
        stsdData.format = Format.createVideoSampleFormat((String)Integer.toString((int)n5), string2, null, (int)-1, (int)-1, (int)n8, (int)n9, (float)-1.0f, list, (int)n6, (float)f2, arrby, (int)n13, null, (DrmInitData)drmInitData3);
    }

    private static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean bl) {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = bl;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            boolean bl2 = parsableByteArray.readInt();
            boolean bl3 = true;
            if (bl2 != bl3) {
                bl3 = false;
            }
            Assertions.checkState((boolean)bl3, (Object)"first_chunk must be 1");
            this.index = -1;
        }

        public final boolean moveNext() {
            int n2;
            this.index = n2 = 1 + this.index;
            if (n2 == this.length) {
                return false;
            }
            long l2 = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            this.offset = l2;
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                int n3;
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                this.remainingSamplesPerChunkChanges = n3 = this.remainingSamplesPerChunkChanges - 1;
                int n4 = n3 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
                this.nextSamplesPerChunkChangeIndex = n4;
            }
            return true;
        }
    }

    private static interface SampleSizeBox {
        public int getSampleCount();

        public boolean isFixedSampleSize();

        public int readNextSampleSize();
    }

    private static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int n2) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[n2];
            this.requiredSampleTransformation = 0;
        }
    }

    static final class StszSampleSizeBox
    implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray;
            this.data = parsableByteArray = leafAtom.data;
            parsableByteArray.setPosition(12);
            this.fixedSampleSize = parsableByteArray.readUnsignedIntToInt();
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override
        public final int getSampleCount() {
            return this.sampleCount;
        }

        @Override
        public final boolean isFixedSampleSize() {
            return this.fixedSampleSize != 0;
        }

        @Override
        public final int readNextSampleSize() {
            int n2 = this.fixedSampleSize;
            if (n2 == 0) {
                n2 = this.data.readUnsignedIntToInt();
            }
            return n2;
        }
    }

    static final class Stz2SampleSizeBox
    implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray;
            this.data = parsableByteArray = leafAtom.data;
            parsableByteArray.setPosition(12);
            this.fieldSize = 255 & parsableByteArray.readUnsignedIntToInt();
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override
        public final int getSampleCount() {
            return this.sampleCount;
        }

        @Override
        public final boolean isFixedSampleSize() {
            return false;
        }

        @Override
        public final int readNextSampleSize() {
            int n2 = this.fieldSize;
            if (n2 == 8) {
                return this.data.readUnsignedByte();
            }
            if (n2 == 16) {
                return this.data.readUnsignedShort();
            }
            int n3 = this.sampleIndex;
            this.sampleIndex = n3 + 1;
            if (n3 % 2 == 0) {
                int n4;
                this.currentByte = n4 = this.data.readUnsignedByte();
                return (n4 & 240) >> 4;
            }
            return 15 & this.currentByte;
        }
    }

    private static final class TkhdData {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int n2, long l2, int n3) {
            this.id = n2;
            this.duration = l2;
            this.rotationDegrees = n3;
        }
    }

    public static final class UnhandledEditListException
    extends ParserException {
    }

}

