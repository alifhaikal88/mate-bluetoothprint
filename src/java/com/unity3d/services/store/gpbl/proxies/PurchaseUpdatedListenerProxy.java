/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.reflection.GenericListenerProxy
 *  com.unity3d.services.store.listeners.IPurchaseUpdatedResponseListener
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
import com.unity3d.services.store.listeners.IPurchaseUpdatedResponseListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PurchaseUpdatedListenerProxy
extends GenericListenerProxy {
    private static final String onPurchasesUpdatedMethodName = "onPurchasesUpdated";
    private IPurchaseUpdatedResponseListener _purchaseUpdatedResponseListener;

    public PurchaseUpdatedListenerProxy(IPurchaseUpdatedResponseListener iPurchaseUpdatedResponseListener) {
        this._purchaseUpdatedResponseListener = iPurchaseUpdatedResponseListener;
    }

    public static Class<?> getProxyListenerClass() throws ClassNotFoundException {
        return Class.forName((String)"com.android.billingclient.api.PurchasesUpdatedListener");
    }

    public Class<?> getProxyClass() throws ClassNotFoundException {
        return PurchaseUpdatedListenerProxy.getProxyListenerClass();
    }

    public Object invoke(Object object, Method method, Object[] arrobject) throws Throwable {
        if (method.getName().equals((Object)onPurchasesUpdatedMethodName)) {
            this.onPurchasesUpdated(arrobject[0], (List<Object>)((List)arrobject[1]));
            return null;
        }
        return super.invoke(object, method, arrobject);
    }

    public void onPurchasesUpdated(Object object, List<Object> list) {
        ArrayList arrayList;
        IPurchaseUpdatedResponseListener iPurchaseUpdatedResponseListener;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                arrayList.add((Object)new PurchaseBridge(iterator.next()));
            }
        } else {
            arrayList = null;
        }
        if ((iPurchaseUpdatedResponseListener = this._purchaseUpdatedResponseListener) != null) {
            iPurchaseUpdatedResponseListener.onBillingResponse(new BillingResultBridge(object), (List)arrayList);
        }
    }
}

