/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.ActivityManager
 *  android.content.BroadcastReceiver
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.content.pm.ConfigurationInfo
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.PackageManager$NameNotFoundException
 *  android.content.pm.Signature
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.hardware.Sensor
 *  android.hardware.SensorManager
 *  android.media.AudioManager
 *  android.media.MediaCodecInfo
 *  android.media.MediaCodecList
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.os.ext.SdkExtensions
 *  android.provider.Settings
 *  android.provider.Settings$Global
 *  android.provider.Settings$Secure
 *  android.provider.Settings$System
 *  android.telephony.TelephonyManager
 *  android.util.DisplayMetrics
 *  com.unity3d.services.core.device.AdvertisingId
 *  com.unity3d.services.core.device.OpenAdvertisingId
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.preferences.AndroidPreferences
 *  com.unity3d.services.core.properties.ClientProperties
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  java.io.ByteArrayInputStream
 *  java.io.File
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.RandomAccessFile
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.security.MessageDigest
 *  java.security.cert.Certificate
 *  java.security.cert.CertificateFactory
 *  java.security.cert.X509Certificate
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.UUID
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.core.device;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.os.ext.SdkExtensions;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.unity3d.services.core.device.AdvertisingId;
import com.unity3d.services.core.device.OpenAdvertisingId;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.preferences.AndroidPreferences;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

public class Device {
    private static ConcurrentHashMap<String, Boolean> _reportedWarning = new ConcurrentHashMap();
    private static SDKMetricsSender sdkMetricsSender = (SDKMetricsSender)Utilities.getService(SDKMetricsSender.class);

    public static String getAdvertisingTrackingId() {
        return AdvertisingId.getAdvertisingTrackingId();
    }

