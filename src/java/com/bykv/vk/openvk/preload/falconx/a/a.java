/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.util.Log
 *  android.webkit.WebResourceResponse
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.falconx.a;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Map;

public final class a {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static WebResourceResponse a(InputStream inputStream, Map<String, String> map) {
        if (inputStream == null) return null;
        try {
            String string = (String)map.get((Object)"content-type");
            if (TextUtils.isEmpty((CharSequence)string)) {
                string = (String)map.get((Object)"Content-Type");
            }
            boolean bl = false;
            if (string != null) {
                bl = string.contains((CharSequence)"font/ttf");
            }
            if (Build.VERSION.SDK_INT >= 21 && bl) {
                return new WebResourceResponse(null, null, 200, "OK", map, inputStream);
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(null, null, inputStream);
            if (Build.VERSION.SDK_INT >= 21) {
                webResourceResponse.setResponseHeaders(map);
                return webResourceResponse;
            }
            Field field = webResourceResponse.getClass().getField("mResponseHeaders");
            field.setAccessible(true);
            field.set((Object)webResourceResponse, map);
            return webResourceResponse;
        }
        catch (Throwable throwable) {
            Log.e((String)"WebResourceUtils", (String)"getResponseWithHeaders error", (Throwable)throwable);
        }
        return null;
    }
}

