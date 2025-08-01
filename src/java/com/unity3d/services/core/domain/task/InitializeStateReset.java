/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  com.unity3d.services.core.domain.task.InitializeStateReset$doWork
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

import android.app.Application;
import com.unity3d.services.core.api.Lifecycle;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.task.BaseParams;
import com.unity3d.services.core.domain.task.InitializeStateReset;
import com.unity3d.services.core.domain.task.MetricTask;
import com.unity3d.services.core.properties.ClientProperties;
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
 * Exception performing whole class analysis ignored.
 */
@Metadata(d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\t\u001a\u00020\u0002H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u0011"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateReset;", "Lcom/unity3d/services/core/domain/task/MetricTask;", "Lcom/unity3d/services/core/domain/task/InitializeStateReset$Params;", "Lcom/unity3d/services/core/configuration/Configuration;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;)V", "doWork", "Lkotlin/Result;", "params", "doWork-gIAlu-s", "(Lcom/unity3d/services/core/domain/task/InitializeStateReset$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetricName", "", "unregisterLifecycleCallbacks", "", "Params", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public class InitializeStateReset
extends MetricTask<Params, Configuration> {
    private final ISDKDispatchers dispatchers;

    public InitializeStateReset(ISDKDispatchers iSDKDispatchers) {
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        this.dispatchers = iSDKDispatchers;
    }

    public static final /* synthetic */ ISDKDispatchers access$getDispatchers$p(InitializeStateReset initializeStateReset) {
        return initializeStateReset.dispatchers;
    }

    public static final /* synthetic */ void access$unregisterLifecycleCallbacks(InitializeStateReset initializeStateReset) {
        initializeStateReset.unregisterLifecycleCallbacks();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    static /* synthetic */ Object doWork-gIAlu-s$suspendImpl(InitializeStateReset var0, Params var1_1, Continuation<? super Result<? extends Configuration>> var2_2) {
        if (!(var2_2 instanceof doWork.1)) ** GOTO lbl-1000
        var3_3 = var2_2;
        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
            var3_3.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var3_3 = new ContinuationImpl(var0, var2_2){
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ InitializeStateReset this$0;
                {
                    this.this$0 = initializeStateReset;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    Object object2 = InitializeStateReset.doWork-gIAlu-s$suspendImpl(this.this$0, null, (Continuation<? super Result<? extends Configuration>>)((Continuation)this));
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
        var7_7 = (CoroutineContext)var0.dispatchers.getDefault();
        var8_8 = (Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends Configuration>>, Object>(var1_1, var0, null){
            final /* synthetic */ Params $params;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ InitializeStateReset this$0;
            {
                this.$params = params;
                this.this$0 = initializeStateReset;
                super(2, continuation);
            }

            public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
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
                block14 : {
                    var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    var3_3 = this.label;
                    if (var3_3 != 0) {
                        if (var3_3 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        var20_4 = (InitializeStateReset)this.L$1;
                        var4_5 = (Params)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
                        break block14;
                    }
                    ResultKt.throwOnFailure((Object)var1_1);
                    var4_5 = this.$params;
                    var5_6 = this.this$0;
                    com.unity3d.services.core.log.DeviceLog.debug("Unity Ads init: starting init");
                    var14_7 = com.unity3d.services.core.webview.WebViewApp.getCurrentApp();
                    if (var14_7 != null) {
                        var14_7.resetWebViewAppInitialization();
                    }
                    if ((var15_8 = var14_7 != null ? var14_7.getWebView() : null) == null) ** GOTO lbl33
                    var16_9 = var4_5.getConfig().getWebViewAppCreateTimeout();
                    var18_10 = (Function2)new Function2<CoroutineScope, Continuation<? super kotlin.Unit>, Object>(var5_6, var14_7, null){
                        final /* synthetic */ com.unity3d.services.core.webview.WebViewApp $currentApp;
                        int label;
                        final /* synthetic */ InitializeStateReset this$0;
                        {
                            this.this$0 = initializeStateReset;
                            this.$currentApp = webViewApp;
                            super(2, continuation);
                        }

                        public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super kotlin.Unit> continuation) {
                            return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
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
                                ResultKt.throwOnFailure((Object)object);
                                return kotlin.Unit.INSTANCE;
                            } else {
                                ResultKt.throwOnFailure((Object)object);
                                CoroutineContext coroutineContext = (CoroutineContext)InitializeStateReset.access$getDispatchers$p(this.this$0).getMain();
                                Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super kotlin.Unit>, Object>(this.$currentApp, null){
                                    final /* synthetic */ com.unity3d.services.core.webview.WebViewApp $currentApp;
                                    int label;
                                    {
                                        this.$currentApp = webViewApp;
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
                                            com.unity3d.services.core.webview.WebView webView = this.$currentApp.getWebView();
                                            if (webView != null) {
                                                webView.destroy();
                                            }
                                            this.$currentApp.setWebView(null);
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
                    this.L$0 = var4_5;
                    this.L$1 = var5_6;
                    this.label = 1;
                    var19_11 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull((long)var16_9, (Function2)var18_10, (Continuation)this);
                    if (var19_11 == var2_2) {
                        return var2_2;
                    }
                    var20_4 = var5_6;
                    var1_1 = var19_11;
                }
                try {
                    if ((kotlin.Unit)var1_1 == null) throw new java.lang.Exception("Reset failed on opening ConditionVariable");
                    var5_6 = var20_4;
lbl33: // 2 sources:
                    InitializeStateReset.access$unregisterLifecycleCallbacks(var5_6);
                    com.unity3d.services.core.properties.SdkProperties.setCacheDirectory(null);
                    if (com.unity3d.services.core.properties.SdkProperties.getCacheDirectory() == null) throw new java.lang.Exception("Cache directory is NULL");
                    var21_12 = 0;
                    com.unity3d.services.core.properties.SdkProperties.setInitialized((boolean)false);
                    var22_13 = var4_5.getConfig().getModuleConfigurationList();
                    if (var22_13 == null) {
                        var22_13 = new java.lang.Class[]{};
                    }
                    var23_14 = var22_13.length;
                }
                catch (java.lang.Throwable var7_18) {
                    var9_17 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var7_18));
                    ** GOTO lbl56
                }
                catch (java.util.concurrent.CancellationException var6_20) {
                    throw var6_20;
                }
                do {
                    if (var21_12 < var23_14) {
                        var24_15 = var22_13[var21_12];
                        var25_16 = var4_5.getConfig().getModuleConfiguration(var24_15);
                        if (var25_16 != null) {
                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean((boolean)var25_16.resetState(var4_5.getConfig()));
                        }
                    } else {
                        var9_17 = Result.constructor-impl((Object)var4_5.getConfig());
lbl56: // 2 sources:
                        if (Result.isSuccess-impl((Object)var9_17)) {
                            var9_17 = Result.constructor-impl((Object)var9_17);
                            return Result.box-impl((Object)var9_17);
                        }
                        var10_19 = Result.exceptionOrNull-impl((Object)var9_17);
                        if (var10_19 == null) return Result.box-impl((Object)var9_17);
                        var9_17 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)var10_19));
                        return Result.box-impl((Object)var9_17);
                    }
                    ++var21_12;
                } while (true);
            }
        };
        var3_3.label = 1;
        var4_4 = BuildersKt.withContext((CoroutineContext)var7_7, (Function2)var8_8, (Continuation)var3_3);
        if (var4_4 != var5_5) return ((Result)var4_4).unbox-impl();
        return var5_5;
    }

    private final void unregisterLifecycleCallbacks() {
        if (Lifecycle.getLifecycleListener() != null) {
            Application application = ClientProperties.getApplication();
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)Lifecycle.getLifecycleListener());
            }
            Lifecycle.setLifecycleListener(null);
        }
    }

    public Object doWork-gIAlu-s(Params params, Continuation<? super Result<? extends Configuration>> continuation) {
        return InitializeStateReset.doWork-gIAlu-s$suspendImpl(this, params, continuation);
    }

    @Override
    public String getMetricName() {
        return this.getMetricNameForInitializeTask("reset");
    }

    @Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateReset$Params;", "Lcom/unity3d/services/core/domain/task/BaseParams;", "config", "Lcom/unity3d/services/core/configuration/Configuration;", "(Lcom/unity3d/services/core/configuration/Configuration;)V", "getConfig", "()Lcom/unity3d/services/core/configuration/Configuration;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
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