    public static int getApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    /*
     * Exception decompiling
     */
    public static String getApkDigest() throws Exception {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29.1 : GETSTATIC : trying to set 1 previously set to 0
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

    public static String getAuid() {
        return AndroidPreferences.getString((String)"supersonic_shared_preferen", (String)"auid");
    }

    public static float getBatteryLevel() {
        Intent intent;
        if (ClientProperties.getApplicationContext() != null && (intent = ClientProperties.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
            int n2 = intent.getIntExtra("level", -1);
            int n3 = intent.getIntExtra("scale", -1);
            return (float)n2 / (float)n3;
        }
        return -1.0f;
    }

    public static int getBatteryStatus() {
        Intent intent;
        if (ClientProperties.getApplicationContext() != null && (intent = ClientProperties.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
            return intent.getIntExtra("status", -1);
        }
        return -1;
    }

    public static String getBoard() {
        return Build.BOARD;
    }

    public static String getBootloader() {
        return Build.BOOTLOADER;
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    public static String getBuildId() {
        return Build.ID;
    }

    public static String getBuildVersionIncremental() {
        return Build.VERSION.INCREMENTAL;
    }

    public static long getCPUCount() {
        return Runtime.getRuntime().availableProcessors();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String getCertificateFingerprint() {
        PackageManager packageManager = ClientProperties.getApplicationContext().getPackageManager();
        String string = ClientProperties.getApplicationContext().getPackageName();
        Signature[] arrsignature = packageManager.getPackageInfo((String)string, (int)64).signatures;
        if (arrsignature == null) return null;
        try {
            if (arrsignature.length < 1) return null;
            X509Certificate x509Certificate = (X509Certificate)CertificateFactory.getInstance((String)"X.509").generateCertificate((InputStream)new ByteArrayInputStream(arrsignature[0].toByteArray()));
            return Utilities.toHexString((byte[])MessageDigest.getInstance((String)"SHA-1").digest(x509Certificate.getEncoded()));
        }
        catch (Exception exception) {
            DeviceLog.exception("Exception when signing certificate fingerprint", exception);
        }
        return null;
    }

    public static String getConnectionType() {
        if (Device.isUsingWifi()) {
            return "wifi";
        }
        if (Device.isActiveNetworkConnected()) {
            return "cellular";
        }
        return "none";
    }

    public static String getDevice() {
        return Build.DEVICE;
    }

    public static float getDisplayMetricDensity() {
        if (ClientProperties.getApplicationContext() != null) {
            return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().density;
        }
        return -1.0f;
    }

    public static long getElapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    public static int getExtensionVersion() {
        if (Build.VERSION.SDK_INT >= 30) {
            return SdkExtensions.getExtensionVersion((int)30);
        }
        return -1;
    }

    public static String getFingerprint() {
        return Build.FINGERPRINT;
    }

    public static long getFreeMemory() {
        return Device.getMemoryInfo(MemoryInfoType.FREE_MEMORY);
    }

    public static long getFreeSpace(File file) {
        if (file != null && file.exists()) {
            return Math.round((float)(file.getFreeSpace() / 1024L));
        }
        return -1L;
    }

    public static String getGLVersion() {
        ConfigurationInfo configurationInfo;
        ActivityManager activityManager;
        if (ClientProperties.getApplicationContext() != null && (activityManager = (ActivityManager)ClientProperties.getApplicationContext().getSystemService("activity")) != null && (configurationInfo = activityManager.getDeviceConfigurationInfo()) != null) {
            return configurationInfo.getGlEsVersion();
        }
        return null;
    }

    public static String getHardware() {
        return Build.HARDWARE;
    }

    public static String getHost() {
        return Build.HOST;
    }

    public static String getIdfi() {
        String string = AndroidPreferences.getString((String)"unityads-installinfo", (String)"unityads-idfi");
        if (string == null) {
            string = Device.getAuid();
        }
        if (string == null) {
            string = Device.getUniqueEventId();
            AndroidPreferences.setString((String)"unityads-installinfo", (String)"unityads-idfi", (String)string);
        }
        return string;
    }

    public static String getManufacturer() {
        return Build.MANUFACTURER;
    }

    /*
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    private static long getMemoryInfo(MemoryInfoType memoryInfoType) {
        void var6_12;
        block21 : {
            RandomAccessFile randomAccessFile;
            block19 : {
                RandomAccessFile randomAccessFile2;
                block20 : {
                    IOException iOException;
                    block18 : {
                        int n2 = 1.$SwitchMap$com$unity3d$services$core$device$Device$MemoryInfoType[memoryInfoType.ordinal()];
                        int n3 = 2;
                        if (n2 != 1) {
                            if (n2 != n3) {
                                n3 = -1;
                            }
                        } else {
                            n3 = 1;
                        }
                        String string = null;
                        randomAccessFile2 = new RandomAccessFile("/proc/meminfo", "r");
                        for (int i2 = 0; i2 < n3; ++i2) {
                            string = randomAccessFile2.readLine();
                        }
                        long l2 = Device.getMemoryValueFromString(string);
                        try {
                            randomAccessFile2.close();
                            return l2;
                        }
                        catch (IOException iOException2) {
                            DeviceLog.exception("Error closing RandomAccessFile", (Exception)((Object)iOException2));
                            return l2;
                        }
                        catch (IOException iOException3) {
                            break block18;
                        }
                        catch (Throwable throwable) {
                            randomAccessFile = null;
                            break block19;
                        }
                        catch (IOException iOException4) {
                            randomAccessFile2 = null;
                            iOException = iOException4;
                        }
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Error while reading memory info: ");
                    stringBuilder.append((Object)memoryInfoType);
                    DeviceLog.exception(stringBuilder.toString(), (Exception)((Object)iOException));
                    if (randomAccessFile2 == null) break block20;
                    try {
                        randomAccessFile2.close();
                    }
                    catch (IOException iOException5) {
                        DeviceLog.exception("Error closing RandomAccessFile", (Exception)((Object)iOException5));
                    }
                }
                return -1L;
                catch (Throwable throwable) {
                    randomAccessFile = randomAccessFile2;
                }
            }
            if (randomAccessFile == null) break block21;
            try {
                randomAccessFile.close();
            }
            catch (IOException iOException) {
                DeviceLog.exception("Error closing RandomAccessFile", (Exception)((Object)iOException));
            }
        }
        throw var6_12;
    }

    private static long getMemoryValueFromString(String string) {
        if (string != null) {
            Matcher matcher = Pattern.compile((String)"(\\d+)").matcher((CharSequence)string);
            String string2 = "";
            while (matcher.find()) {
                string2 = matcher.group(1);
            }
            return Long.parseLong((String)string2);
        }
        return -1L;
    }

    public static String getModel() {
        return Build.MODEL;
    }

    public static String getNetworkCountryISO() {
        if (ClientProperties.getApplicationContext() != null) {
            return ((TelephonyManager)ClientProperties.getApplicationContext().getSystemService("phone")).getNetworkCountryIso();
        }
        return "";
    }

    public static boolean getNetworkMetered() {
        if (ClientProperties.getApplicationContext() != null && Build.VERSION.SDK_INT >= 16) {
            ConnectivityManager connectivityManager = (ConnectivityManager)ClientProperties.getApplicationContext().getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            return connectivityManager.isActiveNetworkMetered();
        }
        return false;
    }

    public static String getNetworkOperator() {
        if (ClientProperties.getApplicationContext() != null) {
            return ((TelephonyManager)ClientProperties.getApplicationContext().getSystemService("phone")).getNetworkOperator();
        }
        return "";
    }

    public static String getNetworkOperatorName() {
        if (ClientProperties.getApplicationContext() != null) {
            return ((TelephonyManager)ClientProperties.getApplicationContext().getSystemService("phone")).getNetworkOperatorName();
        }
        return "";
    }

    /*
     * Exception decompiling
     */
    public static int getNetworkType() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25 : ICONST_M1 : trying to set 0 previously set to 1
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

    private static ArrayList<String> getNewAbiList() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((Collection)Arrays.asList((Object[])Build.SUPPORTED_ABIS));
        return arrayList;
    }

    private static ArrayList<String> getOldAbiList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)Build.CPU_ABI);
        arrayList.add((Object)Build.CPU_ABI2);
        return arrayList;
    }

    public static String getOpenAdvertisingTrackingId() {
        return OpenAdvertisingId.getOpenAdvertisingTrackingId();
    }

    public static String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    public static JSONObject getPackageInfo(PackageManager packageManager) throws PackageManager.NameNotFoundException, JSONException {
        String string = ClientProperties.getAppName();
        PackageInfo packageInfo = packageManager.getPackageInfo(string, 0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("installer", (Object)packageManager.getInstallerPackageName(string));
        jSONObject.put("firstInstallTime", packageInfo.firstInstallTime);
        jSONObject.put("lastUpdateTime", packageInfo.lastUpdateTime);
        jSONObject.put("versionCode", packageInfo.versionCode);
        jSONObject.put("versionName", (Object)packageInfo.versionName);
        jSONObject.put("packageName", (Object)packageInfo.packageName);
        return jSONObject;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static Map<String, String> getProcessInfo() {
        RandomAccessFile randomAccessFile;
        void var2_6;
        block13 : {
            RandomAccessFile randomAccessFile2;
            HashMap hashMap;
            IOException iOException;
            block12 : {
                hashMap = new HashMap();
                randomAccessFile2 = new RandomAccessFile("/proc/self/stat", "r");
                hashMap.put((Object)"stat", (Object)randomAccessFile2.readLine());
                randomAccessFile2.close();
                return hashMap;
                catch (IOException iOException2) {
                    break block12;
                }
                catch (Throwable throwable) {
                    randomAccessFile = null;
                    break block13;
                }
                catch (IOException iOException3) {
                    randomAccessFile2 = null;
                    iOException = iOException3;
                }
            }
            DeviceLog.exception("Error while reading processor info: ", (Exception)((Object)iOException));
            if (randomAccessFile2 == null) return hashMap;
            try {
                randomAccessFile2.close();
                return hashMap;
            }
            catch (IOException iOException4) {
                DeviceLog.exception("Error closing RandomAccessFile", (Exception)((Object)iOException4));
            }
            return hashMap;
            catch (Throwable throwable) {
                randomAccessFile = randomAccessFile2;
            }
        }
        if (randomAccessFile == null) throw var2_6;
        try {
            randomAccessFile.close();
            throw var2_6;
        }
        catch (IOException iOException) {
            DeviceLog.exception("Error closing RandomAccessFile", (Exception)((Object)iOException));
        }
        throw var2_6;
    }

    public static String getProduct() {
        return Build.PRODUCT;
    }

    public static int getRingerMode() {
        if (ClientProperties.getApplicationContext() != null) {
            AudioManager audioManager = (AudioManager)ClientProperties.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                return audioManager.getRingerMode();
            }
            return -2;
        }
        return -1;
    }

    public static int getScreenBrightness() {
        if (ClientProperties.getApplicationContext() != null) {
            return Settings.System.getInt((ContentResolver)ClientProperties.getApplicationContext().getContentResolver(), (String)"screen_brightness", (int)-1);
        }
        return -1;
    }

    public static int getScreenDensity() {
        if (ClientProperties.getApplicationContext() != null) {
            return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().densityDpi;
        }
        return -1;
    }

    public static int getScreenHeight() {
        if (ClientProperties.getApplicationContext() != null) {
            return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().heightPixels;
        }
        return -1;
    }

    public static int getScreenLayout() {
        if (ClientProperties.getApplicationContext() != null) {
            return ClientProperties.getApplicationContext().getResources().getConfiguration().screenLayout;
        }
        return -1;
    }

    public static int getScreenWidth() {
        if (ClientProperties.getApplicationContext() != null) {
            return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().widthPixels;
        }
        return -1;
    }

    public static List<Sensor> getSensorList() {
        if (ClientProperties.getApplicationContext() != null) {
            return ((SensorManager)ClientProperties.getApplicationContext().getSystemService("sensor")).getSensorList(-1);
        }
        return null;
    }

    public static int getStreamMaxVolume(int n2) {
        if (ClientProperties.getApplicationContext() != null) {
            AudioManager audioManager = (AudioManager)ClientProperties.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                return audioManager.getStreamMaxVolume(n2);
            }
            return -2;
        }
        return -1;
    }

    public static int getStreamVolume(int n2) {
        if (ClientProperties.getApplicationContext() != null) {
            AudioManager audioManager = (AudioManager)ClientProperties.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                return audioManager.getStreamVolume(n2);
            }
            return -2;
        }
        return -1;
    }

