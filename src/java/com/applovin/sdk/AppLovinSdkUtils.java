/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageManager
 *  android.content.res.Resources
 *  android.graphics.Point
 *  android.os.Build
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.util.DisplayMetrics
 *  android.util.TypedValue
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.impl.sdk.utils.g;
import com.applovin.sdk.AppLovinSdk;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class AppLovinSdkUtils {
    private static final Handler a = new Handler(Looper.getMainLooper());

    public static int dpToPx(Context context, int n2) {
        return (int)TypedValue.applyDimension((int)1, (float)n2, (DisplayMetrics)context.getResources().getDisplayMetrics());
    }

    public static boolean isFireOS(Context context) {
        return "amazon".equalsIgnoreCase(Build.MANUFACTURER) || AppLovinSdkUtils.isFireTv(context);
        {
        }
    }

    public static boolean isFireTv(Context context) {
        return context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
    }

    public static boolean isSdkVersionGreaterThanOrEqualTo(String string2) {
        return AppLovinSdk.VERSION_CODE >= Utils.toVersionCode(string2);
    }

    public static boolean isTablet(Context context) {
        Point point = g.a(context);
        return Math.min((int)point.x, (int)point.y) >= AppLovinSdkUtils.dpToPx(context, 600);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean isTv(Context context) {
        String string2;
        if (AppLovinSdkUtils.isFireTv(context)) {
            return true;
        }
        PackageManager packageManager = context.getPackageManager();
        if (g.d()) {
            string2 = "android.software.leanback";
            do {
                return packageManager.hasSystemFeature(string2);
                break;
            } while (true);
        }
        string2 = "android.hardware.type.television";
        return packageManager.hasSystemFeature(string2);
    }

    public static boolean isValidString(String string2) {
        return true ^ TextUtils.isEmpty((CharSequence)string2);
    }

    public static int pxToDp(Context context, int n2) {
        return (int)Math.ceil((double)((float)n2 / context.getResources().getDisplayMetrics().density));
    }

    public static void runOnUiThread(Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(false, runnable);
    }

    public static void runOnUiThread(boolean bl, Runnable runnable) {
        if (!bl && Utils.isMainThread()) {
            runnable.run();
            return;
        }
        a.post(runnable);
    }

    public static void runOnUiThreadDelayed(Runnable runnable, long l2) {
        AppLovinSdkUtils.runOnUiThreadDelayed(runnable, l2, a);
    }

    public static void runOnUiThreadDelayed(Runnable runnable, long l2, Handler handler) {
        if (l2 > 0L) {
            handler.postDelayed(runnable, l2);
            return;
        }
        if (Utils.isMainThread()) {
            runnable.run();
            return;
        }
        handler.post(runnable);
    }

    public static Map<String, String> toMap(JSONObject jSONObject) throws JSONException {
        return JsonUtils.toStringMap(jSONObject);
    }

    public static final class Size {
        public static final Size ZERO = new Size(0, 0);
        private int a;
        private int b;

        private Size() {
        }

        public Size(int n2, int n3) {
            this.a = n2;
            this.b = n3;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof Size)) {
                return false;
            }
            Size size = (Size)object;
            return this.a == size.getWidth() && this.b == size.getHeight();
        }

        public int getHeight() {
            return this.b;
        }

        public int getWidth() {
            return this.a;
        }

        public int hashCode() {
            int n2 = this.b;
            int n3 = this.a;
            return n2 ^ (n3 << 16 | n3 >>> 16);
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.a);
            stringBuilder.append("x");
            stringBuilder.append(this.b);
            return stringBuilder.toString();
        }
    }

}

