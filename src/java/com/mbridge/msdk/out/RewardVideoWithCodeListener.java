/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.out.RewardVideoListener
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

import com.mbridge.msdk.f.a;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardVideoListener;

public abstract class RewardVideoWithCodeListener
implements RewardVideoListener {
    public void onShowFail(MBridgeIds mBridgeIds, String string) {
        this.onShowFailWithCode(mBridgeIds, 3900, string);
    }

    public abstract void onShowFailWithCode(MBridgeIds var1, int var2, String var3);

    public void onVideoLoadFail(MBridgeIds mBridgeIds, String string) {
        this.onVideoLoadFailWithCode(mBridgeIds, a.a(3000, string), string);
    }

    public abstract void onVideoLoadFailWithCode(MBridgeIds var1, int var2, String var3);
}

