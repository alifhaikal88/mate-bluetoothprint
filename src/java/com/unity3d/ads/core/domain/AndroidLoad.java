/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.protobuf.ByteString
 *  com.unity3d.ads.core.data.repository.SessionRepository
 *  com.unity3d.ads.core.domain.AndroidLoad$invoke
 *  com.unity3d.ads.core.domain.GetAdRequest
 *  com.unity3d.ads.core.domain.GetRequestPolicy
 *  com.unity3d.ads.core.domain.HandleGatewayAdResponse
 *  com.unity3d.ads.core.domain.Load
 *  com.unity3d.ads.gatewayclient.GatewayClient
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 */
package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidLoad;
import com.unity3d.ads.core.domain.GetAdRequest;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.HandleGatewayAdResponse;
import com.unity3d.ads.core.domain.Load;
import com.unity3d.ads.gatewayclient.GatewayClient;
import gateway.v1.AdResponseOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J1\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0096B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001c"}, d2={"Lcom/unity3d/ads/core/domain/AndroidLoad;", "Lcom/unity3d/ads/core/domain/Load;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getAdRequest", "Lcom/unity3d/ads/core/domain/GetAdRequest;", "getRequestPolicy", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "handleGatewayAdResponse", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "gatewayClient", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "adRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/GetAdRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/data/repository/AdRepository;)V", "invoke", "Lcom/unity3d/ads/core/data/model/LoadResult;", "context", "Landroid/content/Context;", "placement", "", "opportunityId", "Lcom/google/protobuf/ByteString;", "loadAdResponse", "Lgateway/v1/AdResponseOuterClass$AdResponse;", "(Landroid/content/Context;Ljava/lang/String;Lcom/google/protobuf/ByteString;Lgateway/v1/AdResponseOuterClass$AdResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class AndroidLoad
implements Load {
    private final AdRepository adRepository;
    private final CoroutineDispatcher defaultDispatcher;
    private final GatewayClient gatewayClient;
    private final GetAdRequest getAdRequest;
    private final GetRequestPolicy getRequestPolicy;
    private final HandleGatewayAdResponse handleGatewayAdResponse;
    private final SessionRepository sessionRepository;

    public AndroidLoad(CoroutineDispatcher coroutineDispatcher, GetAdRequest getAdRequest, GetRequestPolicy getRequestPolicy, HandleGatewayAdResponse handleGatewayAdResponse, SessionRepository sessionRepository, GatewayClient gatewayClient, AdRepository adRepository) {
        Intrinsics.checkNotNullParameter((Object)coroutineDispatcher, (String)"defaultDispatcher");
        Intrinsics.checkNotNullParameter((Object)getAdRequest, (String)"getAdRequest");
        Intrinsics.checkNotNullParameter((Object)getRequestPolicy, (String)"getRequestPolicy");
        Intrinsics.checkNotNullParameter((Object)handleGatewayAdResponse, (String)"handleGatewayAdResponse");
        Intrinsics.checkNotNullParameter((Object)sessionRepository, (String)"sessionRepository");
        Intrinsics.checkNotNullParameter((Object)gatewayClient, (String)"gatewayClient");
        Intrinsics.checkNotNullParameter((Object)adRepository, (String)"adRepository");
        this.defaultDispatcher = coroutineDispatcher;
        this.getAdRequest = getAdRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.handleGatewayAdResponse = handleGatewayAdResponse;
        this.sessionRepository = sessionRepository;
        this.gatewayClient = gatewayClient;
        this.adRepository = adRepository;
    }

    public static final /* synthetic */ AdRepository access$getAdRepository$p(AndroidLoad androidLoad) {
        return androidLoad.adRepository;
    }

    public static final /* synthetic */ GatewayClient access$getGatewayClient$p(AndroidLoad androidLoad) {
        return androidLoad.gatewayClient;
    }

    public static final /* synthetic */ GetAdRequest access$getGetAdRequest$p(AndroidLoad androidLoad) {
        return androidLoad.getAdRequest;
    }

    public static final /* synthetic */ GetRequestPolicy access$getGetRequestPolicy$p(AndroidLoad androidLoad) {
        return androidLoad.getRequestPolicy;
    }

    public static final /* synthetic */ HandleGatewayAdResponse access$getHandleGatewayAdResponse$p(AndroidLoad androidLoad) {
        return androidLoad.handleGatewayAdResponse;
    }

    public static final /* synthetic */ SessionRepository access$getSessionRepository$p(AndroidLoad androidLoad) {
        return androidLoad.sessionRepository;
    }

    public Object invoke(Context context, String string, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Continuation<? super LoadResult> continuation) {
        CoroutineContext coroutineContext = (CoroutineContext)this.defaultDispatcher;
        Function2<CoroutineScope, Continuation<? super LoadResult>, Object> function2 = new Function2<CoroutineScope, Continuation<? super LoadResult>, Object>(this, adResponse, string, byteString, context, null){
            final /* synthetic */ Context $context;
            final /* synthetic */ AdResponseOuterClass.AdResponse $loadAdResponse;
            final /* synthetic */ ByteString $opportunityId;
            final /* synthetic */ String $placement;
            int label;
            final /* synthetic */ AndroidLoad this$0;
            {
                this.this$0 = androidLoad;
                this.$loadAdResponse = adResponse;
                this.$placement = string;
                this.$opportunityId = byteString;
                this.$context = context;
                super(2, continuation);
            }

            public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                Function2<CoroutineScope, Continuation<? super LoadResult>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                return (Continuation)function2;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LoadResult> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
            }

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object var1_1) {
                block18 : {
                    block12 : {
                        block13 : {
                            block17 : {
                                block16 : {
                                    block14 : {
                                        block15 : {
                                            block8 : {
                                                block9 : {
                                                    block10 : {
                                                        block11 : {
                                                            var2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            var3_3 = this.label;
                                                            if (var3_3 == 0) break block8;
                                                            if (var3_3 == 1) break block9;
                                                            if (var3_3 == 2) break block10;
                                                            if (var3_3 == 3) break block11;
                                                            if (var3_3 != 4) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            kotlin.ResultKt.throwOnFailure((Object)var1_1);
                                                            break block12;
                                                        }
                                                        kotlin.ResultKt.throwOnFailure((Object)var1_1);
                                                        break block13;
                                                    }
                                                    kotlin.ResultKt.throwOnFailure((Object)var1_1);
                                                    break block14;
                                                }
                                                kotlin.ResultKt.throwOnFailure((Object)var1_1);
                                                break block15;
                                            }
                                            kotlin.ResultKt.throwOnFailure((Object)var1_1);
                                            if (!AndroidLoad.access$getSessionRepository$p(this.this$0).isSdkInitialized()) {
                                                return new com.unity3d.ads.core.data.model.LoadResult$Failure(com.unity3d.ads.UnityAds$UnityAdsLoadError.INITIALIZE_FAILED, null, null, 6, null);
                                            }
                                            if (this.$loadAdResponse.getAdData().isEmpty()) {
                                                AndroidLoad.access$getSessionRepository$p(this.this$0).incrementLoadRequestCount();
                                                var19_5 = AndroidLoad.access$getGetAdRequest$p(this.this$0);
                                                var20_6 = this.$placement;
                                                var21_7 = this.$opportunityId;
                                                var22_8 = (Continuation)this;
                                                this.label = 1;
                                                var1_1 = var19_5.invoke(var20_6, var21_7, var22_8);
                                                if (var1_1 == var2_2) {
                                                    return var2_2;
                                                } else {
                                                    ** GOTO lbl34
                                                }
                                            }
                                            break block16;
                                        }
                                        var23_9 = (gateway.v1.UniversalRequestOuterClass$UniversalRequest)var1_1;
                                        var24_10 = AndroidLoad.access$getGetRequestPolicy$p(this.this$0).invoke();
                                        var25_11 = AndroidLoad.access$getGatewayClient$p(this.this$0);
                                        var26_12 = com.unity3d.ads.core.data.model.OperationType.LOAD;
                                        var27_13 = (Continuation)this;
                                        this.label = 2;
                                        var1_1 = com.unity3d.ads.gatewayclient.GatewayClient$DefaultImpls.request$default((GatewayClient)var25_11, null, (gateway.v1.UniversalRequestOuterClass$UniversalRequest)var23_9, (com.unity3d.ads.gatewayclient.RequestPolicy)var24_10, (com.unity3d.ads.core.data.model.OperationType)var26_12, (Continuation)var27_13, (int)1, null);
                                        if (var1_1 == var2_2) {
                                            return var2_2;
                                        }
                                    }
                                    var5_14 = ((gateway.v1.UniversalResponseOuterClass$UniversalResponse)var1_1).getPayload().getAdResponse();
                                    break block17;
                                }
                                AndroidLoad.access$getSessionRepository$p(this.this$0).incrementLoadRequestAdmCount();
                                var5_14 = this.$loadAdResponse;
                            }
                            var6_15 = var5_14;
                            var7_16 = AndroidLoad.access$getHandleGatewayAdResponse$p(this.this$0);
                            var8_17 = this.$opportunityId;
                            Intrinsics.checkNotNullExpressionValue((Object)var6_15, (String)"response");
                            var9_18 = this.$context;
                            var10_19 = this.$placement;
                            var11_20 = (Continuation)this;
                            this.label = 3;
                            var1_1 = var7_16.invoke(var8_17, var6_15, var9_18, var10_19, var11_20);
                            if (var1_1 == var2_2) {
                                return var2_2;
                            }
                        }
                        var12_21 = (LoadResult)var1_1;
                        if (var12_21 instanceof com.unity3d.ads.core.data.model.LoadResult$Success) {
                            var14_22 = AndroidLoad.access$getAdRepository$p(this.this$0);
                            var15_23 = this.$opportunityId;
                            var16_24 = (Continuation)this;
                            this.label = 4;
                            var1_1 = var14_22.getAd(var15_23, (Continuation<? super com.unity3d.ads.core.data.model.AdObject>)var16_24);
                            if (var1_1 == var2_2) {
                                return var2_2;
                            } else {
                                ** GOTO lbl73
                            }
                        }
                        break block18;
                    }
                    var17_25 = (com.unity3d.ads.core.data.model.AdObject)var1_1;
                    if (var17_25 != null) return new com.unity3d.ads.core.data.model.LoadResult$Success(var17_25);
                    var18_26 = new com.unity3d.ads.core.data.model.LoadResult$Failure(com.unity3d.ads.UnityAds$UnityAdsLoadError.INTERNAL_ERROR, "[UnityAds] Ad not found", null, 4, null);
                    return var18_26;
                }
                if (var12_21 instanceof com.unity3d.ads.core.data.model.LoadResult$Failure) {
                    return var12_21;
                }
                var13_27 = new kotlin.NoWhenBranchMatchedException();
                throw var13_27;
            }
        };
        return BuildersKt.withContext((CoroutineContext)coroutineContext, (Function2)((Function2)function2), continuation);
    }
}

