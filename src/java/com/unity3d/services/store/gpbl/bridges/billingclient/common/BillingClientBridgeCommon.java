/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.services.store.gpbl.bridges.SkuDetailsParamsBridge
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.IllegalAccessException
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.InvocationTargetException
 *  java.lang.reflect.Method
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.store.gpbl.bridges.billingclient.common;

import android.content.Context;
import com.unity3d.services.core.reflection.GenericBridge;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.SkuDetailsParamsBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClient;
import com.unity3d.services.store.gpbl.proxies.BillingClientStateListenerProxy;
import com.unity3d.services.store.gpbl.proxies.PurchaseHistoryResponseListenerProxy;
import com.unity3d.services.store.gpbl.proxies.SkuDetailsResponseListenerProxy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public abstract class BillingClientBridgeCommon
extends GenericBridge
implements IBillingClient {
    protected static final String endConnectionMethodName = "endConnection";
    protected static final String isFeatureSupportedMethodName = "isFeatureSupported";
    protected static final String isReadyMethodName = "isReady";
    protected static final String newBuilderMethodName = "newBuilder";
    protected static final String queryPurchaseHistoryAsyncMethodName = "queryPurchaseHistoryAsync";
    protected static final String querySkuDetailsAsyncMethodName = "querySkuDetailsAsync";
    protected static final String startConnectionMethodName = "startConnection";
    private static final Map<String, Class<?>[]> staticMethods = new HashMap<String, Class<?>[]>(){
        {
            this.put((Object)BillingClientBridgeCommon.newBuilderMethodName, (Object)new Class[]{Context.class});
        }
    };
    protected final Object _billingClientInternalInstance;

    public BillingClientBridgeCommon(Object object, Map<String, Class<?>[]> map) throws ClassNotFoundException {
        super(BillingClientBridgeCommon.appendFunctionAnParameters(map));
        this._billingClientInternalInstance = object;
    }

    private static Map<String, Class<?>[]> appendFunctionAnParameters(Map<String, Class<?>[]> map) throws ClassNotFoundException {
        map.putAll((Map)new HashMap<String, Class<?>[]>(){
            {
                this.put((Object)BillingClientBridgeCommon.newBuilderMethodName, (Object)new Class[]{Context.class});
                Class[] arrclass = new Class[]{BillingClientStateListenerProxy.getProxyListenerClass()};
                this.put((Object)BillingClientBridgeCommon.startConnectionMethodName, (Object)arrclass);
                this.put((Object)BillingClientBridgeCommon.endConnectionMethodName, (Object)new Class[0]);
                Class[] arrclass2 = new Class[]{SkuDetailsParamsBridge.getClassForBridge(), SkuDetailsResponseListenerProxy.getProxyListenerClass()};
                this.put((Object)BillingClientBridgeCommon.querySkuDetailsAsyncMethodName, (Object)arrclass2);
                Class[] arrclass3 = new Class[]{String.class, PurchaseHistoryResponseListenerProxy.getProxyListenerClass()};
                this.put((Object)BillingClientBridgeCommon.queryPurchaseHistoryAsyncMethodName, (Object)arrclass3);
                this.put((Object)BillingClientBridgeCommon.isFeatureSupportedMethodName, (Object)new Class[]{String.class});
                this.put((Object)BillingClientBridgeCommon.isReadyMethodName, (Object)new Class[0]);
            }
        });
        return map;
    }

    public static /* varargs */ Object callNonVoidStaticMethod(String string, Object ... arrobject) throws ClassNotFoundException, InvocationTargetException, IllegalAccessException, NoSuchMethodException {
        return BillingClientBridgeCommon.getClassForBridge().getMethod(string, (Class[])staticMethods.get((Object)string)).invoke(null, arrobject);
    }

    protected static Class<?> getClassForBridge() throws ClassNotFoundException {
        return Class.forName((String)"com.android.billingclient.api.BillingClient");
    }

    public void endConnection() {
        this.callVoidMethod(endConnectionMethodName, this._billingClientInternalInstance, new Object[0]);
    }

    @Override
    protected String getClassName() {
        return "com.android.billingclient.api.BillingClient";
    }

    @Override
    public BillingResultResponseCode isFeatureSupported(String string) {
        return new BillingResultBridge(this.callNonVoidMethod(isFeatureSupportedMethodName, this._billingClientInternalInstance, string)).getResponseCode();
    }

    @Override
    public boolean isReady() {
        return (Boolean)this.callNonVoidMethod(isReadyMethodName, this._billingClientInternalInstance, new Object[0]);
    }

    @Override
    public void queryPurchaseHistoryAsync(String string, PurchaseHistoryResponseListenerProxy purchaseHistoryResponseListenerProxy) throws ClassNotFoundException {
        Object object = this._billingClientInternalInstance;
        Object[] arrobject = new Object[]{string, purchaseHistoryResponseListenerProxy.getProxyInstance()};
        this.callVoidMethod(queryPurchaseHistoryAsyncMethodName, object, arrobject);
    }

    @Override
    public void querySkuDetailsAsync(SkuDetailsParamsBridge skuDetailsParamsBridge, SkuDetailsResponseListenerProxy skuDetailsResponseListenerProxy) throws ClassNotFoundException {
        Object object = this._billingClientInternalInstance;
        Object[] arrobject = new Object[]{skuDetailsParamsBridge.getInternalInstance(), skuDetailsResponseListenerProxy.getProxyInstance()};
        this.callVoidMethod(querySkuDetailsAsyncMethodName, object, arrobject);
    }

    @Override
    public void startConnection(BillingClientStateListenerProxy billingClientStateListenerProxy) throws ClassNotFoundException {
        Object object = this._billingClientInternalInstance;
        Object[] arrobject = new Object[]{billingClientStateListenerProxy.getProxyInstance()};
        this.callVoidMethod(startConnectionMethodName, object, arrobject);
    }

}

