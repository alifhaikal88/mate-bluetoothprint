/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.store.gpbl.bridges.CommonJsonResponseBridge
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.store.gpbl.bridges;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.store.gpbl.bridges.CommonJsonResponseBridge;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class PurchaseBridge
extends CommonJsonResponseBridge {
    private static final String getSignatureMethodName = "getSignature";
    private final Object _purchase;

    public PurchaseBridge(Object object) {
        super(object, (Map)new HashMap<String, Class<?>[]>(){
            {
                this.put((Object)PurchaseBridge.getSignatureMethodName, (Object)new Class[0]);
            }
        });
        this._purchase = object;
    }

    protected String getClassName() {
        return "com.android.billingclient.api.Purchase";
    }

    public String getSignature() {
        return (String)this.callNonVoidMethod(getSignatureMethodName, this._purchase, new Object[0]);
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("purchaseData", (Object)this.getOriginalJson());
            jSONObject.put("signature", (Object)this.getSignature());
            return jSONObject;
        }
        catch (JSONException jSONException) {
            Object[] arrobject = new Object[]{jSONException.getMessage()};
            DeviceLog.warning("Could not build Purchase result Json: ", arrobject);
            return jSONObject;
        }
    }

}

