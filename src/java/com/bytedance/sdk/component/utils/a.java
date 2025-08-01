/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.c.a
 *  com.bytedance.sdk.component.utils.e
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.security.SecureRandom
 *  java.util.Random
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.e;
import com.bytedance.sdk.component.utils.l;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

public class a {
    public static String a() {
        String string2 = a.a(16);
        if (string2 == null || string2.length() != 32) {
            string2 = null;
        }
        return string2;
    }

    public static String a(int n2) {
        try {
            byte[] arrby = new byte[n2];
            a.a.nextBytes(arrby);
            String string2 = e.a((byte[])arrby);
            return string2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static String a(String string2, int n2) {
        if (string2 != null && string2.length() == n2) {
            int n3 = n2 / 2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2.substring(n3, n2));
            stringBuilder.append(string2.substring(0, n3));
            return stringBuilder.toString();
        }
        return null;
    }

    public static JSONObject a(String string2) {
        JSONObject jSONObject;
        block6 : {
            jSONObject = new JSONObject();
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return jSONObject;
            }
            try {
                String string3 = a.b(string2);
                if (TextUtils.isEmpty((CharSequence)string3)) break block6;
                jSONObject.put("message", (Object)string3);
                jSONObject.put("cypher", 3);
                return jSONObject;
            }
            catch (Throwable throwable) {
                try {
                    jSONObject.put("message", (Object)string2);
                    jSONObject.put("cypher", 0);
                    return jSONObject;
                }
                catch (Throwable throwable2) {
                    l.b((String)throwable2.getMessage());
                    return jSONObject;
                }
            }
        }
        jSONObject.put("message", (Object)string2);
        jSONObject.put("cypher", 0);
        return jSONObject;
    }

    public static JSONObject a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return a.a(jSONObject.toString());
    }

    public static String b() {
        String string2 = a.a(8);
        if (string2 == null || string2.length() != 16) {
            string2 = null;
        }
        return string2;
    }

    public static String b(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return string2;
        }
        String string3 = a.a();
        String string4 = a.a(string3, 32);
        String string5 = a.b();
        String string6 = null;
        if (string4 != null) {
            string6 = null;
            if (string5 != null) {
                string6 = com.bytedance.sdk.component.c.a.a((String)string2, (String)string5, (String)string4);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(3);
        stringBuilder.append(string3);
        stringBuilder.append(string5);
        stringBuilder.append(string6);
        return stringBuilder.toString();
    }

    public static String c(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2) && string2.length() >= 49) {
            String string3 = a.a(string2.substring(1, 33), 32);
            String string4 = string2.substring(33, 49);
            if (string4 != null && string3 != null) {
                string2 = com.bytedance.sdk.component.c.a.b((String)string2.substring(49), (String)string4, (String)string3);
            }
        }
        return string2;
    }

    public static Random c() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SecureRandom secureRandom = SecureRandom.getInstanceStrong();
                return secureRandom;
            }
            catch (Throwable throwable) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    static class a {
        static final Random a = a.c();
    }

}

