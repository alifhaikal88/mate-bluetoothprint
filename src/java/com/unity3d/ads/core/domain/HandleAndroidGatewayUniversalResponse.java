/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.ByteString
 *  com.unity3d.ads.core.data.repository.DeviceInfoRepository
 *  com.unity3d.ads.core.data.repository.SessionRepository
 *  com.unity3d.ads.core.domain.HandleAndroidGatewayUniversalResponse$invoke
 *  com.unity3d.ads.core.domain.HandleGatewayUniversalResponse
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.MutableDataOuterClass
 *  gateway.v1.MutableDataOuterClass$MutableData
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.MutableStateFlow
 */
package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleAndroidGatewayUniversalResponse;
import com.unity3d.ads.core.domain.HandleGatewayUniversalResponse;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.AllowedPiiOuterClass;
import gateway.v1.MutableDataOuterClass;
import gateway.v1.SessionCountersOuterClass;
import gateway.v1.UniversalResponseOuterClass;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

@SourceDebugExtension(value="SMAP\nHandleAndroidGatewayUniversalResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandleAndroidGatewayUniversalResponse.kt\ncom/unity3d/ads/core/domain/HandleAndroidGatewayUniversalResponse\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,44:1\n230#2,5:45\n*S KotlinDebug\n*F\n+ 1 HandleAndroidGatewayUniversalResponse.kt\ncom/unity3d/ads/core/domain/HandleAndroidGatewayUniversalResponse\n*L\n23#1:45,5\n*E\n")
@Metadata(d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\f"}, d2={"Lcom/unity3d/ads/core/domain/HandleAndroidGatewayUniversalResponse;", "Lcom/unity3d/ads/core/domain/HandleGatewayUniversalResponse;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;)V", "invoke", "", "response", "Lgateway/v1/UniversalResponseOuterClass$UniversalResponse;", "(Lgateway/v1/UniversalResponseOuterClass$UniversalResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class HandleAndroidGatewayUniversalResponse
implements HandleGatewayUniversalResponse {
    private final DeviceInfoRepository deviceInfoRepository;
    private final SessionRepository sessionRepository;

    public HandleAndroidGatewayUniversalResponse(SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository) {
        Intrinsics.checkNotNullParameter((Object)sessionRepository, (String)"sessionRepository");
        Intrinsics.checkNotNullParameter((Object)deviceInfoRepository, (String)"deviceInfoRepository");
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object invoke(UniversalResponseOuterClass.UniversalResponse var1_1, Continuation<? super Unit> var2_2) {
        block13 : {
            block14 : {
                block11 : {
                    block12 : {
                        if (!(var2_2 instanceof invoke.1)) ** GOTO lbl-1000
                        var3_3 = var2_2;
                        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
                            var3_3.label += Integer.MIN_VALUE;
                        } else lbl-1000: // 2 sources:
                        {
                            var3_3 = new ContinuationImpl(this, var2_2){
                                Object L$0;
                                Object L$1;
                                int label;
                                /* synthetic */ Object result;
                                final /* synthetic */ HandleAndroidGatewayUniversalResponse this$0;
                                {
                                    this.this$0 = handleAndroidGatewayUniversalResponse;
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object object) {
                                    this.result = object;
                                    this.label = Integer.MIN_VALUE | this.label;
                                    return this.this$0.invoke(null, (Continuation<? super Unit>)((Continuation)this));
                                }
                            };
                        }
                        var4_4 = var3_3.result;
                        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var6_6 = var3_3.label;
                        if (var6_6 == 0) break block11;
                        if (var6_6 == 1) break block12;
                        if (var6_6 != 2) {
                            if (var6_6 != 3) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            ResultKt.throwOnFailure((Object)var4_4);
                            return Unit.INSTANCE;
                        }
                        var8_7 = (MutableDataOuterClass.MutableData)var3_3.L$1;
                        var15_8 = (HandleAndroidGatewayUniversalResponse)var3_3.L$0;
                        ResultKt.throwOnFailure((Object)var4_4);
                        break block13;
                    }
                    var8_7 = (MutableDataOuterClass.MutableData)var3_3.L$1;
                    var15_8 = (HandleAndroidGatewayUniversalResponse)var3_3.L$0;
                    ResultKt.throwOnFailure((Object)var4_4);
                    break block14;
                }
                ResultKt.throwOnFailure((Object)var4_4);
                if (var1_1.hasError()) {
                    this.sessionRepository.setShouldInitialize(false);
                    var7_24 = new IllegalStateException("Gateway communication failure");
                    throw var7_24;
                }
                if (var1_1.hasMutableData() == false) return Unit.INSTANCE;
                var8_7 = var1_1.getMutableData();
                var9_9 = this.deviceInfoRepository.getAllowedPii();
                do {
                    var10_10 = var9_9.getValue();
                    (AllowedPiiOuterClass.AllowedPii)var10_10;
                    var12_11 = var8_7.getAllowedPii();
                    Intrinsics.checkNotNullExpressionValue((Object)var12_11, (String)"mutableData.allowedPii");
                } while (!var9_9.compareAndSet(var10_10, (Object)var12_11));
                var13_12 = this.sessionRepository;
                var14_13 = var8_7.getCurrentState();
                Intrinsics.checkNotNullExpressionValue((Object)var14_13, (String)"mutableData.currentState");
                var13_12.setGatewayState(var14_13);
                if (var8_7.hasSessionToken()) {
                    var24_14 = this.sessionRepository;
                    var25_15 = var8_7.getSessionToken();
                    Intrinsics.checkNotNullExpressionValue((Object)var25_15, (String)"mutableData.sessionToken");
                    var24_14.setSessionToken(var25_15);
                }
                if (var8_7.hasPrivacy()) {
                    var22_16 = this.sessionRepository;
                    var23_17 = var8_7.getPrivacy();
                    Intrinsics.checkNotNullExpressionValue((Object)var23_17, (String)"mutableData.privacy");
                    var3_3.L$0 = this;
                    var3_3.L$1 = var8_7;
                    var3_3.label = 1;
                    if (var22_16.setPrivacy(var23_17, (Continuation)var3_3) == var5_5) {
                        return var5_5;
                    }
                }
                var15_8 = this;
            }
            if (var8_7.hasSessionCounters()) {
                var20_18 = var15_8.sessionRepository;
                var21_19 = var8_7.getSessionCounters();
                Intrinsics.checkNotNullExpressionValue((Object)var21_19, (String)"mutableData.sessionCounters");
                var20_18.setSessionCounters(var21_19);
            }
            if (var8_7.hasCache()) {
                var18_20 = var15_8.sessionRepository;
                var19_21 = var8_7.getCache();
                Intrinsics.checkNotNullExpressionValue((Object)var19_21, (String)"mutableData.cache");
                var3_3.L$0 = var15_8;
                var3_3.L$1 = var8_7;
                var3_3.label = 2;
                if (var18_20.setGatewayCache(var19_21, (Continuation)var3_3) == var5_5) {
                    return var5_5;
                }
            }
        }
        if (var8_7.hasPrivacyFsm() == false) return Unit.INSTANCE;
        var16_22 = var15_8.sessionRepository;
        var17_23 = var8_7.getPrivacyFsm();
        Intrinsics.checkNotNullExpressionValue((Object)var17_23, (String)"mutableData.privacyFsm");
        var3_3.L$0 = null;
        var3_3.L$1 = null;
        var3_3.label = 3;
        if (var16_22.setPrivacyFsm(var17_23, (Continuation)var3_3) != var5_5) return Unit.INSTANCE;
        return var5_5;
    }
}

