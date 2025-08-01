/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.domain.task.InitializeStateNetworkError$doWork
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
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
import com.unity3d.services.core.connectivity.ConnectivityMonitor;
import com.unity3d.services.core.connectivity.IConnectivityListener;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.task.BaseParams;
import com.unity3d.services.core.domain.task.InitializeStateNetworkError;
import com.unity3d.services.core.domain.task.MetricTask;
import com.unity3d.services.core.log.DeviceLog;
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
@Metadata(d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u001cB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010\u001b\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u001d"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateNetworkError;", "Lcom/unity3d/services/core/domain/task/MetricTask;", "Lcom/unity3d/services/core/domain/task/InitializeStateNetworkError$Params;", "", "Lcom/unity3d/services/core/connectivity/IConnectivityListener;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;)V", "connectedEventThreshold", "", "continuation", "Lkotlin/coroutines/Continuation;", "lastConnectedEventTimeMs", "", "maximumConnectedEvents", "receivedConnectedEvents", "doWork", "Lkotlin/Result;", "params", "doWork-gIAlu-s", "(Lcom/unity3d/services/core/domain/task/InitializeStateNetworkError$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetricName", "", "onConnected", "onDisconnected", "shouldHandleConnectedEvent", "", "startListening", "Params", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class InitializeStateNetworkError
extends MetricTask<Params, Unit>
implements IConnectivityListener {
    private int connectedEventThreshold;
    private Continuation<? super Unit> continuation;
    private final ISDKDispatchers dispatchers;
    private long lastConnectedEventTimeMs;
    private int maximumConnectedEvents;
    private int receivedConnectedEvents;

    public InitializeStateNetworkError(ISDKDispatchers iSDKDispatchers) {
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        this.dispatchers = iSDKDispatchers;
        this.maximumConnectedEvents = 500;
        this.connectedEventThreshold = 10000;
    }

    public static final /* synthetic */ void access$setConnectedEventThreshold$p(InitializeStateNetworkError initializeStateNetworkError, int n2) {
        initializeStateNetworkError.connectedEventThreshold = n2;
    }

    public static final /* synthetic */ void access$setMaximumConnectedEvents$p(InitializeStateNetworkError initializeStateNetworkError, int n2) {
        initializeStateNetworkError.maximumConnectedEvents = n2;
    }

    public static final /* synthetic */ void access$startListening(InitializeStateNetworkError initializeStateNetworkError, Continuation continuation) {
        initializeStateNetworkError.startListening((Continuation<? super Unit>)continuation);
    }

    private final boolean shouldHandleConnectedEvent() {
        return System.currentTimeMillis() - this.lastConnectedEventTimeMs >= (long)this.connectedEventThreshold && this.receivedConnectedEvents <= this.maximumConnectedEvents;
    }

    private final void startListening(Continuation<? super Unit> continuation) {
        this.continuation = continuation;
        ConnectivityMonitor.addListener(this);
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
                final /* synthetic */ InitializeStateNetworkError this$0;
                {
                    this.this$0 = initializeStateNetworkError;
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
        var8_8 = (Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object>(this, var1_1, null){
            final /* synthetic */ Params $params;
            Object L$0;
            int label;
            final /* synthetic */ InitializeStateNetworkError this$0;
            {
                this.this$0 = initializeStateNetworkError;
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
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2;
                InitializeStateNetworkError initializeStateNetworkError;
                Object object3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n2 = this.label;
                if (n2 != 0) {
                    if (n2 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    initializeStateNetworkError = (InitializeStateNetworkError)this.L$0;
                    ResultKt.throwOnFailure((Object)object);
                } else {
                    ResultKt.throwOnFailure((Object)object);
                    InitializeStateNetworkError initializeStateNetworkError2 = this.this$0;
                    Params params = this.$params;
                    DeviceLog.error("Unity Ads init: network error, waiting for connection events");
                    InitializeStateNetworkError.access$setMaximumConnectedEvents$p(initializeStateNetworkError2, params.getConfig().getMaximumConnectedEvents());
                    InitializeStateNetworkError.access$setConnectedEventThreshold$p(initializeStateNetworkError2, params.getConfig().getConnectedEventThreshold());
                    long l2 = params.getConfig().getNetworkErrorTimeout();
                    Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(initializeStateNetworkError2, null){
                        Object L$0;
                        int label;
                        final /* synthetic */ InitializeStateNetworkError this$0;
                        {
                            this.this$0 = initializeStateNetworkError;
                            super(2, continuation);
                        }

                        public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
                        }

                        /*
                         * Enabled force condition propagation
                         * Lifted jumps to return sites
                         */
                        public final Object invokeSuspend(Object object) {
                            Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int n2 = this.label;
                            if (n2 != 0) {
                                if (n2 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                (InitializeStateNetworkError)this.L$0;
                                ResultKt.throwOnFailure((Object)object);
                                return Unit.INSTANCE;
                            } else {
                                ResultKt.throwOnFailure((Object)object);
                                InitializeStateNetworkError initializeStateNetworkError = this.this$0;
                                this.L$0 = initializeStateNetworkError;
                                this.label = 1;
                                Continuation continuation = (Continuation)this;
                                kotlinx.coroutines.CancellableContinuationImpl cancellableContinuationImpl = new kotlinx.coroutines.CancellableContinuationImpl(IntrinsicsKt.intercepted((Continuation)continuation), 1);
                                cancellableContinuationImpl.initCancellability();
                                InitializeStateNetworkError.access$startListening(initializeStateNetworkError, (Continuation)((kotlinx.coroutines.CancellableContinuation)cancellableContinuationImpl));
                                Object object3 = cancellableContinuationImpl.getResult();
                                if (object3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended((Continuation)continuation);
                                }
                                if (object3 != object2) return Unit.INSTANCE;
                                return object2;
                            }
                        }
                    };
                    this.L$0 = initializeStateNetworkError2;
                    this.label = 1;
                    Object object4 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull((long)l2, (Function2)function2, (Continuation)this);
                    if (object4 == object3) {
                        return object3;
                    }
                    initializeStateNetworkError = initializeStateNetworkError2;
                    object = object4;
                }
                try {
                    if ((Unit)object == null) {
                        ConnectivityMonitor.removeListener(initializeStateNetworkError);
                        throw new java.lang.Exception("No connected events within the timeout!");
                    }
                    object2 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (java.lang.Throwable throwable) {
                    object2 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)throwable));
                }
                if (Result.isSuccess-impl((Object)object2)) {
                    object2 = Result.constructor-impl((Object)object2);
                    return Result.box-impl((Object)object2);
                }
                java.lang.Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
                if (throwable == null) return Result.box-impl((Object)object2);
                object2 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)throwable));
                return Result.box-impl((Object)object2);
                catch (java.util.concurrent.CancellationException cancellationException) {
                    throw cancellationException;
                }
            }
        };
        var3_3.label = 1;
        var4_4 = BuildersKt.withContext((CoroutineContext)var7_7, (Function2)var8_8, (Continuation)var3_3);
        if (var4_4 != var5_5) return ((Result)var4_4).unbox-impl();
        return var5_5;
    }

    @Override
    public String getMetricName() {
        return this.getMetricNameForInitializeTask("error_network");
    }

    @Override
    public void onConnected() {
        this.receivedConnectedEvents = 1 + this.receivedConnectedEvents;
        DeviceLog.debug("Unity Ads init got connected event");
        if (this.shouldHandleConnectedEvent()) {
            Continuation<? super Unit> continuation = this.continuation;
            if (continuation != null) {
                continuation.resumeWith(Result.constructor-impl((Object)Unit.INSTANCE));
            }
            this.continuation = null;
        }
        if (this.receivedConnectedEvents > this.maximumConnectedEvents) {
            ConnectivityMonitor.removeListener(this);
        }
        this.lastConnectedEventTimeMs = System.currentTimeMillis();
    }

    @Override
    public void onDisconnected() {
        DeviceLog.debug("Unity Ads init got disconnected event");
    }

    @Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateNetworkError$Params;", "Lcom/unity3d/services/core/domain/task/BaseParams;", "config", "Lcom/unity3d/services/core/configuration/Configuration;", "(Lcom/unity3d/services/core/configuration/Configuration;)V", "getConfig", "()Lcom/unity3d/services/core/configuration/Configuration;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Params
    implements BaseParams {
        private final Configuration config;

        public Params(Configuration configuration) {
            Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
            this.config = configuration;
        }

        public static /* synthetic */ Params copy$default(Params params, Configuration configuration, int n2, Object object) {
            if ((n2 & 1) != 0) {
                configuration = params.config;
            }
            return params.copy(configuration);
        }

        public final Configuration component1() {
            return this.config;
        }

        public final Params copy(Configuration configuration) {
            Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
            return new Params(configuration);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof Params)) {
                return false;
            }
            Params params = (Params)object;
            return Intrinsics.areEqual((Object)this.config, (Object)params.config);
        }

        public final Configuration getConfig() {
            return this.config;
        }

        public int hashCode() {
            return this.config.hashCode();
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Params(config=");
            stringBuilder.append((Object)this.config);
            stringBuilder.append(')');
            return stringBuilder.toString();
        }
    }

}

