/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 */
package com.mbridge.msdk.playercommon.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public interface AudioProcessor {
    public static final ByteBuffer EMPTY_BUFFER = ByteBuffer.allocateDirect((int)0).order(ByteOrder.nativeOrder());

    public boolean configure(int var1, int var2, int var3) throws UnhandledFormatException;

    public void flush();

    public ByteBuffer getOutput();

    public int getOutputChannelCount();

    public int getOutputEncoding();

    public int getOutputSampleRateHz();

    public boolean isActive();

    public boolean isEnded();

    public void queueEndOfStream();

    public void queueInput(ByteBuffer var1);

    public void reset();

    public static final class UnhandledFormatException
    extends Exception {
        public UnhandledFormatException(int n2, int n3, int n4) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unhandled format: ");
            stringBuilder.append(n2);
            stringBuilder.append(" Hz, ");
            stringBuilder.append(n3);
            stringBuilder.append(" channels in encoding ");
            stringBuilder.append(n4);
            super(stringBuilder.toString());
        }
    }

}

