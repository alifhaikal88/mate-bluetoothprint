/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.reward;

import com.bytedance.sdk.openadsdk.api.PAGAdListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;

public interface PAGRewardedAdInteractionListener
extends PAGAdListener {
    public void onUserEarnedReward(PAGRewardItem var1);

    public void onUserEarnedRewardFail(int var1, String var2);
}

