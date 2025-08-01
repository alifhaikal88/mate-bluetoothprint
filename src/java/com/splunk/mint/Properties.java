/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.location.Location
 *  android.os.Build
 *  android.os.Build$VERSION
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Locale
 *  org.json.JSONObject
 */
package com.splunk.mint;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Build;
import com.splunk.mint.BreadcrumbsLimited;
import com.splunk.mint.EnumActionType;
import com.splunk.mint.ExcludedUrls;
import com.splunk.mint.ExtraData;
import com.splunk.mint.Logger;
import com.splunk.mint.Mint;
import com.splunk.mint.MintLogLevel;
import com.splunk.mint.MintUrls;
import com.splunk.mint.RemoteSettings;
import com.splunk.mint.RemoteSettingsData;
import com.splunk.mint.StartedTransactions;
import com.splunk.mint.UidManager;
import com.splunk.mint.Utils;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;

public class Properties {
    static String API_KEY;
    protected static final String API_VERSION = "1";
    static String APP_PACKAGE;
    static String APP_VERSIONCODE;
    static String APP_VERSIONNAME;
    static int BATTERY_LEVEL = 0;
    static String CARRIER;
    static String CONNECTION;
    static String FILES_PATH;
    static boolean HAS_ROOT = false;
    static String ISFSENCRYPTED;
    static byte IS_GPS_ON = 0;
    static String LOCALE;
    static String LOG_FILTER;
    static int LOG_LINES = 0;
    static String OS_VERSION;
    static String PHONE_BRAND;
    static String PHONE_MODEL;
    static final String REMOTEIP_PLACEHOLDER = "{%#@@#%}";
    public static final String REST_VERSION = "1.0";
    static String SCREEN_ORIENTATION;
    protected static final String SDK_PLATFORM = "Android";
    public static final String SDK_VERSION = "5.2.4";
    static boolean SEND_LOG = false;
    static String STATE;
    static final String TAG = "Mint";
    static long TIMESTAMP = 0L;
    static String UID;
    public static boolean USER_OPTEDOUT = false;
    static String applicationEnvironment;
    public static int autoFlushInterval = 0;
    static final long backgroundSessionTimeout = 300L;
    static BreadcrumbsLimited breadcrumbs;
    private static final String[] defaultExcludedUrls;
    public static final ExcludedUrls excludedUrls;
    static ExtraData extraData;
    public static boolean flushOnlyOverWiFi;
    public static boolean hecEnabled;
    protected static String hecToken;
    private static boolean initialized;
    public static boolean isKitKat;
    public static String lastView;
    public static long lastViewTime;
    public static Location location;
    private static MintUrls mintUrls;
    static boolean proxyEnabled;
    static boolean sendOnlyWiFi;
    static volatile StartedTransactions startedTransactions;
    static String userIdentifier;

    static {
        defaultExcludedUrls = new String[]{"splkmobile.com"};
        excludedUrls = new ExcludedUrls(defaultExcludedUrls);
        CONNECTION = "NA";
        STATE = "NA";
        FILES_PATH = null;
        APP_VERSIONNAME = "NA";
        APP_VERSIONCODE = "NA";
        APP_PACKAGE = "NA";
        ISFSENCRYPTED = "NA";
        BATTERY_LEVEL = 50;
        OS_VERSION = "NA";
        PHONE_MODEL = "NA";
        PHONE_BRAND = null;
        API_KEY = "NA";
        HAS_ROOT = false;
        LOCALE = "NA";
        CARRIER = "NA";
        SCREEN_ORIENTATION = "NA";
        UID = "";
        breadcrumbs = new BreadcrumbsLimited();
        extraData = new ExtraData();
        SEND_LOG = false;
        LOG_FILTER = "";
        LOG_LINES = 500;
        TIMESTAMP = 0L;
        proxyEnabled = false;
        IS_GPS_ON = (byte)2;
        sendOnlyWiFi = false;
        userIdentifier = "NA";
        applicationEnvironment = "Release";
        startedTransactions = new StartedTransactions();
        isKitKat = false;
        flushOnlyOverWiFi = false;
        autoFlushInterval = 300000;
        USER_OPTEDOUT = false;
        lastView = "NA";
        lastViewTime = 0L;
        hecEnabled = false;
    }

    protected static final String getSeparator(byte by) {
        return Properties.getSeparator(by, Utils.getTime());
    }

