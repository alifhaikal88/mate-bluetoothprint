/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.reflection.GenericListenerProxy
 *  com.unity3d.services.store.listeners.ISkuDetailsResponseListener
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
import com.unity3d.services.store.gpbl.bridges.SkuDetailsBridge;
import com.unity3d.services.store.listeners.ISkuDetailsResponseListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SkuDetailsResponseListenerProxy
extends GenericListenerProxy {
    private static final String onSkuDetailsResponseMethodName = "onSkuDetailsResponse";
    private ISkuDetailsResponseListener _skuDetailsResponseListener;

    public SkuDetailsResponseListenerProxy(ISkuDetailsResponseListener iSkuDetailsResponseListener) {
        this._skuDetailsResponseListener = iSkuDetailsResponseListener;
    }

    public static Class<?> getProxyListenerClass() throws ClassNotFoundException {
        return Class.forName((String)"com.android.billingclient.api.SkuDetailsResponseListener");
    }

    public Class<?> getProxyClass() throws ClassNotFoundException {
        return SkuDetailsResponseListenerProxy.getProxyListenerClass();
    }

    public Object invoke(Object object, Method method, Object[] arrobject) throws Throwable {
        if (method.getName().equals((Object)onSkuDetailsResponseMethodName)) {
            this.onSkuDetailsResponse(arrobject[0], (List<Object>)((List)arrobject[1]));
            return null;
        }
        return super.invoke(object, method, arrobject);
    }

    public void onSkuDetailsResponse(Object object, List<Object> list) {
        ArrayList arrayList;
        ISkuDetailsResponseListener iSkuDetailsResponseListener;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                arrayList.add((Object)new SkuDetailsBridge(iterator.next()));
            }
        } else {
            arrayList = null;
        }
        if ((iSkuDetailsResponseListener = this._skuDetailsResponseListener) != null) {
            iSkuDetailsResponseListener.onBillingResponse(new BillingResultBridge(object), (List)arrayList);
        }
    }
}

