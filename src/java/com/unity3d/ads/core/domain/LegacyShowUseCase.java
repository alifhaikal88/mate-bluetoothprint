/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.protobuf.ByteString
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  com.unity3d.ads.UnityAdsShowOptions
 *  com.unity3d.ads.core.data.model.AdObject
 *  com.unity3d.ads.core.data.model.ShowEvent
 *  com.unity3d.ads.core.data.model.ShowStatus
 *  com.unity3d.ads.core.data.repository.SessionRepository
 *  com.unity3d.ads.core.domain.LegacyShowUseCase$invoke
 *  com.unity3d.ads.core.domain.LegacyShowUseCase$showClicked
 *  com.unity3d.ads.core.domain.LegacyShowUseCase$showCompleted
 *  com.unity3d.ads.core.domain.LegacyShowUseCase$showError
 *  com.unity3d.ads.core.domain.LegacyShowUseCase$showStarted
 *  com.unity3d.ads.core.domain.LegacyShowUseCase$showTimeout
 *  com.unity3d.ads.core.domain.SendDiagnosticEvent
 *  com.unity3d.ads.core.domain.SendDiagnosticEvent$DefaultImpls
 *  com.unity3d.ads.core.domain.events.GetOperativeEventApi
 *  com.unity3d.ads.core.extensions.ProtobufExtensionsKt
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.NativeConfigurationOuterClass
 *  gateway.v1.NativeConfigurationOuterClass$AdOperationsConfiguration
 *  gateway.v1.NativeConfigurationOuterClass$FeatureFlags
 *  gateway.v1.NativeConfigurationOuterClass$NativeConfiguration
 *  gateway.v1.OperativeEventErrorDataKt
 *  gateway.v1.OperativeEventErrorDataKt$Dsl
 *  gateway.v1.OperativeEventErrorDataKt$Dsl$Companion
 *  gateway.v1.OperativeEventRequestOuterClass
 *  gateway.v1.OperativeEventRequestOuterClass$OperativeEventErrorData
 *  gateway.v1.OperativeEventRequestOuterClass$OperativeEventErrorData$Builder
 *  gateway.v1.OperativeEventRequestOuterClass$OperativeEventErrorType
 *  gateway.v1.OperativeEventRequestOuterClass$OperativeEventType
 *  java.lang.Boolean
 *  java.lang.IllegalStateException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.UUID
 *  java.util.concurrent.atomic.AtomicBoolean
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  org.json.JSONObject
 */
package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.model.ShowStatus;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.Show;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.extensions.FlowExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimestampExtensionsKt;
import com.unity3d.ads.core.extensions.UnityAdsShowErrorMapperExtensionKt;
import com.unity3d.services.core.log.DeviceLog;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.NativeConfigurationOuterClass;
import gateway.v1.OperativeEventErrorDataKt;
import gateway.v1.OperativeEventRequestOuterClass;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONObject;

/*
 * Exception performing whole class analysis.
 */
