/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.mediation;

import com.applovin.mediation.MaxReward;

public class MaxRewardImpl
implements MaxReward {
    private final String a;
    private final int b;

    private MaxRewardImpl(int n2, String string2) {
        if (n2 >= 0) {
            this.a = string2;
            this.b = n2;
            return;
        }
        throw new IllegalArgumentException("Reward amount must be greater than or equal to 0");
    }

    public static MaxReward create(int n2, String string2) {
        return new MaxRewardImpl(n2, string2);
    }

    public static MaxReward createDefault() {
        return MaxRewardImpl.create(0, "");
    }

    @Override
    public final int getAmount() {
        return this.b;
    }

    @Override
    public final String getLabel() {
        return this.a;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxReward{amount=");
        stringBuilder.append(this.b);
        stringBuilder.append(", label=");
        stringBuilder.append(this.a);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}

