/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.d;

import com.ironsource.environment.c.a;
import com.ironsource.mediationsdk.IronSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007"}, d2={"Lcom/ironsource/mediationsdk/utilities/AdUnitUtils;", "", "()V", "toGlobalDataAdUnit", "Lcom/ironsource/environment/globaldata/GlobalDataConstants$AdUnit;", "adUnit", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class a {
    static {
        new a();
    }

    private a() {
    }

    @JvmStatic
    public static final a.a a(IronSource.AD_UNIT aD_UNIT) {
        Intrinsics.checkNotNullParameter((Object)((Object)aD_UNIT), (String)"adUnit");
        int n2 = a.a[aD_UNIT.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        if (n2 == 5) {
                            return a.a.e;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return a.a.c;
                }
                return a.a.d;
            }
            return a.a.b;
        }
        return a.a.a;
    }

    @Metadata(k=3, mv={1, 7, 1}, xi=48)
    public final class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] arrn = new int[IronSource.AD_UNIT.values().length];
            arrn[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            arrn[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            arrn[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            arrn[IronSource.AD_UNIT.OFFERWALL.ordinal()] = 4;
            arrn[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 5;
            a = arrn;
        }
    }

}

