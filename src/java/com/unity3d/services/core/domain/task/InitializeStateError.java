/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.domain.task.InitializeStateError$doWork
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 */
package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.task.BaseParams;
import com.unity3d.services.core.domain.task.InitializeStateError;
import com.unity3d.services.core.domain.task.MetricTask;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\t\u001a\u00020\u0002H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u000f"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateError;", "Lcom/unity3d/services/core/domain/task/MetricTask;", "Lcom/unity3d/services/core/domain/task/InitializeStateError$Params;", "", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;)V", "doWork", "Lkotlin/Result;", "params", "doWork-gIAlu-s", "(Lcom/unity3d/services/core/domain/task/InitializeStateError$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetricName", "", "Params", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class InitializeStateError
extends MetricTask<Params, Unit> {
    private final ISDKDispatchers dispatchers;

    public InitializeStateError(ISDKDispatchers iSDKDispatchers) {
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        this.dispatchers = iSDKDispatchers;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object doWork-gIAlu-s(Params var1_1, Continuation<? super Result<Unit>> var2_2) {
        if (!(var2_2 instanceof doWork.1)) ** GOTO lbl-1000
        var3_3 = var2_2;
        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
            var3_3.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var3_3 = new ContinuationImpl(this, var2_2){
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ InitializeStateError this$0;
                {
                    this.this$0 = initializeStateError;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    Object object2 = this.this$0.doWork-gIAlu-s(null, (Continuation<? super Result<Unit>>)((Continuation)this));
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
            ResultKt.throwOnFailure((Object)var4_4);
            return ((Result)var4_4).unbox-impl();
        }
        ResultKt.throwOnFailure((Object)var4_4);
        var7_7 = (CoroutineContext)this.dispatchers.getDefault();
        var8_8 = (Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object>(var1_1, null){
            final /* synthetic */ Params $params;
            int label;
            {
                this.$params = params;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object var1_1) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    var3_13 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var3_13;
                }
                ResultKt.throwOnFailure((Object)var1_1);
                var4_2 = this.$params;
                try {
                    var13_3 = new StringBuilder();
                    var13_3.append("Unity Ads init: halting init in ");
                    var13_3.append(var4_2.getErrorState().getMetricName());
                    var13_3.append(": ");
                    var13_3.append(var4_2.getException().getMessage());
                    com.unity3d.services.core.log.DeviceLog.error(var13_3.toString());
                    var18_4 = var4_2.getConfig().getModuleConfigurationList();
                    var19_5 = 0;
                    if (var18_4 == null) {
                        var18_4 = new java.lang.Class[]{};
                    }
                    var20_6 = var18_4.length;
                }
                catch (java.lang.Throwable var6_10) {
                    var8_9 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var6_10));
                    ** GOTO lbl33
                }
                catch (java.util.concurrent.CancellationException var5_12) {
                    throw var5_12;
                }
                do {
                    if (var19_5 < var20_6) {
                        var21_7 = var18_4[var19_5];
                        var22_8 = var4_2.getConfig().getModuleConfiguration(var21_7);
                        if (var22_8 != null) {
                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean((boolean)var22_8.initErrorState(var4_2.getConfig(), var4_2.getErrorState(), var4_2.getException().getMessage()));
                        }
                    } else {
                        var8_9 = Result.constructor-impl((Object)Unit.INSTANCE);
lbl33: // 2 sources:
                        if (Result.isSuccess-impl((Object)var8_9)) {
                            var8_9 = Result.constructor-impl((Object)var8_9);
                            return Result.box-impl((Object)var8_9);
                        }
                        var9_11 = Result.exceptionOrNull-impl((Object)var8_9);
                        if (var9_11 == null) return Result.box-impl((Object)var8_9);
                        var8_9 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var9_11));
                        return Result.box-impl((Object)var8_9);
                    }
                    ++var19_5;
                } while (true);
            }
        };
        var3_3.label = 1;
        var4_4 = BuildersKt.withContext((CoroutineContext)var7_7, (Function2)var8_8, (Continuation)var3_3);
        if (var4_4 != var5_5) return ((Result)var4_4).unbox-impl();
        return var5_5;
    }

    @Override
    public String getMetricName() {
        return this.getMetricNameForInitializeTask("error");
    }

    @Metadata(d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\r\u0010\u0011\u001a\u00060\u0005j\u0002`\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\bH\u00c6\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001c"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateError$Params;", "Lcom/unity3d/services/core/domain/task/BaseParams;", "errorState", "Lcom/unity3d/services/core/configuration/ErrorState;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "config", "Lcom/unity3d/services/core/configuration/Configuration;", "(Lcom/unity3d/services/core/configuration/ErrorState;Ljava/lang/Exception;Lcom/unity3d/services/core/configuration/Configuration;)V", "getConfig", "()Lcom/unity3d/services/core/configuration/Configuration;", "getErrorState", "()Lcom/unity3d/services/core/configuration/ErrorState;", "getException", "()Ljava/lang/Exception;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Params
    implements BaseParams {
        private final Configuration config;
        private final ErrorState errorState;
        private final Exception exception;

        public Params(ErrorState errorState, Exception exception, Configuration configuration) {
            Intrinsics.checkNotNullParameter((Object)((Object)errorState), (String)"errorState");
            Intrinsics.checkNotNullParameter((Object)((Object)exception), (String)"exception");
            Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
            this.errorState = errorState;
            this.exception = exception;
            this.config = configuration;
        }

        public static /* synthetic */ Params copy$default(Params params, ErrorState errorState, Exception exception, Configuration configuration, int n2, Object object) {
            if ((n2 & 1) != 0) {
                errorState = params.errorState;
            }
            if ((n2 & 2) != 0) {
                exception = params.exception;
            }
            if ((n2 & 4) != 0) {
                configuration = params.config;
            }
            return params.copy(errorState, exception, configuration);
        }

        public final ErrorState component1() {
            return this.errorState;
        }

        public final Exception component2() {
            return this.exception;
        }

        public final Configuration component3() {
            return this.config;
        }

        public final Params copy(ErrorState errorState, Exception exception, Configuration configuration) {
            Intrinsics.checkNotNullParameter((Object)((Object)errorState), (String)"errorState");
            Intrinsics.checkNotNullParameter((Object)((Object)exception), (String)"exception");
            Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
            return new Params(errorState, exception, configuration);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof Params)) {
                return false;
            }
            Params params = (Params)object;
            if (this.errorState != params.errorState) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)((Object)this.exception), (Object)((Object)params.exception))) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.config, (Object)params.config);
        }

        public final Configuration getConfig() {
            return this.config;
        }

        public final ErrorState getErrorState() {
            return this.errorState;
        }

        public final Exception getException() {
            return this.exception;
        }

        public int hashCode() {
            return 31 * (31 * this.errorState.hashCode() + this.exception.hashCode()) + this.config.hashCode();
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Params(errorState=");
            stringBuilder.append((Object)this.errorState);
            stringBuilder.append(", exception=");
            stringBuilder.append((Object)this.exception);
            stringBuilder.append(", config=");
            stringBuilder.append((Object)this.config);
            stringBuilder.append(')');
            return stringBuilder.toString();
        }
    }

}

