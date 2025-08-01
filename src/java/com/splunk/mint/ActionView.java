/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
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

class ActionView
extends BaseDTO
implements InterfaceDataType {
    private String domProcessingTime = "NA";
    private String domainLookupTime = "NA";
    private String elapsedTime = "NA";
    private String host = "NA";
    private String lastName = "NA";
    private String loadTime = "NA";
    private String serverTime = "NA";
    private String viewName = "NA";

    public ActionView(byte by, String string2, Integer n, Integer n2, Integer n3, String string3, Integer n4, HashMap<String, Object> hashMap) {
        super(by, hashMap);
        this.viewName = string2;
        this.lastName = Properties.lastView;
        Properties.lastView = string2;
        String string4 = n == null ? "NA" : String.valueOf((Object)n);
        this.domainLookupTime = string4;
        String string5 = n2 == null ? "NA" : String.valueOf((Object)n2);
        this.domProcessingTime = string5;
        String string6 = n3 == null ? "NA" : String.valueOf((Object)n3);
        this.serverTime = string6;
        String string7 = string3 != null && string3.length() != 0 ? String.valueOf((Object)string3) : "NA";
        this.host = string7;
        String string8 = n4 == null ? "NA" : String.valueOf((Object)n4);
        this.loadTime = string8;
        long l = System.currentTimeMillis();
        this.elapsedTime = Properties.lastViewTime == 0L ? "NA" : String.valueOf((long)(l - Properties.lastViewTime));
        Properties.lastViewTime = l;
    }

    public static final void logView(String string2, Integer n, Integer n2, Integer n3, String string3, Integer n4, HashMap<String, Object> hashMap) {
        Class<ActionView> class_ = ActionView.class;
        synchronized (ActionView.class) {
            ActionView actionView = new ActionView(8, string2, n, n2, n2, string3, n4, hashMap);
            actionView.save();
            // ** MonitorExit[var9_7] (shouldn't be in output)
            return;
        }
    }

    public static final void logView(String string2, HashMap<String, Object> hashMap) {
        Class<ActionView> class_ = ActionView.class;
        synchronized (ActionView.class) {
            ActionView actionView = new ActionView(8, string2, null, null, null, null, null, hashMap);
            actionView.save();
            // ** MonitorExit[var4_2] (shouldn't be in output)
            return;
        }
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
            if (this.viewName != null) {
                jSONObject.put("current", (Object)this.viewName);
                jSONObject.put("previous", (Object)this.lastName);
                jSONObject.put("domainLookupTime", (Object)this.domainLookupTime);
                jSONObject.put("domProcessingTime", (Object)this.domProcessingTime);
                jSONObject.put("serverTime", (Object)this.serverTime);
                jSONObject.put("host", (Object)this.host);
                jSONObject.put("loadTime", (Object)this.loadTime);
                jSONObject.put("elapsedTime", (Object)this.elapsedTime);
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(jSONObject.toString());
        stringBuilder.append(Properties.getSeparator((byte)8));
        return stringBuilder.toString();
    }
}

