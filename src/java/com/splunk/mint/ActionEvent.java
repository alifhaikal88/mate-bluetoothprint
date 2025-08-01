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
import com.splunk.mint.LastPing;
import com.splunk.mint.Logger;
import com.splunk.mint.MintLogLevel;
import com.splunk.mint.MintUrls;
import com.splunk.mint.NetSender;
import com.splunk.mint.NetSenderResponse;
import com.splunk.mint.Properties;
import com.splunk.mint.RemoteSettings;
import com.splunk.mint.RemoteSettingsData;
import com.splunk.mint.Utils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

class ActionEvent
extends BaseDTO
implements InterfaceDataType {
    protected long duration = -1L;
    protected Integer eventLevel = null;
    protected String eventName = "";
    private Long gnipTimestamp = null;

    public ActionEvent(byte by, String string2, Integer n, HashMap<String, Object> hashMap, Long l) {
        this(by, string2, n, hashMap, l, null);
    }

    public ActionEvent(byte by, String string2, Integer n, HashMap<String, Object> hashMap, Long l, String string3) {
        super(by, hashMap, string3);
        this.eventName = string2;
        this.eventLevel = n;
        if (by == 3) {
            this.gnipTimestamp = l;
        }
    }

    public static final ActionEvent createEvent(String string2) {
        ActionEvent actionEvent = new ActionEvent(1, string2, Utils.convertLoggingLevelToInt(MintLogLevel.Verbose), null, null);
        return actionEvent;
    }

    public static final ActionEvent createEvent(String string2, MintLogLevel mintLogLevel, HashMap<String, Object> hashMap) {
        ActionEvent actionEvent = new ActionEvent(1, string2, Utils.convertLoggingLevelToInt(mintLogLevel), hashMap, null);
        return actionEvent;
    }

    public static final ActionEvent createGnip(Context context) {
        ActionEvent actionEvent = new ActionEvent(3, null, null, null, null);
        actionEvent.duration = actionEvent.timestampMilis - LastPing.getLastPingSentTime(context);
        return actionEvent;
    }

    public static final ActionEvent createGnip(Context context, Long l, String string2) {
        ActionEvent actionEvent = new ActionEvent(3, null, null, null, l, string2);
        actionEvent.duration = actionEvent.timestampMilis - LastPing.getLastPingSentTime(context);
        return actionEvent;
    }

    public static final ActionEvent createPing() {
        ActionEvent actionEvent = new ActionEvent(2, null, null, null, null);
        return actionEvent;
    }

    @Override
    public void save() {
        Integer n = this.eventLevel;
        if (n != null) {
            if (n >= Properties.RemoteSettingsProps.eventLevel) {
                DataSaver.save(this.toJsonLine());
                return;
            }
            Logger.logInfo("Event's level is lower than the minimum level from Remote Settings, event will not be saved");
            return;
        }
        DataSaver.save(this.toJsonLine());
    }

    @Override
    public void send(Context context, boolean bl) {
        if (this.type == 2) {
            NetSenderResponse netSenderResponse;
            if (Properties.hecEnabled) {
                netSenderResponse = NetSender.sendBlocking(MintUrls.getURL(), this.toJsonLine(), bl);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(MintUrls.getURL(0, 1));
                stringBuilder.append("?hash=");
                stringBuilder.append(Properties.RemoteSettingsProps.hashCode);
                netSenderResponse = NetSender.sendBlocking(stringBuilder.toString(), this.toJsonLine(), bl);
            }
            RemoteSettingsData remoteSettingsData = RemoteSettings.convertJsonToRemoteSettings(netSenderResponse.getServerResponse());
            if (remoteSettingsData != null) {
                RemoteSettings.saveAndLoadRemoteSettings(context, remoteSettingsData);
                return;
            }
        } else {
            NetSender.send(this.toJsonLine(), bl);
        }
    }

    @Override
    public void send(boolean bl) {
        NetSender.send(this.toJsonLine(), bl);
    }

    @Override
    public String toJsonLine() {
        JSONObject jSONObject = this.getBasicDataFixtureJson();
        try {
            if (this.duration != -1L) {
                if (this.duration > 1000000000000L) {
                    this.duration = 1L;
                }
                jSONObject.put("ses_duration", this.duration);
            }
            if (this.eventName != null) {
                jSONObject.put("event_name", (Object)this.eventName);
            }
            if (this.eventLevel != null) {
                jSONObject.put("level", (Object)this.eventLevel);
            }
            if (this.type == 2) {
                jSONObject.put("rooted", Properties.HAS_ROOT);
                jSONObject.put("fsEncrypted", (Object)Properties.ISFSENCRYPTED);
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        if (this.type == 3 && this.gnipTimestamp != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(jSONObject.toString());
            stringBuilder.append(Properties.getSeparator(this.type, String.valueOf((Object)this.gnipTimestamp)));
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(jSONObject.toString());
        stringBuilder.append(Properties.getSeparator(this.type));
        return stringBuilder.toString();
    }
}

