/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Base64
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.a;

import android.util.Base64;
import com.ironsource.a.d;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class e
implements d {
    @Override
    public final String a(Map<String, Object> map) {
        try {
            String string = new JSONObject().put("table", (Object)"supersonic.adunitanalytics.ad_unit_events").put("data", (Object)new JSONObject(map)).toString();
            Object[] arrobject = new Object[]{"data", Base64.encodeToString((byte[])string.getBytes(), (int)2)};
            String string2 = String.format((String)"%s=%s", (Object[])arrobject);
            return string2;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return "";
        }
    }
}

