/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.webkit.JavascriptInterface
 *  com.ironsource.sdk.utils.Logger
 *  com.ironsource.sdk.utils.SDKUtils
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.sdk.controller.A;
import com.ironsource.sdk.controller.d;
import com.ironsource.sdk.controller.w;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

final class i {
    private static final String c = "com.ironsource.sdk.controller.i";
    private final d a;
    private final w b;

    i(d d2, w w2) {
        this.a = d2;
        this.b = w2;
    }

    private static String a(String string, String string2, String string3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("functionName", (Object)SDKUtils.encodeString((String)string));
            jSONObject.put("params", (Object)SDKUtils.encodeString((String)string2));
            jSONObject.put("hash", (Object)SDKUtils.encodeString((String)string3));
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public final void messageHandler(String string, String string2, String string3) {
        try {
            String string4 = c;
            StringBuilder stringBuilder = new StringBuilder("messageHandler(");
            stringBuilder.append(string);
            stringBuilder.append(" ");
            stringBuilder.append(string3);
            stringBuilder.append(")");
            Logger.i((String)string4, (String)stringBuilder.toString());
            if (this.b.a(string, string2, string3)) {
                this.a.a(string, string2);
                return;
            }
            d d2 = this.a;
            String string5 = i.a(string, string2, string3);
            if (d2.a != null) {
                A.d d3 = d2.a;
                String string6 = A.a(d3.a, "unauthorizedMessage", string5, null, null);
                A.a(d3.a, string6);
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            String string7 = c;
            StringBuilder stringBuilder = new StringBuilder("messageHandler failed with exception ");
            stringBuilder.append(exception.getMessage());
            Logger.i((String)string7, (String)stringBuilder.toString());
            return;
        }
    }
}

