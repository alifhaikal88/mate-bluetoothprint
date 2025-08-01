/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Point
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.DisplayMetrics
 *  android.view.Display
 *  android.view.WindowManager
 *  com.iab.omid.library.bytedance2.internal.e
 *  com.iab.omid.library.bytedance2.utils.d
 *  com.iab.omid.library.bytedance2.walking.a
 *  com.iab.omid.library.bytedance2.walking.a$a
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.NoSuchFieldError
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Iterator
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.iab.omid.library.bytedance2.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.OutputDeviceStatus;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.utils.d;
import com.iab.omid.library.bytedance2.walking.a;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    private static WindowManager a;
    private static String[] b;
    static float c;

    static {
        b = new String[]{"x", "y", "width", "height"};
        c = Resources.getSystem().getDisplayMetrics().density;
    }

    static float a(int n2) {
        return (float)n2 / c;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static b a(JSONObject jSONObject) {
        float f2;
        int n2 = Build.VERSION.SDK_INT;
        float f3 = 0.0f;
        if (n2 >= 17) {
            if (a != null) {
                Point point = new Point(0, 0);
                a.getDefaultDisplay().getRealSize(point);
                f3 = c.a(point.x);
                f2 = c.a(point.y);
                return new b(f3, f2);
            }
        } else {
            JSONArray jSONArray = jSONObject.optJSONArray("childViews");
            if (jSONArray != null) {
                int n3 = jSONArray.length();
                float f4 = 0.0f;
                int n4 = 0;
                do {
                    if (n4 >= n3) {
                        f2 = f4;
                        return new b(f3, f2);
                    }
                    JSONObject jSONObject2 = jSONArray.optJSONObject(n4);
                    if (jSONObject2 != null) {
                        double d2 = jSONObject2.optDouble("x");
                        double d3 = jSONObject2.optDouble("y");
                        double d4 = jSONObject2.optDouble("width");
                        double d5 = jSONObject2.optDouble("height");
                        f3 = Math.max((float)f3, (float)((float)(d2 + d4)));
                        f4 = Math.max((float)f4, (float)((float)(d3 + d5)));
                    }
                    ++n4;
                } while (true);
            }
        }
        f2 = 0.0f;
        return new b(f3, f2);
    }

    public static JSONObject a(int n2, int n3, int n4, int n5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", (double)c.a(n2));
            jSONObject.put("y", (double)c.a(n3));
            jSONObject.put("width", (double)c.a(n4));
            jSONObject.put("height", (double)c.a(n5));
            return jSONObject;
        }
        catch (JSONException jSONException) {
            d.a((String)"Error with creating viewStateObject", (Exception)((Object)jSONException));
            return jSONObject;
        }
    }

    public static void a(Context context) {
        if (context != null) {
            c = context.getResources().getDisplayMetrics().density;
            a = (WindowManager)context.getSystemService("window");
        }
    }

    public static void a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        boolean bl = c.a(outputDeviceStatus);
        try {
            jSONObject.put("noOutputDevice", bl);
            return;
        }
        catch (JSONException jSONException) {
            d.a((String)"Error with setting output device status", (Exception)((Object)jSONException));
            return;
        }
    }

    public static void a(JSONObject jSONObject, a.a a2) {
        e e2 = a2.a();
        JSONArray jSONArray = new JSONArray();
        Iterator iterator = a2.b().iterator();
        while (iterator.hasNext()) {
            jSONArray.put((Object)((String)iterator.next()));
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", (Object)jSONArray);
            jSONObject.put("friendlyObstructionClass", (Object)e2.d());
            jSONObject.put("friendlyObstructionPurpose", (Object)e2.b());
            jSONObject.put("friendlyObstructionReason", (Object)e2.a());
            return;
        }
        catch (JSONException jSONException) {
            d.a((String)"Error with setting friendly obstruction", (Exception)((Object)jSONException));
            return;
        }
    }

    public static void a(JSONObject jSONObject, Boolean bl) {
        try {
            jSONObject.put("hasWindowFocus", (Object)bl);
            return;
        }
        catch (JSONException jSONException) {
            d.a((String)"Error with setting has window focus", (Exception)((Object)jSONException));
            return;
        }
    }

    public static void a(JSONObject jSONObject, String string2) {
        try {
            jSONObject.put("adSessionId", (Object)string2);
            return;
        }
        catch (JSONException jSONException) {
            d.a((String)"Error with setting ad session id", (Exception)((Object)jSONException));
            return;
        }
    }

    public static void a(JSONObject jSONObject, String string2, Object object) {
        void var3_5;
        try {
            jSONObject.put(string2, object);
            return;
        }
        catch (JSONException jSONException) {
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("JSONException during JSONObject.put for name [");
        stringBuilder.append(string2);
        stringBuilder.append("]");
        d.a((String)stringBuilder.toString(), (Exception)var3_5);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray jSONArray = jSONObject.optJSONArray("childViews");
            if (jSONArray == null) {
                jSONArray = new JSONArray();
                jSONObject.put("childViews", (Object)jSONArray);
            }
            jSONArray.put((Object)jSONObject2);
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }

    private static boolean a(OutputDeviceStatus outputDeviceStatus) {
        return a.a[outputDeviceStatus.ordinal()] == 1;
    }

    private static boolean a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        if (jSONArray != null) {
            if (jSONArray2 == null) {
                return false;
            }
            return jSONArray.length() == jSONArray2.length();
        }
        return false;
    }

    public static void b(JSONObject jSONObject) {
        b b2 = c.a(jSONObject);
        try {
            jSONObject.put("width", (double)b2.a);
            jSONObject.put("height", (double)b2.b);
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }

    public static void b(JSONObject jSONObject, String string2) {
        try {
            jSONObject.put("notVisibleReason", (Object)string2);
            return;
        }
        catch (JSONException jSONException) {
            d.a((String)"Error with setting not visible reason", (Exception)((Object)jSONException));
            return;
        }
    }

    private static boolean b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArray = jSONObject.optJSONArray("childViews");
        JSONArray jSONArray2 = jSONObject2.optJSONArray("childViews");
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        if (!c.a(jSONArray, jSONArray2)) {
            return false;
        }
        for (int j = 0; j < jSONArray.length(); ++j) {
            if (c.h(jSONArray.optJSONObject(j), jSONArray2.optJSONObject(j))) continue;
            return false;
        }
        return true;
    }

    private static boolean c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray jSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        if (!c.a(jSONArray, jSONArray2)) {
            return false;
        }
        for (int j = 0; j < jSONArray.length(); ++j) {
            if (jSONArray.optString(j, "").equals((Object)jSONArray2.optString(j, ""))) continue;
            return false;
        }
        return true;
    }

    private static boolean d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf((boolean)jSONObject.optBoolean("hasWindowFocus")).equals((Object)jSONObject2.optBoolean("hasWindowFocus"));
    }

    private static boolean e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf((boolean)jSONObject.optBoolean("noOutputDevice")).equals((Object)jSONObject2.optBoolean("noOutputDevice"));
    }

    private static boolean f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String string2 : b) {
            if (jSONObject.optDouble(string2) == jSONObject2.optDouble(string2)) continue;
            return false;
        }
        return true;
    }

    private static boolean g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals((Object)jSONObject2.optString("adSessionId", ""));
    }

    public static boolean h(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject != null) {
            if (jSONObject2 == null) {
                return false;
            }
            return c.f(jSONObject, jSONObject2) && c.g(jSONObject, jSONObject2) && c.e(jSONObject, jSONObject2) && c.d(jSONObject, jSONObject2) && c.c(jSONObject, jSONObject2) && c.b(jSONObject, jSONObject2);
        }
        return false;
    }

    private static class b {
        final float a;
        final float b;

        b(float f2, float f3) {
            this.a = f2;
            this.b = f3;
        }
    }

}

