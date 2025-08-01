/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.applovin.mediation.adapter.parameters;

import android.os.Bundle;
import java.util.Map;

public interface MaxAdapterParameters {
    public String getAdUnitId();

    public String getConsentString();

    public Bundle getCustomParameters();

    public Map<String, Object> getLocalExtraParameters();

    public Bundle getServerParameters();

    public Boolean hasUserConsent();

    public Boolean isAgeRestrictedUser();

    public Boolean isDoNotSell();

    public boolean isTesting();
}

