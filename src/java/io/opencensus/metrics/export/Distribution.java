/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.common.Function
 *  io.opencensus.internal.Utils
 *  io.opencensus.metrics.data.Exemplar
 *  io.opencensus.metrics.export.AutoValue_Distribution
 *  io.opencensus.metrics.export.AutoValue_Distribution_Bucket
 *  io.opencensus.metrics.export.AutoValue_Distribution_BucketOptions_ExplicitOptions
 *  java.lang.Double
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 *  javax.annotation.Nullable
 */
package io.opencensus.metrics.export;

import io.opencensus.common.Function;
import io.opencensus.internal.Utils;
import io.opencensus.metrics.data.Exemplar;
import io.opencensus.metrics.export.AutoValue_Distribution;
import io.opencensus.metrics.export.AutoValue_Distribution_Bucket;
import io.opencensus.metrics.export.AutoValue_Distribution_BucketOptions_ExplicitOptions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

public abstract class Distribution {
    Distribution() {
    }

    public static Distribution create(long l, double d, double d2, BucketOptions bucketOptions, List<Bucket> list) {
        boolean bl = true;
        boolean bl2 = l >= 0L;
        Utils.checkArgument((boolean)bl2, (Object)"count should be non-negative.");
        boolean bl3 = d2 >= 0.0;
        Utils.checkArgument((boolean)bl3, (Object)"sum of squared deviations should be non-negative.");
        if (l == 0L) {
            boolean bl4 = d == 0.0;
            Utils.checkArgument((boolean)bl4, (Object)"sum should be 0 if count is 0.");
            if (d2 != 0.0) {
                bl = false;
            }
            Utils.checkArgument((boolean)bl, (Object)"sum of squared deviations should be 0 if count is 0.");
        }
        Utils.checkNotNull((Object)bucketOptions, (Object)"bucketOptions");
        List list2 = Collections.unmodifiableList((List)new ArrayList((Collection)Utils.checkNotNull(list, (Object)"buckets")));
        Utils.checkListElementNotNull((List)list2, (Object)"bucket");
        AutoValue_Distribution autoValue_Distribution = new AutoValue_Distribution(l, d, d2, bucketOptions, list2);
        return autoValue_Distribution;
    }

    @Nullable
    public abstract BucketOptions getBucketOptions();

    public abstract List<Bucket> getBuckets();

    public abstract long getCount();

    public abstract double getSum();

    public abstract double getSumOfSquaredDeviations();

    public static abstract class Bucket {
        Bucket() {
        }

        public static Bucket create(long l) {
            boolean bl = l >= 0L;
            Utils.checkArgument((boolean)bl, (Object)"bucket count should be non-negative.");
            return new AutoValue_Distribution_Bucket(l, null);
        }

        public static Bucket create(long l, Exemplar exemplar) {
            boolean bl = l >= 0L;
            Utils.checkArgument((boolean)bl, (Object)"bucket count should be non-negative.");
            Utils.checkNotNull((Object)exemplar, (Object)"exemplar");
            return new AutoValue_Distribution_Bucket(l, exemplar);
        }

        public abstract long getCount();

        @Nullable
        public abstract Exemplar getExemplar();
    }

    public static abstract class BucketOptions {
        private BucketOptions() {
        }

        public static BucketOptions explicitOptions(List<Double> list) {
            return ExplicitOptions.create((List<Double>)list);
        }

        public abstract <T> T match(Function<? super ExplicitOptions, T> var1, Function<? super BucketOptions, T> var2);

        public static abstract class ExplicitOptions
        extends BucketOptions {
            ExplicitOptions() {
                super();
            }

            private static void checkBucketBoundsAreSorted(List<Double> list) {
                if (list.size() >= 1) {
                    double d = (Double)Utils.checkNotNull((Object)list.get(0), (Object)"bucketBoundary");
                    boolean bl = d > 0.0;
                    Utils.checkArgument((boolean)bl, (Object)"bucket boundary should be > 0");
                    for (int i = 1; i < list.size(); ++i) {
                        double d2 = (Double)Utils.checkNotNull((Object)list.get(i), (Object)"bucketBoundary");
                        boolean bl2 = d < d2;
                        Utils.checkArgument((boolean)bl2, (Object)"bucket boundaries not sorted.");
                        d = d2;
                    }
                }
            }

            private static ExplicitOptions create(List<Double> list) {
                Utils.checkNotNull(list, (Object)"bucketBoundaries");
                List list2 = Collections.unmodifiableList((List)new ArrayList(list));
                ExplicitOptions.checkBucketBoundsAreSorted((List<Double>)list2);
                return new AutoValue_Distribution_BucketOptions_ExplicitOptions(list2);
            }

            public abstract List<Double> getBucketBoundaries();

            @Override
            public final <T> T match(Function<? super ExplicitOptions, T> function, Function<? super BucketOptions, T> function2) {
                return (T)function.apply((Object)this);
            }
        }

    }

}

