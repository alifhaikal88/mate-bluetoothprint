/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.store.gpbl.bridges.SkuDetailsParamsBridge
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.store.gpbl.bridges.billingclient;

import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.bridges.SkuDetailsParamsBridge;
import com.unity3d.services.store.gpbl.proxies.BillingClientStateListenerProxy;
import com.unity3d.services.store.gpbl.proxies.PurchaseHistoryResponseListenerProxy;
import com.unity3d.services.store.gpbl.proxies.PurchasesResponseListenerProxy;
import com.unity3d.services.store.gpbl.proxies.SkuDetailsResponseListenerProxy;

public interface IBillingClient {
    public BillingResultResponseCode isFeatureSupported(String var1);

    public boolean isReady();

    public void queryPurchaseHistoryAsync(String var1, PurchaseHistoryResponseListenerProxy var2) throws ClassNotFoundException;

    public void queryPurchasesAsync(String var1, PurchasesResponseListenerProxy var2) throws ClassNotFoundException;

    public void querySkuDetailsAsync(SkuDetailsParamsBridge var1, SkuDetailsResponseListenerProxy var2) throws ClassNotFoundException;

    public void startConnection(BillingClientStateListenerProxy var1) throws ClassNotFoundException;
}

