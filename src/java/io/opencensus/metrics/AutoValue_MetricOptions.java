/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.metrics.LabelKey
 *  io.opencensus.metrics.LabelValue
 *  io.opencensus.metrics.MetricOptions
 *  io.opencensus.metrics.MetricOptions$Builder
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 *  java.util.Objects
 */
package io.opencensus.metrics;

import io.opencensus.metrics.LabelKey;
import io.opencensus.metrics.LabelValue;
import io.opencensus.metrics.MetricOptions;
import java.util.List;
import java.util.Map;
import java.util.Objects;

final class AutoValue_MetricOptions
extends MetricOptions {
    private final Map<LabelKey, LabelValue> constantLabels;
    private final String description;
    private final List<LabelKey> labelKeys;
    private final String unit;

    private AutoValue_MetricOptions(String string2, String string3, List<LabelKey> list, Map<LabelKey, LabelValue> map) {
        this.description = string2;
        this.unit = string3;
        this.labelKeys = list;
        this.constantLabels = map;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof MetricOptions) {
            MetricOptions metricOptions = (MetricOptions)object;
            return this.description.equals((Object)metricOptions.getDescription()) && this.unit.equals((Object)metricOptions.getUnit()) && this.labelKeys.equals((Object)metricOptions.getLabelKeys()) && this.constantLabels.equals((Object)metricOptions.getConstantLabels());
        }
        return false;
    }

    public Map<LabelKey, LabelValue> getConstantLabels() {
        return this.constantLabels;
    }

    public String getDescription() {
        return this.description;
    }

    public List<LabelKey> getLabelKeys() {
        return this.labelKeys;
    }

    public String getUnit() {
        return this.unit;
    }

    public int hashCode() {
        return 1000003 * (1000003 * (1000003 * (1000003 ^ this.description.hashCode()) ^ this.unit.hashCode()) ^ this.labelKeys.hashCode()) ^ this.constantLabels.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MetricOptions{description=");
        stringBuilder.append(this.description);
        stringBuilder.append(", unit=");
        stringBuilder.append(this.unit);
        stringBuilder.append(", labelKeys=");
        stringBuilder.append(this.labelKeys);
        stringBuilder.append(", constantLabels=");
        stringBuilder.append(this.constantLabels);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    static final class Builder
    extends MetricOptions.Builder {
        private Map<LabelKey, LabelValue> constantLabels;
        private String description;
        private List<LabelKey> labelKeys;
        private String unit;

        Builder() {
        }

        MetricOptions autoBuild() {
            String string2 = this.description;
            String string3 = "";
            if (string2 == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(" description");
                string3 = stringBuilder.toString();
            }
            if (this.unit == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(" unit");
                string3 = stringBuilder.toString();
            }
            if (this.labelKeys == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(" labelKeys");
                string3 = stringBuilder.toString();
            }
            if (this.constantLabels == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(" constantLabels");
                string3 = stringBuilder.toString();
            }
            if (string3.isEmpty()) {
                AutoValue_MetricOptions autoValue_MetricOptions = new AutoValue_MetricOptions(this.description, this.unit, this.labelKeys, this.constantLabels);
                return autoValue_MetricOptions;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Missing required properties:");
            stringBuilder.append(string3);
            throw new IllegalStateException(stringBuilder.toString());
        }

        Map<LabelKey, LabelValue> getConstantLabels() {
            Map<LabelKey, LabelValue> map = this.constantLabels;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"constantLabels\" has not been set");
        }

        List<LabelKey> getLabelKeys() {
            List<LabelKey> list = this.labelKeys;
            if (list != null) {
                return list;
            }
            throw new IllegalStateException("Property \"labelKeys\" has not been set");
        }

        public MetricOptions.Builder setConstantLabels(Map<LabelKey, LabelValue> map) {
            Objects.requireNonNull(map, (String)"Null constantLabels");
            this.constantLabels = map;
            return this;
        }

        public MetricOptions.Builder setDescription(String string2) {
            Objects.requireNonNull((Object)string2, (String)"Null description");
            this.description = string2;
            return this;
        }

        public MetricOptions.Builder setLabelKeys(List<LabelKey> list) {
            Objects.requireNonNull(list, (String)"Null labelKeys");
            this.labelKeys = list;
            return this;
        }

        public MetricOptions.Builder setUnit(String string2) {
            Objects.requireNonNull((Object)string2, (String)"Null unit");
            this.unit = string2;
            return this;
        }
    }

}

