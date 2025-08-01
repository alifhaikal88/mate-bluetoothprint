/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.internal.Utils
 *  io.opencensus.metrics.LabelKey
 *  io.opencensus.metrics.LabelValue
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package io.opencensus.metrics;

import io.opencensus.internal.Utils;
import io.opencensus.metrics.AutoValue_MetricOptions;
import io.opencensus.metrics.LabelKey;
import io.opencensus.metrics.LabelValue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class MetricOptions {
    MetricOptions() {
    }

    public static Builder builder() {
        return new AutoValue_MetricOptions.Builder().setDescription("").setUnit("1").setLabelKeys((List<LabelKey>)Collections.emptyList()).setConstantLabels((Map<LabelKey, LabelValue>)Collections.emptyMap());
    }

    public abstract Map<LabelKey, LabelValue> getConstantLabels();

    public abstract String getDescription();

    public abstract List<LabelKey> getLabelKeys();

    public abstract String getUnit();

    public static abstract class Builder {
        Builder() {
        }

        abstract MetricOptions autoBuild();

        public MetricOptions build() {
            this.setLabelKeys((List<LabelKey>)Collections.unmodifiableList((List)new ArrayList(this.getLabelKeys())));
            this.setConstantLabels((Map<LabelKey, LabelValue>)Collections.unmodifiableMap((Map)new LinkedHashMap(this.getConstantLabels())));
            MetricOptions metricOptions = this.autoBuild();
            Utils.checkListElementNotNull(metricOptions.getLabelKeys(), (Object)"labelKeys elements");
            Utils.checkMapElementNotNull(metricOptions.getConstantLabels(), (Object)"constantLabels elements");
            HashSet hashSet = new HashSet();
            for (LabelKey labelKey : metricOptions.getLabelKeys()) {
                if (!hashSet.contains((Object)labelKey.getKey())) {
                    hashSet.add((Object)labelKey.getKey());
                    continue;
                }
                throw new IllegalArgumentException("Invalid LabelKey in labelKeys");
            }
            for (Map.Entry entry : metricOptions.getConstantLabels().entrySet()) {
                if (!hashSet.contains((Object)((LabelKey)entry.getKey()).getKey())) {
                    hashSet.add((Object)((LabelKey)entry.getKey()).getKey());
                    continue;
                }
                throw new IllegalArgumentException("Invalid LabelKey in constantLabels");
            }
            return metricOptions;
        }

        abstract Map<LabelKey, LabelValue> getConstantLabels();

        abstract List<LabelKey> getLabelKeys();

        public abstract Builder setConstantLabels(Map<LabelKey, LabelValue> var1);

        public abstract Builder setDescription(String var1);

        public abstract Builder setLabelKeys(List<LabelKey> var1);

        public abstract Builder setUnit(String var1);
    }

}

