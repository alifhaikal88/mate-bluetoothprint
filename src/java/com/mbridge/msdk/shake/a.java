/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.hardware.Sensor
 *  android.hardware.SensorEventListener
 *  android.hardware.SensorManager
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.same.a
 *  com.mbridge.msdk.foundation.same.report.k
 *  com.mbridge.msdk.foundation.same.report.q
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.mbridge.msdk.shake;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;

public final class a {
    private SensorManager a;

    private a() {
    }

    public static a a() {
        return a.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(SensorEventListener sensorEventListener) {
        Context context = b.d().g();
        if (context == null) return;
        try {
            if (this.a == null) {
                this.a = (SensorManager)context.getSystemService("sensor");
            }
            Sensor sensor = this.a.getDefaultSensor(1);
            this.a.registerListener(sensorEventListener, sensor, 2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            String string = exception.getMessage();
            if (context == null) return;
            try {
                if (TextUtils.isEmpty((CharSequence)string)) return;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("key=2000106&");
                boolean bl = TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.l);
                if (!bl) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("b=");
                    stringBuilder.append(com.mbridge.msdk.foundation.same.a.l);
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                }
                if (!TextUtils.isEmpty((CharSequence)com.mbridge.msdk.foundation.same.a.m)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("c=");
                    stringBuilder.append(com.mbridge.msdk.foundation.same.a.m);
                    stringBuilder.append("&");
                    stringBuffer.append(stringBuilder.toString());
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("reason=");
                stringBuilder.append(string);
                stringBuffer.append(stringBuilder.toString());
                if (k.a().c()) {
                    k.a().a(stringBuffer.toString());
                    return;
                }
                q.b((Context)context, (String)stringBuffer.toString());
                return;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public final void b(SensorEventListener sensorEventListener) {
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    private static final class a {
        static a a = new a();
    }

}

