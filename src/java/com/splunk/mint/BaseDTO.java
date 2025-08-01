/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.location.Location
 *  android.text.TextUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.splunk.mint;

import android.location.Location;
import android.text.TextUtils;
import com.splunk.mint.ExtraData;
import com.splunk.mint.Properties;
import com.splunk.mint.StartedTransactions;
import com.splunk.mint.Utils;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

abstract class BaseDTO {
    protected static final String UNKNOWN = "NA";
    private static volatile Boolean globalIsInitialSession;
    private static volatile String globalSessionID;
    protected HashMap<String, Object> customData;
    private Long msFromStart;
    protected String sessionID;
    protected Long timestampMilis;
    protected byte type;

    static {
        globalSessionID = Utils.getRandomSessionNumber();
        globalIsInitialSession = true;
    }

    public BaseDTO(byte by, HashMap<String, Object> hashMap) {
        this(by, hashMap, null);
    }

    public BaseDTO(byte by, HashMap<String, Object> hashMap, String string2) {
        this.sessionID = TextUtils.isEmpty((CharSequence)string2) ? BaseDTO.getGlobalSessionID() : string2;
        this.timestampMilis = System.currentTimeMillis();
        this.type = by;
        this.customData = hashMap;
        this.msFromStart = Utils.getMilisFromStart();
    }

    protected static String getGlobalSessionID() {
        Class<BaseDTO> class_ = BaseDTO.class;
        synchronized (BaseDTO.class) {
            String string2 = globalSessionID;
            // ** MonitorExit[var2] (shouldn't be in output)
            return string2;
        }
    }

    protected static void resetGlobalSessionID() {
        Class<BaseDTO> class_ = BaseDTO.class;
        synchronized (BaseDTO.class) {
            if (globalIsInitialSession.booleanValue()) {
                globalIsInitialSession = false;
                // ** MonitorExit[var1] (shouldn't be in output)
                return;
            }
            globalSessionID = Utils.getRandomSessionNumber();
            // ** MonitorExit[var1] (shouldn't be in output)
            return;
        }
    }

    void addLocation(JSONObject jSONObject) {
        String string2;
        String string3;
        JSONObject jSONObject2 = new JSONObject();
        Location location = Properties.location;
        String string4 = UNKNOWN;
        if (location != null) {
            string4 = Double.toString((double)location.getLongitude());
            string2 = Double.toString((double)location.getLatitude());
            string3 = Long.toString((long)location.getTime());
        } else {
            string2 = string3 = string4;
        }
        try {
            jSONObject2.put("longitude", (Object)string4);
            jSONObject2.put("latitude", (Object)string2);
            jSONObject2.put("timestamp", (Object)string3);
            jSONObject.put("location", (Object)jSONObject2);
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject getBasicDataFixtureJson() {
        BaseDTO baseDTO = this;
        synchronized (baseDTO) {
            JSONObject jSONObject;
            block14 : {
                String string2;
                StringBuilder stringBuilder;
                block13 : {
                    block12 : {
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("sdkVersion", (Object)"5.2.4");
                            jSONObject.put("apiKey", (Object)Properties.API_KEY);
                            jSONObject.put("platform", (Object)"Android");
                            stringBuilder = new StringBuilder();
                            if (Properties.PHONE_BRAND == null) break block12;
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(Properties.PHONE_BRAND);
                            stringBuilder2.append(" ");
                            string2 = stringBuilder2.toString();
                            break block13;
                        }
                        catch (JSONException jSONException) {
                            jSONException.printStackTrace();
                            break block14;
                        }
                    }
                    string2 = "";
                }
                stringBuilder.append(string2);
                stringBuilder.append(Properties.PHONE_MODEL);
                jSONObject.put("device", (Object)stringBuilder.toString());
                jSONObject.put("osVersion", (Object)Properties.OS_VERSION);
                jSONObject.put("locale", (Object)Properties.LOCALE);
                jSONObject.put("uuid", (Object)Properties.UID);
                jSONObject.put("userIdentifier", (Object)Properties.userIdentifier);
                jSONObject.put("appEnvironment", (Object)Properties.applicationEnvironment);
                jSONObject.put("batteryLevel", Properties.BATTERY_LEVEL);
                jSONObject.put("carrier", (Object)Properties.CARRIER);
                jSONObject.put("remoteIP", (Object)"{%#@@#%}");
                jSONObject.put("appVersionCode", (Object)Properties.APP_VERSIONCODE);
                jSONObject.put("appVersionName", (Object)Properties.APP_VERSIONNAME);
                jSONObject.put("packageName", (Object)Properties.APP_PACKAGE);
                jSONObject.put("connection", (Object)Properties.CONNECTION);
                jSONObject.put("state", (Object)Properties.STATE);
                jSONObject.put("currentView", (Object)Properties.lastView);
                jSONObject.put("screenOrientation", (Object)Properties.SCREEN_ORIENTATION);
                jSONObject.put("msFromStart", (Object)this.msFromStart);
                jSONObject.put("session_id", (Object)this.sessionID);
                JSONObject jSONObject2 = new JSONObject();
                ExtraData extraData = Properties.extraData;
                if (extraData != null && !extraData.isEmpty()) {
                    for (Map.Entry entry : extraData.entrySet()) {
                        if (entry.getValue() == null) {
                            jSONObject2.put((String)entry.getKey(), (Object)"null");
                            continue;
                        }
                        jSONObject2.put((String)entry.getKey(), entry.getValue());
                    }
                }
                if (this.customData != null && !this.customData.isEmpty()) {
                    for (Map.Entry entry : this.customData.entrySet()) {
                        if (entry.getValue() == null) {
                            jSONObject2.put((String)entry.getKey(), (Object)"null");
                            continue;
                        }
                        jSONObject2.put((String)entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("extraData", (Object)jSONObject2);
                if (Properties.startedTransactions != null) {
                    jSONObject.put("transactions", (Object)Properties.startedTransactions.getTransactionsJson());
                }
                this.addLocation(jSONObject);
            }
            return jSONObject;
        }
    }

    public void resetSessionID() {
        BaseDTO baseDTO = this;
        synchronized (baseDTO) {
            BaseDTO.resetGlobalSessionID();
            this.sessionID = BaseDTO.getGlobalSessionID();
            return;
        }
    }
}

