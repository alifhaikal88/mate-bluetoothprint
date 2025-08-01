/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReader
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.annotation.Annotation
 *  java.util.ArrayDeque
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReader;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.EbmlReaderOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv.VarintReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayDeque;

final class DefaultEbmlReader
implements EbmlReader {
    private static final int ELEMENT_STATE_READ_CONTENT = 2;
    private static final int ELEMENT_STATE_READ_CONTENT_SIZE = 1;
    private static final int ELEMENT_STATE_READ_ID = 0;
    private static final int MAX_ID_BYTES = 4;
    private static final int MAX_INTEGER_ELEMENT_SIZE_BYTES = 8;
    private static final int MAX_LENGTH_BYTES = 8;
    private static final int VALID_FLOAT32_ELEMENT_SIZE_BYTES = 4;
    private static final int VALID_FLOAT64_ELEMENT_SIZE_BYTES = 8;
    private long elementContentSize;
    private int elementId;
    private int elementState;
    private final ArrayDeque<MasterElement> masterElementsStack = new ArrayDeque();
    private EbmlReaderOutput output;
    private final byte[] scratch = new byte[8];
    private final VarintReader varintReader = new VarintReader();

    private long maybeResyncToNextLevel1Element(ExtractorInput extractorInput) throws IOException, InterruptedException {
        extractorInput.resetPeekPosition();
        do {
            int n;
            extractorInput.peekFully(this.scratch, 0, 4);
            int n2 = VarintReader.parseUnsignedVarintLength(this.scratch[0]);
            if (n2 != -1 && n2 <= 4 && this.output.isLevel1Element(n = (int)VarintReader.assembleVarint(this.scratch, n2, false))) {
                extractorInput.skipFully(n2);
                return n;
            }
            extractorInput.skipFully(1);
        } while (true);
    }

    private double readFloat(ExtractorInput extractorInput, int n) throws IOException, InterruptedException {
        long l = this.readInteger(extractorInput, n);
        if (n == 4) {
            return Float.intBitsToFloat((int)((int)l));
        }
        return Double.longBitsToDouble((long)l);
    }

    private long readInteger(ExtractorInput extractorInput, int n) throws IOException, InterruptedException {
        byte[] arrby = this.scratch;
        extractorInput.readFully(arrby, 0, n);
        long l = 0L;
        for (int i = 0; i < n; ++i) {
            l = l << 8 | (long)(255 & this.scratch[i]);
        }
        return l;
    }

    private String readString(ExtractorInput extractorInput, int n) throws IOException, InterruptedException {
        if (n == 0) {
            return "";
        }
        byte[] arrby = new byte[n];
        extractorInput.readFully(arrby, 0, n);
        while (n > 0 && arrby[n - 1] == 0) {
            --n;
        }
        return new String(arrby, 0, n);
    }

    public final void init(EbmlReaderOutput ebmlReaderOutput) {
        this.output = ebmlReaderOutput;
    }

    public final boolean read(ExtractorInput extractorInput) throws IOException, InterruptedException {
        boolean bl = this.output != null;
        Assertions.checkState((boolean)bl);
        do {
            int n;
            if (!this.masterElementsStack.isEmpty() && extractorInput.getPosition() >= ((MasterElement)this.masterElementsStack.peek()).elementEndPosition) {
                this.output.endMasterElement(((MasterElement)this.masterElementsStack.pop()).elementId);
                return true;
            }
            if (this.elementState == 0) {
                long l = this.varintReader.readUnsignedVarint(extractorInput, true, false, 4);
                if (l == -2L) {
                    l = this.maybeResyncToNextLevel1Element(extractorInput);
                }
                if (l == -1L) {
                    return false;
                }
                this.elementId = (int)l;
                this.elementState = 1;
            }
            if (this.elementState == 1) {
                this.elementContentSize = this.varintReader.readUnsignedVarint(extractorInput, false, true, 8);
                this.elementState = 2;
            }
            if ((n = this.output.getElementType(this.elementId)) != 0) {
                if (n != 1) {
                    if (n != 2) {
                        if (n != 3) {
                            if (n != 4) {
                                if (n == 5) {
                                    long l = this.elementContentSize;
                                    if (l != 4L && l != 8L) {
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("Invalid float size: ");
                                        stringBuilder.append(this.elementContentSize);
                                        throw new ParserException(stringBuilder.toString());
                                    }
                                    this.output.floatElement(this.elementId, this.readFloat(extractorInput, (int)l));
                                    this.elementState = 0;
                                    return true;
                                }
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Invalid element type ");
                                stringBuilder.append(n);
                                throw new ParserException(stringBuilder.toString());
                            }
                            this.output.binaryElement(this.elementId, (int)this.elementContentSize, extractorInput);
                            this.elementState = 0;
                            return true;
                        }
                        long l = this.elementContentSize;
                        if (l <= Integer.MAX_VALUE) {
                            this.output.stringElement(this.elementId, this.readString(extractorInput, (int)l));
                            this.elementState = 0;
                            return true;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("String element size: ");
                        stringBuilder.append(this.elementContentSize);
                        throw new ParserException(stringBuilder.toString());
                    }
                    long l = this.elementContentSize;
                    if (l <= 8L) {
                        this.output.integerElement(this.elementId, this.readInteger(extractorInput, (int)l));
                        this.elementState = 0;
                        return true;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid integer size: ");
                    stringBuilder.append(this.elementContentSize);
                    throw new ParserException(stringBuilder.toString());
                }
                long l = extractorInput.getPosition();
                long l2 = l + this.elementContentSize;
                this.masterElementsStack.push((Object)new MasterElement(this.elementId, l2));
                this.output.startMasterElement(this.elementId, l, this.elementContentSize);
                this.elementState = 0;
                return true;
            }
            extractorInput.skipFully((int)this.elementContentSize);
            this.elementState = 0;
        } while (true);
    }

    public final void reset() {
        this.elementState = 0;
        this.masterElementsStack.clear();
        this.varintReader.reset();
    }

    private static @interface ElementState {
    }

    private static final class MasterElement {
        private final long elementEndPosition;
        private final int elementId;

        private MasterElement(int n, long l) {
            this.elementId = n;
            this.elementEndPosition = l;
        }
    }

}

