/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.ByteString
 *  com.unity3d.ads.core.data.repository.CampaignStateRepository
 *  com.unity3d.ads.core.data.repository.DeviceInfoRepository
 *  com.unity3d.ads.core.data.repository.SessionRepository
 *  com.unity3d.ads.core.domain.events.GetOperativeEventRequest$invoke
 *  com.unity3d.ads.core.extensions.ProtobufExtensionsKt
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.DynamicDeviceInfoOuterClass
 *  gateway.v1.DynamicDeviceInfoOuterClass$DynamicDeviceInfo
 *  gateway.v1.OperativeEventRequestKt
 *  gateway.v1.OperativeEventRequestKt$Dsl
 *  gateway.v1.OperativeEventRequestKt$Dsl$Companion
 *  gateway.v1.OperativeEventRequestOuterClass
 *  gateway.v1.OperativeEventRequestOuterClass$OperativeEventRequest
 *  gateway.v1.OperativeEventRequestOuterClass$OperativeEventRequest$Builder
 *  gateway.v1.OperativeEventRequestOuterClass$OperativeEventType
 *  gateway.v1.StaticDeviceInfoOuterClass
 *  gateway.v1.StaticDeviceInfoOuterClass$StaticDeviceInfo
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.UUID
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.ads.core.domain.events;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.repository.CampaignStateRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.events.GetOperativeEventRequest;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.CampaignStateOuterClass;
import gateway.v1.DynamicDeviceInfoOuterClass;
import gateway.v1.OperativeEventRequestKt;
import gateway.v1.OperativeEventRequestOuterClass;
import gateway.v1.SessionCountersOuterClass;
import gateway.v1.StaticDeviceInfoOuterClass;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

