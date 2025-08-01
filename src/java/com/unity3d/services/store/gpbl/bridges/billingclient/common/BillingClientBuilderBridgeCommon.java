/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.IllegalAccessException
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.InvocationTargetException
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.store.gpbl.bridges.billingclient.common;

import com.unity3d.services.core.reflection.GenericBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClientBuilderBridge;
import com.unity3d.services.store.gpbl.proxies.PurchaseUpdatedListenerProxy;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

public abstract class BillingClientBuilderBridgeCommon
extends GenericBridge
implements IBillingClientBuilderBridge {
    protected static final String buildMethodName = "build";
    private static final String enablePendingPurchasesMethodName = "enablePendingPurchases";
    private static final String setListenerMethodName = "setListener";
    protected Object _billingClientBuilderInternalInstance;

    public BillingClientBuilderBridgeCommon(Object object) throws ClassNotFoundException {
        super((Map<String, Class<?>[]>)new HashMap<String, Class<?>[]>(){
            {
                Class[] arrclass = new Class[]{PurchaseUpdatedListenerProxy.getProxyListenerClass()};
                this.put((Object)BillingClientBuilderBridgeCommon.setListenerMethodName, (Object)arrclass);
                this.put((Object)BillingClientBuilderBridgeCommon.enablePendingPurchasesMethodName, (Object)new Class[0]);
                this.put((Object)BillingClientBuilderBridgeCommon.buildMethodName, (Object)new Class[0]);
            }
        });
        this._billingClientBuilderInternalInstance = object;
    }

    @Override
    public IBillingClientBuilderBridge enablePendingPurchases() {
        this._billingClientBuilderInternalInstance = this.callNonVoidMethod(enablePendingPurchasesMethodName, this._billingClientBuilderInternalInstance, new Object[0]);
        return this;
    }

    @Override
    protected String getClassName() {
        return "com.android.billingclient.api.BillingClient$Builder";
    }

    @Override
    public IBillingClientBuilderBridge setListener(PurchaseUpdatedListenerProxy purchaseUpdatedListenerProxy) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Object object = this._billingClientBuilderInternalInstance;
        Object[] arrobject = new Object[]{purchaseUpdatedListenerProxy.getProxyInstance()};
        this._billingClientBuilderInternalInstance = this.callNonVoidMethod(setListenerMethodName, object, arrobject);
        return this;
    }

}

