/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.video.bt.module.b.g
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.video.bt.module.b.g;

public interface RewardVideoListener
extends g {
    public void onAdClose(MBridgeIds var1, RewardInfo var2);

    public void onAdShow(MBridgeIds var1);

    public void onEndcardShow(MBridgeIds var1);

    public void onLoadSuccess(MBridgeIds var1);

    public void onShowFail(MBridgeIds var1, String var2);

    public void onVideoAdClicked(MBridgeIds var1);

    public void onVideoComplete(MBridgeIds var1);

    public void onVideoLoadFail(MBridgeIds var1, String var2);

    public void onVideoLoadSuccess(MBridgeIds var1);
}

