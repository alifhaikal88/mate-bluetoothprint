/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.sensorinfo.SensorInfoError
 *  com.unity3d.services.core.sensorinfo.SensorInfoListener
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  com.unity3d.services.core.webview.bridge.WebViewExposed
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.Object
 *  org.json.JSONObject
 */
package com.unity3d.services.core.api;

import com.unity3d.services.core.sensorinfo.SensorInfoError;
import com.unity3d.services.core.sensorinfo.SensorInfoListener;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import org.json.JSONObject;

public class SensorInfo {
    @WebViewExposed
    public static void getAccelerometerData(WebViewCallback webViewCallback) {
        JSONObject jSONObject = SensorInfoListener.getAccelerometerData();
        if (jSONObject != null) {
            webViewCallback.invoke(new Object[]{jSONObject});
            return;
        }
        webViewCallback.error((Enum)SensorInfoError.ACCELEROMETER_DATA_NOT_AVAILABLE, new Object[0]);
    }

    @WebViewExposed
    public static void isAccelerometerActive(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{SensorInfoListener.isAccelerometerListenerActive()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void startAccelerometerUpdates(Integer n, WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{SensorInfoListener.startAccelerometerListener((int)n)};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void stopAccelerometerUpdates(WebViewCallback webViewCallback) {
        SensorInfoListener.stopAccelerometerListener();
        webViewCallback.invoke(new Object[0]);
    }
}