@SourceDebugExtension(value="SMAP\nGetOperativeEventRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetOperativeEventRequest.kt\ncom/unity3d/ads/core/domain/events/GetOperativeEventRequest\n+ 2 OperativeEventRequestKt.kt\ngateway/v1/OperativeEventRequestKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n8#2:39\n1#3:40\n1#3:41\n*S KotlinDebug\n*F\n+ 1 GetOperativeEventRequest.kt\ncom/unity3d/ads/core/domain/events/GetOperativeEventRequest\n*L\n25#1:39\n25#1:40\n*E\n")
@Metadata(d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ;\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0086B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0014"}, d2={"Lcom/unity3d/ads/core/domain/events/GetOperativeEventRequest;", "", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "campaignStateRepository", "Lcom/unity3d/ads/core/data/repository/CampaignStateRepository;", "(Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/CampaignStateRepository;)V", "invoke", "Lgateway/v1/OperativeEventRequestOuterClass$OperativeEventRequest;", "operativeEventType", "Lgateway/v1/OperativeEventRequestOuterClass$OperativeEventType;", "loadTrackingToken", "Lcom/google/protobuf/ByteString;", "opportunityId", "additionalEventData", "playerServerId", "", "(Lgateway/v1/OperativeEventRequestOuterClass$OperativeEventType;Lcom/google/protobuf/ByteString;Lcom/google/protobuf/ByteString;Lcom/google/protobuf/ByteString;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class GetOperativeEventRequest {
    private final CampaignStateRepository campaignStateRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final SessionRepository sessionRepository;

    public GetOperativeEventRequest(DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, CampaignStateRepository campaignStateRepository) {
        Intrinsics.checkNotNullParameter((Object)deviceInfoRepository, (String)"deviceInfoRepository");
        Intrinsics.checkNotNullParameter((Object)sessionRepository, (String)"sessionRepository");
        Intrinsics.checkNotNullParameter((Object)campaignStateRepository, (String)"campaignStateRepository");
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.campaignStateRepository = campaignStateRepository;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public final Object invoke(OperativeEventRequestOuterClass.OperativeEventType var1_1, ByteString var2_2, ByteString var3_3, ByteString var4_4, String var5_5, Continuation<? super OperativeEventRequestOuterClass.OperativeEventRequest> var6_6) {
        block7 : {
            block8 : {
                block5 : {
                    block6 : {
                        if (!(var6_6 instanceof invoke.1)) ** GOTO lbl-1000
                        var7_7 = var6_6;
                        if ((Integer.MIN_VALUE & var7_7.label) != 0) {
                            var7_7.label += Integer.MIN_VALUE;
                        } else lbl-1000: // 2 sources:
                        {
                            var7_7 = new ContinuationImpl(this, var6_6){
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                int label;
                                /* synthetic */ Object result;
                                final /* synthetic */ GetOperativeEventRequest this$0;
                                {
                                    this.this$0 = getOperativeEventRequest;
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object object) {
                                    this.result = object;
                                    this.label = Integer.MIN_VALUE | this.label;
                                    return this.this$0.invoke(null, null, null, null, null, (Continuation<? super OperativeEventRequestOuterClass.OperativeEventRequest>)((Continuation)this));
                                }
                            };
                        }
                        var8_8 = var7_7.result;
                        var9_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var10_10 = var7_7.label;
                        if (var10_10 == 0) break block5;
                        if (var10_10 == 1) break block6;
                        if (var10_10 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        var22_11 = (OperativeEventRequestKt.Dsl)var7_7.L$1;
                        var23_12 = (OperativeEventRequestKt.Dsl)var7_7.L$0;
                        ResultKt.throwOnFailure((Object)var8_8);
                        break block7;
                    }
                    var20_13 = (OperativeEventRequestKt.Dsl)var7_7.L$3;
                    var18_14 = (OperativeEventRequestKt.Dsl)var7_7.L$2;
                    var19_15 = (OperativeEventRequestKt.Dsl)var7_7.L$1;
                    var17_16 = (GetOperativeEventRequest)var7_7.L$0;
                    ResultKt.throwOnFailure((Object)var8_8);
                    break block8;
                }
                ResultKt.throwOnFailure((Object)var8_8);
                var11_17 = OperativeEventRequestKt.Dsl.Companion;
                var12_18 = OperativeEventRequestOuterClass.OperativeEventRequest.newBuilder();
                Intrinsics.checkNotNullExpressionValue((Object)var12_18, (String)"newBuilder()");
                var13_19 = var11_17._create(var12_18);
                var14_20 = UUID.randomUUID();
                Intrinsics.checkNotNullExpressionValue((Object)var14_20, (String)"randomUUID()");
                var13_19.setEventId(ProtobufExtensionsKt.toByteString((UUID)var14_20));
                var13_19.setEventType(var1_1);
                var13_19.setImpressionOpportunityId(var3_3);
                var13_19.setTrackingToken(var2_2);
                var13_19.setAdditionalData(var4_4);
                if (var5_5 != null) {
                    var13_19.setSid(var5_5);
                }
                var13_19.setDynamicDeviceInfo(this.deviceInfoRepository.getDynamicDeviceInfo());
                var15_21 = this.deviceInfoRepository;
                var7_7.L$0 = this;
                var7_7.L$1 = var13_19;
                var7_7.L$2 = var13_19;
                var7_7.L$3 = var13_19;
                var7_7.label = 1;
                var16_22 = var15_21.staticDeviceInfo((Continuation)var7_7);
                if (var16_22 == var9_9) {
                    return var9_9;
                }
                var17_16 = this;
                var19_15 = var18_14 = var13_19;
                var8_8 = var16_22;
                var20_13 = var19_15;
            }
            var20_13.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo)var8_8);
            var18_14.setSessionCounters(var17_16.sessionRepository.getSessionCounters());
            var21_23 = var17_16.campaignStateRepository;
            var7_7.L$0 = var19_15;
            var7_7.L$1 = var18_14;
            var7_7.L$2 = null;
            var7_7.L$3 = null;
            var7_7.label = 2;
            var8_8 = var21_23.getCampaignState((Continuation)var7_7);
            if (var8_8 == var9_9) {
                return var9_9;
            }
            var22_11 = var18_14;
            var23_12 = var19_15;
        }
        var22_11.setCampaignState((CampaignStateOuterClass.CampaignState)var8_8);
        return var23_12._build();
    }
}

