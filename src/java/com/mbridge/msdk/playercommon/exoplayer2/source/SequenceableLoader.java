/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

public interface SequenceableLoader {
    public boolean continueLoading(long var1);

    public long getBufferedPositionUs();

    public long getNextLoadPositionUs();

    public void reevaluateBuffer(long var1);

    public static interface Callback<T extends SequenceableLoader> {
        public void onContinueLoadingRequested(T var1);
    }

}

