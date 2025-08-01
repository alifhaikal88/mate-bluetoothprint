/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.core.data.repository.DiagnosticEventRepository
 *  com.unity3d.ads.core.domain.AndroidSendDiagnosticEvent$invoke
 *  com.unity3d.ads.core.domain.SendDiagnosticEvent
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.DiagnosticEventRequestOuterClass
 *  gateway.v1.DiagnosticEventRequestOuterClass$DiagnosticEvent
 *  java.lang.Double
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.domain.AndroidSendDiagnosticEvent;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

@SourceDebugExtension(value="SMAP\nAndroidSendDiagnosticEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSendDiagnosticEvent.kt\ncom/unity3d/ads/core/domain/AndroidSendDiagnosticEvent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n")
@Metadata(d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006JO\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eH\u0096B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0012"}, d2={"Lcom/unity3d/ads/core/domain/AndroidSendDiagnosticEvent;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "diagnosticEventRepository", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "getDiagnosticEventRequest", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;)V", "invoke", "", "event", "", "value", "", "tags", "", "intTags", "", "(Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class AndroidSendDiagnosticEvent
implements SendDiagnosticEvent {
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final GetDiagnosticEventRequest getDiagnosticEventRequest;

    public AndroidSendDiagnosticEvent(DiagnosticEventRepository diagnosticEventRepository, GetDiagnosticEventRequest getDiagnosticEventRequest) {
        Intrinsics.checkNotNullParameter((Object)diagnosticEventRepository, (String)"diagnosticEventRepository");
        Intrinsics.checkNotNullParameter((Object)getDiagnosticEventRequest, (String)"getDiagnosticEventRequest");
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.getDiagnosticEventRequest = getDiagnosticEventRequest;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object invoke(String var1_1, Long var2_2, Map<String, String> var3_3, Map<String, Integer> var4_4, Continuation<? super Unit> var5_5) {
        if (!(var5_5 instanceof invoke.1)) ** GOTO lbl-1000
        var6_6 = var5_5;
        if ((Integer.MIN_VALUE & var6_6.label) != 0) {
            var6_6.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var6_6 = new ContinuationImpl(this, var5_5){
                Object L$0;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ AndroidSendDiagnosticEvent this$0;
                {
                    this.this$0 = androidSendDiagnosticEvent;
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
        var10_10 = var7_7.label;
        if (var10_10 != 0) {
            if (var10_10 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            var14_11 = (AndroidSendDiagnosticEvent)var7_7.L$0;
            ResultKt.throwOnFailure((Object)var8_8);
        } else {
            ResultKt.throwOnFailure((Object)var8_8);
            if (var2_2 != null) {
                var16_12 = ((Number)var2_2).longValue();
                var11_13 = Boxing.boxDouble((double)TimeUnit.NANOSECONDS.toMillis(var16_12));
            } else {
                var11_13 = null;
            }
            var12_14 = var11_13;
            var13_15 = this.getDiagnosticEventRequest;
            var7_7.L$0 = this;
            var7_7.label = 1;
            var8_8 = var13_15.invoke(var1_1, var3_3, var4_4, var12_14, (Continuation<? super DiagnosticEventRequestOuterClass.DiagnosticEvent>)var7_7);
            if (var8_8 == var9_9) {
                return var9_9;
            }
            var14_11 = this;
        }
        var15_16 = (DiagnosticEventRequestOuterClass.DiagnosticEvent)var8_8;
        var14_11.diagnosticEventRepository.addDiagnosticEvent(var15_16);
        return Unit.INSTANCE;
    }
}

