/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.core.data.repository.DeviceInfoRepository
 *  com.unity3d.ads.core.domain.GetAndroidInitializationCompletedRequest$invoke
 *  com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.DynamicDeviceInfoOuterClass
 *  gateway.v1.DynamicDeviceInfoOuterClass$DynamicDeviceInfo
 *  gateway.v1.InitializationCompletedEventRequestOuterClass
 *  gateway.v1.InitializationCompletedEventRequestOuterClass$InitializationCompletedEventRequest
 *  gateway.v1.InitializationCompletedEventRequestOuterClass$InitializationCompletedEventRequest$Builder
 *  gateway.v1.StaticDeviceInfoOuterClass
 *  gateway.v1.StaticDeviceInfoOuterClass$StaticDeviceInfo
 *  gateway.v1.UniversalRequestKt
 *  gateway.v1.UniversalRequestKt$PayloadKt
 *  gateway.v1.UniversalRequestKt$PayloadKt$Dsl
 *  gateway.v1.UniversalRequestKt$PayloadKt$Dsl$Companion
 *  gateway.v1.UniversalRequestOuterClass
 *  gateway.v1.UniversalRequestOuterClass$UniversalRequest
 *  gateway.v1.UniversalRequestOuterClass$UniversalRequest$Payload
 *  gateway.v1.UniversalRequestOuterClass$UniversalRequest$Payload$Builder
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

import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.domain.GetAndroidInitializationCompletedRequest;
import com.unity3d.ads.core.domain.GetInitializationCompletedRequest;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.DynamicDeviceInfoOuterClass;
import gateway.v1.InitializationCompletedEventRequestKt;
import gateway.v1.InitializationCompletedEventRequestOuterClass;
import gateway.v1.StaticDeviceInfoOuterClass;
import gateway.v1.UniversalRequestKt;
import gateway.v1.UniversalRequestOuterClass;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

@SourceDebugExtension(value="SMAP\nGetAndroidInitializationCompletedRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetAndroidInitializationCompletedRequest.kt\ncom/unity3d/ads/core/domain/GetAndroidInitializationCompletedRequest\n+ 2 InitializationCompletedEventRequestKt.kt\ngateway/v1/InitializationCompletedEventRequestKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 UniversalRequestKt.kt\ngateway/v1/UniversalRequestKt\n*L\n1#1,24:1\n8#2:25\n1#3:26\n1#3:28\n434#4:27\n*S KotlinDebug\n*F\n+ 1 GetAndroidInitializationCompletedRequest.kt\ncom/unity3d/ads/core/domain/GetAndroidInitializationCompletedRequest\n*L\n13#1:25\n13#1:26\n18#1:28\n18#1:27\n*E\n")
@Metadata(d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\bH\u0096B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\n"}, d2={"Lcom/unity3d/ads/core/domain/GetAndroidInitializationCompletedRequest;", "Lcom/unity3d/ads/core/domain/GetInitializationCompletedRequest;", "getUniversalRequestForPayLoad", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "(Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;)V", "invoke", "Lgateway/v1/UniversalRequestOuterClass$UniversalRequest;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class GetAndroidInitializationCompletedRequest
implements GetInitializationCompletedRequest {
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;

    public GetAndroidInitializationCompletedRequest(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, DeviceInfoRepository deviceInfoRepository) {
        Intrinsics.checkNotNullParameter((Object)getUniversalRequestForPayLoad, (String)"getUniversalRequestForPayLoad");
        Intrinsics.checkNotNullParameter((Object)deviceInfoRepository, (String)"deviceInfoRepository");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.deviceInfoRepository = deviceInfoRepository;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    @Override
    public Object invoke(Continuation<? super UniversalRequestOuterClass.UniversalRequest> var1_1) {
        if (!(var1_1 instanceof invoke.1)) ** GOTO lbl-1000
        var2_2 = var1_1;
        if ((Integer.MIN_VALUE & var2_2.label) != 0) {
            var2_2.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var2_2 = new ContinuationImpl(this, var1_1){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ GetAndroidInitializationCompletedRequest this$0;
                {
                    this.this$0 = getAndroidInitializationCompletedRequest;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return this.this$0.invoke((Continuation<? super UniversalRequestOuterClass.UniversalRequest>)((Continuation)this));
                }
            };
        }
        var3_3 = var2_2.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var5_5 = var2_2.label;
        if (var5_5 != 0) {
            if (var5_5 != 1) {
                if (var5_5 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                ResultKt.throwOnFailure((Object)var3_3);
                return var3_3;
            }
            var8_6 = (InitializationCompletedEventRequestKt.Dsl)var2_2.L$3;
            var11_7 = (InitializationCompletedEventRequestKt.Dsl)var2_2.L$2;
            var12_8 = (InitializationCompletedEventRequestKt.Dsl)var2_2.L$1;
            var10_9 = (GetAndroidInitializationCompletedRequest)var2_2.L$0;
            ResultKt.throwOnFailure((Object)var3_3);
        } else {
            ResultKt.throwOnFailure((Object)var3_3);
            var6_10 = InitializationCompletedEventRequestKt.Dsl.Companion;
            var7_11 = InitializationCompletedEventRequestOuterClass.InitializationCompletedEventRequest.newBuilder();
            Intrinsics.checkNotNullExpressionValue((Object)var7_11, (String)"newBuilder()");
            var8_6 = var6_10._create(var7_11);
            var9_12 = this.deviceInfoRepository;
            var2_2.L$0 = this;
            var2_2.L$1 = var8_6;
            var2_2.L$2 = var8_6;
            var2_2.L$3 = var8_6;
            var2_2.label = 1;
            var3_3 = var9_12.staticDeviceInfo((Continuation)var2_2);
            if (var3_3 == var4_4) {
                return var4_4;
            }
            var10_9 = this;
            var12_8 = var11_7 = var8_6;
        }
        var8_6.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo)var3_3);
        var11_7.setDynamicDeviceInfo(var10_9.deviceInfoRepository.getDynamicDeviceInfo());
        var13_13 = var12_8._build();
        var15_14 = UniversalRequestKt.PayloadKt.Dsl.Companion;
        var16_15 = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
        Intrinsics.checkNotNullExpressionValue((Object)var16_15, (String)"newBuilder()");
        var17_16 = var15_14._create(var16_15);
        var17_16.setInitializationCompletedEventRequest(var13_13);
        var18_17 = var17_16._build();
        var19_18 = var10_9.getUniversalRequestForPayLoad;
        var2_2.L$0 = null;
        var2_2.L$1 = null;
        var2_2.L$2 = null;
        var2_2.L$3 = null;
        var2_2.label = 2;
        var20_19 = var19_18.invoke(var18_17, (Continuation)var2_2);
        if (var20_19 != var4_4) return var20_19;
        return var4_4;
    }
}

