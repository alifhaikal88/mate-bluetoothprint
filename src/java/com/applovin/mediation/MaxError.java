/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.mediation;

import com.applovin.mediation.MaxAdWaterfallInfo;

public interface MaxError {
    @Deprecated
    public String getAdLoadFailureInfo();

    public int getCode();

    public String getMessage();

    public MaxAdWaterfallInfo getWaterfall();
}

