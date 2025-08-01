/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.common.ToDoubleFunction
 *  io.opencensus.internal.Utils
 *  io.opencensus.metrics.LabelKey
 *  io.opencensus.metrics.LabelValue
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package io.opencensus.metrics;

import io.opencensus.common.ToDoubleFunction;
import io.opencensus.internal.Utils;
import io.opencensus.metrics.LabelKey;
import io.opencensus.metrics.LabelValue;
import java.util.List;

public abstract class DerivedDoubleCumulative {
    static DerivedDoubleCumulative newNoopDerivedDoubleCumulative(String string2, String string3, String string4, List<LabelKey> list) {
        return NoopDerivedDoubleCumulative.create(string2, string3, string4, list);
    }

    public abstract void clear();

    public abstract <T> void createTimeSeries(List<LabelValue> var1, T var2, ToDoubleFunction<T> var3);

    public abstract void removeTimeSeries(List<LabelValue> var1);

    private static final class NoopDerivedDoubleCumulative
    extends DerivedDoubleCumulative {
        private final int labelKeysSize;

        NoopDerivedDoubleCumulative(String string2, String string3, String string4, List<LabelKey> list) {
            Utils.checkNotNull((Object)string2, (Object)"name");
            Utils.checkNotNull((Object)string3, (Object)"description");
            Utils.checkNotNull((Object)string4, (Object)"unit");
            Utils.checkListElementNotNull((List)((List)Utils.checkNotNull(list, (Object)"labelKeys")), (Object)"labelKey");
            this.labelKeysSize = list.size();
        }

        static NoopDerivedDoubleCumulative create(String string2, String string3, String string4, List<LabelKey> list) {
            return new NoopDerivedDoubleCumulative(string2, string3, string4, list);
        }

        @Override
        public void clear() {
        }

        @Override
        public <T> void createTimeSeries(List<LabelValue> list, T t, ToDoubleFunction<T> toDoubleFunction) {
            Utils.checkListElementNotNull((List)((List)Utils.checkNotNull(list, (Object)"labelValues")), (Object)"labelValue");
            boolean bl = this.labelKeysSize == list.size();
            Utils.checkArgument((boolean)bl, (Object)"Label Keys and Label Values don't have same size.");
            Utils.checkNotNull(toDoubleFunction, (Object)"function");
        }

        @Override
        public void removeTimeSeries(List<LabelValue> list) {
            Utils.checkNotNull(list, (Object)"labelValues");
        }
    }

}

