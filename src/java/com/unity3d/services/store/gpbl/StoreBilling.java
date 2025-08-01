/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.services.store.gpbl.BillingResultResponseCode
 *  com.unity3d.services.store.gpbl.IBillingClientStateListener
 *  com.unity3d.services.store.gpbl.bridges.SkuDetailsParamsBridge
 *  com.unity3d.services.store.gpbl.bridges.SkuDetailsParamsBridge$BuilderBridge
 *  com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientBuilderFactory
 *  com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClient
 *  com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClientBuilderBridge
 *  com.unity3d.services.store.gpbl.proxies.PurchaseHistoryResponseListenerProxy
 *  com.unity3d.services.store.gpbl.proxies.PurchaseUpdatedListenerProxy
 *  com.unity3d.services.store.gpbl.proxies.PurchasesResponseListenerProxy
 *  com.unity3d.services.store.gpbl.proxies.SkuDetailsResponseListenerProxy
 *  com.unity3d.services.store.listeners.IPurchaseHistoryResponseListener
 *  com.unity3d.services.store.listeners.IPurchaseUpdatedResponseListener
 *  com.unity3d.services.store.listeners.IPurchasesResponseListener
 *  com.unity3d.services.store.listeners.ISkuDetailsResponseListener
 *  java.lang.ClassNotFoundException
 *  java.lang.IllegalAccessException
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.InvocationTargetException
 *  java.util.ArrayList
 *  java.util.List
 */
package com.unity3d.services.store.gpbl;

import android.content.Context;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.IBillingClientStateListener;
import com.unity3d.services.store.gpbl.bridges.SkuDetailsParamsBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientBuilderFactory;
import com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClient;
import com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClientBuilderBridge;
import com.unity3d.services.store.gpbl.proxies.BillingClientStateListenerProxy;
import com.unity3d.services.store.gpbl.proxies.PurchaseHistoryResponseListenerProxy;
import com.unity3d.services.store.gpbl.proxies.PurchaseUpdatedListenerProxy;
import com.unity3d.services.store.gpbl.proxies.PurchasesResponseListenerProxy;
import com.unity3d.services.store.gpbl.proxies.SkuDetailsResponseListenerProxy;
import com.unity3d.services.store.listeners.IPurchaseHistoryResponseListener;
import com.unity3d.services.store.listeners.IPurchaseUpdatedResponseListener;
import com.unity3d.services.store.listeners.IPurchasesResponseListener;
import com.unity3d.services.store.listeners.ISkuDetailsResponseListener;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

public class StoreBilling {
    private final IBillingClient _billingClientBridge;

    public StoreBilling(Context context, IPurchaseUpdatedResponseListener iPurchaseUpdatedResponseListener) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        this._billingClientBridge = BillingClientBuilderFactory.getBillingClientBuilder((Context)context).setListener(new PurchaseUpdatedListenerProxy(iPurchaseUpdatedResponseListener)).enablePendingPurchases().build();
    }

    public void getPurchaseHistory(String string, int n, IPurchaseHistoryResponseListener iPurchaseHistoryResponseListener) throws ClassNotFoundException {
        this._billingClientBridge.queryPurchaseHistoryAsync(string, new PurchaseHistoryResponseListenerProxy(iPurchaseHistoryResponseListener, n));
    }

    public void getPurchases(String string, IPurchasesResponseListener iPurchasesResponseListener) throws ClassNotFoundException {
        this._billingClientBridge.queryPurchasesAsync(string, new PurchasesResponseListenerProxy(iPurchasesResponseListener));
    }

    public void getSkuDetails(String string, ArrayList<String> arrayList, ISkuDetailsResponseListener iSkuDetailsResponseListener) throws ClassNotFoundException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        SkuDetailsParamsBridge skuDetailsParamsBridge = SkuDetailsParamsBridge.newBuilder().setSkuList(arrayList).setType(string).build();
        this._billingClientBridge.querySkuDetailsAsync(skuDetailsParamsBridge, new SkuDetailsResponseListenerProxy(iSkuDetailsResponseListener));
    }

    public void initialize(IBillingClientStateListener iBillingClientStateListener) throws ClassNotFoundException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        this._billingClientBridge.startConnection(new BillingClientStateListenerProxy(iBillingClientStateListener));
    }

    public int isFeatureSupported(String string) {
        boolean bl;
        if (string.equals((Object)"inapp")) {
            bl = this._billingClientBridge.isReady();
        } else {
            if (string.equals((Object)"subs")) {
                string = "subscriptions";
            }
            bl = this._billingClientBridge.isFeatureSupported(string) == BillingResultResponseCode.OK;
        }
        if (bl) {
            return 0;
        }
        return -1;
    }
}

