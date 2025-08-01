/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinAdType
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.ad;

import android.os.Bundle;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import java.util.List;
import org.json.JSONObject;

public final class f
extends AppLovinAdImpl {
    private AppLovinAd a;
    private final d b;

    public f(d d2, o o2) {
        super(new JSONObject(), new JSONObject(), b.a, o2);
        this.b = d2;
    }

    private AppLovinAd c() {
        return (AppLovinAd)((Object)this.sdk.Q().c(this.b));
    }

    private String d() {
        d d2 = this.getAdZone();
        if (d2 != null && !d2.e()) {
            return d2.a();
        }
        return null;
    }

    public AppLovinAd a() {
        return this.a;
    }

    public void a(AppLovinAd appLovinAd) {
        this.a = appLovinAd;
    }

    public AppLovinAd b() {
        AppLovinAd appLovinAd = this.a;
        if (appLovinAd != null) {
            return appLovinAd;
        }
        return this.c();
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null && this.getClass() == object.getClass()) {
            AppLovinAd appLovinAd = this.b();
            if (appLovinAd != null) {
                return appLovinAd.equals(object);
            }
            return super.equals(object);
        }
        return false;
    }

    @Override
    public long getAdIdNumber() {
        AppLovinAd appLovinAd = this.b();
        if (appLovinAd != null) {
            return appLovinAd.getAdIdNumber();
        }
        return 0L;
    }

    @Override
    public d getAdZone() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl)this.b();
        if (appLovinAdImpl != null) {
            return appLovinAdImpl.getAdZone();
        }
        return this.b;
    }

    @Override
    public long getCreatedAtMillis() {
        AppLovinAd appLovinAd = this.b();
        if (appLovinAd instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl)appLovinAd).getCreatedAtMillis();
        }
        return 0L;
    }

    public Bundle getDirectDownloadParameters() {
        return null;
    }

    public String getDirectDownloadToken() {
        return null;
    }

    @Override
    public String getOpenMeasurementContentUrl() {
        return null;
    }

    @Override
    public String getOpenMeasurementCustomReferenceData() {
        return null;
    }

    @Override
    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources() {
        return null;
    }

    @Override
    public JSONObject getOriginalFullResponse() {
        AppLovinAd appLovinAd = this.b();
        if (appLovinAd instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl)appLovinAd).getOriginalFullResponse();
        }
        return null;
    }

    @Override
    public AppLovinAdSize getSize() {
        return this.getAdZone().c();
    }

    @Override
    public b getSource() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl)this.b();
        if (appLovinAdImpl != null) {
            return appLovinAdImpl.getSource();
        }
        return b.a;
    }

    @Override
    public AppLovinAdType getType() {
        return this.getAdZone().d();
    }

    @Override
    public String getZoneId() {
        if (this.b.e()) {
            return null;
        }
        return this.b.a();
    }

    @Override
    public int hashCode() {
        AppLovinAd appLovinAd = this.b();
        if (appLovinAd != null) {
            return appLovinAd.hashCode();
        }
        return super.hashCode();
    }

    public boolean isDirectDownloadEnabled() {
        return false;
    }

    @Override
    public boolean isOpenMeasurementEnabled() {
        return false;
    }

    @Override
    public boolean isVideoAd() {
        AppLovinAd appLovinAd = this.b();
        return appLovinAd != null && appLovinAd.isVideoAd();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinAd{ #");
        stringBuilder.append(this.getAdIdNumber());
        stringBuilder.append(", adType=");
        stringBuilder.append((Object)this.getType());
        stringBuilder.append(", adSize=");
        stringBuilder.append((Object)this.getSize());
        stringBuilder.append(", zoneId='");
        stringBuilder.append(this.d());
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

