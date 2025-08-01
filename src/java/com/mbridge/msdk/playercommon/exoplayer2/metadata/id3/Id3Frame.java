/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

public abstract class Id3Frame
implements Metadata.Entry {
    public final String id;

    public Id3Frame(String string2) {
        this.id = (String)Assertions.checkNotNull((Object)string2);
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.id;
    }
}

