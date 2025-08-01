/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.OutcomeReceiver
 *  com.unity3d.services.ads.measurements.MeasurementsEvents
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.ads.measurements;

import android.os.OutcomeReceiver;
import com.unity3d.services.ads.measurements.MeasurementsEvents;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0003j\u0002`\u0004H\u0016J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/unity3d/services/ads/measurements/MeasurementsReceiver;", "Landroid/os/OutcomeReceiver;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "eventSender", "Lcom/unity3d/services/core/webview/bridge/IEventSender;", "successEvent", "Lcom/unity3d/services/ads/measurements/MeasurementsEvents;", "errorEvent", "(Lcom/unity3d/services/core/webview/bridge/IEventSender;Lcom/unity3d/services/ads/measurements/MeasurementsEvents;Lcom/unity3d/services/ads/measurements/MeasurementsEvents;)V", "onError", "", "error", "onResult", "p0", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class MeasurementsReceiver
implements OutcomeReceiver<Object, Exception> {
    private final MeasurementsEvents errorEvent;
    private final IEventSender eventSender;
    private final MeasurementsEvents successEvent;

    public MeasurementsReceiver(IEventSender iEventSender, MeasurementsEvents measurementsEvents, MeasurementsEvents measurementsEvents2) {
        Intrinsics.checkNotNullParameter((Object)iEventSender, (String)"eventSender");
        Intrinsics.checkNotNullParameter((Object)measurementsEvents, (String)"successEvent");
        Intrinsics.checkNotNullParameter((Object)measurementsEvents2, (String)"errorEvent");
        this.eventSender = iEventSender;
        this.successEvent = measurementsEvents;
        this.errorEvent = measurementsEvents2;
    }

    public void onError(Exception exception) {
        Intrinsics.checkNotNullParameter((Object)((Object)exception), (String)"error");
        IEventSender iEventSender = this.eventSender;
        Enum enum_ = (Enum)WebViewEventCategory.MEASUREMENTS;
        Enum enum_2 = (Enum)this.errorEvent;
        Object[] arrobject = new Object[]{exception.toString()};
        iEventSender.sendEvent(enum_, enum_2, arrobject);
    }

    public void onResult(Object object) {
        Intrinsics.checkNotNullParameter((Object)object, (String)"p0");
        this.eventSender.sendEvent((Enum)WebViewEventCategory.MEASUREMENTS, (Enum)this.successEvent, new Object[0]);
    }
}

