/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode
 *  com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlRegion
 *  com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.List
 *  java.util.Map
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlRegion;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;
import java.util.Map;

final class TtmlSubtitle
implements Subtitle {
    private final long[] eventTimesUs;
    private final Map<String, TtmlStyle> globalStyles;
    private final Map<String, TtmlRegion> regionMap;
    private final TtmlNode root;

    public TtmlSubtitle(TtmlNode ttmlNode, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2) {
        this.root = ttmlNode;
        this.regionMap = map2;
        Map map3 = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.globalStyles = map3;
        this.eventTimesUs = ttmlNode.getEventTimesUs();
    }

    @Override
    public final List<Cue> getCues(long l2) {
        return this.root.getCues(l2, this.globalStyles, this.regionMap);
    }

    @Override
    public final long getEventTime(int n2) {
        return this.eventTimesUs[n2];
    }

    @Override
    public final int getEventTimeCount() {
        return this.eventTimesUs.length;
    }

    final Map<String, TtmlStyle> getGlobalStyles() {
        return this.globalStyles;
    }

    @Override
    public final int getNextEventTimeIndex(long l2) {
        int n2 = Util.binarySearchCeil((long[])this.eventTimesUs, (long)l2, (boolean)false, (boolean)false);
        if (n2 < this.eventTimesUs.length) {
            return n2;
        }
        return -1;
    }

    final TtmlNode getRoot() {
        return this.root;
    }
}

