/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.mediation.MaxAd
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.mediation;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxNetworkResponseInfo;
import java.util.List;

public interface MaxAdWaterfallInfo {
    public long getLatencyMillis();

    public MaxAd getLoadedAd();

    public String getName();

    public List<MaxNetworkResponseInfo> getNetworkResponses();

    public String getTestName();
}

