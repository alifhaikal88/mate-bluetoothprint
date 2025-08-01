/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.core.domain.events.EventObservers$invoke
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
 */
package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.domain.events.DiagnosticEventObserver;
import com.unity3d.ads.core.domain.events.EventObservers;
import com.unity3d.ads.core.domain.events.OperativeEventObserver;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0011\u0010\u000b\u001a\u00020\fH\u0086B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000e"}, d2={"Lcom/unity3d/ads/core/domain/events/EventObservers;", "", "operativeEventObserver", "Lcom/unity3d/ads/core/domain/events/OperativeEventObserver;", "diagnosticEventObserver", "Lcom/unity3d/ads/core/domain/events/DiagnosticEventObserver;", "(Lcom/unity3d/ads/core/domain/events/OperativeEventObserver;Lcom/unity3d/ads/core/domain/events/DiagnosticEventObserver;)V", "getDiagnosticEventObserver", "()Lcom/unity3d/ads/core/domain/events/DiagnosticEventObserver;", "getOperativeEventObserver", "()Lcom/unity3d/ads/core/domain/events/OperativeEventObserver;", "invoke", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class EventObservers {
    private final DiagnosticEventObserver diagnosticEventObserver;
    private final OperativeEventObserver operativeEventObserver;

    public EventObservers(OperativeEventObserver operativeEventObserver, DiagnosticEventObserver diagnosticEventObserver) {
        Intrinsics.checkNotNullParameter((Object)operativeEventObserver, (String)"operativeEventObserver");
        Intrinsics.checkNotNullParameter((Object)diagnosticEventObserver, (String)"diagnosticEventObserver");
        this.operativeEventObserver = operativeEventObserver;
        this.diagnosticEventObserver = diagnosticEventObserver;
    }

    public final DiagnosticEventObserver getDiagnosticEventObserver() {
        return this.diagnosticEventObserver;
    }

    public final OperativeEventObserver getOperativeEventObserver() {
        return this.operativeEventObserver;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public final Object invoke(Continuation<? super Unit> var1_1) {
        if (!(var1_1 instanceof invoke.1)) ** GOTO lbl-1000
        var2_2 = var1_1;
        if ((Integer.MIN_VALUE & var2_2.label) != 0) {
            var2_2.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var2_2 = new ContinuationImpl(this, var1_1){
                Object L$0;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ EventObservers this$0;
                {
                    this.this$0 = eventObservers;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return this.this$0.invoke((Continuation<? super Unit>)((Continuation)this));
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
                return Unit.INSTANCE;
            }
            var7_6 = (EventObservers)var2_2.L$0;
            ResultKt.throwOnFailure((Object)var3_3);
        } else {
            ResultKt.throwOnFailure((Object)var3_3);
            var6_7 = this.operativeEventObserver;
            var2_2.L$0 = this;
            var2_2.label = 1;
            if (var6_7.invoke((Continuation<? super Unit>)var2_2) == var4_4) {
                return var4_4;
            }
            var7_6 = this;
        }
        var8_8 = var7_6.diagnosticEventObserver;
        var2_2.L$0 = null;
        var2_2.label = 2;
        if (var8_8.invoke((Continuation<? super Unit>)var2_2) != var4_4) return Unit.INSTANCE;
        return var4_4;
    }
}

