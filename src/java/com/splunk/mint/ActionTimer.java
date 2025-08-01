/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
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
import com.splunk.mint.NetSender;
import com.splunk.mint.Properties;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

class ActionTimer
extends BaseDTO
implements InterfaceDataType {
    public long elapsedTime;
    public String timerName;

    public ActionTimer(byte by, String string2, long l) {
        super(by, null);
        this.timerName = string2;
        this.elapsedTime = l;
    }

    public static final ActionTimer createTimer(String string2, long l) {
        return new ActionTimer(10, string2, l);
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
        JSONObject jSONObject = this.getBasicDataFixtureJson();
        try {
            jSONObject.put("timerName", (Object)this.timerName);
            jSONObject.put("elapsedTime", this.elapsedTime);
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

