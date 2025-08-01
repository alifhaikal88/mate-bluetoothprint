/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.network.core.CronetClient$execute
 *  com.unity3d.services.core.network.core.CronetClient$execute$2
 *  com.unity3d.services.core.network.core.CronetClient$execute$2$cronetRequest
 *  com.unity3d.services.core.network.core.CronetClient$executeBlocking
 *  com.unity3d.services.core.network.model.HttpRequest
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.CharSequence
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.charset.Charset
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.Executor
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.DebugProbesKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CancellableContinuation
 *  kotlinx.coroutines.CancellableContinuationImpl
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.ExecutorsKt
 *  org.chromium.net.CronetEngine
 *  org.chromium.net.UploadDataProvider
 */
package com.unity3d.services.core.network.core;

import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.core.CronetClient;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.core.UnityAdsUrlRequestCallback;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import dalvik.annotation.SourceDebugExtension;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import org.chromium.net.CronetEngine;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataProviders;
import org.chromium.net.UrlRequest;

@SourceDebugExtension(value="SMAP\nCronetClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CronetClient.kt\ncom/unity3d/services/core/network/core/CronetClient\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n314#2,9:98\n323#2,2:111\n215#3:107\n216#3:110\n1855#4,2:108\n*S KotlinDebug\n*F\n+ 1 CronetClient.kt\ncom/unity3d/services/core/network/core/CronetClient\n*L\n30#1:98,9\n30#1:111,2\n69#1:107\n69#1:110\n70#1:108,2\n*E\n")
@Metadata(d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0019\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0010"}, d2={"Lcom/unity3d/services/core/network/core/CronetClient;", "Lcom/unity3d/services/core/network/core/HttpClient;", "engine", "Lorg/chromium/net/CronetEngine;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "(Lorg/chromium/net/CronetEngine;Lcom/unity3d/services/core/domain/ISDKDispatchers;)V", "buildUrl", "", "request", "Lcom/unity3d/services/core/network/model/HttpRequest;", "execute", "Lcom/unity3d/services/core/network/model/HttpResponse;", "(Lcom/unity3d/services/core/network/model/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeBlocking", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class CronetClient
implements HttpClient {
    public static final Companion Companion = new Companion(null);
    private static final String MSG_CONNECTION_FAILED = "Network request failed";
    private static final String NETWORK_CLIENT_CRONET = "cronet";
    private final ISDKDispatchers dispatchers;
    private final CronetEngine engine;

    public CronetClient(CronetEngine cronetEngine, ISDKDispatchers iSDKDispatchers) {
        Intrinsics.checkNotNullParameter((Object)cronetEngine, (String)"engine");
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        this.engine = cronetEngine;
        this.dispatchers = iSDKDispatchers;
    }

    private final String buildUrl(HttpRequest httpRequest) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(StringsKt.trim((String)httpRequest.getBaseURL(), (char[])new char[]{'/'}));
        stringBuilder.append('/');
        stringBuilder.append(StringsKt.trim((String)httpRequest.getPath(), (char[])new char[]{'/'}));
        return StringsKt.removeSuffix((String)stringBuilder.toString(), (CharSequence)"/");
    }

    @Override
    public Object execute(HttpRequest httpRequest, Continuation<? super HttpResponse> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuation cancellableContinuation = (CancellableContinuation)cancellableContinuationImpl;
        UrlRequest.Builder builder = this.engine.newUrlRequestBuilder(this.buildUrl(httpRequest), (UrlRequest.Callback)new UnityAdsUrlRequestCallback((CancellableContinuation<? super HttpResponse>)cancellableContinuation){
            final /* synthetic */ CancellableContinuation<HttpResponse> $cont;
            {
                this.$cont = cancellableContinuation;
            }

            public void onFailed(UrlRequest urlRequest, org.chromium.net.UrlResponseInfo urlResponseInfo, org.chromium.net.CronetException cronetException) {
                org.chromium.net.NetworkException networkException = cronetException instanceof org.chromium.net.NetworkException ? (org.chromium.net.NetworkException)cronetException : null;
                java.lang.Integer n2 = networkException != null ? java.lang.Integer.valueOf((int)networkException.getCronetInternalErrorCode()) : null;
                java.lang.Integer n3 = urlResponseInfo != null ? java.lang.Integer.valueOf((int)urlResponseInfo.getHttpStatusCode()) : null;
                String string2 = urlResponseInfo != null ? urlResponseInfo.getUrl() : null;
                String string3 = null;
                if (urlResponseInfo != null) {
                    string3 = urlResponseInfo.getNegotiatedProtocol();
                }
                com.unity3d.ads.core.data.model.UnityAdsNetworkException unityAdsNetworkException = new com.unity3d.ads.core.data.model.UnityAdsNetworkException("Network request failed", null, n3, string2, string3, n2, "cronet", 2, null);
                Continuation continuation = (Continuation)this.$cont;
                continuation.resumeWith(kotlin.Result.constructor-impl((Object)kotlin.ResultKt.createFailure((java.lang.Throwable)((java.lang.Throwable)unityAdsNetworkException))));
            }

            public void onSucceeded(UrlRequest urlRequest, org.chromium.net.UrlResponseInfo urlResponseInfo, byte[] arrby) {
                Intrinsics.checkNotNullParameter((Object)urlRequest, (String)"request");
                Intrinsics.checkNotNullParameter((Object)urlResponseInfo, (String)"info");
                Intrinsics.checkNotNullParameter((Object)arrby, (String)"bodyBytes");
                Continuation continuation = (Continuation)this.$cont;
                int n2 = urlResponseInfo.getHttpStatusCode();
                Map map = urlResponseInfo.getAllHeaders();
                String string2 = urlResponseInfo.getUrl();
                String string3 = urlResponseInfo.getNegotiatedProtocol();
                Intrinsics.checkNotNullExpressionValue((Object)map, (String)"allHeaders");
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"url");
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"negotiatedProtocol");
                HttpResponse httpResponse = new HttpResponse(arrby, n2, (Map<String, ? extends List<String>>)map, string2, string3, "cronet");
                continuation.resumeWith(kotlin.Result.constructor-impl((Object)httpResponse));
            }
        }, ExecutorsKt.asExecutor((CoroutineDispatcher)this.dispatchers.getIo()));
        for (Map.Entry entry : httpRequest.getHeaders().entrySet()) {
            String string2 = (String)entry.getKey();
            Iterator iterator = ((Iterable)((List)entry.getValue())).iterator();
            while (iterator.hasNext()) {
                builder.addHeader(string2, (String)iterator.next());
            }
        }
        if (httpRequest.getMethod() == RequestType.POST) {
            byte[] arrby;
            Object object = httpRequest.getBody();
            if (object instanceof byte[]) {
                arrby = (byte[])httpRequest.getBody();
            } else if (object instanceof String) {
                arrby = ((String)httpRequest.getBody()).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue((Object)arrby, (String)"this as java.lang.String).getBytes(charset)");
            } else {
                arrby = new byte[]{};
            }
            builder.setUploadDataProvider(UploadDataProviders.create(arrby), ExecutorsKt.asExecutor((CoroutineDispatcher)this.dispatchers.getIo()));
        }
        builder.setHttpMethod(httpRequest.getMethod().toString()).setPriority(4).build().start();
        Object object = cancellableContinuationImpl.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return object;
    }

    @Override
    public HttpResponse executeBlocking(HttpRequest httpRequest) {
        Intrinsics.checkNotNullParameter((Object)httpRequest, (String)"request");
        return (HttpResponse)BuildersKt.runBlocking((CoroutineContext)((CoroutineContext)this.dispatchers.getIo()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super HttpResponse>, Object>(this, httpRequest, null){
            final /* synthetic */ HttpRequest $request;
            int label;
            final /* synthetic */ CronetClient this$0;
            {
                this.this$0 = cronetClient;
                this.$request = httpRequest;
                super(2, continuation);
            }

            public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HttpResponse> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n2 = this.label;
                if (n2 != 0) {
                    if (n2 == 1) {
                        kotlin.ResultKt.throwOnFailure((Object)object);
                        return object;
                    }
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure((Object)object);
                CronetClient cronetClient = this.this$0;
                HttpRequest httpRequest = this.$request;
                Continuation continuation = (Continuation)this;
                this.label = 1;
                Object object3 = cronetClient.execute(httpRequest, (Continuation<? super HttpResponse>)continuation);
                if (object3 == object2) {
                    return object2;
                }
                return object3;
            }
        }));
    }

    @Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/unity3d/services/core/network/core/CronetClient$Companion;", "", "()V", "MSG_CONNECTION_FAILED", "", "NETWORK_CLIENT_CRONET", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}

