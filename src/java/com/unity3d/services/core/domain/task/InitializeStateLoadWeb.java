/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.domain.task.BaseParams
 *  com.unity3d.services.core.domain.task.InitializeStateLoadWeb$doWork
 *  com.unity3d.services.core.domain.task.InitializeStateNetworkError
 *  com.unity3d.services.core.domain.task.MetricTask
 *  com.unity3d.services.core.network.core.HttpClient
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

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.task.BaseParams;
import com.unity3d.services.core.domain.task.InitializeStateLoadWeb;
import com.unity3d.services.core.domain.task.InitializeStateNetworkError;
import com.unity3d.services.core.domain.task.MetricTask;
import com.unity3d.services.core.network.core.HttpClient;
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
@Metadata(d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0006\u0010\r\u001a\u00020\u0002H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u0014"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb;", "Lcom/unity3d/services/core/domain/task/MetricTask;", "Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb$Params;", "Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb$LoadWebResult;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "initializeStateNetworkError", "Lcom/unity3d/services/core/domain/task/InitializeStateNetworkError;", "httpClient", "Lcom/unity3d/services/core/network/core/HttpClient;", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;Lcom/unity3d/services/core/domain/task/InitializeStateNetworkError;Lcom/unity3d/services/core/network/core/HttpClient;)V", "doWork", "Lkotlin/Result;", "params", "doWork-gIAlu-s", "(Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetricName", "", "LoadWebResult", "Params", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class InitializeStateLoadWeb
extends MetricTask<Params, LoadWebResult> {
    private final ISDKDispatchers dispatchers;
    private final HttpClient httpClient;
    private final InitializeStateNetworkError initializeStateNetworkError;

    public InitializeStateLoadWeb(ISDKDispatchers iSDKDispatchers, InitializeStateNetworkError initializeStateNetworkError, HttpClient httpClient) {
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        Intrinsics.checkNotNullParameter((Object)initializeStateNetworkError, (String)"initializeStateNetworkError");
        Intrinsics.checkNotNullParameter((Object)httpClient, (String)"httpClient");
        this.dispatchers = iSDKDispatchers;
        this.initializeStateNetworkError = initializeStateNetworkError;
        this.httpClient = httpClient;
    }

    public static final /* synthetic */ ISDKDispatchers access$getDispatchers$p(InitializeStateLoadWeb initializeStateLoadWeb) {
        return initializeStateLoadWeb.dispatchers;
    }

    public static final /* synthetic */ HttpClient access$getHttpClient$p(InitializeStateLoadWeb initializeStateLoadWeb) {
        return initializeStateLoadWeb.httpClient;
    }

    public static final /* synthetic */ InitializeStateNetworkError access$getInitializeStateNetworkError$p(InitializeStateLoadWeb initializeStateLoadWeb) {
        return initializeStateLoadWeb.initializeStateNetworkError;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object doWork-gIAlu-s(Params var1_1, Continuation<? super Result<LoadWebResult>> var2_2) {
        if (!(var2_2 instanceof doWork.1)) ** GOTO lbl-1000
        var3_3 = var2_2;
        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
            var3_3.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var3_3 = new ContinuationImpl(this, var2_2){
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ InitializeStateLoadWeb this$0;
                {
                    this.this$0 = initializeStateLoadWeb;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    Object object2 = this.this$0.doWork-gIAlu-s((Params)null, (Continuation<? super Result<LoadWebResult>>)((Continuation)this));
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
        var8_8 = (Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends LoadWebResult>>, Object>(var1_1, this, null){
            final /* synthetic */ Params $params;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ InitializeStateLoadWeb this$0;
            {
                this.$params = params;
                this.this$0 = initializeStateLoadWeb;
                super(2, continuation);
            }

            public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                Function2<CoroutineScope, Continuation<? super Result<? extends LoadWebResult>>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = object;
                return (Continuation)function2;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<LoadWebResult>> continuation) {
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
                block26 : {
                    block27 : {
                        block28 : {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            var3_3 = this.label;
                            if (var3_3 != 0) {
                                if (var3_3 != 1) {
                                    if (var3_3 != 2) {
                                        if (var3_3 != 3) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        var51_4 = (Params)this.L$0;
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        var23_5 = var51_4;
                                        var38_6 = var1_1;
                                        break block26;
                                    }
                                    var22_7 = (com.unity3d.services.core.network.model.HttpRequest)this.L$2;
                                    var24_8 = (InitializeStateLoadWeb)this.L$1;
                                    var23_5 = (Params)this.L$0;
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    var34_9 = ((Result)var1_1).unbox-impl();
                                    break block27;
                                }
                                var22_7 = (com.unity3d.services.core.network.model.HttpRequest)this.L$3;
                                var24_8 = (InitializeStateLoadWeb)this.L$2;
                                var23_5 = (Params)this.L$1;
                                (CoroutineScope)this.L$0;
                                ResultKt.throwOnFailure((Object)var1_1);
                                var49_11 = var1_1;
                                break block28;
                            }
                            ResultKt.throwOnFailure((Object)var1_1);
                            var4_16 = (CoroutineScope)this.L$0;
                            var5_17 = this.$params;
                            var6_18 = this.this$0;
                            var15_19 = new StringBuilder();
                            var15_19.append("Unity Ads init: loading webapp from ");
                            var15_19.append(var5_17.getConfig().getWebViewUrl());
                            com.unity3d.services.core.log.DeviceLog.info(var15_19.toString());
                            var18_20 = var5_17.getConfig().getWebViewUrl();
                            Intrinsics.checkNotNullExpressionValue((Object)var18_20, (String)"params.config.webViewUrl");
                            var19_21 = new com.unity3d.services.core.network.model.HttpRequest(var18_20, null, com.unity3d.services.core.network.model.RequestType.GET, null, null, null, null, null, null, 0, 0, 0, 0, false, null, 32762, null);
                            var42_22 = var5_17.getConfig().getMaxRetries();
                            var43_23 = var5_17.getConfig().getRetryScalingFactor();
                            var45_24 = var5_17.getConfig().getRetryDelay();
                            var47_25 = (java.lang.Exception)new com.unity3d.services.core.domain.task.InitializationException(com.unity3d.services.core.configuration.ErrorState.NetworkWebviewRequest, new java.lang.Exception(), var5_17.getConfig());
                            var48_26 = (Function2)new Function2<java.lang.Integer, Continuation<? super com.unity3d.services.core.network.model.HttpResponse>, Object>(var6_18, var19_21, null){
                                final /* synthetic */ com.unity3d.services.core.network.model.HttpRequest $request;
                                /* synthetic */ int I$0;
                                int label;
                                final /* synthetic */ InitializeStateLoadWeb this$0;
                                {
                                    this.this$0 = initializeStateLoadWeb;
                                    this.$request = httpRequest;
                                    super(2, continuation);
                                }

                                public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                                    Function2<java.lang.Integer, Continuation<? super com.unity3d.services.core.network.model.HttpResponse>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                                    function2.I$0 = ((java.lang.Number)object).intValue();
                                    return (Continuation)function2;
                                }

                                public final Object invoke(int n, Continuation<? super com.unity3d.services.core.network.model.HttpResponse> continuation) {
                                    return (this.create(n, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
                                }

                                public final Object invokeSuspend(Object object) {
                                    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int n = this.label;
                                    if (n != 0) {
                                        if (n == 1) {
                                            ResultKt.throwOnFailure((Object)object);
                                            return object;
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure((Object)object);
                                    if (this.I$0 > 0) {
                                        com.unity3d.services.core.configuration.InitializeEventsMetricSender.getInstance().onRetryWebview();
                                    }
                                    CoroutineContext coroutineContext = (CoroutineContext)InitializeStateLoadWeb.access$getDispatchers$p(this.this$0).getIo();
                                    Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super com.unity3d.services.core.network.model.HttpResponse>, Object>(this.this$0, this.$request, null){
                                        final /* synthetic */ com.unity3d.services.core.network.model.HttpRequest $request;
                                        int label;
                                        final /* synthetic */ InitializeStateLoadWeb this$0;
                                        {
                                            this.this$0 = initializeStateLoadWeb;
                                            this.$request = httpRequest;
                                            super(2, continuation);
                                        }

                                        public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.unity3d.services.core.network.model.HttpResponse> continuation) {
                                            return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object object) {
                                            Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            int n = this.label;
                                            if (n != 0) {
                                                if (n == 1) {
                                                    ResultKt.throwOnFailure((Object)object);
                                                    return object;
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.throwOnFailure((Object)object);
                                            HttpClient httpClient = InitializeStateLoadWeb.access$getHttpClient$p(this.this$0);
                                            com.unity3d.services.core.network.model.HttpRequest httpRequest = this.$request;
                                            Continuation continuation = (Continuation)this;
                                            this.label = 1;
                                            Object object3 = httpClient.execute(httpRequest, continuation);
                                            if (object3 == object2) {
                                                return object2;
                                            }
                                            return object3;
                                        }
                                    };
                                    Continuation continuation = (Continuation)this;
                                    this.label = 1;
                                    Object object3 = BuildersKt.withContext((CoroutineContext)coroutineContext, (Function2)function2, (Continuation)continuation);
                                    if (object3 == object2) {
                                        return object2;
                                    }
                                    return object3;
                                }
                            };
                            this.L$0 = var4_16;
                            this.L$1 = var5_17;
                            this.L$2 = var6_18;
                            this.L$3 = var19_21;
                            this.label = 1;
                            return this.label;
                        }
                        try {
                            var26_28 = Result.constructor-impl((Object)((com.unity3d.services.core.network.model.HttpResponse)var49_11));
                            ** GOTO lbl63
                        }
                        catch (java.lang.Throwable var20_12) {
                        }
                        finally {
                            var21_27 = var19_21;
                        }
                        var26_28 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var20_15));
lbl63: // 2 sources:
                        var27_29 = Result.isFailure-impl((Object)var26_28);
                        ** if (!var27_29) goto lbl76
lbl-1000: // 1 sources:
                        {
                            var32_30 = InitializeStateLoadWeb.access$getInitializeStateNetworkError$p(var24_8);
                            var33_31 = (BaseParams)new com.unity3d.services.core.domain.task.InitializeStateNetworkError$Params(var23_5.getConfig());
                            this.L$0 = var23_5;
                            this.L$1 = var24_8;
                            this.L$2 = var22_7;
                            this.L$3 = null;
                            this.label = 2;
                            var34_9 = var32_30.invoke-gIAlu-s(var33_31, (Continuation)this);
                            if (var34_9 != var2_2) break block27;
                            return var2_2;
                        }
lbl76: // 1 sources:
                        ** GOTO lbl99
                    }
                    try {
                        var35_32 = Result.constructor-impl((Object)Result.box-impl((Object)var34_9));
                        ** GOTO lbl84
                    }
                    catch (java.lang.Throwable var39_10) {}
                    var35_32 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var39_10));
lbl84: // 2 sources:
                    if (Result.isSuccess-impl((Object)var35_32) == false) throw new com.unity3d.services.core.domain.task.InitializationException(com.unity3d.services.core.configuration.ErrorState.NetworkWebviewRequest, new java.lang.Exception("No connected events within the timeout!"), var23_5.getConfig());
                    var36_33 = (CoroutineContext)InitializeStateLoadWeb.access$getDispatchers$p(var24_8).getIo();
                    var37_34 = (Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(var24_8, var22_7, null){
                        final /* synthetic */ com.unity3d.services.core.network.model.HttpRequest $request;
                        int label;
                        final /* synthetic */ InitializeStateLoadWeb this$0;
                        {
                            this.this$0 = initializeStateLoadWeb;
                            this.$request = httpRequest;
                            super(2, continuation);
                        }

                        public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                            return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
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
                                return ((com.unity3d.services.core.network.model.HttpResponse)object).getBody().toString();
                            } else {
                                ResultKt.throwOnFailure((Object)object);
                                HttpClient httpClient = InitializeStateLoadWeb.access$getHttpClient$p(this.this$0);
                                com.unity3d.services.core.network.model.HttpRequest httpRequest = this.$request;
                                Continuation continuation = (Continuation)this;
                                this.label = 1;
                                object = httpClient.execute(httpRequest, continuation);
                                if (object != object2) return ((com.unity3d.services.core.network.model.HttpResponse)object).getBody().toString();
                                return object2;
                            }
                        }
                    };
                    this.L$0 = var23_5;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    var38_6 = BuildersKt.withContext((CoroutineContext)var36_33, (Function2)var37_34, (Continuation)this);
                    if (var38_6 != var2_2) break block26;
                    return var2_2;
                }
                try {
                    block30 : {
                        var28_35 = (String)var38_6;
                        break block30;
lbl99: // 1 sources:
                        ResultKt.throwOnFailure((Object)var26_28);
                        var28_35 = ((com.unity3d.services.core.network.model.HttpResponse)var26_28).getBody().toString();
                    }
                    var29_36 = var23_5.getConfig().getWebViewHash();
                    if (var29_36 != null) {
                        if (Intrinsics.areEqual((Object)com.unity3d.services.core.misc.Utilities.Sha256((String)var28_35), (Object)var29_36) == false) throw new com.unity3d.services.core.domain.task.InitializationException(com.unity3d.services.core.configuration.ErrorState.InvalidHash, new java.lang.Exception("Invalid webViewHash"), var23_5.getConfig());
                    }
                    if (var29_36 != null) {
                        com.unity3d.services.core.misc.Utilities.writeFile((java.io.File)new java.io.File(com.unity3d.services.core.properties.SdkProperties.getLocalWebViewFile()), (String)var28_35);
                    }
                    var10_37 = Result.constructor-impl((Object)new LoadWebResult(var23_5.getConfig(), var28_35));
                }
                catch (java.lang.Throwable var8_38) {
                    var10_37 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var8_38));
                }
                if (Result.isSuccess-impl((Object)var10_37)) {
                    var10_37 = Result.constructor-impl((Object)var10_37);
                    return Result.box-impl((Object)var10_37);
                }
                var11_39 = Result.exceptionOrNull-impl((Object)var10_37);
                if (var11_39 == null) return Result.box-impl((Object)var10_37);
                var10_37 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var11_39));
                return Result.box-impl((Object)var10_37);
                catch (java.util.concurrent.CancellationException var7_40) {
                    throw var7_40;
                }
            }
        };
        var3_3.label = 1;
        var4_4 = BuildersKt.withContext((CoroutineContext)var7_7, (Function2)var8_8, (Continuation)var3_3);
        if (var4_4 != var5_5) return ((Result)var4_4).unbox-impl();
        return var5_5;
    }

    public String getMetricName() {
        return this.getMetricNameForInitializeTask("download_web_view");
    }

    @Metadata(d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb$LoadWebResult;", "", "config", "Lcom/unity3d/services/core/configuration/Configuration;", "webViewDataString", "", "(Lcom/unity3d/services/core/configuration/Configuration;Ljava/lang/String;)V", "getConfig", "()Lcom/unity3d/services/core/configuration/Configuration;", "getWebViewDataString", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class LoadWebResult {
        private final Configuration config;
        private final String webViewDataString;

        public LoadWebResult(Configuration configuration, String string) {
            Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
            Intrinsics.checkNotNullParameter((Object)string, (String)"webViewDataString");
            this.config = configuration;
            this.webViewDataString = string;
        }

        public static /* synthetic */ LoadWebResult copy$default(LoadWebResult loadWebResult, Configuration configuration, String string, int n, Object object) {
            if ((n & 1) != 0) {
                configuration = loadWebResult.config;
            }
            if ((n & 2) != 0) {
                string = loadWebResult.webViewDataString;
            }
            return loadWebResult.copy(configuration, string);
        }

        public final Configuration component1() {
            return this.config;
        }

        public final String component2() {
            return this.webViewDataString;
        }

        public final LoadWebResult copy(Configuration configuration, String string) {
            Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
            Intrinsics.checkNotNullParameter((Object)string, (String)"webViewDataString");
            return new LoadWebResult(configuration, string);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof LoadWebResult)) {
                return false;
            }
            LoadWebResult loadWebResult = (LoadWebResult)object;
            if (!Intrinsics.areEqual((Object)this.config, (Object)loadWebResult.config)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.webViewDataString, (Object)loadWebResult.webViewDataString);
        }

        public final Configuration getConfig() {
            return this.config;
        }

        public final String getWebViewDataString() {
            return this.webViewDataString;
        }

        public int hashCode() {
            return 31 * this.config.hashCode() + this.webViewDataString.hashCode();
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("LoadWebResult(config=");
            stringBuilder.append((Object)this.config);
            stringBuilder.append(", webViewDataString=");
            stringBuilder.append(this.webViewDataString);
            stringBuilder.append(')');
            return stringBuilder.toString();
        }
    }

    @Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb$Params;", "Lcom/unity3d/services/core/domain/task/BaseParams;", "config", "Lcom/unity3d/services/core/configuration/Configuration;", "(Lcom/unity3d/services/core/configuration/Configuration;)V", "getConfig", "()Lcom/unity3d/services/core/configuration/Configuration;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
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

