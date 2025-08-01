/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.splunk.mint;

import android.content.Context;
import com.splunk.mint.BaseDTO;
import com.splunk.mint.DataSaver;
import com.splunk.mint.InterfaceDataType;
import com.splunk.mint.Logger;
import com.splunk.mint.MintLogLevel;
import com.splunk.mint.NetSender;
import com.splunk.mint.Properties;
import com.splunk.mint.Utils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

class ActionLog
extends BaseDTO
implements InterfaceDataType {
    public Integer eventLevel = 2;
    public String eventName = "";

    public ActionLog(byte by, String string2, Integer n) {
        super(by, null);
        this.eventName = string2;
        this.eventLevel = n;
    }

    public static final ActionLog createLog(String string2, MintLogLevel mintLogLevel) {
        return new ActionLog(9, string2, Utils.convertLoggingLevelToInt(mintLogLevel));
    }

    @Override
    public void save() {
        Integer n = this.eventLevel;
        if (n != null) {
            if (n >= Properties.RemoteSettingsProps.logLevel) {
                DataSaver.save(this.toJsonLine());
                return;
            }
            Logger.logInfo("Logs's level is lower than the minimum level from Remote Settings, log will not be saved");
            return;
        }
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
        JSONObject jSONObject = this.getBasicDataFixtureJson();
        try {
            jSONObject.put("log_name", (Object)this.eventName);
            jSONObject.put("level", (Object)this.eventLevel);
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(jSONObject.toString());
        stringBuilder.append(Properties.getSeparator(this.type));
        return stringBuilder.toString();
    }
}

