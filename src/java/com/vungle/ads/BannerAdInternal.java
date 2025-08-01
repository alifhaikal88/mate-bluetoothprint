/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.BannerAdInternal$wrapCallback
 *  com.vungle.ads.BannerAdSize
 *  com.vungle.ads.internal.AdInternal
 *  com.vungle.ads.internal.model.AdPayload
 *  com.vungle.ads.internal.model.Placement
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.BannerAdInternal;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.presenter.AdPlayCallback;
import com.vungle.ads.internal.presenter.AdPlayCallbackWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0010\u00a2\u0006\u0002\b\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\rH\u0001\u00a2\u0006\u0002\b\u0010J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0000\u00a2\u0006\u0002\b\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/vungle/ads/BannerAdInternal;", "Lcom/vungle/ads/internal/AdInternal;", "context", "Landroid/content/Context;", "adSize", "Lcom/vungle/ads/BannerAdSize;", "(Landroid/content/Context;Lcom/vungle/ads/BannerAdSize;)V", "adLoadedAndUpdateConfigure", "", "advertisement", "Lcom/vungle/ads/internal/model/AdPayload;", "adLoadedAndUpdateConfigure$vungle_ads_release", "getAdSizeForAdRequest", "", "isBannerAdSize", "", "isBannerAdSize$vungle_ads_release", "isValidAdSize", "isValidAdTypeForPlacement", "placement", "Lcom/vungle/ads/internal/model/Placement;", "wrapCallback", "Lcom/vungle/ads/internal/presenter/AdPlayCallbackWrapper;", "adPlayCallback", "Lcom/vungle/ads/internal/presenter/AdPlayCallback;", "wrapCallback$vungle_ads_release", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class BannerAdInternal
extends AdInternal {
    private final BannerAdSize adSize;

    public BannerAdInternal(Context context, BannerAdSize bannerAdSize) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)bannerAdSize, (String)"adSize");
        super(context);
        this.adSize = bannerAdSize;
    }

    public void adLoadedAndUpdateConfigure$vungle_ads_release(AdPayload adPayload) {
        Intrinsics.checkNotNullParameter((Object)adPayload, (String)"advertisement");
        super.adLoadedAndUpdateConfigure$vungle_ads_release(adPayload);
        adPayload.setAdSize(this.adSize);
    }

    public String getAdSizeForAdRequest() {
        return this.adSize.getSizeName();
    }

    public final boolean isBannerAdSize$vungle_ads_release(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"adSize");
        return Intrinsics.areEqual((Object)string, (Object)BannerAdSize.BANNER.getSizeName()) || Intrinsics.areEqual((Object)string, (Object)BannerAdSize.BANNER_LEADERBOARD.getSizeName()) || Intrinsics.areEqual((Object)string, (Object)BannerAdSize.BANNER_SHORT.getSizeName()) || Intrinsics.areEqual((Object)string, (Object)BannerAdSize.VUNGLE_MREC.getSizeName());
        {
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean isValidAdSize(String string) {
        boolean bl;
        block7 : {
            block6 : {
                Placement placement;
                boolean bl2;
                Intrinsics.checkNotNullParameter((Object)string, (String)"adSize");
                bl = this.isBannerAdSize$vungle_ads_release(string);
                boolean bl3 = true;
                if (bl && (bl2 = (placement = this.getPlacement()) != null && placement.isMREC() == bl3) && !Intrinsics.areEqual((Object)string, (Object)BannerAdSize.VUNGLE_MREC.getSizeName())) break block6;
                if (!bl) break block7;
                Placement placement2 = this.getPlacement();
                if (placement2 == null || placement2.isBannerNonMREC() != bl3) {
                    bl3 = false;
                }
                if (!bl3 || !Intrinsics.areEqual((Object)string, (Object)BannerAdSize.VUNGLE_MREC.getSizeName())) break block7;
            }
            bl = false;
        }
        if (!bl) {
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalidate size ");
            stringBuilder.append(string);
            stringBuilder.append(" for banner ad");
            String string2 = stringBuilder.toString();
            Placement placement = this.getPlacement();
            String string3 = placement != null ? placement.getReferenceId() : null;
            AdPayload adPayload = this.getAdvertisement();
            String string4 = null;
            if (adPayload != null) {
                string4 = adPayload.eventId();
            }
            String string5 = string4;
            AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)analyticsClient, (int)500, (String)string2, (String)string3, null, (String)string5, (int)8, null);
        }
        return bl;
    }

    public boolean isValidAdTypeForPlacement(Placement placement) {
        Intrinsics.checkNotNullParameter((Object)placement, (String)"placement");
        return placement.isBanner();
    }

    public final AdPlayCallbackWrapper wrapCallback$vungle_ads_release(AdPlayCallback adPlayCallback) {
        Intrinsics.checkNotNullParameter((Object)adPlayCallback, (String)"adPlayCallback");
        return new AdPlayCallbackWrapper(adPlayCallback, this){
            final /* synthetic */ BannerAdInternal this$0;
            {
                this.this$0 = bannerAdInternal;
                super(adPlayCallback);
            }

            public void onAdEnd(String string) {
                this.this$0.setAdState(com.vungle.ads.internal.AdInternal$AdState.FINISHED);
                super.onAdEnd(string);
            }

            public void onAdStart(String string) {
                this.this$0.setAdState(com.vungle.ads.internal.AdInternal$AdState.PLAYING);
                super.onAdStart(string);
            }

            public void onFailure(com.vungle.ads.VungleError vungleError) {
                Intrinsics.checkNotNullParameter((Object)((Object)vungleError), (String)"error");
                this.this$0.setAdState(com.vungle.ads.internal.AdInternal$AdState.ERROR);
                super.onFailure(vungleError);
            }
        };
    }
}

