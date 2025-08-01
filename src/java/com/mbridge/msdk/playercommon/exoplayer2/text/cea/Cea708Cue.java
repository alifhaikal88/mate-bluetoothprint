/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.Layout
 *  android.text.Layout$Alignment
 *  com.mbridge.msdk.playercommon.exoplayer2.text.Cue
 *  java.lang.CharSequence
 *  java.lang.Comparable
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.text.cea;

import android.text.Layout;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;

final class Cea708Cue
extends Cue
implements Comparable<Cea708Cue> {
    public static final int PRIORITY_UNSET = -1;
    public final int priority;

    public Cea708Cue(CharSequence charSequence, Layout.Alignment alignment, float f2, int n2, int n3, float f3, int n4, float f4, boolean bl, int n5, int n6) {
        super(charSequence, alignment, f2, n2, n3, f3, n4, f4, bl, n5);
        this.priority = n6;
    }

    public final int compareTo(Cea708Cue cea708Cue) {
        int n2 = cea708Cue.priority;
        int n3 = this.priority;
        if (n2 < n3) {
            return -1;
        }
        return n2 > n3;
    }
}

