/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.safedk.android.internal.partials.UnityCoreNetworkBridge
 *  com.unity3d.services.core.network.core.OkHttp3Client$execute
 *  com.unity3d.services.core.network.core.OkHttp3Client$executeBlocking
 *  com.unity3d.services.core.network.core.OkHttp3Client$makeRequest
 *  com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2
 *  com.unity3d.services.core.network.model.HttpRequest
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.TimeUnit
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.DebugProbesKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CancellableContinuation
 *  kotlinx.coroutines.CancellableContinuationImpl
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 *  okhttp3.Call
 *  okhttp3.Callback
 *  okhttp3.OkHttpClient
 *  okhttp3.OkHttpClient$Builder
 *  okhttp3.Request
 *  okhttp3.Response
 */
package com.unity3d.services.core.network.core;

import com.safedk.android.internal.partials.UnityCoreNetworkBridge;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.core.OkHttp3Client;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import dalvik.annotation.SourceDebugExtension;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

@SourceDebugExtension(value="SMAP\nOkHttp3Client.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttp3Client.kt\ncom/unity3d/services/core/network/core/OkHttp3Client\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,101:1\n314#2,11:102\n*S KotlinDebug\n*F\n+ 1 OkHttp3Client.kt\ncom/unity3d/services/core/network/core/OkHttp3Client\n*L\n74#1:102,11\n*E\n")
@Metadata(d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J)\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0015"}, d2={"Lcom/unity3d/services/core/network/core/OkHttp3Client;", "Lcom/unity3d/services/core/network/core/HttpClient;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "client", "Lokhttp3/OkHttpClient;", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;Lokhttp3/OkHttpClient;)V", "execute", "Lcom/unity3d/services/core/network/model/HttpResponse;", "request", "Lcom/unity3d/services/core/network/model/HttpRequest;", "(Lcom/unity3d/services/core/network/model/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeBlocking", "makeRequest", "Lokhttp3/Response;", "Lokhttp3/Request;", "connectTimeout", "", "readTimeout", "(Lokhttp3/Request;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class OkHttp3Client
implements HttpClient {
    public static final Companion Companion = new Companion(null);
    private static final String MSG_CONNECTION_FAILED = "Network request failed";
    private static final String NETWORK_CLIENT_OKHTTP = "okhttp";
    private final OkHttpClient client;
    private final ISDKDispatchers dispatchers;

    public OkHttp3Client(ISDKDispatchers iSDKDispatchers, OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        Intrinsics.checkNotNullParameter((Object)okHttpClient, (String)"client");
        this.dispatchers = iSDKDispatchers;
        this.client = okHttpClient;
    }

    public static final /* synthetic */ Object access$makeRequest(OkHttp3Client okHttp3Client, Request request, long l2, long l3, Continuation continuation) {
        return okHttp3Client.makeRequest(request, l2, l3, (Continuation<? super Response>)continuation);
    }

    private final Object makeRequest(Request request, long l2, long l3, Continuation<? super Response> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuation cancellableContinuation = (CancellableContinuation)cancellableContinuationImpl;
        UnityCoreNetworkBridge.okhttp3CallEnqueue((Call)this.client.newBuilder().connectTimeout(l2, TimeUnit.MILLISECONDS).readTimeout(l3, TimeUnit.MILLISECONDS).build().newCall(request), (Callback)new Callback((CancellableContinuation<? super Response>)cancellableContinuation){
            final /* synthetic */ CancellableContinuation<Response> $continuation;
            {
                this.$continuation = cancellableContinuation;
            }

            public void onFailure(Call call, java.io.IOException iOException) {
                Intrinsics.checkNotNullParameter((Object)call, (String)"call");
                Intrinsics.checkNotNullParameter((Object)((Object)iOException), (String)"e");
                com.unity3d.ads.core.data.model.UnityAdsNetworkException unityAdsNetworkException = new com.unity3d.ads.core.data.model.UnityAdsNetworkException("Network request failed", null, null, call.request().url().toString(), null, null, "okhttp", 54, null);
                Continuation continuation = (Continuation)this.$continuation;
                continuation.resumeWith(kotlin.Result.constructor-impl((Object)kotlin.ResultKt.createFailure((java.lang.Throwable)((java.lang.Throwable)unityAdsNetworkException))));
            }

            public void onResponse(Call call, Response response) {
                Intrinsics.checkNotNullParameter((Object)call, (String)"call");
                Intrinsics.checkNotNullParameter((Object)response, (String)"response");
                Continuation continuation = (Continuation)this.$continuation;
                continuation.resumeWith(kotlin.Result.constructor-impl((Object)response));
            }
        });
        Object object = cancellableContinuationImpl.getResult();
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return object;
    }

    @Override
    public Object execute(HttpRequest httpRequest, Continuation<? super HttpResponse> continuation) {
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)this.dispatchers.getIo()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super HttpResponse>, Object>(httpRequest, this, null){
            final /* synthetic */ HttpRequest $request;
            int label;
            final /* synthetic */ OkHttp3Client this$0;
            {
                this.$request = httpRequest;
                this.this$0 = okHttp3Client;
                super(2, continuation);
            }

            public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HttpResponse> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                byte[] arrby;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n2 = this.label;
                if (n2 != 0) {
                    if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    kotlin.ResultKt.throwOnFailure((Object)object);
                } else {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    Request request = this.$request.isProtobuf() ? com.unity3d.services.core.network.mapper.HttpRequestToOkHttpRequestKt.toOkHttpProtoRequest((HttpRequest)this.$request) : com.unity3d.services.core.network.mapper.HttpRequestToOkHttpRequestKt.toOkHttpRequest((HttpRequest)this.$request);
                    Request request2 = request;
                    OkHttp3Client okHttp3Client = this.this$0;
                    long l2 = this.$request.getConnectTimeout();
                    long l3 = this.$request.getReadTimeout();
                    Continuation continuation = (Continuation)this;
                    this.label = 1;
                    object = OkHttp3Client.access$makeRequest(okHttp3Client, request2, l2, l3, continuation);
                    if (object == object2) {
                        return object2;
                    }
                }
                Response response = (Response)object;
                if (this.$request.isProtobuf()) {
                    okhttp3.ResponseBody responseBody = UnityCoreNetworkBridge.okhttp3Response_body((Response)response);
                    arrby = null;
                    if (responseBody != null) {
                        okio.BufferedSource bufferedSource = UnityCoreNetworkBridge.retrofitExceptionCatchingRequestBody_source((okhttp3.ResponseBody)responseBody);
                        arrby = null;
                        if (bufferedSource != null) {
                            arrby = bufferedSource.readByteArray();
                        }
                    }
                } else {
                    okhttp3.ResponseBody responseBody = UnityCoreNetworkBridge.okhttp3Response_body((Response)response);
                    arrby = null;
                    if (responseBody != null) {
                        arrby = responseBody.string();
                    }
                }
                java.io.Serializable serializable = (java.io.Serializable)arrby;
                int n3 = response.code();
                java.util.Map map = response.headers().toMultimap();
                String string2 = response.request().url().toString();
                if (serializable == null) {
                    serializable = (java.io.Serializable)"";
                }
                java.io.Serializable serializable2 = serializable;
                String string3 = response.protocol().toString();
                Intrinsics.checkNotNullExpressionValue((Object)map, (String)"toMultimap()");
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString()");
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toString()");
                return new HttpResponse((Object)serializable2, n3, (java.util.Map<String, ? extends java.util.List<String>>)map, string2, string3, "okhttp");
            }
        }), continuation);
    }

    @Override
    public HttpResponse executeBlocking(HttpRequest httpRequest) {
        Intrinsics.checkNotNullParameter((Object)httpRequest, (String)"request");
        return (HttpResponse)BuildersKt.runBlocking((CoroutineContext)((CoroutineContext)this.dispatchers.getIo()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super HttpResponse>, Object>(this, httpRequest, null){
            final /* synthetic */ HttpRequest $request;
            int label;
            final /* synthetic */ OkHttp3Client this$0;
            {
                this.this$0 = okHttp3Client;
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
                OkHttp3Client okHttp3Client = this.this$0;
                HttpRequest httpRequest = this.$request;
                Continuation continuation = (Continuation)this;
                this.label = 1;
                Object object3 = okHttp3Client.execute(httpRequest, (Continuation<? super HttpResponse>)continuation);
                if (object3 == object2) {
                    return object2;
                }
                return object3;
            }
        }));
    }

    @Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/unity3d/services/core/network/core/OkHttp3Client$Companion;", "", "()V", "MSG_CONNECTION_FAILED", "", "NETWORK_CLIENT_OKHTTP", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}

