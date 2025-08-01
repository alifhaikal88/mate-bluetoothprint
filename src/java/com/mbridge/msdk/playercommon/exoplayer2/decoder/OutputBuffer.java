/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.decoder.Buffer
 */
package com.mbridge.msdk.playercommon.exoplayer2.decoder;

import com.mbridge.msdk.playercommon.exoplayer2.decoder.Buffer;

public abstract class OutputBuffer
extends Buffer {
    public int skippedOutputBufferCount;
    public long timeUs;

    public abstract void release();
}

