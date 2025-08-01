/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.common.Timestamp
 *  io.opencensus.stats.AggregationData
 *  io.opencensus.stats.View
 *  io.opencensus.stats.ViewData
 *  io.opencensus.stats.ViewData$AggregationWindowData
 *  io.opencensus.tags.TagValue
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 *  java.util.Objects
 */
package io.opencensus.stats;

import io.opencensus.common.Timestamp;
import io.opencensus.stats.AggregationData;
import io.opencensus.stats.View;
import io.opencensus.stats.ViewData;
import io.opencensus.tags.TagValue;
import java.util.List;
import java.util.Map;
import java.util.Objects;

final class AutoValue_ViewData
extends ViewData {
    private final Map<List<TagValue>, AggregationData> aggregationMap;
    private final Timestamp end;
    private final Timestamp start;
    private final View view;
    private final ViewData.AggregationWindowData windowData;

    AutoValue_ViewData(View view, Map<List<TagValue>, AggregationData> map, ViewData.AggregationWindowData aggregationWindowData, Timestamp timestamp, Timestamp timestamp2) {
        Objects.requireNonNull((Object)view, (String)"Null view");
        this.view = view;
        Objects.requireNonNull(map, (String)"Null aggregationMap");
        this.aggregationMap = map;
        Objects.requireNonNull((Object)aggregationWindowData, (String)"Null windowData");
        this.windowData = aggregationWindowData;
        Objects.requireNonNull((Object)timestamp, (String)"Null start");
        this.start = timestamp;
        Objects.requireNonNull((Object)timestamp2, (String)"Null end");
        this.end = timestamp2;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof ViewData) {
            ViewData viewData = (ViewData)object;
            return this.view.equals((Object)viewData.getView()) && this.aggregationMap.equals((Object)viewData.getAggregationMap()) && this.windowData.equals((Object)viewData.getWindowData()) && this.start.equals((Object)viewData.getStart()) && this.end.equals((Object)viewData.getEnd());
        }
        return false;
    }

    public Map<List<TagValue>, AggregationData> getAggregationMap() {
        return this.aggregationMap;
    }

    public Timestamp getEnd() {
        return this.end;
    }

    public Timestamp getStart() {
        return this.start;
    }

    public View getView() {
        return this.view;
    }

    @Deprecated
    public ViewData.AggregationWindowData getWindowData() {
        return this.windowData;
    }

    public int hashCode() {
        return 1000003 * (1000003 * (1000003 * (1000003 * (1000003 ^ this.view.hashCode()) ^ this.aggregationMap.hashCode()) ^ this.windowData.hashCode()) ^ this.start.hashCode()) ^ this.end.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ViewData{view=");
        stringBuilder.append((Object)this.view);
        stringBuilder.append(", aggregationMap=");
        stringBuilder.append(this.aggregationMap);
        stringBuilder.append(", windowData=");
        stringBuilder.append((Object)this.windowData);
        stringBuilder.append(", start=");
        stringBuilder.append((Object)this.start);
        stringBuilder.append(", end=");
        stringBuilder.append((Object)this.end);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

