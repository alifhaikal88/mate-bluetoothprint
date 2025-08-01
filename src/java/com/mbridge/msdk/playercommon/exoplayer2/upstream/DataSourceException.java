/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import java.io.IOException;

public final class DataSourceException
extends IOException {
    public static final int POSITION_OUT_OF_RANGE;
    public final int reason;

    public DataSourceException(int n2) {
        this.reason = n2;
    }
}

