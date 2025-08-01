/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.splunk.mint;

import android.content.Context;
import android.content.SharedPreferences;
import com.splunk.mint.Logger;
import com.splunk.mint.Properties;
import com.splunk.mint.RemoteSettingsData;
import org.json.JSONObject;

class RemoteSettings {
    private static final String DEVSETTINGS = "devSettings";
    private static final String EVENTLEVEL = "eventLevel";
    private static final String HASHCODE = "hashCode";
    private static final String LOGLEVEL = "logLevel";
    private static final String NETWORKMONITORING = "netMonitoring";
    private static final String REMOTESETTINGS_API = "1";
    private static final String REMOTESETTINGS_NAME = "remSetVer";
    private static final String SESSIONTIME = "sessionTime";
    private static final String SHARED_PREFERENSES_NAME = "REMOTESETTINGSSETTINGS";

    RemoteSettings() {
    }

    protected static final RemoteSettingsData convertJsonToRemoteSettings(String string2) {
        if (string2 != null) {
            RemoteSettingsData remoteSettingsData;
            block6 : {
                if (string2.length() < 1) {
                    return null;
                }
                remoteSettingsData = new RemoteSettingsData();
                JSONObject jSONObject = new JSONObject(string2).optJSONObject("remSetVer1");
                if (jSONObject == null) break block6;
                try {
                    remoteSettingsData.logLevel = jSONObject.optInt(LOGLEVEL);
                    remoteSettingsData.eventLevel = jSONObject.optInt(EVENTLEVEL);
                    remoteSettingsData.netMonitoring = jSONObject.optBoolean(NETWORKMONITORING);
                    remoteSettingsData.sessionTime = jSONObject.optInt(SESSIONTIME);
                    if (jSONObject.optJSONObject(DEVSETTINGS) != null) {
                        remoteSettingsData.devSettings = jSONObject.optJSONObject(DEVSETTINGS).toString();
                    }
                    remoteSettingsData.hashCode = jSONObject.optString("hash");
                }
                catch (Exception exception) {
                    Logger.logError("Could not convert json to remote data");
                    Logger.logInfo(exception.getMessage());
                }
            }
            return remoteSettingsData;
        }
        return null;
    }

    protected static final RemoteSettingsData loadRemoteSettings(Context context) {
        RemoteSettingsData remoteSettingsData = new RemoteSettingsData();
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENSES_NAME, 0);
        if (sharedPreferences == null) {
            return null;
        }
        remoteSettingsData.logLevel = sharedPreferences.getInt(LOGLEVEL, Properties.RemoteSettingsProps.logLevel.intValue());
        if (remoteSettingsData.logLevel == null) {
            remoteSettingsData.logLevel = Properties.RemoteSettingsProps.logLevel;
        }
        remoteSettingsData.eventLevel = sharedPreferences.getInt(EVENTLEVEL, Properties.RemoteSettingsProps.eventLevel.intValue());
        if (remoteSettingsData.eventLevel == null) {
            remoteSettingsData.eventLevel = Properties.RemoteSettingsProps.eventLevel;
        }
        remoteSettingsData.netMonitoring = sharedPreferences.getBoolean(NETWORKMONITORING, Properties.RemoteSettingsProps.netMonitoringEnabled.booleanValue());
        if (remoteSettingsData.netMonitoring == null) {
            remoteSettingsData.netMonitoring = Properties.RemoteSettingsProps.netMonitoringEnabled;
        }
        remoteSettingsData.sessionTime = sharedPreferences.getInt(SESSIONTIME, Properties.RemoteSettingsProps.sessionTime.intValue());
        if (remoteSettingsData.sessionTime == null) {
            remoteSettingsData.sessionTime = Properties.RemoteSettingsProps.sessionTime;
        }
        remoteSettingsData.devSettings = sharedPreferences.getString(DEVSETTINGS, Properties.RemoteSettingsProps.devSettings.toString());
        if (remoteSettingsData.devSettings == null) {
            remoteSettingsData.devSettings = Properties.RemoteSettingsProps.devSettings.toString();
        }
        remoteSettingsData.hashCode = sharedPreferences.getString(HASHCODE, Properties.RemoteSettingsProps.hashCode);
        if (remoteSettingsData.hashCode == null) {
            remoteSettingsData.hashCode = Properties.RemoteSettingsProps.hashCode;
        }
        return remoteSettingsData;
    }

    protected static final void saveAndLoadRemoteSettings(Context context, RemoteSettingsData remoteSettingsData) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENSES_NAME, 0);
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editor = sharedPreferences.edit();
        if (editor == null) {
            return;
        }
        try {
            if (remoteSettingsData.logLevel != null && remoteSettingsData.logLevel > 0) {
                editor.putInt(LOGLEVEL, remoteSettingsData.logLevel.intValue());
                Properties.RemoteSettingsProps.logLevel = remoteSettingsData.logLevel;
            }
            if (remoteSettingsData.eventLevel != null && remoteSettingsData.eventLevel > 0) {
                editor.putInt(EVENTLEVEL, remoteSettingsData.eventLevel.intValue());
                Properties.RemoteSettingsProps.eventLevel = remoteSettingsData.eventLevel;
            }
            if (remoteSettingsData.netMonitoring != null) {
                editor.putBoolean(NETWORKMONITORING, remoteSettingsData.netMonitoring.booleanValue());
                Properties.RemoteSettingsProps.netMonitoringEnabled = remoteSettingsData.netMonitoring;
            }
            if (remoteSettingsData.sessionTime != null && remoteSettingsData.sessionTime > 0) {
                editor.putInt(SESSIONTIME, remoteSettingsData.sessionTime.intValue());
                Properties.RemoteSettingsProps.sessionTime = remoteSettingsData.sessionTime;
            }
            if (remoteSettingsData.devSettings != null) {
                editor.putString(DEVSETTINGS, remoteSettingsData.devSettings);
                Properties.RemoteSettingsProps.devSettings = new JSONObject(remoteSettingsData.devSettings);
            }
            if (remoteSettingsData.hashCode != null && remoteSettingsData.hashCode.length() > 1) {
                editor.putString(HASHCODE, remoteSettingsData.hashCode);
                Properties.RemoteSettingsProps.hashCode = remoteSettingsData.hashCode;
            }
        }
        catch (Exception exception) {
            Logger.logError("Could not save remote data");
            Logger.logInfo(exception.getMessage());
        }
        editor.apply();
    }
}

