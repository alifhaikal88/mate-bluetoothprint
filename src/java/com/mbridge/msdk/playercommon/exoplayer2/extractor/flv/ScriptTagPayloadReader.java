/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Date
 *  java.util.HashMap
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.flv;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.flv.TagPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

final class ScriptTagPayloadReader
extends TagPayloadReader {
    private static final int AMF_TYPE_BOOLEAN = 1;
    private static final int AMF_TYPE_DATE = 11;
    private static final int AMF_TYPE_ECMA_ARRAY = 8;
    private static final int AMF_TYPE_END_MARKER = 9;
    private static final int AMF_TYPE_NUMBER = 0;
    private static final int AMF_TYPE_OBJECT = 3;
    private static final int AMF_TYPE_STRICT_ARRAY = 10;
    private static final int AMF_TYPE_STRING = 2;
    private static final String KEY_DURATION = "duration";
    private static final String NAME_METADATA = "onMetaData";
    private long durationUs = -9223372036854775807L;

    public ScriptTagPayloadReader() {
        super(null);
    }

    private static Boolean readAmfBoolean(ParsableByteArray parsableByteArray) {
        int n;
        int n2 = parsableByteArray.readUnsignedByte();
        if (n2 != (n = 1)) {
            n = 0;
        }
        return (boolean)n;
    }

    private static Object readAmfData(ParsableByteArray parsableByteArray, int n) {
        if (n != 0) {
            if (n != 1) {
                if (n != 2) {
                    if (n != 3) {
                        if (n != 8) {
                            if (n != 10) {
                                if (n != 11) {
                                    return null;
                                }
                                return ScriptTagPayloadReader.readAmfDate(parsableByteArray);
                            }
                            return ScriptTagPayloadReader.readAmfStrictArray(parsableByteArray);
                        }
                        return ScriptTagPayloadReader.readAmfEcmaArray(parsableByteArray);
                    }
                    return ScriptTagPayloadReader.readAmfObject(parsableByteArray);
                }
                return ScriptTagPayloadReader.readAmfString(parsableByteArray);
            }
            return ScriptTagPayloadReader.readAmfBoolean(parsableByteArray);
        }
        return ScriptTagPayloadReader.readAmfDouble(parsableByteArray);
    }

    private static Date readAmfDate(ParsableByteArray parsableByteArray) {
        Date date = new Date((long)ScriptTagPayloadReader.readAmfDouble(parsableByteArray).doubleValue());
        parsableByteArray.skipBytes(2);
        return date;
    }

    private static Double readAmfDouble(ParsableByteArray parsableByteArray) {
        return Double.longBitsToDouble((long)parsableByteArray.readLong());
    }

    private static HashMap<String, Object> readAmfEcmaArray(ParsableByteArray parsableByteArray) {
        int n = parsableByteArray.readUnsignedIntToInt();
        HashMap hashMap = new HashMap(n);
        for (int i = 0; i < n; ++i) {
            hashMap.put((Object)ScriptTagPayloadReader.readAmfString(parsableByteArray), ScriptTagPayloadReader.readAmfData(parsableByteArray, ScriptTagPayloadReader.readAmfType(parsableByteArray)));
        }
        return hashMap;
    }

    private static HashMap<String, Object> readAmfObject(ParsableByteArray parsableByteArray) {
        HashMap hashMap = new HashMap();
        do {
            String string2 = ScriptTagPayloadReader.readAmfString(parsableByteArray);
            int n = ScriptTagPayloadReader.readAmfType(parsableByteArray);
            if (n == 9) {
                return hashMap;
            }
            hashMap.put((Object)string2, ScriptTagPayloadReader.readAmfData(parsableByteArray, n));
        } while (true);
    }

    private static ArrayList<Object> readAmfStrictArray(ParsableByteArray parsableByteArray) {
        int n = parsableByteArray.readUnsignedIntToInt();
        ArrayList arrayList = new ArrayList(n);
        for (int i = 0; i < n; ++i) {
            arrayList.add(ScriptTagPayloadReader.readAmfData(parsableByteArray, ScriptTagPayloadReader.readAmfType(parsableByteArray)));
        }
        return arrayList;
    }

    private static String readAmfString(ParsableByteArray parsableByteArray) {
        int n = parsableByteArray.readUnsignedShort();
        int n2 = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(n);
        return new String(parsableByteArray.data, n2, n);
    }

    private static int readAmfType(ParsableByteArray parsableByteArray) {
        return parsableByteArray.readUnsignedByte();
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    @Override
    protected final boolean parseHeader(ParsableByteArray parsableByteArray) {
        return true;
    }

    @Override
    protected final void parsePayload(ParsableByteArray parsableByteArray, long l) throws ParserException {
        if (ScriptTagPayloadReader.readAmfType(parsableByteArray) == 2) {
            double d;
            if (!NAME_METADATA.equals((Object)ScriptTagPayloadReader.readAmfString(parsableByteArray))) {
                return;
            }
            if (ScriptTagPayloadReader.readAmfType(parsableByteArray) != 8) {
                return;
            }
            HashMap<String, Object> hashMap = ScriptTagPayloadReader.readAmfEcmaArray(parsableByteArray);
            if (hashMap.containsKey((Object)KEY_DURATION) && (d = ((Double)hashMap.get((Object)KEY_DURATION)).doubleValue()) > 0.0) {
                this.durationUs = (long)(d * 1000000.0);
            }
            return;
        }
        throw new ParserException();
    }

    @Override
    public final void seek() {
    }
}

