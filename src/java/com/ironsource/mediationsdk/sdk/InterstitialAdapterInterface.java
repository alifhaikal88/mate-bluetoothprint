/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.bidding.BiddingDataCallback
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.sdk;

import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.sdk.AdUnitAdapterInterface;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import java.util.Map;
import org.json.JSONObject;

public interface InterstitialAdapterInterface
extends AdUnitAdapterInterface {
    public void collectInterstitialBiddingData(JSONObject var1, JSONObject var2, BiddingDataCallback var3);

    public Map<String, Object> getInterstitialBiddingData(JSONObject var1, JSONObject var2);

    public void initInterstitial(String var1, String var2, JSONObject var3, InterstitialSmashListener var4);

    public void initInterstitialForBidding(String var1, String var2, JSONObject var3, InterstitialSmashListener var4);

    public boolean isInterstitialReady(JSONObject var1);

    public void loadInterstitial(JSONObject var1, JSONObject var2, InterstitialSmashListener var3);

    public void loadInterstitialForBidding(JSONObject var1, JSONObject var2, String var3, InterstitialSmashListener var4);

    public void showInterstitial(JSONObject var1, InterstitialSmashListener var2);
}

