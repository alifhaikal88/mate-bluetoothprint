/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.metrics.LabelKey
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Objects
 */
package io.opencensus.metrics;

import io.opencensus.metrics.LabelKey;
import java.util.Objects;

final class AutoValue_LabelKey
extends LabelKey {
    private final String description;
    private final String key;

    AutoValue_LabelKey(String string2, String string3) {
        Objects.requireNonNull((Object)string2, (String)"Null key");
        this.key = string2;
        Objects.requireNonNull((Object)string3, (String)"Null description");
        this.description = string3;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof LabelKey) {
            LabelKey labelKey = (LabelKey)object;
            return this.key.equals((Object)labelKey.getKey()) && this.description.equals((Object)labelKey.getDescription());
        }
        return false;
    }

    public String getDescription() {
        return this.description;
    }

    public String getKey() {
        return this.key;
    }

    public int hashCode() {
        return 1000003 * (1000003 ^ this.key.hashCode()) ^ this.description.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LabelKey{key=");
        stringBuilder.append(this.key);
        stringBuilder.append(", description=");
        stringBuilder.append(this.description);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

