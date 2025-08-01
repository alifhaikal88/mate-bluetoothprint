/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAdsBaseOptions
 *  java.lang.String
 */
package com.unity3d.ads;

import com.unity3d.ads.UnityAdsBaseOptions;

public class UnityAdsLoadOptions
extends UnityAdsBaseOptions {
    private String AD_MARKUP = "adMarkup";

    public void setAdMarkup(String string2) {
        this.set(this.AD_MARKUP, string2);
    }
}

