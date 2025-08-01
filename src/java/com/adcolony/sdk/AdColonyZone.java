/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 */
package com.adcolony.sdk;

import com.adcolony.sdk.a;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;

public class AdColonyZone {
    public static final int BANNER = 1;
    public static final int INTERSTITIAL = 0;
    @Deprecated
    public static final int NATIVE = 2;
    private String a;
    private String b;
    private int c = 5;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;

    AdColonyZone(String string) {
        this.a = string;
    }

    private int a(int n2) {
        if (a.d() && !a.b().E() && !a.b().F()) {
            return n2;
        }
        this.b();
        return 0;
    }

    private String a(String string) {
        return this.a(string, "");
    }

    private String a(String string, String string2) {
        if (a.d() && !a.b().E() && !a.b().F()) {
            return string;
        }
        this.b();
        return string2;
    }

    private boolean a(boolean bl) {
        if (a.d() && !a.b().E() && !a.b().F()) {
            return bl;
        }
        this.b();
        return false;
    }

    private void b() {
        new e0.a().a("The AdColonyZone API is not available while AdColony is disabled.").a(e0.h);
    }

    int a() {
        return this.i;
    }

    void a(h0 h02) {
        f1 f12 = h02.a();
        f1 f13 = c0.f(f12, "reward");
        this.b = c0.h(f13, "reward_name");
        this.h = c0.d(f13, "reward_amount");
        this.f = c0.d(f13, "views_per_reward");
        this.e = c0.d(f13, "views_until_reward");
        this.k = c0.b(f12, "rewarded");
        this.c = c0.d(f12, "status");
        this.d = c0.d(f12, "type");
        this.g = c0.d(f12, "play_interval");
        this.a = c0.h(f12, "zone_id");
        int n2 = this.c;
        int n3 = 1;
        if (n2 == n3) {
            n3 = 0;
        }
        this.j = n3;
    }

    void b(int n2) {
        this.i = n2;
    }

    void c(int n2) {
        this.c = n2;
    }

    public int getPlayFrequency() {
        return this.a(this.g);
    }

    public int getRemainingViewsUntilReward() {
        return this.a(this.e);
    }

    public int getRewardAmount() {
        return this.a(this.h);
    }

    public String getRewardName() {
        return this.a(this.b);
    }

    public int getViewsPerReward() {
        return this.a(this.f);
    }

    public String getZoneID() {
        return this.a(this.a);
    }

    public int getZoneType() {
        return this.d;
    }

    public boolean isRewarded() {
        return this.k;
    }

    public boolean isValid() {
        return this.a(this.j);
    }
}