    protected static final String getSeparator(byte by, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{^1^");
        stringBuilder.append(EnumActionType.getStringFromType(by));
        stringBuilder.append("^");
        stringBuilder.append(string2);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    protected static void initialize(Context context, String string2, String string3, String string4) {
        block13 : {
            block12 : {
                if (!initialized) {
                    startedTransactions = null;
                    UID = UidManager.getUid(context);
                    mintUrls = new MintUrls(string2, string3, string4);
                    HAS_ROOT = Utils.checkForRoot();
                    RemoteSettingsData remoteSettingsData = RemoteSettings.loadRemoteSettings(context);
                    if (remoteSettingsData != null) {
                        RemoteSettingsProps.logLevel = remoteSettingsData.logLevel;
                        RemoteSettingsProps.eventLevel = remoteSettingsData.eventLevel;
                        RemoteSettingsProps.netMonitoringEnabled = remoteSettingsData.netMonitoring;
                        RemoteSettingsProps.sessionTime = remoteSettingsData.sessionTime;
                        RemoteSettingsProps.hashCode = remoteSettingsData.hashCode;
                        try {
                            RemoteSettingsProps.devSettings = new JSONObject(remoteSettingsData.devSettings);
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                        }
                    }
                    try {
                        FILES_PATH = context.getFilesDir().getAbsolutePath();
                    }
                    catch (Exception exception) {
                        if (!Mint.DEBUG) break block12;
                        exception.printStackTrace();
                    }
                }
            }
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                APP_VERSIONNAME = packageInfo.versionName;
                APP_VERSIONCODE = String.valueOf((int)packageInfo.versionCode);
                APP_PACKAGE = packageInfo.packageName;
            }
            catch (Exception exception) {
                Logger.logError("Error collecting information about the package!");
                if (!Mint.DEBUG) break block13;
                exception.printStackTrace();
            }
        }
        PHONE_MODEL = Build.MODEL;
        PHONE_BRAND = Build.MANUFACTURER;
        OS_VERSION = Build.VERSION.RELEASE;
        lastView = "NA";
        ISFSENCRYPTED = Utils.isFSEncrypted(context);
        BATTERY_LEVEL = Utils.getBatteryLevel(context);
        isKitKat = Utils.isKitKat();
        if (breadcrumbs == null) {
            breadcrumbs = new BreadcrumbsLimited();
        }
        if (extraData == null) {
            extraData = new ExtraData();
        }
        if (startedTransactions == null) {
            startedTransactions = new StartedTransactions();
        }
        IS_GPS_ON = Utils.isGPSOn(context);
        LOCALE = Locale.getDefault().getCountry();
        String string5 = LOCALE;
        if (string5 == null || string5.length() == 0) {
            LOCALE = "NA";
        }
        CARRIER = Utils.getCarrier(context);
        SCREEN_ORIENTATION = Utils.getScreenOrientation(context);
        HashMap<String, String> hashMap = Utils.getConnectionInfo(context);
        CONNECTION = (String)hashMap.get((Object)"connection");
        STATE = (String)hashMap.get((Object)"state");
        initialized = true;
    }

    public static boolean isPluginInitialized() {
        if (!initialized) {
            Logger.logWarning("Mint SDK is not initialized!");
        }
        return initialized;
    }

    public static void uninitialize() {
        initialized = false;
    }

    public static class RemoteSettingsProps {
        static JSONObject devSettings;
        static Integer eventLevel;
        static String hashCode;
        static Integer logLevel;
        static Boolean netMonitoringEnabled;
        static Integer sessionTime;

        static {
            logLevel = Utils.convertLoggingLevelToInt(MintLogLevel.Verbose);
            eventLevel = Utils.convertLoggingLevelToInt(MintLogLevel.Verbose);
            netMonitoringEnabled = true;
            sessionTime = 60;
            devSettings = new JSONObject();
            hashCode = "none";
        }

        public static String toReadableFormat() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("loglevel: ");
            stringBuilder.append(String.valueOf((Object)logLevel));
            stringBuilder.append(" eventLevel: ");
            stringBuilder.append(String.valueOf((Object)eventLevel));
            stringBuilder.append(" netMonitoring: ");
            stringBuilder.append(String.valueOf((Object)netMonitoringEnabled));
            stringBuilder.append(" sessionTime: ");
            stringBuilder.append(String.valueOf((Object)sessionTime));
            stringBuilder.append(" devSettings: ");
            stringBuilder.append(devSettings.toString());
            stringBuilder.append(" hashCode: ");
            stringBuilder.append(hashCode);
            return stringBuilder.toString();
        }
    }

}

