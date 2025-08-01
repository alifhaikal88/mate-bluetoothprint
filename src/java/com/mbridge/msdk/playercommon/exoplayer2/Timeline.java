/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.mbridge.msdk.playercommon.exoplayer2.C
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState
 *  com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState$AdGroup
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.IllegalStateException
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

public abstract class Timeline {
    public static final Timeline EMPTY = new Timeline(){

        @Override
        public final int getIndexOfPeriod(Object object) {
            return -1;
        }

        @Override
        public final Period getPeriod(int n2, Period period, boolean bl) {
            throw new IndexOutOfBoundsException();
        }

        @Override
        public final int getPeriodCount() {
            return 0;
        }

        @Override
        public final Window getWindow(int n2, Window window, boolean bl, long l2) {
            throw new IndexOutOfBoundsException();
        }

        @Override
        public final int getWindowCount() {
            return 0;
        }
    };

    public int getFirstWindowIndex(boolean bl) {
        if (this.isEmpty()) {
            return -1;
        }
        return 0;
    }

    public abstract int getIndexOfPeriod(Object var1);

    public int getLastWindowIndex(boolean bl) {
        if (this.isEmpty()) {
            return -1;
        }
        return -1 + this.getWindowCount();
    }

    public final int getNextPeriodIndex(int n2, Period period, Window window, int n3, boolean bl) {
        int n4 = this.getPeriod((int)n2, (Period)period).windowIndex;
        if (this.getWindow((int)n4, (Window)window).lastPeriodIndex == n2) {
            int n5 = this.getNextWindowIndex(n4, n3, bl);
            if (n5 == -1) {
                return -1;
            }
            return this.getWindow((int)n5, (Window)window).firstPeriodIndex;
        }
        return n2 + 1;
    }

    public int getNextWindowIndex(int n2, int n3, boolean bl) {
        if (n3 != 0) {
            if (n3 != 1) {
                if (n3 == 2) {
                    if (n2 == this.getLastWindowIndex(bl)) {
                        return this.getFirstWindowIndex(bl);
                    }
                    return n2 + 1;
                }
                throw new IllegalStateException();
            }
            return n2;
        }
        if (n2 == this.getLastWindowIndex(bl)) {
            return -1;
        }
        return n2 + 1;
    }

    public final Period getPeriod(int n2, Period period) {
        return this.getPeriod(n2, period, false);
    }

    public abstract Period getPeriod(int var1, Period var2, boolean var3);

    public abstract int getPeriodCount();

    public final Pair<Integer, Long> getPeriodPosition(Window window, Period period, int n2, long l2) {
        return this.getPeriodPosition(window, period, n2, l2, 0L);
    }

    public final Pair<Integer, Long> getPeriodPosition(Window window, Period period, int n2, long l2, long l3) {
        long l4;
        Assertions.checkIndex((int)n2, (int)0, (int)this.getWindowCount());
        this.getWindow(n2, window, false, l3);
        if (l2 == -9223372036854775807L && (l2 = window.getDefaultPositionUs()) == -9223372036854775807L) {
            return null;
        }
        int n3 = window.firstPeriodIndex;
        long l5 = this.getPeriod(n3, period).getDurationUs();
        for (l4 = l2 + window.getPositionInFirstPeriodUs(); l5 != -9223372036854775807L && l4 >= l5 && n3 < window.lastPeriodIndex; l4 -= l5) {
            l5 = this.getPeriod(++n3, period).getDurationUs();
        }
        return Pair.create((Object)n3, (Object)l4);
    }

    public int getPreviousWindowIndex(int n2, int n3, boolean bl) {
        if (n3 != 0) {
            if (n3 != 1) {
                if (n3 == 2) {
                    if (n2 == this.getFirstWindowIndex(bl)) {
                        return this.getLastWindowIndex(bl);
                    }
                    return n2 - 1;
                }
                throw new IllegalStateException();
            }
            return n2;
        }
        if (n2 == this.getFirstWindowIndex(bl)) {
            return -1;
        }
        return n2 - 1;
    }

    public final Window getWindow(int n2, Window window) {
        return this.getWindow(n2, window, false);
    }

    public final Window getWindow(int n2, Window window, boolean bl) {
        return this.getWindow(n2, window, bl, 0L);
    }

    public abstract Window getWindow(int var1, Window var2, boolean var3, long var4);

    public abstract int getWindowCount();

    public final boolean isEmpty() {
        return this.getWindowCount() == 0;
    }

