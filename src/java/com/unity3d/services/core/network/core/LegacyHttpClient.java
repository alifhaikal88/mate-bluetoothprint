/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.network.core.LegacyHttpClient$execute
 *  com.unity3d.services.core.network.core.LegacyHttpClient$executeBlocking
 *  com.unity3d.services.core.network.model.HttpRequest
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 */
package com.unity3d.services.core.network.core;

import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.core.LegacyHttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\f"}, d2={"Lcom/unity3d/services/core/network/core/LegacyHttpClient;", "Lcom/unity3d/services/core/network/core/HttpClient;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;)V", "execute", "Lcom/unity3d/services/core/network/model/HttpResponse;", "request", "Lcom/unity3d/services/core/network/model/HttpRequest;", "(Lcom/unity3d/services/core/network/model/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeBlocking", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class LegacyHttpClient
implements HttpClient {
    public static final Companion Companion = new Companion(null);
    private static final String NETWORK_CLIENT_LEGACY = "legacy";
    private final ISDKDispatchers dispatchers;

    public LegacyHttpClient(ISDKDispatchers iSDKDispatchers) {
        Intrinsics.checkNotNullParameter((Object)iSDKDispatchers, (String)"dispatchers");
        this.dispatchers = iSDKDispatchers;
    }

    @Override
    public Object execute(HttpRequest httpRequest, Continuation<? super HttpResponse> continuation) {
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)this.dispatchers.getIo()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super HttpResponse>, Object>(httpRequest, null){
            final /* synthetic */ HttpRequest $request;
            int label;
            {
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
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    com.unity3d.services.core.request.WebRequest webRequest = com.unity3d.services.core.network.mapper.HttpRequestToWebRequestKt.toWebRequest(this.$request);
                    String string2 = webRequest.makeRequest();
                    int n2 = webRequest.getResponseCode();
                    java.util.Map<String, java.util.List<String>> map = webRequest.getHeaders();
                    String string3 = webRequest.getUrl().toString();
                    if (string2 == null) {
                        string2 = "";
                    }
                    String string4 = string2;
                    Intrinsics.checkNotNullExpressionValue(map, (String)"headers");
                    Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toString()");
                    HttpResponse httpResponse = new HttpResponse(string4, n2, map, string3, null, "legacy", 16, null);
                    return httpResponse;
                }
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }), continuation);
    }

    @Override
    public HttpResponse executeBlocking(HttpRequest httpRequest) {
        Intrinsics.checkNotNullParameter((Object)httpRequest, (String)"request");
        return (HttpResponse)BuildersKt.runBlocking((CoroutineContext)((CoroutineContext)this.dispatchers.getIo()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super HttpResponse>, Object>(this, httpRequest, null){
            final /* synthetic */ HttpRequest $request;
            int label;
            final /* synthetic */ LegacyHttpClient this$0;
            {
                this.this$0 = legacyHttpClient;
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
                Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n2 = this.label;
                if (n2 != 0) {
                    if (n2 == 1) {
                        kotlin.ResultKt.throwOnFailure((Object)object);
                        return object;
                    }
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure((Object)object);
                LegacyHttpClient legacyHttpClient = this.this$0;
                HttpRequest httpRequest = this.$request;
                Continuation continuation = (Continuation)this;
                this.label = 1;
                Object object3 = legacyHttpClient.execute(httpRequest, (Continuation<? super HttpResponse>)continuation);
                if (object3 == object2) {
                    return object2;
                }
                return object3;
            }
        }));
    }

    @Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/unity3d/services/core/network/core/LegacyHttpClient$Companion;", "", "()V", "NETWORK_CLIENT_LEGACY", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}

