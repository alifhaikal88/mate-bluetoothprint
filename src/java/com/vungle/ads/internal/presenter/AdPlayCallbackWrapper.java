/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.VungleError
 *  com.vungle.ads.internal.presenter.AdPlayCallback
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;
import com.vungle.ads.internal.presenter.AdPlayCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096\u0001J\u0013\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096\u0001J\u0013\u0010\t\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096\u0001J\u0013\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096\u0001J\u0013\u0010\u000b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096\u0001J\u0013\u0010\f\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096\u0001J\u0011\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/vungle/ads/internal/presenter/AdPlayCallbackWrapper;", "Lcom/vungle/ads/internal/presenter/AdPlayCallback;", "adPlayCallback", "(Lcom/vungle/ads/internal/presenter/AdPlayCallback;)V", "onAdClick", "", "id", "", "onAdEnd", "onAdImpression", "onAdLeftApplication", "onAdRewarded", "onAdStart", "onFailure", "error", "Lcom/vungle/ads/VungleError;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public class AdPlayCallbackWrapper
implements AdPlayCallback {
    private final AdPlayCallback adPlayCallback;

    public AdPlayCallbackWrapper(AdPlayCallback adPlayCallback) {
        Intrinsics.checkNotNullParameter((Object)adPlayCallback, (String)"adPlayCallback");
        this.adPlayCallback = adPlayCallback;
    }

    public void onAdClick(String string2) {
        this.adPlayCallback.onAdClick(string2);
    }

    public void onAdEnd(String string2) {
        this.adPlayCallback.onAdEnd(string2);
    }

    public void onAdImpression(String string2) {
        this.adPlayCallback.onAdImpression(string2);
    }

    public void onAdLeftApplication(String string2) {
        this.adPlayCallback.onAdLeftApplication(string2);
    }

    public void onAdRewarded(String string2) {
        this.adPlayCallback.onAdRewarded(string2);
    }

    public void onAdStart(String string2) {
        this.adPlayCallback.onAdStart(string2);
    }

    public void onFailure(VungleError vungleError) {
        Intrinsics.checkNotNullParameter((Object)vungleError, (String)"error");
        this.adPlayCallback.onFailure(vungleError);
    }
}

