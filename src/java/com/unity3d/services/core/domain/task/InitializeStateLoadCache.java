/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.domain.task.BaseParams
 *  com.unity3d.services.core.domain.task.InitializeStateLoadCache$doWork
 *  com.unity3d.services.core.domain.task.MetricTask
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.properties.SdkProperties
 *  java.io.File
 *  java.lang.Exception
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
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 */
package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.task.BaseParams;
import com.unity3d.services.core.domain.task.InitializeStateLoadCache;
import com.unity3d.services.core.domain.task.MetricTask;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.properties.SdkProperties;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u0011B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\t\u001a\u00020\u0002H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u0012"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateLoadCache;", "Lcom/unity3d/services/core/domain/task/MetricTask;", "Lcom/unity3d/services/core/domain/task/InitializeStateLoadCache$Params;", "Lcom/unity3d/services/core/domain/task/InitializeStateLoadCache$LoadCacheResult;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;)V", "doWork", "Lkotlin/Result;", "params", "doWork-gIAlu-s", "(Lcom/unity3d/services/core/domain/task/InitializeStateLoadCache$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetricName", "", "getWebViewData", "", "LoadCacheResult", "Params", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class InitializeStateLoadCache
extends MetricTask<Params, LoadCacheResult> {
    private final ISDKDispatchers dispatchers;

    public InitializeStateLoadCache(ISDKDispatchers iSDKDispatchers) {
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        this.dispatchers = iSDKDispatchers;
    }

    public static final /* synthetic */ byte[] access$getWebViewData(InitializeStateLoadCache initializeStateLoadCache) {
        return initializeStateLoadCache.getWebViewData();
    }

    private final byte[] getWebViewData() {
        try {
            byte[] arrby = Utilities.readFileBytes((File)new File(SdkProperties.getLocalWebViewFile()));
            return arrby;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unity Ads init: webapp not found in local cache: ");
            stringBuilder.append(exception.getMessage());
            DeviceLog.debug(stringBuilder.toString());
            return null;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object doWork-gIAlu-s(Params var1_1, Continuation<? super Result<LoadCacheResult>> var2_2) {
        if (!(var2_2 instanceof doWork.1)) ** GOTO lbl-1000
        var3_3 = var2_2;
        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
            var3_3.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var3_3 = new ContinuationImpl(this, var2_2){
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ InitializeStateLoadCache this$0;
                {
                    this.this$0 = initializeStateLoadCache;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    Object object2 = this.this$0.doWork-gIAlu-s((Params)null, (Continuation<? super Result<LoadCacheResult>>)((Continuation)this));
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
        var8_8 = (Function2)new Function2<CoroutineScope, Continuation<? super Result<? extends LoadCacheResult>>, Object>(this, var1_1, null){
            final /* synthetic */ Params $params;
            int label;
            final /* synthetic */ InitializeStateLoadCache this$0;
            {
                this.this$0 = initializeStateLoadCache;
                this.$params = params;
                super(2, continuation);
            }

            public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<LoadCacheResult>> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final Object invokeSuspend(Object object) {
                Object object2;
                block10 : {
                    LoadCacheResult loadCacheResult;
                    block7 : {
                        String string;
                        boolean bl;
                        boolean bl2;
                        block11 : {
                            block9 : {
                                block8 : {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    if (this.label != 0) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    ResultKt.throwOnFailure((Object)object);
                                    InitializeStateLoadCache initializeStateLoadCache = this.this$0;
                                    Params params = this.$params;
                                    try {
                                        DeviceLog.debug("Unity Ads init: check if webapp can be loaded from local cache");
                                        byte[] arrby = InitializeStateLoadCache.access$getWebViewData(initializeStateLoadCache);
                                        bl = true;
                                        if (arrby == null) {
                                            loadCacheResult = new LoadCacheResult(bl, null, 2, null);
                                            break block7;
                                        }
                                        String string2 = Utilities.Sha256((byte[])arrby);
                                        java.nio.charset.Charset charset = java.nio.charset.Charset.forName((String)"UTF-8");
                                        Intrinsics.checkNotNullExpressionValue((Object)charset, (String)"forName(\"UTF-8\")");
                                        string = new String(arrby, charset);
                                        if (string2 != null && Intrinsics.areEqual((Object)string2, (Object)params.getConfig().getWebViewHash())) break block8;
                                        break block9;
                                    }
                                    catch (java.lang.Throwable throwable) {
                                        object2 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)throwable));
                                        break block10;
                                    }
                                    catch (java.util.concurrent.CancellationException cancellationException) {
                                        throw cancellationException;
                                    }
                                }
                                bl2 = false;
                                break block11;
                            }
                            bl2 = true;
                        }
                        if (!bl2) {
                            DeviceLog.info("Unity Ads init: webapp loaded from local cache");
                        }
                        if (!bl2) {
                            bl = false;
                        }
                        loadCacheResult = new LoadCacheResult(bl, string);
                    }
                    object2 = Result.constructor-impl((Object)loadCacheResult);
                }
                if (Result.isSuccess-impl((Object)object2)) {
                    object2 = Result.constructor-impl((Object)object2);
                    return Result.box-impl((Object)object2);
                }
                java.lang.Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
                if (throwable == null) return Result.box-impl((Object)object2);
                object2 = Result.constructor-impl((Object)ResultKt.createFailure((java.lang.Throwable)throwable));
                return Result.box-impl((Object)object2);
            }
        };
        var3_3.label = 1;
        var4_4 = BuildersKt.withContext((CoroutineContext)var7_7, (Function2)var8_8, (Continuation)var3_3);
        if (var4_4 != var5_5) return ((Result)var4_4).unbox-impl();
        return var5_5;
    }

    public String getMetricName() {
        return this.getMetricNameForInitializeTask("read_local_webview");
    }

    @Metadata(d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateLoadCache$LoadCacheResult;", "", "hasHashMismatch", "", "webViewData", "", "(ZLjava/lang/String;)V", "getHasHashMismatch", "()Z", "getWebViewData", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class LoadCacheResult {
        private final boolean hasHashMismatch;
        private final String webViewData;

        public LoadCacheResult(boolean bl, String string) {
            this.hasHashMismatch = bl;
            this.webViewData = string;
        }

        public /* synthetic */ LoadCacheResult(boolean bl, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 2) != 0) {
                string = null;
            }
            this(bl, string);
        }

        public static /* synthetic */ LoadCacheResult copy$default(LoadCacheResult loadCacheResult, boolean bl, String string, int n, Object object) {
            if ((n & 1) != 0) {
                bl = loadCacheResult.hasHashMismatch;
            }
            if ((n & 2) != 0) {
                string = loadCacheResult.webViewData;
            }
            return loadCacheResult.copy(bl, string);
        }

        public final boolean component1() {
            return this.hasHashMismatch;
        }

        public final String component2() {
            return this.webViewData;
        }

        public final LoadCacheResult copy(boolean bl, String string) {
            return new LoadCacheResult(bl, string);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof LoadCacheResult)) {
                return false;
            }
            LoadCacheResult loadCacheResult = (LoadCacheResult)object;
            if (this.hasHashMismatch != loadCacheResult.hasHashMismatch) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.webViewData, (Object)loadCacheResult.webViewData);
        }

        public final boolean getHasHashMismatch() {
            return this.hasHashMismatch;
        }

        public final String getWebViewData() {
            return this.webViewData;
        }

        public int hashCode() {
            int n = this.hasHashMismatch ? 1 : 0;
            if (n != 0) {
                n = 1;
            }
            int n2 = n * 31;
            String string = this.webViewData;
            int n3 = string == null ? 0 : string.hashCode();
            return n2 + n3;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("LoadCacheResult(hasHashMismatch=");
            stringBuilder.append(this.hasHashMismatch);
            stringBuilder.append(", webViewData=");
            stringBuilder.append(this.webViewData);
            stringBuilder.append(')');
            return stringBuilder.toString();
        }
    }

    @Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2={"Lcom/unity3d/services/core/domain/task/InitializeStateLoadCache$Params;", "Lcom/unity3d/services/core/domain/task/BaseParams;", "config", "Lcom/unity3d/services/core/configuration/Configuration;", "(Lcom/unity3d/services/core/configuration/Configuration;)V", "getConfig", "()Lcom/unity3d/services/core/configuration/Configuration;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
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

