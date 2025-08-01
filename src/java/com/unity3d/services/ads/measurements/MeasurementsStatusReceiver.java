/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.OutcomeReceiver
 *  com.unity3d.services.ads.measurements.MeasurementsEvents
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.ads.measurements;

import android.os.OutcomeReceiver;
import com.unity3d.services.ads.measurements.MeasurementsErrors;
import com.unity3d.services.ads.measurements.MeasurementsEvents;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0014\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u0003j\u0002`\u0004H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/unity3d/services/ads/measurements/MeasurementsStatusReceiver;", "Landroid/os/OutcomeReceiver;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "eventSender", "Lcom/unity3d/services/core/webview/bridge/IEventSender;", "(Lcom/unity3d/services/core/webview/bridge/IEventSender;)V", "onError", "", "error", "onResult", "status", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class MeasurementsStatusReceiver
implements OutcomeReceiver<Integer, Exception> {
    private final IEventSender eventSender;

    public MeasurementsStatusReceiver(IEventSender iEventSender) {
        Intrinsics.checkNotNullParameter((Object)iEventSender, (String)"eventSender");
        this.eventSender = iEventSender;
    }

    public void onError(Exception exception) {
        Intrinsics.checkNotNullParameter((Object)((Object)exception), (String)"error");
        IEventSender iEventSender = this.eventSender;
        Enum enum_ = WebViewEventCategory.MEASUREMENTS;
        Enum enum_2 = (Enum)MeasurementsEvents.NOT_AVAILABLE;
        Object[] arrobject = new Object[]{MeasurementsErrors.ERROR_EXCEPTION, exception.toString()};
        iEventSender.sendEvent(enum_, enum_2, arrobject);
    }

    public void onResult(int n2) {
        IEventSender iEventSender = this.eventSender;
        Enum enum_ = WebViewEventCategory.MEASUREMENTS;
        Enum enum_2 = (Enum)MeasurementsEvents.AVAILABLE;
        Object[] arrobject = new Object[]{n2};
        iEventSender.sendEvent(enum_, enum_2, arrobject);
    }
}

