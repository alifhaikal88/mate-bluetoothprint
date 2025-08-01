/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.reflection.GenericListenerProxy
 *  com.unity3d.services.store.listeners.IPurchasesResponseListener
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.unity3d.services.store.gpbl.proxies;

import com.unity3d.services.core.reflection.GenericListenerProxy;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.listeners.IPurchasesResponseListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PurchasesResponseListenerProxy
extends GenericListenerProxy {
    private static final String onQueryPurchasesResponseMethodName = "onQueryPurchasesResponse";
    private IPurchasesResponseListener _purchasesResponseListener;

    public PurchasesResponseListenerProxy(IPurchasesResponseListener iPurchasesResponseListener) {
        this._purchasesResponseListener = iPurchasesResponseListener;
    }

    public static Class<?> getProxyListenerClass() throws ClassNotFoundException {
        return Class.forName((String)"com.android.billingclient.api.PurchasesResponseListener");
    }

    public Class<?> getProxyClass() throws ClassNotFoundException {
        return PurchasesResponseListenerProxy.getProxyListenerClass();
    }

    public IPurchasesResponseListener getPurchasesResponseListener() {
        return this._purchasesResponseListener;
    }

    public Object invoke(Object object, Method method, Object[] arrobject) throws Throwable {
        if (method.getName().equals((Object)onQueryPurchasesResponseMethodName)) {
            this.onQueryPurchasesResponse(arrobject[0], (List<Object>)((List)arrobject[1]));
            return null;
        }
        return super.invoke(object, method, arrobject);
    }

    public void onQueryPurchasesResponse(Object object, List<Object> list) {
        IPurchasesResponseListener iPurchasesResponseListener;
        ArrayList arrayList;
        BillingResultBridge billingResultBridge = new BillingResultBridge(object);
        if (list != null) {
            arrayList = new ArrayList();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                arrayList.add((Object)new PurchaseBridge(iterator.next()));
            }
        } else {
            arrayList = null;
        }
        if ((iPurchasesResponseListener = this._purchasesResponseListener) != null) {
            iPurchasesResponseListener.onBillingResponse(billingResultBridge, (List)arrayList);
        }
    }
}

