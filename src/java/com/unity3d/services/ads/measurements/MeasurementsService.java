/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.adservices.AdServicesState
 *  android.adservices.measurement.MeasurementManager
 *  android.content.Context
 *  android.net.Uri
 *  android.os.OutcomeReceiver
 *  android.os.ext.SdkExtensions
 *  android.view.InputEvent
 *  com.unity3d.services.ads.measurements.MeasurementsEvents
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.Executor
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.ExecutorsKt
 */
package com.unity3d.services.ads.measurements;

import android.adservices.AdServicesState;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.os.ext.SdkExtensions;
import android.view.InputEvent;
import com.unity3d.services.ads.measurements.MeasurementsErrors;
import com.unity3d.services.ads.measurements.MeasurementsEvents;
import com.unity3d.services.ads.measurements.MeasurementsReceiver;
import com.unity3d.services.ads.measurements.MeasurementsStatusReceiver;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

@Metadata(d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/unity3d/services/ads/measurements/MeasurementsService;", "", "context", "Landroid/content/Context;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "eventSender", "Lcom/unity3d/services/core/webview/bridge/IEventSender;", "(Landroid/content/Context;Lcom/unity3d/services/core/domain/ISDKDispatchers;Lcom/unity3d/services/core/webview/bridge/IEventSender;)V", "measurementManager", "Landroid/adservices/measurement/MeasurementManager;", "checkAvailability", "", "getMeasurementManager", "registerClick", "url", "", "inputEvent", "Landroid/view/InputEvent;", "registerView", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class MeasurementsService {
    private final ISDKDispatchers dispatchers;
    private final IEventSender eventSender;
    private final MeasurementManager measurementManager;

    public MeasurementsService(Context context, ISDKDispatchers iSDKDispatchers, IEventSender iEventSender) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        Intrinsics.checkNotNullParameter((Object)iEventSender, (String)"eventSender");
        this.dispatchers = iSDKDispatchers;
        this.eventSender = iEventSender;
        this.measurementManager = this.getMeasurementManager(context);
    }

    private final MeasurementManager getMeasurementManager(Context context) {
        if (Device.getApiLevel() < 33) {
            return null;
        }
        if (SdkExtensions.getExtensionVersion((int)1000000) < 4) {
            return null;
        }
        return (MeasurementManager)context.getSystemService(MeasurementManager.class);
    }

    public final void checkAvailability() {
        if (Device.getApiLevel() < 33) {
            IEventSender iEventSender = this.eventSender;
            Enum enum_ = WebViewEventCategory.MEASUREMENTS;
            Enum enum_2 = (Enum)MeasurementsEvents.NOT_AVAILABLE;
            Object[] arrobject = new Object[]{MeasurementsErrors.ERROR_API_BELOW_33};
            iEventSender.sendEvent(enum_, enum_2, arrobject);
            return;
        }
        if (SdkExtensions.getExtensionVersion((int)1000000) < 4) {
            IEventSender iEventSender = this.eventSender;
            Enum enum_ = WebViewEventCategory.MEASUREMENTS;
            Enum enum_3 = (Enum)MeasurementsEvents.NOT_AVAILABLE;
            Object[] arrobject = new Object[]{MeasurementsErrors.ERROR_EXTENSION_BELOW_4};
            iEventSender.sendEvent(enum_, enum_3, arrobject);
            return;
        }
        if (this.measurementManager == null) {
            IEventSender iEventSender = this.eventSender;
            Enum enum_ = WebViewEventCategory.MEASUREMENTS;
            Enum enum_4 = (Enum)MeasurementsEvents.NOT_AVAILABLE;
            Object[] arrobject = new Object[]{MeasurementsErrors.ERROR_MANAGER_NULL};
            iEventSender.sendEvent(enum_, enum_4, arrobject);
            return;
        }
        if (!AdServicesState.isAdServicesStateEnabled()) {
            IEventSender iEventSender = this.eventSender;
            Enum enum_ = WebViewEventCategory.MEASUREMENTS;
            Enum enum_5 = (Enum)MeasurementsEvents.NOT_AVAILABLE;
            Object[] arrobject = new Object[]{MeasurementsErrors.ERROR_AD_SERVICES_DISABLED};
            iEventSender.sendEvent(enum_, enum_5, arrobject);
            return;
        }
        this.measurementManager.getMeasurementApiStatus(ExecutorsKt.asExecutor((CoroutineDispatcher)this.dispatchers.getDefault()), (OutcomeReceiver)new MeasurementsStatusReceiver(this.eventSender));
    }

    public final void registerClick(String string, InputEvent inputEvent) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"url");
        Intrinsics.checkNotNullParameter((Object)inputEvent, (String)"inputEvent");
        MeasurementManager measurementManager = this.measurementManager;
        if (measurementManager != null) {
            measurementManager.registerSource(Uri.parse((String)string), inputEvent, ExecutorsKt.asExecutor((CoroutineDispatcher)this.dispatchers.getDefault()), (OutcomeReceiver)new MeasurementsReceiver(this.eventSender, MeasurementsEvents.CLICK_SUCCESSFUL, MeasurementsEvents.CLICK_ERROR));
        }
    }

    public final void registerView(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"url");
        MeasurementManager measurementManager = this.measurementManager;
        if (measurementManager != null) {
            measurementManager.registerSource(Uri.parse((String)string), null, ExecutorsKt.asExecutor((CoroutineDispatcher)this.dispatchers.getDefault()), (OutcomeReceiver)new MeasurementsReceiver(this.eventSender, MeasurementsEvents.VIEW_SUCCESSFUL, MeasurementsEvents.VIEW_ERROR));
        }
    }
}

