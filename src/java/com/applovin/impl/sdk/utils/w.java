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
 *  android.icu.util.VersionInfo
 *  android.net.Uri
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
 *  android.webkit.WebViewClient
 *  android.widget.Toast
 *  com.applovin.impl.mediation.d.c
 *  com.applovin.impl.sdk.AppLovinAdServiceImpl
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.e
 *  com.applovin.impl.sdk.utils.m
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdWaterfallInfo
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.MaxMediatedNetworkInfo
 *  com.applovin.sdk.AppLovinAdType
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.io.ByteArrayInputStream
 *  java.io.ByteArrayOutputStream
 *  java.io.Closeable
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Double
 *  java.lang.IllegalArgumentException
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
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  java.net.HttpURLConnection
 *  java.net.NetworkInterface
 *  java.text.DecimalFormat
 *  java.util.ArrayList
 *  java.util.Arrays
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
 *  java.util.zip.GZIPInputStream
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
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.applovin.impl.c.a;
import com.applovin.impl.mediation.d.c;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.ab;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.ad.f;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.u;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.e;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.m;
import com.applovin.impl.sdk.utils.w$$ExternalSyntheticLambda0;
import com.applovin.impl.sdk.utils.w$$ExternalSyntheticLambda1;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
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
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

public abstract class w {
    public static Boolean a;
    private static final String[] b;
    private static final String[] c;
    private static final String[] d;
    private static final int[] e;
    private static final DecimalFormat f;

    public static /* synthetic */ int $r8$lambda$97qKWGt5BzRcXRoxBI7l6pxr3x8(String string, String string2) {
        return w.c(string, string2);
    }

    static {
        b = new String[]{" second ago", " minute ago", " hour ago", " day ago", " week ago", " month ago"};
        c = new String[]{" seconds ago", " minutes ago", " hours ago", " days ago", " weeks ago", " months ago"};
        d = new String[]{"s", "m", "h", "d", "w", "mth"};
        e = new int[]{60, 60, 24, 7, 4, 12};
        f = new DecimalFormat();
    }

    public static double a(long l2) {
        double d2 = l2;
        Double.isNaN((double)d2);
        return d2 / 1000.0;
    }

    public static double a(String string, double d2) {
        try {
            double d3 = Double.parseDouble((String)string);
            return d3;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to parse double from String: ");
            stringBuilder.append(string);
            y.c("Utils", stringBuilder.toString(), throwable);
            return d2;
        }
    }

    public static float a(float f2) {
        return f2 * 1000.0f;
    }

    public static int a(int n2) {
        return n2 * 1024;
    }

    public static int a(JSONObject jSONObject) {
        int n2 = JsonUtils.getInt(jSONObject, "video_completion_percent", -1);
        if (n2 >= 0 && n2 <= 100) {
            return n2;
        }
        return 95;
    }

    public static long a(o o2) {
        long l2 = (Long)o2.a(b.fT);
        long l3 = (Long)o2.a(b.fU);
        long l4 = System.currentTimeMillis();
        if (l2 > 0L && l3 > 0L) {
            l4 += l2 - l3;
        }
        return l4;
    }

    public static long a(byte[] arrby, int n2) {
        IllegalArgumentException illegalArgumentException;
        int n3 = arrby.length;
        int n4 = n2 + 8;
        if (n3 >= n4) {
            long l2 = 0L;
            while (n2 < n4) {
                l2 |= (255L & (long)arrby[n2]) << n2 * 8;
                ++n2;
            }
            return l2;
        }
        illegalArgumentException = new IllegalArgumentException("byte array must be at least 8 bytes long");
        throw illegalArgumentException;
    }

