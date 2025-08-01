/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.decoder;

public interface Decoder<I, O, E extends Exception> {
    public I dequeueInputBuffer() throws Exception;

    public O dequeueOutputBuffer() throws Exception;

    public void flush();

    public String getName();

    public void queueInputBuffer(I var1) throws Exception;

    public void release();
}

