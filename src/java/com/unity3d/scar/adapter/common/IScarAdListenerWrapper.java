/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.scar.adapter.common;

public interface IScarAdListenerWrapper {
    public void onAdClicked();

    public void onAdClosed();

    public void onAdFailedToLoad(int var1, String var2);

    public void onAdLoaded();

    public void onAdOpened();
}

