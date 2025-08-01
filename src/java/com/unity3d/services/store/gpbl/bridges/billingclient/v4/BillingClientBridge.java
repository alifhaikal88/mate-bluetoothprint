/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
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
package com.unity3d.services.store.gpbl.bridges.billingclient.v4;

import android.content.Context;
import com.unity3d.services.store.gpbl.bridges.billingclient.IBillingClient;
import com.unity3d.services.store.gpbl.bridges.billingclient.common.BillingClientBridgeCommon;
import com.unity3d.services.store.gpbl.bridges.billingclient.common.BillingClientBuilderBridgeCommon;
import com.unity3d.services.store.gpbl.proxies.PurchasesResponseListenerProxy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class BillingClientBridge
extends BillingClientBridgeCommon {
    private static final String queryPurchasesAsyncMethodName = "queryPurchasesAsync";

    public BillingClientBridge(Object object) throws ClassNotFoundException {
        super(object, (Map<String, Class<?>[]>)new HashMap<String, Class<?>[]>(){
            {
                Class[] arrclass = new Class[]{String.class, PurchasesResponseListenerProxy.getProxyListenerClass()};
                this.put((Object)BillingClientBridge.queryPurchasesAsyncMethodName, (Object)arrclass);
            }
        });
    }

    public static boolean isAvailable() {
        try {
            Class<?> class_ = BillingClientBridge.getClassForBridge();
            Class[] arrclass = new Class[]{String.class, PurchasesResponseListenerProxy.getProxyListenerClass()};
            class_.getMethod(queryPurchasesAsyncMethodName, arrclass);
            return true;
        }
        catch (ClassNotFoundException | NoSuchMethodException throwable) {
            return false;
        }
    }

    public static BuilderBridge newBuilder(Context context) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException, ClassNotFoundException {
        return new BuilderBridge(BillingClientBridge.callNonVoidStaticMethod("newBuilder", new Object[]{context}));
    }

    @Override
    public void queryPurchasesAsync(String string2, PurchasesResponseListenerProxy purchasesResponseListenerProxy) throws ClassNotFoundException {
        Object object = this._billingClientInternalInstance;
        Object[] arrobject = new Object[]{string2, purchasesResponseListenerProxy.getProxyInstance()};
        this.callVoidMethod(queryPurchasesAsyncMethodName, object, arrobject);
    }

    public static class BuilderBridge
    extends BillingClientBuilderBridgeCommon {
        public BuilderBridge(Object object) throws ClassNotFoundException {
            super(object);
        }

        @Override
        public BillingClientBridgeCommon build() throws ClassNotFoundException {
            return new BillingClientBridge(this.callNonVoidMethod("build", this._billingClientBuilderInternalInstance, new Object[0]));
        }
    }

}

