/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.impl.sdk.ad.b
 *  com.applovin.impl.sdk.ad.d
 *  com.applovin.impl.sdk.ad.f
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.sdk.AppLovinAd
 *  com.applovin.sdk.AppLovinAdType
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.ad;

import android.os.Bundle;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.ad.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import org.json.JSONObject;

public abstract class AppLovinAdImpl
extends AppLovinAdBase
implements AppLovinAd {
    private final Bundle a = new Bundle();
    private d b;
    private f c;
    protected final b source;

    protected AppLovinAdImpl(JSONObject jSONObject, JSONObject jSONObject2, b b2, o o2) {
        super(jSONObject, jSONObject2, o2);
        this.source = b2;
    }

    public boolean equals(Object object) {
        AppLovinAd appLovinAd;
        if (object instanceof f && (appLovinAd = ((f)object).b()) != null) {
            object = appLovinAd;
        }
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl)object;
            return this.getAdIdNumber() == appLovinAdImpl.getAdIdNumber();
        }
        return false;
    }

    @Override
    public long getAdIdNumber() {
        return this.getLongFromAdObject("ad_id", -1L);
    }

    public String getAdValue(String string) {
        return this.getAdValue(string, null);
    }

    public String getAdValue(String string, String string2) {
        return JsonUtils.getString((JSONObject)this.getJsonObjectFromAdObject("ad_values", new JSONObject()), (String)string, (String)string2);
    }

    public d getAdZone() {
        d d2;
        d d3 = this.b;
        if (d3 != null) {
            if (d3.c() != null && this.b.d() != null) {
                return this.b;
            }
            if (this.getSize() == null && this.getType() == null) {
                return this.b;
            }
        }
        String string = this.getStringFromFullResponse("zone_id", null);
        this.b = d2 = d.a((AppLovinAdSize)this.getSize(), (AppLovinAdType)this.getType(), (String)string, (boolean)this.getBooleanFromFullResponse("is_bidding", false), (boolean)this.getBooleanFromFullResponse("is_direct_sold", false));
        return d2;
    }

    public f getDummyAd() {
        return this.c;
    }

    public Bundle getMAXAdValues() {
        return this.a;
    }

    public abstract JSONObject getOriginalFullResponse();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String getRawFullResponse() {
        Object object;
        Object object2 = object = this.fullResponseLock;
        synchronized (object2) {
            return this.fullResponse.toString();
        }
    }

    public AppLovinAdSize getSize() {
        return AppLovinAdSize.fromString(this.getStringFromFullResponse("ad_size", null));
    }

    public b getSource() {
        return this.source;
    }

    public AppLovinAdType getType() {
        return AppLovinAdType.fromString((String)this.getStringFromFullResponse("ad_type", null));
    }

    public String getZoneId() {
        if (this.getAdZone().e()) {
            return null;
        }
        return this.getStringFromFullResponse("zone_id", null);
    }

    public boolean hasShown() {
        return this.getBooleanFromAdObject("shown", false);
    }

    public boolean hasVideoUrl() {
        this.sdk.F();
        if (y.a()) {
            this.sdk.F().e("AppLovinAd", "Attempting to invoke hasVideoUrl() from base ad class");
        }
        return false;
    }

    public int hashCode() {
        return (int)this.getAdIdNumber();
    }

    public boolean isVideoAd() {
        if (this.adObject.has("is_video_ad")) {
            return this.getBooleanFromAdObject("is_video_ad", false);
        }
        return this.hasVideoUrl();
    }

    public void setDummyAd(f f2) {
        this.c = f2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void setHasShown(boolean bl) {
        try {
            Object object;
            Object object2 = object = this.adObjectLock;
            // MONITORENTER : object2
        }
        catch (Throwable throwable) {
            return;
        }
        this.adObject.put("shown", bl);
        // MONITOREXIT : object2
    }

    public void setMaxAdValue(String string, Object object) {
        BundleUtils.put(string, object, this.a);
    }

    public boolean shouldCancelHtmlCachingIfShown() {
        return this.getBooleanFromAdObject("chcis", false);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinAd{adIdNumber=");
        stringBuilder.append(this.getAdIdNumber());
        stringBuilder.append(", source=");
        stringBuilder.append((Object)this.getSource());
        stringBuilder.append(", zoneId=\"");
        stringBuilder.append(this.getZoneId());
        stringBuilder.append("\"");
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

