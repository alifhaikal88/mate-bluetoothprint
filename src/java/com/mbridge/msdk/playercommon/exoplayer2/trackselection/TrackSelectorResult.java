/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
 *  com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class TrackSelectorResult {
    public final Object info;
    public final int length;
    public final RendererConfiguration[] rendererConfigurations;
    public final TrackSelectionArray selections;

    public TrackSelectorResult(RendererConfiguration[] arrrendererConfiguration, TrackSelection[] arrtrackSelection, Object object) {
        this.rendererConfigurations = arrrendererConfiguration;
        this.selections = new TrackSelectionArray(arrtrackSelection);
        this.info = object;
        this.length = arrrendererConfiguration.length;
    }

    public final boolean isEquivalent(TrackSelectorResult trackSelectorResult) {
        if (trackSelectorResult != null) {
            if (trackSelectorResult.selections.length != this.selections.length) {
                return false;
            }
            for (int i2 = 0; i2 < this.selections.length; ++i2) {
                if (this.isEquivalent(trackSelectorResult, i2)) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean isEquivalent(TrackSelectorResult trackSelectorResult, int n2) {
        if (trackSelectorResult == null) {
            return false;
        }
        boolean bl = Util.areEqual((Object)this.rendererConfigurations[n2], (Object)trackSelectorResult.rendererConfigurations[n2]);
        boolean bl2 = false;
        if (bl) {
            boolean bl3 = Util.areEqual((Object)this.selections.get(n2), (Object)trackSelectorResult.selections.get(n2));
            bl2 = false;
            if (bl3) {
                bl2 = true;
            }
        }
        return bl2;
    }

    public final boolean isRendererEnabled(int n2) {
        return this.rendererConfigurations[n2] != null;
    }
}

