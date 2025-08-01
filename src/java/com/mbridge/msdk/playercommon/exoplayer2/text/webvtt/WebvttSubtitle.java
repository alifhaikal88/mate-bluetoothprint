/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.SpannableStringBuilder
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCue
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import android.text.SpannableStringBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.webvtt.WebvttCue;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

final class WebvttSubtitle
implements Subtitle {
    private final long[] cueTimesUs;
    private final List<WebvttCue> cues;
    private final int numCues;
    private final long[] sortedCueTimesUs;

    public WebvttSubtitle(List<WebvttCue> list) {
        int n2;
        this.cues = list;
        this.numCues = n2 = list.size();
        this.cueTimesUs = new long[n2 * 2];
        for (int i2 = 0; i2 < this.numCues; ++i2) {
            WebvttCue webvttCue = (WebvttCue)list.get(i2);
            int n3 = i2 * 2;
            this.cueTimesUs[n3] = webvttCue.startTime;
            this.cueTimesUs[n3 + 1] = webvttCue.endTime;
        }
        long[] arrl = this.cueTimesUs;
        long[] arrl2 = Arrays.copyOf((long[])arrl, (int)arrl.length);
        this.sortedCueTimesUs = arrl2;
        Arrays.sort((long[])arrl2);
    }

    @Override
    public final List<Cue> getCues(long l2) {
        SpannableStringBuilder spannableStringBuilder = null;
        WebvttCue webvttCue = null;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < this.numCues; ++i2) {
            WebvttCue webvttCue2;
            long[] arrl = this.cueTimesUs;
            int n2 = i2 * 2;
            if (arrl[n2] > l2 || l2 >= arrl[n2 + 1]) continue;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if ((webvttCue2 = (WebvttCue)this.cues.get(i2)).isNormalCue()) {
                if (webvttCue == null) {
                    webvttCue = webvttCue2;
                    continue;
                }
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(webvttCue.text).append((CharSequence)"\n").append(webvttCue2.text);
                    continue;
                }
                spannableStringBuilder.append((CharSequence)"\n").append(webvttCue2.text);
                continue;
            }
            arrayList.add((Object)webvttCue2);
        }
        if (spannableStringBuilder != null) {
            arrayList.add((Object)new WebvttCue(spannableStringBuilder));
        } else if (webvttCue != null) {
            arrayList.add(webvttCue);
        }
        if (arrayList != null) {
            return arrayList;
        }
        return Collections.emptyList();
    }

    @Override
    public final long getEventTime(int n2) {
        boolean bl = true;
        boolean bl2 = n2 >= 0;
        Assertions.checkArgument((boolean)bl2);
        if (n2 >= this.sortedCueTimesUs.length) {
            bl = false;
        }
        Assertions.checkArgument((boolean)bl);
        return this.sortedCueTimesUs[n2];
    }

    @Override
    public final int getEventTimeCount() {
        return this.sortedCueTimesUs.length;
    }

    @Override
    public final int getNextEventTimeIndex(long l2) {
        int n2 = Util.binarySearchCeil((long[])this.sortedCueTimesUs, (long)l2, (boolean)false, (boolean)false);
        if (n2 < this.sortedCueTimesUs.length) {
            return n2;
        }
        return -1;
    }
}

