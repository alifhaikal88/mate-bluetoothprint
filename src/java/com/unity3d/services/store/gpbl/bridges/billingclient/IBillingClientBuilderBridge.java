/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClient
 *  java.lang.ClassNotFoundException
 *  java.lang.IllegalAccessException
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.reflect.InvocationTargetException
 */
package com.unity3d.services.store.gpbl.bridges.billingclient;

import com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClient;
import com.unity3d.services.store.gpbl.proxies.PurchaseUpdatedListenerProxy;
import java.lang.reflect.InvocationTargetException;

public interface IBillingClientBuilderBridge {
    public IBillingClient build() throws ClassNotFoundException;

    public IBillingClientBuilderBridge enablePendingPurchases();

    public IBillingClientBuilderBridge setListener(PurchaseUpdatedListenerProxy var1) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException;
}

