/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.adservices.AdServicesState
 *  android.adservices.topics.GetTopicsRequest
 *  android.adservices.topics.GetTopicsRequest$Builder
 *  android.adservices.topics.TopicsManager
 *  android.content.Context
 *  android.os.OutcomeReceiver
 *  android.os.ext.SdkExtensions
 *  com.unity3d.services.ads.topics.TopicsErrors
 *  com.unity3d.services.ads.topics.TopicsEvents
 *  com.unity3d.services.ads.topics.TopicsReceiver
 *  com.unity3d.services.ads.topics.TopicsStatus
 *  com.unity3d.services.core.device.Device
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.Executor
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.ExecutorsKt
 */
package com.unity3d.services.ads.topics;

import android.adservices.AdServicesState;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.os.OutcomeReceiver;
import android.os.ext.SdkExtensions;
import com.unity3d.services.ads.topics.TopicsErrors;
import com.unity3d.services.ads.topics.TopicsEvents;
import com.unity3d.services.ads.topics.TopicsReceiver;
import com.unity3d.services.ads.topics.TopicsStatus;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

@Metadata(d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/unity3d/services/ads/topics/TopicsService;", "", "context", "Landroid/content/Context;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "eventSender", "Lcom/unity3d/services/core/webview/bridge/IEventSender;", "(Landroid/content/Context;Lcom/unity3d/services/core/domain/ISDKDispatchers;Lcom/unity3d/services/core/webview/bridge/IEventSender;)V", "topicsManager", "Landroid/adservices/topics/TopicsManager;", "checkAvailability", "Lcom/unity3d/services/ads/topics/TopicsStatus;", "getTopics", "", "adsSdkName", "", "shouldRecordObservation", "", "getTopicsManager", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class TopicsService {
    private final ISDKDispatchers dispatchers;
    private final IEventSender eventSender;
    private final TopicsManager topicsManager;

    public TopicsService(Context context, ISDKDispatchers iSDKDispatchers, IEventSender iEventSender) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        Intrinsics.checkNotNullParameter((Object)iEventSender, (String)"eventSender");
        this.dispatchers = iSDKDispatchers;
        this.eventSender = iEventSender;
        this.topicsManager = this.getTopicsManager(context);
    }

    private final TopicsManager getTopicsManager(Context context) {
        if (Device.getApiLevel() < 33) {
            return null;
        }
        if (SdkExtensions.getExtensionVersion((int)1000000) < 4) {
            return null;
        }
        return (TopicsManager)context.getSystemService(TopicsManager.class);
    }

    public final TopicsStatus checkAvailability() {
        if (Device.getApiLevel() < 33) {
            return TopicsStatus.ERROR_API_BELOW_33;
        }
        if (SdkExtensions.getExtensionVersion((int)1000000) < 4) {
            return TopicsStatus.ERROR_EXTENSION_BELOW_4;
        }
        if (this.topicsManager == null) {
            return TopicsStatus.ERROR_TOPICSMANAGER_NULL;
        }
        if (!AdServicesState.isAdServicesStateEnabled()) {
            return TopicsStatus.ERROR_AD_SERVICES_DISABLED;
        }
        return TopicsStatus.TOPICS_AVAILABLE;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void getTopics(String string, boolean bl) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"adsSdkName");
        TopicsReceiver topicsReceiver = new TopicsReceiver(this.eventSender);
        GetTopicsRequest getTopicsRequest = new GetTopicsRequest.Builder().setAdsSdkName(string).setShouldRecordObservation(bl).build();
        Intrinsics.checkNotNullExpressionValue((Object)getTopicsRequest, (String)"Builder().setAdsSdkName(\u2026ecordObservation).build()");
        TopicsManager topicsManager = this.topicsManager;
        if (topicsManager == null) return;
        try {
            topicsManager.getTopics(getTopicsRequest, ExecutorsKt.asExecutor((CoroutineDispatcher)this.dispatchers.getDefault()), (OutcomeReceiver)topicsReceiver);
            return;
        }
        catch (Exception exception) {
            IEventSender iEventSender = this.eventSender;
            Enum enum_ = (Enum)WebViewEventCategory.TOPICS;
            Enum enum_2 = (Enum)TopicsEvents.NOT_AVAILABLE;
            Object[] arrobject = new Object[]{TopicsErrors.ERROR_EXCEPTION, exception.toString()};
            iEventSender.sendEvent(enum_, enum_2, arrobject);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to get topics with error: ");
            stringBuilder.append((Object)exception);
            DeviceLog.debug(stringBuilder.toString());
        }
    }
}

