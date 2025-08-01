/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  org.json.JSONObject
 */
package com.splunk.mint;

import android.content.Context;
import com.splunk.mint.ActionTransaction;
import com.splunk.mint.DataSaver;
import com.splunk.mint.InterfaceDataType;
import com.splunk.mint.NetSender;
import com.splunk.mint.Properties;
import com.splunk.mint.StartedTransactions;
import com.splunk.mint.Utils;
import java.util.HashMap;
import org.json.JSONObject;

class ActionTransactionStart
extends ActionTransaction
implements InterfaceDataType {
    private ActionTransactionStart(String string2, HashMap<String, Object> hashMap) {
        super(Utils.getRandomSessionNumber(), string2, (byte)4, hashMap);
    }

    public static ActionTransactionStart createTransactionStart(String string2, HashMap<String, Object> hashMap) {
        ActionTransactionStart actionTransactionStart = new ActionTransactionStart(string2, hashMap);
        Properties.startedTransactions.addStartedTransaction(actionTransactionStart);
        return actionTransactionStart;
    }

    @Override
    public void save() {
        DataSaver.save(this.toJsonLine());
    }

    @Override
    public void send(Context context, boolean bl) {
        NetSender.send(this.toJsonLine(), bl);
    }

    @Override
    public void send(boolean bl) {
        NetSender.send(this.toJsonLine(), bl);
    }

    @Override
    public String toJsonLine() {
        JSONObject jSONObject = this.getJson();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(jSONObject.toString());
        stringBuilder.append(Properties.getSeparator((byte)4));
        return stringBuilder.toString();
    }
}

