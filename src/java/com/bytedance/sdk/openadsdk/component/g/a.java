/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.utils.f
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  com.bytedance.sdk.openadsdk.component.f
 *  com.bytedance.sdk.openadsdk.core.h
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.utils.h
 *  java.io.File
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.g;

import android.content.Context;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.f;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.b;
import java.io.File;
import org.json.JSONObject;

public class a {
    public static int a(q q2, int n2) {
        return n2 - q2.aC();
    }

    public static File a(Context context, String string, String string2) {
        return com.bytedance.sdk.component.utils.f.a((Context)context, (boolean)b.c(), (String)string, (String)string2);
    }

    public static File a(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(CacheDirFactory.getICacheDir((int)0).b());
        stringBuilder.append(File.separator);
        stringBuilder.append(string);
        return new File(stringBuilder.toString());
    }

    public static String a() {
        return com.bytedance.sdk.openadsdk.utils.h.a();
    }

    public static void a(Context context) {
        try {
            f.a((Context)context).a();
        }
        catch (Throwable throwable) {}
    }

    public static void a(File file) {
        if (file == null) {
            return;
        }
        try {
            com.bytedance.sdk.component.utils.f.b((File)file);
        }
        catch (Throwable throwable) {}
    }

    public static void a(JSONObject jSONObject, int n2) {
        try {
            String string = h.b().e();
            int n3 = h.b().f();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("app_name", (Object)string);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("@");
            stringBuilder.append(n3);
            jSONObject3.put("app_icon_id", (Object)stringBuilder.toString());
            jSONObject2.put("open_app_info", (Object)jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", o.d().u(String.valueOf((int)n2)));
                jSONObject2.put("video", (Object)jSONObject4);
                return;
            }
        }
        catch (Exception exception) {
            l.e((String)"TTAppOpenUtils", (String)exception.getMessage());
        }
    }

    public static File b(String string) {
        String string2 = f.a((Context)o.a()).b();
        return a.a(o.a(), string2, string);
    }

    public static String b() {
        return com.bytedance.sdk.component.utils.f.a((Context)o.a(), (boolean)b.c(), (String)f.a((Context)o.a()).b()).getAbsolutePath();
    }
}

