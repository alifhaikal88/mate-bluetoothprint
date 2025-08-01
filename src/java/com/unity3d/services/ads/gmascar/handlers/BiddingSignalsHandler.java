/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.scar.adapter.common.signals.ISignalCollectionListener
 *  com.unity3d.services.ads.gmascar.listeners.IBiddingSignalsListener
 *  com.unity3d.services.ads.gmascar.models.BiddingSignals
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.ads.gmascar.handlers;

import com.unity3d.scar.adapter.common.signals.ISignalCollectionListener;
import com.unity3d.services.ads.gmascar.listeners.IBiddingSignalsListener;
import com.unity3d.services.ads.gmascar.models.BiddingSignals;
import org.json.JSONException;
import org.json.JSONObject;

public class BiddingSignalsHandler
implements ISignalCollectionListener {
    private final boolean isBannerEnabled;
    private final IBiddingSignalsListener listener;

    public BiddingSignalsHandler(boolean bl, IBiddingSignalsListener iBiddingSignalsListener) {
        this.listener = iBiddingSignalsListener;
        this.isBannerEnabled = bl;
    }

    private String getSignalFromJson(JSONObject jSONObject, String string) {
        return jSONObject.optString(string);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private BiddingSignals getSignals(String string) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(string);
            boolean bl = this.isBannerEnabled;
            if (!bl) return new BiddingSignals(this.getSignalFromJson(jSONObject, "gmaScarBiddingRewardedSignal"), this.getSignalFromJson(jSONObject, "gmaScarBiddingInterstitialSignal"));
        }
        catch (JSONException jSONException) {
            return null;
        }
        return new BiddingSignals(this.getSignalFromJson(jSONObject, "gmaScarBiddingRewardedSignal"), this.getSignalFromJson(jSONObject, "gmaScarBiddingInterstitialSignal"), this.getSignalFromJson(jSONObject, "gmaScarBiddingBannerSignal"));
    }

    public void onSignalsCollected(String string) {
        this.listener.onSignalsReady(this.getSignals(string));
    }

    public void onSignalsCollectionFailed(String string) {
        this.listener.onSignalsFailure(string);
    }
}

