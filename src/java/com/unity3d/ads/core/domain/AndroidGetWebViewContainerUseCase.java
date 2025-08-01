/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.webkit.WebView
 *  com.unity3d.ads.adplayer.AndroidWebViewClient
 *  com.unity3d.ads.adplayer.AndroidWebViewContainer
 *  com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase$invoke
 *  com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase$invoke$webview
 *  com.unity3d.ads.core.domain.GetWebViewContainerUseCase
 *  com.unity3d.ads.core.domain.SendWebViewClientErrorDiagnostics
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 */
package com.unity3d.ads.core.domain;

import android.content.Context;
import android.webkit.WebView;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase;
import com.unity3d.ads.core.domain.GetWebViewContainerUseCase;
import com.unity3d.ads.core.domain.SendWebViewClientErrorDiagnostics;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0011\u0010\t\u001a\u00020\nH\u0097B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\f"}, d2={"Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;", "Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;", "context", "Landroid/content/Context;", "androidWebViewClient", "Lcom/unity3d/ads/adplayer/AndroidWebViewClient;", "sendWebViewClientErrorDiagnostics", "Lcom/unity3d/ads/core/domain/SendWebViewClientErrorDiagnostics;", "(Landroid/content/Context;Lcom/unity3d/ads/adplayer/AndroidWebViewClient;Lcom/unity3d/ads/core/domain/SendWebViewClientErrorDiagnostics;)V", "invoke", "Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class AndroidGetWebViewContainerUseCase
implements GetWebViewContainerUseCase {
    private final AndroidWebViewClient androidWebViewClient;
    private final Context context;
    private final SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics;

    public AndroidGetWebViewContainerUseCase(Context context, AndroidWebViewClient androidWebViewClient, SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)androidWebViewClient, (String)"androidWebViewClient");
        Intrinsics.checkNotNullParameter((Object)sendWebViewClientErrorDiagnostics, (String)"sendWebViewClientErrorDiagnostics");
        this.context = context;
        this.androidWebViewClient = androidWebViewClient;
        this.sendWebViewClientErrorDiagnostics = sendWebViewClientErrorDiagnostics;
    }

    public static final /* synthetic */ AndroidWebViewClient access$getAndroidWebViewClient$p(AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase) {
        return androidGetWebViewContainerUseCase.androidWebViewClient;
    }

    public static final /* synthetic */ Context access$getContext$p(AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase) {
        return androidGetWebViewContainerUseCase.context;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object invoke(Continuation<? super AndroidWebViewContainer> var1_1) {
        if (!(var1_1 instanceof invoke.1)) ** GOTO lbl-1000
        var2_2 = var1_1;
        if ((Integer.MIN_VALUE & var2_2.label) != 0) {
            var2_2.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var2_2 = new ContinuationImpl(this, var1_1){
                Object L$0;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ AndroidGetWebViewContainerUseCase this$0;
                {
                    this.this$0 = androidGetWebViewContainerUseCase;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return this.this$0.invoke((Continuation<? super AndroidWebViewContainer>)((Continuation)this));
                }
            };
        }
        var3_3 = var2_2.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var5_5 = var2_2.label;
        if (var5_5 != 0) {
            if (var5_5 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            var8_6 = (AndroidGetWebViewContainerUseCase)var2_2.L$0;
            ResultKt.throwOnFailure((Object)var3_3);
            return new AndroidWebViewContainer((WebView)var3_3, var8_6.androidWebViewClient, var8_6.sendWebViewClientErrorDiagnostics);
        }
        ResultKt.throwOnFailure((Object)var3_3);
        var6_7 = CoroutineScopeKt.MainScope().getCoroutineContext();
        var7_8 = (Function2)new Function2<CoroutineScope, Continuation<? super WebView>, Object>(this, null){
            int label;
            final /* synthetic */ AndroidGetWebViewContainerUseCase this$0;
            {
                this.this$0 = androidGetWebViewContainerUseCase;
                super(2, continuation);
            }

            public final Continuation<kotlin.Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WebView> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)kotlin.Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure((Object)object);
                    WebView webView = new WebView(AndroidGetWebViewContainerUseCase.access$getContext$p(this.this$0));
                    AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase = this.this$0;
                    android.webkit.WebSettings webSettings = webView.getSettings();
                    webSettings.setAllowFileAccess(false);
                    webSettings.setBlockNetworkImage(false);
                    webSettings.setBlockNetworkLoads(false);
                    webSettings.setBuiltInZoomControls(false);
                    webSettings.setCacheMode(-1);
                    webSettings.setDatabaseEnabled(false);
                    webSettings.setDisplayZoomControls(false);
                    webSettings.setDomStorageEnabled(false);
                    webSettings.setGeolocationEnabled(false);
                    webSettings.setJavaScriptCanOpenWindowsAutomatically(false);
                    webSettings.setJavaScriptEnabled(true);
                    webSettings.setLoadWithOverviewMode(false);
                    webSettings.setLoadsImagesAutomatically(true);
                    webSettings.setMediaPlaybackRequiresUserGesture(false);
                    if (android.os.Build$VERSION.SDK_INT >= 21) {
                        webSettings.setMixedContentMode(1);
                    }
                    webSettings.setNeedInitialFocus(true);
                    webSettings.setSupportMultipleWindows(false);
                    webSettings.setSupportZoom(false);
                    webSettings.setUseWideViewPort(true);
                    webSettings.setMediaPlaybackRequiresUserGesture(false);
                    webView.setWebViewClient((android.webkit.WebViewClient)AndroidGetWebViewContainerUseCase.access$getAndroidWebViewClient$p(androidGetWebViewContainerUseCase));
                    webView.setHorizontalScrollBarEnabled(false);
                    webView.setVerticalScrollBarEnabled(false);
                    webView.setInitialScale(0);
                    webView.setBackgroundColor(0);
                    webView.setBackgroundResource(0);
                    return webView;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
        var2_2.L$0 = this;
        var2_2.label = 1;
        var3_3 = BuildersKt.withContext((CoroutineContext)var6_7, (Function2)var7_8, (Continuation)var2_2);
        if (var3_3 == var4_4) {
            return var4_4;
        }
        var8_6 = this;
        return new AndroidWebViewContainer((WebView)var3_3, var8_6.androidWebViewClient, var8_6.sendWebViewClientErrorDiagnostics);
    }
}

