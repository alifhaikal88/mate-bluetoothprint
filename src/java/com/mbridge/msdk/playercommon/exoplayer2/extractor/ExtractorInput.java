/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Throwable
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import java.io.IOException;

public interface ExtractorInput {
    public void advancePeekPosition(int var1) throws IOException, InterruptedException;

    public boolean advancePeekPosition(int var1, boolean var2) throws IOException, InterruptedException;

    public long getLength();

    public long getPeekPosition();

    public long getPosition();

    public void peekFully(byte[] var1, int var2, int var3) throws IOException, InterruptedException;

    public boolean peekFully(byte[] var1, int var2, int var3, boolean var4) throws IOException, InterruptedException;

    public int read(byte[] var1, int var2, int var3) throws IOException, InterruptedException;

    public void readFully(byte[] var1, int var2, int var3) throws IOException, InterruptedException;

    public boolean readFully(byte[] var1, int var2, int var3, boolean var4) throws IOException, InterruptedException;

    public void resetPeekPosition();

    public <E extends Throwable> void setRetryPosition(long var1, E var3) throws Throwable;

    public int skip(int var1) throws IOException, InterruptedException;

    public void skipFully(int var1) throws IOException, InterruptedException;

    public boolean skipFully(int var1, boolean var2) throws IOException, InterruptedException;
}

