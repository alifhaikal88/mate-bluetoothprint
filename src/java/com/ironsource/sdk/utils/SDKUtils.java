/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.ActivityManager
 *  android.app.ActivityManager$RunningAppProcessInfo
 *  android.app.AlertDialog
 *  android.app.AlertDialog$Builder
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Environment
 *  android.text.TextUtils
 *  android.util.DisplayMetrics
 *  android.util.TypedValue
 *  android.view.View
 *  com.ironsource.sdk.utils.Logger
 *  java.io.File
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.math.BigInteger
 *  java.net.URLDecoder
 *  java.net.URLEncoder
 *  java.security.MessageDigest
 *  java.security.NoSuchAlgorithmException
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Objects
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.ironsource.environment.h;
import com.ironsource.sdk.controller.ControllerActivity;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.g.d;
import com.ironsource.sdk.g.f;
import com.ironsource.sdk.utils.Logger;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class SDKUtils {
    private static final String a = "SDKUtils";
    private static String b;
    private static String c;
    private static String d;
    private static int e = 0;
    private static String f;
    private static Map<String, String> g;
    private static String h = "";
    private static final AtomicInteger i;

    static {
        i = new AtomicInteger(1);
    }

    public static int convertDpToPx(int n2) {
        return (int)TypedValue.applyDimension((int)0, (float)n2, (DisplayMetrics)Resources.getSystem().getDisplayMetrics());
    }

    public static int convertPxToDp(int n2) {
        return (int)TypedValue.applyDimension((int)1, (float)n2, (DisplayMetrics)Resources.getSystem().getDisplayMetrics());
    }

    public static String decodeString(String string2) {
        try {
            String string3 = URLDecoder.decode((String)string2, (String)"UTF-8");
            return string3;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            String string4 = a;
            StringBuilder stringBuilder = new StringBuilder("Failed decoding string ");
            stringBuilder.append(unsupportedEncodingException.getMessage());
            Logger.d((String)string4, (String)stringBuilder.toString());
            return "";
        }
    }

    public static int dpToPx(long l2) {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        return (int)(0.5f + (float)l2 * displayMetrics.density);
    }

    public static String encodeString(String string2) {
        try {
            String string3 = URLEncoder.encode((String)string2, (String)"UTF-8").replace((CharSequence)"+", (CharSequence)"%20");
            return string3;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            return "";
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static byte[] encrypt(String string2) {
        MessageDigest messageDigest;
        block6 : {
            void var1_7;
            block8 : {
                void var3_4;
                block7 : {
                    messageDigest = MessageDigest.getInstance((String)"SHA-1");
                    try {
                        messageDigest.reset();
                        messageDigest.update(string2.getBytes("UTF-8"));
                        break block6;
                    }
                    catch (UnsupportedEncodingException unsupportedEncodingException) {
                        break block7;
                    }
                    catch (NoSuchAlgorithmException noSuchAlgorithmException) {
                        break block8;
                    }
                    catch (UnsupportedEncodingException unsupportedEncodingException) {
                        messageDigest = null;
                    }
                }
                var3_4.printStackTrace();
                break block6;
                catch (NoSuchAlgorithmException noSuchAlgorithmException) {
                    messageDigest = null;
                }
            }
            var1_7.printStackTrace();
        }
        if (messageDigest == null) return null;
        return messageDigest.digest();
    }

    public static String fetchDemandSourceId(f f2) {
        return SDKUtils.fetchDemandSourceId(f2.d);
    }

    public static String fetchDemandSourceId(JSONObject jSONObject) {
        String string2 = jSONObject.optString("demandSourceId");
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            return string2;
        }
        return jSONObject.optString("demandSourceName");
    }

    public static String flatMapToJsonAsString(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            Iterator iterator = map.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry entry = (Map.Entry)iterator.next();
                try {
                    jSONObject.putOpt((String)entry.getKey(), (Object)SDKUtils.encodeString((String)entry.getValue()));
                }
                catch (JSONException jSONException) {
                    String string2 = a;
                    StringBuilder stringBuilder = new StringBuilder("flatMapToJsonAsStringfailed ");
                    stringBuilder.append(jSONException.toString());
                    Logger.i((String)string2, (String)stringBuilder.toString());
                }
                iterator.remove();
            }
        }
        return jSONObject.toString();
    }

    public static int generateViewId() {
        if (Build.VERSION.SDK_INT < 17) {
            int n2;
            AtomicInteger atomicInteger;
            int n3;
            do {
                if ((n3 = (n2 = (atomicInteger = i).get()) + 1) <= 16777215) continue;
                n3 = 1;
            } while (!atomicInteger.compareAndSet(n2, n3));
            return n2;
        }
        return View.generateViewId();
    }

    public static int getActivityUIFlags(boolean bl) {
        int n2 = Build.VERSION.SDK_INT >= 14 ? 2 : 0;
        if (Build.VERSION.SDK_INT >= 16) {
            n2 |= 1796;
        }
        if (Build.VERSION.SDK_INT >= 19 && bl) {
            n2 |= 4096;
        }
        return n2;
    }

    public static String getAdvertiserId() {
        return b;
    }

    public static String getControllerConfig() {
        return f;
    }

    public static JSONObject getControllerConfigAsJSONObject() {
        String string2 = SDKUtils.getControllerConfig();
        try {
            JSONObject jSONObject = new JSONObject(string2);
            return jSONObject;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return new JSONObject();
        }
    }

    public static String getControllerUrl() {
        if (!TextUtils.isEmpty((CharSequence)d)) {
            return d;
        }
        return "";
    }

    public static int getDebugMode() {
        return e;
    }

    public static String getFileName(String string2) {
        String[] arrstring = string2.split(File.separator);
        String string3 = arrstring[-1 + arrstring.length].split("\\?")[0];
        try {
            String string4 = URLEncoder.encode((String)string3, (String)"UTF-8");
            return string4;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            unsupportedEncodingException.printStackTrace();
            return null;
        }
    }

    public static Map<String, String> getInitSDKParams() {
        return g;
    }

    public static String getLimitAdTracking() {
        return c;
    }

    public static String getMD5(String string2) {
        try {
            String string3 = new BigInteger(1, MessageDigest.getInstance((String)"MD5").digest(string2.getBytes())).toString(16);
            while (string3.length() < 32) {
                StringBuilder stringBuilder = new StringBuilder("0");
                stringBuilder.append(string3);
                string3 = stringBuilder.toString();
            }
            return string3;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            RuntimeException runtimeException;
            runtimeException = new RuntimeException((Throwable)noSuchAlgorithmException);
            throw runtimeException;
        }
    }

    public static int getMinOSVersionSupport() {
        return SDKUtils.getControllerConfigAsJSONObject().optInt("minOSVersionSupport");
    }

    public static JSONObject getNetworkConfiguration() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = SDKUtils.getControllerConfigAsJSONObject().getJSONObject("networkConfig");
            return jSONObject2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return jSONObject;
        }
    }

    public static JSONObject getOrientation(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orientation", (Object)SDKUtils.translateOrientation(h.o(context)));
            return jSONObject;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return jSONObject;
        }
    }

    public static d.e getProductType(String string2) {
        if (string2.equalsIgnoreCase(d.e.e.toString())) {
            return d.e.e;
        }
        if (string2.equalsIgnoreCase(d.e.c.toString())) {
            return d.e.c;
        }
        if (string2.equalsIgnoreCase(d.e.b.toString())) {
            return d.e.b;
        }
        return null;
    }

    public static String getSDKVersion() {
        return "7.5.2";
    }

    public static String getTesterParameters() {
        return h;
    }

    public static String getValueFromJsonObject(String string2, String string3) {
        try {
            String string4 = new JSONObject(string2).getString(string3);
            return string4;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static boolean isApplicationVisible(Context context) {
        String string2 = context.getPackageName();
        ActivityManager activityManager = (ActivityManager)context.getSystemService("activity");
        if (activityManager == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (!runningAppProcessInfo.processName.equalsIgnoreCase(string2) || runningAppProcessInfo.importance != 100) continue;
            return true;
        }
        return false;
    }

    public static boolean isExternalStorageAvailable() {
        boolean bl;
        bl = false;
        try {
            boolean bl2;
            String string2 = Environment.getExternalStorageState();
            if (!"mounted".equals((Object)string2) && !(bl2 = "mounted_ro".equals((Object)string2))) {
                return false;
            }
            bl = true;
        }
        catch (Exception exception) {}
        return bl;
    }

    public static boolean isIronSourceActivity(Activity activity) {
        return activity instanceof ControllerActivity || activity instanceof OpenUrlActivity;
        {
        }
    }

    public static void loadGoogleAdvertiserInfo(Context context) {
        String string2 = h.C(context);
        String string3 = h.D(context);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            b = string2;
        }
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            c = string3;
        }
    }

    public static Map<String, String> mergeHashMaps(Map<String, String>[] arrmap) {
        HashMap hashMap = new HashMap();
        if (arrmap == null) {
            return hashMap;
        }
        for (Map<String, String> map : arrmap) {
            if (map == null) continue;
            hashMap.putAll(map);
        }
        return hashMap;
    }

    public static JSONObject mergeJSONObjects(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (jSONObject != null) {
            jSONObject3 = new JSONObject(jSONObject.toString());
        }
        if (jSONObject2 != null) {
            jSONArray = jSONObject2.names();
        }
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                String string2 = jSONArray.getString(i2);
                jSONObject3.putOpt(string2, jSONObject2.opt(string2));
            }
        }
        return jSONObject3;
    }

    public static int pxToDp(long l2) {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        return (int)(0.5f + (float)l2 / displayMetrics.density);
    }

    public static String requireNonEmptyOrNull(String string2, String string3) {
        Objects.requireNonNull((Object)string2, (String)string3);
        return string2;
    }

    public static <T> T requireNonNull(T t2, String string2) {
        Objects.requireNonNull(t2, (String)string2);
        return t2;
    }

    public static void setControllerConfig(String string2) {
        f = string2;
    }

    public static void setControllerUrl(String string2) {
        d = string2;
    }

    public static void setDebugMode(int n2) {
        e = n2;
    }

    public static void setInitSDKParams(Map<String, String> map) {
        g = map;
    }

    public static void setTesterParameters(String string2) {
        h = string2;
    }

    public static void showNoInternetDialog(Context context) {
        new AlertDialog.Builder(context).setMessage((CharSequence)"No Internet Connection").setPositiveButton((CharSequence)"Ok", new DialogInterface.OnClickListener(){

            public final void onClick(DialogInterface dialogInterface, int n2) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    public static String translateDeviceOrientation(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                return "none";
            }
            return "landscape";
        }
        return "portrait";
    }

    public static String translateOrientation(int n2) {
        if (n2 != 1) {
            if (n2 != 2) {
                return "none";
            }
            return "landscape";
        }
        return "portrait";
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String translateRequestedOrientation(int n2) {
        if (n2 == 0) return "landscape";
        if (n2 == 1) return "portrait";
        if (n2 == 11) return "landscape";
        if (n2 == 12) return "portrait";
        switch (n2) {
            default: {
                return "none";
            }
            case 7: 
            case 9: {
                return "portrait";
            }
            case 6: 
            case 8: 
        }
        return "landscape";
    }

}

