/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.api.model.PAGErrorModel
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
 *  com.bytedance.sdk.openadsdk.apiImpl.d.a
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.d.a;

public class i
implements a {
    private final PAGRewardedAdInteractionListener a;
    private final PAGRewardedAdInteractionCallback b;

    public i(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.b = pAGRewardedAdInteractionCallback;
        this.a = null;
    }

    public i(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.a = pAGRewardedAdInteractionListener;
        this.b = null;
    }

    public void a() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.a;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdShowed();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.b;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdShowed();
        }
    }

    public void a(boolean bl, int n2, String string, int n3, String string2) {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.a;
        if (pAGRewardedAdInteractionListener != null) {
            if (bl) {
                pAGRewardedAdInteractionListener.onUserEarnedReward(new PAGRewardItem(n2, string));
                return;
            }
            pAGRewardedAdInteractionListener.onUserEarnedRewardFail(n3, string2);
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.b;
        if (pAGRewardedAdInteractionCallback != null) {
            if (bl) {
                pAGRewardedAdInteractionCallback.onUserEarnedReward(new PAGRewardItem(n2, string));
                return;
            }
            pAGRewardedAdInteractionCallback.onUserEarnedRewardFail(new PAGErrorModel(n3, string2));
        }
    }

    public void b() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.a;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdClicked();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.b;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdClicked();
        }
    }

    public void c() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.a;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdDismissed();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.b;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdDismissed();
        }
    }
}

