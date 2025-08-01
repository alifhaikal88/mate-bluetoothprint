/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.Metric
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import com.vungle.ads.Metric;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
@Metadata(d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0006\u0010\u000f\u001a\u00020\rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0010"}, d2={"Lcom/vungle/ads/SingleValueMetric;", "Lcom/vungle/ads/Metric;", "metricType", "Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;", "(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V", "value", "", "getValue", "()Ljava/lang/Long;", "setValue", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "addValue", "", "add", "markTime", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class SingleValueMetric
extends Metric {
    private Long value;

    public SingleValueMetric(Sdk.SDKMetric$SDKMetricType sDKMetric$SDKMetricType) {
        Intrinsics.checkNotNullParameter((Object)((Object)sDKMetric$SDKMetricType), (String)"metricType");
        super(sDKMetric$SDKMetricType);
    }

    public final void addValue(long l2) {
        Long l3 = this.value;
        long l4 = l3 != null ? l3 : 0L;
        this.value = l4 + l2;
    }

    public long getValue() {
        Long l2 = this.value;
        if (l2 != null) {
            return l2;
        }
        return 0L;
    }

    public final Long getValue() {
        return this.value;
    }

    public final void markTime() {
        this.value = System.currentTimeMillis();
    }

    public final void setValue(Long l2) {
        this.value = l2;
    }
}

