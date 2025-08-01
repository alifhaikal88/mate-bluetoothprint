/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.adplayer.WebViewClientError
 *  com.unity3d.ads.core.domain.AndroidSendWebViewClientErrorDiagnostics$invoke
 *  com.unity3d.ads.core.domain.SendDiagnosticEvent
 *  com.unity3d.ads.core.domain.SendWebViewClientErrorDiagnostics
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 */
package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.WebViewClientError;
import com.unity3d.ads.core.domain.AndroidSendWebViewClientErrorDiagnostics;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.SendWebViewClientErrorDiagnostics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\r"}, d2={"Lcom/unity3d/ads/core/domain/AndroidSendWebViewClientErrorDiagnostics;", "Lcom/unity3d/ads/core/domain/SendWebViewClientErrorDiagnostics;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "invoke", "", "errors", "", "Lcom/unity3d/ads/adplayer/WebViewClientError;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class AndroidSendWebViewClientErrorDiagnostics
implements SendWebViewClientErrorDiagnostics {
    private final CoroutineDispatcher ioDispatcher;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public AndroidSendWebViewClientErrorDiagnostics(CoroutineDispatcher coroutineDispatcher, SendDiagnosticEvent sendDiagnosticEvent) {
        Intrinsics.checkNotNullParameter((Object)coroutineDispatcher, (String)"ioDispatcher");
        Intrinsics.checkNotNullParameter((Object)sendDiagnosticEvent, (String)"sendDiagnosticEvent");
        this.ioDispatcher = coroutineDispatcher;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    public static final /* synthetic */ SendDiagnosticEvent access$getSendDiagnosticEvent$p(AndroidSendWebViewClientErrorDiagnostics androidSendWebViewClientErrorDiagnostics) {
        return androidSendWebViewClientErrorDiagnostics.sendDiagnosticEvent;
    }

    public Object invoke(List<WebViewClientError> list, Continuation<? super Unit> continuation) {
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)this.ioDispatcher), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(list, this, null){
            final /* synthetic */ List<WebViewClientError> $errors;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ AndroidSendWebViewClientErrorDiagnostics this$0;
            {
                this.$errors = list;
                this.this$0 = androidSendWebViewClientErrorDiagnostics;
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
                AndroidSendWebViewClientErrorDiagnostics androidSendWebViewClientErrorDiagnostics;
                java.util.Iterator iterator;
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n = this.label;
                if (n != 0) {
                    if (n != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    iterator = (java.util.Iterator)this.L$1;
                    androidSendWebViewClientErrorDiagnostics = (AndroidSendWebViewClientErrorDiagnostics)this.L$0;
                    kotlin.ResultKt.throwOnFailure((Object)object);
                } else {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    java.lang.Iterable iterable = (java.lang.Iterable)this.$errors;
                    AndroidSendWebViewClientErrorDiagnostics androidSendWebViewClientErrorDiagnostics2 = this.this$0;
                    java.util.Iterator iterator2 = iterable.iterator();
                    androidSendWebViewClientErrorDiagnostics = androidSendWebViewClientErrorDiagnostics2;
                    iterator = iterator2;
                }
                while (iterator.hasNext()) {
                    WebViewClientError webViewClientError = (WebViewClientError)iterator.next();
                    java.lang.CharSequence charSequence = webViewClientError.getUrl();
                    boolean bl = charSequence == null || charSequence.length() == 0;
                    java.util.Map map = !bl ? kotlin.collections.MapsKt.mapOf((kotlin.Pair)kotlin.TuplesKt.to((Object)"webview_url", (Object)webViewClientError.getUrl())) : null;
                    java.util.Map map2 = map;
                    kotlin.Pair[] arrpair = new kotlin.Pair[]{kotlin.TuplesKt.to((Object)"reason", (Object)kotlin.coroutines.jvm.internal.Boxing.boxInt((int)webViewClientError.getReason().getCode()))};
                    java.util.Map map3 = kotlin.collections.MapsKt.mutableMapOf((kotlin.Pair[])arrpair);
                    if (webViewClientError.getStatusCode() != null) {
                        map3.put((Object)"webview_error_code", (Object)webViewClientError.getStatusCode());
                    }
                    SendDiagnosticEvent sendDiagnosticEvent = AndroidSendWebViewClientErrorDiagnostics.access$getSendDiagnosticEvent$p(androidSendWebViewClientErrorDiagnostics);
                    this.L$0 = androidSendWebViewClientErrorDiagnostics;
                    this.L$1 = iterator;
                    this.label = 1;
                    if (com.unity3d.ads.core.domain.SendDiagnosticEvent$DefaultImpls.invoke$default((SendDiagnosticEvent)sendDiagnosticEvent, (String)"webview_error", null, (java.util.Map)map2, (java.util.Map)map3, (Continuation)this, (int)2, null) != object2) continue;
                    return object2;
                }
                return Unit.INSTANCE;
            }
        }), continuation);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }
}

