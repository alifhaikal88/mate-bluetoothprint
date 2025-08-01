/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
 *  java.lang.Class
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import java.util.Arrays;

public final class TrackSelectionArray {
    private int hashCode;
    public final int length;
    private final TrackSelection[] trackSelections;

    public /* varargs */ TrackSelectionArray(TrackSelection ... arrtrackSelection) {
        this.trackSelections = arrtrackSelection;
        this.length = arrtrackSelection.length;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null && this.getClass() == object.getClass()) {
            TrackSelectionArray trackSelectionArray = (TrackSelectionArray)object;
            return Arrays.equals((Object[])this.trackSelections, (Object[])trackSelectionArray.trackSelections);
        }
        return false;
    }

    public final TrackSelection get(int n2) {
        return this.trackSelections[n2];
    }

    public final TrackSelection[] getAll() {
        return (TrackSelection[])this.trackSelections.clone();
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = 527 + Arrays.hashCode((Object[])this.trackSelections);
        }
        return this.hashCode;
    }
}

