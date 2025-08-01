/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.foundation.tools.aa;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class o {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(int n2, int n3, int n4, int n5, int n6) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put("code", 0);
                jSONObject.put("message", (Object)"Sucess");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("rotateAngle", n2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("left", n3);
                jSONObject3.put("right", n4);
                jSONObject3.put("top", n5);
                jSONObject3.put("bottom", n6);
                jSONObject2.put("cutoutInfo", (Object)jSONObject3);
                jSONObject.put("data", (Object)jSONObject2);
                return jSONObject.toString();
            }
            catch (Exception exception) {
                aa.d((String)"JSONUtils", (String)exception.getMessage());
                return jSONObject.toString();
            }
        }
        catch (Throwable throwable2) {}
        aa.d((String)"JSONUtils", (String)throwable2.getMessage());
        try {
            jSONObject.put("code", 1);
            jSONObject.put("message", (Object)"Fail");
            return jSONObject.toString();
        }
        catch (JSONException jSONException) {
            aa.d((String)"JSONUtils", (String)jSONException.getMessage());
        }
        return jSONObject.toString();
    }

    public static ArrayList<String> a(JSONArray jSONArray) {
        if (jSONArray != null) {
            int n2 = jSONArray.length();
            ArrayList arrayList = new ArrayList(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                arrayList.add((Object)jSONArray.optString(i2));
            }
            return arrayList;
        }
        return null;
    }
}

