/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.ads.IUnityAdsLoadListener
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsLoadError
 *  com.unity3d.ads.core.data.repository.SessionRepository
 *  com.unity3d.ads.core.domain.LegacyLoadUseCase$loadFailure
 *  com.unity3d.ads.core.domain.LegacyLoadUseCase$loadStart
 *  com.unity3d.ads.core.domain.LegacyLoadUseCase$loadSuccess
 *  com.unity3d.ads.core.domain.Load
 *  com.unity3d.ads.core.domain.SendDiagnosticEvent
 *  com.unity3d.ads.core.domain.SendDiagnosticEvent$DefaultImpls
 *  com.unity3d.ads.core.extensions.InitializationStatusReaderExtensionKt
 *  com.unity3d.ads.core.extensions.UnityAdsLoadErrorMapperExtensionKt
 *  com.unity3d.services.core.properties.SdkProperties
 *  com.unity3d.services.core.properties.SdkProperties$InitializationState
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.IllegalStateException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.Map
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 *  org.json.JSONObject
 */
package com.unity3d.ads.core.domain;

import android.content.Context;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.Load;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.InitializationStatusReaderExtensionKt;
import com.unity3d.ads.core.extensions.TimestampExtensionsKt;
import com.unity3d.ads.core.extensions.UnityAdsLoadErrorMapperExtensionKt;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.SdkProperties;
import dalvik.annotation.SourceDebugExtension;
import java.util.Map;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@SourceDebugExtension(value="SMAP\nLegacyLoadUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyLoadUseCase.kt\ncom/unity3d/ads/core/domain/LegacyLoadUseCase\n+ 2 AdResponseKt.kt\ngateway/v1/AdResponseKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n8#2:147\n1#3:148\n*S KotlinDebug\n*F\n+ 1 LegacyLoadUseCase.kt\ncom/unity3d/ads/core/domain/LegacyLoadUseCase\n*L\n64#1:147\n64#1:148\n*E\n")
@Metadata(d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J3\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0086B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001eJ=\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010#J\u0011\u0010$\u001a\u00020!H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010%J+\u0010&\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010'R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006)"}, d2={"Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;", "", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "load", "Lcom/unity3d/ads/core/domain/Load;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "adRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/Load;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/AdRepository;)V", "getAdMarkup", "", "unityAdsLoadOptions", "Lcom/unity3d/ads/UnityAdsLoadOptions;", "getOpportunityId", "getTags", "", "reason", "Lcom/unity3d/ads/UnityAds$UnityAdsLoadError;", "invoke", "", "context", "Landroid/content/Context;", "placement", "loadOptions", "unityLoadListener", "Lcom/unity3d/ads/IUnityAdsLoadListener;", "(Landroid/content/Context;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/IUnityAdsLoadListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadFailure", "startTime", "", "message", "(JLcom/unity3d/ads/UnityAds$UnityAdsLoadError;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/IUnityAdsLoadListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadStart", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSuccess", "(JLjava/lang/String;Lcom/unity3d/ads/IUnityAdsLoadListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class LegacyLoadUseCase {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_AD_MARKUP = "adMarkup";
    public static final String KEY_OBJECT_ID = "objectId";
    private final AdRepository adRepository;
    private final CoroutineDispatcher dispatcher;
    private final Load load;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    public LegacyLoadUseCase(CoroutineDispatcher coroutineDispatcher, Load load2, SendDiagnosticEvent sendDiagnosticEvent, SessionRepository sessionRepository, AdRepository adRepository) {
        Intrinsics.checkNotNullParameter((Object)coroutineDispatcher, (String)"dispatcher");
        Intrinsics.checkNotNullParameter((Object)load2, (String)"load");
        Intrinsics.checkNotNullParameter((Object)sendDiagnosticEvent, (String)"sendDiagnosticEvent");
        Intrinsics.checkNotNullParameter((Object)sessionRepository, (String)"sessionRepository");
        Intrinsics.checkNotNullParameter((Object)adRepository, (String)"adRepository");
        this.dispatcher = coroutineDispatcher;
        this.load = load2;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.sessionRepository = sessionRepository;
        this.adRepository = adRepository;
    }

    public static final /* synthetic */ Load access$getLoad$p(LegacyLoadUseCase legacyLoadUseCase) {
        return legacyLoadUseCase.load;
    }

    public static final /* synthetic */ Object access$loadFailure(LegacyLoadUseCase legacyLoadUseCase, long l2, UnityAds.UnityAdsLoadError unityAdsLoadError, String string2, String string3, IUnityAdsLoadListener iUnityAdsLoadListener, Continuation continuation) {
        return legacyLoadUseCase.loadFailure(l2, unityAdsLoadError, string2, string3, iUnityAdsLoadListener, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ Object access$loadStart(LegacyLoadUseCase legacyLoadUseCase, Continuation continuation) {
        return legacyLoadUseCase.loadStart((Continuation<? super Long>)continuation);
    }

    public static final /* synthetic */ Object access$loadSuccess(LegacyLoadUseCase legacyLoadUseCase, long l2, String string2, IUnityAdsLoadListener iUnityAdsLoadListener, Continuation continuation) {
        return legacyLoadUseCase.loadSuccess(l2, string2, iUnityAdsLoadListener, (Continuation<? super Unit>)continuation);
    }

    private final String getAdMarkup(UnityAdsLoadOptions unityAdsLoadOptions) {
        Object object;
        JSONObject jSONObject = unityAdsLoadOptions.getData();
        if (jSONObject != null && (object = jSONObject.opt(KEY_AD_MARKUP)) != null) {
            return object.toString();
        }
        return null;
    }

    private final String getOpportunityId(UnityAdsLoadOptions unityAdsLoadOptions) {
        Object object;
        JSONObject jSONObject = unityAdsLoadOptions.getData();
        if (jSONObject != null && (object = jSONObject.opt(KEY_OBJECT_ID)) != null) {
            return object.toString();
        }
        return null;
    }

    private final Map<String, String> getTags(UnityAds.UnityAdsLoadError unityAdsLoadError) {
        SdkProperties.InitializationState initializationState = SdkProperties.getCurrentInitializationState();
        Pair[] arrpair = new Pair[1];
        Intrinsics.checkNotNullExpressionValue((Object)initializationState, (String)"initState");
        arrpair[0] = TuplesKt.to((Object)"state", (Object)InitializationStatusReaderExtensionKt.getInitializationStateString((SdkProperties.InitializationState)initializationState).toString());
        Map map = MapsKt.mutableMapOf((Pair[])arrpair);
        if (unityAdsLoadError != null) {
            map.put((Object)"reason", (Object)UnityAdsLoadErrorMapperExtensionKt.toDiagnosticReason((UnityAds.UnityAdsLoadError)unityAdsLoadError));
            map.put((Object)"operation", (Object)OperationType.LOAD.toString());
        }
        return map;
    }

    static /* synthetic */ Map getTags$default(LegacyLoadUseCase legacyLoadUseCase, UnityAds.UnityAdsLoadError unityAdsLoadError, int n2, Object object) {
        if ((n2 & 1) != 0) {
            unityAdsLoadError = null;
        }
        return legacyLoadUseCase.getTags(unityAdsLoadError);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private final Object loadFailure(long var1_1, UnityAds.UnityAdsLoadError var3_2, String var4_3, String var5_4, IUnityAdsLoadListener var6_5, Continuation<? super Unit> var7_6) {
        var8_7 = var3_2;
        var9_8 = var5_4;
        if (!(var7_6 instanceof loadFailure.1)) ** GOTO lbl-1000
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
                final /* synthetic */ LegacyLoadUseCase this$0;
                {
                    this.this$0 = legacyLoadUseCase;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return LegacyLoadUseCase.access$loadFailure(this.this$0, 0L, null, null, null, null, (Continuation)this);
                }
            };
        }
        var11_10 = var10_9.result;
        var12_11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var13_12 = var10_9.label;
        if (var13_12 != 0) {
            if (var13_12 != 1) {
                if (var13_12 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                ResultKt.throwOnFailure((Object)var11_10);
                return var11_10;
            }
            var32_13 = (IUnityAdsLoadListener)var10_9.L$4;
            var33_14 = (String)var10_9.L$3;
            var34_15 = (String)var10_9.L$2;
            var35_16 = (UnityAds.UnityAdsLoadError)var10_9.L$1;
            var25_17 = (LegacyLoadUseCase)var10_9.L$0;
            ResultKt.throwOnFailure((Object)var11_10);
            var26_18 = var34_15;
            var9_8 = var33_14;
            var27_19 = var32_13;
            var8_7 = var35_16;
        } else {
            ResultKt.throwOnFailure((Object)var11_10);
            var14_20 = new StringBuilder();
            var14_20.append("Unity Ads Load Failure for placement: ");
            var14_20.append(var9_8);
            var14_20.append(" reason: ");
            var14_20.append((Object)var8_7);
            var14_20.append(" :: ");
            var14_20.append(var4_3);
            DeviceLog.debug(var14_20.toString());
            var21_21 = var8_7 == UnityAds.UnityAdsLoadError.TIMEOUT ? "native_load_timeout" : "native_load_failure_time";
            var22_22 = this.sendDiagnosticEvent;
            var23_23 = Boxing.boxLong((long)TimestampExtensionsKt.duration(var1_1));
            var24_24 = this.getTags(var8_7);
            var10_9.L$0 = this;
            var10_9.L$1 = var8_7;
            var10_9.L$2 = var4_3;
            var10_9.L$3 = var9_8;
            var10_9.L$4 = var6_5;
            var10_9.label = 1;
            if (SendDiagnosticEvent.DefaultImpls.invoke$default((SendDiagnosticEvent)var22_22, (String)var21_21, (Long)var23_23, var24_24, null, (Continuation)var10_9, (int)8, null) == var12_11) {
                return var12_11;
            }
            var25_17 = this;
            var26_18 = var4_3;
            var27_19 = var6_5;
        }
        var28_25 = (CoroutineContext)var25_17.dispatcher;
        var29_26 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var27_19, var9_8, var8_7, var26_18, null){
            final /* synthetic */ String $message;
            final /* synthetic */ String $placement;
            final /* synthetic */ UnityAds.UnityAdsLoadError $reason;
            final /* synthetic */ IUnityAdsLoadListener $unityLoadListener;
            int label;
            {
                this.$unityLoadListener = iUnityAdsLoadListener;
                this.$placement = string2;
                this.$reason = unityAdsLoadError;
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
                    IUnityAdsLoadListener iUnityAdsLoadListener = this.$unityLoadListener;
                    if (iUnityAdsLoadListener != null) {
                        iUnityAdsLoadListener.onUnityAdsFailedToLoad(this.$placement, this.$reason, this.$message);
                        return Unit.INSTANCE;
                    }
                    return null;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
        var30_27 = (Function2)var29_26;
        var10_9.L$0 = null;
        var10_9.L$1 = null;
        var10_9.L$2 = null;
        var10_9.L$3 = null;
        var10_9.L$4 = null;
        var10_9.label = 2;
        var31_28 = BuildersKt.withContext((CoroutineContext)var28_25, (Function2)var30_27, (Continuation)var10_9);
        if (var31_28 != var12_11) return var31_28;
        return var12_11;
    }

    static /* synthetic */ Object loadFailure$default(LegacyLoadUseCase legacyLoadUseCase, long l2, UnityAds.UnityAdsLoadError unityAdsLoadError, String string2, String string3, IUnityAdsLoadListener iUnityAdsLoadListener, Continuation continuation, int n2, Object object) {
        String string4 = (n2 & 4) != 0 ? "" : string2;
        return legacyLoadUseCase.loadFailure(l2, unityAdsLoadError, string4, string3, iUnityAdsLoadListener, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private final Object loadStart(Continuation<? super Long> var1_1) {
        if (!(var1_1 instanceof loadStart.1)) ** GOTO lbl-1000
        var2_2 = var1_1;
        if ((Integer.MIN_VALUE & var2_2.label) != 0) {
            var2_2.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var2_2 = new ContinuationImpl(this, var1_1){
                long J$0;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ LegacyLoadUseCase this$0;
                {
                    this.this$0 = legacyLoadUseCase;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return LegacyLoadUseCase.access$loadStart(this.this$0, (Continuation)this);
                }
            };
        }
        var3_3 = var2_2;
        var4_4 = var3_3.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var6_6 = var3_3.label;
        if (var6_6 != 0) {
            if (var6_6 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            var10_7 = var3_3.J$0;
            ResultKt.throwOnFailure((Object)var4_4);
            return Boxing.boxLong((long)var10_7);
        }
        ResultKt.throwOnFailure((Object)var4_4);
        var7_8 = System.nanoTime();
        var9_9 = this.sendDiagnosticEvent;
        var3_3.J$0 = var7_8;
        var3_3.label = 1;
        if (SendDiagnosticEvent.DefaultImpls.invoke$default((SendDiagnosticEvent)var9_9, (String)"native_load_started", null, null, null, (Continuation)var3_3, (int)14, null) == var5_5) {
            return var5_5;
        }
        var10_7 = var7_8;
        return Boxing.boxLong((long)var10_7);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private final Object loadSuccess(long var1_1, String var3_2, IUnityAdsLoadListener var4_3, Continuation<? super Unit> var5_4) {
        var6_5 = var3_2;
        if (!(var5_4 instanceof loadSuccess.1)) ** GOTO lbl-1000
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
                final /* synthetic */ LegacyLoadUseCase this$0;
                {
                    this.this$0 = legacyLoadUseCase;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return LegacyLoadUseCase.access$loadSuccess(this.this$0, 0L, null, null, (Continuation)this);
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
            var22_10 = (IUnityAdsLoadListener)var7_6.L$2;
            var23_11 = (String)var7_6.L$1;
            var18_12 = (LegacyLoadUseCase)var7_6.L$0;
            ResultKt.throwOnFailure((Object)var8_7);
            var17_13 = var22_10;
            var6_5 = var23_11;
        } else {
            ResultKt.throwOnFailure((Object)var8_7);
            var11_14 = new StringBuilder();
            var11_14.append("Unity Ads Load Success for placement: ");
            var11_14.append(var6_5);
            DeviceLog.debug(var11_14.toString());
            var14_15 = this.sendDiagnosticEvent;
            var15_16 = Boxing.boxLong((long)TimestampExtensionsKt.duration(var1_1));
            var16_17 = LegacyLoadUseCase.getTags$default(this, null, 1, null);
            var7_6.L$0 = this;
            var7_6.L$1 = var6_5;
            var17_13 = var4_3;
            var7_6.L$2 = var17_13;
            var7_6.label = 1;
            if (SendDiagnosticEvent.DefaultImpls.invoke$default((SendDiagnosticEvent)var14_15, (String)"native_load_success_time", (Long)var15_16, (Map)var16_17, null, (Continuation)var7_6, (int)8, null) == var9_8) {
                return var9_8;
            }
            var18_12 = this;
        }
        var19_18 = (CoroutineContext)var18_12.dispatcher;
        var20_19 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var17_13, var6_5, null){
            final /* synthetic */ String $placement;
            final /* synthetic */ IUnityAdsLoadListener $unityLoadListener;
            int label;
            {
                this.$unityLoadListener = iUnityAdsLoadListener;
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
                    IUnityAdsLoadListener iUnityAdsLoadListener = this.$unityLoadListener;
                    if (iUnityAdsLoadListener != null) {
                        iUnityAdsLoadListener.onUnityAdsAdLoaded(this.$placement);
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
        var21_20 = BuildersKt.withContext((CoroutineContext)var19_18, (Function2)var20_19, (Continuation)var7_6);
        if (var21_20 != var9_8) return var21_20;
        return var9_8;
    }

    /*
     * Exception decompiling
     */
    public final Object invoke(Context var1_1, String var2_2, UnityAdsLoadOptions var3_3, IUnityAdsLoadListener var4_4, Continuation<? super Unit> var5_5) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [15[CASE]], but top level block is 1[TRYBLOCK]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    @Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/unity3d/ads/core/domain/LegacyLoadUseCase$Companion;", "", "()V", "KEY_AD_MARKUP", "", "KEY_OBJECT_ID", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}