@SourceDebugExtension(value="SMAP\nLegacyShowUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyShowUseCase.kt\ncom/unity3d/ads/core/domain/LegacyShowUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 OperativeEventErrorDataKt.kt\ngateway/v1/OperativeEventErrorDataKtKt\n*L\n1#1,207:1\n1#2:208\n1#2:210\n8#3:209\n*S KotlinDebug\n*F\n+ 1 LegacyShowUseCase.kt\ncom/unity3d/ads/core/domain/LegacyShowUseCase\n*L\n106#1:210\n106#1:209\n*E\n")
@Metadata(d1={"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001?B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0006\u0010 \u001a\u00020!H\u0002J5\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010&\u001a\u0004\u0018\u00010'H\u0086B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010(J)\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010/J+\u00100\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010'H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00101J3\u00102\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001b2\u0006\u00103\u001a\u0002042\b\u0010&\u001a\u0004\u0018\u00010'H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00105J=\u00106\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!2\b\b\u0002\u00107\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010'H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00108J\u0011\u00109\u001a\u00020\u0016H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010:J+\u0010;\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010'H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00101J;\u0010<\u001a\u00020\u00162\u0006\u0010-\u001a\u00020.2\u0006\u0010=\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010'H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010>R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006@"}, d2={"Lcom/unity3d/ads/core/domain/LegacyShowUseCase;", "", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "show", "Lcom/unity3d/ads/core/domain/Show;", "adRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "getOperativeEventApi", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/Show;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "hasStarted", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isShowing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "timeoutCancellationRequested", "cancelTimeout", "", "startTime", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOpportunityId", "", "unityAdsShowOptions", "Lcom/unity3d/ads/UnityAdsShowOptions;", "getTags", "", "reason", "Lcom/unity3d/ads/UnityAds$UnityAdsShowError;", "invoke", "context", "Landroid/content/Context;", "placement", "unityShowListener", "Lcom/unity3d/ads/IUnityAdsShowListener;", "(Landroid/content/Context;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsShowOptions;Lcom/unity3d/ads/IUnityAdsShowListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendOperativeError", "operativeEvent", "Lgateway/v1/OperativeEventRequestOuterClass$OperativeEventErrorType;", "operativeMessage", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "(Lgateway/v1/OperativeEventRequestOuterClass$OperativeEventErrorType;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showClicked", "(JLjava/lang/String;Lcom/unity3d/ads/IUnityAdsShowListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showCompleted", "status", "Lcom/unity3d/ads/core/data/model/ShowStatus;", "(JLjava/lang/String;Lcom/unity3d/ads/core/data/model/ShowStatus;Lcom/unity3d/ads/IUnityAdsShowListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showError", "message", "(JLcom/unity3d/ads/UnityAds$UnityAdsShowError;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/IUnityAdsShowListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showStart", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showStarted", "showTimeout", "useTimeout", "(Lcom/unity3d/ads/core/data/model/AdObject;ZJLjava/lang/String;Lcom/unity3d/ads/IUnityAdsShowListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class LegacyShowUseCase {
    public static final Companion Companion;
    public static final String KEY_OBJECT_ID = "objectId";
    public static final String MESSAGE_ALREADY_SHOWING = "Can't show a new ad unit when ad unit is already open";
    public static final String MESSAGE_NO_AD_OBJECT = "No ad object found for opportunity id: ";
    public static final String MESSAGE_OPPORTUNITY_ID = "No valid opportunity id provided";
    public static final String MESSAGE_OPT_TIMEOUT = "timeout";
    public static final String MESSAGE_TIMEOUT = "[UnityAds] Timeout while trying to show ";
    public static final String MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING = "[UnityAds] Object ID and Placement ID provided does not match previously loaded ad";
    private final AdRepository adRepository;
    private final CoroutineDispatcher dispatcher;
    private final GetOperativeEventApi getOperativeEventApi;
    private final MutableStateFlow<Boolean> hasStarted;
    private final AtomicBoolean isShowing;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final Show show;
    private final MutableStateFlow<Boolean> timeoutCancellationRequested;

    static {
        Companion = new Companion(null);
    }

    public LegacyShowUseCase(CoroutineDispatcher coroutineDispatcher, Show show2, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi, SessionRepository sessionRepository) {
        Intrinsics.checkNotNullParameter((Object)coroutineDispatcher, (String)"dispatcher");
        Intrinsics.checkNotNullParameter((Object)show2, (String)"show");
        Intrinsics.checkNotNullParameter((Object)adRepository, (String)"adRepository");
        Intrinsics.checkNotNullParameter((Object)sendDiagnosticEvent, (String)"sendDiagnosticEvent");
        Intrinsics.checkNotNullParameter((Object)getOperativeEventApi, (String)"getOperativeEventApi");
        Intrinsics.checkNotNullParameter((Object)sessionRepository, (String)"sessionRepository");
        this.dispatcher = coroutineDispatcher;
        this.show = show2;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.sessionRepository = sessionRepository;
        Boolean bl = false;
        this.isShowing = new AtomicBoolean(false);
        this.hasStarted = StateFlowKt.MutableStateFlow((Object)bl);
        this.timeoutCancellationRequested = StateFlowKt.MutableStateFlow((Object)bl);
    }

    public static final /* synthetic */ Object access$cancelTimeout(LegacyShowUseCase legacyShowUseCase, long l2, Continuation continuation) {
        return legacyShowUseCase.cancelTimeout(l2, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ MutableStateFlow access$getHasStarted$p(LegacyShowUseCase legacyShowUseCase) {
        return legacyShowUseCase.hasStarted;
    }

    public static final /* synthetic */ MutableStateFlow access$getTimeoutCancellationRequested$p(LegacyShowUseCase legacyShowUseCase) {
        return legacyShowUseCase.timeoutCancellationRequested;
    }

    public static final /* synthetic */ Object access$sendOperativeError(LegacyShowUseCase legacyShowUseCase, OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType, String string2, AdObject adObject, Continuation continuation) {
        return legacyShowUseCase.sendOperativeError(operativeEventErrorType, string2, adObject, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ Object access$showClicked(LegacyShowUseCase legacyShowUseCase, long l2, String string2, IUnityAdsShowListener iUnityAdsShowListener, Continuation continuation) {
        return legacyShowUseCase.showClicked(l2, string2, iUnityAdsShowListener, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ Object access$showCompleted(LegacyShowUseCase legacyShowUseCase, long l2, String string2, ShowStatus showStatus, IUnityAdsShowListener iUnityAdsShowListener, Continuation continuation) {
        return legacyShowUseCase.showCompleted(l2, string2, showStatus, iUnityAdsShowListener, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ Object access$showError(LegacyShowUseCase legacyShowUseCase, long l2, UnityAds.UnityAdsShowError unityAdsShowError, String string2, String string3, IUnityAdsShowListener iUnityAdsShowListener, Continuation continuation) {
        return legacyShowUseCase.showError(l2, unityAdsShowError, string2, string3, iUnityAdsShowListener, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ Object access$showStart(LegacyShowUseCase legacyShowUseCase, Continuation continuation) {
        return legacyShowUseCase.showStart((Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ Object access$showStarted(LegacyShowUseCase legacyShowUseCase, long l2, String string2, IUnityAdsShowListener iUnityAdsShowListener, Continuation continuation) {
        return legacyShowUseCase.showStarted(l2, string2, iUnityAdsShowListener, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ Object access$showTimeout(LegacyShowUseCase legacyShowUseCase, AdObject adObject, boolean bl, long l2, String string2, IUnityAdsShowListener iUnityAdsShowListener, Continuation continuation) {
        return legacyShowUseCase.showTimeout(adObject, bl, l2, string2, iUnityAdsShowListener, (Continuation<? super Unit>)continuation);
    }

    private final Object cancelTimeout(long l2, Continuation<? super Unit> continuation) {
        this.timeoutCancellationRequested.setValue((Object)Boxing.boxBoolean((boolean)true));
        Object object = SendDiagnosticEvent.DefaultImpls.invoke$default((SendDiagnosticEvent)this.sendDiagnosticEvent, (String)"native_show_cancel_timeout", (Long)Boxing.boxLong((long)TimestampExtensionsKt.duration(l2)), null, null, continuation, (int)12, null);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final String getOpportunityId(UnityAdsShowOptions unityAdsShowOptions) {
        String string2;
        Object object;
        JSONObject jSONObject = unityAdsShowOptions.getData();
        string2 = null;
        String string3 = jSONObject != null && (object = jSONObject.opt(KEY_OBJECT_ID)) != null ? object.toString() : null;
        try {
            string2 = UUID.fromString(string3).toString();
        }
        catch (Throwable throwable) {}
        return string2;
    }

    private final Map<String, String> getTags(UnityAds.UnityAdsShowError unityAdsShowError) {
        Pair[] arrpair = new Pair[]{TuplesKt.to((Object)"operation", (Object)OperationType.SHOW.toString()), TuplesKt.to((Object)"reason", (Object)UnityAdsShowErrorMapperExtensionKt.toDiagnosticReason(unityAdsShowError))};
        return MapsKt.mapOf((Pair[])arrpair);
    }

    private final Object sendOperativeError(OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType, String string2, AdObject adObject, Continuation<? super Unit> continuation) {
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.Companion;
        OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
        Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"newBuilder()");
        OperativeEventErrorDataKt.Dsl dsl = companion._create(builder);
        dsl.setErrorType(operativeEventErrorType);
        dsl.setMessage(string2);
        OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData = dsl._build();
        GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
        OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_SHOW_ERROR;
        ByteString byteString = operativeEventErrorData.toByteString();
        Intrinsics.checkNotNullExpressionValue((Object)byteString, (String)"errorData.toByteString()");
        Object object = getOperativeEventApi.invoke(operativeEventType, adObject, byteString, continuation);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private final Object showClicked(long var1_1, String var3_2, IUnityAdsShowListener var4_3, Continuation<? super Unit> var5_4) {
        var6_5 = var3_2;
        if (!(var5_4 instanceof showClicked.1)) ** GOTO lbl-1000
        var7_6 = var5_4;
        if ((Integer.MIN_VALUE & var7_6.label) != 0) {
            var7_6.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var7_6 = new ContinuationImpl(this, var5_4){
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ LegacyShowUseCase this$0;
                {
                    this.this$0 = legacyShowUseCase;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return LegacyShowUseCase.access$showClicked(this.this$0, 0L, null, null, (Continuation)this);
                }
            };
        }
        var8_7 = var7_6.result;
        var9_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var10_9 = var7_6.label;
        if (var10_9 != 0) {
            if (var10_9 != 1) {
                if (var10_9 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                ResultKt.throwOnFailure((Object)var8_7);
                return var8_7;
            }
            var21_10 = (IUnityAdsShowListener)var7_6.L$2;
            var22_11 = (String)var7_6.L$1;
            var17_12 = (LegacyShowUseCase)var7_6.L$0;
            ResultKt.throwOnFailure((Object)var8_7);
            var16_13 = var21_10;
            var6_5 = var22_11;
        } else {
            ResultKt.throwOnFailure((Object)var8_7);
            var11_14 = new StringBuilder();
            var11_14.append("Unity Ads Show Clicked for placement ");
            var11_14.append(var6_5);
            DeviceLog.debug(var11_14.toString());
            var14_15 = this.sendDiagnosticEvent;
            var15_16 = Boxing.boxLong((long)TimestampExtensionsKt.duration(var1_1));
            var7_6.L$0 = this;
            var7_6.L$1 = var6_5;
            var16_13 = var4_3;
            var7_6.L$2 = var16_13;
            var7_6.label = 1;
            if (SendDiagnosticEvent.DefaultImpls.invoke$default((SendDiagnosticEvent)var14_15, (String)"native_show_clicked", (Long)var15_16, null, null, (Continuation)var7_6, (int)12, null) == var9_8) {
                return var9_8;
            }
            var17_12 = this;
        }
        var18_17 = (CoroutineContext)var17_12.dispatcher;
        var19_18 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var16_13, var6_5, null){
            final /* synthetic */ String $placement;
            final /* synthetic */ IUnityAdsShowListener $unityShowListener;
            int label;
            {
                this.$unityShowListener = iUnityAdsShowListener;
                this.$placement = string2;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure((Object)object);
                    IUnityAdsShowListener iUnityAdsShowListener = this.$unityShowListener;
                    if (iUnityAdsShowListener != null) {
                        iUnityAdsShowListener.onUnityAdsShowClick(this.$placement);
                        return Unit.INSTANCE;
                    }
                    return null;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
        var7_6.L$0 = null;
        var7_6.L$1 = null;
        var7_6.L$2 = null;
        var7_6.label = 2;
        var20_19 = BuildersKt.withContext((CoroutineContext)var18_17, (Function2)var19_18, (Continuation)var7_6);
        if (var20_19 != var9_8) return var20_19;
        return var9_8;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private final Object showCompleted(long var1_1, String var3_2, ShowStatus var4_3, IUnityAdsShowListener var5_4, Continuation<? super Unit> var6_5) {
        var7_6 = var3_2;
        if (!(var6_5 instanceof showCompleted.1)) ** GOTO lbl-1000
        var8_7 = var6_5;
        if ((Integer.MIN_VALUE & var8_7.label) != 0) {
            var8_7.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var8_7 = new ContinuationImpl(this, var6_5){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ LegacyShowUseCase this$0;
                {
                    this.this$0 = legacyShowUseCase;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return LegacyShowUseCase.access$showCompleted(this.this$0, 0L, null, null, null, (Continuation)this);
                }
            };
        }
        var9_8 = var8_7.result;
        var10_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var11_10 = var8_7.label;
        if (var11_10 != 0) {
            if (var11_10 != 1) {
                if (var11_10 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                ResultKt.throwOnFailure((Object)var9_8);
                return var9_8;
            }
            var23_11 = (IUnityAdsShowListener)var8_7.L$3;
            var24_12 = (ShowStatus)var8_7.L$2;
            var25_13 = (String)var8_7.L$1;
            var19_14 = (LegacyShowUseCase)var8_7.L$0;
            ResultKt.throwOnFailure((Object)var9_8);
            var18_15 = var23_11;
            var17_16 = var24_12;
            var7_6 = var25_13;
        } else {
            ResultKt.throwOnFailure((Object)var9_8);
            var12_17 = new StringBuilder();
            var12_17.append("Unity Ads Show Completed for placement ");
            var12_17.append(var7_6);
            DeviceLog.debug(var12_17.toString());
            var15_18 = this.sendDiagnosticEvent;
            var16_19 = Boxing.boxLong((long)TimestampExtensionsKt.duration(var1_1));
            var8_7.L$0 = this;
            var8_7.L$1 = var7_6;
            var17_16 = var4_3;
            var8_7.L$2 = var17_16;
            var18_15 = var5_4;
            var8_7.L$3 = var18_15;
            var8_7.label = 1;
            if (SendDiagnosticEvent.DefaultImpls.invoke$default((SendDiagnosticEvent)var15_18, (String)"native_show_success_time", (Long)var16_19, null, null, (Continuation)var8_7, (int)12, null) == var10_9) {
                return var10_9;
            }
            var19_14 = this;
        }
        var20_20 = (CoroutineContext)var19_14.dispatcher;
        var21_21 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var18_15, var7_6, var17_16, null){
            final /* synthetic */ String $placement;
            final /* synthetic */ ShowStatus $status;
            final /* synthetic */ IUnityAdsShowListener $unityShowListener;
            int label;
            {
                this.$unityShowListener = iUnityAdsShowListener;
                this.$placement = string2;
                this.$status = showStatus;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure((Object)object);
                    IUnityAdsShowListener iUnityAdsShowListener = this.$unityShowListener;
                    if (iUnityAdsShowListener != null) {
                        iUnityAdsShowListener.onUnityAdsShowComplete(this.$placement, this.$status.toUnityAdsShowCompletionState());
                        return Unit.INSTANCE;
                    }
                    return null;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
        var8_7.L$0 = null;
        var8_7.L$1 = null;
        var8_7.L$2 = null;
        var8_7.L$3 = null;
        var8_7.label = 2;
        var22_22 = BuildersKt.withContext((CoroutineContext)var20_20, (Function2)var21_21, (Continuation)var8_7);
        if (var22_22 != var10_9) return var22_22;
        return var10_9;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private final Object showError(long var1_1, UnityAds.UnityAdsShowError var3_2, String var4_3, String var5_4, IUnityAdsShowListener var6_5, Continuation<? super Unit> var7_6) {
        block6 : {
            block7 : {
                block4 : {
                    block5 : {
                        var8_7 = var3_2;
                        var9_8 = var5_4;
                        if (!(var7_6 instanceof showError.1)) ** GOTO lbl-1000
                        var10_9 = var7_6;
                        if ((Integer.MIN_VALUE & var10_9.label) != 0) {
                            var10_9.label += Integer.MIN_VALUE;
                        } else lbl-1000: // 2 sources:
                        {
                            var10_9 = new ContinuationImpl(this, var7_6){
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                Object L$4;
                                int label;
                                /* synthetic */ Object result;
                                final /* synthetic */ LegacyShowUseCase this$0;
                                {
                                    this.this$0 = legacyShowUseCase;
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object object) {
                                    this.result = object;
                                    this.label = Integer.MIN_VALUE | this.label;
                                    return LegacyShowUseCase.access$showError(this.this$0, 0L, null, null, null, null, (Continuation)this);
                                }
                            };
                        }
                        var11_10 = var10_9.result;
                        var12_11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var13_12 = var10_9.label;
                        if (var13_12 == 0) break block4;
                        if (var13_12 == 1) break block5;
                        if (var13_12 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        var26_13 = (LegacyShowUseCase)var10_9.L$0;
                        ResultKt.throwOnFailure((Object)var11_10);
                        break block6;
                    }
                    var27_14 = (IUnityAdsShowListener)var10_9.L$4;
                    var9_8 = (String)var10_9.L$3;
                    var28_15 = (String)var10_9.L$2;
                    var29_16 = (UnityAds.UnityAdsShowError)var10_9.L$1;
                    var22_17 = (LegacyShowUseCase)var10_9.L$0;
                    ResultKt.throwOnFailure((Object)var11_10);
                    var21_18 = var27_14;
                    var20_19 = var28_15;
                    var8_7 = var29_16;
                    break block7;
                }
                ResultKt.throwOnFailure((Object)var11_10);
                var14_20 = new StringBuilder();
                var14_20.append("Unity Ads Show Failed for placement ");
                var14_20.append(var9_8);
                DeviceLog.debug(var14_20.toString());
                var17_21 = this.sendDiagnosticEvent;
                var18_22 = Boxing.boxLong((long)TimestampExtensionsKt.duration(var1_1));
                var19_23 = this.getTags(var8_7);
                var10_9.L$0 = this;
                var10_9.L$1 = var8_7;
                var20_19 = var4_3;
                var10_9.L$2 = var20_19;
                var10_9.L$3 = var9_8;
                var21_18 = var6_5;
                var10_9.L$4 = var21_18;
                var10_9.label = 1;
                if (SendDiagnosticEvent.DefaultImpls.invoke$default((SendDiagnosticEvent)var17_21, (String)"native_show_failure_time", (Long)var18_22, var19_23, null, (Continuation)var10_9, (int)8, null) == var12_11) {
                    return var12_11;
                }
                var22_17 = this;
            }
            var23_24 = (CoroutineContext)var22_17.dispatcher;
            var24_25 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var21_18, var9_8, var8_7, var20_19, null){
                final /* synthetic */ String $message;
                final /* synthetic */ String $placement;
                final /* synthetic */ UnityAds.UnityAdsShowError $reason;
                final /* synthetic */ IUnityAdsShowListener $unityShowListener;
                int label;
                {
                    this.$unityShowListener = iUnityAdsShowListener;
                    this.$placement = string2;
                    this.$reason = unityAdsShowError;
                    this.$message = string3;
                    super(2, continuation);
                }

                public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                    Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                    return (Continuation)function2;
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object object) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure((Object)object);
                        IUnityAdsShowListener iUnityAdsShowListener = this.$unityShowListener;
                        if (iUnityAdsShowListener != null) {
                            iUnityAdsShowListener.onUnityAdsShowFailure(this.$placement, this.$reason, this.$message);
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            };
            var25_26 = (Function2)var24_25;
            var10_9.L$0 = var22_17;
            var10_9.L$1 = null;
            var10_9.L$2 = null;
            var10_9.L$3 = null;
            var10_9.L$4 = null;
            var10_9.label = 2;
            if (BuildersKt.withContext((CoroutineContext)var23_24, (Function2)var25_26, (Continuation)var10_9) == var12_11) {
                return var12_11;
            }
            var26_13 = var22_17;
        }
        var26_13.isShowing.set(false);
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object showError$default(LegacyShowUseCase legacyShowUseCase, long l2, UnityAds.UnityAdsShowError unityAdsShowError, String string2, String string3, IUnityAdsShowListener iUnityAdsShowListener, Continuation continuation, int n2, Object object) {
        String string4 = (n2 & 4) != 0 ? "" : string2;
        return legacyShowUseCase.showError(l2, unityAdsShowError, string4, string3, iUnityAdsShowListener, (Continuation<? super Unit>)continuation);
    }

    private final Object showStart(Continuation<? super Unit> continuation) {
        Object object = SendDiagnosticEvent.DefaultImpls.invoke$default((SendDiagnosticEvent)this.sendDiagnosticEvent, (String)"native_show_started", null, null, null, continuation, (int)14, null);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private final Object showStarted(long var1_1, String var3_2, IUnityAdsShowListener var4_3, Continuation<? super Unit> var5_4) {
        var6_5 = var3_2;
        if (!(var5_4 instanceof showStarted.1)) ** GOTO lbl-1000
        var7_6 = var5_4;
        if ((Integer.MIN_VALUE & var7_6.label) != 0) {
            var7_6.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var7_6 = new ContinuationImpl(this, var5_4){
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ LegacyShowUseCase this$0;
                {
                    this.this$0 = legacyShowUseCase;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return LegacyShowUseCase.access$showStarted(this.this$0, 0L, null, null, (Continuation)this);
                }
            };
        }
        var8_7 = var7_6.result;
        var9_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var10_9 = var7_6.label;
        if (var10_9 != 0) {
            if (var10_9 != 1) {
                if (var10_9 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                ResultKt.throwOnFailure((Object)var8_7);
                return var8_7;
            }
            var21_10 = (IUnityAdsShowListener)var7_6.L$2;
            var22_11 = (String)var7_6.L$1;
            var17_12 = (LegacyShowUseCase)var7_6.L$0;
            ResultKt.throwOnFailure((Object)var8_7);
            var16_13 = var21_10;
            var6_5 = var22_11;
        } else {
            ResultKt.throwOnFailure((Object)var8_7);
            var11_14 = new StringBuilder();
            var11_14.append("Unity Ads Show WV Start for placement ");
            var11_14.append(var6_5);
            DeviceLog.debug(var11_14.toString());
            this.hasStarted.setValue((Object)Boxing.boxBoolean((boolean)true));
            var14_15 = this.sendDiagnosticEvent;
            var15_16 = Boxing.boxLong((long)TimestampExtensionsKt.duration(var1_1));
            var7_6.L$0 = this;
            var7_6.L$1 = var6_5;
            var16_13 = var4_3;
            var7_6.L$2 = var16_13;
            var7_6.label = 1;
            if (SendDiagnosticEvent.DefaultImpls.invoke$default((SendDiagnosticEvent)var14_15, (String)"native_show_wv_started", (Long)var15_16, null, null, (Continuation)var7_6, (int)12, null) == var9_8) {
                return var9_8;
            }
            var17_12 = this;
        }
        var18_17 = (CoroutineContext)var17_12.dispatcher;
        var19_18 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var16_13, var6_5, null){
            final /* synthetic */ String $placement;
            final /* synthetic */ IUnityAdsShowListener $unityShowListener;
            int label;
            {
                this.$unityShowListener = iUnityAdsShowListener;
                this.$placement = string2;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure((Object)object);
                    IUnityAdsShowListener iUnityAdsShowListener = this.$unityShowListener;
                    if (iUnityAdsShowListener != null) {
                        iUnityAdsShowListener.onUnityAdsShowStart(this.$placement);
                        return Unit.INSTANCE;
                    }
                    return null;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
        var7_6.L$0 = null;
        var7_6.L$1 = null;
        var7_6.L$2 = null;
        var7_6.label = 2;
        var20_19 = BuildersKt.withContext((CoroutineContext)var18_17, (Function2)var19_18, (Continuation)var7_6);
        if (var20_19 != var9_8) return var20_19;
        return var9_8;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private final Object showTimeout(AdObject var1_1, boolean var2_2, long var3_3, String var5_4, IUnityAdsShowListener var6_5, Continuation<? super Unit> var7_6) {
        if (!(var7_6 instanceof showTimeout.1)) ** GOTO lbl-1000
        var8_7 = var7_6;
        if ((Integer.MIN_VALUE & var8_7.label) != 0) {
            var8_7.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var8_7 = new ContinuationImpl(this, var7_6){
                long J$0;
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ LegacyShowUseCase this$0;
                {
                    this.this$0 = legacyShowUseCase;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return LegacyShowUseCase.access$showTimeout(this.this$0, null, false, 0L, null, null, (Continuation)this);
                }
            };
        }
        var9_8 = var8_7;
        var10_9 = var9_8.result;
        var11_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var12_11 = var9_8.label;
        if (var12_11 != 0) {
            if (var12_11 != 1) {
                if (var12_11 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                ResultKt.throwOnFailure((Object)var10_9);
                return Unit.INSTANCE;
            }
            var15_12 = var9_8.J$0;
            var24_13 = (IUnityAdsShowListener)var9_8.L$2;
            var25_14 = (String)var9_8.L$1;
            var26_15 = (LegacyShowUseCase)var9_8.L$0;
            ResultKt.throwOnFailure((Object)var10_9);
            var14_16 = var24_13;
            var18_17 = var26_15;
            var17_18 = var25_14;
        } else {
            ResultKt.throwOnFailure((Object)var10_9);
            if (var2_2 == false) return Unit.INSTANCE;
            var13_19 = this.show;
            var9_8.L$0 = this;
            var9_8.L$1 = var5_4;
            var9_8.L$2 = var6_5;
            var9_8.J$0 = var3_3;
            var9_8.label = 1;
            if (var13_19.terminate(var1_1, (Continuation<? super Unit>)var9_8) == var11_10) {
                return var11_10;
            }
            var14_16 = var6_5;
            var15_12 = var3_3;
            var17_18 = var5_4;
            var18_17 = this;
        }
        var19_20 = UnityAds.UnityAdsShowError.TIMEOUT;
        var20_21 = new StringBuilder();
        var20_21.append("[UnityAds] Timeout while trying to show ");
        var20_21.append(var17_18);
        var23_22 = var20_21.toString();
        var9_8.L$0 = null;
        var9_8.L$1 = null;
        var9_8.L$2 = null;
        var9_8.label = 2;
        if (var18_17.showError(var15_12, var19_20, var23_22, var17_18, var14_16, (Continuation<? super Unit>)var9_8) != var11_10) return Unit.INSTANCE;
        return var11_10;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public final Object invoke(Context var1_1, String var2_2, UnityAdsShowOptions var3_3, IUnityAdsShowListener var4_4, Continuation<? super Unit> var5_5) {
        block19 : {
            if (!(var5_5 instanceof invoke.1)) ** GOTO lbl-1000
            var6_6 = var5_5;
            if ((Integer.MIN_VALUE & var6_6.label) != 0) {
                var6_6.label += Integer.MIN_VALUE;
            } else lbl-1000: // 2 sources:
            {
                var6_6 = new ContinuationImpl(this, var5_5){
                    long J$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;
                    final /* synthetic */ LegacyShowUseCase this$0;
                    {
                        this.this$0 = legacyShowUseCase;
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object object) {
                        this.result = object;
                        this.label = Integer.MIN_VALUE | this.label;
                        return this.this$0.invoke(null, null, null, null, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            var7_7 = var6_6;
            var8_8 = var7_7.result;
            var9_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (var7_7.label) {
                default: {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                case 7: {
                    var46_10 = (LegacyShowUseCase)var7_7.L$0;
                    ResultKt.throwOnFailure((Object)var8_8);
                    break block19;
                }
                case 6: {
                    ResultKt.throwOnFailure((Object)var8_8);
                    return Unit.INSTANCE;
                }
                case 5: {
                    ResultKt.throwOnFailure((Object)var8_8);
                    return Unit.INSTANCE;
                }
                case 4: {
                    var55_11 = var7_7.J$0;
                    var26_12 = (String)var7_7.L$4;
                    var57_13 = (IUnityAdsShowListener)var7_7.L$3;
                    var58_14 = (String)var7_7.L$2;
                    var30_15 = (Context)var7_7.L$1;
                    var59_16 = (LegacyShowUseCase)var7_7.L$0;
                    ResultKt.throwOnFailure((Object)var8_8);
                    var25_17 = var57_13;
                    var29_18 = var58_14;
                    var10_19 = var55_11;
                    var27_20 = var59_16;
                    break;
                }
                case 3: {
                    ResultKt.throwOnFailure((Object)var8_8);
                    return Unit.INSTANCE;
                }
                case 2: {
                    ResultKt.throwOnFailure((Object)var8_8);
                    return Unit.INSTANCE;
                }
                case 1: {
                    var10_19 = var7_7.J$0;
                    var19_21 = (IUnityAdsShowListener)var7_7.L$4;
                    var15_22 = (UnityAdsShowOptions)var7_7.L$3;
                    var18_23 = (String)var7_7.L$2;
                    var17_24 = (Context)var7_7.L$1;
                    var16_25 = (LegacyShowUseCase)var7_7.L$0;
                    ResultKt.throwOnFailure((Object)var8_8);
                    ** break;
                }
                case 0: {
                    ResultKt.throwOnFailure((Object)var8_8);
                    var10_19 = System.nanoTime();
                    var12_26 = new StringBuilder();
                    var12_26.append("Unity Ads Show Start for placement ");
                    var12_26.append(var2_2);
                    DeviceLog.debug(var12_26.toString());
                    var7_7.L$0 = this;
                    var7_7.L$1 = var1_1;
                    var7_7.L$2 = var2_2;
                    var15_22 = var3_3;
                    var7_7.L$3 = var15_22;
                    var7_7.L$4 = var4_4;
                    var7_7.J$0 = var10_19;
                    var7_7.label = 1;
                    if (this.showStart((Continuation<? super Unit>)var7_7) == var9_9) {
                        return var9_9;
                    }
                    var16_25 = this;
                    var17_24 = var1_1;
                    var18_23 = var2_2;
                    var19_21 = var4_4;
lbl72: // 2 sources:
                    if (var16_25.isShowing.getAndSet(true)) {
                        var54_27 = UnityAds.UnityAdsShowError.ALREADY_SHOWING;
                        var7_7.L$0 = null;
                        var7_7.L$1 = null;
                        var7_7.L$2 = null;
                        var7_7.L$3 = null;
                        var7_7.L$4 = null;
                        var7_7.label = 2;
                        if (var16_25.showError(var10_19, var54_27, "Can't show a new ad unit when ad unit is already open", var18_23, var19_21, (Continuation<? super Unit>)var7_7) != var9_9) return Unit.INSTANCE;
                        return var9_9;
                    }
                    var20_28 = var15_22 != null ? var16_25.getOpportunityId(var15_22) : null;
                    if (var20_28 == null) {
                        var53_29 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                        var7_7.L$0 = null;
                        var7_7.L$1 = null;
                        var7_7.L$2 = null;
                        var7_7.L$3 = null;
                        var7_7.L$4 = null;
                        var7_7.label = 3;
                        if (var16_25.showError(var10_19, var53_29, "No valid opportunity id provided", var18_23, var19_21, (Continuation<? super Unit>)var7_7) != var9_9) return Unit.INSTANCE;
                        return var9_9;
                    }
                    var21_30 = UUID.fromString((String)var20_28);
                    Intrinsics.checkNotNullExpressionValue((Object)var21_30, (String)"fromString(opportunityId)");
                    var22_31 = ProtobufExtensionsKt.toByteString((UUID)var21_30);
                    var23_32 = var16_25.adRepository;
                    var7_7.L$0 = var16_25;
                    var7_7.L$1 = var17_24;
                    var7_7.L$2 = var18_23;
                    var7_7.L$3 = var19_21;
                    var7_7.L$4 = var20_28;
                    var7_7.J$0 = var10_19;
                    var7_7.label = 4;
                    var24_33 = var23_32.getAd(var22_31, (Continuation<? super AdObject>)var7_7);
                    if (var24_33 == var9_9) {
                        return var9_9;
                    }
                    var25_17 = var19_21;
                    var26_12 = var20_28;
                    var8_8 = var24_33;
                    var27_20 = var16_25;
                    var28_34 = var17_24;
                    var29_18 = var18_23;
                    var30_15 = var28_34;
                }
            }
            var31_35 = (AdObject)var8_8;
            if (var31_35 == null) {
                var48_36 = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                var49_37 = new StringBuilder();
                var49_37.append("No ad object found for opportunity id: ");
                var49_37.append(var26_12);
                var52_38 = var49_37.toString();
                var7_7.L$0 = null;
                var7_7.L$1 = null;
                var7_7.L$2 = null;
                var7_7.L$3 = null;
                var7_7.L$4 = null;
                var7_7.label = 5;
                if (var27_20.showError(var10_19, var48_36, var52_38, var29_18, var25_17, (Continuation<? super Unit>)var7_7) != var9_9) return Unit.INSTANCE;
                return var9_9;
            }
            if (var27_20.sessionRepository.getNativeConfiguration().getFeatureFlags().getOpportunityIdPlacementValidation() && !Intrinsics.areEqual((Object)var31_35.getPlacementId(), (Object)var29_18)) {
                var47_39 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                var7_7.L$0 = null;
                var7_7.L$1 = null;
                var7_7.L$2 = null;
                var7_7.L$3 = null;
                var7_7.L$4 = null;
                var7_7.label = 6;
                if (var27_20.showError(var10_19, var47_39, "[UnityAds] Object ID and Placement ID provided does not match previously loaded ad", var29_18, var25_17, (Continuation<? super Unit>)var7_7) != var9_9) return Unit.INSTANCE;
                return var9_9;
            }
            var32_40 = var27_20.sessionRepository.getNativeConfiguration().getAdOperations().getShowTimeoutMs();
            var34_41 = var27_20.show.invoke(var30_15, var31_35);
            var35_42 = new Function1<Continuation<? super Unit>, Object>(var27_20, var31_35, true, var10_19, var29_18, var25_17, null){
                final /* synthetic */ AdObject $adObject;
                final /* synthetic */ String $placement;
                final /* synthetic */ long $startTime;
                final /* synthetic */ IUnityAdsShowListener $unityShowListener;
                final /* synthetic */ boolean $useTimeout;
                int label;
                final /* synthetic */ LegacyShowUseCase this$0;
                {
                    this.this$0 = legacyShowUseCase;
                    this.$adObject = adObject;
                    this.$useTimeout = bl;
                    this.$startTime = l2;
                    this.$placement = string2;
                    this.$unityShowListener = iUnityAdsShowListener;
                    super(1, continuation);
                }

                public final Continuation<Unit> create(Continuation<?> continuation) {
                    Function1<Continuation<? super Unit>, Object> function1 = new /* invalid duplicate definition of identical inner class */;
                    return (Continuation)function1;
                }

                public final Object invoke(Continuation<? super Unit> continuation) {
                    return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                }

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public final Object invokeSuspend(Object object) {
                    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int n2 = this.label;
                    if (n2 != 0) {
                        if (n2 != 1) {
                            if (n2 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            ResultKt.throwOnFailure((Object)object);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure((Object)object);
                    } else {
                        ResultKt.throwOnFailure((Object)object);
                        if (((Boolean)LegacyShowUseCase.access$getHasStarted$p(this.this$0).getValue()).booleanValue() || ((Boolean)LegacyShowUseCase.access$getTimeoutCancellationRequested$p(this.this$0).getValue()).booleanValue()) return Unit.INSTANCE;
                        LegacyShowUseCase legacyShowUseCase = this.this$0;
                        OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType = OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_TIMEOUT;
                        AdObject adObject = this.$adObject;
                        Continuation continuation = (Continuation)this;
                        this.label = 1;
                        if (LegacyShowUseCase.access$sendOperativeError(legacyShowUseCase, operativeEventErrorType, "timeout", adObject, continuation) == object2) {
                            return object2;
                        }
                    }
                    LegacyShowUseCase legacyShowUseCase = this.this$0;
                    AdObject adObject = this.$adObject;
                    boolean bl = this.$useTimeout;
                    long l2 = this.$startTime;
                    String string2 = this.$placement;
                    IUnityAdsShowListener iUnityAdsShowListener = this.$unityShowListener;
                    Continuation continuation = (Continuation)this;
                    this.label = 2;
                    if (LegacyShowUseCase.access$showTimeout(legacyShowUseCase, adObject, bl, l2, string2, iUnityAdsShowListener, continuation) != object2) return Unit.INSTANCE;
                    return object2;
                }
            };
            var36_43 = FlowExtensionsKt.timeoutAfter$default(var34_41, var32_40, false, (Function1)var35_42, 2, null);
            var37_44 = var27_20;
            var38_45 = var10_19;
            var40_46 = var29_18;
            var41_47 = var25_17;
            var42_48 = new Function3<FlowCollector<? super ShowEvent>, Throwable, Continuation<? super Unit>, Object>(var37_44, var38_45, var40_46, var41_47, null){
                final /* synthetic */ String $placement;
                final /* synthetic */ long $startTime;
                final /* synthetic */ IUnityAdsShowListener $unityShowListener;
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ LegacyShowUseCase this$0;
                {
                    this.this$0 = legacyShowUseCase;
                    this.$startTime = l2;
                    this.$placement = string2;
                    this.$unityShowListener = iUnityAdsShowListener;
                    super(3, continuation);
                }

                public final Object invoke(FlowCollector<? super ShowEvent> flowCollector, Throwable throwable, Continuation<? super Unit> continuation) {
                    Function3<FlowCollector<? super ShowEvent>, Throwable, Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                    function3.L$0 = throwable;
                    return function3.invokeSuspend((Object)Unit.INSTANCE);
                }

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public final Object invokeSuspend(Object object) {
                    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int n2 = this.label;
                    if (n2 != 0) {
                        if (n2 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        ResultKt.throwOnFailure((Object)object);
                        return Unit.INSTANCE;
                    } else {
                        ResultKt.throwOnFailure((Object)object);
                        Throwable throwable = (Throwable)this.L$0;
                        LegacyShowUseCase legacyShowUseCase = this.this$0;
                        long l2 = this.$startTime;
                        UnityAds.UnityAdsShowError unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                        String string2 = throwable.getMessage();
                        if (string2 == null) {
                            string2 = "";
                        }
                        String string3 = string2;
                        String string4 = this.$placement;
                        IUnityAdsShowListener iUnityAdsShowListener = this.$unityShowListener;
                        Continuation continuation = (Continuation)this;
                        this.label = 1;
                        if (LegacyShowUseCase.access$showError(legacyShowUseCase, l2, unityAdsShowError, string3, string4, iUnityAdsShowListener, continuation) != object2) return Unit.INSTANCE;
                        return object2;
                    }
                }
            };
            var43_49 = FlowKt.catch((Flow)var36_43, (Function3)((Function3)var42_48));
            var44_50 = }
    }
    java.lang.IllegalStateException: Inner class got unexpected class file - revert this change
    
    