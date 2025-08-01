/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.mbbid.common.a.b
 *  com.mbridge.msdk.mbbid.common.b
 *  com.mbridge.msdk.mbbid.out.AdvancedNativeBidRequestParams
 *  com.mbridge.msdk.mbbid.out.BannerBidRequestParams
 *  com.mbridge.msdk.mbbid.out.BidListennning
 *  com.mbridge.msdk.mbbid.out.CommonBidRequestParams
 *  com.mbridge.msdk.mbbid.out.SplashBidRequestParams
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.mbridge.msdk.mbbid.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.mbbid.common.b;
import com.mbridge.msdk.mbbid.out.AdvancedNativeBidRequestParams;
import com.mbridge.msdk.mbbid.out.BannerBidRequestParams;
import com.mbridge.msdk.mbbid.out.BidListennning;
import com.mbridge.msdk.mbbid.out.CommonBidRequestParams;
import com.mbridge.msdk.mbbid.out.SplashBidRequestParams;
import java.util.Map;

public class BidManager {
    private com.mbridge.msdk.mbbid.common.a.b a;
    private BidListennning b;
    private boolean c;

    public <T extends CommonBidRequestParams> BidManager(T t2) {
        String string2 = "";
        String string3 = t2 == null ? string2 : t2.getmPlacementId();
        String string4 = t2 == null ? string2 : t2.getmUnitId();
        if (t2 != null) {
            string2 = t2.getmFloorPrice();
        }
        this(string3, string4, string2);
        if (t2 instanceof BannerBidRequestParams) {
            com.mbridge.msdk.mbbid.common.a.b b2 = this.a;
            BannerBidRequestParams bannerBidRequestParams = (BannerBidRequestParams)t2;
            b2.a((long)bannerBidRequestParams.getHeight());
            this.a.b((long)bannerBidRequestParams.getWidth());
            this.a.b(296);
            if (t2 instanceof SplashBidRequestParams) {
                com.mbridge.msdk.mbbid.common.a.b b3 = this.a;
                SplashBidRequestParams splashBidRequestParams = (SplashBidRequestParams)t2;
                b3.a(splashBidRequestParams.a());
                this.a.a(splashBidRequestParams.getOrientation());
                this.a.b(297);
                return;
            }
        } else if (t2 instanceof AdvancedNativeBidRequestParams) {
            com.mbridge.msdk.mbbid.common.a.b b4 = this.a;
            AdvancedNativeBidRequestParams advancedNativeBidRequestParams = (AdvancedNativeBidRequestParams)t2;
            b4.a((long)advancedNativeBidRequestParams.getHeight());
            this.a.b((long)advancedNativeBidRequestParams.getWidth());
            this.a.b(298);
        }
    }

    public BidManager(String string2, String string3) {
        this(string2, string3, "0");
    }

    public BidManager(String string2, String string3, String string4) {
        this.c = false;
        this.a = new com.mbridge.msdk.mbbid.common.a.b(string2, string3, string4);
    }

    public static String getBuyerUid(Context context) {
        return b.a((Context)context, (String)"");
    }

    public static String getBuyerUid(Context context, String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            string2 = "";
        }
        return b.a((Context)context, (String)string2);
    }

    public static String getBuyerUid(Context context, Map<String, String> map) {
        return b.a((Context)context, map);
    }

    public void bid() {
        com.mbridge.msdk.mbbid.common.a.b b2 = this.a;
        if (b2 != null) {
            b2.b(this.c);
            return;
        }
        BidListennning bidListennning = this.b;
        if (bidListennning != null) {
            bidListennning.onFailed("you need init the class :BidManager");
        }
    }

    public void setBidListener(BidListennning bidListennning) {
        this.b = bidListennning;
        com.mbridge.msdk.mbbid.common.a.b b2 = this.a;
        if (b2 != null) {
            b2.a(bidListennning);
        }
    }

    public void setRewardPlus(boolean bl) {
        this.c = bl;
    }
}

