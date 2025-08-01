/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.kotlin.DslMap
 *  com.unity3d.ads.core.domain.GetSharedDataTimestamps
 *  com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest$invoke
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.DiagnosticEventKt
 *  gateway.v1.DiagnosticEventKt$Dsl
 *  gateway.v1.DiagnosticEventKt$Dsl$Companion
 *  gateway.v1.DiagnosticEventRequestOuterClass
 *  gateway.v1.DiagnosticEventRequestOuterClass$DiagnosticEvent
 *  gateway.v1.DiagnosticEventRequestOuterClass$DiagnosticEvent$Builder
 *  gateway.v1.DiagnosticEventRequestOuterClass$DiagnosticEventType
 *  gateway.v1.TimestampsOuterClass
 *  gateway.v1.TimestampsOuterClass$Timestamps
 *  java.lang.Double
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.ads.core.domain.events;

import com.google.protobuf.kotlin.DslMap;
import com.unity3d.ads.core.domain.GetSharedDataTimestamps;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.DiagnosticEventKt;
import gateway.v1.DiagnosticEventRequestOuterClass;
import gateway.v1.TimestampsOuterClass;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

@SourceDebugExtension(value="SMAP\nGetDiagnosticEventRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetDiagnosticEventRequest.kt\ncom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest\n+ 2 DiagnosticEventKt.kt\ngateway/v1/DiagnosticEventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,21:1\n8#2:22\n1#3:23\n1#3:24\n*S KotlinDebug\n*F\n+ 1 GetDiagnosticEventRequest.kt\ncom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest\n*L\n12#1:22\n12#1:23\n*E\n")
@Metadata(d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004JO\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0086B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0010"}, d2={"Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "", "getSharedDataTimestamps", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "(Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;)V", "invoke", "Lgateway/v1/DiagnosticEventRequestOuterClass$DiagnosticEvent;", "eventName", "", "tags", "", "intTags", "", "value", "", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class GetDiagnosticEventRequest {
    private final GetSharedDataTimestamps getSharedDataTimestamps;

    public GetDiagnosticEventRequest(GetSharedDataTimestamps getSharedDataTimestamps) {
        Intrinsics.checkNotNullParameter((Object)getSharedDataTimestamps, (String)"getSharedDataTimestamps");
        this.getSharedDataTimestamps = getSharedDataTimestamps;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public final Object invoke(String var1_1, Map<String, String> var2_2, Map<String, Integer> var3_3, Double var4_4, Continuation<? super DiagnosticEventRequestOuterClass.DiagnosticEvent> var5_5) {
        if (!(var5_5 instanceof invoke.1)) ** GOTO lbl-1000
        var6_6 = var5_5;
        if ((Integer.MIN_VALUE & var6_6.label) != 0) {
            var6_6.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var6_6 = new ContinuationImpl(this, var5_5){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ GetDiagnosticEventRequest this$0;
                {
                    this.this$0 = getDiagnosticEventRequest;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return this.this$0.invoke(null, null, null, null, (Continuation<? super DiagnosticEventRequestOuterClass.DiagnosticEvent>)((Continuation)this));
                }
            };
        }
        var7_7 = var6_6.result;
        var8_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var9_9 = var6_6.label;
        if (var9_9 != 0) {
            if (var9_9 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            var19_10 = (DiagnosticEventKt.Dsl)var6_6.L$6;
            var16_11 = (DiagnosticEventKt.Dsl)var6_6.L$5;
            var20_12 = (DiagnosticEventKt.Dsl)var6_6.L$4;
            var4_4 = (Double)var6_6.L$3;
            var21_13 = (Map)var6_6.L$2;
            var15_14 = (Map<String, String>)var6_6.L$1;
            var18_15 = (String)var6_6.L$0;
            ResultKt.throwOnFailure((Object)var7_7);
            var12_16 = var20_12;
            var3_3 = var21_13;
            var17_17 = var7_7;
        } else {
            ResultKt.throwOnFailure((Object)var7_7);
            var10_18 = DiagnosticEventKt.Dsl.Companion;
            var11_19 = DiagnosticEventRequestOuterClass.DiagnosticEvent.newBuilder();
            Intrinsics.checkNotNullExpressionValue((Object)var11_19, (String)"newBuilder()");
            var12_16 = var10_18._create(var11_19);
            var12_16.setEventType(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_CUSTOM);
            var13_20 = this.getSharedDataTimestamps;
            var6_6.L$0 = var1_1;
            var6_6.L$1 = var2_2;
            var6_6.L$2 = var3_3;
            var6_6.L$3 = var4_4;
            var6_6.L$4 = var12_16;
            var6_6.L$5 = var12_16;
            var6_6.L$6 = var12_16;
            var6_6.label = 1;
            var14_21 = var13_20.invoke((Continuation)var6_6);
            if (var14_21 == var8_8) {
                return var8_8;
            }
            var15_14 = var2_2;
            var16_11 = var12_16;
            var17_17 = var14_21;
            var18_15 = var1_1;
            var19_10 = var16_11;
        }
        var19_10.setTimestamps((TimestampsOuterClass.Timestamps)var17_17);
        var16_11.setCustomEventType(var18_15);
        if (var15_14 != null) {
            var16_11.putAllStringTags(var16_11.getStringTagsMap(), var15_14);
        }
        if (var3_3 != null) {
            var16_11.putAllIntTags(var16_11.getIntTagsMap(), var3_3);
        }
        if (var4_4 == null) return var12_16._build();
        var16_11.setTimeValue(((Number)var4_4).doubleValue());
        return var12_16._build();
    }
}