    public static ArrayList<String> getSupportedAbis() {
        if (Device.getApiLevel() < 21) {
            return Device.getOldAbiList();
        }
        return Device.getNewAbiList();
    }

    public static String getSystemProperty(String string, String string2) {
        if (string2 != null) {
            return System.getProperty((String)string, (String)string2);
        }
        return System.getProperty((String)string);
    }

    public static long getTotalMemory() {
        return Device.getMemoryInfo(MemoryInfoType.TOTAL_MEMORY);
    }

    public static long getTotalSpace(File file) {
        if (file != null && file.exists()) {
            return Math.round((float)(file.getTotalSpace() / 1024L));
        }
        return -1L;
    }

    public static String getUniqueEventId() {
        return UUID.randomUUID().toString();
    }

    public static long getUptime() {
        return SystemClock.uptimeMillis();
    }

    public static boolean hasAV1Decoder() {
        return Device.selectAllDecodeCodecs("video/av01").size() > 0;
    }

    public static boolean hasX264Decoder() {
        return Device.selectAllDecodeCodecs("video/avc").size() > 0;
    }

    public static boolean hasX265Decoder() {
        return Device.selectAllDecodeCodecs("video/hevc").size() > 0;
    }

    public static boolean isActiveNetworkConnected() {
        Context context = ClientProperties.getApplicationContext();
        boolean bl = false;
        if (context != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager)ClientProperties.getApplicationContext().getSystemService("connectivity");
            bl = false;
            if (connectivityManager != null) {
                NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
                bl = false;
                if (networkInfo != null) {
                    boolean bl2 = networkInfo.isConnected();
                    bl = false;
                    if (bl2) {
                        bl = true;
                    }
                }
            }
        }
        return bl;
    }

    public static Boolean isAdbEnabled() {
        if (Device.getApiLevel() < 17) {
            return Device.oldAdbStatus();
        }
        return Device.newAdbStatus();
    }

    private static boolean isHardwareAccelerated(MediaCodecInfo mediaCodecInfo, String string) {
        if (Device.getApiLevel() >= 29) {
            return Device.isHardwareAcceleratedV29(mediaCodecInfo);
        }
        return true ^ Device.isSoftwareOnly(mediaCodecInfo, string);
    }

    private static boolean isHardwareAcceleratedV29(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    public static boolean isLimitAdTrackingEnabled() {
        return AdvertisingId.getLimitedAdTracking();
    }

    public static boolean isLimitOpenAdTrackingEnabled() {
        return OpenAdvertisingId.getLimitedOpenAdTracking();
    }

    public static boolean isRooted() {
        try {
            boolean bl = Device.searchPathForBinary("su");
            return bl;
        }
        catch (Exception exception) {
            DeviceLog.exception("Rooted check failed", exception);
            return false;
        }
    }

    private static boolean isSoftwareOnly(MediaCodecInfo mediaCodecInfo, String string) {
        boolean bl;
        block6 : {
            block5 : {
                if (Device.getApiLevel() >= 29) {
                    return Device.isSoftwareOnlyV29(mediaCodecInfo);
                }
                String string2 = mediaCodecInfo.getName().toLowerCase();
                if (string2.startsWith("arc.")) {
                    return false;
                }
                if (string2.startsWith("omx.google.") || string2.startsWith("omx.ffmpeg.") || string2.startsWith("omx.sec.") && string2.contains((CharSequence)".sw.") || string2.equals((Object)"omx.qcom.video.decoder.hevcswvdec") || string2.startsWith("c2.android.") || string2.startsWith("c2.google.")) break block5;
                boolean bl2 = string2.startsWith("omx.");
                bl = false;
                if (bl2) break block6;
                boolean bl3 = string2.startsWith("c2.");
                bl = false;
                if (bl3) break block6;
            }
            bl = true;
        }
        return bl;
    }

    private static boolean isSoftwareOnlyV29(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    public static boolean isUSBConnected() {
        Intent intent;
        if (ClientProperties.getApplicationContext() != null && (intent = ClientProperties.getApplicationContext().registerReceiver(null, new IntentFilter("android.hardware.usb.action.USB_STATE"))) != null) {
            return intent.getBooleanExtra("connected", false);
        }
        return false;
    }

    public static boolean isUsingWifi() {
        Context context = ClientProperties.getApplicationContext();
        boolean bl = false;
        if (context != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager)ClientProperties.getApplicationContext().getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            TelephonyManager telephonyManager = (TelephonyManager)ClientProperties.getApplicationContext().getSystemService("phone");
            NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
            bl = false;
            if (networkInfo != null) {
                boolean bl2 = connectivityManager.getBackgroundDataSetting();
                bl = false;
                if (bl2) {
                    boolean bl3 = connectivityManager.getActiveNetworkInfo().isConnected();
                    bl = false;
                    if (bl3) {
                        if (telephonyManager == null) {
                            return false;
                        }
                        int n2 = networkInfo.getType();
                        bl = false;
                        if (n2 == 1) {
                            boolean bl4 = networkInfo.isConnected();
                            bl = false;
                            if (bl4) {
                                bl = true;
                            }
                        }
                    }
                }
            }
        }
        return bl;
    }

    public static boolean isWiredHeadsetOn() {
        if (ClientProperties.getApplicationContext() != null) {
            return ((AudioManager)ClientProperties.getApplicationContext().getSystemService("audio")).isWiredHeadsetOn();
        }
        return false;
    }

    private static Boolean newAdbStatus() {
        boolean bl;
        block3 : {
            try {
                int n2 = Settings.Global.getInt((ContentResolver)ClientProperties.getApplicationContext().getContentResolver(), (String)"adb_enabled", (int)0);
                bl = false;
                if (1 != n2) break block3;
                bl = true;
            }
            catch (Exception exception) {
                DeviceLog.exception("Problems fetching adb enabled status", exception);
                return null;
            }
        }
        Boolean bl2 = bl;
        return bl2;
    }

    private static Boolean oldAdbStatus() {
        boolean bl;
        block3 : {
            try {
                int n2 = Settings.Secure.getInt((ContentResolver)ClientProperties.getApplicationContext().getContentResolver(), (String)"adb_enabled", (int)0);
                bl = false;
                if (1 != n2) break block3;
                bl = true;
            }
            catch (Exception exception) {
                DeviceLog.exception("Problems fetching adb enabled status", exception);
                return null;
            }
        }
        Boolean bl2 = bl;
        return bl2;
    }

    private static boolean searchPathForBinary(String string) {
        String[] arrstring = System.getenv((String)"PATH").split(":");
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            File[] arrfile;
            File file = new File(arrstring[i2]);
            if (!file.exists() || !file.isDirectory() || (arrfile = file.listFiles()) == null) continue;
            int n3 = arrfile.length;
            for (int i3 = 0; i3 < n3; ++i3) {
                if (!arrfile[i3].getName().equals((Object)string)) continue;
                return true;
            }
        }
        return false;
    }

    public static List<MediaCodecInfo> selectAllDecodeCodecs(String string) {
        ArrayList arrayList = new ArrayList();
        int n2 = MediaCodecList.getCodecCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            MediaCodecInfo mediaCodecInfo = MediaCodecList.getCodecInfoAt((int)i2);
            if (mediaCodecInfo.isEncoder()) continue;
            String[] arrstring = mediaCodecInfo.getSupportedTypes();
            for (int i3 = 0; i3 < arrstring.length; ++i3) {
                if (!arrstring[i3].equalsIgnoreCase(string) || !Device.isHardwareAccelerated(mediaCodecInfo, string)) continue;
                arrayList.add((Object)mediaCodecInfo);
            }
        }
        return arrayList;
    }

    public static final class MemoryInfoType
    extends Enum<MemoryInfoType> {
        private static final /* synthetic */ MemoryInfoType[] $VALUES;
        public static final /* enum */ MemoryInfoType FREE_MEMORY;
        public static final /* enum */ MemoryInfoType TOTAL_MEMORY;

        static {
            MemoryInfoType memoryInfoType;
            MemoryInfoType memoryInfoType2;
            TOTAL_MEMORY = memoryInfoType = new MemoryInfoType();
            FREE_MEMORY = memoryInfoType2 = new MemoryInfoType();
            $VALUES = new MemoryInfoType[]{memoryInfoType, memoryInfoType2};
        }

        public static MemoryInfoType valueOf(String string) {
            return (MemoryInfoType)Enum.valueOf(MemoryInfoType.class, (String)string);
        }

        public static MemoryInfoType[] values() {
            return (MemoryInfoType[])$VALUES.clone();
        }
    }

}

