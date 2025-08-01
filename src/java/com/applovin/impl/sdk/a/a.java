/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.applovin.adsession.VerificationScriptResource
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.impl.sdk.a;

import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import java.util.List;

public interface a {
    public String getOpenMeasurementContentUrl();

    public String getOpenMeasurementCustomReferenceData();

    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources();

    public boolean isOpenMeasurementEnabled();
}

