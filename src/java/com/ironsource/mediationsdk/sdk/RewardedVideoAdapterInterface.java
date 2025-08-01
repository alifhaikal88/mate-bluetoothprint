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
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import java.util.Map;
import org.json.JSONObject;

public interface RewardedVideoAdapterInterface
extends AdUnitAdapterInterface {
    public void collectRewardedVideoBiddingData(JSONObject var1, JSONObject var2, BiddingDataCallback var3);

    public Map<String, Object> getRewardedVideoBiddingData(JSONObject var1, JSONObject var2);

    public void initAndLoadRewardedVideo(String var1, String var2, JSONObject var3, JSONObject var4, RewardedVideoSmashListener var5);

    public void initRewardedVideoForDemandOnly(String var1, String var2, JSONObject var3, RewardedVideoSmashListener var4);

    public void initRewardedVideoWithCallback(String var1, String var2, JSONObject var3, RewardedVideoSmashListener var4);

    public boolean isRewardedVideoAvailable(JSONObject var1);

    public void loadRewardedVideo(JSONObject var1, JSONObject var2, RewardedVideoSmashListener var3);

    public void loadRewardedVideoForBidding(JSONObject var1, JSONObject var2, String var3, RewardedVideoSmashListener var4);

    public void loadRewardedVideoForDemandOnly(JSONObject var1, RewardedVideoSmashListener var2);

    public void loadRewardedVideoForDemandOnlyForBidding(JSONObject var1, String var2, RewardedVideoSmashListener var3);

    public void showRewardedVideo(JSONObject var1, RewardedVideoSmashListener var2);
}

