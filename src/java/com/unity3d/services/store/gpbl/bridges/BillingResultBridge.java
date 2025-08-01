/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.store.gpbl.BillingResultResponseCode
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.store.gpbl.bridges;

import com.unity3d.services.core.reflection.GenericBridge;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import java.util.HashMap;
import java.util.Map;

public class BillingResultBridge
extends GenericBridge {
    private static final String getResponseCodeMethodName = "getResponseCode";
    private final Object _billingResult;

    public BillingResultBridge(Object object) {
        super((Map<String, Class<?>[]>)new HashMap<String, Class<?>[]>(){
            {
                this.put((Object)BillingResultBridge.getResponseCodeMethodName, (Object)new Class[0]);
            }
        });
        this._billingResult = object;
    }

    @Override
    protected String getClassName() {
        return "com.android.billingclient.api.BillingResult";
    }

    public BillingResultResponseCode getResponseCode() {
        return BillingResultResponseCode.fromResponseCode((int)((Integer)this.callNonVoidMethod(getResponseCodeMethodName, this._billingResult, new Object[0])));
    }

}

