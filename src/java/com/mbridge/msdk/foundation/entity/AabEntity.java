/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.system.NoProGuard
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

public class AabEntity
implements NoProGuard,
Serializable {
    private static String TAG = "AabEntity";
    public int hlp;

    public static AabEntity parser(String string2) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(string2);
        }
        catch (Throwable throwable) {
            aa.d((String)TAG, (String)throwable.getMessage());
            return null;
        }
        AabEntity aabEntity = new AabEntity();
        if (jSONObject.has("hlp")) {
            aabEntity.setHlp(jSONObject.optInt("hlp"));
        }
        return aabEntity;
    }

    public int getHlp() {
        return this.hlp;
    }

    public void setHlp(int n2) {
        this.hlp = n2;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("hlp", this.hlp);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return jSONObject;
        }
    }
}

