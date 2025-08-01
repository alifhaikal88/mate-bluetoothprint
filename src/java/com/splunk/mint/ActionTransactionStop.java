/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.splunk.mint;

import android.content.Context;
import com.splunk.mint.ActionTransaction;
import com.splunk.mint.ActionTransactionStart;
import com.splunk.mint.DataSaver;
import com.splunk.mint.EnumTransactionStatus;
import com.splunk.mint.InterfaceDataType;
import com.splunk.mint.NetSender;
import com.splunk.mint.Properties;
import com.splunk.mint.StartedTransactions;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class ActionTransactionStop
extends ActionTransaction
implements InterfaceDataType {
    protected long duration = 0L;
    protected String reason = "";
    protected byte status = 1;

    public ActionTransactionStop(ActionTransaction actionTransaction, byte by, String string2, HashMap<String, Object> hashMap) {
        super(actionTransaction.transaction_id, actionTransaction.name, (byte)5, hashMap);
        this.status = by;
        this.reason = string2 != null && string2.length() != 0 ? string2 : "NA";
        this.duration = this.timestampMilis - actionTransaction.timestampMilis;
    }

    protected static final ActionTransactionStop createTransactionCancel(String string2, String string3, HashMap<String, Object> hashMap) {
        return ActionTransactionStop.createTransactionStop(string2, (byte)2, string3, hashMap);
    }

    protected static final ActionTransactionStop createTransactionFail(String string2, String string3, HashMap<String, Object> hashMap) {
        return ActionTransactionStop.createTransactionStop(string2, (byte)1, string3, hashMap);
    }

    static final ActionTransactionStop createTransactionStop(String string2, byte by, String string3, HashMap<String, Object> hashMap) {
        ActionTransactionStart actionTransactionStart = Properties.startedTransactions.getTransaction(string2);
        if (actionTransactionStart == null) {
            return null;
        }
        ActionTransactionStop actionTransactionStop = new ActionTransactionStop(actionTransactionStart, by, string3, hashMap);
        Properties.startedTransactions.closeTransaction(actionTransactionStart);
        return actionTransactionStop;
    }

    protected static final ActionTransactionStop createTransactionStop(String string2, HashMap<String, Object> hashMap) {
        return ActionTransactionStop.createTransactionStop(string2, (byte)0, null, hashMap);
    }

    void AddSelfToTransactions(JSONObject jSONObject) {
        try {
            jSONObject.getJSONArray("transactions").put((Object)this.getJsonWithoutBaseDTO());
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }

    @Override
    public void save() {
        String string2 = this.toJsonLine();
        if (string2 != null) {
            DataSaver.save(string2);
        }
    }

    @Override
    public void send(Context context, boolean bl) {
        String string2 = this.toJsonLine();
        if (string2 != null) {
            NetSender.send(string2, bl);
        }
    }

    @Override
    public void send(boolean bl) {
        String string2 = this.toJsonLine();
        if (string2 != null) {
            NetSender.send(string2, bl);
        }
    }

    @Override
    public String toJsonLine() {
        JSONObject jSONObject = this.getJson();
        try {
            jSONObject.put("status", (Object)EnumTransactionStatus.getStringFromEnum(this.status));
            jSONObject.put("reason", (Object)this.reason);
            jSONObject.put("tr_duration", this.duration);
            this.AddSelfToTransactions(jSONObject);
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(jSONObject.toString());
        stringBuilder.append(Properties.getSeparator((byte)5));
        return stringBuilder.toString();
    }
}

