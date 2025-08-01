/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.system.NoProGuard
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.out;

import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;

public class RewardInfo
implements NoProGuard,
Serializable {
    private boolean isCompleteView;
    private int rewardAlertStatus;
    private String rewardAmount;
    private String rewardName;

    public RewardInfo(boolean bl, int n2) {
        this.isCompleteView = bl;
        this.rewardAlertStatus = n2;
    }

    public RewardInfo(boolean bl, String string, String string2) {
        this.isCompleteView = bl;
        this.rewardName = string;
        this.rewardAmount = string2;
    }

    public RewardInfo(boolean bl, String string, String string2, int n2) {
        this.isCompleteView = bl;
        this.rewardName = string;
        this.rewardAmount = string2;
        this.rewardAlertStatus = n2;
    }

    public int getRewardAlertStatus() {
        return this.rewardAlertStatus;
    }

    public String getRewardAmount() {
        return this.rewardAmount;
    }

    public String getRewardName() {
        return this.rewardName;
    }

    public boolean isCompleteView() {
        return this.isCompleteView;
    }

    public void setCompleteView(boolean bl) {
        this.isCompleteView = bl;
    }

    public void setRewardAlertStatus(int n2) {
        this.rewardAlertStatus = n2;
    }

    public void setRewardAmount(String string) {
        this.rewardAmount = string;
    }

    public void setRewardName(String string) {
        this.rewardName = string;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RewardInfo{isCompleteView=");
        stringBuilder.append(this.isCompleteView);
        stringBuilder.append(", rewardName='");
        stringBuilder.append(this.rewardName);
        stringBuilder.append('\'');
        stringBuilder.append(", rewardAmount='");
        stringBuilder.append(this.rewardAmount);
        stringBuilder.append('\'');
        stringBuilder.append(", rewardAlertStatus=");
        stringBuilder.append(this.rewardAlertStatus);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

