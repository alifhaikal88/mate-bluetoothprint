/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  com.safedk.android.utils.Logger
 *  com.unity3d.services.core.broadcast.BroadcastEvent
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Set
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.core.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.safedk.android.utils.Logger;
import com.unity3d.services.core.broadcast.BroadcastEvent;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class BroadcastEventReceiver
extends BroadcastReceiver {
    private String _name;

    public BroadcastEventReceiver(String string) {
        this._name = string;
    }

    public void onReceive(Context context, Intent intent) {
        Logger.d((String)"UnityCore|SafeDK: Execution> Lcom/unity3d/services/core/broadcast/BroadcastEventReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        this.safedk_BroadcastEventReceiver_onReceive_d9ba5b668f7fff3d584a0f30254d6561(context, intent);
    }

    public void safedk_BroadcastEventReceiver_onReceive_d9ba5b668f7fff3d584a0f30254d6561(Context context, Intent intent) {
        WebViewApp webViewApp;
        String string = intent.getAction();
        if (string == null) {
            return;
        }
        String string2 = intent.getDataString() != null ? intent.getDataString() : "";
        JSONObject jSONObject = new JSONObject();
        try {
            if (intent.getExtras() != null) {
                Bundle bundle = intent.getExtras();
                for (String string3 : bundle.keySet()) {
                    jSONObject.put(string3, bundle.get(string3));
                }
            }
        }
        catch (JSONException jSONException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("JSONException when composing extras for broadcast action ");
            stringBuilder.append(string);
            stringBuilder.append(": ");
            stringBuilder.append(jSONException.getMessage());
            DeviceLog.debug(stringBuilder.toString());
        }
        if ((webViewApp = WebViewApp.getCurrentApp()) != null) {
            if (!webViewApp.isWebAppLoaded()) {
                return;
            }
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.BROADCAST;
            BroadcastEvent broadcastEvent = BroadcastEvent.ACTION;
            Object[] arrobject = new Object[]{this._name, string, string2, jSONObject};
            webViewApp.sendEvent(webViewEventCategory, (Enum)broadcastEvent, arrobject);
        }
    }
}

