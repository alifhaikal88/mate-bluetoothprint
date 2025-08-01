/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.api.f.b
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.f.b;
import com.bytedance.sdk.component.utils.l;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class AdSlot {
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_OPEN_AD = 3;
    public static final int TYPE_REWARD_VIDEO = 7;
    private Map<String, Object> A;
    private String a;
    private int b;
    private int c;
    private float d;
    private float e;
    private int f;
    private boolean g;
    private String h;
    private int i;
    private String j;
    private String k;
    private int l;
    private boolean m = true;
    private boolean n = false;
    private String o;
    private String p;
    private String q;
    private String r;
    private String s;
    private int t = 0;
    private int u = 0;
    private int v = 0;
    private int w;
    private JSONArray x;
    private Bundle y;
    private String z;

    private AdSlot() {
    }

    public static int getPosition(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3 && n2 != 4 && n2 != 7 && n2 != 8) {
                    return 3;
                }
                return 5;
            }
            return 4;
        }
        return 2;
    }

    public static AdSlot getSlot(JSONObject jSONObject) {
        Builder builder;
        if (jSONObject == null) {
            return null;
        }
        builder = new Builder();
        try {
            int n2 = jSONObject.optInt("mImgAcceptedWidth", 640);
            int n3 = jSONObject.optInt("mImgAcceptedHeight", 320);
            double d2 = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0);
            double d3 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0);
            builder.setCodeId(jSONObject.optString("mCodeId", null));
            builder.setAdCount(jSONObject.optInt("mAdCount", 1));
            builder.setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay"));
            builder.setImageAcceptedSize(n2, n3);
            builder.setExpressViewAcceptedSize(Double.valueOf((double)d2).floatValue(), Double.valueOf((double)d3).floatValue());
            builder.setSupportDeepLink(jSONObject.optBoolean("mSupportDeepLink", false));
            builder.setRewardName(jSONObject.optString("mRewardName", null));
            builder.setRewardAmount(jSONObject.optInt("mRewardAmount"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra", null));
            builder.setUserID(jSONObject.optString("mUserID", null));
            builder.setNativeAdType(jSONObject.optInt("mNativeAdType"));
            builder.isExpressAd(jSONObject.optBoolean("mIsExpressAd"));
            builder.withBid(jSONObject.optString("mBidAdm"));
            builder.setAdId(jSONObject.optString("mAdId"));
            builder.setCreativeId(jSONObject.optString("mCreativeId"));
            builder.setExt(jSONObject.optString("mExt"));
            builder.setMediaExtra(jSONObject.optString("mMediaExtra"));
        }
        catch (Exception exception) {}
        AdSlot adSlot = builder.build();
        adSlot.setDurationSlotType(jSONObject.optInt("mDurationSlotType"));
        return adSlot;
    }

    public int getAdCount() {
        return this.f;
    }

    public String getAdId() {
        return this.p;
    }

    public String getBidAdm() {
        return this.o;
    }

    public JSONArray getBiddingTokens() {
        return this.x;
    }

    public String getCodeId() {
        return this.a;
    }

    public String getCreativeId() {
        return this.q;
    }

    public int getDurationSlotType() {
        return this.w;
    }

    public float getExpressViewAcceptedHeight() {
        return this.e;
    }

    public float getExpressViewAcceptedWidth() {
        return this.d;
    }

    public String getExt() {
        return this.r;
    }

    public int getImgAcceptedHeight() {
        return this.c;
    }

    public int getImgAcceptedWidth() {
        return this.b;
    }

    public int getIsRotateBanner() {
        return this.t;
    }

    public String getLinkId() {
        return this.z;
    }

    public String getMediaExtra() {
        return this.j;
    }

    public int getNativeAdType() {
        return this.l;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.y;
    }

    public Map<String, Object> getRequestExtraMap() {
        return this.A;
    }

    @Deprecated
    public int getRewardAmount() {
        return this.i;
    }

    @Deprecated
    public String getRewardName() {
        return this.h;
    }

    public int getRotateOrder() {
        return this.v;
    }

    public int getRotateTime() {
        return this.u;
    }

    public String getUserData() {
        return this.s;
    }

    public String getUserID() {
        return this.k;
    }

    public boolean isAutoPlay() {
        return this.m;
    }

    public boolean isExpressAd() {
        return this.n;
    }

    public boolean isSupportDeepLink() {
        return this.g;
    }

    public void setAdCount(int n2) {
        this.f = n2;
    }

    public void setBiddingTokens(JSONArray jSONArray) {
        this.x = jSONArray;
    }

    public void setDurationSlotType(int n2) {
        this.w = n2;
    }

    public void setIsRotateBanner(int n2) {
        this.t = n2;
    }

    public void setNativeAdType(int n2) {
        this.l = n2;
    }

    public void setRotateOrder(int n2) {
        this.v = n2;
    }

    public void setRotateTime(int n2) {
        this.u = n2;
    }

    public void setUserData(String string) {
        this.s = string;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", (Object)this.a);
            jSONObject.put("mAdCount", this.f);
            jSONObject.put("mIsAutoPlay", this.m);
            jSONObject.put("mImgAcceptedWidth", this.b);
            jSONObject.put("mImgAcceptedHeight", this.c);
            jSONObject.put("mExpressViewAcceptedWidth", (double)this.d);
            jSONObject.put("mExpressViewAcceptedHeight", (double)this.e);
            jSONObject.put("mSupportDeepLink", this.g);
            jSONObject.put("mRewardName", (Object)this.h);
            jSONObject.put("mRewardAmount", this.i);
            jSONObject.put("mMediaExtra", (Object)this.j);
            jSONObject.put("mUserID", (Object)this.k);
            jSONObject.put("mNativeAdType", this.l);
            jSONObject.put("mIsExpressAd", this.n);
            jSONObject.put("mAdId", (Object)this.p);
            jSONObject.put("mCreativeId", (Object)this.q);
            jSONObject.put("mExt", (Object)this.r);
            jSONObject.put("mBidAdm", (Object)this.o);
            jSONObject.put("mUserData", (Object)this.s);
            jSONObject.put("mDurationSlotType", this.w);
        }
        catch (Exception exception) {}
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }

    public static class Builder {
        private String a;
        private int b = 640;
        private int c = 320;
        private final boolean d = true;
        private int e = 1;
        private final String f = "";
        private final int g = 0;
        private String h;
        private String i = "defaultUser";
        private int j;
        private float k;
        private float l;
        private boolean m;
        private String n;
        private String o;
        private String p;
        private String q;
        private String r;
        private boolean s = true;
        private Map<String, Object> t = null;
        private Bundle u;
        private String v;
        private int w;

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.a = this.a;
            adSlot.f = this.e;
            adSlot.g = true;
            adSlot.b = this.b;
            adSlot.c = this.c;
            float f2 = this.k;
            if (f2 <= 0.0f) {
                adSlot.d = (float)this.b;
                adSlot.e = (float)this.c;
            } else {
                adSlot.d = f2;
                adSlot.e = this.l;
            }
            adSlot.h = "";
            adSlot.i = 0;
            adSlot.j = this.h;
            adSlot.k = this.i;
            adSlot.l = this.j;
            adSlot.m = this.s;
            adSlot.n = this.m;
            adSlot.o = this.n;
            adSlot.p = this.o;
            adSlot.q = this.p;
            adSlot.r = this.q;
            adSlot.s = this.r;
            adSlot.A = this.t;
            Bundle bundle = this.u;
            if (bundle == null) {
                bundle = new Bundle();
            }
            adSlot.y = bundle;
            adSlot.z = this.v;
            adSlot.w = this.w;
            return adSlot;
        }

        public Builder isExpressAd(boolean bl) {
            this.m = bl;
            return this;
        }

        public Builder setAdCount(int n2) {
            if (n2 <= 0) {
                n2 = 1;
                l.c("TT_AD_SDK", "setAdCount: adCount must greater than 0 ");
            }
            if (n2 > 20) {
                l.c("TT_AD_SDK", "setAdCount: adCount must less than or equal to 20 ");
                n2 = 20;
            }
            this.e = n2;
            return this;
        }

        public Builder setAdId(String string) {
            this.o = string;
            return this;
        }

        public Builder setCodeId(String string) {
            this.a = string;
            return this;
        }

        public Builder setCreativeId(String string) {
            this.p = string;
            return this;
        }

        public Builder setDurationSlotType(int n2) {
            this.w = n2;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f2, float f3) {
            this.k = f2;
            this.l = f3;
            return this;
        }

        public Builder setExt(String string) {
            this.q = string;
            return this;
        }

        public Builder setImageAcceptedSize(int n2, int n3) {
            this.b = n2;
            this.c = n3;
            return this;
        }

        public Builder setIsAutoPlay(boolean bl) {
            this.s = bl;
            return this;
        }

        public Builder setLinkId(String string) {
            this.v = string;
            return this;
        }

        public Builder setMediaExtra(String string) {
            this.h = string;
            return this;
        }

        public Builder setNativeAdType(int n2) {
            this.j = n2;
            return this;
        }

        public Builder setNetworkExtrasBundle(Bundle bundle) {
            this.u = bundle;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> map) {
            this.t = map;
            return this;
        }

        @Deprecated
        public Builder setRewardAmount(int n2) {
            return this;
        }

        @Deprecated
        public Builder setRewardName(String string) {
            return this;
        }

        @Deprecated
        public Builder setSupportDeepLink(boolean bl) {
            return this;
        }

        public Builder setUserData(String string) {
            this.r = string;
            return this;
        }

        public Builder setUserID(String string) {
            this.i = string;
            return this;
        }

        public Builder withBid(String string) {
            if (TextUtils.isEmpty((CharSequence)string)) {
                return this;
            }
            if (l.d()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("AdSlot -> bidAdm=");
                stringBuilder.append(b.a((String)string));
                l.c("bidding", stringBuilder.toString());
            }
            this.n = string;
            return this;
        }
    }

}

