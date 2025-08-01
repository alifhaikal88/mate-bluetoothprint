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

class ActionMemoryTrim
extends BaseDTO
implements InterfaceDataType {
    public String level;
    public String levelLast;
    public String memAppTotal;

    public ActionMemoryTrim(String string2, String string3, String string4) {
        super((byte)11, null);
        this.level = string2;
        this.levelLast = string3;
        this.memAppTotal = string4;
    }

    public static final ActionMemoryTrim createMemoryTrim(String string2, String string3, String string4) {
        return new ActionMemoryTrim(string2, string3, string4);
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
            jSONObject.put("level", (Object)this.level);
            jSONObject.put("levelLast", (Object)this.levelLast);
            jSONObject.put("memAppTotal", (Object)this.memAppTotal);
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

