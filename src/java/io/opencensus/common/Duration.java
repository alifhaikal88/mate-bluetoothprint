/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.common.TimeUtils
 *  java.lang.Comparable
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.TimeUnit
 */
package io.opencensus.common;

import io.opencensus.common.AutoValue_Duration;
import io.opencensus.common.TimeUtils;
import java.util.concurrent.TimeUnit;

public abstract class Duration
implements Comparable<Duration> {
    Duration() {
    }

    public static Duration create(long l2, int n2) {
        if (l2 >= -315576000000L) {
            if (l2 <= 315576000000L) {
                if (n2 >= -999999999) {
                    if (n2 <= 999999999) {
                        if (l2 < 0L && n2 > 0 || l2 > 0L && n2 < 0) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("'seconds' and 'nanos' have inconsistent sign: seconds=");
                            stringBuilder.append(l2);
                            stringBuilder.append(", nanos=");
                            stringBuilder.append(n2);
                            throw new IllegalArgumentException(stringBuilder.toString());
                        }
                        return new AutoValue_Duration(l2, n2);
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("'nanos' is greater than maximum (999999999): ");
                    stringBuilder.append(n2);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("'nanos' is less than minimum (-999999999): ");
                stringBuilder.append(n2);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("'seconds' is greater than maximum (315576000000): ");
            stringBuilder.append(l2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("'seconds' is less than minimum (-315576000000): ");
        stringBuilder.append(l2);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static Duration fromMillis(long l2) {
        return Duration.create(l2 / 1000L, (int)(1000000L * (l2 % 1000L)));
    }

    public int compareTo(Duration duration) {
        int n2 = TimeUtils.compareLongs((long)this.getSeconds(), (long)duration.getSeconds());
        if (n2 != 0) {
            return n2;
        }
        return TimeUtils.compareLongs((long)this.getNanos(), (long)duration.getNanos());
    }

    public abstract int getNanos();

    public abstract long getSeconds();

    public long toMillis() {
        return TimeUnit.SECONDS.toMillis(this.getSeconds()) + TimeUnit.NANOSECONDS.toMillis((long)this.getNanos());
    }
}

