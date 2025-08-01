/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.store.gpbl.bridges;

import com.unity3d.services.store.gpbl.bridges.CommonJsonResponseBridge;

public class PurchaseHistoryRecordBridge
extends CommonJsonResponseBridge {
    public PurchaseHistoryRecordBridge(Object object) {
        super(object);
    }

    @Override
    protected String getClassName() {
        return "com.android.billingclient.api.PurchaseHistoryRecord";
    }
}

