/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

public interface SeekMap {
    public long getDurationUs();

    public SeekPoints getSeekPoints(long var1);

    public boolean isSeekable();

    public static final class SeekPoints {
        public final SeekPoint first;
        public final SeekPoint second;

        public SeekPoints(SeekPoint seekPoint) {
            this(seekPoint, seekPoint);
        }

        public SeekPoints(SeekPoint seekPoint, SeekPoint seekPoint2) {
            this.first = (SeekPoint)Assertions.checkNotNull((Object)seekPoint);
            this.second = (SeekPoint)Assertions.checkNotNull((Object)seekPoint2);
        }

        public final boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                SeekPoints seekPoints = (SeekPoints)object;
                return this.first.equals(seekPoints.first) && this.second.equals(seekPoints.second);
            }
            return false;
        }

        public final int hashCode() {
            return 31 * this.first.hashCode() + this.second.hashCode();
        }

        public final String toString() {
            String string2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[");
            stringBuilder.append((Object)this.first);
            if (this.first.equals(this.second)) {
                string2 = "";
            } else {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(", ");
                stringBuilder2.append((Object)this.second);
                string2 = stringBuilder2.toString();
            }
            stringBuilder.append(string2);
            stringBuilder.append("]");
            return stringBuilder.toString();
        }
    }

    public static final class Unseekable
    implements SeekMap {
        private final long durationUs;
        private final SeekPoints startSeekPoints;

        public Unseekable(long l2) {
            this(l2, 0L);
        }

        public Unseekable(long l2, long l3) {
            this.durationUs = l2;
            SeekPoint seekPoint = l3 == 0L ? SeekPoint.START : new SeekPoint(0L, l3);
            this.startSeekPoints = new SeekPoints(seekPoint);
        }

        @Override
        public final long getDurationUs() {
            return this.durationUs;
        }

        @Override
        public final SeekPoints getSeekPoints(long l2) {
            return this.startSeekPoints;
        }

        @Override
        public final boolean isSeekable() {
            return false;
        }
    }

}

