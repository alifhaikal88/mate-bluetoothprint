/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.mediation.a.a;
import com.applovin.impl.mediation.a.f;
import com.applovin.impl.mediation.a.h;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import java.util.Map;

public class MaxAdapterParametersImpl
implements MaxAdapterInitializationParameters,
MaxAdapterResponseParameters,
MaxAdapterSignalCollectionParameters {
    private String a;
    private Map<String, Object> b;
    private Bundle c;
    private Bundle d;
    private Boolean e;
    private Boolean f;
    private Boolean g;
    private String h;
    private boolean i;
    private String j;
    private String k;
    private long l;
    private MaxAdFormat m;

    private MaxAdapterParametersImpl() {
    }

    static MaxAdapterParametersImpl a(a a2) {
        MaxAdapterParametersImpl maxAdapterParametersImpl = MaxAdapterParametersImpl.a((f)a2);
        maxAdapterParametersImpl.j = a2.x();
        maxAdapterParametersImpl.k = a2.p();
        maxAdapterParametersImpl.l = a2.r();
        return maxAdapterParametersImpl;
    }

    static MaxAdapterParametersImpl a(f f2) {
        MaxAdapterParametersImpl maxAdapterParametersImpl = new MaxAdapterParametersImpl();
        maxAdapterParametersImpl.a = f2.getAdUnitId();
        maxAdapterParametersImpl.e = f2.af();
        maxAdapterParametersImpl.f = f2.ag();
        maxAdapterParametersImpl.g = f2.ah();
        maxAdapterParametersImpl.h = f2.ai();
        maxAdapterParametersImpl.b = f2.ak();
        maxAdapterParametersImpl.c = f2.al();
        maxAdapterParametersImpl.d = f2.am();
        maxAdapterParametersImpl.i = f2.ae();
        return maxAdapterParametersImpl;
    }

    static MaxAdapterParametersImpl a(h h2, String string, MaxAdFormat maxAdFormat) {
        MaxAdapterParametersImpl maxAdapterParametersImpl = MaxAdapterParametersImpl.a(h2);
        maxAdapterParametersImpl.a = string;
        maxAdapterParametersImpl.m = maxAdFormat;
        return maxAdapterParametersImpl;
    }

    @Override
    public MaxAdFormat getAdFormat() {
        return this.m;
    }

    @Override
    public String getAdUnitId() {
        return this.a;
    }

    @Override
    public long getBidExpirationMillis() {
        return this.l;
    }

    @Override
    public String getBidResponse() {
        return this.k;
    }

    @Override
    public String getConsentString() {
        return this.h;
    }

    @Override
    public Bundle getCustomParameters() {
        return this.d;
    }

    @Override
    public Map<String, Object> getLocalExtraParameters() {
        return this.b;
    }

    @Override
    public Bundle getServerParameters() {
        return this.c;
    }

    @Override
    public String getThirdPartyAdPlacementId() {
        return this.j;
    }

    @Override
    public Boolean hasUserConsent() {
        return this.e;
    }

    @Override
    public Boolean isAgeRestrictedUser() {
        return this.f;
    }

    @Override
    public Boolean isDoNotSell() {
        return this.g;
    }

    @Override
    public boolean isTesting() {
        return this.i;
    }
}

