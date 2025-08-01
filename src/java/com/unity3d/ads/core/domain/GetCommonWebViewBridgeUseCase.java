/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.adplayer.AndroidWebViewContainer
 *  com.unity3d.ads.adplayer.CommonWebViewBridge
 *  com.unity3d.ads.adplayer.WebViewBridge
 *  com.unity3d.ads.adplayer.WebViewContainer
 *  com.unity3d.ads.core.domain.GetWebViewBridgeUseCase
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.Dispatchers
 */
package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.CommonWebViewBridge;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.domain.GetWebViewBridgeUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/unity3d/ads/core/domain/GetCommonWebViewBridgeUseCase;", "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "invoke", "Lcom/unity3d/ads/adplayer/WebViewBridge;", "webViewContainer", "Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class GetCommonWebViewBridgeUseCase
implements GetWebViewBridgeUseCase {
    private final CoroutineDispatcher dispatcher;

    public GetCommonWebViewBridgeUseCase() {
        this(null, 1, null);
    }

    public GetCommonWebViewBridgeUseCase(CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter((Object)coroutineDispatcher, (String)"dispatcher");
        this.dispatcher = coroutineDispatcher;
    }

    public /* synthetic */ GetCommonWebViewBridgeUseCase(CoroutineDispatcher coroutineDispatcher, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            coroutineDispatcher = Dispatchers.getDefault();
        }
        this(coroutineDispatcher);
    }

    public WebViewBridge invoke(AndroidWebViewContainer androidWebViewContainer) {
        Intrinsics.checkNotNullParameter((Object)androidWebViewContainer, (String)"webViewContainer");
        return (WebViewBridge)new CommonWebViewBridge(this.dispatcher, (WebViewContainer)androidWebViewContainer);
    }
}

