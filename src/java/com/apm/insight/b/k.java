/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.os.MessageQueue
 *  com.apm.insight.c
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.b;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.apm.insight.c;
import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class k {
    private static MessageQueue a;
    private static Field b;
    private static Field c;

    protected static Message a(Message message) {
        Field field = c;
        if (field == null) {
            try {
                Field field2;
                c = field2 = Class.forName((String)"android.os.Message").getDeclaredField("next");
                field2.setAccessible(true);
                Message message2 = (Message)c.get((Object)message);
                return message2;
            }
            catch (Exception exception) {
                return null;
            }
        }
        try {
            Message message3 = (Message)field.get((Object)message);
            return message3;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static Message a(MessageQueue messageQueue) {
        Field field = b;
        if (field == null) {
            try {
                Field field2;
                b = field2 = Class.forName((String)"android.os.MessageQueue").getDeclaredField("mMessages");
                field2.setAccessible(true);
                Message message = (Message)b.get((Object)messageQueue);
                return message;
            }
            catch (Exception exception) {
                return null;
            }
        }
        try {
            Message message = (Message)field.get((Object)messageQueue);
            return message;
        }
        catch (Exception exception) {
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static MessageQueue a() {
        Looper looper;
        block6 : {
            MessageQueue messageQueue;
            block5 : {
                block4 : {
                    if (a != null) return a;
                    if (Looper.getMainLooper() == null) return a;
                    looper = Looper.getMainLooper();
                    if (looper != Looper.myLooper()) break block4;
                    messageQueue = Looper.myQueue();
                    break block5;
                }
                if (Build.VERSION.SDK_INT < 23) break block6;
                messageQueue = looper.getQueue();
            }
            a = messageQueue;
            return a;
        }
        try {
            Field field = looper.getClass().getDeclaredField("mQueue");
            field.setAccessible(true);
            a = (MessageQueue)field.get((Object)looper);
            return a;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static JSONArray a(int n2, long l2) {
        MessageQueue messageQueue = k.a();
        JSONArray jSONArray = new JSONArray();
        if (messageQueue == null) {
            return jSONArray;
        }
        try {
            MessageQueue messageQueue2 = messageQueue;
            // MONITORENTER : messageQueue2
        }
        catch (Throwable throwable) {
            c.a().a("NPTH_CATCH", throwable);
            return jSONArray;
        }
        Message message = k.a(messageQueue);
        if (message == null) {
            // MONITOREXIT : messageQueue2
            return jSONArray;
        }
        int n3 = 0;
        int n4 = 0;
        while (message != null && n3 < n2) {
            JSONObject jSONObject;
            ++n3;
            ++n4;
            jSONObject = k.a(message, l2);
            try {
                jSONObject.put("id", n4);
            }
            catch (JSONException jSONException) {}
            jSONArray.put((Object)jSONObject);
            message = k.a(message);
        }
        // MONITOREXIT : messageQueue2
        return jSONArray;
    }

    private static JSONObject a(Message message, long l2) {
        JSONObject jSONObject = new JSONObject();
        if (message == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("when", message.getWhen() - l2);
            if (message.getCallback() != null) {
                jSONObject.put("callback", (Object)String.valueOf((Object)message.getCallback()));
            }
            jSONObject.put("what", message.what);
            if (message.getTarget() != null) {
                jSONObject.put("target", (Object)String.valueOf((Object)message.getTarget()));
            } else {
                jSONObject.put("barrier", message.arg1);
            }
            jSONObject.put("arg1", message.arg1);
            jSONObject.put("arg2", message.arg2);
            if (message.obj != null) {
                jSONObject.put("obj", message.obj);
                return jSONObject;
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        return jSONObject;
    }
}

