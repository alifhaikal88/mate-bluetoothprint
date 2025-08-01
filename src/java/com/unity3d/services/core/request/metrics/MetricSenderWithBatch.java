/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.unity3d.services.core.request.metrics.MetricSenderBase
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.LinkedBlockingQueue
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.request.metrics;

import android.text.TextUtils;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.InitializationStatusReader;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.MetricSenderBase;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J.\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0016\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0018H\u0016J\u0006\u0010\u0019\u001a\u00020\u000fJ\u000e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\r\u00a8\u0006\u001b"}, d2={"Lcom/unity3d/services/core/request/metrics/MetricSenderWithBatch;", "Lcom/unity3d/services/core/request/metrics/MetricSenderBase;", "_original", "Lcom/unity3d/services/core/request/metrics/SDKMetricsSender;", "initializationStatusReader", "Lcom/unity3d/services/core/properties/InitializationStatusReader;", "(Lcom/unity3d/services/core/request/metrics/SDKMetricsSender;Lcom/unity3d/services/core/properties/InitializationStatusReader;)V", "_queue", "Ljava/util/concurrent/LinkedBlockingQueue;", "Lcom/unity3d/services/core/request/metrics/Metric;", "metricEndPoint", "", "getMetricEndPoint", "()Ljava/lang/String;", "sendEvent", "", "event", "value", "tags", "", "sendMetric", "metric", "sendMetrics", "metrics", "", "sendQueueIfNeeded", "updateOriginal", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class MetricSenderWithBatch
extends MetricSenderBase {
    private SDKMetricsSender _original;
    private final LinkedBlockingQueue<Metric> _queue;

    public MetricSenderWithBatch(SDKMetricsSender sDKMetricsSender, InitializationStatusReader initializationStatusReader) {
        Intrinsics.checkNotNullParameter((Object)sDKMetricsSender, (String)"_original");
        Intrinsics.checkNotNullParameter((Object)initializationStatusReader, (String)"initializationStatusReader");
        super(initializationStatusReader);
        this._original = sDKMetricsSender;
        this._queue = new LinkedBlockingQueue();
    }

    public String getMetricEndPoint() {
        return this._original.getMetricEndPoint();
    }

    public void sendEvent(String string, String string2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"event");
        Intrinsics.checkNotNullParameter(map, (String)"tags");
        boolean bl = ((CharSequence)string).length() == 0;
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Metric event not sent due to being empty: ");
            stringBuilder.append(string);
            DeviceLog.debug(stringBuilder.toString());
            return;
        }
        this.sendMetrics((List<Metric>)CollectionsKt.listOf((Object)new Metric(string, string2, map)));
    }

    public void sendMetric(Metric metric) {
        Intrinsics.checkNotNullParameter((Object)metric, (String)"metric");
        this.sendMetrics((List<Metric>)CollectionsKt.listOf((Object)metric));
    }

    public void sendMetrics(List<Metric> list) {
        MetricSenderWithBatch metricSenderWithBatch = this;
        synchronized (metricSenderWithBatch) {
            Intrinsics.checkNotNullParameter(list, (String)"metrics");
            this._queue.addAll((Collection)list);
            if (!TextUtils.isEmpty((CharSequence)this._original.getMetricEndPoint()) && this._queue.size() > 0) {
                List list2 = (List)new ArrayList();
                this._queue.drainTo((Collection)list2);
                this._original.sendMetrics(list2);
            }
            return;
        }
    }

    public final void sendQueueIfNeeded() {
        this.sendMetrics((List<Metric>)CollectionsKt.emptyList());
    }

    public final void updateOriginal(SDKMetricsSender sDKMetricsSender) {
        Intrinsics.checkNotNullParameter((Object)sDKMetricsSender, (String)"metrics");
        this._original = sDKMetricsSender;
    }
}

