/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.store.gpbl.IBillingResponse
 *  java.lang.Object
 *  java.util.List
 */
package com.unity3d.services.store.listeners;

import com.unity3d.services.store.gpbl.IBillingResponse;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import java.util.List;

public interface IBillingDataResponseListener<T extends IBillingResponse> {
    public void onBillingResponse(BillingResultBridge var1, List<T> var2);
}

