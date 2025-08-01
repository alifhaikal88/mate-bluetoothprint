/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader;

public interface CompositeSequenceableLoaderFactory {
    public /* varargs */ SequenceableLoader createCompositeSequenceableLoader(SequenceableLoader ... var1);
}

