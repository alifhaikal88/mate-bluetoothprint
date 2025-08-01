/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.ActivityManager
 *  android.app.ActivityManager$RunningAppProcessInfo
 *  android.app.AlertDialog
 *  android.app.AlertDialog$Builder
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.content.Intent
 *  android.content.pm.ActivityInfo
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.ResolveInfo
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.icu.util.VersionInfo
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Build$VERSION_CODES
 *  android.os.Looper
 *  android.provider.Settings
 *  android.provider.Settings$System
 *  android.text.TextUtils
 *  android.view.Display
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.view.Window
 *  android.view.WindowManager
 *  android.webkit.WebView
 *  android.widget.Toast
 *  com.applovin.impl.a.a
 *  com.applovin.impl.mediation.a.a
 *  com.applovin.impl.sdk.AppLovinAdBase
 *  com.applovin.impl.sdk.AppLovinAdServiceImpl
 *  com.applovin.impl.sdk.ad.AppLovinAdImpl
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.impl.sdk.ad.f
 *  com.applovin.impl.sdk.w
 *  com.applovin.impl.sdk.z
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.sdk.AppLovinAd
 *  com.applovin.sdk.AppLovinAdSize
 *  com.applovin.sdk.AppLovinAdType
 *  com.applovin.sdk.AppLovinSdkSettings
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.io.ByteArrayOutputStream
 *  java.io.Closeable
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Iterable
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.NoSuchFieldException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  java.lang.reflect.Method
 *  java.net.HttpURLConnection
 *  java.net.NetworkInterface
 *  java.text.DecimalFormat
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.Date
 *  java.util.Enumeration
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.TreeMap
 *  java.util.zip.GZIPOutputStream
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.icu.util.VersionInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Toast;
import com.applovin.impl.mediation.d.c;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.ad.f;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.d.a;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.d;
import com.applovin.impl.sdk.utils.g;
import com.applovin.impl.sdk.w;
import com.applovin.impl.sdk.z;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

public abstract class Utils {
    public static final int BYTES_PER_KB = 1000;
    public static final String KEY_AD_VALUES = "ad_values";
    public static final String MACRO_CLCODE = "{CLCODE}";
    public static final String MACRO_CLICK_X = "{CLICK_X}";
    public static final String MACRO_CLICK_Y = "{CLICK_Y}";
    private static final String MACRO_EVENT_ID = "{EVENT_ID}";
    public static final String MACRO_IS_VIDEO_CLICK = "{IS_VIDEO_CLICK}";
    public static final String MACRO_SCREEN_HEIGHT = "{SCREEN_HEIGHT}";
    public static final String MACRO_SCREEN_WIDTH = "{SCREEN_WIDTH}";
    public static final String PLAY_STORE_PACKAGE_NAME = "com.android.vending";
    public static final String PLAY_STORE_SCHEME = "market";
    private static final String SDK_EXTRA_PARAM_RUN_IN_RELEASE_MODE = "run_in_release_mode";
    private static final String SDK_EXTRA_PARAM_USER_AGENT_COLLECTION_ENABLED = "user_agent_collection_enabled";
    private static final String TAG = "Utils";
    private static final DecimalFormat decimalFormat = new DecimalFormat();
    public static Boolean isDspDemoApp;
    public static Boolean isExoPlayerEligible;

    public static boolean bitMaskContainsFlag(long l2, long l3) {
        return (l2 & l3) != 0L;
    }

