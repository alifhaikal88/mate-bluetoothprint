/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.ParserException
 *  com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;
import java.lang.annotation.Annotation;

interface EbmlReaderOutput {
    public static final int TYPE_BINARY = 4;
    public static final int TYPE_FLOAT = 5;
    public static final int TYPE_MASTER = 1;
    public static final int TYPE_STRING = 3;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_UNSIGNED_INT = 2;

    public void binaryElement(int var1, int var2, ExtractorInput var3) throws IOException, InterruptedException;

    public void endMasterElement(int var1) throws ParserException;

    public void floatElement(int var1, double var2) throws ParserException;

    public int getElementType(int var1);

    public void integerElement(int var1, long var2) throws ParserException;

    public boolean isLevel1Element(int var1);

    public void startMasterElement(int var1, long var2, long var4) throws ParserException;

    public void stringElement(int var1, String var2) throws ParserException;

    public static @interface ElementType {
    }

}

