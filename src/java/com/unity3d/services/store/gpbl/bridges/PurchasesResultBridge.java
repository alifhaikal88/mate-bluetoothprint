/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 */
package com.unity3d.services.store.gpbl.bridges;

import com.unity3d.services.core.reflection.GenericBridge;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class PurchasesResultBridge
extends GenericBridge {
    private static final String getBillingResultMethodName = "getBillingResult";
    private static final String getPurchasesListMethodName = "getPurchasesList";
    private final Object _purchasesResult;

    public PurchasesResultBridge(Object object) {
        super((Map<String, Class<?>[]>)new HashMap<String, Class<?>[]>(){
            {
                this.put((Object)PurchasesResultBridge.getBillingResultMethodName, (Object)new Class[0]);
                this.put((Object)PurchasesResultBridge.getPurchasesListMethodName, (Object)new Class[0]);
            }
        });
        this._purchasesResult = object;
    }

    public BillingResultBridge getBillingResult() {
        return new BillingResultBridge(this.callNonVoidMethod(getBillingResultMethodName, this._purchasesResult, new Object[0]));
    }

    @Override
    protected String getClassName() {
        return "com.android.billingclient.api.Purchase$PurchasesResult";
    }

    public List<PurchaseBridge> getPurchasesList() {
        List list = (List)this.callNonVoidMethod(getPurchasesListMethodName, this._purchasesResult, new Object[0]);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                arrayList.add((Object)new PurchaseBridge(iterator.next()));
            }
        }
        return arrayList;
    }

}