    public static List<Uri> checkCachedResourcesExist(boolean bl, e e2, n n2, Context context) {
        if (e2 instanceof com.applovin.impl.a.a) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Uri uri : new ArrayList((Collection)e2.A())) {
            boolean bl2 = n2.aa() != null ? n2.aa().b(uri.getLastPathSegment(), context) : n2.ab().b(uri.getLastPathSegment(), context);
            if (bl2) continue;
            if (w.a()) {
                w w2 = n2.A();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Cached HTML asset missing: ");
                stringBuilder.append((Object)uri);
                w2.e(TAG, stringBuilder.toString());
            }
            arrayList.add((Object)uri);
        }
        if (bl) {
            Uri uri = e2.h();
            boolean bl3 = n2.aa() != null ? n2.aa().b(uri.getLastPathSegment(), context) : n2.ab().b(uri.getLastPathSegment(), context);
            if (!bl3) {
                if (w.a()) {
                    w w3 = n2.A();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Cached video missing: ");
                    stringBuilder.append((Object)uri);
                    w3.e(TAG, stringBuilder.toString());
                }
                arrayList.add((Object)uri);
            }
        }
        return arrayList;
    }

    public static boolean checkClassExistence(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return false;
        }
        try {
            Class.forName((String)string);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static boolean checkClassesExistence(List<String> list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            if (!Utils.checkClassExistence((String)iterator.next())) continue;
            return true;
        }
        return false;
    }

    public static boolean checkExoPlayerEligibility(n n2) {
        if (isExoPlayerEligible == null) {
            int n3 = Utils.tryToGetExoPlayerVersionCode();
            int n4 = n2.a(b.cD);
            boolean bl = Utils.checkClassExistence("com.google.android.exoplayer2.ui.PlayerView") && n3 >= n2.a(b.cC) && (n4 < 0 || n3 <= n4);
            isExoPlayerEligible = bl;
        }
        return isExoPlayerEligible;
    }

    public static void close(Closeable closeable, n n2) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
            return;
        }
        catch (Throwable throwable) {
            if (n2 != null && w.a()) {
                w w2 = n2.A();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to close stream: ");
                stringBuilder.append((Object)closeable);
                w2.b(TAG, stringBuilder.toString(), throwable);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int compare(String string, String string2) {
        int n2;
        String[] arrstring;
        String[] arrstring2;
        int n3;
        int n4;
        block9 : {
            int n5;
            block8 : {
                String string3 = StringUtils.toDigitsOnlyVersionString(string);
                String string4 = StringUtils.toDigitsOnlyVersionString(string2);
                try {
                    int n6 = Build.VERSION.SDK_INT;
                    n2 = -1;
                    if (n6 >= 24) {
                        n5 = VersionInfo.getInstance((String)string3).compareTo(VersionInfo.getInstance((String)string4));
                        if (n5 == 0) {
                            return n5;
                        }
                        break block8;
                    }
                    arrstring2 = string3.split("\\.");
                    arrstring = string4.split("\\.");
                    n3 = Math.max((int)arrstring2.length, (int)arrstring.length);
                    n4 = 0;
                    break block9;
                }
                catch (Throwable throwable) {
                    if (!w.a()) return 0;
                    w.c((String)TAG, (String)"Failed to process version string.", (Throwable)throwable);
                    return 0;
                }
            }
            if (n5 <= 0) return n2;
            return 1;
        }
        while (n4 < n3) {
            int n7;
            int n8;
            boolean bl = StringUtils.isValidString(arrstring2[n4]);
            String string5 = "0";
            String string6 = bl ? arrstring2[n4] : string5;
            if (StringUtils.isValidString(arrstring[n4])) {
                string5 = arrstring[n4];
            }
            if ((n7 = n4 < arrstring2.length ? Integer.parseInt((String)string6) : 0) < (n8 = n4 < arrstring.length ? Integer.parseInt((String)string5) : 0)) {
                return n2;
            }
            if (n7 > n8) {
                return 1;
            }
            ++n4;
        }
        return 0;
    }

    public static void disconnect(HttpURLConnection httpURLConnection, n n2) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            httpURLConnection.disconnect();
            return;
        }
        catch (Throwable throwable) {
            if (n2 != null && w.a()) {
                w w2 = n2.A();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to disconnect connection: ");
                stringBuilder.append((Object)httpURLConnection);
                w2.b(TAG, stringBuilder.toString(), throwable);
            }
            return;
        }
    }

    public static String encodeUrlMap(Map<String, String> treeMap, boolean bl) {
        if (treeMap != null && !treeMap.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            if (bl) {
                TreeMap treeMap2 = new TreeMap((Comparator)new Comparator<String>(){

                    public int a(String string, String string2) {
                        return string.compareToIgnoreCase(string2);
                    }

                    public /* synthetic */ int compare(Object object, Object object2) {
                        return this.a((String)object, (String)object2);
                    }
                });
                treeMap2.putAll(treeMap);
                treeMap = treeMap2;
            }
            for (Map.Entry entry : treeMap.entrySet()) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append("&");
                }
                stringBuilder.append(entry.getKey());
                stringBuilder.append('=');
                stringBuilder.append(entry.getValue());
            }
            return stringBuilder.toString();
        }
        return "";
    }

    private static long floatToLong(float f2) {
        return Math.round((float)f2);
    }

    public static String formatDoubleValue(double d2, int n2) {
        decimalFormat.setMaximumFractionDigits(n2);
        return decimalFormat.format(d2);
    }

    /*
     * Exception decompiling
     */
    private static List<Class> generateClassesList(List<String> var0, n var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl14 : ALOAD_3 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public static int getAlwaysFinishActivitiesSetting(Context context) {
        g.b();
        return Settings.System.getInt((ContentResolver)context.getContentResolver(), (String)"always_finish_activities", (int)0);
    }

    public static String getAndroidOSInfo() {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Build.VERSION.RELEASE);
            stringBuilder.append(" (");
            stringBuilder.append(Utils.getAndroidSdkCodename());
            stringBuilder.append(" - API ");
            stringBuilder.append(Build.VERSION.SDK_INT);
            stringBuilder.append(")");
            String string = stringBuilder.toString();
            return string;
        }
        catch (Throwable throwable) {
            if (w.a()) {
                w.c((String)TAG, (String)"Unable to get Android OS info", (Throwable)throwable);
            }
            return "";
        }
    }

    public static String getAndroidSdkCodename() {
        Field[] arrfield = Build.VERSION_CODES.class.getFields();
        int n2 = arrfield.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                Field field = arrfield[i2];
                if (field.getInt(null) != Build.VERSION.SDK_INT) continue;
                String string = field.getName();
                return string;
            }
            catch (Throwable throwable) {
                if (!w.a()) break;
                w.c((String)TAG, (String)"Unable to get Android SDK codename", (Throwable)throwable);
                break;
            }
        }
        return "";
    }

    public static boolean getBooleanForProbability(int n2) {
        boolean bl = false;
        if (n2 > 0) {
            if (n2 > 100) {
                return false;
            }
            int n3 = 1 + (int)(100.0 * Math.random());
            bl = false;
            if (n3 <= n2) {
                bl = true;
            }
        }
        return bl;
    }

    public static String getCurrentAdServeId(Object object) {
        if (object instanceof com.applovin.impl.mediation.a.a) {
            return ((com.applovin.impl.mediation.a.a)object).f();
        }
        if (c.a(object)) {
            return ((e)object).L();
        }
        return null;
    }

    public static Field getField(Class class_, String string) {
        try {
            Field field = class_.getDeclaredField(string);
            return field;
        }
        catch (NoSuchFieldException noSuchFieldException) {
            Class class_2 = class_.getSuperclass();
            if (class_2 == null) {
                return null;
            }
            return Utils.getField(class_2, string);
        }
    }

    public static String getFileName(Uri uri) {
        return TextUtils.join((CharSequence)"_", (Iterable)uri.getPathSegments());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Map<String, String> getMetaData(AppLovinSdkSettings appLovinSdkSettings) {
        Field field;
        try {
            field = Utils.getField(appLovinSdkSettings.getClass(), "metaData");
            if (field == null) return (Map)field.get((Object)appLovinSdkSettings);
        }
        catch (Throwable throwable) {
            return null;
        }
        field.setAccessible(true);
        return (Map)field.get((Object)appLovinSdkSettings);
    }

    public static int getOrientation(Context context) {
        Configuration configuration;
        Resources resources;
        if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            return configuration.orientation;
        }
        return 0;
    }

    public static List<a> getPostbacks(String string, JSONObject jSONObject, String string2, String string3, n n2) {
        return Utils.getPostbacks(string, jSONObject, string2, null, string3, n2);
    }

    public static List<a> getPostbacks(String string, JSONObject jSONObject, String string2, String string3, Map<String, String> map, n n2) {
        return Utils.getPostbacks(string, jSONObject, string2, (Map<String, String>)Collections.emptyMap(), string3, map, false, n2);
    }

    public static List<a> getPostbacks(String string, JSONObject jSONObject, String string2, Map<String, String> map, String string3, n n2) {
        return Utils.getPostbacks(string, jSONObject, string2, map, string3, null, false, n2);
    }

    public static List<a> getPostbacks(String string, JSONObject jSONObject, String string2, Map<String, String> hashMap, String string3, Map<String, String> map, boolean bl, n n2) {
        if (hashMap == null) {
            hashMap = new HashMap(1);
        }
        HashMap hashMap2 = hashMap;
        hashMap2.put((Object)MACRO_CLCODE, (Object)string2);
        return Utils.getPostbacks(string, jSONObject, (Map<String, String>)hashMap2, string3, map, bl, n2);
    }

    public static List<a> getPostbacks(String string, JSONObject jSONObject, Map<String, String> map, String string2, n n2) {
        return Utils.getPostbacks(string, jSONObject, map, string2, null, n2);
    }

    public static List<a> getPostbacks(String string, JSONObject jSONObject, Map<String, String> map, String string2, Map<String, String> map2, n n2) {
        return Utils.getPostbacks(string, jSONObject, map, string2, map2, false, n2);
    }

    public static List<a> getPostbacks(String string, JSONObject jSONObject, Map<String, String> map, String string2, Map<String, String> map2, boolean bl, n n2) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, string, new JSONObject());
        ArrayList arrayList = new ArrayList(1 + jSONObject2.length());
        if (StringUtils.isValidString(string2)) {
            arrayList.add((Object)new a(string2, null, map2, bl));
        }
        if (jSONObject2.length() > 0) {
            Iterator iterator = jSONObject2.keys();
            while (iterator.hasNext()) {
                try {
                    String string3 = (String)iterator.next();
                    if (TextUtils.isEmpty((CharSequence)string3)) continue;
                    String string4 = jSONObject2.optString(string3);
                    String string5 = StringUtils.replace(string3, map);
                    if (!TextUtils.isEmpty((CharSequence)string4)) {
                        string4 = StringUtils.replace(string4, map);
                    }
                    arrayList.add((Object)new a(string5, string4, map2, bl));
                }
                catch (Throwable throwable) {
                    if (!w.a()) continue;
                    n2.A().b(TAG, "Failed to create and add postback url.", throwable);
                }
            }
        }
        return arrayList;
    }

    public static View getRootView(View view) {
        if (view == null) {
            return null;
        }
        View view2 = view.getRootView();
        if (view2 == null) {
            return null;
        }
        View view3 = view2.findViewById(16908290);
        if (view3 != null) {
            view2 = view3;
        }
        return view2;
    }

    public static int getRotation(Context context) {
        WindowManager windowManager = (WindowManager)context.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        return windowManager.getDefaultDisplay().getRotation();
    }

    public static long getServerAdjustedUnixTimestampMillis(n n2) {
        long l2 = n2.a(b.eq);
        long l3 = n2.a(b.er);
        long l4 = System.currentTimeMillis();
        if (l2 > 0L && l3 > 0L) {
            l4 += l2 - l3;
        }
        return l4;
    }

    public static String getString(Class class_, String string) {
        try {
            Field field = Utils.getField(class_, string);
            field.setAccessible(true);
            String string2 = (String)field.get(null);
            return string2;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static String getUserEngagementSdkVersion() {
        try {
            String string = (String)Class.forName((String)"com.applovin.sdk.userengagement.impl.api.AppLovinUserEngagementSdkImpl").getMethod("getVersion", new Class[0]).invoke(null, new Object[0]);
            return string;
        }
        catch (Throwable throwable) {
            return "";
        }
    }

    public static int getVideoCompletionPercent(JSONObject jSONObject) {
        int n2 = JsonUtils.getInt(jSONObject, "video_completion_percent", -1);
        if (n2 >= 0 && n2 <= 100) {
            return n2;
        }
        return 95;
    }

    public static com.applovin.impl.sdk.ad.d getZone(JSONObject jSONObject, n n2) {
        return com.applovin.impl.sdk.ad.d.a(AppLovinAdSize.fromString((String)JsonUtils.getString(jSONObject, "ad_size", null)), AppLovinAdType.fromString((String)JsonUtils.getString(jSONObject, "ad_type", null)), JsonUtils.getString(jSONObject, "zone_id", null));
    }

    public static byte[] gzip(byte[] arrby) throws IOException {
        if (arrby != null && arrby.length != 0) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(arrby.length);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream((OutputStream)byteArrayOutputStream);
            gZIPOutputStream.write(arrby);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }

    public static boolean hasAndroidCoreJsonLibrary(n n2) {
        if (g.c()) {
            try {
                JSONObject.wrap((Object)JSONObject.NULL);
            }
            catch (Throwable throwable) {
                if (w.a()) {
                    n2.A().a(TAG, "Failed to wrap JSONObject with exception", throwable);
                }
                return false;
            }
        }
        return true;
    }

    public static boolean isAppLovinTestEnvironment(Context context) {
        return d.a(context).a("applovin.sdk.is_test_environment");
    }

    public static boolean isBML(AppLovinAdSize appLovinAdSize) {
        return appLovinAdSize == AppLovinAdSize.BANNER || appLovinAdSize == AppLovinAdSize.MREC || appLovinAdSize == AppLovinAdSize.LEADER || appLovinAdSize == AppLovinAdSize.CROSS_PROMO;
        {
        }
    }

    public static boolean isCurrentProcessInForeground() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo;
        block3 : {
            runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            try {
                ActivityManager.getMyMemoryState((ActivityManager.RunningAppProcessInfo)runningAppProcessInfo);
            }
            catch (Throwable throwable) {
                if (!w.a()) break block3;
                w.c((String)TAG, (String)"Exception thrown while getting memory state.", (Throwable)throwable);
            }
        }
        return runningAppProcessInfo.importance == 100 || runningAppProcessInfo.importance == 200;
        {
        }
    }

    public static boolean isDeepLinkPlusUrl(Uri uri) {
        if (uri == null) {
            return false;
        }
        boolean bl = "applovin".equalsIgnoreCase(uri.getScheme());
        boolean bl2 = false;
        if (bl) {
            boolean bl3 = "com.applovin.sdk".equalsIgnoreCase(uri.getHost());
            bl2 = false;
            if (bl3) {
                boolean bl4 = "/adservice/deeplink".equals((Object)uri.getPath());
                bl2 = false;
                if (bl4) {
                    bl2 = true;
                }
            }
        }
        return bl2;
    }

    public static boolean isDomainWhitelisted(String string, List<String> list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            if (!string.startsWith((String)iterator.next())) continue;
            return true;
        }
        return false;
    }

    public static boolean isDspDemoApp(Context context) {
        if (isDspDemoApp == null) {
            isDspDemoApp = "com.applovin.apps.dspdemo".equals((Object)context.getPackageName());
        }
        return isDspDemoApp;
    }

    public static boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean isProguardRulesOmitted() {
        try {
            Class.forName((String)"com.applovin.sdk.AppLovinSdk");
            return false;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return true;
        }
    }

    public static boolean isPubInDebugMode(Context context, n n2) {
        String string = (String)n2.p().getExtraParameters().get((Object)SDK_EXTRA_PARAM_RUN_IN_RELEASE_MODE);
        if (StringUtils.isValidString(string) && Boolean.parseBoolean((String)string)) {
            return false;
        }
        int n3 = 2 & context.getApplicationInfo().flags;
        boolean bl = false;
        if (n3 != 0) {
            bl = true;
        }
        return bl;
    }

    public static boolean isTestApp(Context context) {
        String string = context.getPackageName();
        return "com.revolverolver.fliptrickster".equals((Object)string) || "com.mindstormstudios.idlemakeover".equals((Object)string);
        {
        }
    }

    public static boolean isUserAgentCollectionEnabled(n n2) {
        String string = (String)n2.p().getExtraParameters().get((Object)SDK_EXTRA_PARAM_USER_AGENT_COLLECTION_ENABLED);
        if (StringUtils.isValidString(string)) {
            return Boolean.parseBoolean((String)string);
        }
        return true;
    }

    public static boolean isVPNConnected() {
        block3 : {
            try {
                Enumeration enumeration = NetworkInterface.getNetworkInterfaces();
                while (enumeration.hasMoreElements()) {
                    boolean bl;
                    String string = ((NetworkInterface)enumeration.nextElement()).getDisplayName();
                    if (!string.contains((CharSequence)"tun") && !string.contains((CharSequence)"ppp") && !(bl = string.contains((CharSequence)"ipsec"))) continue;
                    return true;
                }
            }
            catch (Throwable throwable) {
                if (!w.a()) break block3;
                w.c((String)TAG, (String)"Unable to check Network Interfaces", (Throwable)throwable);
            }
        }
        return false;
    }

    public static boolean isVerboseLoggingConfigured() {
        Context context = n.M();
        if (context != null) {
            return d.a(context).a("applovin.sdk.verbose_logging");
        }
        return false;
    }

    public static boolean isVerboseLoggingEnabled(Context context) {
        if (context == null) {
            context = n.M();
        }
        if (context != null) {
            return d.a(context).a("applovin.sdk.verbose_logging", false);
        }
        return false;
    }

    public static boolean isVideoMutedInitially(n n2) {
        if (n2.a(b.ct).booleanValue()) {
            return n2.p().isMuted();
        }
        return n2.a(b.cr);
    }

    public static boolean isViewInChildView(View view, View view2) {
        if (view == view2) {
            return true;
        }
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup)view2;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); ++i2) {
                if (!Utils.isViewInChildView(view, viewGroup.getChildAt(i2))) continue;
                return true;
            }
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean isViewInTopActivity(View view, Activity activity) {
        View view2;
        if (activity == null) return false;
        if (view == null) {
            return false;
        }
        Window window = activity.getWindow();
        if (window != null) {
            view2 = window.getDecorView();
            do {
                return Utils.isViewInChildView(view, view2);
                break;
            } while (true);
        }
        View view3 = activity.findViewById(16908290);
        if (view3 == null) return false;
        view2 = view3.getRootView();
        return Utils.isViewInChildView(view, view2);
    }

    public static int kilobytesToByes(int n2) {
        return n2 * 1000;
    }

    public static void maybeHandleNoFillResponseForPublisher(String string, MaxAdFormat maxAdFormat, JSONObject jSONObject, n n2) {
        if (jSONObject.has("no_fill_reason") && w.a()) {
            Object object = JsonUtils.getObject(jSONObject, "no_fill_reason", new Object());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\n**************************************************\nNO FILL received:\n..ID: \"");
            stringBuilder.append(string);
            stringBuilder.append("\"\n..FORMAT: \"");
            stringBuilder.append(maxAdFormat.getLabel());
            stringBuilder.append("\"\n..SDK KEY: \"");
            stringBuilder.append(n2.z());
            stringBuilder.append("\"\n..PACKAGE NAME: \"");
            stringBuilder.append(n2.L().getPackageName());
            stringBuilder.append("\"\n..Reason: ");
            stringBuilder.append(object);
            stringBuilder.append("\n**************************************************\n");
            String string2 = stringBuilder.toString();
            n2.A().e("AppLovinSdk", string2);
        }
    }

    public static void maybeLogCustomDataSizeLimit(String string, String string2) {
        if (string != null && string.length() > Utils.kilobytesToByes(8)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Provided custom data parameter longer than supported (");
            stringBuilder.append(string.length());
            stringBuilder.append(" bytes, ");
            stringBuilder.append(Utils.kilobytesToByes(8));
            stringBuilder.append(" maximum)");
            w.h((String)string2, (String)stringBuilder.toString());
        }
    }

    public static AppLovinAd maybeRetrieveNonDummyAd(AppLovinAd appLovinAd, n n2) {
        if (appLovinAd instanceof f) {
            f f2 = (f)appLovinAd;
            AppLovinAd appLovinAd2 = n2.u().dequeueAd(f2.getAdZone());
            if (w.a()) {
                w w2 = n2.A();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Dequeued ad for dummy ad: ");
                stringBuilder.append((Object)appLovinAd2);
                w2.b(TAG, stringBuilder.toString());
            }
            if (appLovinAd2 != null) {
                f2.a(appLovinAd2);
                ((AppLovinAdImpl)appLovinAd2).setDummyAd(f2);
                return appLovinAd2;
            }
            appLovinAd = f2.a();
        }
        return appLovinAd;
    }

    public static double millisToSeconds(long l2) {
        double d2 = l2;
        Double.isNaN((double)d2);
        return d2 / 1000.0;
    }

    public static boolean objectIsOfType(Object object, List<String> list, n n2) {
        if (list == null) {
            return false;
        }
        Iterator iterator = Utils.generateClassesList(list, n2).iterator();
        while (iterator.hasNext()) {
            if (!((Class)iterator.next()).isInstance(object)) continue;
            if (object instanceof Map) {
                for (Map.Entry entry : ((Map)object).entrySet()) {
                    if (!(entry.getKey() instanceof String)) {
                        if (w.a()) {
                            n2.A().b(TAG, "Invalid key type used. Map keys should be of type String.");
                        }
                        return false;
                    }
                    if (Utils.objectIsOfType(entry.getValue(), list, n2)) continue;
                    return false;
                }
            } else if (object instanceof List) {
                Iterator iterator2 = ((List)object).iterator();
                while (iterator2.hasNext()) {
                    if (Utils.objectIsOfType(iterator2.next(), list, n2)) continue;
                    return false;
                }
            }
            return true;
        }
        if (w.a()) {
            w w2 = n2.A();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Object '");
            stringBuilder.append(object);
            stringBuilder.append("' does not match any of the required types '");
            stringBuilder.append(list);
            stringBuilder.append("'.");
            w2.b(TAG, stringBuilder.toString());
        }
        return false;
    }

    public static boolean openUri(Context context, Uri uri, n n2) {
        boolean bl;
        block6 : {
            if (uri == null) {
                return false;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", uri);
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                if (PLAY_STORE_SCHEME.equals((Object)intent.getScheme())) {
                    intent.setPackage(PLAY_STORE_PACKAGE_NAME);
                }
                n2.ad().c();
                context.startActivity(intent);
                bl = true;
            }
            catch (Throwable throwable) {
                boolean bl2 = w.a();
                bl = false;
                if (!bl2) break block6;
                w w2 = n2.A();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to open \"");
                stringBuilder.append((Object)uri);
                stringBuilder.append("\".");
                w2.b(TAG, stringBuilder.toString(), throwable);
            }
        }
        if (!bl) {
            n2.ad().d();
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    public static long parseColor(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10.1 : LDC2_W : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public static void putObjectForStringIfValid(String string, String string2, Map map) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            map.put((Object)string, (Object)string2);
        }
    }

    public static void renameKeyInObjectMap(String string, String string2, Map<String, Object> map) {
        if (map.containsKey((Object)string)) {
            map.put((Object)string2, map.get((Object)string));
            map.remove((Object)string);
        }
    }

    public static String retrieveLauncherActivityFullyQualifiedName(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setPackage(context.getPackageName());
        List list = context.getPackageManager().queryIntentActivities(intent, 0);
        if (!list.isEmpty()) {
            return ((ResolveInfo)list.get((int)0)).activityInfo.name;
        }
        return null;
    }

    public static Activity retrieveParentActivity(View view, n n2) {
        if (view == null) {
            return null;
        }
        for (int i2 = 0; i2 < 1000; ++i2) {
            try {
                Context context = view.getContext();
                if (context instanceof Activity) {
                    return (Activity)context;
                }
                ViewParent viewParent = view.getParent();
                if (viewParent instanceof View) {
                    view = (View)viewParent;
                    continue;
                }
                return null;
            }
            catch (Throwable throwable) {
                if (!w.a()) break;
                n2.A().b(TAG, "Encountered error while retrieving activity from view", throwable);
                break;
            }
        }
        return null;
    }

    public static Object sanitizeSuperProperty(Object object, n n2) {
        int n3;
        if (object instanceof Map) {
            Map map = (Map)object;
            HashMap hashMap = new HashMap(map.size());
            for (Map.Entry entry : map.entrySet()) {
                Object object2 = entry.getKey();
                String string = object2 instanceof String ? (String)object2 : String.valueOf((Object)object2);
                hashMap.put((Object)string, Utils.sanitizeSuperProperty(entry.getValue(), n2));
            }
            return hashMap;
        }
        if (object instanceof List) {
            List list = (List)object;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                arrayList.add(Utils.sanitizeSuperProperty(iterator.next(), n2));
            }
            return arrayList;
        }
        if (object instanceof Date) {
            return String.valueOf((long)((Date)object).getTime());
        }
        String string = String.valueOf((Object)object);
        if (object instanceof String ? (n3 = n2.a(b.be).intValue()) > 0 && string.length() > n3 : object instanceof Uri && (n3 = n2.a(b.bf).intValue()) > 0 && string.length() > n3) {
            string = string.substring(0, n3);
        }
        return string;
    }

    public static float secondsToMillis(float f2) {
        return f2 * 1000.0f;
    }

    public static long secondsToMillisLong(float f2) {
        return Utils.floatToLong(Utils.secondsToMillis(f2));
    }

    public static String shortenKey(String string) {
        if (string != null && string.length() > 4) {
            return string.substring(string.length() - 4);
        }
        return "NOKEY";
    }

    public static void showAlert(String string, String string2, Context context) {
        new AlertDialog.Builder(context).setTitle((CharSequence)string).setMessage((CharSequence)string2).setNegativeButton(17039370, null).create().show();
    }

    public static void showToast(final String string, Context context) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                Toast toast = Toast.makeText((Context)Context.this, (CharSequence)string, (int)0);
                toast.setMargin(0.0f, 0.1f);
                toast.show();
            }
        });
    }

    public static void showToast(String string, MaxAd maxAd, Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(maxAd.getFormat().getLabel());
        stringBuilder.append(": ");
        stringBuilder.append(string);
        Toast.makeText((Context)context, (CharSequence)stringBuilder.toString(), (int)1).show();
    }

    public static Map<String, String> stringifyObjectMap(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (map != null) {
            if (map.isEmpty()) {
                return hashMap;
            }
            for (Map.Entry entry : map.entrySet()) {
                hashMap.put(entry.getKey(), (Object)String.valueOf((Object)entry.getValue()));
            }
        }
        return hashMap;
    }

    public static Map<String, String> toUrlSafeMap(Map<String, String> map, n n2) {
        HashMap hashMap = new HashMap(map);
        for (String string : hashMap.keySet()) {
            String string2 = (String)hashMap.get((Object)string);
            if (string2 == null) continue;
            hashMap.put((Object)string, (Object)StringUtils.encodeUriString(string2, n2));
        }
        return hashMap;
    }

    public static int toVersionCode(String string) {
        String[] arrstring = string.replaceAll("-beta", ".").split("\\.");
        int n2 = arrstring.length;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = arrstring[i2];
            if (string2.length() > 2) {
                if (w.a()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Version number components cannot be longer than two digits -> ");
                    stringBuilder.append(string);
                    w.i((String)TAG, (String)stringBuilder.toString());
                }
                return n3;
            }
            n3 = n3 * 100 + Integer.parseInt((String)string2);
        }
        if (!string.contains((CharSequence)"-beta")) {
            n3 = 99 + n3 * 100;
        }
        return n3;
    }

    public static double tryParseDouble(String string, double d2) {
        try {
            double d3 = Double.parseDouble((String)string);
            return d3;
        }
        catch (Throwable throwable) {
            if (w.a()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to parse double from String: ");
                stringBuilder.append(string);
                w.c((String)TAG, (String)stringBuilder.toString(), (Throwable)throwable);
            }
            return d2;
        }
    }

    public static WebView tryToCreateWebView(Context context, String string) {
        try {
            WebView webView = new WebView(context);
            return webView;
        }
        catch (Throwable throwable) {
            if (w.a()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to initialize WebView for ");
                stringBuilder.append(string);
                stringBuilder.append(".");
                w.c((String)TAG, (String)stringBuilder.toString(), (Throwable)throwable);
            }
            return null;
        }
    }

    public static int tryToGetExoPlayerVersionCode() {
        try {
            Field field = Utils.getField(Class.forName((String)"com.google.android.exoplayer2.ExoPlayerLibraryInfo"), "VERSION_INT");
            field.setAccessible(true);
            int n2 = (Integer)field.get(null);
            return n2;
        }
        catch (Exception exception) {
            return -1;
        }
    }

    public static String urlStringWithoutQueryParameters(String string) {
        Uri uri = Uri.parse((String)string);
        return new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
    }

    public static void validateAdSdkKey(AppLovinAd appLovinAd, n n2) {
        String string;
        if (!(appLovinAd instanceof AppLovinAdBase)) {
            return;
        }
        AppLovinAdBase appLovinAdBase = (AppLovinAdBase)appLovinAd;
        String string2 = n2.z();
        if (!string2.equals((Object)(string = appLovinAdBase.getSdk().z()))) {
            if (w.a()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Ad was loaded from sdk with key: ");
                stringBuilder.append(string);
                stringBuilder.append(", but is being rendered from sdk with key: ");
                stringBuilder.append(string2);
                w.i((String)"AppLovinAd", (String)stringBuilder.toString());
            }
            n2.T().a(com.applovin.impl.sdk.d.f.l);
        }
    }

}

