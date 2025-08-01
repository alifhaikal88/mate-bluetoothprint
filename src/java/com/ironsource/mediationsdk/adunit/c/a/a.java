/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.adunit.c.c.a
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.utils.c
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.adunit.c.a;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.c;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001e\b\u0016\u0018\u0000 32\u00020\u0001:\u00013B\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0019J\u0010\u00100\u001a\u0004\u0018\u00010\b2\u0006\u00101\u001a\u00020\u0005J\u0006\u00102\u001a\u00020\u000fR\u0011\u0010\u0011\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0014\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0017\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0018\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001f\u00a8\u00064"}, d2={"Lcom/ironsource/mediationsdk/adunit/manager/adManagerData/AdManagerData;", "", "adUnit", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "userId", "", "providerList", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "auctionSettings", "Lcom/ironsource/mediationsdk/utils/AuctionSettings;", "maxSmashesToLoad", "", "smashLoadTimeout", "advancedLoading", "", "delayLoadFailure", "adExpirationInMinutes", "loadingData", "Lcom/ironsource/mediationsdk/adunit/manager/loading/AdUnitLoadingData;", "collectBiddingDataAsyncEnabled", "collectBiddingDataTimeout", "", "providersParallelInit", "waitUntilAllProvidersFinishInit", "(Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;Ljava/lang/String;Ljava/util/List;Lcom/ironsource/mediationsdk/utils/AuctionSettings;IIZIILcom/ironsource/mediationsdk/adunit/manager/loading/AdUnitLoadingData;ZJZZ)V", "getAdExpirationInMinutes", "()I", "getAdUnit", "()Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "getAdvancedLoading", "()Z", "getAuctionSettings", "()Lcom/ironsource/mediationsdk/utils/AuctionSettings;", "getCollectBiddingDataAsyncEnabled", "getCollectBiddingDataTimeout", "()J", "getDelayLoadFailure", "getLoadingData", "()Lcom/ironsource/mediationsdk/adunit/manager/loading/AdUnitLoadingData;", "getMaxSmashesToLoad", "getProviderList", "()Ljava/util/List;", "getProvidersParallelInit", "getSmashLoadTimeout", "getUserId", "()Ljava/lang/String;", "getWaitUntilAllProvidersFinishInit", "getProviderSettings", "instanceName", "isAuctionEnabled", "Companion", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public class a {
    public final IronSource.AD_UNIT a;
    public final int b;
    public final int c;
    public final boolean d;
    private final String e;
    private final List<NetworkSettings> f;
    private final c g;
    private final int h;
    private final int i;
    private final com.ironsource.mediationsdk.adunit.c.c.a j;
    private final boolean k;
    private final long l;
    private final boolean m;
    private final boolean n;

    static {
        new a(0);
    }

    public a(IronSource.AD_UNIT aD_UNIT, String string, List<? extends NetworkSettings> list, c c2, int n2, int n3, boolean bl, int n4, int n5, com.ironsource.mediationsdk.adunit.c.c.a a2, boolean bl2, long l2, boolean bl3, boolean bl4) {
        Intrinsics.checkNotNullParameter((Object)((Object)aD_UNIT), (String)"adUnit");
        Intrinsics.checkNotNullParameter((Object)c2, (String)"auctionSettings");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"loadingData");
        this.a = aD_UNIT;
        this.e = string;
        this.f = list;
        this.g = c2;
        this.b = n2;
        this.c = n3;
        this.d = bl;
        this.h = n4;
        this.i = n5;
        this.j = a2;
        this.k = bl2;
        this.l = l2;
        this.m = bl3;
        this.n = bl4;
    }

    public final IronSource.AD_UNIT a() {
        return this.a;
    }

    public final NetworkSettings a(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"instanceName");
        List<NetworkSettings> list = this.c();
        NetworkSettings networkSettings = null;
        if (list != null) {
            Object object;
            block2 : {
                Object object2;
                Iterator iterator = ((Iterable)list).iterator();
                do {
                    boolean bl = iterator.hasNext();
                    object = null;
                    if (!bl) break block2;
                } while (!((NetworkSettings)(object2 = iterator.next())).getProviderInstanceName().equals((Object)string));
                object = object2;
            }
            networkSettings = (NetworkSettings)object;
        }
        return networkSettings;
    }

    public String b() {
        return this.e;
    }

    public List<NetworkSettings> c() {
        return this.f;
    }

    public final c d() {
        return this.g;
    }

    public final int e() {
        return this.c;
    }

    public final int f() {
        return this.h;
    }

    public final int g() {
        return this.i;
    }

    public final com.ironsource.mediationsdk.adunit.c.c.a h() {
        return this.j;
    }

    public final boolean i() {
        return this.k;
    }

    public final long j() {
        return this.l;
    }

    public final boolean k() {
        return this.m;
    }

    public final boolean l() {
        return this.n;
    }

    public final boolean m() {
        return this.g.c > 0;
    }

    @Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/ironsource/mediationsdk/adunit/manager/adManagerData/AdManagerData$Companion;", "", "()V", "DISABLED", "", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte by) {
            this();
        }
    }

}

