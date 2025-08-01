/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata
 *  com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata$Entry
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35;

import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;

public abstract class SpliceCommand
implements Metadata.Entry {
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SCTE-35 splice command: type=");
        stringBuilder.append(this.getClass().getSimpleName());
        return stringBuilder.toString();
    }
}

