/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.vungle.ads.BaseFullscreenAd
 *  com.vungle.ads.RewardedAdInternal
 *  com.vungle.ads.internal.AdInternal
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseFullscreenAd;
import com.vungle.ads.RewardedAdInternal;
import com.vungle.ads.internal.AdInternal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003H\u0010\u00a2\u0006\u0002\b\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0005R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u001a"}, d2={"Lcom/vungle/ads/RewardedAd;", "Lcom/vungle/ads/BaseFullscreenAd;", "context", "Landroid/content/Context;", "placementId", "", "adConfig", "Lcom/vungle/ads/AdConfig;", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/AdConfig;)V", "rewardedAdInternal", "Lcom/vungle/ads/RewardedAdInternal;", "getRewardedAdInternal", "()Lcom/vungle/ads/RewardedAdInternal;", "constructAdInternal", "constructAdInternal$vungle_ads_release", "setAlertBodyText", "", "bodyText", "setAlertCloseButtonText", "closeButtonText", "setAlertContinueButtonText", "continueButtonText", "setAlertTitleText", "titleText", "setUserId", "userId", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class RewardedAd
extends BaseFullscreenAd {
    public RewardedAd(Context context, String string, AdConfig adConfig) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)string, (String)"placementId");
        Intrinsics.checkNotNullParameter((Object)adConfig, (String)"adConfig");
        super(context, string, adConfig);
    }

    public /* synthetic */ RewardedAd(Context context, String string, AdConfig adConfig, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            adConfig = new AdConfig();
        }
        this(context, string, adConfig);
    }

    private final RewardedAdInternal getRewardedAdInternal() {
        AdInternal adInternal = this.getAdInternal();
        Intrinsics.checkNotNull((Object)adInternal, (String)"null cannot be cast to non-null type com.vungle.ads.RewardedAdInternal");
        return (RewardedAdInternal)adInternal;
    }

    public RewardedAdInternal constructAdInternal$vungle_ads_release(Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        return new RewardedAdInternal(context);
    }

    public final void setAlertBodyText(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"bodyText");
        this.getRewardedAdInternal().setAlertBodyText$vungle_ads_release(string);
    }

    public final void setAlertCloseButtonText(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"closeButtonText");
        this.getRewardedAdInternal().setAlertCloseButtonText$vungle_ads_release(string);
    }

    public final void setAlertContinueButtonText(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"continueButtonText");
        this.getRewardedAdInternal().setAlertContinueButtonText$vungle_ads_release(string);
    }

    public final void setAlertTitleText(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"titleText");
        this.getRewardedAdInternal().setAlertTitleText$vungle_ads_release(string);
    }

    public final void setUserId(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"userId");
        this.getRewardedAdInternal().setUserId$vungle_ads_release(string);
    }
}

