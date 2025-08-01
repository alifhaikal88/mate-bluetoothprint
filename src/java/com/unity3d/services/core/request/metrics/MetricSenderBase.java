/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.properties.SdkProperties
 *  com.unity3d.services.core.properties.SdkProperties$InitializationState
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender$DefaultImpls
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.request.metrics;

import com.unity3d.services.core.properties.InitializationStatusReader;
import com.unity3d.services.core.properties.SdkProperties;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/unity3d/services/core/request/metrics/MetricSenderBase;", "Lcom/unity3d/services/core/request/metrics/SDKMetricsSender;", "_initStatusReader", "Lcom/unity3d/services/core/properties/InitializationStatusReader;", "(Lcom/unity3d/services/core/properties/InitializationStatusReader;)V", "sendMetricWithInitState", "", "metric", "Lcom/unity3d/services/core/request/metrics/Metric;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public abstract class MetricSenderBase
implements SDKMetricsSender {
    private final InitializationStatusReader _initStatusReader;

    public MetricSenderBase(InitializationStatusReader initializationStatusReader) {
        Intrinsics.checkNotNullParameter((Object)initializationStatusReader, (String)"_initStatusReader");
        this._initStatusReader = initializationStatusReader;
    }

    public void sendEvent(String string) {
        SDKMetricsSender.DefaultImpls.sendEvent((SDKMetricsSender)this, (String)string);
    }

    public void sendMetricWithInitState(Metric metric) {
        Intrinsics.checkNotNullParameter((Object)metric, (String)"metric");
        Map map = MapsKt.mapOf((Pair)TuplesKt.to((Object)"state", (Object)this._initStatusReader.getInitializationStateString(SdkProperties.getCurrentInitializationState())));
        this.sendMetric(Metric.copy$default(metric, null, null, MapsKt.plus(metric.getTags(), (Map)map), 3, null));
    }
}

