/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  com.mbridge.msdk.playercommon.exoplayer2.Format
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.Ac3Reader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.AdtsReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.DtsReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.DvbSubtitleReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.H262Reader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.H264Reader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.H265Reader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.Id3Reader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.LatmReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.MpegAudioReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SectionPayloadReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SectionReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SeiReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader$EsInfo
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader$Factory
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.Ac3Reader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.AdtsReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.DtsReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.DvbSubtitleReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.H262Reader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.H264Reader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.H265Reader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.Id3Reader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.LatmReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.MpegAudioReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PesReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SectionPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SectionReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SeiReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.SpliceInfoSectionReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DefaultTsPayloadReaderFactory
implements TsPayloadReader.Factory {
    private static final int DESCRIPTOR_TAG_CAPTION_SERVICE = 134;
    public static final int FLAG_ALLOW_NON_IDR_KEYFRAMES = 1;
    public static final int FLAG_DETECT_ACCESS_UNITS = 8;
    public static final int FLAG_IGNORE_AAC_STREAM = 2;
    public static final int FLAG_IGNORE_H264_STREAM = 4;
    public static final int FLAG_IGNORE_SPLICE_INFO_STREAM = 16;
    public static final int FLAG_OVERRIDE_CAPTION_DESCRIPTORS = 32;
    private final List<Format> closedCaptionFormats;
    private final int flags;

    public DefaultTsPayloadReaderFactory() {
        this(0);
    }

    public DefaultTsPayloadReaderFactory(int n2) {
        this(n2, (List<Format>)Collections.emptyList());
    }

    public DefaultTsPayloadReaderFactory(int n2, List<Format> list) {
        this.flags = n2;
        if (!this.isSet(32) && list.isEmpty()) {
            list = Collections.singletonList((Object)Format.createTextSampleFormat(null, (String)"application/cea-608", (int)0, null));
        }
        this.closedCaptionFormats = list;
    }

    private SeiReader buildSeiReader(TsPayloadReader.EsInfo esInfo) {
        if (this.isSet(32)) {
            return new SeiReader(this.closedCaptionFormats);
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(esInfo.descriptorBytes);
        ArrayList arrayList = this.closedCaptionFormats;
        while (parsableByteArray.bytesLeft() > 0) {
            int n2 = parsableByteArray.readUnsignedByte();
            int n3 = parsableByteArray.readUnsignedByte() + parsableByteArray.getPosition();
            if (n2 == 134) {
                arrayList = new ArrayList();
                int n4 = 31 & parsableByteArray.readUnsignedByte();
                for (int i2 = 0; i2 < n4; ++i2) {
                    int n5;
                    String string;
                    String string2 = parsableByteArray.readString(3);
                    int n6 = parsableByteArray.readUnsignedByte();
                    boolean bl = (n6 & 128) != 0;
                    if (bl) {
                        n5 = n6 & 63;
                        string = "application/cea-708";
                    } else {
                        string = "application/cea-608";
                        n5 = 1;
                    }
                    arrayList.add((Object)Format.createTextSampleFormat(null, (String)string, null, (int)-1, (int)0, (String)string2, (int)n5, null));
                    parsableByteArray.skipBytes(2);
                }
            }
            parsableByteArray.setPosition(n3);
        }
        return new SeiReader(arrayList);
    }

    private boolean isSet(int n2) {
        return (n2 & this.flags) != 0;
    }

    public final SparseArray<TsPayloadReader> createInitialPayloadReaders() {
        return new SparseArray();
    }

    public final TsPayloadReader createPayloadReader(int n2, TsPayloadReader.EsInfo esInfo) {
        if (n2 != 2) {
            if (n2 != 3 && n2 != 4) {
                if (n2 != 15) {
                    if (n2 != 17) {
                        if (n2 != 21) {
                            if (n2 != 27) {
                                if (n2 != 36) {
                                    if (n2 != 89) {
                                        if (n2 != 138) {
                                            if (n2 != 129) {
                                                if (n2 != 130) {
                                                    if (n2 != 134) {
                                                        if (n2 != 135) {
                                                            return null;
                                                        }
                                                    } else {
                                                        if (this.isSet(16)) {
                                                            return null;
                                                        }
                                                        return new SectionReader((SectionPayloadReader)new SpliceInfoSectionReader());
                                                    }
                                                }
                                            } else {
                                                return new PesReader((ElementaryStreamReader)new Ac3Reader(esInfo.language));
                                            }
                                        }
                                        return new PesReader((ElementaryStreamReader)new DtsReader(esInfo.language));
                                    }
                                    return new PesReader((ElementaryStreamReader)new DvbSubtitleReader(esInfo.dvbSubtitleInfos));
                                }
                                return new PesReader((ElementaryStreamReader)new H265Reader(this.buildSeiReader(esInfo)));
                            }
                            if (this.isSet(4)) {
                                return null;
                            }
                            return new PesReader((ElementaryStreamReader)new H264Reader(this.buildSeiReader(esInfo), this.isSet(1), this.isSet(8)));
                        }
                        return new PesReader((ElementaryStreamReader)new Id3Reader());
                    }
                    if (this.isSet(2)) {
                        return null;
                    }
                    return new PesReader((ElementaryStreamReader)new LatmReader(esInfo.language));
                }
                if (this.isSet(2)) {
                    return null;
                }
                return new PesReader((ElementaryStreamReader)new AdtsReader(false, esInfo.language));
            }
            return new PesReader((ElementaryStreamReader)new MpegAudioReader(esInfo.language));
        }
        return new PesReader((ElementaryStreamReader)new H262Reader());
    }

    public static @interface Flags {
    }

}

