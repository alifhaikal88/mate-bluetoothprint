/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.store.gpbl.IBillingResponse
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
import com.unity3d.services.core.reflection.GenericBridge;
import com.unity3d.services.store.gpbl.IBillingResponse;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class CommonJsonResponseBridge
extends GenericBridge
implements IBillingResponse {
    private static final String getOriginalJsonMethodName = "getOriginalJson";
    private final Object _internalBridgeRef;

    protected CommonJsonResponseBridge(Object object) {
        this(object, (Map<String, Class<?>[]>)new HashMap());
    }

    protected CommonJsonResponseBridge(Object object, Map<String, Class<?>[]> map) {
        super(CommonJsonResponseBridge.appendCommonResponseMethods(map));
        this._internalBridgeRef = object;
    }

    private static Map<String, Class<?>[]> appendCommonResponseMethods(Map<String, Class<?>[]> map) {
        map.putAll((Map)new HashMap<String, Class<?>[]>(){
            {
                this.put((Object)CommonJsonResponseBridge.getOriginalJsonMethodName, (Object)new Class[0]);
            }
        });
        return map;
    }

    public JSONObject getOriginalJson() {
        String string = (String)this.callNonVoidMethod(getOriginalJsonMethodName, this._internalBridgeRef, new Object[0]);
        try {
            JSONObject jSONObject = new JSONObject(string);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            Object[] arrobject = new Object[]{jSONException.getMessage()};
            DeviceLog.error("Couldn't parse BillingResponse JSON : %s", arrobject);
            return null;
        }
    }

}

