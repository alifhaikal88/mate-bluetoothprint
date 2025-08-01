/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.di.IServiceProvider
 *  com.unity3d.services.core.domain.task.BaseTask
 *  com.unity3d.services.core.domain.task.BaseTask$DefaultImpls
 *  com.unity3d.services.core.domain.task.InitializeStateConfigWithLoader$doWork
 *  com.unity3d.services.core.domain.task.InitializeStateNetworkError
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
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

import com.unity3d.services.ads.token.TokenStorage;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.task.BaseParams;
import com.unity3d.services.core.domain.task.BaseTask;
import com.unity3d.services.core.domain.task.InitializeStateConfigWithLoader;
import com.unity3d.services.core.domain.task.InitializeStateNetworkError;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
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
@Metadata(d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u0013"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateConfigWithLoader;", "Lcom/unity3d/services/core/domain/task/BaseTask;", "Lcom/unity3d/services/core/domain/task/InitializeStateConfigWithLoader$Params;", "Lcom/unity3d/services/core/configuration/Configuration;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "initializeStateNetworkError", "Lcom/unity3d/services/core/domain/task/InitializeStateNetworkError;", "tokenStorage", "Lcom/unity3d/services/ads/token/TokenStorage;", "sdkMetricsSender", "Lcom/unity3d/services/core/request/metrics/SDKMetricsSender;", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;Lcom/unity3d/services/core/domain/task/InitializeStateNetworkError;Lcom/unity3d/services/ads/token/TokenStorage;Lcom/unity3d/services/core/request/metrics/SDKMetricsSender;)V", "doWork", "Lkotlin/Result;", "params", "doWork-gIAlu-s", "(Lcom/unity3d/services/core/domain/task/InitializeStateConfigWithLoader$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Params", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class InitializeStateConfigWithLoader
implements BaseTask<Params, Configuration> {
    private final ISDKDispatchers dispatchers;
    private final InitializeStateNetworkError initializeStateNetworkError;
    private final SDKMetricsSender sdkMetricsSender;
    private final TokenStorage tokenStorage;

    public InitializeStateConfigWithLoader(ISDKDispatchers iSDKDispatchers, InitializeStateNetworkError initializeStateNetworkError, TokenStorage tokenStorage, SDKMetricsSender sDKMetricsSender) {
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        Intrinsics.checkNotNullParameter((Object)initializeStateNetworkError, (String)"initializeStateNetworkError");
        Intrinsics.checkNotNullParameter((Object)tokenStorage, (String)"tokenStorage");
        Intrinsics.checkNotNullParameter((Object)sDKMetricsSender, (String)"sdkMetricsSender");
        this.dispatchers = iSDKDispatchers;
        this.initializeStateNetworkError = initializeStateNetworkError;
        this.tokenStorage = tokenStorage;
        this.sdkMetricsSender = sDKMetricsSender;
    }

    public static final /* synthetic */ ISDKDispatchers access$getDispatchers$p(InitializeStateConfigWithLoader initializeStateConfigWithLoader) {
        return initializeStateConfigWithLoader.dispatchers;
    }

    public static final /* synthetic */ InitializeStateNetworkError access$getInitializeStateNetworkError$p(InitializeStateConfigWithLoader initializeStateConfigWithLoader) {
        return initializeStateConfigWithLoader.initializeStateNetworkError;
    }

    public static final /* synthetic */ SDKMetricsSender access$getSdkMetricsSender$p(InitializeStateConfigWithLoader initializeStateConfigWithLoader) {
        return initializeStateConfigWithLoader.sdkMetricsSender;
    }

    public static final /* synthetic */ TokenStorage access$getTokenStorage$p(InitializeStateConfigWithLoader initializeStateConfigWithLoader) {
        return initializeStateConfigWithLoader.tokenStorage;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object doWork-gIAlu-s(Params var1_1, Continuation<? super Result<? extends Configuration>> var2_2) {
        if (!(var2_2 instanceof doWork.1)) ** GOTO lbl-1000
        var3_3 = var2_2;
        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
            var3_3.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var3_3 = new ContinuationImpl(this, var2_2){
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ InitializeStateConfigWithLoader this$0;
                {
                    this.this$0 = initializeStateConfigWithLoader;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    Object object2 = this.this$0.doWork-gIAlu-s(null, (Continuation<? super Result<? extends Configuration>>)((Continuation)this));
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
        var8_8 = (Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends Configuration>>, Object>(this, var1_1, null){
            final /* synthetic */ Params $params;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            final /* synthetic */ InitializeStateConfigWithLoader this$0;
            {
                this.this$0 = initializeStateConfigWithLoader;
                this.$params = params;
                super(2, continuation);
            }

            public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                Function2<CoroutineScope, Continuation<? super Result<? extends Configuration>>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = object;
                return (Continuation)function2;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Configuration>> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
            }

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object var1_1) {
                block30 : {
                    block29 : {
                        block26 : {
                            block27 : {
                                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                var3_3 = this.label;
                                if (var3_3 != 0) {
                                    if (var3_3 != 1) {
                                        if (var3_3 != 2) {
                                            if (var3_3 != 3) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            var43_4 = (kotlin.jvm.internal.Ref$ObjectRef)this.L$1;
                                            var44_5 = (kotlin.jvm.internal.Ref$ObjectRef)this.L$0;
                                            ResultKt.throwOnFailure((Object)var1_1);
                                        }
                                        var21_6 = (kotlin.jvm.internal.Ref$ObjectRef)this.L$4;
                                        var35_7 = (kotlin.jvm.internal.Ref$ObjectRef)this.L$3;
                                        var29_8 = (kotlin.jvm.internal.Ref$ObjectRef)this.L$2;
                                        var28_9 = (Params)this.L$1;
                                        var27_10 = (InitializeStateConfigWithLoader)this.L$0;
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        var49_11 = ((Result)var1_1).unbox-impl();
                                        break block26;
                                    }
                                    var21_6 = (kotlin.jvm.internal.Ref$ObjectRef)this.L$4;
                                    var22_15 = (kotlin.jvm.internal.Ref$ObjectRef)this.L$3;
                                    var24_16 = (Params)this.L$2;
                                    var23_17 = (InitializeStateConfigWithLoader)this.L$1;
                                    (CoroutineScope)this.L$0;
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    break block27;
                                }
                                ResultKt.throwOnFailure((Object)var1_1);
                                var4_22 = (CoroutineScope)this.L$0;
                                var5_23 = this.this$0;
                                var6_24 = this.$params;
                                var15_25 = com.unity3d.services.core.configuration.PrivacyConfigStorage.getInstance();
                                var16_26 = new com.unity3d.services.core.device.reader.DeviceInfoDataFactory(InitializeStateConfigWithLoader.access$getSdkMetricsSender$p(var5_23));
                                var17_27 = new kotlin.jvm.internal.Ref$ObjectRef();
                                var17_27.element = new com.unity3d.services.core.configuration.ConfigurationLoader(new com.unity3d.services.core.configuration.ConfigurationRequestFactory(var6_24.getConfig(), var16_26.getDeviceInfoData(com.unity3d.services.core.configuration.InitRequestType.TOKEN)), InitializeStateConfigWithLoader.access$getSdkMetricsSender$p(var5_23), (com.unity3d.services.core.network.core.HttpClient)((com.unity3d.services.core.di.IServiceComponent)var5_23).getServiceProvider().getRegistry().getService("", kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.unity3d.services.core.network.core.HttpClient.class)));
                                var17_27.element = new com.unity3d.services.core.configuration.PrivacyConfigurationLoader((com.unity3d.services.core.configuration.IConfigurationLoader)var17_27.element, new com.unity3d.services.core.configuration.ConfigurationRequestFactory(var6_24.getConfig(), var16_26.getDeviceInfoData(com.unity3d.services.core.configuration.InitRequestType.PRIVACY)), var15_25, (com.unity3d.services.core.network.core.HttpClient)((com.unity3d.services.core.di.IServiceComponent)var5_23).getServiceProvider().getRegistry().getService("", kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.unity3d.services.core.network.core.HttpClient.class)));
                                var18_28 = new kotlin.jvm.internal.Ref$ObjectRef();
                                var18_28.element = new Configuration();
                                var51_29 = var6_24.getConfig().getMaxRetries();
                                var52_30 = var6_24.getConfig().getRetryScalingFactor();
                                var54_31 = var6_24.getConfig().getRetryDelay();
                                var56_32 = new com.unity3d.services.core.domain.task.InitializationException(com.unity3d.services.core.configuration.ErrorState.NetworkConfigRequest, new java.lang.Exception(), var6_24.getConfig());
                                var57_33 = (Function2)new Function2<java.lang.Integer, Continuation<? super kotlin.Unit>, Object>(var5_23, (kotlin.jvm.internal.Ref$ObjectRef<com.unity3d.services.core.configuration.IConfigurationLoader>)var17_27, (kotlin.jvm.internal.Ref$ObjectRef<Configuration>)var18_28, null){
                                    final /* synthetic */ kotlin.jvm.internal.Ref$ObjectRef<Configuration> $config;
                                    final /* synthetic */ kotlin.jvm.internal.Ref$ObjectRef<com.unity3d.services.core.configuration.IConfigurationLoader> $configurationLoader;
                                    /* synthetic */ int I$0;
                                    int label;
                                    final /* synthetic */ InitializeStateConfigWithLoader this$0;
                                    {
                                        this.this$0 = initializeStateConfigWithLoader;
                                        this.$configurationLoader = objectRef;
                                        this.$config = objectRef2;
                                        super(2, continuation);
                                    }

                                    public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                                        Function2<java.lang.Integer, Continuation<? super kotlin.Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                                        function2.I$0 = ((java.lang.Number)object).intValue();
                                        return (Continuation)function2;
                                    }

                                    public final Object invoke(int n, Continuation<? super kotlin.Unit> continuation) {
                                        return (this.create(n, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
                                    }

                                    /*
                                     * Enabled force condition propagation
                                     * Lifted jumps to return sites
                                     */
                                    public final Object invokeSuspend(Object object) {
                                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int n = this.label;
                                        if (n != 0) {
                                            if (n != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            ResultKt.throwOnFailure((Object)object);
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                            ResultKt.throwOnFailure((Object)object);
                                            if (this.I$0 > 0) {
                                                com.unity3d.services.core.configuration.InitializeEventsMetricSender.getInstance().onRetryConfig();
                                            }
                                            CoroutineContext coroutineContext = (CoroutineContext)InitializeStateConfigWithLoader.access$getDispatchers$p(this.this$0).getIo();
                                            Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super kotlin.Unit>, Object>(this.$configurationLoader, this.$config, this.this$0, null){
                                                final /* synthetic */ kotlin.jvm.internal.Ref$ObjectRef<Configuration> $config;
                                                final /* synthetic */ kotlin.jvm.internal.Ref$ObjectRef<com.unity3d.services.core.configuration.IConfigurationLoader> $configurationLoader;
                                                int label;
                                                final /* synthetic */ InitializeStateConfigWithLoader this$0;
                                                {
                                                    this.$configurationLoader = objectRef;
                                                    this.$config = objectRef2;
                                                    this.this$0 = initializeStateConfigWithLoader;
                                                    super(2, continuation);
                                                }

                                                public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                                }

                                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super kotlin.Unit> continuation) {
                                                    return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
                                                }

                                                public final Object invokeSuspend(Object object) {
                                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    if (this.label == 0) {
                                                        ResultKt.throwOnFailure((Object)object);
                                                        ((com.unity3d.services.core.configuration.IConfigurationLoader)this.$configurationLoader.element).loadConfiguration(new com.unity3d.services.core.configuration.IConfigurationLoaderListener(this.$config, this.this$0){
                                                            final /* synthetic */ kotlin.jvm.internal.Ref$ObjectRef<Configuration> $config;
                                                            final /* synthetic */ InitializeStateConfigWithLoader this$0;
                                                            {
                                                                this.$config = objectRef;
                                                                this.this$0 = initializeStateConfigWithLoader;
                                                            }

                                                            public void onError(String string2) {
                                                                Intrinsics.checkNotNullParameter((Object)string2, (String)"errorMsg");
                                                                SDKMetricsSender sDKMetricsSender = InitializeStateConfigWithLoader.access$getSdkMetricsSender$p(this.this$0);
                                                                com.unity3d.services.core.request.metrics.Metric metric = com.unity3d.services.core.request.metrics.TSIMetric.newEmergencySwitchOff();
                                                                Intrinsics.checkNotNullExpressionValue((Object)metric, (String)"newEmergencySwitchOff()");
                                                                sDKMetricsSender.sendMetric(metric);
                                                                throw new com.unity3d.services.core.extensions.AbortRetryException(string2);
                                                            }

                                                            public void onSuccess(Configuration configuration) {
                                                                Intrinsics.checkNotNullParameter((Object)configuration, (String)"configuration");
                                                                this.$config.element = configuration;
                                                                ((Configuration)this.$config.element).saveToDisk();
                                                                InitializeStateConfigWithLoader.access$getTokenStorage$p(this.this$0).setInitToken(((Configuration)this.$config.element).getUnifiedAuctionToken());
                                                            }
                                                        });
                                                        return kotlin.Unit.INSTANCE;
                                                    }
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                            };
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            if (BuildersKt.withContext((CoroutineContext)coroutineContext, (Function2)function2, (Continuation)continuation) != object2) return kotlin.Unit.INSTANCE;
                                            return object2;
                                        }
                                    }
                                };
                                this.L$0 = var4_22;
                                this.L$1 = var5_23;
                                this.L$2 = var6_24;
                                this.L$3 = var17_27;
                                this.L$4 = var18_28;
                                this.label = 1;
                                return this.label;
                            }
                            try {
                                var26_36 = Result.constructor-impl((Object)kotlin.Unit.INSTANCE);
                                ** GOTO lbl65
                            }
                            catch (java.lang.Throwable var19_18) {
                            }
                            finally {
                                var20_34 = var17_27;
                            }
                            var26_36 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var19_21));
lbl65: // 2 sources:
                            var27_10 = var23_17;
                            var28_9 = var24_16;
                            var29_8 = var22_15;
                            if (!Result.isFailure-impl((Object)var26_36)) ** GOTO lbl112
                            var32_37 = Result.exceptionOrNull-impl((Object)var26_36);
                            var33_38 = var32_37 instanceof com.unity3d.services.core.extensions.AbortRetryException;
                            if (var33_38 != false) throw new com.unity3d.services.core.domain.task.InitializationException(com.unity3d.services.core.configuration.ErrorState.NetworkConfigRequest, (java.lang.Exception)var32_37, var28_9.getConfig());
                            var47_39 = InitializeStateConfigWithLoader.access$getInitializeStateNetworkError$p(var27_10);
                            var48_40 = (BaseParams)new com.unity3d.services.core.domain.task.InitializeStateNetworkError$Params(var28_9.getConfig());
                            this.L$0 = var27_10;
                            this.L$1 = var28_9;
                            this.L$2 = var29_8;
                            this.L$3 = var21_6;
                            this.L$4 = var21_6;
                            this.label = 2;
                            var49_11 = var47_39.invoke-gIAlu-s(var48_40, (Continuation)this);
                            if (var49_11 == var2_2) {
                                return var2_2;
                            }
                            var35_7 = var21_6;
                        }
                        try {
                            var37_41 = Result.constructor-impl((Object)Result.box-impl((Object)var49_11));
                            ** GOTO lbl96
                        }
                        catch (java.lang.Throwable var34_12) {
                            break block29;
                        }
                        catch (java.lang.Throwable var34_13) {
                            var35_7 = var21_6;
                        }
                    }
                    try {
                        var37_41 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var34_14));
lbl96: // 2 sources:
                        var38_42 = var35_7;
                        var39_43 = var28_9;
                        if (Result.isSuccess-impl((Object)var37_41) == false) throw new com.unity3d.services.core.domain.task.InitializationException(com.unity3d.services.core.configuration.ErrorState.NetworkConfigRequest, new java.lang.Exception("No connected events within the timeout!"), var39_43.getConfig());
                        com.unity3d.services.core.configuration.InitializeEventsMetricSender.getInstance().onRetryConfig();
                        var40_44 = (CoroutineContext)InitializeStateConfigWithLoader.access$getDispatchers$p(var27_10).getIo();
                        var41_45 = new Function2<CoroutineScope, Continuation<? super kotlin.Unit>, Object>((kotlin.jvm.internal.Ref$ObjectRef<com.unity3d.services.core.configuration.IConfigurationLoader>)var29_8, (kotlin.jvm.internal.Ref$ObjectRef<Configuration>)var38_42, var27_10, var39_43, null){
                            final /* synthetic */ kotlin.jvm.internal.Ref$ObjectRef<Configuration> $config;
                            final /* synthetic */ kotlin.jvm.internal.Ref$ObjectRef<com.unity3d.services.core.configuration.IConfigurationLoader> $configurationLoader;
                            final /* synthetic */ Params $params;
                            int label;
                            final /* synthetic */ InitializeStateConfigWithLoader this$0;
                            {
                                this.$configurationLoader = objectRef;
                                this.$config = objectRef2;
                                this.this$0 = initializeStateConfigWithLoader;
                                this.$params = params;
                                super(2, continuation);
                            }

                            public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                                Function2<CoroutineScope, Continuation<? super kotlin.Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                                return (Continuation)function2;
                            }

                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super kotlin.Unit> continuation) {
                                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                if (this.label == 0) {
                                    ResultKt.throwOnFailure((Object)object);
                                    ((com.unity3d.services.core.configuration.IConfigurationLoader)this.$configurationLoader.element).loadConfiguration(new com.unity3d.services.core.configuration.IConfigurationLoaderListener(this.$config, this.this$0, this.$params){
                                        final /* synthetic */ kotlin.jvm.internal.Ref$ObjectRef<Configuration> $config;
                                        final /* synthetic */ Params $params;
                                        final /* synthetic */ InitializeStateConfigWithLoader this$0;
                                        {
                                            this.$config = objectRef;
                                            this.this$0 = initializeStateConfigWithLoader;
                                            this.$params = params;
                                        }

                                        public void onError(String string2) {
                                            Intrinsics.checkNotNullParameter((Object)string2, (String)"errorMsg");
                                            SDKMetricsSender sDKMetricsSender = InitializeStateConfigWithLoader.access$getSdkMetricsSender$p(this.this$0);
                                            com.unity3d.services.core.request.metrics.Metric metric = com.unity3d.services.core.request.metrics.TSIMetric.newEmergencySwitchOff();
                                            Intrinsics.checkNotNullExpressionValue((Object)metric, (String)"newEmergencySwitchOff()");
                                            sDKMetricsSender.sendMetric(metric);
                                            throw new com.unity3d.services.core.domain.task.InitializationException(com.unity3d.services.core.configuration.ErrorState.NetworkConfigRequest, new java.lang.Exception(string2), this.$params.getConfig());
                                        }

                                        public void onSuccess(Configuration configuration) {
                                            Intrinsics.checkNotNullParameter((Object)configuration, (String)"configuration");
                                            this.$config.element = configuration;
                                            ((Configuration)this.$config.element).saveToDisk();
                                            InitializeStateConfigWithLoader.access$getTokenStorage$p(this.this$0).setInitToken(((Configuration)this.$config.element).getUnifiedAuctionToken());
                                        }
                                    });
                                    return kotlin.Unit.INSTANCE;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        };
                        var42_46 = (Function2)var41_45;
                        this.L$0 = var38_42;
                        this.L$1 = var21_6;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 3;
                        if (BuildersKt.withContext((CoroutineContext)var40_44, (Function2)var42_46, (Continuation)this) == var2_2) {
                            return var2_2;
                        }
                        break block30;
lbl112: // 1 sources:
                        var30_47 = (Configuration)var21_6.element;
                        var31_49 = var21_6;
lbl114: // 2 sources:
                        do {
                            var21_6.element = var30_47;
                            var10_50 = Result.constructor-impl((Object)((Configuration)var31_49.element));
                            break;
                        } while (true);
                    }
                    catch (java.lang.Throwable var8_51) {
                        var10_50 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var8_51));
                    }
lbl120: // 2 sources:
                    if (Result.isSuccess-impl((Object)var10_50)) {
                        var10_50 = Result.constructor-impl((Object)var10_50);
                        return Result.box-impl((Object)var10_50);
                    }
                    var11_52 = Result.exceptionOrNull-impl((Object)var10_50);
                    if (var11_52 == null) return Result.box-impl((Object)var10_50);
                    var10_50 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var11_52));
                    return Result.box-impl((Object)var10_50);
                    catch (java.util.concurrent.CancellationException var7_53) {
                        throw var7_53;
                    }
                    ** GOTO lbl120
                }
                var43_4 = var21_6;
                var44_5 = var38_42;
                var30_47 = (Configuration)var44_5.element;
                var45_48 = var44_5;
                var21_6 = var43_4;
                var31_49 = var45_48;
                ** while (true)
            }
        };
        var3_3.label = 1;
        var4_4 = BuildersKt.withContext((CoroutineContext)var7_7, (Function2)var8_8, (Continuation)var3_3);
        if (var4_4 != var5_5) return ((Result)var4_4).unbox-impl();
        return var5_5;
    }

    public IServiceProvider getServiceProvider() {
        return BaseTask.DefaultImpls.getServiceProvider((BaseTask)this);
    }

    public Object invoke-gIAlu-s(Params params, Continuation<? super Result<? extends Configuration>> continuation) {
        return BaseTask.DefaultImpls.invoke-gIAlu-s((BaseTask)this, (BaseParams)params, continuation);
    }

    @Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateConfigWithLoader$Params;", "Lcom/unity3d/services/core/domain/task/BaseParams;", "config", "Lcom/unity3d/services/core/configuration/Configuration;", "(Lcom/unity3d/services/core/configuration/Configuration;)V", "getConfig", "()Lcom/unity3d/services/core/configuration/Configuration;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Params
    implements BaseParams {
        private final Configuration config;

        public Params(Configuration configuration) {
            Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
            this.config = configuration;
        }

        public static /* synthetic */ Params copy$default(Params params, Configuration configuration, int n, Object object) {
            if ((n & 1) != 0) {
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

