/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.core.domain.GetPrivacyUpdateRequest
 *  com.unity3d.ads.core.domain.GetRequestPolicy
 *  com.unity3d.ads.core.domain.SendPrivacyUpdateRequest$invoke
 *  com.unity3d.ads.gatewayclient.GatewayClient
 *  com.unity3d.ads.gatewayclient.GatewayClient$DefaultImpls
 *  gateway.v1.UniversalRequestOuterClass
 *  gateway.v1.UniversalRequestOuterClass$UniversalRequest
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.domain.GetPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.SendPrivacyUpdateRequest;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import gateway.v1.PrivacyUpdateRequestOuterClass;
import gateway.v1.PrivacyUpdateResponseOuterClass;
import gateway.v1.UniversalRequestOuterClass;
import gateway.v1.UniversalResponseOuterClass;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001b\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0086B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000e"}, d2={"Lcom/unity3d/ads/core/domain/SendPrivacyUpdateRequest;", "", "getPrivacyUpdateRequest", "Lcom/unity3d/ads/core/domain/GetPrivacyUpdateRequest;", "getRequestPolicy", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "gatewayClient", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "(Lcom/unity3d/ads/core/domain/GetPrivacyUpdateRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/gatewayclient/GatewayClient;)V", "invoke", "Lgateway/v1/PrivacyUpdateResponseOuterClass$PrivacyUpdateResponse;", "privacyUpdateRequest", "Lgateway/v1/PrivacyUpdateRequestOuterClass$PrivacyUpdateRequest;", "(Lgateway/v1/PrivacyUpdateRequestOuterClass$PrivacyUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class SendPrivacyUpdateRequest {
    private final GatewayClient gatewayClient;
    private final GetPrivacyUpdateRequest getPrivacyUpdateRequest;
    private final GetRequestPolicy getRequestPolicy;

    public SendPrivacyUpdateRequest(GetPrivacyUpdateRequest getPrivacyUpdateRequest, GetRequestPolicy getRequestPolicy, GatewayClient gatewayClient) {
        Intrinsics.checkNotNullParameter((Object)getPrivacyUpdateRequest, (String)"getPrivacyUpdateRequest");
        Intrinsics.checkNotNullParameter((Object)getRequestPolicy, (String)"getRequestPolicy");
        Intrinsics.checkNotNullParameter((Object)gatewayClient, (String)"gatewayClient");
        this.getPrivacyUpdateRequest = getPrivacyUpdateRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.gatewayClient = gatewayClient;
    }

    public static /* synthetic */ Object invoke$default(SendPrivacyUpdateRequest sendPrivacyUpdateRequest, PrivacyUpdateRequestOuterClass.PrivacyUpdateRequest privacyUpdateRequest, Continuation continuation, int n2, Object object) {
        if ((n2 & 1) != 0) {
            privacyUpdateRequest = PrivacyUpdateRequestOuterClass.PrivacyUpdateRequest.getDefaultInstance();
            Intrinsics.checkNotNullExpressionValue((Object)privacyUpdateRequest, (String)"getDefaultInstance()");
        }
        return sendPrivacyUpdateRequest.invoke(privacyUpdateRequest, (Continuation<? super PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse>)continuation);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public final Object invoke(PrivacyUpdateRequestOuterClass.PrivacyUpdateRequest var1_1, Continuation<? super PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse> var2_2) {
        block6 : {
            block7 : {
                block4 : {
                    block5 : {
                        if (!(var2_2 instanceof invoke.1)) ** GOTO lbl-1000
                        var3_3 = var2_2;
                        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
                            var3_3.label += Integer.MIN_VALUE;
                        } else lbl-1000: // 2 sources:
                        {
                            var3_3 = new ContinuationImpl(this, var2_2){
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;
                                final /* synthetic */ SendPrivacyUpdateRequest this$0;
                                {
                                    this.this$0 = sendPrivacyUpdateRequest;
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object object) {
                                    this.result = object;
                                    this.label = Integer.MIN_VALUE | this.label;
                                    return this.this$0.invoke(null, (Continuation<? super PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse>)((Continuation)this));
                                }
                            };
                        }
                        var4_4 = var3_3;
                        var5_5 = var4_4.result;
                        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var7_7 = var4_4.label;
                        if (var7_7 == 0) break block4;
                        if (var7_7 == 1) break block5;
                        if (var7_7 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        ResultKt.throwOnFailure((Object)var5_5);
                        break block6;
                    }
                    var9_8 = (SendPrivacyUpdateRequest)var4_4.L$0;
                    ResultKt.throwOnFailure((Object)var5_5);
                    break block7;
                }
                ResultKt.throwOnFailure((Object)var5_5);
                var8_9 = this.getPrivacyUpdateRequest;
                var4_4.L$0 = this;
                var4_4.label = 1;
                var5_5 = var8_9.invoke(var1_1, (Continuation)var4_4);
                if (var5_5 == var6_6) {
                    return var6_6;
                }
                var9_8 = this;
            }
            var10_10 = (UniversalRequestOuterClass.UniversalRequest)var5_5;
            var11_11 = var9_8.getRequestPolicy.invoke();
            var12_12 = var9_8.gatewayClient;
            var13_13 = OperationType.PRIVACY_UPDATE;
            var4_4.L$0 = null;
            var4_4.label = 2;
            var5_5 = GatewayClient.DefaultImpls.request$default((GatewayClient)var12_12, null, (UniversalRequestOuterClass.UniversalRequest)var10_10, (RequestPolicy)var11_11, (OperationType)var13_13, (Continuation)var4_4, (int)1, null);
            if (var5_5 == var6_6) {
                return var6_6;
            }
        }
        var14_14 = ((UniversalResponseOuterClass.UniversalResponse)var5_5).getPayload().getPrivacyUpdateResponse();
        Intrinsics.checkNotNullExpressionValue((Object)var14_14, (String)"response.payload.privacyUpdateResponse");
        return var14_14;
    }
}

