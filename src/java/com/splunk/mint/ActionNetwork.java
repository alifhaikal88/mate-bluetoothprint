/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Integer
 *  java.lang.Long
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

public class ActionNetwork
extends BaseDTO
implements InterfaceDataType {
    private String exception = "NA";
    private Long latency = 0L;
    private String protocol = "NA";
    private String requestLength = "NA";
    private String responseLength = "NA";
    private Integer statusCode = 0;
    private String url = "";

    public ActionNetwork(byte by, String string2, HashMap<String, Object> hashMap) {
        super(by, hashMap);
        this.url = string2;
    }

    public static final void logNetwork(String string2, long l, long l2, String string3, int n, String string4, String string5, String string6, HashMap<String, Object> hashMap) {
        ActionNetwork actionNetwork = new ActionNetwork(6, string2, hashMap);
        actionNetwork.latency = l2 - l;
        if (l == 0L || l2 == 0L || actionNetwork.latency > 180000L) {
            actionNetwork.latency = 0L;
        }
        actionNetwork.statusCode = n;
        actionNetwork.responseLength = string5;
        actionNetwork.requestLength = string4;
        actionNetwork.exception = string6;
        actionNetwork.protocol = string3;
        actionNetwork.save();
    }

    private static final String stripHttpFromUrl(String string2) {
        if (string2 != null) {
            if (string2.toLowerCase().startsWith("http://")) {
                return string2.replaceFirst("(?i)http://", "");
            }
            if (string2.toLowerCase().startsWith("https://")) {
                string2 = string2.replaceFirst("(?i)https://", "");
            }
        }
        return string2;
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String toJsonLine() {
        JSONObject jSONObject = this.getBasicDataFixtureJson();
        try {
            jSONObject.put("url", (Object)ActionNetwork.stripHttpFromUrl(this.url));
            jSONObject.put("latency", (Object)this.latency);
            jSONObject.put("responseLength", (Object)this.responseLength);
            jSONObject.put("requestLength", (Object)this.requestLength);
            jSONObject.put("protocol", (Object)this.protocol);
            jSONObject.put("statusCode", (Object)this.statusCode);
            if (this.exception == null || this.exception.length() == 0) {
                this.exception = "NA";
            }
            jSONObject.put("exception", (Object)this.exception);
            int n = this.statusCode;
            if (n <= 0) {
                jSONObject.put("failed", true);
            } else {
                jSONObject.put("failed", false);
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(jSONObject.toString());
        stringBuilder.append(Properties.getSeparator((byte)6));
        return stringBuilder.toString();
    }
}

