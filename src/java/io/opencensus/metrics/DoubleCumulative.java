/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.internal.Utils
 *  io.opencensus.metrics.LabelKey
 *  io.opencensus.metrics.LabelValue
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package io.opencensus.metrics;

import io.opencensus.internal.Utils;
import io.opencensus.metrics.LabelKey;
import io.opencensus.metrics.LabelValue;
import java.util.List;

public abstract class DoubleCumulative {
    static DoubleCumulative newNoopDoubleCumulative(String string2, String string3, String string4, List<LabelKey> list) {
        return NoopDoubleCumulative.create(string2, string3, string4, list);
    }

    public abstract void clear();

    public abstract DoublePoint getDefaultTimeSeries();

    public abstract DoublePoint getOrCreateTimeSeries(List<LabelValue> var1);

    public abstract void removeTimeSeries(List<LabelValue> var1);

    public static abstract class DoublePoint {
        public abstract void add(double var1);
    }

    private static final class NoopDoubleCumulative
    extends DoubleCumulative {
        private final int labelKeysSize;

        NoopDoubleCumulative(String string2, String string3, String string4, List<LabelKey> list) {
            Utils.checkNotNull((Object)string2, (Object)"name");
            Utils.checkNotNull((Object)string3, (Object)"description");
            Utils.checkNotNull((Object)string4, (Object)"unit");
            Utils.checkListElementNotNull((List)((List)Utils.checkNotNull(list, (Object)"labelKeys")), (Object)"labelKey");
            this.labelKeysSize = list.size();
        }

        static NoopDoubleCumulative create(String string2, String string3, String string4, List<LabelKey> list) {
            return new NoopDoubleCumulative(string2, string3, string4, list);
        }

        @Override
        public void clear() {
        }

        @Override
        public NoopDoublePoint getDefaultTimeSeries() {
            return NoopDoublePoint.INSTANCE;
        }

        @Override
        public NoopDoublePoint getOrCreateTimeSeries(List<LabelValue> list) {
            Utils.checkListElementNotNull((List)((List)Utils.checkNotNull(list, (Object)"labelValues")), (Object)"labelValue");
            boolean bl = this.labelKeysSize == list.size();
            Utils.checkArgument((boolean)bl, (Object)"Label Keys and Label Values don't have same size.");
            return NoopDoublePoint.INSTANCE;
        }

        @Override
        public void removeTimeSeries(List<LabelValue> list) {
            Utils.checkNotNull(list, (Object)"labelValues");
        }

        private static final class NoopDoublePoint
        extends DoublePoint {
            private static final NoopDoublePoint INSTANCE = new NoopDoublePoint();

            private NoopDoublePoint() {
            }

            @Override
            public void add(double d) {
            }
        }

    }

}