    public final boolean isLastPeriod(int n2, Period period, Window window, int n3, boolean bl) {
        return this.getNextPeriodIndex(n2, period, window, n3, bl) == -1;
    }

    public static final class Period {
        private AdPlaybackState adPlaybackState;
        public long durationUs;
        public Object id;
        private long positionInWindowUs;
        public Object uid;
        public int windowIndex;

        public final int getAdCountInAdGroup(int n2) {
            return this.adPlaybackState.adGroups[n2].count;
        }

        public final long getAdDurationUs(int n2, int n3) {
            AdPlaybackState.AdGroup adGroup = this.adPlaybackState.adGroups[n2];
            if (adGroup.count != -1) {
                return adGroup.durationsUs[n3];
            }
            return -9223372036854775807L;
        }

        public final int getAdGroupCount() {
            return this.adPlaybackState.adGroupCount;
        }

        public final int getAdGroupIndexAfterPositionUs(long l2) {
            return this.adPlaybackState.getAdGroupIndexAfterPositionUs(l2);
        }

        public final int getAdGroupIndexForPositionUs(long l2) {
            return this.adPlaybackState.getAdGroupIndexForPositionUs(l2);
        }

        public final long getAdGroupTimeUs(int n2) {
            return this.adPlaybackState.adGroupTimesUs[n2];
        }

        public final long getAdResumePositionUs() {
            return this.adPlaybackState.adResumePositionUs;
        }

        public final long getDurationMs() {
            return C.usToMs((long)this.durationUs);
        }

        public final long getDurationUs() {
            return this.durationUs;
        }

        public final int getFirstAdIndexToPlay(int n2) {
            return this.adPlaybackState.adGroups[n2].getFirstAdIndexToPlay();
        }

        public final int getNextAdIndexToPlay(int n2, int n3) {
            return this.adPlaybackState.adGroups[n2].getNextAdIndexToPlay(n3);
        }

        public final long getPositionInWindowMs() {
            return C.usToMs((long)this.positionInWindowUs);
        }

        public final long getPositionInWindowUs() {
            return this.positionInWindowUs;
        }

        public final boolean hasPlayedAdGroup(int n2) {
            return true ^ this.adPlaybackState.adGroups[n2].hasUnplayedAds();
        }

        public final boolean isAdAvailable(int n2, int n3) {
            AdPlaybackState.AdGroup adGroup = this.adPlaybackState.adGroups[n2];
            return adGroup.count != -1 && adGroup.states[n3] != 0;
        }

        public final Period set(Object object, Object object2, int n2, long l2, long l3) {
            return this.set(object, object2, n2, l2, l3, AdPlaybackState.NONE);
        }

        public final Period set(Object object, Object object2, int n2, long l2, long l3, AdPlaybackState adPlaybackState) {
            this.id = object;
            this.uid = object2;
            this.windowIndex = n2;
            this.durationUs = l2;
            this.positionInWindowUs = l3;
            this.adPlaybackState = adPlaybackState;
            return this;
        }
    }

    public static final class Window {
        public long defaultPositionUs;
        public long durationUs;
        public int firstPeriodIndex;
        public boolean isDynamic;
        public boolean isSeekable;
        public int lastPeriodIndex;
        public long positionInFirstPeriodUs;
        public long presentationStartTimeMs;
        public Object tag;
        public long windowStartTimeMs;

        public final long getDefaultPositionMs() {
            return C.usToMs((long)this.defaultPositionUs);
        }

        public final long getDefaultPositionUs() {
            return this.defaultPositionUs;
        }

        public final long getDurationMs() {
            return C.usToMs((long)this.durationUs);
        }

        public final long getDurationUs() {
            return this.durationUs;
        }

        public final long getPositionInFirstPeriodMs() {
            return C.usToMs((long)this.positionInFirstPeriodUs);
        }

        public final long getPositionInFirstPeriodUs() {
            return this.positionInFirstPeriodUs;
        }

        public final Window set(Object object, long l2, long l3, boolean bl, boolean bl2, long l4, long l5, int n2, int n3, long l6) {
            this.tag = object;
            this.presentationStartTimeMs = l2;
            this.windowStartTimeMs = l3;
            this.isSeekable = bl;
            this.isDynamic = bl2;
            this.defaultPositionUs = l4;
            this.durationUs = l5;
            this.firstPeriodIndex = n2;
            this.lastPeriodIndex = n3;
            this.positionInFirstPeriodUs = l6;
            return this;
        }
    }

}