    public static Activity a(View view, o o2) {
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
                o2.F();
                if (!y.a()) break;
                o2.F().b("Utils", "Encountered error while retrieving activity from view", throwable);
                break;
            }
        }
        return null;
    }

    public static View a(View view) {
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

    public static WebView a(Context context, String string) {
        return w.a(context, string, false);
    }

    public static WebView a(Context context, String string, boolean bl) {
        WebView webView;
        block3 : {
            try {
                webView = new WebView(context);
                if (!bl) break block3;
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to initialize WebView for ");
                stringBuilder.append(string);
                stringBuilder.append(".");
                y.c("Utils", stringBuilder.toString(), throwable);
                return null;
            }
            webView.setWebViewClient((WebViewClient)new ab());
        }
        return webView;
    }

    public static d a(JSONObject jSONObject, o o2) {
        return d.a(AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", null)), AppLovinAdType.fromString((String)JsonUtils.getString(jSONObject, "ad_type", null)), JsonUtils.getString(jSONObject, "zone_id", null), true, JsonUtils.getBoolean(jSONObject, "is_direct_sold", false));
    }

    public static AppLovinAd a(AppLovinAd appLovinAd, o o2) {
        if (appLovinAd instanceof f) {
            f f2 = (f)appLovinAd;
            AppLovinAd appLovinAd2 = o2.v().dequeueAd(f2.getAdZone());
            o2.F();
            if (y.a()) {
                y y2 = o2.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Dequeued ad for dummy ad: ");
                stringBuilder.append((Object)appLovinAd2);
                y2.b("Utils", stringBuilder.toString());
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

    public static Object a(Object object, o o2) {
        int n2;
        if (object instanceof Map) {
            Map map = (Map)object;
            HashMap hashMap = new HashMap(map.size());
            for (Map.Entry entry : map.entrySet()) {
                Object object2 = entry.getKey();
                String string = object2 instanceof String ? (String)object2 : String.valueOf((Object)object2);
                hashMap.put((Object)string, w.a(entry.getValue(), o2));
            }
            return hashMap;
        }
        if (object instanceof List) {
            List list = (List)object;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                arrayList.add(w.a(iterator.next(), o2));
            }
            return arrayList;
        }
        if (object instanceof Date) {
            return String.valueOf((long)((Date)object).getTime());
        }
        String string = String.valueOf((Object)object);
        if (object instanceof String) {
            int n3 = (Integer)o2.a(b.bu);
            if (n3 > 0 && string.length() > n3) {
                return string.substring(0, n3);
            }
        } else if (object instanceof Uri && (n2 = ((Integer)o2.a(b.bv)).intValue()) > 0 && string.length() > n2) {
            string = string.substring(0, n2);
        }
        return string;
    }

    public static String a(double d2, int n2) {
        DecimalFormat decimalFormat = f;
        decimalFormat.setMaximumFractionDigits(n2);
        return decimalFormat.format(d2);
    }

    /*
     * Exception decompiling
     */
    public static String a(int var0, Context var1_1, o var2_2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
        // org.benf.cfr.reader.b.a.a.j.b(Op04StructuredStatement.java:409)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:487)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public static String a(long l2, boolean bl) {
        String[] arrstring = bl ? b : d;
        String[] arrstring2 = bl ? c : d;
        long l3 = (System.currentTimeMillis() - l2) / 1000L;
        for (int i2 = 0; i2 < arrstring.length; ++i2) {
            int[] arrn = e;
            if (l3 < (long)arrn[i2]) {
                if (l3 <= 0L) {
                    if (bl) {
                        return "just now";
                    }
                    return "now";
                }
                long l4 = l3 LCMP 1L;
                Object[] arrobject = new Object[2];
                if (l4 == false) {
                    arrobject[0] = l3;
                    arrobject[1] = arrstring[i2];
                    return String.format((String)"%d%s", (Object[])arrobject);
                }
                arrobject[0] = l3;
                arrobject[1] = arrstring2[i2];
                return String.format((String)"%d%s", (Object[])arrobject);
            }
            l3 /= (long)arrn[i2];
        }
        if (bl) {
            return "just now";
        }
        return "now";
    }

    public static String a(Uri uri, String string, o o2) {
        ArrayList arrayList = new ArrayList();
        Iterator iterator = uri.getQueryParameterNames().iterator();
        while (iterator.hasNext()) {
            String string2 = uri.getQueryParameter((String)iterator.next());
            if (!StringUtils.isValidString(string2)) continue;
            arrayList.add((Object)string2);
        }
        arrayList.addAll((Collection)uri.getPathSegments());
        String string3 = StringUtils.encodeUriString(TextUtils.join((CharSequence)"_", (Iterable)arrayList));
        Integer n2 = (Integer)o2.a(b.bG);
        int n3 = StringUtils.emptyIfNull(string3).length() + StringUtils.emptyIfNull(string).length();
        if (n3 > n2 && StringUtils.isValidString(string3)) {
            string3 = string3.substring(n3 - n2);
        }
        if (StringUtils.isValidString(string3) && StringUtils.isValidString(string)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(string3);
            string3 = stringBuilder.toString();
        }
        return string3;
    }

    public static String a(Object object) {
        if (object instanceof com.applovin.impl.mediation.a.a) {
            return ((com.applovin.impl.mediation.a.a)object).j();
        }
        if (c.a((Object)object)) {
            return ((com.applovin.impl.sdk.ad.e)object).Q();
        }
        return null;
    }

    public static String a(String string) {
        if (string != null && string.length() > 4) {
            return string.substring(string.length() - 4);
        }
        return "NOKEY";
    }

    public static String a(Map<String, String> treeMap, boolean bl) {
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
                String string;
                Object object;
                if (stringBuilder.length() > 0) {
                    stringBuilder.append("&");
                }
                if ((object = entry.getValue()) instanceof String && (string = (String)object).contains((CharSequence)"&")) {
                    object = string.replace((CharSequence)"&", (CharSequence)"%26");
                }
                stringBuilder.append(entry.getKey());
                stringBuilder.append('=');
                stringBuilder.append(object);
            }
            return stringBuilder.toString();
        }
        return "";
    }

    public static Field a(Class class_, String string) {
        try {
            Field field = class_.getDeclaredField(string);
            return field;
        }
        catch (NoSuchFieldException noSuchFieldException) {
            Class class_2 = class_.getSuperclass();
            if (class_2 == null) {
                return null;
            }
            return w.a(class_2, string);
        }
    }

    public static List<com.applovin.impl.sdk.d.a> a(String string, JSONObject jSONObject, String string2, String string3, o o2) {
        return w.a(string, jSONObject, string2, null, string3, o2);
    }

    public static List<com.applovin.impl.sdk.d.a> a(String string, JSONObject jSONObject, String string2, Map<String, String> map, String string3, o o2) {
        return w.a(string, jSONObject, string2, map, string3, null, false, o2);
    }

    public static List<com.applovin.impl.sdk.d.a> a(String string, JSONObject jSONObject, String string2, Map<String, String> hashMap, String string3, Map<String, String> map, boolean bl, o o2) {
        if (hashMap == null) {
            hashMap = new HashMap(1);
        }
        HashMap hashMap2 = hashMap;
        hashMap2.put((Object)"{CLCODE}", (Object)string2);
        return w.a(string, jSONObject, (Map<String, String>)hashMap2, string3, map, bl, o2);
    }

    public static List<com.applovin.impl.sdk.d.a> a(String string, JSONObject jSONObject, Map<String, String> map, String string2, Map<String, String> map2, boolean bl, o o2) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, string, new JSONObject());
        ArrayList arrayList = new ArrayList(1 + jSONObject2.length());
        if (StringUtils.isValidString(string2)) {
            arrayList.add((Object)new com.applovin.impl.sdk.d.a(string2, null, map2, bl));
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
                    arrayList.add((Object)new com.applovin.impl.sdk.d.a(string5, string4, map2, bl));
                }
                catch (Throwable throwable) {
                    o2.F();
                    if (!y.a()) continue;
                    o2.F().b("Utils", "Failed to create and add postback url.", throwable);
                }
            }
        }
        return arrayList;
    }

    /*
     * Exception decompiling
     */
    private static List<Class> a(List<String> var0, o var1) {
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

    public static List<Uri> a(boolean bl, com.applovin.impl.sdk.ad.e e2, o o2, Context context) {
        if (e2 instanceof a) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Uri uri : new ArrayList(e2.B())) {
            if (o2.S().b(uri.getLastPathSegment(), context)) continue;
            o2.F();
            if (y.a()) {
                y y2 = o2.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Cached HTML asset missing: ");
                stringBuilder.append((Object)uri);
                y2.e("Utils", stringBuilder.toString());
            }
            arrayList.add((Object)uri);
        }
        if (bl) {
            Uri uri = e2.h();
            if (!o2.S().b(uri.getLastPathSegment(), context)) {
                o2.F();
                if (y.a()) {
                    y y3 = o2.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Cached video missing: ");
                    stringBuilder.append((Object)uri);
                    y3.e("Utils", stringBuilder.toString());
                }
                arrayList.add((Object)uri);
            }
        }
        return arrayList;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Map<String, String> a(AppLovinSdkSettings appLovinSdkSettings) {
        Field field;
        try {
            field = w.a(appLovinSdkSettings.getClass(), "metaData");
            if (field == null) return (Map)field.get((Object)appLovinSdkSettings);
        }
        catch (Throwable throwable) {
            return null;
        }
        field.setAccessible(true);
        return (Map)field.get((Object)appLovinSdkSettings);
    }

    public static Map<String, String> a(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (map != null) {
            if (map.isEmpty()) {
                return hashMap;
            }
            for (Map.Entry entry : map.entrySet()) {
                hashMap.put((Object)((String)entry.getKey()), (Object)String.valueOf((Object)entry.getValue()));
            }
        }
        return hashMap;
    }

    public static Map<String, String> a(Map<String, String> map, o o2) {
        Map map2 = CollectionUtils.map(map);
        for (String string : map2.keySet()) {
            String string2 = (String)map2.get((Object)string);
            if (string2 == null) continue;
            map2.put((Object)string, (Object)StringUtils.encodeUriString(string2));
        }
        return map2;
    }

    public static void a(Uri uri, Activity activity, o o2) {
        if (activity == null) {
            activity = o2.at();
        }
        Intent intent = new Intent((Context)activity, AppLovinWebViewActivity.class);
        intent.putExtra("sdk_key", o2.ax());
        intent.putExtra("load_url", uri.toString());
        w.safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
    }

    public static void a(MaxError maxError, String string, Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        if (maxError.getCode() == -5001) {
            for (MaxNetworkResponseInfo maxNetworkResponseInfo : maxError.getWaterfall().getNetworkResponses()) {
                MaxError maxError2 = maxNetworkResponseInfo.getError();
                String string2 = maxNetworkResponseInfo.getMediatedNetwork().getName();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("\nFailed to load ");
                stringBuilder2.append(string);
                stringBuilder2.append(" from ");
                stringBuilder2.append(string2);
                stringBuilder2.append(":\n");
                stringBuilder.append(stringBuilder2.toString());
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("\nMAX Error ");
                stringBuilder3.append(maxError2.getCode());
                stringBuilder3.append(": ");
                stringBuilder3.append(maxError2.getMessage());
                stringBuilder3.append("\n");
                stringBuilder.append(stringBuilder3.toString());
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("\n");
                stringBuilder4.append(string2);
                stringBuilder4.append(" Error ");
                stringBuilder4.append(maxError2.getMediatedNetworkErrorCode());
                stringBuilder4.append(": ");
                stringBuilder4.append(maxError2.getMediatedNetworkErrorMessage());
                stringBuilder4.append("\n\n");
                stringBuilder.append(stringBuilder4.toString());
            }
        } else {
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("Failed to load ");
            stringBuilder5.append(string);
            stringBuilder5.append(" with error ");
            stringBuilder5.append(maxError.getCode());
            stringBuilder5.append(": ");
            stringBuilder5.append(maxError.getMessage());
            stringBuilder.append(stringBuilder5.toString());
        }
        w.a("", stringBuilder.toString(), context);
    }

    public static void a(Closeable closeable, o o2) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
            return;
        }
        catch (Throwable throwable) {
            if (o2 != null) {
                o2.F();
                if (y.a()) {
                    y y2 = o2.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to close stream: ");
                    stringBuilder.append((Object)closeable);
                    y2.b("Utils", stringBuilder.toString(), throwable);
                }
            }
            return;
        }
    }

    public static void a(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setPriority(1);
        thread.start();
    }

    public static void a(final String string, Context context) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                Toast toast = Toast.makeText((Context)Context.this, (CharSequence)string, (int)0);
                toast.setMargin(0.0f, 0.1f);
                toast.show();
            }
        });
    }

    public static void a(String string, MaxAd maxAd, Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(maxAd.getFormat().getLabel());
        stringBuilder.append(": ");
        stringBuilder.append(string);
        Toast.makeText((Context)context, (CharSequence)stringBuilder.toString(), (int)1).show();
    }

    public static void a(String string, MaxAdFormat maxAdFormat, JSONObject jSONObject, o o2) {
        if (jSONObject.has("no_fill_reason")) {
            Object object = JsonUtils.getObject(jSONObject, "no_fill_reason", new Object());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\n**************************************************\nNO FILL received:\n..ID: \"");
            stringBuilder.append(string);
            stringBuilder.append("\"\n..FORMAT: \"");
            String string2 = maxAdFormat != null ? maxAdFormat.getLabel() : "None";
            stringBuilder.append(string2);
            stringBuilder.append("\"\n..SDK KEY: \"");
            stringBuilder.append(o2.ax());
            stringBuilder.append("\"\n..PACKAGE NAME: \"");
            stringBuilder.append(o.au().getPackageName());
            stringBuilder.append("\"\n..Reason: ");
            stringBuilder.append(object);
            stringBuilder.append("\n**************************************************\n");
            String string3 = stringBuilder.toString();
            o2.F();
            if (y.a()) {
                o2.F().e("AppLovinSdk", string3);
            }
        }
    }

    public static void a(String string, String string2) {
        if (string != null && string.length() > w.a(8)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Provided custom data parameter longer than supported (");
            stringBuilder.append(string.length());
            stringBuilder.append(" bytes, ");
            stringBuilder.append(w.a(8));
            stringBuilder.append(" maximum)");
            y.h(string2, stringBuilder.toString());
        }
    }

    public static void a(String string, String string2, Context context) {
        new AlertDialog.Builder(context).setTitle((CharSequence)string).setMessage((CharSequence)string2).setNegativeButton(17039370, null).create().show();
    }

    public static void a(String string, String string2, Map<String, Object> map) {
        if (map.containsKey((Object)string)) {
            map.put((Object)string2, map.get((Object)string));
            map.remove((Object)string);
        }
    }

    public static void a(HttpURLConnection httpURLConnection, o o2) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            AppLovinNetworkBridge.httpUrlConnectionDisconnect((HttpURLConnection)httpURLConnection);
            return;
        }
        catch (Throwable throwable) {
            if (o2 != null) {
                o2.F();
                if (y.a()) {
                    y y2 = o2.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to disconnect connection: ");
                    stringBuilder.append((Object)httpURLConnection);
                    y2.b("Utils", stringBuilder.toString(), throwable);
                }
            }
            return;
        }
    }

    public static boolean a() {
        Context context = o.au();
        if (context != null) {
            return e.a((Context)context).a("applovin.sdk.verbose_logging");
        }
        return false;
    }

    public static boolean a(long l2, long l3) {
        return (l2 & l3) != 0L;
    }

    public static boolean a(Context context) {
        if (context == null) {
            context = o.au();
        }
        if (context != null) {
            return e.a((Context)context).a("applovin.sdk.verbose_logging", false);
        }
        return false;
    }

    public static boolean a(Context context, o o2) {
        String string = (String)o2.ay().getExtraParameters().get((Object)"run_in_release_mode");
        if (StringUtils.isValidString(string) && Boolean.parseBoolean((String)string)) {
            return false;
        }
        int n2 = 2 & context.getApplicationInfo().flags;
        boolean bl = false;
        if (n2 != 0) {
            bl = true;
        }
        return bl;
    }

    public static boolean a(View view, Activity activity) {
        if (activity != null) {
            if (view == null) {
                return false;
            }
            Window window = activity.getWindow();
            if (window != null) {
                return w.a(view, window.getDecorView());
            }
            View view2 = activity.findViewById(16908290);
            if (view2 != null) {
                return w.a(view, view2.getRootView());
            }
        }
        return false;
    }

    public static boolean a(View view, View view2) {
        if (view == view2) {
            return true;
        }
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup)view2;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); ++i2) {
                if (!w.a(view, viewGroup.getChildAt(i2))) continue;
                return true;
            }
        }
        return false;
    }

    public static boolean a(AppLovinAdSize appLovinAdSize) {
        return appLovinAdSize == AppLovinAdSize.BANNER || appLovinAdSize == AppLovinAdSize.MREC || appLovinAdSize == AppLovinAdSize.LEADER || appLovinAdSize == AppLovinAdSize.CROSS_PROMO;
        {
        }
    }

    public static boolean a(Object object, List<String> list, o o2) {
        if (list == null) {
            return false;
        }
        Iterator iterator = w.a(list, o2).iterator();
        while (iterator.hasNext()) {
            if (!((Class)iterator.next()).isInstance(object)) continue;
            if (object instanceof Map) {
                for (Map.Entry entry : ((Map)object).entrySet()) {
                    if (!(entry.getKey() instanceof String)) {
                        o2.F();
                        if (y.a()) {
                            o2.F().b("Utils", "Invalid key type used. Map keys should be of type String.");
                        }
                        return false;
                    }
                    if (w.a(entry.getValue(), list, o2)) continue;
                    return false;
                }
            } else if (object instanceof List) {
                Iterator iterator2 = ((List)object).iterator();
                while (iterator2.hasNext()) {
                    if (w.a(iterator2.next(), list, o2)) continue;
                    return false;
                }
            }
            return true;
        }
        o2.F();
        if (y.a()) {
            y y2 = o2.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Object '");
            stringBuilder.append(object);
            stringBuilder.append("' does not match any of the required types '");
            stringBuilder.append(list);
            stringBuilder.append("'.");
            y2.b("Utils", stringBuilder.toString());
        }
        return false;
    }

    public static boolean a(String string, List<String> list) {
        return StringUtils.startsWithAtLeastOnePrefix(string, list);
    }

    public static boolean a(List<String> list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            if (!w.b((String)iterator.next())) continue;
            return true;
        }
        return false;
    }

    public static boolean a(byte[] arrby) {
        return arrby.length >= 2 && arrby[0] == 31 && arrby[1] == -117;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int b(String string, String string2) {
        int n2;
        String[] arrstring;
        int n3;
        int n4;
        String[] arrstring2;
        block9 : {
            int n5;
            block8 : {
                String string3 = StringUtils.toDigitsOnlyVersionString(string);
                String string4 = StringUtils.toDigitsOnlyVersionString(string2);
                try {
                    int n6 = Build.VERSION.SDK_INT;
                    n3 = -1;
                    if (n6 >= 24) {
                        n5 = VersionInfo.getInstance((String)string3).compareTo(VersionInfo.getInstance((String)string4));
                        if (n5 == 0) {
                            return n5;
                        }
                        break block8;
                    }
                    arrstring2 = string3.split("\\.");
                    arrstring = string4.split("\\.");
                    n2 = Math.max((int)arrstring2.length, (int)arrstring.length);
                    n4 = 0;
                    break block9;
                }
                catch (Throwable throwable) {
                    y.c("Utils", "Failed to process version string.", throwable);
                    return 0;
                }
            }
            if (n5 <= 0) return n3;
            return 1;
        }
        while (n4 < n2) {
            int n7;
            int n8;
            boolean bl = StringUtils.isValidString(arrstring2[n4]);
            String string5 = "0";
            String string6 = bl ? arrstring2[n4] : string5;
            if (StringUtils.isValidString(arrstring[n4])) {
                string5 = arrstring[n4];
            }
            if ((n8 = n4 < arrstring2.length ? Integer.parseInt((String)string6) : 0) < (n7 = n4 < arrstring.length ? Integer.parseInt((String)string5) : 0)) {
                return n3;
            }
            if (n8 > n7) {
                return 1;
            }
            ++n4;
        }
        return 0;
    }

    public static long b(float f2) {
        return w.c(w.a(f2));
    }

    public static long b(long l2) {
        return l2 * 8L;
    }

    public static String b(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setPackage(context.getPackageName());
        List list = context.getPackageManager().queryIntentActivities(intent, 0);
        if (!list.isEmpty()) {
            return ((ResolveInfo)list.get((int)0)).activityInfo.name;
        }
        return null;
    }

    public static String b(Class class_, String string) {
        try {
            Field field = w.a(class_, string);
            field.setAccessible(true);
            String string2 = (String)field.get(null);
            return string2;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public static void b(AppLovinAd appLovinAd, o o2) {
        String string;
        if (!(appLovinAd instanceof AppLovinAdBase)) {
            return;
        }
        AppLovinAdBase appLovinAdBase = (AppLovinAdBase)((Object)appLovinAd);
        String string2 = o2.ax();
        if (!string2.equals((Object)(string = appLovinAdBase.getSdk().ax()))) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ad was loaded from sdk with key: ");
            stringBuilder.append(string);
            stringBuilder.append(", but is being rendered from sdk with key: ");
            stringBuilder.append(string2);
            y.j("AppLovinAd", stringBuilder.toString());
            o2.J().a(com.applovin.impl.sdk.d.f.n);
        }
    }

    public static boolean b() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean b(int n2) {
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

    public static boolean b(o o2) {
        if (h.c()) {
            try {
                JSONObject.wrap((Object)JSONObject.NULL);
            }
            catch (Throwable throwable) {
                o2.F();
                if (y.a()) {
                    o2.F().a("Utils", "Failed to wrap JSONObject with exception", throwable);
                }
                return false;
            }
        }
        return true;
    }

    public static boolean b(String string) {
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

    public static boolean b(List<String> list) {
        Context context = o.au();
        if (context == null) {
            y.j("Utils", "Failed to check whether or not app is member of package names");
            return false;
        }
        return list.contains((Object)context.getPackageName());
    }

    public static byte[] b(byte[] arrby) throws IOException {
        if (arrby != null && arrby.length != 0) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(arrby.length);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream((OutputStream)byteArrayOutputStream);
            gZIPOutputStream.write(arrby);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }

    public static double c(long l2) {
        double d2 = l2;
        Double.isNaN((double)d2);
        return d2 / 1024.0;
    }

    public static int c(Context context) {
        WindowManager windowManager = (WindowManager)context.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        return windowManager.getDefaultDisplay().getRotation();
    }

    private static /* synthetic */ int c(String string, String string2) {
        return Integer.compare((int)string.length(), (int)string2.length());
    }

    private static long c(float f2) {
        return Math.round((float)f2);
    }

    /*
     * Exception decompiling
     */
    public static long c(String var0) {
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

    public static boolean c() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        try {
            ActivityManager.getMyMemoryState((ActivityManager.RunningAppProcessInfo)runningAppProcessInfo);
        }
        catch (Throwable throwable) {
            y.c("Utils", "Exception thrown while getting memory state.", throwable);
        }
        return runningAppProcessInfo.importance == 100 || runningAppProcessInfo.importance == 200;
        {
        }
    }

    public static boolean c(o o2) {
        if (((Boolean)o2.a(b.cR)).booleanValue()) {
            return o2.ay().isMuted();
        }
        return (Boolean)o2.a(b.cP);
    }

    public static byte[] c(byte[] arrby) throws IOException {
        if (arrby != null && arrby.length != 0) {
            int n2;
            if (!w.a(arrby)) {
                return arrby;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPInputStream gZIPInputStream = new GZIPInputStream((InputStream)new ByteArrayInputStream(arrby));
            byte[] arrby2 = new byte[1024];
            while ((n2 = gZIPInputStream.read(arrby2)) > 0) {
                byteArrayOutputStream.write(arrby2, 0, n2);
            }
            gZIPInputStream.close();
            byteArrayOutputStream.close();
            arrby = byteArrayOutputStream.toByteArray();
        }
        return arrby;
    }

    public static double d(long l2) {
        return w.c(w.b(l2));
    }

    public static int d(String string) {
        String[] arrstring = string.replaceAll("-beta", ".").split("\\.");
        int n2 = arrstring.length;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = arrstring[i2];
            if (string2.length() > 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Version number components cannot be longer than two digits -> ");
                stringBuilder.append(string);
                y.j("Utils", stringBuilder.toString());
                return n3;
            }
            n3 = n3 * 100 + Integer.parseInt((String)string2);
        }
        if (!string.contains((CharSequence)"-beta")) {
            n3 = 99 + n3 * 100;
        }
        return n3;
    }

    public static long d(byte[] arrby) {
        return w.a(arrby, 0);
    }

    public static boolean d() {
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
            y.c("Utils", "Unable to check Network Interfaces", throwable);
        }
        return false;
    }

    public static boolean d(Context context) {
        return e.a((Context)context).a("applovin.sdk.is_test_environment");
    }

    public static boolean d(o o2) {
        String string = (String)o2.ay().getExtraParameters().get((Object)"user_agent_collection_enabled");
        if (StringUtils.isValidString(string)) {
            return Boolean.parseBoolean((String)string);
        }
        return true;
    }

    public static int e(Context context) {
        h.b();
        return Settings.System.getInt((ContentResolver)context.getContentResolver(), (String)"always_finish_activities", (int)0);
    }

    public static String e() {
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
                y.c("Utils", "Unable to get Android SDK codename", throwable);
                break;
            }
        }
        return "";
    }

    public static void e(o o2) {
        if (((Boolean)o2.a(b.gM)).booleanValue()) {
            return;
        }
        List list = Arrays.asList((Object[])new String[]{"1", "12", "123", "1234"});
        if (((Boolean)o2.a(b.gJ)).booleanValue() && ((Boolean)o2.b(com.applovin.impl.sdk.c.d.U, (Object)true)).booleanValue()) {
            try {
                Collections.sort((List)list, (Comparator)w$$ExternalSyntheticLambda1.INSTANCE);
            }
            catch (Throwable throwable) {
                HashMap hashMap = new HashMap();
                hashMap.put((Object)"source", (Object)b.gJ.a());
                hashMap.put((Object)"details", (Object)throwable.toString());
                o2.ag().a(s.a.d, (Map<String, String>)hashMap);
                o2.a(com.applovin.impl.sdk.c.d.U, (Object)false);
            }
        }
        if (((Boolean)o2.a(b.gK)).booleanValue() && ((Boolean)o2.b(com.applovin.impl.sdk.c.d.V, (Object)true)).booleanValue()) {
            try {
                Collections.sort((List)list, (Comparator)w$$ExternalSyntheticLambda0.INSTANCE);
            }
            catch (Throwable throwable) {
                HashMap hashMap = new HashMap();
                hashMap.put((Object)"source", (Object)b.gK.a());
                hashMap.put((Object)"details", (Object)throwable.toString());
                o2.ag().a(s.a.d, (Map<String, String>)hashMap);
                o2.a(com.applovin.impl.sdk.c.d.V, (Object)false);
            }
        }
        if (((Boolean)o2.a(b.gL)).booleanValue() && ((Boolean)o2.b(com.applovin.impl.sdk.c.d.W, (Object)true)).booleanValue()) {
            try {
                new m(3).b();
                return;
            }
            catch (Throwable throwable) {
                HashMap hashMap = new HashMap();
                hashMap.put((Object)"source", (Object)b.gL.a());
                hashMap.put((Object)"details", (Object)throwable.toString());
                o2.ag().a(s.a.d, (Map<String, String>)hashMap);
                o2.a(com.applovin.impl.sdk.c.d.W, (Object)false);
            }
        }
    }

    public static String f() {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Build.VERSION.RELEASE);
            stringBuilder.append(" (");
            stringBuilder.append(w.e());
            stringBuilder.append(" - API ");
            stringBuilder.append(Build.VERSION.SDK_INT);
            stringBuilder.append(")");
            String string = stringBuilder.toString();
            return string;
        }
        catch (Throwable throwable) {
            y.c("Utils", "Unable to get Android OS info", throwable);
            return "";
        }
    }

    public static boolean f(Context context) {
        String string = context.getPackageName();
        return "com.revolverolver.fliptrickster".equals((Object)string) || "com.mindstormstudios.idlemakeover".equals((Object)string);
        {
        }
    }

    public static int g() {
        return 2015001;
    }

    public static boolean g(Context context) {
        if (a == null) {
            a = "com.applovin.apps.dspdemo".equals((Object)context.getPackageName());
        }
        return a;
    }

    public static boolean h() {
        try {
            Class.forName((String)"com.applovin.sdk.AppLovinSdk");
            return false;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return true;
        }
    }

    public static void i() {
    }

    public static void j() {
    }

    public static void k() {
        y.f("AppLovinSdk", "Java version 8 supported.");
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity activity, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.applovin");
        activity.startActivity(intent);
    }

}

