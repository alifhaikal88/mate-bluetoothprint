/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.splunk.mint;

import com.splunk.mint.BaseDTO;
import com.splunk.mint.InterfaceDataType;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

abstract class ActionTransaction
extends BaseDTO
implements InterfaceDataType {
    protected String name = "";
    protected String transaction_id = "";

    protected ActionTransaction(String string2, String string3, byte by, HashMap<String, Object> hashMap) {
        super(by, hashMap);
        this.transaction_id = string2;
        this.name = string3;
    }

    public JSONObject getJson() {
        return this.getJson(this.getBasicDataFixtureJson());
    }

    JSONObject getJson(JSONObject jSONObject) {
        try {
            jSONObject.put("tr_name", (Object)this.name);
            jSONObject.put("transaction_id", (Object)this.transaction_id);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return jSONObject;
        }
    }

    public JSONObject getJsonWithoutBaseDTO() {
        return this.getJson(new JSONObject());
    }
}

