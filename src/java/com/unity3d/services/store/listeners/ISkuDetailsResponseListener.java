/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.List
 */
package com.unity3d.services.store.listeners;

import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.SkuDetailsBridge;
import com.unity3d.services.store.listeners.IBillingDataResponseListener;
import java.util.List;

public interface ISkuDetailsResponseListener
extends IBillingDataResponseListener<SkuDetailsBridge> {
    @Override
    public void onBillingResponse(BillingResultBridge var1, List<SkuDetailsBridge> var2);
}

