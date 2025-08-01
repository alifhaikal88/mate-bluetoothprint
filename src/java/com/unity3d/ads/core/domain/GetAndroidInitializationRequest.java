/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.ByteString
 *  com.unity3d.ads.core.data.repository.DeviceInfoRepository
 *  com.unity3d.ads.core.data.repository.LegacyUserConsentRepository
 *  com.unity3d.ads.core.data.repository.SessionRepository
 *  com.unity3d.ads.core.domain.GetAndroidInitializationRequest$invoke
 *  com.unity3d.ads.core.extensions.ProtobufExtensionsKt
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.ClientInfoOuterClass
 *  gateway.v1.ClientInfoOuterClass$ClientInfo
 *  gateway.v1.InitializationRequestKt
 *  gateway.v1.InitializationRequestKt$Dsl
 *  gateway.v1.InitializationRequestKt$Dsl$Companion
 *  gateway.v1.InitializationRequestOuterClass
 *  gateway.v1.InitializationRequestOuterClass$InitializationDeviceInfo
 *  gateway.v1.InitializationRequestOuterClass$InitializationDeviceInfo$Builder
 *  gateway.v1.InitializationRequestOuterClass$InitializationRequest
 *  gateway.v1.InitializationRequestOuterClass$InitializationRequest$Builder
 *  gateway.v1.UniversalRequestKt
 *  gateway.v1.UniversalRequestKt$PayloadKt
 *  gateway.v1.UniversalRequestKt$PayloadKt$Dsl
 *  gateway.v1.UniversalRequestKt$PayloadKt$Dsl$Companion
 *  gateway.v1.UniversalRequestOuterClass
 *  gateway.v1.UniversalRequestOuterClass$UniversalRequest
 *  gateway.v1.UniversalRequestOuterClass$UniversalRequest$Payload
 *  gateway.v1.UniversalRequestOuterClass$UniversalRequest$Payload$Builder
 *  java.lang.Boolean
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

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.LegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.GetAndroidInitializationRequest;
import com.unity3d.ads.core.domain.GetClientInfo;
import com.unity3d.ads.core.domain.GetInitializationRequest;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.ClientInfoOuterClass;
import gateway.v1.InitializationDeviceInfoKt;
import gateway.v1.InitializationRequestKt;
import gateway.v1.InitializationRequestOuterClass;
import gateway.v1.UniversalRequestKt;
import gateway.v1.UniversalRequestOuterClass;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

