/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.services.store.listeners.IPurchasesResponseListener
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.IllegalAccessException
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.InvocationTargetException
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.unity3d.services.store.gpbl.bridges.billingclient.v3;

import android.content.Context;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.gpbl.bridges.PurchasesResultBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClient;
import com.unity3d.services.store.gpbl.bridges.billingclient.common.BillingClientBridgeCommon;
import com.unity3d.services.store.gpbl.bridges.billingclient.common.BillingClientBuilderBridgeCommon;
import com.unity3d.services.store.gpbl.proxies.PurchasesResponseListenerProxy;
import com.unity3d.services.store.listeners.IPurchasesResponseListener;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BillingClientBridge
extends BillingClientBridgeCommon {
    private static final String queryPurchasesMethodName = "queryPurchases";

    public BillingClientBridge(Object object) throws ClassNotFoundException {
        super(object, (Map<String, Class<?>[]>)new HashMap<String, Class<?>[]>(){
            {
                this.put((Object)BillingClientBridge.queryPurchasesMethodName, (Object)new Class[]{String.class});
            }
        });
    }

    public static BuilderBridge newBuilder(Context context) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException, ClassNotFoundException {
        return new BuilderBridge(BillingClientBridge.callNonVoidStaticMethod("newBuilder", new Object[]{context}));
    }

    @Override
    public void queryPurchasesAsync(String string2, PurchasesResponseListenerProxy purchasesResponseListenerProxy) {
        PurchasesResultBridge purchasesResultBridge = new PurchasesResultBridge(this.callNonVoidMethod(queryPurchasesMethodName, this._billingClientInternalInstance, string2));
        purchasesResponseListenerProxy.getPurchasesResponseListener().onBillingResponse(purchasesResultBridge.getBillingResult(), purchasesResultBridge.getPurchasesList());
    }

    public static class BuilderBridge
    extends BillingClientBuilderBridgeCommon {
        public BuilderBridge(Object object) throws ClassNotFoundException {
            super(object);
        }

        @Override
        public IBillingClient build() throws ClassNotFoundException {
            return new BillingClientBridge(this.callNonVoidMethod("build", this._billingClientBuilderInternalInstance, new Object[0]));
        }
    }

}

