/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.hardware.Sensor
 *  android.hardware.SensorEvent
 *  android.hardware.SensorEventListener
 *  android.hardware.SensorManager
 *  com.unity3d.services.core.properties.ClientProperties
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.core.sensorinfo;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.ClientProperties;
import org.json.JSONException;
import org.json.JSONObject;

public class SensorInfoListener
implements SensorEventListener {
    private static SensorInfoListener _accelerometerListener;
    private static Sensor _accelerometerSensor;
    private static SensorEvent _latestAccelerometerEvent;

    public static JSONObject getAccelerometerData() {
        if (_latestAccelerometerEvent != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", (double)SensorInfoListener._latestAccelerometerEvent.values[0]);
                jSONObject.put("y", (double)SensorInfoListener._latestAccelerometerEvent.values[1]);
                jSONObject.put("z", (double)SensorInfoListener._latestAccelerometerEvent.values[2]);
                return jSONObject;
            }
            catch (JSONException jSONException) {
                DeviceLog.exception("JSON error while constructing accelerometer data", (Exception)((Object)jSONException));
                return jSONObject;
            }
        }
        return null;
    }

    public static boolean isAccelerometerListenerActive() {
        return _accelerometerListener != null;
    }

    public static boolean startAccelerometerListener(int n2) {
        Sensor sensor;
        if (_accelerometerListener == null) {
            _accelerometerListener = new SensorInfoListener();
        }
        SensorManager sensorManager = (SensorManager)ClientProperties.getApplicationContext().getSystemService("sensor");
        _accelerometerSensor = sensor = sensorManager.getDefaultSensor(1);
        return sensorManager.registerListener((SensorEventListener)_accelerometerListener, sensor, n2);
    }

    public static void stopAccelerometerListener() {
        if (_accelerometerListener != null) {
            ((SensorManager)ClientProperties.getApplicationContext().getSystemService("sensor")).unregisterListener((SensorEventListener)_accelerometerListener);
            _accelerometerListener = null;
        }
    }

    public void onAccuracyChanged(Sensor sensor, int n2) {
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            _latestAccelerometerEvent = sensorEvent;
        }
    }
}

