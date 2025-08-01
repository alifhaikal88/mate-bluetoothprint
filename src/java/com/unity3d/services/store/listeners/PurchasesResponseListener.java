/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.webview.WebViewApp
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  com.unity3d.services.store.StoreEvent
 *  com.unity3d.services.store.gpbl.BillingResultResponseCode
 *  com.unity3d.services.store.listeners.IPurchasesResponseListener
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.unity3d.services.store.listeners;

import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.store.StoreEvent;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.listeners.IPurchasesResponseListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class PurchasesResponseListener
implements IPurchasesResponseListener {
    private final StoreEvent _errorEvent;
    private final Integer _operationId;
    private final StoreEvent _successEvent;

    public PurchasesResponseListener(StoreEvent storeEvent, StoreEvent storeEvent2) {
        this(null, storeEvent, storeEvent2);
    }

    public PurchasesResponseListener(Integer n2, StoreEvent storeEvent, StoreEvent storeEvent2) {
        this._operationId = n2;
        this._successEvent = storeEvent;
        this._errorEvent = storeEvent2;
    }

    public void onBillingResponse(BillingResultBridge billingResultBridge, List<PurchaseBridge> list) {
        ArrayList arrayList = new ArrayList();
        Integer n2 = this._operationId;
        if (n2 != null) {
            arrayList.add((Object)n2);
        }
        if (billingResultBridge.getResponseCode() == BillingResultResponseCode.OK) {
            JSONArray jSONArray = new JSONArray();
            if (list != null) {
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    jSONArray.put((Object)((PurchaseBridge)iterator.next()).toJson());
                }
            }
            arrayList.add((Object)jSONArray);
            WebViewApp.getCurrentApp().sendEvent((Enum)WebViewEventCategory.STORE, (Enum)this._successEvent, arrayList.toArray());
            return;
        }
        arrayList.add((Object)billingResultBridge.getResponseCode());
        WebViewApp.getCurrentApp().sendEvent((Enum)WebViewEventCategory.STORE, (Enum)this._errorEvent, arrayList.toArray());
    }
}

