/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.domain.task.InitializeSDK$doWork
 *  com.unity3d.services.core.domain.task.InitializeSDK$executeErrorState
 *  com.unity3d.services.core.domain.task.InitializeSDK$handleInitializationException
 *  com.unity3d.services.core.domain.task.InitializeStateConfig
 *  com.unity3d.services.core.domain.task.InitializeStateCreate
 *  com.unity3d.services.core.domain.task.InitializeStateError
 *  com.unity3d.services.core.domain.task.InitializeStateError$Params
 *  com.unity3d.services.core.domain.task.InitializeStateReset
 *  com.unity3d.services.core.domain.task.MetricTask
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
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
import com.unity3d.services.core.domain.task.ConfigFileFromLocalStorage;
import com.unity3d.services.core.domain.task.EmptyParams;
import com.unity3d.services.core.domain.task.InitializationException;
import com.unity3d.services.core.domain.task.InitializeSDK;
import com.unity3d.services.core.domain.task.InitializeStateComplete;
import com.unity3d.services.core.domain.task.InitializeStateConfig;
import com.unity3d.services.core.domain.task.InitializeStateCreate;
import com.unity3d.services.core.domain.task.InitializeStateCreateWithRemote;
import com.unity3d.services.core.domain.task.InitializeStateError;
import com.unity3d.services.core.domain.task.InitializeStateLoadCache;
import com.unity3d.services.core.domain.task.InitializeStateLoadWeb;
import com.unity3d.services.core.domain.task.InitializeStateReset;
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
@Metadata(d1={"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BU\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\u0002\u0010\u0018J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u0002H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b\u001c\u0010\u001dJ<\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$H\u0082@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b%\u0010&J\b\u0010'\u001a\u00020(H\u0016J\u0019\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+H\u0082@\u00f8\u0001\u0002\u00a2\u0006\u0002\u0010,R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006-"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeSDK;", "Lcom/unity3d/services/core/domain/task/MetricTask;", "Lcom/unity3d/services/core/domain/task/EmptyParams;", "", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "configFileFromLocalStorage", "Lcom/unity3d/services/core/domain/task/ConfigFileFromLocalStorage;", "initializeStateReset", "Lcom/unity3d/services/core/domain/task/InitializeStateReset;", "initializeStateError", "Lcom/unity3d/services/core/domain/task/InitializeStateError;", "initializeStateConfig", "Lcom/unity3d/services/core/domain/task/InitializeStateConfig;", "initializeStateCreate", "Lcom/unity3d/services/core/domain/task/InitializeStateCreate;", "initializeStateLoadCache", "Lcom/unity3d/services/core/domain/task/InitializeStateLoadCache;", "initializeStateCreateWithRemote", "Lcom/unity3d/services/core/domain/task/InitializeStateCreateWithRemote;", "initializeStateLoadWeb", "Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb;", "initializeStateComplete", "Lcom/unity3d/services/core/domain/task/InitializeStateComplete;", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;Lcom/unity3d/services/core/domain/task/ConfigFileFromLocalStorage;Lcom/unity3d/services/core/domain/task/InitializeStateReset;Lcom/unity3d/services/core/domain/task/InitializeStateError;Lcom/unity3d/services/core/domain/task/InitializeStateConfig;Lcom/unity3d/services/core/domain/task/InitializeStateCreate;Lcom/unity3d/services/core/domain/task/InitializeStateLoadCache;Lcom/unity3d/services/core/domain/task/InitializeStateCreateWithRemote;Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb;Lcom/unity3d/services/core/domain/task/InitializeStateComplete;)V", "doWork", "Lkotlin/Result;", "params", "doWork-gIAlu-s", "(Lcom/unity3d/services/core/domain/task/EmptyParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeErrorState", "errorState", "Lcom/unity3d/services/core/configuration/ErrorState;", "taskException", "", "configuration", "Lcom/unity3d/services/core/configuration/Configuration;", "executeErrorState-BWLJW6A", "(Lcom/unity3d/services/core/configuration/ErrorState;Ljava/lang/Throwable;Lcom/unity3d/services/core/configuration/Configuration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetricName", "", "handleInitializationException", "exception", "Lcom/unity3d/services/core/domain/task/InitializationException;", "(Lcom/unity3d/services/core/domain/task/InitializationException;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class InitializeSDK
extends MetricTask<EmptyParams, Unit> {
    private final ConfigFileFromLocalStorage configFileFromLocalStorage;
    private final ISDKDispatchers dispatchers;
    private final InitializeStateComplete initializeStateComplete;
    private final InitializeStateConfig initializeStateConfig;
    private final InitializeStateCreate initializeStateCreate;
    private final InitializeStateCreateWithRemote initializeStateCreateWithRemote;
    private final InitializeStateError initializeStateError;
    private final InitializeStateLoadCache initializeStateLoadCache;
    private final InitializeStateLoadWeb initializeStateLoadWeb;
    private final InitializeStateReset initializeStateReset;

    public InitializeSDK(ISDKDispatchers iSDKDispatchers, ConfigFileFromLocalStorage configFileFromLocalStorage, InitializeStateReset initializeStateReset, InitializeStateError initializeStateError, InitializeStateConfig initializeStateConfig, InitializeStateCreate initializeStateCreate, InitializeStateLoadCache initializeStateLoadCache, InitializeStateCreateWithRemote initializeStateCreateWithRemote, InitializeStateLoadWeb initializeStateLoadWeb, InitializeStateComplete initializeStateComplete) {
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        Intrinsics.checkNotNullParameter((Object)((Object)configFileFromLocalStorage), (String)"configFileFromLocalStorage");
        Intrinsics.checkNotNullParameter((Object)initializeStateReset, (String)"initializeStateReset");
        Intrinsics.checkNotNullParameter((Object)initializeStateError, (String)"initializeStateError");
        Intrinsics.checkNotNullParameter((Object)initializeStateConfig, (String)"initializeStateConfig");
        Intrinsics.checkNotNullParameter((Object)initializeStateCreate, (String)"initializeStateCreate");
        Intrinsics.checkNotNullParameter((Object)((Object)initializeStateLoadCache), (String)"initializeStateLoadCache");
        Intrinsics.checkNotNullParameter((Object)((Object)initializeStateCreateWithRemote), (String)"initializeStateCreateWithRemote");
        Intrinsics.checkNotNullParameter((Object)((Object)initializeStateLoadWeb), (String)"initializeStateLoadWeb");
        Intrinsics.checkNotNullParameter((Object)((Object)initializeStateComplete), (String)"initializeStateComplete");
        this.dispatchers = iSDKDispatchers;
        this.configFileFromLocalStorage = configFileFromLocalStorage;
        this.initializeStateReset = initializeStateReset;
        this.initializeStateError = initializeStateError;
        this.initializeStateConfig = initializeStateConfig;
        this.initializeStateCreate = initializeStateCreate;
        this.initializeStateLoadCache = initializeStateLoadCache;
        this.initializeStateCreateWithRemote = initializeStateCreateWithRemote;
        this.initializeStateLoadWeb = initializeStateLoadWeb;
        this.initializeStateComplete = initializeStateComplete;
    }

    public static final /* synthetic */ Object access$executeErrorState-BWLJW6A(InitializeSDK initializeSDK, ErrorState errorState, Throwable throwable, Configuration configuration, Continuation continuation) {
        return initializeSDK.executeErrorState-BWLJW6A(errorState, throwable, configuration, (Continuation<? super Result<Unit>>)continuation);
    }

    public static final /* synthetic */ ConfigFileFromLocalStorage access$getConfigFileFromLocalStorage$p(InitializeSDK initializeSDK) {
        return initializeSDK.configFileFromLocalStorage;
    }

    public static final /* synthetic */ InitializeStateComplete access$getInitializeStateComplete$p(InitializeSDK initializeSDK) {
        return initializeSDK.initializeStateComplete;
    }

    public static final /* synthetic */ InitializeStateConfig access$getInitializeStateConfig$p(InitializeSDK initializeSDK) {
        return initializeSDK.initializeStateConfig;
    }

    public static final /* synthetic */ InitializeStateCreate access$getInitializeStateCreate$p(InitializeSDK initializeSDK) {
        return initializeSDK.initializeStateCreate;
    }

    public static final /* synthetic */ InitializeStateCreateWithRemote access$getInitializeStateCreateWithRemote$p(InitializeSDK initializeSDK) {
        return initializeSDK.initializeStateCreateWithRemote;
    }

    public static final /* synthetic */ InitializeStateLoadCache access$getInitializeStateLoadCache$p(InitializeSDK initializeSDK) {
        return initializeSDK.initializeStateLoadCache;
    }

    public static final /* synthetic */ InitializeStateLoadWeb access$getInitializeStateLoadWeb$p(InitializeSDK initializeSDK) {
        return initializeSDK.initializeStateLoadWeb;
    }

    public static final /* synthetic */ InitializeStateReset access$getInitializeStateReset$p(InitializeSDK initializeSDK) {
        return initializeSDK.initializeStateReset;
    }

    public static final /* synthetic */ Object access$handleInitializationException(InitializeSDK initializeSDK, InitializationException initializationException, Continuation continuation) {
        return initializeSDK.handleInitializationException(initializationException, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private final Object executeErrorState-BWLJW6A(ErrorState var1_1, Throwable var2_2, Configuration var3_3, Continuation<? super Result<Unit>> var4_4) {
        if (!(var4_4 instanceof executeErrorState.1)) ** GOTO lbl-1000
        var5_5 = var4_4;
        if ((Integer.MIN_VALUE & var5_5.label) != 0) {
            var5_5.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var5_5 = new ContinuationImpl(this, var4_4){
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ InitializeSDK this$0;
                {
                    this.this$0 = initializeSDK;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    Object object2 = InitializeSDK.access$executeErrorState-BWLJW6A(this.this$0, null, null, null, (Continuation)this);
                    if (object2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object2;
                    }
                    return Result.box-impl((Object)object2);
                }
            };
        }
        var6_6 = var5_5.result;
        var7_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var8_8 = var5_5.label;
        if (var8_8 != 0) {
            if (var8_8 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            ResultKt.throwOnFailure((Object)var6_6);
            return ((Result)var6_6).unbox-impl();
        }
        ResultKt.throwOnFailure((Object)var6_6);
        var9_9 = this.initializeStateError;
        var10_10 = var2_2 != null ? var2_2.getMessage() : null;
        var11_11 = (BaseParams)new InitializeStateError.Params(var1_1, new Exception(var10_10), var3_3);
        var5_5.label = 1;
        var12_12 = var9_9.invoke-gIAlu-s(var11_11, (Continuation)var5_5);
        if (var12_12 != var7_7) return var12_12;
        return var7_7;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private final Object handleInitializationException(InitializationException var1_1, Continuation<? super Unit> var2_2) {
        if (!(var2_2 instanceof handleInitializationException.1)) ** GOTO lbl-1000
        var3_3 = var2_2;
        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
            var3_3.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var3_3 = new ContinuationImpl(this, var2_2){
                Object L$0;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ InitializeSDK this$0;
                {
                    this.this$0 = initializeSDK;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return InitializeSDK.access$handleInitializationException(this.this$0, null, (Continuation)this);
                }
            };
        }
        var4_4 = var3_3.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var6_6 = var3_3.label;
        if (var6_6 == 0) {
            ResultKt.throwOnFailure((Object)var4_4);
            var7_7 = var1_1.getErrorState();
            var8_8 = var1_1.getOriginalException();
            var9_9 = var1_1.getConfig();
            var3_3.L$0 = var1_1;
            var3_3.label = 1;
            if (this.executeErrorState-BWLJW6A(var7_7, var8_8, var9_9, (Continuation<? super Result<Unit>>)var3_3) != var5_5) throw var1_1;
            return var5_5;
        }
        if (var6_6 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        var1_1 = (InitializationException)var3_3.L$0;
        ResultKt.throwOnFailure((Object)var4_4);
        ((Result)var4_4).unbox-impl();
        throw var1_1;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object doWork-gIAlu-s(EmptyParams var1_1, Continuation<? super Result<Unit>> var2_2) {
        if (!(var2_2 instanceof doWork.1)) ** GOTO lbl-1000
        var3_3 = var2_2;
        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
            var3_3.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var3_3 = new ContinuationImpl(this, var2_2){
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ InitializeSDK this$0;
                {
                    this.this$0 = initializeSDK;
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
        var8_8 = (Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object>(this, null){
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ InitializeSDK this$0;
            {
                this.this$0 = initializeSDK;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = object;
                return (Continuation)function2;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object var1_1) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [33[CASE]], but top level block is 7[TRYBLOCK]
                // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
                // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
                // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.a(Method.java:474)
                // org.benf.cfr.reader.entities.c.d.a(ClassFileDumperAnonymousInner.java:87)
                // org.benf.cfr.reader.b.a.b.a.x.b(ConstructorInvokationAnonymousInner.java:73)
                // org.benf.cfr.reader.b.a.b.a.c.a(AbstractExpression.java:119)
                // org.benf.cfr.reader.b.a.b.a.t.b(CastExpression.java:94)
                // org.benf.cfr.reader.b.a.b.a.c.a(AbstractExpression.java:119)
                // org.benf.cfr.reader.b.a.b.a.c.a(AbstractExpression.java:80)
                // org.benf.cfr.reader.util.output.t.a(StreamDumper.java:146)
                // org.benf.cfr.reader.b.a.d.b.g.a(StructuredAssignment.java:59)
                // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:204)
                // org.benf.cfr.reader.b.a.d.b.e.a(Block.java:543)
                // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:204)
                // org.benf.cfr.reader.entities.attributes.f.a(AttributeCode.java:141)
                // org.benf.cfr.reader.util.output.t.a(StreamDumper.java:146)
                // org.benf.cfr.reader.entities.g.a(Method.java:493)
                // org.benf.cfr.reader.entities.c.g.a(ClassFileDumperNormal.java:87)
                // org.benf.cfr.reader.entities.d.a(ClassFile.java:1000)
                // org.benf.cfr.reader.b.a(Driver.java:134)
                // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
                // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
                // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
                // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
                // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
                // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
                // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
                // java.lang.Thread.run(Thread.java:929)
                throw new IllegalStateException("Decompilation failed");
            }
        };
        var3_3.label = 1;
        var4_4 = BuildersKt.withContext((CoroutineContext)var7_7, (Function2)var8_8, (Continuation)var3_3);
        if (var4_4 != var5_5) return ((Result)var4_4).unbox-impl();
        return var5_5;
    }

    public String getMetricName() {
        return this.getMetricNameForInitializeTask("initialize");
    }
}

