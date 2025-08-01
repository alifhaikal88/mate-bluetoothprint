/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.h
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
import com.ironsource.mediationsdk.model.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\bH\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001b"}, d2={"Lcom/ironsource/mediationsdk/adunit/manager/adManagerData/InterstitialAdManagerData;", "Lcom/ironsource/mediationsdk/adunit/manager/adManagerData/AdManagerData;", "userId", "", "providerList", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "configs", "Lcom/ironsource/mediationsdk/model/InterstitialConfigurations;", "(Ljava/lang/String;Ljava/util/List;Lcom/ironsource/mediationsdk/model/InterstitialConfigurations;)V", "getConfigs", "()Lcom/ironsource/mediationsdk/model/InterstitialConfigurations;", "getProviderList", "()Ljava/util/List;", "getUserId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class c
extends a {
    private final String e;
    private final List<NetworkSettings> f;
    private final h g;

    public c(String string, List<? extends NetworkSettings> list, h h2) {
        Intrinsics.checkNotNullParameter((Object)h2, (String)"configs");
        IronSource.AD_UNIT aD_UNIT = IronSource.AD_UNIT.INTERSTITIAL;
        com.ironsource.mediationsdk.utils.c c2 = h2.g;
        Intrinsics.checkNotNullExpressionValue((Object)c2, (String)"configs.interstitialAuctionSettings");
        int n2 = h2.c;
        int n3 = h2.e;
        boolean bl = h2.d;
        int n4 = h2.f;
        com.ironsource.mediationsdk.adunit.c.c.a a2 = new com.ironsource.mediationsdk.adunit.c.c.a(a.a.a, h2.g.i, h2.g.h, -1L);
        super(aD_UNIT, string, list, c2, n2, n3, bl, n4, -1, a2, h2.i, h2.j, h2.k, h2.l);
        this.e = string;
        this.f = list;
        this.g = h2;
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
        if (!(object instanceof c)) {
            return false;
        }
        c c2 = (c)object;
        if (!Intrinsics.areEqual((Object)this.e, (Object)c2.e)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.f, c2.f)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.g, (Object)c2.g);
    }

    public final int hashCode() {
        String string = this.e;
        int n2 = string == null ? 0 : string.hashCode();
        int n3 = n2 * 31;
        List<NetworkSettings> list = this.f;
        int n4 = list == null ? 0 : list.hashCode();
        return 31 * (n3 + n4) + this.g.hashCode();
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("InterstitialAdManagerData(userId=");
        stringBuilder.append(this.e);
        stringBuilder.append(", providerList=");
        stringBuilder.append(this.f);
        stringBuilder.append(", configs=");
        stringBuilder.append((Object)this.g);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

