/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.unity3d.services.store.gpbl;

import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;

public interface IBillingClientStateListener {
    public void onBillingServiceDisconnected();

    public void onBillingSetupFinished(BillingResultBridge var1);
}

