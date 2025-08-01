/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.net.ConnectivityManager
 *  android.net.Network
 *  android.net.NetworkCapabilities
 *  android.net.NetworkInfo
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.util.Pair
 *  com.ironsource.environment.h
 *  com.ironsource.environment.k
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  com.ironsource.mediationsdk.sdk.c
 *  com.ironsource.mediationsdk.w
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Iterable
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Thread$UncaughtExceptionHandler
 *  java.lang.Throwable
 *  java.math.BigInteger
 *  java.security.MessageDigest
 *  java.security.NoSuchAlgorithmException
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.StringTokenizer
 *  java.util.UUID
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.ironsource.environment.h;
import com.ironsource.environment.k;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.logger.c;
import com.ironsource.mediationsdk.w;
import com.ironsource.mediationsdk.y;
import com.ironsource.mediationsdk.z;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class IronSourceUtils {
    private static final String DEFAULT_IS_EVENTS_FORMATTER_TYPE = "default_is_events_formatter_type";
    private static final String DEFAULT_IS_EVENTS_URL = "default_is_events_url";
    private static final String DEFAULT_IS_NON_CONNECTIVITY_EVENTS = "default_is_non_connectivity_events";
    private static final String DEFAULT_IS_OPT_IN_EVENTS = "default_is_opt_in_events";
    private static final String DEFAULT_IS_OPT_OUT_EVENTS = "default_is_opt_out_events";
    private static final String DEFAULT_IS_TRIGGER_EVENTS = "default_is_trigger_events";
    private static final String DEFAULT_PXL_EVENTS_URL = "default_pxl_events_url";
    private static final String DEFAULT_PXL_TRIGGER_EVENTS = "default_pxl_trigger_events";
    private static final String DEFAULT_RV_EVENTS_FORMATTER_TYPE = "default_rv_events_formatter_type";
    private static final String DEFAULT_RV_EVENTS_URL = "default_rv_events_url";
    private static final String DEFAULT_RV_NON_CONNECTIVITY_EVENTS = "default_rv_non_connectivity_events";
    private static final String DEFAULT_RV_OPT_IN_EVENTS = "default_rv_opt_in_events";
    private static final String DEFAULT_RV_OPT_OUT_EVENTS = "default_rv_opt_out_events";
    private static final String DEFAULT_RV_TRIGGER_EVENTS = "default_rv_trigger_events";
    private static final String FIRST_SESSION_TIMESTAMP = "firstSessionTimestamp";
    private static final String GENERAL_PROPERTIES = "general_properties";
    private static final String LAST_RESPONSE = "last_response";
    public static final int NOT_SAVED_NUMBER_SHARED_PREFERENCE = -1;
    private static final String PROVIDER_PRIORITY = "providerPriority";
    private static final String SDK_VERSION = "7.5.2";
    private static final String SHARED_PREFERENCES_NAME = "Mediation_Shared_Preferences";
    private static IronSourceUtils instance;
    private static AtomicBoolean mDidCreateSessionID;
    private static Boolean mFirstSession;
    private static String mSessionId;
    private static int serr = 1;

    static {
        mDidCreateSessionID = new AtomicBoolean(false);
        mSessionId = null;
        mFirstSession = null;
        instance = new IronSourceUtils();
    }

    public static void createAndStartWorker(Runnable runnable, String string) {
        Thread thread = new Thread(runnable, string);
        thread.setUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new c());
        thread.start();
    }

    public static boolean doesClassExist(String string) {
        try {
            Class.forName((String)string);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static String getBase64Auth(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(":");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder("Basic ");
        stringBuilder2.append(Base64.encodeToString((byte[])string3.getBytes(), (int)10));
        return stringBuilder2.toString();
    }

    static boolean getBooleanFromSharedPrefs(Context context, String string, boolean bl) {
        return context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getBoolean(string, bl);
    }

    @Deprecated
    private static JSONObject getCachedInitResponse(Context context) {
        String string = IronSourceUtils.getLastResponse(context);
        try {
            JSONObject jSONObject = new JSONObject(string);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            return new JSONObject();
        }
    }

    @Deprecated
    public static String getCachedValueByKeyOfCachedInitResponse(Context context, String string) {
        return IronSourceUtils.getCachedInitResponse(context).optString(string);
    }

    public static String getConnectionType(Context context) {
        block14 : {
            NetworkInfo networkInfo;
            block15 : {
                ConnectivityManager connectivityManager;
                block11 : {
                    NetworkCapabilities networkCapabilities;
                    block13 : {
                        block12 : {
                            if (context == null) {
                                return "none";
                            }
                            connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
                            if (connectivityManager == null) {
                                return "none";
                            }
                            try {
                                int n2 = Build.VERSION.SDK_INT;
                                if (n2 < 23) break block11;
                            }
                            catch (Exception exception) {
                                IronLog ironLog = IronLog.NATIVE;
                                StringBuilder stringBuilder = new StringBuilder("failed to connection type - exception = ");
                                stringBuilder.append((Object)exception);
                                ironLog.error(stringBuilder.toString());
                                return "none";
                            }
                            networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                            if (networkCapabilities != null) break block12;
                            return "none";
                        }
                        if (!networkCapabilities.hasTransport(1)) break block13;
                        return "wifi";
                    }
                    if (networkCapabilities.hasTransport(0)) {
                        return "cellular";
                    }
                    break block14;
                }
                networkInfo = connectivityManager.getActiveNetworkInfo();
                if (networkInfo == null) break block14;
                if (!networkInfo.isConnected()) break block14;
                if (!networkInfo.getTypeName().equalsIgnoreCase("WIFI")) break block15;
                return "wifi";
            }
            boolean bl = networkInfo.getTypeName().equalsIgnoreCase("MOBILE");
            if (!bl) break block14;
            return "cellular";
        }
        return "none";
    }

    public static String getCurrentMethodName() {
        try {
            String string = new Throwable().getStackTrace()[1].getMethodName();
            return string;
        }
        catch (Exception exception) {
            return "";
        }
    }

    public static int getCurrentTimestamp() {
        return (int)(System.currentTimeMillis() / 1000L);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String getDefaultEventsFormatterType(Context context, String string, String string2) {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        synchronized (IronSourceUtils.class) {
            try {
                try {
                    return context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString(IronSourceUtils.getDefaultFormatterTypeByEventType(string), string2);
                }
                catch (Exception exception) {
                    IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                    IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                    StringBuilder stringBuilder = new StringBuilder("IronSourceUtils:getDefaultEventsFormatterType(eventType: ");
                    stringBuilder.append(string);
                    stringBuilder.append(", defaultFormatterType:");
                    stringBuilder.append(string2);
                    stringBuilder.append(")");
                    ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
                }
                return string2;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String getDefaultEventsURL(Context context, String string, String string2) {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        synchronized (IronSourceUtils.class) {
            try {
                try {
                    return context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString(IronSourceUtils.getDefaultEventsUrlByEventType(string), string2);
                }
                catch (Exception exception) {
                    IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                    IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                    StringBuilder stringBuilder = new StringBuilder("IronSourceUtils:getDefaultEventsURL(eventType: ");
                    stringBuilder.append(string);
                    stringBuilder.append(", defaultEventsURL:");
                    stringBuilder.append(string2);
                    stringBuilder.append(")");
                    ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
                }
                return string2;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    private static String getDefaultEventsUrlByEventType(String string) {
        if ("IS".equals((Object)string)) {
            return DEFAULT_IS_EVENTS_URL;
        }
        if ("RV".equals((Object)string)) {
            return DEFAULT_RV_EVENTS_URL;
        }
        if ("PXL".equals((Object)string)) {
            return DEFAULT_PXL_EVENTS_URL;
        }
        return "";
    }

    private static String getDefaultFormatterTypeByEventType(String string) {
        if ("IS".equals((Object)string)) {
            return DEFAULT_IS_EVENTS_FORMATTER_TYPE;
        }
        if ("RV".equals((Object)string)) {
            return DEFAULT_RV_EVENTS_FORMATTER_TYPE;
        }
        if ("PXL".equals((Object)string)) {
            return DEFAULT_RV_EVENTS_FORMATTER_TYPE;
        }
        return "";
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static int[] getDefaultNonConnectivityEvents(Context context, String string) {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        // MONITORENTER : com.ironsource.mediationsdk.utils.IronSourceUtils.class
        int[] arrn = null;
        int n2 = 0;
        String string2 = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString(IronSourceUtils.getDefaultNonConnectivityEventsByEventType(string), null);
        boolean bl = TextUtils.isEmpty((CharSequence)string2);
        arrn = null;
        if (bl) return arrn;
        StringTokenizer stringTokenizer = new StringTokenizer(string2, ",");
        ArrayList arrayList = new ArrayList();
        do {
            boolean bl2 = stringTokenizer.hasMoreTokens();
            arrn = null;
            if (!bl2) break;
            arrayList.add((Object)Integer.parseInt((String)stringTokenizer.nextToken()));
        } while (true);
        int n3 = arrayList.size();
        arrn = new int[n3];
        while (n2 < n3) {
            arrn[n2] = (Integer)arrayList.get(n2);
            ++n2;
        }
        return arrn;
        {
            catch (Throwable throwable) {
                throw throwable;
            }
            catch (Exception exception) {}
            {
                IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                StringBuilder stringBuilder = new StringBuilder("IronSourceUtils:getDefaultNonConnectivityEvents(eventType: ");
                stringBuilder.append(string);
                stringBuilder.append(")");
                ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
                // MONITOREXIT : class_
            }
        }
        return arrn;
    }

    private static String getDefaultNonConnectivityEventsByEventType(String string) {
        if ("IS".equals((Object)string)) {
            return DEFAULT_IS_NON_CONNECTIVITY_EVENTS;
        }
        if ("RV".equals((Object)string)) {
            return DEFAULT_RV_NON_CONNECTIVITY_EVENTS;
        }
        return "";
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static int[] getDefaultOptInEvents(Context context, String string) {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        // MONITORENTER : com.ironsource.mediationsdk.utils.IronSourceUtils.class
        int[] arrn = null;
        int n2 = 0;
        String string2 = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString(IronSourceUtils.getDefaultOptInEventsByEventType(string), null);
        boolean bl = TextUtils.isEmpty((CharSequence)string2);
        arrn = null;
        if (bl) return arrn;
        StringTokenizer stringTokenizer = new StringTokenizer(string2, ",");
        ArrayList arrayList = new ArrayList();
        do {
            boolean bl2 = stringTokenizer.hasMoreTokens();
            arrn = null;
            if (!bl2) break;
            arrayList.add((Object)Integer.parseInt((String)stringTokenizer.nextToken()));
        } while (true);
        int n3 = arrayList.size();
        arrn = new int[n3];
        while (n2 < n3) {
            arrn[n2] = (Integer)arrayList.get(n2);
            ++n2;
        }
        return arrn;
        {
            catch (Throwable throwable) {
                throw throwable;
            }
            catch (Exception exception) {}
            {
                IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                StringBuilder stringBuilder = new StringBuilder("IronSourceUtils:getDefaultOptInEvents(eventType: ");
                stringBuilder.append(string);
                stringBuilder.append(")");
                ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
                // MONITOREXIT : class_
            }
        }
        return arrn;
    }

    private static String getDefaultOptInEventsByEventType(String string) {
        if ("IS".equals((Object)string)) {
            return DEFAULT_IS_OPT_IN_EVENTS;
        }
        if ("RV".equals((Object)string)) {
            return DEFAULT_RV_OPT_IN_EVENTS;
        }
        return "";
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static int[] getDefaultOptOutEvents(Context context, String string) {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        // MONITORENTER : com.ironsource.mediationsdk.utils.IronSourceUtils.class
        int[] arrn = null;
        int n2 = 0;
        String string2 = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString(IronSourceUtils.getDefaultOptOutEventsByEventType(string), null);
        boolean bl = TextUtils.isEmpty((CharSequence)string2);
        arrn = null;
        if (bl) return arrn;
        StringTokenizer stringTokenizer = new StringTokenizer(string2, ",");
        ArrayList arrayList = new ArrayList();
        do {
            boolean bl2 = stringTokenizer.hasMoreTokens();
            arrn = null;
            if (!bl2) break;
            arrayList.add((Object)Integer.parseInt((String)stringTokenizer.nextToken()));
        } while (true);
        int n3 = arrayList.size();
        arrn = new int[n3];
        while (n2 < n3) {
            arrn[n2] = (Integer)arrayList.get(n2);
            ++n2;
        }
        return arrn;
        {
            catch (Throwable throwable) {
                throw throwable;
            }
            catch (Exception exception) {}
            {
                IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                StringBuilder stringBuilder = new StringBuilder("IronSourceUtils:getDefaultOptOutEvents(eventType: ");
                stringBuilder.append(string);
                stringBuilder.append(")");
                ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
                // MONITOREXIT : class_
            }
        }
        return arrn;
    }

    private static String getDefaultOptOutEventsByEventType(String string) {
        if ("IS".equals((Object)string)) {
            return DEFAULT_IS_OPT_OUT_EVENTS;
        }
        if ("RV".equals((Object)string)) {
            return DEFAULT_RV_OPT_OUT_EVENTS;
        }
        return "";
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static int[] getDefaultTriggerEvents(Context context, String string) {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        // MONITORENTER : com.ironsource.mediationsdk.utils.IronSourceUtils.class
        int[] arrn = null;
        int n2 = 0;
        String string2 = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString(IronSourceUtils.getDefaultTriggerEventsByEventType(string), null);
        boolean bl = TextUtils.isEmpty((CharSequence)string2);
        arrn = null;
        if (bl) return arrn;
        StringTokenizer stringTokenizer = new StringTokenizer(string2, ",");
        ArrayList arrayList = new ArrayList();
        do {
            boolean bl2 = stringTokenizer.hasMoreTokens();
            arrn = null;
            if (!bl2) break;
            arrayList.add((Object)Integer.parseInt((String)stringTokenizer.nextToken()));
        } while (true);
        int n3 = arrayList.size();
        arrn = new int[n3];
        while (n2 < n3) {
            arrn[n2] = (Integer)arrayList.get(n2);
            ++n2;
        }
        return arrn;
        {
            catch (Throwable throwable) {
                throw throwable;
            }
            catch (Exception exception) {}
            {
                IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                StringBuilder stringBuilder = new StringBuilder("IronSourceUtils:getDefaultTriggerEvents(eventType: ");
                stringBuilder.append(string);
                stringBuilder.append(")");
                ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
                // MONITOREXIT : class_
            }
        }
        return arrn;
    }

    private static String getDefaultTriggerEventsByEventType(String string) {
        if ("IS".equals((Object)string)) {
            return DEFAULT_IS_TRIGGER_EVENTS;
        }
        if ("RV".equals((Object)string)) {
            return DEFAULT_RV_TRIGGER_EVENTS;
        }
        if ("PXL".equals((Object)string)) {
            return DEFAULT_PXL_TRIGGER_EVENTS;
        }
        return "";
    }

    public static String getDeviceType(Context context) {
        if (h.c((Context)context)) {
            return "Tablet";
        }
        return "Phone";
    }

    public static boolean getFirstSession(Context context) {
        if (mFirstSession == null) {
            mFirstSession = true ^ w.b((Context)context);
        }
        return mFirstSession;
    }

    public static long getFirstSessionTimestamp(Context context) {
        if (context == null) {
            return -1L;
        }
        return context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getLong(FIRST_SESSION_TIMESTAMP, -1L);
    }

    public static IronSourceUtils getInstance() {
        return instance;
    }

    static int getIntFromSharedPrefs(Context context, String string, int n2) {
        return context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getInt(string, n2);
    }

    public static y getIronSourceAdvId(Context context) {
        if (context != null) {
            String string;
            z.a();
            String string2 = z.a(context);
            if (TextUtils.isEmpty((CharSequence)string2)) {
                string2 = h.x((Context)context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 0);
                string = "UUID";
            } else {
                string = "GAID";
            }
            return new y(string2, string);
        }
        return null;
    }

    public static JSONObject getJsonForMetaData(String string, List<String> list, List<String> list2) {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("provider", (Object)"Mediation");
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        int n3 = 0;
        do {
            int n4 = list.size();
            if (n2 >= n4) break;
            if (n3 >= list2.size()) break;
            String string2 = (String)list.get(n2);
            String string3 = (String)list2.get(n3);
            if (!TextUtils.isEmpty((CharSequence)string3) && !string2.equals((Object)string3)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(";");
                stringBuilder.append(string3);
                string2 = stringBuilder.toString();
            }
            arrayList.add((Object)string2);
            ++n2;
            ++n3;
        } while (true);
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(";");
            stringBuilder.append(TextUtils.join((CharSequence)",", (Iterable)arrayList));
            jSONObject.put("ext1", (Object)stringBuilder.toString());
        }
        catch (JSONException jSONException) {}
        return jSONObject;
    }

    /*
     * Exception decompiling
     */
    public static JSONObject getJsonForUserId(boolean var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    public static String getLastResponse(Context context) {
        return context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString(LAST_RESPONSE, "");
    }

    static long getLongFromSharedPrefs(Context context, String string, long l2) {
        return context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getLong(string, l2);
    }

    public static String getMD5(String string) {
        try {
            String string2 = new BigInteger(1, MessageDigest.getInstance((String)"MD5").digest(string.getBytes())).toString(16);
            while (string2.length() < 32) {
                StringBuilder stringBuilder = new StringBuilder("0");
                stringBuilder.append(string2);
                string2 = stringBuilder.toString();
            }
            return string2;
        }
        catch (Throwable throwable) {
            if (string == null) {
                IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getMD5(input:null)", throwable);
            } else {
                IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                StringBuilder stringBuilder = new StringBuilder("getMD5(input:");
                stringBuilder.append(string);
                stringBuilder.append(")");
                ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), throwable);
            }
            return "";
        }
    }

    public static JSONObject getMediationAdditionalData(boolean bl) {
        return IronSourceUtils.getMediationAdditionalData(bl, false, 1);
    }

    /*
     * Exception decompiling
     */
    public static JSONObject getMediationAdditionalData(boolean var0, boolean var1, int var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    public static String getMediationUserId() {
        return com.ironsource.mediationsdk.sdk.c.a().a("userId");
    }

    public static String getSDKVersion() {
        return SDK_VERSION;
    }

    public static String getSHA256(String string) {
        try {
            String string2 = String.format((String)"%064x", (Object[])new Object[]{new BigInteger(1, MessageDigest.getInstance((String)"SHA-256").digest(string.getBytes()))});
            return string2;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            if (string == null) {
                IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getSHA256(input:null)", noSuchAlgorithmException);
            } else {
                IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                StringBuilder stringBuilder = new StringBuilder("getSHA256(input:");
                stringBuilder.append(string);
                stringBuilder.append(")");
                ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), noSuchAlgorithmException);
            }
            return "";
        }
    }

    public static int getSerr() {
        return serr;
    }

    public static String getSessionId() {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        synchronized (IronSourceUtils.class) {
            if (mDidCreateSessionID.compareAndSet(false, true)) {
                mSessionId = UUID.randomUUID().toString();
            }
            String string = mSessionId;
            // ** MonitorExit[var2] (shouldn't be in output)
            return string;
        }
    }

    static String getStringFromSharedPrefs(Context context, String string, String string2) {
        return context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString(string, string2);
    }

    public static long getTimestamp() {
        return System.currentTimeMillis();
    }

    public static String getTransId(long l2, String string) {
        Object[] arrobject = new Object[]{l2, z.a().g, string};
        return IronSourceUtils.getSHA256(String.format((String)"%s%s%s", (Object[])arrobject));
    }

    public static String getUserIdForNetworks() {
        String string = com.ironsource.mediationsdk.sdk.c.a().a("userId");
        if (!TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        return null;
    }

    public static boolean isAndroidXAvailable() {
        return IronSourceUtils.doesClassExist("androidx.appcompat.app.AppCompatActivity") || IronSourceUtils.doesClassExist("androidx.core.app.CoreComponentFactory") || IronSourceUtils.doesClassExist("androidx.fragment.app.Fragment") || IronSourceUtils.doesClassExist("androidx.lifecycle.LiveData") || IronSourceUtils.doesClassExist("androidx.annotation.Keep");
        {
        }
    }

    public static boolean isEncryptedResponse() {
        return serr == 1;
    }

    public static boolean isGooglePlayInstalled(Context context) {
        return k.a((Context)context);
    }

    @Deprecated
    public static boolean isInitResponseCached(Context context) {
        String string = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, "appKey");
        String string2 = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, "response");
        return !TextUtils.isEmpty((CharSequence)string) && !TextUtils.isEmpty((CharSequence)string2);
    }

    public static boolean isNetworkConnected(Context context) {
        NetworkInfo networkInfo;
        block5 : {
            if (context == null) {
                return false;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
                if (networkInfo != null) break block5;
                return false;
            }
            catch (Exception exception) {
                IronLog ironLog = IronLog.NATIVE;
                StringBuilder stringBuilder = new StringBuilder("failed to check if network is connected - exception = ");
                stringBuilder.append((Object)exception);
                ironLog.error(stringBuilder.toString());
                return false;
            }
        }
        boolean bl = networkInfo.isConnected();
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONObject mergeJsons(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            try {
                return new JSONObject();
            }
            catch (JSONException jSONException) {}
            jSONException.printStackTrace();
            return jSONObject;
        } else {
            if (jSONObject == null) {
                return jSONObject2;
            }
            if (jSONObject2 == null) {
                return jSONObject;
            }
            Iterator iterator = jSONObject2.keys();
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                if (jSONObject.has(string)) continue;
                jSONObject.put(string, jSONObject2.get(string));
            }
        }
        return jSONObject;
    }

    public static List<Pair<String, String>> parseJsonToPairList(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            if (jSONObject != JSONObject.NULL) {
                Iterator iterator = jSONObject.keys();
                while (iterator.hasNext()) {
                    String string = (String)iterator.next();
                    if (jSONObject.get(string).toString().isEmpty()) continue;
                    arrayList.add((Object)new Pair((Object)string, (Object)jSONObject.get(string).toString()));
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return arrayList;
    }

    public static Map<String, String> parseJsonToStringMap(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        try {
            if (jSONObject != JSONObject.NULL) {
                Iterator iterator = jSONObject.keys();
                while (iterator.hasNext()) {
                    String string = (String)iterator.next();
                    if (jSONObject.get(string).toString().isEmpty()) continue;
                    hashMap.put((Object)string, (Object)jSONObject.get(string).toString());
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return hashMap;
    }

    static void saveBooleanToSharedPrefs(Context context, String string, boolean bl) {
        SharedPreferences.Editor editor = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit();
        editor.putBoolean(string, bl);
        editor.apply();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void saveDefaultEventsFormatterType(Context context, String string, String string2) {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        synchronized (IronSourceUtils.class) {
            try {
                try {
                    SharedPreferences.Editor editor = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit();
                    editor.putString(IronSourceUtils.getDefaultFormatterTypeByEventType(string), string2);
                    editor.commit();
                    // ** MonitorExit[class_] (shouldn't be in output)
                    return;
                }
                catch (Exception exception) {
                    IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                    IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                    StringBuilder stringBuilder = new StringBuilder("IronSourceUtils:saveDefaultEventsFormatterType(eventType: ");
                    stringBuilder.append(string);
                    stringBuilder.append(", formatterType:");
                    stringBuilder.append(string2);
                    stringBuilder.append(")");
                    ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
                    // ** MonitorExit[class_] (shouldn't be in output)
                    return;
                }
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void saveDefaultEventsURL(Context context, String string, String string2) {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        synchronized (IronSourceUtils.class) {
            try {
                try {
                    SharedPreferences.Editor editor = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit();
                    editor.putString(IronSourceUtils.getDefaultEventsUrlByEventType(string), string2);
                    editor.commit();
                    // ** MonitorExit[class_] (shouldn't be in output)
                    return;
                }
                catch (Exception exception) {
                    IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
                    IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
                    StringBuilder stringBuilder = new StringBuilder("IronSourceUtils:saveDefaultEventsURL(eventType: ");
                    stringBuilder.append(string);
                    stringBuilder.append(", eventsUrl:");
                    stringBuilder.append(string2);
                    stringBuilder.append(")");
                    ironSourceLoggerManager.logException(ironSourceTag, stringBuilder.toString(), exception);
                    // ** MonitorExit[class_] (shouldn't be in output)
                    return;
                }
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void saveDefaultNonConnectivityEvents(Context var0, String var1_1, int[] var2_2) {
        var20_3 = IronSourceUtils.class;
        // MONITORENTER : com.ironsource.mediationsdk.utils.IronSourceUtils.class
        try {
            var13_5 = var0.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
            var14_6 = null;
            if (var2_2 == null) ** GOTO lbl14
            var15_7 = new StringBuilder();
            for (var3_4 = 0; var3_4 < var2_2.length; ++var3_4) {
                var15_7.append(var2_2[var3_4]);
                var15_7.append(",");
            }
            var14_6 = var15_7.toString();
lbl14: // 2 sources:
            var13_5.putString(IronSourceUtils.getDefaultNonConnectivityEventsByEventType(var1_1), var14_6);
            var13_5.commit();
            // MONITOREXIT : var20_3
            return;
        }
        catch (Throwable var12_8) {
            throw var12_8;
        }
        catch (Exception var4_9) {
            var5_10 = IronSourceLoggerManager.getLogger();
            var6_11 = IronSourceLogger.IronSourceTag.NATIVE;
            var7_12 = new StringBuilder("IronSourceUtils:saveDefaultNonConnectivityEvents(eventType: ");
            var7_12.append(var1_1);
            var7_12.append(", nonConnectivityEvents:");
            var7_12.append((Object)var2_2);
            var7_12.append(")");
            var5_10.logException(var6_11, var7_12.toString(), var4_9);
            // MONITOREXIT : var20_3
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void saveDefaultOptInEvents(Context var0, String var1_1, int[] var2_2) {
        var20_3 = IronSourceUtils.class;
        // MONITORENTER : com.ironsource.mediationsdk.utils.IronSourceUtils.class
        try {
            var13_5 = var0.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
            var14_6 = null;
            if (var2_2 == null) ** GOTO lbl14
            var15_7 = new StringBuilder();
            for (var3_4 = 0; var3_4 < var2_2.length; ++var3_4) {
                var15_7.append(var2_2[var3_4]);
                var15_7.append(",");
            }
            var14_6 = var15_7.toString();
lbl14: // 2 sources:
            var13_5.putString(IronSourceUtils.getDefaultOptInEventsByEventType(var1_1), var14_6);
            var13_5.commit();
            // MONITOREXIT : var20_3
            return;
        }
        catch (Throwable var12_8) {
            throw var12_8;
        }
        catch (Exception var4_9) {
            var5_10 = IronSourceLoggerManager.getLogger();
            var6_11 = IronSourceLogger.IronSourceTag.NATIVE;
            var7_12 = new StringBuilder("IronSourceUtils:saveDefaultOptInEvents(eventType: ");
            var7_12.append(var1_1);
            var7_12.append(", optInEvents:");
            var7_12.append((Object)var2_2);
            var7_12.append(")");
            var5_10.logException(var6_11, var7_12.toString(), var4_9);
            // MONITOREXIT : var20_3
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void saveDefaultOptOutEvents(Context var0, String var1_1, int[] var2_2) {
        var20_3 = IronSourceUtils.class;
        // MONITORENTER : com.ironsource.mediationsdk.utils.IronSourceUtils.class
        try {
            var13_5 = var0.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
            var14_6 = null;
            if (var2_2 == null) ** GOTO lbl14
            var15_7 = new StringBuilder();
            for (var3_4 = 0; var3_4 < var2_2.length; ++var3_4) {
                var15_7.append(var2_2[var3_4]);
                var15_7.append(",");
            }
            var14_6 = var15_7.toString();
lbl14: // 2 sources:
            var13_5.putString(IronSourceUtils.getDefaultOptOutEventsByEventType(var1_1), var14_6);
            var13_5.commit();
            // MONITOREXIT : var20_3
            return;
        }
        catch (Throwable var12_8) {
            throw var12_8;
        }
        catch (Exception var4_9) {
            var5_10 = IronSourceLoggerManager.getLogger();
            var6_11 = IronSourceLogger.IronSourceTag.NATIVE;
            var7_12 = new StringBuilder("IronSourceUtils:saveDefaultOptOutEvents(eventType: ");
            var7_12.append(var1_1);
            var7_12.append(", optOutEvents:");
            var7_12.append((Object)var2_2);
            var7_12.append(")");
            var5_10.logException(var6_11, var7_12.toString(), var4_9);
            // MONITOREXIT : var20_3
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void saveDefaultTriggerEvents(Context var0, String var1_1, int[] var2_2) {
        var20_3 = IronSourceUtils.class;
        // MONITORENTER : com.ironsource.mediationsdk.utils.IronSourceUtils.class
        try {
            var13_5 = var0.getSharedPreferences("Mediation_Shared_Preferences", 0).edit();
            var14_6 = null;
            if (var2_2 == null) ** GOTO lbl14
            var15_7 = new StringBuilder();
            for (var3_4 = 0; var3_4 < var2_2.length; ++var3_4) {
                var15_7.append(var2_2[var3_4]);
                var15_7.append(",");
            }
            var14_6 = var15_7.toString();
lbl14: // 2 sources:
            var13_5.putString(IronSourceUtils.getDefaultTriggerEventsByEventType(var1_1), var14_6);
            var13_5.commit();
            // MONITOREXIT : var20_3
            return;
        }
        catch (Throwable var12_8) {
            throw var12_8;
        }
        catch (Exception var4_9) {
            var5_10 = IronSourceLoggerManager.getLogger();
            var6_11 = IronSourceLogger.IronSourceTag.NATIVE;
            var7_12 = new StringBuilder("IronSourceUtils:saveDefaultTriggerEvents(eventType: ");
            var7_12.append(var1_1);
            var7_12.append(", triggerEvents:");
            var7_12.append((Object)var2_2);
            var7_12.append(")");
            var5_10.logException(var6_11, var7_12.toString(), var4_9);
            // MONITOREXIT : var20_3
            return;
        }
    }

    public static void saveFirstSessionTimestamp(Context context, long l2) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editor = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit();
        editor.putLong(FIRST_SESSION_TIMESTAMP, l2);
        editor.apply();
    }

    static void saveIntToSharedPrefs(Context context, String string, int n2) {
        SharedPreferences.Editor editor = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit();
        editor.putInt(string, n2);
        editor.apply();
    }

    public static void saveLastResponse(Context context, String string) {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        synchronized (IronSourceUtils.class) {
            SharedPreferences.Editor editor = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit();
            editor.putString(LAST_RESPONSE, string);
            editor.apply();
            // ** MonitorExit[var5_2] (shouldn't be in output)
            return;
        }
    }

    static void saveLongToSharedPrefs(Context context, String string, long l2) {
        SharedPreferences.Editor editor = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit();
        editor.putLong(string, l2);
        editor.apply();
    }

    static void saveStringToSharedPrefs(Context context, String string, String string2) {
        SharedPreferences.Editor editor = context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit();
        editor.putString(string, string2);
        editor.apply();
    }

    public static void sendAutomationLog(String string) {
        Class<IronSourceUtils> class_ = IronSourceUtils.class;
        synchronized (IronSourceUtils.class) {
            StringBuilder stringBuilder = new StringBuilder("automation_log:");
            stringBuilder.append(Long.toString((long)System.currentTimeMillis()));
            stringBuilder.append(" text: ");
            stringBuilder.append(string);
            String string2 = stringBuilder.toString();
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, string2, 0);
            // ** MonitorExit[var7_1] (shouldn't be in output)
            return;
        }
    }

    private static void setSerr(int n2) {
        serr = n2;
    }
}

