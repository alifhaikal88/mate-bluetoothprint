/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.internal.Utils
 *  io.opencensus.stats.AutoValue_BucketBoundaries
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 *  java.util.logging.Level
 *  java.util.logging.Logger
 */
package io.opencensus.stats;

import io.opencensus.internal.Utils;
import io.opencensus.stats.AutoValue_BucketBoundaries;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class BucketBoundaries {
    private static final Logger logger = Logger.getLogger((String)BucketBoundaries.class.getName());

    public static final BucketBoundaries create(List<Double> list) {
        Utils.checkNotNull(list, (Object)"bucketBoundaries");
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.size() > 1) {
            double d = (Double)arrayList.get(0);
            for (int i = 1; i < arrayList.size(); ++i) {
                double d2 = (Double)arrayList.get(i);
                boolean bl = d < d2;
                Utils.checkArgument((boolean)bl, (Object)"Bucket boundaries not sorted.");
                d = d2;
            }
        }
        return new AutoValue_BucketBoundaries(Collections.unmodifiableList(BucketBoundaries.dropNegativeBucketBounds((List<Double>)arrayList)));
    }

    private static List<Double> dropNegativeBucketBounds(List<Double> list) {
        Double d;
        Iterator iterator = list.iterator();
        int n2 = 0;
        int n3 = 0;
        while (iterator.hasNext() && (d = (Double)iterator.next()) <= 0.0) {
            if (d == 0.0) {
                ++n3;
                continue;
            }
            ++n2;
        }
        if (n2 > 0) {
            Logger logger = BucketBoundaries.logger;
            Level level = Level.WARNING;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Dropping ");
            stringBuilder.append(n2);
            stringBuilder.append(" negative bucket boundaries, the values must be strictly > 0.");
            logger.log(level, stringBuilder.toString());
        }
        return list.subList(n2 + n3, list.size());
    }

    public abstract List<Double> getBoundaries();
}

