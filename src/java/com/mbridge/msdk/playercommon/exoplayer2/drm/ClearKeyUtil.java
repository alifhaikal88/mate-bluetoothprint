/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

final class ClearKeyUtil {
    private static final String TAG = "ClearKeyUtil";

    private ClearKeyUtil() {
    }

    public static byte[] adjustRequestData(byte[] arrby) {
        if (Util.SDK_INT >= 27) {
            return arrby;
        }
        return Util.getUtf8Bytes((String)ClearKeyUtil.base64ToBase64Url(Util.fromUtf8Bytes((byte[])arrby)));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static byte[] adjustResponseData(byte[] arrby) {
        if (Util.SDK_INT >= 27) {
            return arrby;
        }
        try {
            JSONObject jSONObject = new JSONObject(Util.fromUtf8Bytes((byte[])arrby));
            StringBuilder stringBuilder = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                if (i2 != 0) {
                    stringBuilder.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                stringBuilder.append("{\"k\":\"");
                stringBuilder.append(ClearKeyUtil.base64UrlToBase64(jSONObject2.getString("k")));
                stringBuilder.append("\",\"kid\":\"");
                stringBuilder.append(ClearKeyUtil.base64UrlToBase64(jSONObject2.getString("kid")));
                stringBuilder.append("\",\"kty\":\"");
                stringBuilder.append(jSONObject2.getString("kty"));
                stringBuilder.append("\"}");
            }
            stringBuilder.append("]}");
            return Util.getUtf8Bytes((String)stringBuilder.toString());
        }
        catch (JSONException jSONException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to adjust response data: ");
            stringBuilder.append(Util.fromUtf8Bytes((byte[])arrby));
            Log.e((String)TAG, (String)stringBuilder.toString(), (Throwable)jSONException);
            return arrby;
        }
    }

    private static String base64ToBase64Url(String string) {
        return string.replace('+', '-').replace('/', '_');
    }

    private static String base64UrlToBase64(String string) {
        return string.replace('-', '+').replace('_', '/');
    }
}

