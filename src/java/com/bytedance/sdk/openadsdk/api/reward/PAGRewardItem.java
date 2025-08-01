/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.reward;

public class PAGRewardItem {
    private final int a;
    private final String b;

    public PAGRewardItem(int n2, String string) {
        this.a = n2;
        this.b = string;
    }

    public int getRewardAmount() {
        return this.a;
    }

    public String getRewardName() {
        return this.b;
    }
}

