/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.metrics.LabelValue
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  javax.annotation.Nullable
 */
package io.opencensus.metrics;

import io.opencensus.metrics.LabelValue;
import javax.annotation.Nullable;

final class AutoValue_LabelValue
extends LabelValue {
    private final String value;

    AutoValue_LabelValue(@Nullable String string2) {
        this.value = string2;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof LabelValue) {
            LabelValue labelValue = (LabelValue)object;
            String string2 = this.value;
            String string3 = labelValue.getValue();
            if (string2 == null) {
                return string3 == null;
            }
            return string2.equals((Object)string3);
        }
        return false;
    }

    @Nullable
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        String string2 = this.value;
        int n = string2 == null ? 0 : string2.hashCode();
        return n ^ 1000003;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LabelValue{value=");
        stringBuilder.append(this.value);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

