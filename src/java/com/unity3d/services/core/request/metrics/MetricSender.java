/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.di.IServiceComponent
 *  com.unity3d.services.core.di.IServicesRegistry
 *  com.unity3d.services.core.request.metrics.MetricSender$sendMetrics
 *  com.unity3d.services.core.request.metrics.MetricSender$sendMetrics$
 *  com.unity3d.services.core.request.metrics.MetricSender$sendMetrics$$inlined
 *  com.unity3d.services.core.request.metrics.MetricSender$sendMetrics$$inlined$CoroutineExceptionHandler
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.math.MathKt
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineExceptionHandler
 *  kotlinx.coroutines.CoroutineExceptionHandler$Key
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 */
package com.unity3d.services.core.request.metrics;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.di.IServicesRegistry;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.properties.InitializationStatusReader;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.MetricCommonTags;
import com.unity3d.services.core.request.metrics.MetricSender;
import com.unity3d.services.core.request.metrics.MetricSender$sendMetrics$;
import com.unity3d.services.core.request.metrics.MetricSenderBase;
import dalvik.annotation.SourceDebugExtension;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@SourceDebugExtension(value="SMAP\nMetricSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricSender.kt\ncom/unity3d/services/core/request/metrics/MetricSender\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,79:1\n49#2,4:80\n*S KotlinDebug\n*F\n+ 1 MetricSender.kt\ncom/unity3d/services/core/request/metrics/MetricSender\n*L\n53#1:80,4\n*E\n")
@Metadata(d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J.\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0016\u0010 \u001a\u00020\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\"H\u0016J\u0006\u0010#\u001a\u00020\u0018R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0016*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lcom/unity3d/services/core/request/metrics/MetricSender;", "Lcom/unity3d/services/core/request/metrics/MetricSenderBase;", "Lcom/unity3d/services/core/di/IServiceComponent;", "configuration", "Lcom/unity3d/services/core/configuration/Configuration;", "initializationStatusReader", "Lcom/unity3d/services/core/properties/InitializationStatusReader;", "(Lcom/unity3d/services/core/configuration/Configuration;Lcom/unity3d/services/core/properties/InitializationStatusReader;)V", "commonTags", "Lcom/unity3d/services/core/request/metrics/MetricCommonTags;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "httpClient", "Lcom/unity3d/services/core/network/core/HttpClient;", "metricEndPoint", "", "getMetricEndPoint", "()Ljava/lang/String;", "metricSampleRate", "scope", "Lkotlinx/coroutines/CoroutineScope;", "sessionToken", "kotlin.jvm.PlatformType", "sendEvent", "", "event", "value", "tags", "", "sendMetric", "metric", "Lcom/unity3d/services/core/request/metrics/Metric;", "sendMetrics", "metrics", "", "shutdown", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public class MetricSender
extends MetricSenderBase
implements IServiceComponent {
    private final MetricCommonTags commonTags;
    private final ISDKDispatchers dispatchers;
    private final HttpClient httpClient;
    private final String metricEndPoint;
    private final String metricSampleRate;
    private final CoroutineScope scope;
    private final String sessionToken;

    public MetricSender(Configuration configuration, InitializationStatusReader initializationStatusReader) {
        ISDKDispatchers iSDKDispatchers;
        Intrinsics.checkNotNullParameter((Object)configuration, (String)"configuration");
        Intrinsics.checkNotNullParameter((Object)initializationStatusReader, (String)"initializationStatusReader");
        super(initializationStatusReader);
        MetricCommonTags metricCommonTags = new MetricCommonTags();
        metricCommonTags.updateWithConfig(configuration);
        this.commonTags = metricCommonTags;
        this.metricSampleRate = String.valueOf((int)MathKt.roundToInt((double)configuration.getMetricSampleRate()));
        this.sessionToken = configuration.getSessionToken();
        this.dispatchers = iSDKDispatchers = (ISDKDispatchers)ServiceProvider.INSTANCE.getRegistry().getService("", Reflection.getOrCreateKotlinClass(ISDKDispatchers.class));
        this.httpClient = (HttpClient)ServiceProvider.INSTANCE.getRegistry().getService("", Reflection.getOrCreateKotlinClass(HttpClient.class));
        this.scope = CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)iSDKDispatchers.getIo()));
        this.metricEndPoint = configuration.getMetricsUrl();
    }

    public static final /* synthetic */ MetricCommonTags access$getCommonTags$p(MetricSender metricSender) {
        return metricSender.commonTags;
    }

    public static final /* synthetic */ HttpClient access$getHttpClient$p(MetricSender metricSender) {
        return metricSender.httpClient;
    }

    public static final /* synthetic */ String access$getMetricSampleRate$p(MetricSender metricSender) {
        return metricSender.metricSampleRate;
    }

    public static final /* synthetic */ String access$getSessionToken$p(MetricSender metricSender) {
        return metricSender.sessionToken;
    }

    @Override
    public String getMetricEndPoint() {
        return this.metricEndPoint;
    }

    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    @Override
    public void sendEvent(String string2, String string3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"event");
        Intrinsics.checkNotNullParameter(map, (String)"tags");
        boolean bl = ((CharSequence)string2).length() == 0;
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Metric event not sent due to being null or empty: ");
            stringBuilder.append(string2);
            DeviceLog.debug(stringBuilder.toString());
            return;
        }
        this.sendMetrics((List<Metric>)CollectionsKt.listOf((Object)new Metric(string2, string3, map)));
    }

    @Override
    public void sendMetric(Metric metric) {
        Intrinsics.checkNotNullParameter((Object)metric, (String)"metric");
        this.sendMetrics((List<Metric>)CollectionsKt.listOf((Object)metric));
    }

    @Override
    public void sendMetrics(List<Metric> list) {
        Intrinsics.checkNotNullParameter(list, (String)"metrics");
        if (list.isEmpty()) {
            DeviceLog.debug("Metrics event not send due to being empty");
            return;
        }
        CharSequence charSequence = this.getMetricEndPoint();
        boolean bl = charSequence == null || StringsKt.isBlank((CharSequence)charSequence);
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Metrics: ");
            stringBuilder.append(list);
            stringBuilder.append(" was not sent to null or empty endpoint: ");
            stringBuilder.append(this.getMetricEndPoint());
            DeviceLog.debug(stringBuilder.toString());
            return;
        }
        CoroutineExceptionHandler coroutineExceptionHandler = new CoroutineExceptionHandler(CoroutineExceptionHandler.Key, list){
            final /* synthetic */ List $metrics$inlined;
            {
                this.$metrics$inlined = list;
                super((kotlin.coroutines.CoroutineContext$Key)key);
            }

            public void handleException(CoroutineContext coroutineContext, java.lang.Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Metric ");
                stringBuilder.append((Object)this.$metrics$inlined);
                stringBuilder.append(" failed to send with error: ");
                stringBuilder.append((Object)throwable);
                DeviceLog.debug(stringBuilder.toString());
            }
        };
        BuildersKt.launch$default((CoroutineScope)this.scope, (CoroutineContext)((CoroutineContext)coroutineExceptionHandler), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, list, null){
            final /* synthetic */ List<Metric> $metrics;
            int label;
            final /* synthetic */ MetricSender this$0;
            {
                this.this$0 = metricSender;
                this.$metrics = list;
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
                Object object2;
                Object object3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n2 = this.label;
                int n3 = 1;
                if (n2 != 0) {
                    if (n2 != n3) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    object2 = object;
                } else {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    String string2 = new org.json.JSONObject(new com.unity3d.services.core.request.metrics.MetricsContainer(MetricSender.access$getMetricSampleRate$p(this.this$0), MetricSender.access$getCommonTags$p(this.this$0), this.$metrics, MetricSender.access$getSessionToken$p(this.this$0)).toMap()).toString();
                    Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"JSONObject(container.toMap()).toString()");
                    String string3 = this.this$0.getMetricEndPoint();
                    if (string3 == null) {
                        string3 = "";
                    }
                    com.unity3d.services.core.network.model.HttpRequest httpRequest = new com.unity3d.services.core.network.model.HttpRequest(string3, null, com.unity3d.services.core.network.model.RequestType.POST, (Object)string2, null, null, null, null, null, 0, 0, 0, 0, false, null, 32754, null);
                    HttpClient httpClient = MetricSender.access$getHttpClient$p(this.this$0);
                    Continuation continuation = (Continuation)this;
                    this.label = n3;
                    object2 = httpClient.execute(httpRequest, (Continuation<? super com.unity3d.services.core.network.model.HttpResponse>)continuation);
                    if (object2 == object3) {
                        return object3;
                    }
                }
                com.unity3d.services.core.network.model.HttpResponse httpResponse = (com.unity3d.services.core.network.model.HttpResponse)object2;
                if (httpResponse.getStatusCode() / 100 != 2) {
                    n3 = 0;
                }
                if (n3 != 0) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Metric ");
                    stringBuilder.append(this.$metrics);
                    stringBuilder.append(" sent to ");
                    stringBuilder.append(this.this$0.getMetricEndPoint());
                    DeviceLog.debug(stringBuilder.toString());
                    return Unit.INSTANCE;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Metric ");
                    stringBuilder.append(this.$metrics);
                    stringBuilder.append(" failed to send with response code: ");
                    stringBuilder.append(httpResponse.getStatusCode());
                    DeviceLog.debug(stringBuilder.toString());
                }
                return Unit.INSTANCE;
            }
        }), (int)2, null);
    }

    public final void shutdown() {
        this.commonTags.shutdown();
    }
}

