/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.flv;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

abstract class TagPayloadReader {
    protected final TrackOutput output;

    protected TagPayloadReader(TrackOutput trackOutput) {
        this.output = trackOutput;
    }

    public final void consume(ParsableByteArray parsableByteArray, long l2) throws ParserException {
        if (this.parseHeader(parsableByteArray)) {
            this.parsePayload(parsableByteArray, l2);
        }
    }

    protected abstract boolean parseHeader(ParsableByteArray var1) throws ParserException;

    protected abstract void parsePayload(ParsableByteArray var1, long var2) throws ParserException;

    public abstract void seek();

    public static final class UnsupportedFormatException
    extends ParserException {
        public UnsupportedFormatException(String string) {
            super(string);
        }
    }

}

