/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.adcolony.sdk;

import com.adcolony.sdk.c0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;

public class AdColonyReward {
    private int a;
    private String b;
    private String c;
    private boolean d;

    AdColonyReward(h0 h02) {
        f1 f12 = h02.a();
        this.a = c0.d(f12, "reward_amount");
        this.b = c0.h(f12, "reward_name");
        this.d = c0.b(f12, "success");
        this.c = c0.h(f12, "zone_id");
    }

    public int getRewardAmount() {
        return this.a;
    }

    public String getRewardName() {
        return this.b;
    }

    public String getZoneID() {
        return this.c;
    }

    public boolean success() {
        return this.d;
    }
}

