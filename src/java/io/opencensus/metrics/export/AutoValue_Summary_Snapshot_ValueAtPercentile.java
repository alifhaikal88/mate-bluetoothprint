/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.metrics.export.Summary
 *  io.opencensus.metrics.export.Summary$Snapshot
 *  io.opencensus.metrics.export.Summary$Snapshot$ValueAtPercentile
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package io.opencensus.metrics.export;

import io.opencensus.metrics.export.Summary;

final class AutoValue_Summary_Snapshot_ValueAtPercentile
extends Summary.Snapshot.ValueAtPercentile {
    private final double percentile;
    private final double value;

    AutoValue_Summary_Snapshot_ValueAtPercentile(double d, double d2) {
        this.percentile = d;
        this.value = d2;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof Summary.Snapshot.ValueAtPercentile) {
            Summary.Snapshot.ValueAtPercentile valueAtPercentile = (Summary.Snapshot.ValueAtPercentile)object;
            return Double.doubleToLongBits((double)this.percentile) == Double.doubleToLongBits((double)valueAtPercentile.getPercentile()) && Double.doubleToLongBits((double)this.value) == Double.doubleToLongBits((double)valueAtPercentile.getValue());
        }
        return false;
    }

    public double getPercentile() {
        return this.percentile;
    }

    public double getValue() {
        return this.value;
    }

    public int hashCode() {
        return (int)((long)(1000003 * (int)((long)1000003 ^ (Double.doubleToLongBits((double)this.percentile) >>> 32 ^ Double.doubleToLongBits((double)this.percentile)))) ^ (Double.doubleToLongBits((double)this.value) >>> 32 ^ Double.doubleToLongBits((double)this.value)));
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ValueAtPercentile{percentile=");
        stringBuilder.append(this.percentile);
        stringBuilder.append(", value=");
        stringBuilder.append(this.value);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

