/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.bidding.BiddingDataCallback
 *  com.ironsource.mediationsdk.sdk.BannerAdapterInterface
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adapter;

import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adapter.AbstractAdUnitAdapter;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.sdk.BannerAdapterInterface;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1={"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J,\u0010\u000e\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J,\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J,\u0010\u0017\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J*\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J4\u0010\u001b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J,\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016\u00a8\u0006\u001f"}, d2={"Lcom/ironsource/mediationsdk/adapter/AbstractBannerAdapter;", "AdNetworkAdapter", "Lcom/ironsource/mediationsdk/adapter/AbstractAdUnitAdapter;", "Lcom/ironsource/mediationsdk/sdk/BannerAdapterInterface;", "adapter", "(Ljava/lang/Object;)V", "collectBannerBiddingData", "", "config", "Lorg/json/JSONObject;", "adData", "biddingDataCallback", "Lcom/ironsource/mediationsdk/bidding/BiddingDataCallback;", "destroyBanner", "getBannerBiddingData", "", "", "", "initBannerForBidding", "appKey", "userId", "listener", "Lcom/ironsource/mediationsdk/sdk/BannerSmashListener;", "initBanners", "loadBanner", "banner", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "loadBannerForBidding", "serverData", "loadBannerForDemandOnlyForBidding", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyBannerLayout;", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public abstract class AbstractBannerAdapter<AdNetworkAdapter>
extends AbstractAdUnitAdapter<AdNetworkAdapter>
implements BannerAdapterInterface {
    public AbstractBannerAdapter(AdNetworkAdapter AdNetworkAdapter) {
        super(AdNetworkAdapter);
    }

    public void collectBannerBiddingData(JSONObject jSONObject, JSONObject jSONObject2, BiddingDataCallback biddingDataCallback) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        Intrinsics.checkNotNullParameter((Object)biddingDataCallback, (String)"biddingDataCallback");
        Map<String, Object> map = this.getBannerBiddingData(jSONObject, jSONObject2);
        if (map != null) {
            biddingDataCallback.onSuccess(map);
            return;
        }
        biddingDataCallback.onFailure("bidding data map is null");
    }

    public void destroyBanner(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
    }

    public Map<String, Object> getBannerBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        return null;
    }

    public void initBannerForBidding(String string, String string2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        Intrinsics.checkNotNullParameter((Object)bannerSmashListener, (String)"listener");
    }

    public void initBanners(String string, String string2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        Intrinsics.checkNotNullParameter((Object)bannerSmashListener, (String)"listener");
    }

    public void loadBanner(JSONObject jSONObject, JSONObject jSONObject2, IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        Intrinsics.checkNotNullParameter((Object)((Object)ironSourceBannerLayout), (String)"banner");
        Intrinsics.checkNotNullParameter((Object)bannerSmashListener, (String)"listener");
    }

    public void loadBannerForBidding(JSONObject jSONObject, JSONObject jSONObject2, String string, IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        Intrinsics.checkNotNullParameter((Object)((Object)ironSourceBannerLayout), (String)"banner");
        Intrinsics.checkNotNullParameter((Object)bannerSmashListener, (String)"listener");
    }

    public void loadBannerForDemandOnlyForBidding(JSONObject jSONObject, String string, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, BannerSmashListener bannerSmashListener) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        Intrinsics.checkNotNullParameter((Object)bannerSmashListener, (String)"listener");
    }
}

