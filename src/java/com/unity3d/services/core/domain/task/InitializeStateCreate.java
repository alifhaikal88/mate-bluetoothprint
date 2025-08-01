/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.domain.task.InitializeStateCreate$doWork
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
import com.unity3d.services.core.domain.task.InitializeStateCreate;
import com.unity3d.services.core.domain.task.MetricTask;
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
@Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\t\u001a\u00020\u0002H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u000f"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateCreate;", "Lcom/unity3d/services/core/domain/task/MetricTask;", "Lcom/unity3d/services/core/domain/task/InitializeStateCreate$Params;", "Lcom/unity3d/services/core/configuration/Configuration;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;)V", "doWork", "Lkotlin/Result;", "params", "doWork-gIAlu-s", "(Lcom/unity3d/services/core/domain/task/InitializeStateCreate$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetricName", "", "Params", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class InitializeStateCreate
extends MetricTask<Params, Configuration> {
    private final ISDKDispatchers dispatchers;

    public InitializeStateCreate(ISDKDispatchers iSDKDispatchers) {
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        this.dispatchers = iSDKDispatchers;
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
                final /* synthetic */ InitializeStateCreate this$0;
                {
                    this.this$0 = initializeStateCreate;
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
        var8_8 = (Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends Configuration>>, Object>(var1_1, null){
            final /* synthetic */ Params $params;
            int label;
            {
                this.$params = params;
                super(2, continuation);
            }

            public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Configuration>> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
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
                block8 : {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    ResultKt.throwOnFailure((Object)object);
                    Params params = this.$params;
                    try {
                        Configuration configuration;
                        com.unity3d.services.core.configuration.ErrorState errorState;
                        block7 : {
                            com.unity3d.services.core.log.DeviceLog.debug("Unity Ads init: creating webapp");
                            configuration = params.getConfig();
                            configuration.setWebViewData(params.getWebViewData());
                            try {
                                errorState = com.unity3d.services.core.webview.WebViewApp.create(configuration, false);
                                if (errorState != null) break block7;
                            }
                            catch (java.lang.IllegalThreadStateException illegalThreadStateException) {
                                com.unity3d.services.core.log.DeviceLog.exception("Illegal Thread", (java.lang.Exception)((Object)illegalThreadStateException));
                                throw new com.unity3d.services.core.domain.task.InitializationException(com.unity3d.services.core.configuration.ErrorState.CreateWebApp, (java.lang.Exception)((Object)illegalThreadStateException), configuration);
                            }
                            object2 = Result.constructor-impl((Object)configuration);
                            break block8;
                        }
                        String string2 = "Unity Ads WebApp creation failed";
                        if (com.unity3d.services.core.webview.WebViewApp.getCurrentApp().getWebAppFailureMessage() != null) {
                            string2 = com.unity3d.services.core.webview.WebViewApp.getCurrentApp().getWebAppFailureMessage();
                        }
                        com.unity3d.services.core.log.DeviceLog.error(string2);
                        throw new com.unity3d.services.core.domain.task.InitializationException(errorState, new java.lang.Exception(string2), configuration);
                    }
                    catch (java.lang.Throwable throwable) {
                        object2 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)throwable));
                    }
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
        return this.getMetricNameForInitializeTask("create_web_view");
    }

    @Metadata(d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateCreate$Params;", "Lcom/unity3d/services/core/domain/task/BaseParams;", "config", "Lcom/unity3d/services/core/configuration/Configuration;", "webViewData", "", "(Lcom/unity3d/services/core/configuration/Configuration;Ljava/lang/String;)V", "getConfig", "()Lcom/unity3d/services/core/configuration/Configuration;", "getWebViewData", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Params
    implements BaseParams {
        private final Configuration config;
        private final String webViewData;

        public Params(Configuration configuration, String string2) {
            Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"webViewData");
            this.config = configuration;
            this.webViewData = string2;
        }

        public static /* synthetic */ Params copy$default(Params params, Configuration configuration, String string2, int n2, Object object) {
            if ((n2 & 1) != 0) {
                configuration = params.config;
            }
            if ((n2 & 2) != 0) {
                string2 = params.webViewData;
            }
            return params.copy(configuration, string2);
        }

        public final Configuration component1() {
            return this.config;
        }

        public final String component2() {
            return this.webViewData;
        }

        public final Params copy(Configuration configuration, String string2) {
            Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"webViewData");
            return new Params(configuration, string2);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof Params)) {
                return false;
            }
            Params params = (Params)object;
            if (!Intrinsics.areEqual((Object)this.config, (Object)params.config)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.webViewData, (Object)params.webViewData);
        }

        public final Configuration getConfig() {
            return this.config;
        }

        public final String getWebViewData() {
            return this.webViewData;
        }

        public int hashCode() {
            return 31 * this.config.hashCode() + this.webViewData.hashCode();
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Params(config=");
            stringBuilder.append((Object)this.config);
            stringBuilder.append(", webViewData=");
            stringBuilder.append(this.webViewData);
            stringBuilder.append(')');
            return stringBuilder.toString();
        }
    }

}

