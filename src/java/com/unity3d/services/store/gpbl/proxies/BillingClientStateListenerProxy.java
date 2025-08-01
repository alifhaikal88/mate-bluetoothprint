/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.reflection.GenericListenerProxy
 *  com.unity3d.services.store.gpbl.IBillingClientStateListener
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 */
package com.unity3d.services.store.gpbl.proxies;

import com.unity3d.services.core.reflection.GenericListenerProxy;
import com.unity3d.services.store.gpbl.IBillingClientStateListener;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import java.lang.reflect.Method;

public class BillingClientStateListenerProxy
extends GenericListenerProxy {
    private static String onBillingServiceDisconnectedMethodName = "onBillingServiceDisconnected";
    private static String onBillingSetupFinishedMethodName = "onBillingSetupFinished";
    private IBillingClientStateListener _billingClientStateListener;

    public BillingClientStateListenerProxy(IBillingClientStateListener iBillingClientStateListener) {
        this._billingClientStateListener = iBillingClientStateListener;
    }

    public static Class<?> getProxyListenerClass() throws ClassNotFoundException {
        return Class.forName((String)"com.android.billingclient.api.BillingClientStateListener");
    }

    private void onBillingServiceDisconnected() {
        IBillingClientStateListener iBillingClientStateListener = this._billingClientStateListener;
        if (iBillingClientStateListener != null) {
            iBillingClientStateListener.onBillingServiceDisconnected();
        }
    }

    private void onBillingSetupFinished(Object object) {
        IBillingClientStateListener iBillingClientStateListener = this._billingClientStateListener;
        if (iBillingClientStateListener != null) {
            iBillingClientStateListener.onBillingSetupFinished(new BillingResultBridge(object));
        }
    }

    public Class<?> getProxyClass() throws ClassNotFoundException {
        return BillingClientStateListenerProxy.getProxyListenerClass();
    }

    public Object invoke(Object object, Method method, Object[] arrobject) throws Throwable {
        block4 : {
            block3 : {
                block2 : {
                    if (!method.getName().equals((Object)onBillingSetupFinishedMethodName)) break block2;
                    this.onBillingSetupFinished(arrobject[0]);
                    break block3;
                }
                if (!method.getName().equals((Object)onBillingServiceDisconnectedMethodName)) break block4;
                this.onBillingServiceDisconnected();
            }
            return null;
        }
        return super.invoke(object, method, arrobject);
    }
}

