/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.q
 *  com.ironsource.mediationsdk.utils.c
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.adunit.c.a;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.c.a.a;
import com.ironsource.mediationsdk.adunit.c.c.a;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.q;
import com.ironsource.mediationsdk.utils.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0016\u001a\u00020\nH\u00c6\u0003J;\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000eR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e"}, d2={"Lcom/ironsource/mediationsdk/adunit/manager/adManagerData/RewardedVideoAdDataManager;", "Lcom/ironsource/mediationsdk/adunit/manager/adManagerData/AdManagerData;", "userId", "", "providerList", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "configs", "Lcom/ironsource/mediationsdk/model/RewardedVideoConfigurations;", "isManual", "", "(Ljava/lang/String;Ljava/util/List;Lcom/ironsource/mediationsdk/model/RewardedVideoConfigurations;Z)V", "getConfigs", "()Lcom/ironsource/mediationsdk/model/RewardedVideoConfigurations;", "()Z", "getProviderList", "()Ljava/util/List;", "getUserId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class e
extends a {
    private final String e;
    private final List<NetworkSettings> f;
    private final q g;
    private final boolean h;

    /*
     * Enabled aggressive block sorting
     */
    public e(String string, List<? extends NetworkSettings> list, q q2, boolean bl) {
        Intrinsics.checkNotNullParameter((Object)q2, (String)"configs");
        IronSource.AD_UNIT aD_UNIT = IronSource.AD_UNIT.REWARDED_VIDEO;
        c c2 = q2.m;
        Intrinsics.checkNotNullExpressionValue((Object)c2, (String)"configs.rewardedVideoAuctionSettings");
        int n2 = q2.c;
        int n3 = q2.e;
        boolean bl2 = q2.d;
        int n4 = q2.g;
        int n5 = q2.f;
        a.a a2 = bl ? a.a.a : (q2.m.j ? a.a.d : a.a.c);
        a.a a3 = a2;
        com.ironsource.mediationsdk.adunit.c.c.a a4 = new com.ironsource.mediationsdk.adunit.c.c.a(a3, q2.m.i, q2.m.h, -1L);
        super(aD_UNIT, string, list, c2, n2, n3, bl2, n4, n5, a4, q2.h, q2.i, q2.j, q2.k);
        this.e = string;
        this.f = list;
        this.g = q2;
        this.h = bl;
    }

    @Override
    public final String b() {
        return this.e;
    }

    @Override
    public final List<NetworkSettings> c() {
        return this.f;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof e)) {
            return false;
        }
        e e2 = (e)object;
        if (!Intrinsics.areEqual((Object)this.e, (Object)e2.e)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.f, e2.f)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.g, (Object)e2.g)) {
            return false;
        }
        return this.h == e2.h;
    }

    public final int hashCode() {
        String string = this.e;
        int n2 = string == null ? 0 : string.hashCode();
        int n3 = n2 * 31;
        List<NetworkSettings> list = this.f;
        int n4 = list == null ? 0 : list.hashCode();
        int n5 = 31 * (31 * (n3 + n4) + this.g.hashCode());
        int n6 = this.h ? 1 : 0;
        if (n6 != 0) {
            n6 = 1;
        }
        return n5 + n6;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("RewardedVideoAdDataManager(userId=");
        stringBuilder.append(this.e);
        stringBuilder.append(", providerList=");
        stringBuilder.append(this.f);
        stringBuilder.append(", configs=");
        stringBuilder.append((Object)this.g);
        stringBuilder.append(", isManual=");
        stringBuilder.append(this.h);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

