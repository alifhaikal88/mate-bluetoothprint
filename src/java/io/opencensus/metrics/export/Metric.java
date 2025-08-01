/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.internal.Utils
 *  io.opencensus.metrics.export.AutoValue_Metric
 *  io.opencensus.metrics.export.MetricDescriptor
 *  io.opencensus.metrics.export.MetricDescriptor$Type
 *  io.opencensus.metrics.export.Point
 *  io.opencensus.metrics.export.TimeSeries
 *  io.opencensus.metrics.export.Value
 *  io.opencensus.metrics.export.Value$ValueDistribution
 *  io.opencensus.metrics.export.Value$ValueDouble
 *  io.opencensus.metrics.export.Value$ValueLong
 *  io.opencensus.metrics.export.Value$ValueSummary
 *  java.lang.Class
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 */
package io.opencensus.metrics.export;

import io.opencensus.internal.Utils;
import io.opencensus.metrics.export.AutoValue_Metric;
import io.opencensus.metrics.export.MetricDescriptor;
import io.opencensus.metrics.export.Point;
import io.opencensus.metrics.export.TimeSeries;
import io.opencensus.metrics.export.Value;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public abstract class Metric {
    Metric() {
    }

    private static void checkTypeMatch(MetricDescriptor.Type type, List<TimeSeries> list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Iterator iterator2 = ((TimeSeries)iterator.next()).getPoints().iterator();
            block7 : while (iterator2.hasNext()) {
                Value value = ((Point)iterator2.next()).getValue();
                String string2 = value.getClass().getSuperclass() != null ? value.getClass().getSuperclass().getSimpleName() : "";
                switch (1.$SwitchMap$io$opencensus$metrics$export$MetricDescriptor$Type[type.ordinal()]) {
                    default: {
                        continue block7;
                    }
                    case 7: {
                        Utils.checkArgument((boolean)(value instanceof Value.ValueSummary), (String)"Type mismatch: %s, %s.", (Object[])new Object[]{type, string2});
                        continue block7;
                    }
                    case 5: 
                    case 6: {
                        Utils.checkArgument((boolean)(value instanceof Value.ValueDistribution), (String)"Type mismatch: %s, %s.", (Object[])new Object[]{type, string2});
                        continue block7;
                    }
                    case 3: 
                    case 4: {
                        Utils.checkArgument((boolean)(value instanceof Value.ValueDouble), (String)"Type mismatch: %s, %s.", (Object[])new Object[]{type, string2});
                        continue block7;
                    }
                    case 1: 
                    case 2: 
                }
                Utils.checkArgument((boolean)(value instanceof Value.ValueLong), (String)"Type mismatch: %s, %s.", (Object[])new Object[]{type, string2});
            }
        }
    }

    public static Metric create(MetricDescriptor metricDescriptor, List<TimeSeries> list) {
        Utils.checkListElementNotNull((List)((List)Utils.checkNotNull(list, (Object)"timeSeriesList")), (Object)"timeSeries");
        return Metric.createInternal(metricDescriptor, (List<TimeSeries>)Collections.unmodifiableList((List)new ArrayList(list)));
    }

    private static Metric createInternal(MetricDescriptor metricDescriptor, List<TimeSeries> list) {
        Utils.checkNotNull((Object)metricDescriptor, (Object)"metricDescriptor");
        Metric.checkTypeMatch(metricDescriptor.getType(), list);
        return new AutoValue_Metric(metricDescriptor, list);
    }

    public static Metric createWithOneTimeSeries(MetricDescriptor metricDescriptor, TimeSeries timeSeries) {
        return Metric.createInternal(metricDescriptor, (List<TimeSeries>)Collections.singletonList((Object)Utils.checkNotNull((Object)timeSeries, (Object)"timeSeries")));
    }

    public abstract MetricDescriptor getMetricDescriptor();

    public abstract List<TimeSeries> getTimeSeriesList();

}

