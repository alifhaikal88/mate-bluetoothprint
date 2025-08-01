/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  kotlin.Metadata
 */
package com.vungle.ads;

import com.vungle.ads.BaseAd;
import com.vungle.ads.FullscreenAdListener;
import kotlin.Metadata;

@Metadata(d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006"}, d2={"Lcom/vungle/ads/RewardedAdListener;", "Lcom/vungle/ads/FullscreenAdListener;", "onAdRewarded", "", "baseAd", "Lcom/vungle/ads/BaseAd;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public interface RewardedAdListener
extends FullscreenAdListener {
    public void onAdRewarded(BaseAd var1);
}

