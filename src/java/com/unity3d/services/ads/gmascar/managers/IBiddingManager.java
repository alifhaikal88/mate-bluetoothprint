/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.IUnityAdsTokenListener
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.gmascar.managers;

import com.unity3d.ads.IUnityAdsTokenListener;

public interface IBiddingManager
extends IUnityAdsTokenListener {
    public String getFormattedToken(String var1);

    public String getTokenIdentifier();
}

