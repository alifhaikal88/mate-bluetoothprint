/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  androidx.work.ListenableWorker
 *  androidx.work.ListenableWorker$Result
 *  androidx.work.WorkerParameters
 *  com.unity3d.ads.core.domain.GetRequestPolicy
 *  com.unity3d.ads.core.domain.work.OperativeEventJob$special$
 *  com.unity3d.ads.core.domain.work.OperativeEventJob$special$$inlined
 *  com.unity3d.ads.core.domain.work.OperativeEventJob$special$$inlined$inject
 *  com.unity3d.ads.core.domain.work.OperativeEventJob$special$$inlined$inject$default
 *  com.unity3d.ads.core.domain.work.UniversalRequestJob
 *  com.unity3d.services.core.di.IServiceComponent
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.ads.core.domain.work;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.work.OperativeEventJob$special$;
import com.unity3d.ads.core.domain.work.UniversalRequestJob;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.core.di.IServiceComponent;
import dalvik.annotation.SourceDebugExtension;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SourceDebugExtension(value="SMAP\nOperativeEventJob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperativeEventJob.kt\ncom/unity3d/ads/core/domain/work/OperativeEventJob\n+ 2 IServiceComponent.kt\ncom/unity3d/services/core/di/IServiceComponentKt\n*L\n1#1,21:1\n29#2,5:22\n*S KotlinDebug\n*F\n+ 1 OperativeEventJob.kt\ncom/unity3d/ads/core/domain/work/OperativeEventJob\n*L\n15#1:22,5\n*E\n")
@Metadata(d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0011\u0010\u000e\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0011"}, d2={"Lcom/unity3d/ads/core/domain/work/OperativeEventJob;", "Lcom/unity3d/ads/core/domain/work/UniversalRequestJob;", "Lcom/unity3d/services/core/di/IServiceComponent;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "getOperativeRequestPolicy", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "getGetOperativeRequestPolicy", "()Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "getOperativeRequestPolicy$delegate", "Lkotlin/Lazy;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class OperativeEventJob
extends UniversalRequestJob
implements IServiceComponent {
    private final Lazy getOperativeRequestPolicy$delegate;

    public OperativeEventJob(Context context, WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)workerParameters, (String)"workerParams");
        super(context, workerParameters);
        IServiceComponent iServiceComponent = this;
        this.getOperativeRequestPolicy$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.NONE, (Function0)((Function0)new Function0<GetRequestPolicy>(iServiceComponent, "op_event_req"){
            final /* synthetic */ String $named;
            final /* synthetic */ IServiceComponent $this_inject;
            {
                this.$this_inject = iServiceComponent;
                this.$named = string2;
                super(0);
            }

            public final GetRequestPolicy invoke() {
                IServiceComponent iServiceComponent = this.$this_inject;
                String string2 = this.$named;
                return iServiceComponent.getServiceProvider().getRegistry().getService(string2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(GetRequestPolicy.class));
            }
        }));
    }

    private final GetRequestPolicy getGetOperativeRequestPolicy() {
        return (GetRequestPolicy)this.getOperativeRequestPolicy$delegate.getValue();
    }

    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        this.setRequestPolicy(this.getGetOperativeRequestPolicy().invoke());
        return super.doWork(continuation);
    }
}

