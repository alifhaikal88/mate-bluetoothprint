/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.adplayer.Invocation
 *  com.unity3d.ads.core.data.model.AdObject
 *  com.unity3d.ads.core.data.repository.CampaignStateRepository
 *  com.unity3d.ads.core.data.repository.DeviceInfoRepository
 *  com.unity3d.ads.core.data.repository.SessionRepository
 *  com.unity3d.ads.core.domain.GetAndroidAdPlayerContext
 *  com.unity3d.ads.core.domain.HandleAndroidInvocationsUseCase$invoke
 *  com.unity3d.ads.core.domain.HandleOpenUrl
 *  com.unity3d.ads.core.domain.Refresh
 *  com.unity3d.ads.core.domain.SendDiagnosticEvent
 *  com.unity3d.ads.core.domain.events.GetOperativeEventApi
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.SharedFlow
 */
package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.Invocation;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.CampaignStateRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.GetAndroidAdPlayerContext;
import com.unity3d.ads.core.domain.HandleAndroidInvocationsUseCase;
import com.unity3d.ads.core.domain.HandleOpenUrl;
import com.unity3d.ads.core.domain.Refresh;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.SendPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

@Metadata(d1={"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014Jc\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\u0006\u0012\u0004\u0018\u00010\u00010!H\u0086\u0002\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010$R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006&"}, d2={"Lcom/unity3d/ads/core/domain/HandleAndroidInvocationsUseCase;", "", "getAndroidAdPlayerContext", "Lcom/unity3d/ads/core/domain/GetAndroidAdPlayerContext;", "getOperativeEventApi", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "refresh", "Lcom/unity3d/ads/core/domain/Refresh;", "handleOpenUrl", "Lcom/unity3d/ads/core/domain/HandleOpenUrl;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "campaignStateRepository", "Lcom/unity3d/ads/core/data/repository/CampaignStateRepository;", "sendPrivacyUpdateRequest", "Lcom/unity3d/ads/core/domain/SendPrivacyUpdateRequest;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "(Lcom/unity3d/ads/core/domain/GetAndroidAdPlayerContext;Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/domain/Refresh;Lcom/unity3d/ads/core/domain/HandleOpenUrl;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/CampaignStateRepository;Lcom/unity3d/ads/core/domain/SendPrivacyUpdateRequest;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/unity3d/ads/adplayer/Invocation;", "onInvocations", "Lkotlinx/coroutines/flow/SharedFlow;", "adData", "", "adDataRefreshToken", "impressionConfig", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "onSubscription", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/SharedFlow;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class HandleAndroidInvocationsUseCase {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_AD_DATA = "adData";
    public static final String KEY_AD_DATA_REFRESH_TOKEN = "adDataRefreshToken";
    public static final String KEY_IMPRESSION_CONFIG = "impressionConfig";
    public static final String KEY_NATIVE_CONTEXT = "nativeContext";
    public static final String KEY_PACKAGE_NAME = "packageName";
    public static final String KEY_TRACKING_TOKEN = "trackingToken";
    private final CampaignStateRepository campaignStateRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetAndroidAdPlayerContext getAndroidAdPlayerContext;
    private final GetOperativeEventApi getOperativeEventApi;
    private final HandleOpenUrl handleOpenUrl;
    private final Refresh refresh;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SendPrivacyUpdateRequest sendPrivacyUpdateRequest;
    private final SessionRepository sessionRepository;

    public HandleAndroidInvocationsUseCase(GetAndroidAdPlayerContext getAndroidAdPlayerContext, GetOperativeEventApi getOperativeEventApi, Refresh refresh, HandleOpenUrl handleOpenUrl, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, CampaignStateRepository campaignStateRepository, SendPrivacyUpdateRequest sendPrivacyUpdateRequest, SendDiagnosticEvent sendDiagnosticEvent) {
        Intrinsics.checkNotNullParameter((Object)getAndroidAdPlayerContext, (String)"getAndroidAdPlayerContext");
        Intrinsics.checkNotNullParameter((Object)getOperativeEventApi, (String)"getOperativeEventApi");
        Intrinsics.checkNotNullParameter((Object)refresh, (String)"refresh");
        Intrinsics.checkNotNullParameter((Object)handleOpenUrl, (String)"handleOpenUrl");
        Intrinsics.checkNotNullParameter((Object)sessionRepository, (String)"sessionRepository");
        Intrinsics.checkNotNullParameter((Object)deviceInfoRepository, (String)"deviceInfoRepository");
        Intrinsics.checkNotNullParameter((Object)campaignStateRepository, (String)"campaignStateRepository");
        Intrinsics.checkNotNullParameter((Object)sendPrivacyUpdateRequest, (String)"sendPrivacyUpdateRequest");
        Intrinsics.checkNotNullParameter((Object)sendDiagnosticEvent, (String)"sendDiagnosticEvent");
        this.getAndroidAdPlayerContext = getAndroidAdPlayerContext;
        this.getOperativeEventApi = getOperativeEventApi;
        this.refresh = refresh;
        this.handleOpenUrl = handleOpenUrl;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.campaignStateRepository = campaignStateRepository;
        this.sendPrivacyUpdateRequest = sendPrivacyUpdateRequest;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    public static final /* synthetic */ CampaignStateRepository access$getCampaignStateRepository$p(HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase) {
        return handleAndroidInvocationsUseCase.campaignStateRepository;
    }

    public static final /* synthetic */ DeviceInfoRepository access$getDeviceInfoRepository$p(HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase) {
        return handleAndroidInvocationsUseCase.deviceInfoRepository;
    }

    public static final /* synthetic */ GetAndroidAdPlayerContext access$getGetAndroidAdPlayerContext$p(HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase) {
        return handleAndroidInvocationsUseCase.getAndroidAdPlayerContext;
    }

    public static final /* synthetic */ GetOperativeEventApi access$getGetOperativeEventApi$p(HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase) {
        return handleAndroidInvocationsUseCase.getOperativeEventApi;
    }

    public static final /* synthetic */ HandleOpenUrl access$getHandleOpenUrl$p(HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase) {
        return handleAndroidInvocationsUseCase.handleOpenUrl;
    }

    public static final /* synthetic */ Refresh access$getRefresh$p(HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase) {
        return handleAndroidInvocationsUseCase.refresh;
    }

    public static final /* synthetic */ SendDiagnosticEvent access$getSendDiagnosticEvent$p(HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase) {
        return handleAndroidInvocationsUseCase.sendDiagnosticEvent;
    }

    public static final /* synthetic */ SendPrivacyUpdateRequest access$getSendPrivacyUpdateRequest$p(HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase) {
        return handleAndroidInvocationsUseCase.sendPrivacyUpdateRequest;
    }

    public static final /* synthetic */ SessionRepository access$getSessionRepository$p(HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase) {
        return handleAndroidInvocationsUseCase.sessionRepository;
    }

    public final Flow<Invocation> invoke(SharedFlow<Invocation> sharedFlow, String string2, String string3, String string4, AdObject adObject, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(sharedFlow, (String)"onInvocations");
        Intrinsics.checkNotNullParameter((Object)string2, (String)KEY_AD_DATA);
        Intrinsics.checkNotNullParameter((Object)string3, (String)KEY_AD_DATA_REFRESH_TOKEN);
        Intrinsics.checkNotNullParameter((Object)string4, (String)KEY_IMPRESSION_CONFIG);
        Intrinsics.checkNotNullParameter((Object)adObject, (String)"adObject");
        Intrinsics.checkNotNullParameter(function1, (String)"onSubscription");
        Flow flow = (Flow)FlowKt.onSubscription(sharedFlow, (Function2)((Function2)new Function2<FlowCollector<? super Invocation>, Continuation<? super Unit>, Object>(function1, null){
            final /* synthetic */ Function1<Continuation<? super Unit>, Object> $onSubscription;
            int label;
            {
                this.$onSubscription = function1;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(FlowCollector<? super Invocation> flowCollector, Continuation<? super Unit> continuation) {
                return (this.create(flowCollector, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n2 = this.label;
                if (n2 != 0) {
                    if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    return Unit.INSTANCE;
                } else {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    Function1<Continuation<? super Unit>, Object> function1 = this.$onSubscription;
                    this.label = 1;
                    if (function1.invoke((Object)((Object)this)) != object2) return Unit.INSTANCE;
                    return object2;
                }
            }
        }));
        Function2<Invocation, Continuation<? super Unit>, Object> function2 = new Function2<Invocation, Continuation<? super Unit>, Object>(string2, string4, string3, this, adObject, null){
            final /* synthetic */ String $adData;
            final /* synthetic */ String $adDataRefreshToken;
            final /* synthetic */ AdObject $adObject;
            final /* synthetic */ String $impressionConfig;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
            {
                this.$adData = string2;
                this.$impressionConfig = string3;
                this.$adDataRefreshToken = string4;
                this.this$0 = handleAndroidInvocationsUseCase;
                this.$adObject = adObject;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                Function2<Invocation, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = object;
                return (Continuation)function2;
            }

            public final Object invoke(Invocation invocation, Continuation<? super Unit> continuation) {
                return (this.create((Object)invocation, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                block0 : switch (this.label) {
                    default: {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    case 1: 
                    case 2: 
                    case 3: 
                    case 4: 
                    case 5: 
                    case 6: 
                    case 7: 
                    case 8: 
                    case 9: 
                    case 10: 
                    case 11: 
                    case 12: 
                    case 13: 
                    case 14: 
                    case 15: 
                    case 16: 
                    case 17: 
                    case 18: 
                    case 19: 
                    case 20: 
                    case 21: 
                    case 22: 
                    case 23: 
                    case 24: 
                    case 25: 
                    case 26: 
                    case 27: {
                        kotlin.ResultKt.throwOnFailure((Object)object);
                        break;
                    }
                    case 0: {
                        kotlin.ResultKt.throwOnFailure((Object)object);
                        Invocation invocation = (Invocation)this.L$0;
                        com.unity3d.ads.adplayer.ExposedFunctionLocation exposedFunctionLocation = invocation.getLocation();
                        switch (com.unity3d.ads.core.domain.HandleAndroidInvocationsUseCase$invoke$2$WhenMappings.$EnumSwitchMapping$0[exposedFunctionLocation.ordinal()]) {
                            default: {
                                break block0;
                            }
                            case 27: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Unit>, Object>(invocation, this.this$0, null){
                                    final /* synthetic */ Invocation $it;
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.$it = invocation;
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<? super Unit> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return Unit.INSTANCE;
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            Object object3 = this.$it.getParameters()[0];
                                            Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                            String string2 = (String)object3;
                                            Object object4 = this.$it.getParameters()[1];
                                            Intrinsics.checkNotNull((Object)object4, (String)"null cannot be cast to non-null type org.json.JSONObject");
                                            org.json.JSONObject jSONObject = (org.json.JSONObject)object4;
                                            java.util.Map map = kotlin.collections.MapsKt.createMapBuilder();
                                            java.util.Iterator iterator = jSONObject.keys();
                                            Intrinsics.checkNotNullExpressionValue((Object)iterator, (String)"tags.keys()");
                                            while (iterator.hasNext()) {
                                                String string3 = (String)iterator.next();
                                                map.put((Object)string3, (Object)jSONObject.getString(string3));
                                            }
                                            java.util.Map map2 = kotlin.collections.MapsKt.build((java.util.Map)map);
                                            SendDiagnosticEvent sendDiagnosticEvent = HandleAndroidInvocationsUseCase.access$getSendDiagnosticEvent$p(this.this$0);
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            if (com.unity3d.ads.core.domain.SendDiagnosticEvent$DefaultImpls.invoke$default((SendDiagnosticEvent)sendDiagnosticEvent, (String)string2, null, (java.util.Map)map2, null, (Continuation)continuation, (int)10, null) != object2) return Unit.INSTANCE;
                                            return object2;
                                        }
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 27;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 26: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(invocation, this.this$0, null){
                                    final /* synthetic */ Invocation $it;
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.$it = invocation;
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            Object object3 = this.$it.getParameters()[0];
                                            Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                            gateway.v1.PrivacyUpdateRequestOuterClass$PrivacyUpdateRequest privacyUpdateRequest = gateway.v1.PrivacyUpdateRequestOuterClass$PrivacyUpdateRequest.parseFrom(android.util.Base64.decode((String)((String)object3), (int)2));
                                            SendPrivacyUpdateRequest sendPrivacyUpdateRequest = HandleAndroidInvocationsUseCase.access$getSendPrivacyUpdateRequest$p(this.this$0);
                                            Intrinsics.checkNotNullExpressionValue((Object)privacyUpdateRequest, (String)"privacyUpdateRequest");
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            object = sendPrivacyUpdateRequest.invoke(privacyUpdateRequest, (Continuation<? super gateway.v1.PrivacyUpdateResponseOuterClass$PrivacyUpdateResponse>)continuation);
                                            if (object == object2) {
                                                return object2;
                                            }
                                        }
                                        String string2 = android.util.Base64.encodeToString((byte[])((gateway.v1.PrivacyUpdateResponseOuterClass$PrivacyUpdateResponse)object).toByteArray(), (int)2);
                                        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"encodeToString(response.\u2026eArray(), Base64.NO_WRAP)");
                                        return string2;
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 26;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 25: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Unit>, Object>(invocation, this.$adObject, null){
                                    final /* synthetic */ AdObject $adObject;
                                    final /* synthetic */ Invocation $it;
                                    int label;
                                    {
                                        this.$it = invocation;
                                        this.$adObject = adObject;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<? super Unit> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        block4 : {
                                            boolean bl;
                                            String string2;
                                            block6 : {
                                                block5 : {
                                                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    if (this.label != 0) break block4;
                                                    kotlin.ResultKt.throwOnFailure((Object)object);
                                                    Object object2 = this.$it.getParameters()[0];
                                                    Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type org.json.JSONObject");
                                                    string2 = ((org.json.JSONObject)object2).optString("trackingToken");
                                                    java.lang.CharSequence charSequence = string2;
                                                    if (charSequence == null) break block5;
                                                    int n2 = charSequence.length();
                                                    bl = false;
                                                    if (n2 != 0) break block6;
                                                }
                                                bl = true;
                                            }
                                            if (!bl) {
                                                this.$adObject.setTrackingToken(com.unity3d.ads.core.extensions.ProtobufExtensionsKt.fromBase64((String)string2));
                                            }
                                            return Unit.INSTANCE;
                                        }
                                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 25;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 24: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(invocation, this.this$0, this.$adObject, null){
                                    final /* synthetic */ AdObject $adObject;
                                    final /* synthetic */ Invocation $it;
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.$it = invocation;
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        this.$adObject = adObject;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                        } else {
                                            com.google.protobuf.ByteString byteString;
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            boolean bl = this.$it.getParameters().length == 0;
                                            if (bl) {
                                                byteString = com.google.protobuf.ByteString.EMPTY;
                                            } else {
                                                Object object3 = this.$it.getParameters()[0];
                                                Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type org.json.JSONObject");
                                                String string2 = ((org.json.JSONObject)object3).optString("adDataRefreshToken");
                                                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"refreshToken");
                                                byteString = com.unity3d.ads.core.extensions.ProtobufExtensionsKt.fromBase64((String)string2);
                                            }
                                            Refresh refresh = HandleAndroidInvocationsUseCase.access$getRefresh$p(this.this$0);
                                            Intrinsics.checkNotNullExpressionValue((Object)byteString, (String)"refreshTokenByteString");
                                            com.google.protobuf.ByteString byteString2 = this.$adObject.getOpportunityId();
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            object = refresh.invoke(byteString, byteString2, continuation);
                                            if (object == object2) {
                                                return object2;
                                            }
                                        }
                                        gateway.v1.AdDataRefreshResponseOuterClass$AdDataRefreshResponse adDataRefreshResponse = (gateway.v1.AdDataRefreshResponseOuterClass$AdDataRefreshResponse)object;
                                        if (adDataRefreshResponse.hasError()) throw new java.lang.IllegalArgumentException("Refresh failed");
                                        java.util.Map map = kotlin.collections.MapsKt.createMapBuilder();
                                        com.google.protobuf.ByteString byteString = adDataRefreshResponse.getAdData();
                                        Intrinsics.checkNotNullExpressionValue((Object)byteString, (String)"adRefreshResponse.adData");
                                        map.put((Object)"adData", (Object)com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64((com.google.protobuf.ByteString)byteString));
                                        com.google.protobuf.ByteString byteString3 = adDataRefreshResponse.getAdDataRefreshToken();
                                        Intrinsics.checkNotNullExpressionValue((Object)byteString3, (String)"adRefreshResponse.adDataRefreshToken");
                                        map.put((Object)"adDataRefreshToken", (Object)com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64((com.google.protobuf.ByteString)byteString3));
                                        com.google.protobuf.ByteString byteString4 = adDataRefreshResponse.getTrackingToken();
                                        Intrinsics.checkNotNullExpressionValue((Object)byteString4, (String)"adRefreshResponse.trackingToken");
                                        map.put((Object)"trackingToken", (Object)com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64((com.google.protobuf.ByteString)byteString4));
                                        return kotlin.collections.MapsKt.build((java.util.Map)map);
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 24;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 23: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Unit>, Object>(this.this$0, this.$adObject, null){
                                    final /* synthetic */ AdObject $adObject;
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        this.$adObject = adObject;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<? super Unit> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return Unit.INSTANCE;
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            CampaignStateRepository campaignStateRepository = HandleAndroidInvocationsUseCase.access$getCampaignStateRepository$p(this.this$0);
                                            com.google.protobuf.ByteString byteString = this.$adObject.getOpportunityId();
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            if (campaignStateRepository.setShowTimestamp(byteString, continuation) != object2) return Unit.INSTANCE;
                                            return object2;
                                        }
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 23;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 22: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(this.this$0, null){
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        if (this.label == 0) {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64((com.google.protobuf.ByteString)HandleAndroidInvocationsUseCase.access$getSessionRepository$p(this.this$0).getSessionToken());
                                        }
                                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 22;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 21: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Unit>, Object>(invocation, this.this$0, null){
                                    final /* synthetic */ Invocation $it;
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.$it = invocation;
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<? super Unit> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        java.lang.IllegalStateException illegalStateException;
                                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        if (this.label == 0) {
                                            Object object2;
                                            gateway.v1.AllowedPiiKt$Dsl dsl;
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            Object object3 = this.$it.getParameters()[0];
                                            Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean>");
                                            java.util.Map map = (java.util.Map)object3;
                                            kotlinx.coroutines.flow.MutableStateFlow mutableStateFlow = HandleAndroidInvocationsUseCase.access$getDeviceInfoRepository$p(this.this$0).getAllowedPii();
                                            do {
                                                java.lang.Boolean bl;
                                                object2 = mutableStateFlow.getValue();
                                                gateway.v1.AllowedPiiOuterClass$AllowedPii allowedPii = (gateway.v1.AllowedPiiOuterClass$AllowedPii)object2;
                                                gateway.v1.AllowedPiiKt$Dsl$Companion companion = gateway.v1.AllowedPiiKt$Dsl.Companion;
                                                com.google.protobuf.GeneratedMessageLite$Builder builder = allowedPii.toBuilder();
                                                Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"this.toBuilder()");
                                                dsl = companion._create((gateway.v1.AllowedPiiOuterClass$AllowedPii$Builder)builder);
                                                java.lang.Boolean bl2 = (java.lang.Boolean)map.get((Object)"idfa");
                                                if (bl2 != null) {
                                                    ((kotlin.reflect.KMutableProperty0)new kotlin.jvm.internal.MutablePropertyReference0Impl(dsl){

                                                        public Object get() {
                                                            return ((gateway.v1.AllowedPiiKt$Dsl)this.receiver).getIdfa();
                                                        }

                                                        public void set(Object object) {
                                                            ((gateway.v1.AllowedPiiKt$Dsl)this.receiver).setIdfa((java.lang.Boolean)object);
                                                        }
                                                    }).set((Object)kotlin.coroutines.jvm.internal.Boxing.boxBoolean((boolean)bl2));
                                                }
                                                if ((bl = (java.lang.Boolean)map.get((Object)"idfv")) == null) continue;
                                                ((kotlin.reflect.KMutableProperty0)new kotlin.jvm.internal.MutablePropertyReference0Impl(dsl){

                                                    public Object get() {
                                                        return ((gateway.v1.AllowedPiiKt$Dsl)this.receiver).getIdfv();
                                                    }

                                                    public void set(Object object) {
                                                        ((gateway.v1.AllowedPiiKt$Dsl)this.receiver).setIdfv((java.lang.Boolean)object);
                                                    }
                                                }).set((Object)kotlin.coroutines.jvm.internal.Boxing.boxBoolean((boolean)bl));
                                            } while (!mutableStateFlow.compareAndSet(object2, (Object)dsl._build()));
                                            return Unit.INSTANCE;
                                        }
                                        illegalStateException = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw illegalStateException;
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 21;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 20: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(this.this$0, null){
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        if (this.label == 0) {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            String string2 = android.util.Base64.encodeToString((byte[])((gateway.v1.AllowedPiiOuterClass$AllowedPii)HandleAndroidInvocationsUseCase.access$getDeviceInfoRepository$p(this.this$0).getAllowedPii().getValue()).toByteArray(), (int)2);
                                            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"encodeToString(deviceInf\u2026eArray(), Base64.NO_WRAP)");
                                            return string2;
                                        }
                                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 20;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 19: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(this.this$0, null){
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64((com.google.protobuf.ByteString)((com.google.protobuf.ByteString)object));
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            SessionRepository sessionRepository = HandleAndroidInvocationsUseCase.access$getSessionRepository$p(this.this$0);
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            object = sessionRepository.getPrivacy(continuation);
                                            if (object != object2) return com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64((com.google.protobuf.ByteString)((com.google.protobuf.ByteString)object));
                                            return object2;
                                        }
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 19;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 18: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Unit>, Object>(this.this$0, invocation, null){
                                    final /* synthetic */ Invocation $it;
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        this.$it = invocation;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<? super Unit> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return Unit.INSTANCE;
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            SessionRepository sessionRepository = HandleAndroidInvocationsUseCase.access$getSessionRepository$p(this.this$0);
                                            Object object3 = this.$it.getParameters()[0];
                                            Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                            byte[] arrby = android.util.Base64.decode((String)((String)object3), (int)2);
                                            Intrinsics.checkNotNullExpressionValue((Object)arrby, (String)"decode(it.parameters[0] as String, Base64.NO_WRAP)");
                                            com.google.protobuf.ByteString byteString = com.google.protobuf.kotlin.ByteStringsKt.toByteString((byte[])arrby);
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            if (sessionRepository.setPrivacy(byteString, continuation) != object2) return Unit.INSTANCE;
                                            return object2;
                                        }
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 18;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 17: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Unit>, Object>(this.this$0, invocation, null){
                                    final /* synthetic */ Invocation $it;
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        this.$it = invocation;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<? super Unit> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return Unit.INSTANCE;
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            SessionRepository sessionRepository = HandleAndroidInvocationsUseCase.access$getSessionRepository$p(this.this$0);
                                            Object object3 = this.$it.getParameters()[0];
                                            Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                            byte[] arrby = android.util.Base64.decode((String)((String)object3), (int)2);
                                            Intrinsics.checkNotNullExpressionValue((Object)arrby, (String)"decode(it.parameters[0] as String, Base64.NO_WRAP)");
                                            com.google.protobuf.ByteString byteString = com.google.protobuf.kotlin.ByteStringsKt.toByteString((byte[])arrby);
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            if (sessionRepository.setPrivacyFsm(byteString, continuation) != object2) return Unit.INSTANCE;
                                            return object2;
                                        }
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 17;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 16: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(this.this$0, null){
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64((com.google.protobuf.ByteString)((com.google.protobuf.ByteString)object));
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            SessionRepository sessionRepository = HandleAndroidInvocationsUseCase.access$getSessionRepository$p(this.this$0);
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            object = sessionRepository.getPrivacyFsm(continuation);
                                            if (object != object2) return com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64((com.google.protobuf.ByteString)((com.google.protobuf.ByteString)object));
                                            return object2;
                                        }
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 16;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 15: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(invocation, null){
                                    final /* synthetic */ Invocation $it;
                                    Object L$0;
                                    int label;
                                    {
                                        this.$it = invocation;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 == 1) {
                                                (Invocation)this.L$0;
                                                kotlin.ResultKt.throwOnFailure((Object)object);
                                                return object;
                                            }
                                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.ResultKt.throwOnFailure((Object)object);
                                        Invocation invocation = this.$it;
                                        this.L$0 = invocation;
                                        this.label = 1;
                                        Continuation continuation = (Continuation)this;
                                        kotlin.coroutines.SafeContinuation safeContinuation = new kotlin.coroutines.SafeContinuation(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted((Continuation)continuation));
                                        Continuation continuation2 = (Continuation)safeContinuation;
                                        Object object3 = invocation.getParameters()[0];
                                        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                        String string2 = (String)object3;
                                        Object object4 = invocation.getParameters()[1];
                                        Intrinsics.checkNotNull((Object)object4, (String)"null cannot be cast to non-null type kotlin.String");
                                        com.unity3d.services.core.api.Storage.set(string2, (String)object4, invocation.getParameters()[2], (com.unity3d.services.core.webview.bridge.WebViewCallback)new com.unity3d.ads.core.utils.ContinuationFromCallback(continuation2));
                                        Object object5 = safeContinuation.getOrThrow();
                                        if (object5 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended((Continuation)continuation);
                                        }
                                        if (object5 == object2) {
                                            return object2;
                                        }
                                        return object5;
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 15;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 14: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(invocation, null){
                                    final /* synthetic */ Invocation $it;
                                    Object L$0;
                                    int label;
                                    {
                                        this.$it = invocation;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 == 1) {
                                                (Invocation)this.L$0;
                                                kotlin.ResultKt.throwOnFailure((Object)object);
                                                return object;
                                            }
                                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.ResultKt.throwOnFailure((Object)object);
                                        Invocation invocation = this.$it;
                                        this.L$0 = invocation;
                                        this.label = 1;
                                        Continuation continuation = (Continuation)this;
                                        kotlin.coroutines.SafeContinuation safeContinuation = new kotlin.coroutines.SafeContinuation(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted((Continuation)continuation));
                                        Continuation continuation2 = (Continuation)safeContinuation;
                                        Object object3 = invocation.getParameters()[0];
                                        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                        String string2 = (String)object3;
                                        Object object4 = invocation.getParameters()[1];
                                        Intrinsics.checkNotNull((Object)object4, (String)"null cannot be cast to non-null type kotlin.String");
                                        com.unity3d.services.core.api.Storage.get(string2, (String)object4, (com.unity3d.services.core.webview.bridge.WebViewCallback)new com.unity3d.ads.core.utils.ContinuationFromCallback(continuation2));
                                        Object object5 = safeContinuation.getOrThrow();
                                        if (object5 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended((Continuation)continuation);
                                        }
                                        if (object5 == object2) {
                                            return object2;
                                        }
                                        return object5;
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 14;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 13: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(invocation, null){
                                    final /* synthetic */ Invocation $it;
                                    Object L$0;
                                    int label;
                                    {
                                        this.$it = invocation;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 == 1) {
                                                (Invocation)this.L$0;
                                                kotlin.ResultKt.throwOnFailure((Object)object);
                                                return object;
                                            }
                                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.ResultKt.throwOnFailure((Object)object);
                                        Invocation invocation = this.$it;
                                        this.L$0 = invocation;
                                        this.label = 1;
                                        Continuation continuation = (Continuation)this;
                                        kotlin.coroutines.SafeContinuation safeContinuation = new kotlin.coroutines.SafeContinuation(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted((Continuation)continuation));
                                        Continuation continuation2 = (Continuation)safeContinuation;
                                        Object object3 = invocation.getParameters()[0];
                                        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                        String string2 = (String)object3;
                                        Object object4 = invocation.getParameters()[1];
                                        Intrinsics.checkNotNull((Object)object4, (String)"null cannot be cast to non-null type kotlin.String");
                                        String string3 = (String)object4;
                                        Object object5 = invocation.getParameters()[2];
                                        Intrinsics.checkNotNull((Object)object5, (String)"null cannot be cast to non-null type kotlin.Boolean");
                                        com.unity3d.services.core.api.Storage.getKeys(string2, string3, (java.lang.Boolean)object5, (com.unity3d.services.core.webview.bridge.WebViewCallback)new com.unity3d.ads.core.utils.ContinuationFromCallback(continuation2));
                                        Object object6 = safeContinuation.getOrThrow();
                                        if (object6 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended((Continuation)continuation);
                                        }
                                        if (object6 == object2) {
                                            return object2;
                                        }
                                        return object6;
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 13;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 12: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(invocation, null){
                                    final /* synthetic */ Invocation $it;
                                    Object L$0;
                                    int label;
                                    {
                                        this.$it = invocation;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 == 1) {
                                                (Invocation)this.L$0;
                                                kotlin.ResultKt.throwOnFailure((Object)object);
                                                return object;
                                            }
                                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.ResultKt.throwOnFailure((Object)object);
                                        Invocation invocation = this.$it;
                                        this.L$0 = invocation;
                                        this.label = 1;
                                        Continuation continuation = (Continuation)this;
                                        kotlin.coroutines.SafeContinuation safeContinuation = new kotlin.coroutines.SafeContinuation(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted((Continuation)continuation));
                                        Continuation continuation2 = (Continuation)safeContinuation;
                                        Object object3 = invocation.getParameters()[0];
                                        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                        com.unity3d.services.core.api.Storage.read((String)object3, (com.unity3d.services.core.webview.bridge.WebViewCallback)new com.unity3d.ads.core.utils.ContinuationFromCallback(continuation2));
                                        Object object4 = safeContinuation.getOrThrow();
                                        if (object4 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended((Continuation)continuation);
                                        }
                                        if (object4 == object2) {
                                            return object2;
                                        }
                                        return object4;
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 12;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 11: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(invocation, null){
                                    final /* synthetic */ Invocation $it;
                                    Object L$0;
                                    int label;
                                    {
                                        this.$it = invocation;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 == 1) {
                                                (Invocation)this.L$0;
                                                kotlin.ResultKt.throwOnFailure((Object)object);
                                                return object;
                                            }
                                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.ResultKt.throwOnFailure((Object)object);
                                        Invocation invocation = this.$it;
                                        this.L$0 = invocation;
                                        this.label = 1;
                                        Continuation continuation = (Continuation)this;
                                        kotlin.coroutines.SafeContinuation safeContinuation = new kotlin.coroutines.SafeContinuation(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted((Continuation)continuation));
                                        Continuation continuation2 = (Continuation)safeContinuation;
                                        Object object3 = invocation.getParameters()[0];
                                        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                        String string2 = (String)object3;
                                        Object object4 = invocation.getParameters()[1];
                                        Intrinsics.checkNotNull((Object)object4, (String)"null cannot be cast to non-null type kotlin.String");
                                        com.unity3d.services.core.api.Storage.delete(string2, (String)object4, (com.unity3d.services.core.webview.bridge.WebViewCallback)new com.unity3d.ads.core.utils.ContinuationFromCallback(continuation2));
                                        Object object5 = safeContinuation.getOrThrow();
                                        if (object5 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended((Continuation)continuation);
                                        }
                                        if (object5 == object2) {
                                            return object2;
                                        }
                                        return object5;
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 11;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 10: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(invocation, null){
                                    final /* synthetic */ Invocation $it;
                                    Object L$0;
                                    int label;
                                    {
                                        this.$it = invocation;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 == 1) {
                                                (Invocation)this.L$0;
                                                kotlin.ResultKt.throwOnFailure((Object)object);
                                                return object;
                                            }
                                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.ResultKt.throwOnFailure((Object)object);
                                        Invocation invocation = this.$it;
                                        this.L$0 = invocation;
                                        this.label = 1;
                                        Continuation continuation = (Continuation)this;
                                        kotlin.coroutines.SafeContinuation safeContinuation = new kotlin.coroutines.SafeContinuation(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted((Continuation)continuation));
                                        Continuation continuation2 = (Continuation)safeContinuation;
                                        Object object3 = invocation.getParameters()[0];
                                        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                        com.unity3d.services.core.api.Storage.clear((String)object3, (com.unity3d.services.core.webview.bridge.WebViewCallback)new com.unity3d.ads.core.utils.ContinuationFromCallback(continuation2));
                                        Object object4 = safeContinuation.getOrThrow();
                                        if (object4 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended((Continuation)continuation);
                                        }
                                        if (object4 == object2) {
                                            return object2;
                                        }
                                        return object4;
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 10;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 9: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(invocation, null){
                                    final /* synthetic */ Invocation $it;
                                    Object L$0;
                                    int label;
                                    {
                                        this.$it = invocation;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 == 1) {
                                                (Invocation)this.L$0;
                                                kotlin.ResultKt.throwOnFailure((Object)object);
                                                return object;
                                            }
                                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.ResultKt.throwOnFailure((Object)object);
                                        Invocation invocation = this.$it;
                                        this.L$0 = invocation;
                                        this.label = 1;
                                        Continuation continuation = (Continuation)this;
                                        kotlin.coroutines.SafeContinuation safeContinuation = new kotlin.coroutines.SafeContinuation(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted((Continuation)continuation));
                                        Continuation continuation2 = (Continuation)safeContinuation;
                                        Object object3 = invocation.getParameters()[0];
                                        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                        com.unity3d.services.core.api.Storage.write((String)object3, (com.unity3d.services.core.webview.bridge.WebViewCallback)new com.unity3d.ads.core.utils.ContinuationFromCallback(continuation2));
                                        Object object4 = safeContinuation.getOrThrow();
                                        if (object4 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended((Continuation)continuation);
                                        }
                                        if (object4 == object2) {
                                            return object2;
                                        }
                                        return object4;
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 9;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 8: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Unit>, Object>(invocation, this.this$0, null){
                                    final /* synthetic */ Invocation $it;
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.$it = invocation;
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<? super Unit> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        if (this.label == 0) {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            Object object2 = this.$it.getParameters()[0];
                                            Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.String");
                                            String string2 = (String)object2;
                                            Object object3 = this.$it.getParameters()[1];
                                            Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type org.json.JSONObject");
                                            String string3 = ((org.json.JSONObject)object3).optString("packageName");
                                            HandleAndroidInvocationsUseCase.access$getHandleOpenUrl$p(this.this$0).invoke(string2, string3);
                                            return Unit.INSTANCE;
                                        }
                                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 8;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 7: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Unit>, Object>(this.this$0, invocation, this.$adObject, null){
                                    final /* synthetic */ AdObject $adObject;
                                    final /* synthetic */ Invocation $it;
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        this.$it = invocation;
                                        this.$adObject = adObject;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<? super Unit> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return Unit.INSTANCE;
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            GetOperativeEventApi getOperativeEventApi = HandleAndroidInvocationsUseCase.access$getGetOperativeEventApi$p(this.this$0);
                                            gateway.v1.OperativeEventRequestOuterClass$OperativeEventType operativeEventType = gateway.v1.OperativeEventRequestOuterClass$OperativeEventType.OPERATIVE_EVENT_TYPE_SPECIFIED_BY_AD_PLAYER;
                                            Object object3 = this.$it.getParameters()[0];
                                            Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                                            byte[] arrby = android.util.Base64.decode((String)((String)object3), (int)2);
                                            Intrinsics.checkNotNullExpressionValue((Object)arrby, (String)"decode(it.parameters[0] as String, Base64.NO_WRAP)");
                                            com.google.protobuf.ByteString byteString = com.google.protobuf.kotlin.ByteStringsKt.toByteString((byte[])arrby);
                                            AdObject adObject = this.$adObject;
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            if (getOperativeEventApi.invoke(operativeEventType, adObject, byteString, continuation) != object2) return Unit.INSTANCE;
                                            return object2;
                                        }
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 7;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 6: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(this.this$0, null){
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        if (this.label == 0) {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return kotlin.coroutines.jvm.internal.Boxing.boxDouble((double)HandleAndroidInvocationsUseCase.access$getDeviceInfoRepository$p(this.this$0).getDynamicDeviceInfo().getAndroid().getMaxVolume());
                                        }
                                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 6;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 5: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(this.this$0, null){
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        if (this.label == 0) {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return kotlin.coroutines.jvm.internal.Boxing.boxDouble((double)HandleAndroidInvocationsUseCase.access$getDeviceInfoRepository$p(this.this$0).getDynamicDeviceInfo().getAndroid().getVolume());
                                        }
                                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 5;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 4: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(this.this$0, null){
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        if (this.label == 0) {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return HandleAndroidInvocationsUseCase.access$getDeviceInfoRepository$p(this.this$0).getConnectionTypeStr();
                                        }
                                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 4;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 3: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(this.this$0, null){
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt((int)((gateway.v1.StaticDeviceInfoOuterClass$StaticDeviceInfo)object).getScreenWidth());
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            DeviceInfoRepository deviceInfoRepository = HandleAndroidInvocationsUseCase.access$getDeviceInfoRepository$p(this.this$0);
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            object = deviceInfoRepository.staticDeviceInfo(continuation);
                                            if (object != object2) return kotlin.coroutines.jvm.internal.Boxing.boxInt((int)((gateway.v1.StaticDeviceInfoOuterClass$StaticDeviceInfo)object).getScreenWidth());
                                            return object2;
                                        }
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 3;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 2: {
                                Function1 function1 = (Function1)new Function1<Continuation<? super Object>, Object>(this.this$0, null){
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt((int)((gateway.v1.StaticDeviceInfoOuterClass$StaticDeviceInfo)object).getScreenHeight());
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            DeviceInfoRepository deviceInfoRepository = HandleAndroidInvocationsUseCase.access$getDeviceInfoRepository$p(this.this$0);
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            object = deviceInfoRepository.staticDeviceInfo(continuation);
                                            if (object != object2) return kotlin.coroutines.jvm.internal.Boxing.boxInt((int)((gateway.v1.StaticDeviceInfoOuterClass$StaticDeviceInfo)object).getScreenHeight());
                                            return object2;
                                        }
                                    }
                                };
                                Continuation continuation = (Continuation)this;
                                this.label = 2;
                                if (invocation.handle(function1, continuation) != object2) break block0;
                                return object2;
                            }
                            case 1: {
                                Function1<Continuation<? super Object>, Object> function1 = new Function1<Continuation<? super Object>, Object>(this.$adData, this.$impressionConfig, this.$adDataRefreshToken, this.this$0, null){
                                    final /* synthetic */ String $adData;
                                    final /* synthetic */ String $adDataRefreshToken;
                                    final /* synthetic */ String $impressionConfig;
                                    Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    int label;
                                    final /* synthetic */ HandleAndroidInvocationsUseCase this$0;
                                    {
                                        this.$adData = string2;
                                        this.$impressionConfig = string3;
                                        this.$adDataRefreshToken = string4;
                                        this.this$0 = handleAndroidInvocationsUseCase;
                                        super(1, continuation);
                                    }

                                    public final Continuation<Unit> create(Continuation<?> continuation) {
                                        Function1<Continuation<? super Object>, Object> function1 = new /* invalid duplicate definition of identical inner class */;
                                        return (Continuation)function1;
                                    }

                                    public final Object invoke(Continuation<Object> continuation) {
                                        return (this.create(continuation)).invokeSuspend((Object)Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        java.util.Map map;
                                        java.util.Map map2;
                                        String string2;
                                        Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n2 = this.label;
                                        if (n2 != 0) {
                                            if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            map2 = (java.util.Map)this.L$2;
                                            string2 = (String)this.L$1;
                                            map = (java.util.Map)this.L$0;
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                        } else {
                                            kotlin.ResultKt.throwOnFailure((Object)object);
                                            String string3 = this.$adData;
                                            String string4 = this.$impressionConfig;
                                            String string5 = this.$adDataRefreshToken;
                                            HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase = this.this$0;
                                            java.util.Map map3 = kotlin.collections.MapsKt.createMapBuilder();
                                            map3.put((Object)"adData", (Object)string3);
                                            map3.put((Object)"impressionConfig", (Object)string4);
                                            map3.put((Object)"adDataRefreshToken", (Object)string5);
                                            string2 = "nativeContext";
                                            GetAndroidAdPlayerContext getAndroidAdPlayerContext = HandleAndroidInvocationsUseCase.access$getGetAndroidAdPlayerContext$p(handleAndroidInvocationsUseCase);
                                            this.L$0 = map3;
                                            this.L$1 = string2;
                                            this.L$2 = map3;
                                            this.label = 1;
                                            object = getAndroidAdPlayerContext.invoke((Continuation)this);
                                            if (object == object2) {
                                                return object2;
                                            }
                                            map = map2 = map3;
                                        }
                                        map2.put((Object)string2, object);
                                        return kotlin.collections.MapsKt.build((java.util.Map)map);
                                    }
                                };
                                Function1 function12 = (Function1)function1;
                                Continuation continuation = (Continuation)this;
                                this.label = 1;
                                if (invocation.handle(function12, continuation) != object2) break block0;
                                return object2;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        return FlowKt.onEach((Flow)flow, (Function2)((Function2)function2));
    }

    @Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/unity3d/ads/core/domain/HandleAndroidInvocationsUseCase$Companion;", "", "()V", "KEY_AD_DATA", "", "KEY_AD_DATA_REFRESH_TOKEN", "KEY_IMPRESSION_CONFIG", "KEY_NATIVE_CONTEXT", "KEY_PACKAGE_NAME", "KEY_TRACKING_TOKEN", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}

