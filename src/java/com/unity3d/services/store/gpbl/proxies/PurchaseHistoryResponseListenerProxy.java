/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.reflection.GenericListenerProxy
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.List
 */
package com.unity3d.services.store.gpbl.proxies;

import com.unity3d.services.core.reflection.GenericListenerProxy;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseHistoryRecordBridge;
import com.unity3d.services.store.listeners.IPurchaseHistoryResponseListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class PurchaseHistoryResponseListenerProxy
extends GenericListenerProxy {
    private static final String onPurchaseHistoryResponseMethodName = "onPurchaseHistoryResponse";
    private int _maxPurchases;
    private IPurchaseHistoryResponseListener _purchaseUpdatedResponseListener;

    public PurchaseHistoryResponseListenerProxy(IPurchaseHistoryResponseListener iPurchaseHistoryResponseListener, int n2) {
        this._purchaseUpdatedResponseListener = iPurchaseHistoryResponseListener;
        this._maxPurchases = n2;
    }

    public static Class<?> getProxyListenerClass() throws ClassNotFoundException {
        return Class.forName((String)"com.android.billingclient.api.PurchaseHistoryResponseListener");
    }

    public Class<?> getProxyClass() throws ClassNotFoundException {
        return PurchaseHistoryResponseListenerProxy.getProxyListenerClass();
    }

    public Object invoke(Object object, Method method, Object[] arrobject) throws Throwable {
        if (method.getName().equals((Object)onPurchaseHistoryResponseMethodName)) {
            this.onPurchaseHistoryResponse(arrobject[0], (List<Object>)((List)arrobject[1]));
            return null;
        }
        return super.invoke(object, method, arrobject);
    }

    public void onPurchaseHistoryResponse(Object object, List<Object> list) {
        ArrayList arrayList;
        IPurchaseHistoryResponseListener iPurchaseHistoryResponseListener;
        if (list != null) {
            arrayList = new ArrayList();
            for (int i2 = 0; i2 < this._maxPurchases && i2 < list.size(); ++i2) {
                arrayList.add((Object)new PurchaseHistoryRecordBridge(list.get(i2)));
            }
        } else {
            arrayList = null;
        }
        if ((iPurchaseHistoryResponseListener = this._purchaseUpdatedResponseListener) != null) {
            iPurchaseHistoryResponseListener.onBillingResponse(new BillingResultBridge(object), (List<PurchaseHistoryRecordBridge>)arrayList);
        }
    }
}

