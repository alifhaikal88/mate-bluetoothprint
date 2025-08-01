/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.InitializeEventsMetricSender
 *  com.unity3d.services.core.di.IServiceComponent
 *  com.unity3d.services.core.di.IServicesRegistry
 *  com.unity3d.services.core.domain.task.BaseTask
 *  com.unity3d.services.core.domain.task.BaseTask$DefaultImpls
 *  com.unity3d.services.core.domain.task.MetricTask$invoke
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.Locale
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 */
package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.InitializeEventsMetricSender;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.di.IServicesRegistry;
import com.unity3d.services.core.domain.task.BaseParams;
import com.unity3d.services.core.domain.task.BaseTask;
import com.unity3d.services.core.domain.task.MetricTask;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import dalvik.annotation.SourceDebugExtension;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
@SourceDebugExtension(value="SMAP\nMetricTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricTask.kt\ncom/unity3d/services/core/domain/task/MetricTask\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 IServiceComponent.kt\ncom/unity3d/services/core/di/IServiceComponentKt\n*L\n1#1,104:1\n31#2,6:105\n16#3,4:111\n*S KotlinDebug\n*F\n+ 1 MetricTask.kt\ncom/unity3d/services/core/domain/task/MetricTask\n*L\n23#1:105,6\n68#1:111,4\n*E\n")
@Metadata(d1={"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000*\n\b\u0000\u0010\u0001 \u0000*\u00020\u0002*\u0004\b\u0001\u0010\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0004B\u0005\u00a2\u0006\u0002\u0010\u0005J\u001e\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015H\u0002\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\n\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0016J\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0014\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0 H\u0002J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020$H\u0002J*\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010\u00152\u0006\u0010&\u001a\u00028\u0000H\u0096B\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0004\b'\u0010(J\b\u0010)\u001a\u00020\u0013H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006*"}, d2={"Lcom/unity3d/services/core/domain/task/MetricTask;", "P", "Lcom/unity3d/services/core/domain/task/BaseParams;", "R", "Lcom/unity3d/services/core/domain/task/BaseTask;", "()V", "duration", "", "getDuration", "()J", "setDuration", "(J)V", "taskStatus", "", "getTaskStatus", "()Ljava/lang/String;", "setTaskStatus", "(Ljava/lang/String;)V", "captureMetric", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "getMetric", "Lcom/unity3d/services/core/request/metrics/Metric;", "getMetricName", "getMetricNameForInitializeTask", "name", "getMetricNameForTask", "task", "", "getMetricTagsForState", "", "getSDKMetrics", "Lcom/unity3d/services/core/request/metrics/SDKMetricsSender;", "getStatePrefixLength", "", "invoke", "params", "invoke-gIAlu-s", "(Lcom/unity3d/services/core/domain/task/BaseParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendMetric", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public abstract class MetricTask<P extends BaseParams, R>
implements BaseTask<P, R> {
    private long duration;
    private String taskStatus = "unknown";

    public MetricTask() {
    }

    private final void captureMetric(Object object) {
        String string2 = Result.isSuccess-impl((Object)object) ? "success" : "failure";
        this.taskStatus = string2;
        this.sendMetric();
    }

    private final Metric getMetric() {
        return new Metric(this.getMetricName(), this.duration, this.getMetricTagsForState());
    }

    private final Map<String, String> getMetricTagsForState() {
        Map<String, String> map = InitializeEventsMetricSender.getInstance().getRetryTags();
        Intrinsics.checkNotNullExpressionValue(map, (String)"getInstance().retryTags");
        return map;
    }

    private final SDKMetricsSender getSDKMetrics() {
        return (SDKMetricsSender)((IServiceComponent)this).getServiceProvider().getRegistry().getService("", Reflection.getOrCreateKotlinClass(SDKMetricsSender.class));
    }

    private final int getStatePrefixLength() {
        return 15;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    static /* synthetic */ Object invoke-gIAlu-s$suspendImpl(MetricTask<? super P, R> var0, P var1_1, Continuation<? super Result<? extends R>> var2_2) {
        if (!(var2_2 instanceof invoke.1)) ** GOTO lbl-1000
        var3_3 = var2_2;
        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
            var3_3.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var3_3 = new ContinuationImpl(var0, var2_2){
                long J$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ MetricTask<P, R> this$0;
                {
                    this.this$0 = metricTask;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    Object object2 = MetricTask.invoke-gIAlu-s$suspendImpl(this.this$0, null, (Continuation)this);
                    if (object2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object2;
                    }
                    return Result.box-impl((Object)object2);
                }
            };
        }
        var4_4 = var3_3.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var6_6 = var3_3.label;
        if (var6_6 != 0) {
            if (var6_6 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            var18_7 = var3_3.J$0;
            var14_8 = (TimeUnit)var3_3.L$4;
            var20_9 = (MetricTask)var3_3.L$3;
            var13_10 = (Ref.ObjectRef)var3_3.L$2;
            var21_11 = (Ref.ObjectRef)var3_3.L$1;
            var12_12 = (MetricTask)var3_3.L$0;
            ResultKt.throwOnFailure((Object)var4_4);
            var15_13 = ((Result)var4_4).unbox-impl();
            var0 = var20_9;
            var16_14 = var21_11;
            var9_15 = var18_7;
        } else {
            ResultKt.throwOnFailure((Object)var4_4);
            var7_16 = new Ref.ObjectRef();
            var8_17 = TimeUnit.NANOSECONDS;
            var9_15 = System.nanoTime();
            var3_3.L$0 = var0;
            var3_3.L$1 = var7_16;
            var3_3.L$2 = var7_16;
            var3_3.L$3 = var0;
            var3_3.L$4 = var8_17;
            var3_3.J$0 = var9_15;
            var3_3.label = 1;
            var11_18 = BaseTask.DefaultImpls.invoke-gIAlu-s((BaseTask)var0, var1_1, (Continuation)var3_3);
            if (var11_18 == var5_5) {
                return var5_5;
            }
            var12_12 = var0;
            var13_10 = var7_16;
            var14_8 = var8_17;
            var15_13 = var11_18;
            var16_14 = var13_10;
        }
        var13_10.element = var15_13;
        var0.duration = var14_8.toMillis(System.nanoTime() - var9_15);
        var12_12.captureMetric(var16_14.element);
        return var16_14.element;
    }

    private final void sendMetric() {
        CharSequence charSequence = this.getMetricName();
        boolean bl = charSequence == null || charSequence.length() == 0;
        if (bl) {
            return;
        }
        this.getSDKMetrics().sendMetric(this.getMetric());
    }

    public final long getDuration() {
        return this.duration;
    }

    public String getMetricName() {
        return null;
    }

    public final String getMetricNameForInitializeTask(String string2) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"name");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("native_");
        stringBuilder.append(string2);
        stringBuilder.append("_task_");
        stringBuilder.append(this.taskStatus);
        stringBuilder.append("_time");
        return stringBuilder.toString();
    }

    public final String getMetricNameForTask(Object object) {
        Intrinsics.checkNotNullParameter((Object)object, (String)"task");
        String string2 = object.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"className");
        boolean bl = ((CharSequence)string2).length() == 0;
        if (bl) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"className");
        String string3 = string2.substring(this.getStatePrefixLength());
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"this as java.lang.String).substring(startIndex)");
        String string4 = string3.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
        StringBuilder stringBuilder = new StringBuilder(6 + (7 + string4.length()));
        stringBuilder.append("native_");
        stringBuilder.append(string4);
        stringBuilder.append("_state");
        return stringBuilder.toString();
    }

    public IServiceProvider getServiceProvider() {
        return BaseTask.DefaultImpls.getServiceProvider((BaseTask)this);
    }

    public final String getTaskStatus() {
        return this.taskStatus;
    }

    public Object invoke-gIAlu-s(P p2, Continuation<? super Result<? extends R>> continuation) {
        return MetricTask.invoke-gIAlu-s$suspendImpl(this, p2, continuation);
    }

    public final void setDuration(long l2) {
        this.duration = l2;
    }

    public final void setTaskStatus(String string2) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"<set-?>");
        this.taskStatus = string2;
    }
}

