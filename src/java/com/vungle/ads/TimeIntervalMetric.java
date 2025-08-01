/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import com.vungle.ads.DualValueMetric;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016\u00a8\u0006\f"}, d2={"Lcom/vungle/ads/TimeIntervalMetric;", "Lcom/vungle/ads/DualValueMetric;", "metricType", "Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;", "(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V", "calculateIntervalDuration", "", "getCurrentTime", "getValue", "markEnd", "", "markStart", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public class TimeIntervalMetric
extends DualValueMetric {
    public TimeIntervalMetric(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        Intrinsics.checkNotNullParameter((Object)((Object)sDKMetricType), (String)"metricType");
        super(sDKMetricType);
    }

    private final long getCurrentTime() {
        return System.currentTimeMillis();
    }

    public final long calculateIntervalDuration() {
        Long l2 = this.getValueSecond();
        long l3 = l2 != null ? l2 : System.currentTimeMillis();
        Long l4 = this.getValueFirst();
        long l5 = l4 != null ? l4 : System.currentTimeMillis();
        return l3 - l5;
    }

    public long getValue() {
        return this.calculateIntervalDuration();
    }

    public void markEnd() {
        this.setValueSecond(this.getCurrentTime());
    }

    public void markStart() {
        this.setValueFirst(this.getCurrentTime());
    }
}