@SourceDebugExtension(value="SMAP\nGetAndroidInitializationRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetAndroidInitializationRequest.kt\ncom/unity3d/ads/core/domain/GetAndroidInitializationRequest\n+ 2 InitializationRequestKt.kt\ngateway/v1/InitializationRequestKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InitializationDeviceInfoKt.kt\ngateway/v1/InitializationDeviceInfoKtKt\n+ 5 UniversalRequestKt.kt\ngateway/v1/UniversalRequestKt\n*L\n1#1,59:1\n8#2:60\n1#3:61\n1#3:62\n1#3:64\n1#3:66\n8#4:63\n434#5:65\n*S KotlinDebug\n*F\n+ 1 GetAndroidInitializationRequest.kt\ncom/unity3d/ads/core/domain/GetAndroidInitializationRequest\n*L\n21#1:60\n21#1:61\n29#1:64\n53#1:66\n29#1:63\n53#1:65\n*E\n")
@Metadata(d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0011\u0010\r\u001a\u00020\u000eH\u0096B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0010"}, d2={"Lcom/unity3d/ads/core/domain/GetAndroidInitializationRequest;", "Lcom/unity3d/ads/core/domain/GetInitializationRequest;", "getUniversalRequestForPayLoad", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "getClientInfo", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "legacyUserConsentRepository", "Lcom/unity3d/ads/core/data/repository/LegacyUserConsentRepository;", "(Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;Lcom/unity3d/ads/core/domain/GetClientInfo;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/LegacyUserConsentRepository;)V", "invoke", "Lgateway/v1/UniversalRequestOuterClass$UniversalRequest;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class GetAndroidInitializationRequest
implements GetInitializationRequest {
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetClientInfo getClientInfo;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final LegacyUserConsentRepository legacyUserConsentRepository;
    private final SessionRepository sessionRepository;

    public GetAndroidInitializationRequest(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, GetClientInfo getClientInfo, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, LegacyUserConsentRepository legacyUserConsentRepository) {
        Intrinsics.checkNotNullParameter((Object)getUniversalRequestForPayLoad, (String)"getUniversalRequestForPayLoad");
        Intrinsics.checkNotNullParameter((Object)getClientInfo, (String)"getClientInfo");
        Intrinsics.checkNotNullParameter((Object)sessionRepository, (String)"sessionRepository");
        Intrinsics.checkNotNullParameter((Object)deviceInfoRepository, (String)"deviceInfoRepository");
        Intrinsics.checkNotNullParameter((Object)legacyUserConsentRepository, (String)"legacyUserConsentRepository");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.getClientInfo = getClientInfo;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.legacyUserConsentRepository = legacyUserConsentRepository;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    @Override
    public Object invoke(Continuation<? super UniversalRequestOuterClass.UniversalRequest> var1_1) {
        block23 : {
            block24 : {
                block25 : {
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
                            final /* synthetic */ GetAndroidInitializationRequest this$0;
                            {
                                this.this$0 = getAndroidInitializationRequest;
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
                    switch (var2_2.label) {
                        default: {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        case 6: {
                            ResultKt.throwOnFailure((Object)var3_3);
                            return var3_3;
                        }
                        case 5: {
                            var23_5 = (InitializationRequestKt.Dsl)var2_2.L$2;
                            var24_6 = (InitializationRequestKt.Dsl)var2_2.L$1;
                            var25_7 = (GetAndroidInitializationRequest)var2_2.L$0;
                            ResultKt.throwOnFailure((Object)var3_3);
                            break block23;
                        }
                        case 4: {
                            var23_5 = (InitializationRequestKt.Dsl)var2_2.L$2;
                            var24_6 = (InitializationRequestKt.Dsl)var2_2.L$1;
                            var25_7 = (GetAndroidInitializationRequest)var2_2.L$0;
                            ResultKt.throwOnFailure((Object)var3_3);
                            break block24;
                        }
                        case 3: {
                            var23_5 = (InitializationRequestKt.Dsl)var2_2.L$2;
                            var24_6 = (InitializationRequestKt.Dsl)var2_2.L$1;
                            var25_7 = (GetAndroidInitializationRequest)var2_2.L$0;
                            ResultKt.throwOnFailure((Object)var3_3);
                            break block25;
                        }
                        case 2: {
                            var16_8 = (InitializationRequestKt.Dsl)var2_2.L$3;
                            var13_9 = (InitializationRequestKt.Dsl)var2_2.L$2;
                            var14_10 = (InitializationRequestKt.Dsl)var2_2.L$1;
                            var12_11 = (GetAndroidInitializationRequest)var2_2.L$0;
                            ResultKt.throwOnFailure((Object)var3_3);
                            break;
                        }
                        case 1: {
                            var7_12 = (InitializationRequestKt.Dsl)var2_2.L$3;
                            var13_9 = (InitializationRequestKt.Dsl)var2_2.L$2;
                            var14_10 = (InitializationRequestKt.Dsl)var2_2.L$1;
                            var12_11 = (GetAndroidInitializationRequest)var2_2.L$0;
                            ResultKt.throwOnFailure((Object)var3_3);
                            ** break;
                        }
                        case 0: {
                            ResultKt.throwOnFailure((Object)var3_3);
                            var5_13 = InitializationRequestKt.Dsl.Companion;
                            var6_14 = InitializationRequestOuterClass.InitializationRequest.newBuilder();
                            Intrinsics.checkNotNullExpressionValue((Object)var6_14, (String)"newBuilder()");
                            var7_12 = var5_13._create(var6_14);
                            var8_15 = StorageManager.getStorage(StorageManager.StorageType.PRIVATE);
                            var9_16 = var8_15.readStorage();
                            var10_17 = false;
                            if (var9_16) {
                                var40_18 = var8_15.get("configuration.hasInitialized");
                                var41_19 = var40_18 instanceof Boolean != false ? (Boolean)var40_18 : null;
                                var42_20 = var41_19 != null ? var41_19 : false;
                                var10_17 = false;
                                if (var42_20) {
                                    var10_17 = true;
                                }
                            }
                            var7_12.setIsFirstInit(var10_17 ^ true);
                            var11_21 = this.getClientInfo;
                            var2_2.L$0 = this;
                            var2_2.L$1 = var7_12;
                            var2_2.L$2 = var7_12;
                            var2_2.L$3 = var7_12;
                            var2_2.label = 1;
                            var3_3 = var11_21.invoke((Continuation<? super ClientInfoOuterClass.ClientInfo>)var2_2);
                            if (var3_3 == var4_4) {
                                return var4_4;
                            }
                            var12_11 = this;
                            var14_10 = var13_9 = var7_12;
lbl75: // 2 sources:
                            var7_12.setClientInfo((ClientInfoOuterClass.ClientInfo)var3_3);
                            var15_22 = var12_11.deviceInfoRepository;
                            var2_2.L$0 = var12_11;
                            var2_2.L$1 = var14_10;
                            var2_2.L$2 = var13_9;
                            var2_2.L$3 = var13_9;
                            var2_2.label = 2;
                            var3_3 = var15_22.getIdfi((Continuation)var2_2);
                            if (var3_3 == var4_4) {
                                return var4_4;
                            }
                            var16_8 = var13_9;
                        }
                    }
                    var17_23 = ProtobufExtensionsKt.toUUID((ByteString)((ByteString)var3_3)).toString();
                    Intrinsics.checkNotNullExpressionValue((Object)var17_23, (String)"deviceInfoRepository.getIdfi().toUUID().toString()");
                    var16_8.setIdfi(var17_23);
                    var18_24 = var12_11.deviceInfoRepository.getAnalyticsUserId();
                    if (var18_24 != null) {
                        var13_9.setAnalyticsUserId(var18_24);
                    }
                    var13_9.setSessionId(var12_11.sessionRepository.getSessionId());
                    var19_25 = InitializationDeviceInfoKt.Dsl.Companion;
                    var20_26 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                    Intrinsics.checkNotNullExpressionValue((Object)var20_26, (String)"newBuilder()");
                    var21_27 = var19_25._create(var20_26);
                    var21_27.setBundleId(var12_11.deviceInfoRepository.getAppName());
                    var21_27.setDeviceModel(var12_11.deviceInfoRepository.getModel());
                    var21_27.setDeviceMake(var12_11.deviceInfoRepository.getManufacturer());
                    var21_27.setOsVersion(var12_11.deviceInfoRepository.getOsVersion());
                    var13_9.setDeviceInfo(var21_27._build());
                    var22_28 = var12_11.deviceInfoRepository;
                    var2_2.L$0 = var12_11;
                    var2_2.L$1 = var14_10;
                    var2_2.L$2 = var13_9;
                    var2_2.L$3 = null;
                    var2_2.label = 3;
                    var3_3 = var22_28.getAuid((Continuation)var2_2);
                    if (var3_3 == var4_4) {
                        return var4_4;
                    }
                    var23_5 = var13_9;
                    var24_6 = var14_10;
                    var25_7 = var12_11;
                }
                var26_29 = (ByteString)var3_3;
                if (!var26_29.isEmpty()) {
                    var23_5.setAuid(var26_29);
                }
                var27_30 = var25_7.sessionRepository;
                var2_2.L$0 = var25_7;
                var2_2.L$1 = var24_6;
                var2_2.L$2 = var23_5;
                var2_2.label = 4;
                var3_3 = var27_30.getPrivacy((Continuation)var2_2);
                if (var3_3 == var4_4) {
                    return var4_4;
                }
            }
            var28_31 = (ByteString)var3_3;
            if (!var28_31.isEmpty()) {
                var23_5.setPrivacy(var28_31);
            }
            var29_32 = var25_7.sessionRepository;
            var2_2.L$0 = var25_7;
            var2_2.L$1 = var24_6;
            var2_2.L$2 = var23_5;
            var2_2.label = 5;
            var3_3 = var29_32.getGatewayCache((Continuation)var2_2);
            if (var3_3 == var4_4) {
                return var4_4;
            }
        }
        var30_33 = (ByteString)var3_3;
        if (!var30_33.isEmpty()) {
            var23_5.setCache(var30_33);
        }
        if ((var31_34 = var25_7.legacyUserConsentRepository.getLegacyFlowUserConsent()) != null) {
            var23_5.setLegacyFlowUserConsent(var31_34);
        }
        var32_35 = var24_6._build();
        var34_36 = UniversalRequestKt.PayloadKt.Dsl.Companion;
        var35_37 = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
        Intrinsics.checkNotNullExpressionValue((Object)var35_37, (String)"newBuilder()");
        var36_38 = var34_36._create(var35_37);
        var36_38.setInitializationRequest(var32_35);
        var37_39 = var36_38._build();
        var38_40 = var25_7.getUniversalRequestForPayLoad;
        var2_2.L$0 = null;
        var2_2.L$1 = null;
        var2_2.L$2 = null;
        var2_2.label = 6;
        var39_41 = var38_40.invoke(var37_39, (Continuation<? super UniversalRequestOuterClass.UniversalRequest>)var2_2);
        if (var39_41 != var4_4) return var39_41;
        return var4_4;
    }
}

