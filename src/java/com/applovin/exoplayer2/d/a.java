/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.exoplayer2.d;

import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

final class a {
    private static String a(String string) {
        return string.replace('+', '-').replace('/', '_');
    }

    public static byte[] a(byte[] arrby) {
        if (ai.a >= 27) {
            return arrby;
        }
        return ai.c((String)a.a(ai.a((byte[])arrby)));
    }

    private static String b(String string) {
        return string.replace('-', '+').replace('_', '/');
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static byte[] b(byte[] arrby) {
        if (ai.a >= 27) {
            return arrby;
        }
        try {
            JSONObject jSONObject = new JSONObject(ai.a((byte[])arrby));
            StringBuilder stringBuilder = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                if (i2 != 0) {
                    stringBuilder.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                stringBuilder.append("{\"k\":\"");
                stringBuilder.append(a.b(jSONObject2.getString("k")));
                stringBuilder.append("\",\"kid\":\"");
                stringBuilder.append(a.b(jSONObject2.getString("kid")));
                stringBuilder.append("\",\"kty\":\"");
                stringBuilder.append(jSONObject2.getString("kty"));
                stringBuilder.append("\"}");
            }
            stringBuilder.append("]}");
            return ai.c((String)stringBuilder.toString());
        }
        catch (JSONException jSONException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to adjust response data: ");
            stringBuilder.append(ai.a((byte[])arrby));
            q.c((String)"ClearKeyUtil", (String)stringBuilder.toString(), (Throwable)jSONException);
            return arrby;
        }
    }
}

