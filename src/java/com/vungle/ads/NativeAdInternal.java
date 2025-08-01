/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.vungle.ads.internal.AdInternal
 *  com.vungle.ads.internal.model.AdPayload
 *  com.vungle.ads.internal.model.AdPayload$AdUnit
 *  com.vungle.ads.internal.model.BidPayload
 *  com.vungle.ads.internal.model.Placement
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.presenter.NativePresenterDelegate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0016\u00a8\u0006\u0018"}, d2={"Lcom/vungle/ads/NativeAdInternal;", "Lcom/vungle/ads/internal/AdInternal;", "Lcom/vungle/ads/internal/presenter/NativePresenterDelegate;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getAdSizeForAdRequest", "", "getCreativeId", "getDeepLinkUrl", "getEventId", "getImpressionUrls", "", "getPlacementRefId", "getTpatUrls", "tpatEvent", "value", "isValidAdSize", "", "adSize", "isValidAdTypeForPlacement", "placement", "Lcom/vungle/ads/internal/model/Placement;", "Companion", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class NativeAdInternal
extends AdInternal
implements NativePresenterDelegate {
    public static final Companion Companion = new Companion(null);
    public static final String TOKEN_APP_DESCRIPTION = "APP_DESCRIPTION";
    public static final String TOKEN_APP_ICON = "APP_ICON";
    public static final String TOKEN_APP_NAME = "APP_NAME";
    public static final String TOKEN_APP_RATING_VALUE = "APP_RATING_VALUE";
    public static final String TOKEN_CTA_BUTTON_TEXT = "CTA_BUTTON_TEXT";
    public static final String TOKEN_CTA_BUTTON_URL = "CTA_BUTTON_URL";
    public static final String TOKEN_MAIN_IMAGE = "MAIN_IMAGE";
    public static final String TOKEN_SPONSORED_BY = "SPONSORED_BY";
    public static final String TOKEN_VUNGLE_PRIVACY_ICON_URL = "VUNGLE_PRIVACY_ICON_URL";
    public static final String TOKEN_VUNGLE_PRIVACY_URL = "VUNGLE_PRIVACY_URL";

    public NativeAdInternal(Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        super(context);
    }

    public String getAdSizeForAdRequest() {
        return "unknown";
    }

    @Override
    public String getCreativeId() {
        AdPayload adPayload = this.getAdvertisement();
        if (adPayload != null) {
            return adPayload.getCreativeId();
        }
        return null;
    }

    @Override
    public String getDeepLinkUrl() {
        AdPayload.AdUnit adUnit;
        AdPayload adPayload = this.getAdvertisement();
        if (adPayload != null && (adUnit = adPayload.adUnit()) != null) {
            return adUnit.getDeeplinkUrl();
        }
        return null;
    }

    @Override
    public String getEventId() {
        AdPayload adPayload = this.getAdvertisement();
        if (adPayload != null) {
            return adPayload.eventId();
        }
        return null;
    }

    @Override
    public List<String> getImpressionUrls() {
        BidPayload bidPayload = this.getBidPayload();
        if (bidPayload != null) {
            return bidPayload.getImpression();
        }
        return null;
    }

    @Override
    public String getPlacementRefId() {
        Placement placement = this.getPlacement();
        if (placement != null) {
            return placement.getReferenceId();
        }
        return null;
    }

    @Override
    public List<String> getTpatUrls(String string, String string2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"tpatEvent");
        AdPayload adPayload = this.getAdvertisement();
        if (adPayload != null) {
            return adPayload.getTpatUrls(string, string2);
        }
        return null;
    }

    public boolean isValidAdSize(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"adSize");
        return true;
    }

    public boolean isValidAdTypeForPlacement(Placement placement) {
        Intrinsics.checkNotNullParameter((Object)placement, (String)"placement");
        return placement.isNative();
    }

    @Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/vungle/ads/NativeAdInternal$Companion;", "", "()V", "TOKEN_APP_DESCRIPTION", "", "TOKEN_APP_ICON", "TOKEN_APP_NAME", "TOKEN_APP_RATING_VALUE", "TOKEN_CTA_BUTTON_TEXT", "TOKEN_CTA_BUTTON_URL", "TOKEN_MAIN_IMAGE", "TOKEN_SPONSORED_BY", "TOKEN_VUNGLE_PRIVACY_ICON_URL", "TOKEN_VUNGLE_PRIVACY_URL", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}

