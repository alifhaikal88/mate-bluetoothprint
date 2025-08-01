/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.vungle.ads.AdConfig
 *  com.vungle.ads.BaseFullscreenAd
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
import com.vungle.ads.InterstitialAdInternal;
import com.vungle.ads.internal.AdInternal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003H\u0010\u00a2\u0006\u0002\b\u000b\u00a8\u0006\f"}, d2={"Lcom/vungle/ads/InterstitialAd;", "Lcom/vungle/ads/BaseFullscreenAd;", "context", "Landroid/content/Context;", "placementId", "", "adConfig", "Lcom/vungle/ads/AdConfig;", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/AdConfig;)V", "constructAdInternal", "Lcom/vungle/ads/InterstitialAdInternal;", "constructAdInternal$vungle_ads_release", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class InterstitialAd
extends BaseFullscreenAd {
    public InterstitialAd(Context context, String string, AdConfig adConfig) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)string, (String)"placementId");
        Intrinsics.checkNotNullParameter((Object)adConfig, (String)"adConfig");
        super(context, string, adConfig);
    }

    public /* synthetic */ InterstitialAd(Context context, String string, AdConfig adConfig, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            adConfig = new AdConfig();
        }
        this(context, string, adConfig);
    }

    public InterstitialAdInternal constructAdInternal$vungle_ads_release(Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        return new InterstitialAdInternal(context);
    }
}

