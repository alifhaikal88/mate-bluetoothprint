/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.content.pm.PackageManager
 *  android.location.LocationManager
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.net.NetworkInfo$State
 *  android.net.wifi.WifiInfo
 *  android.net.wifi.WifiManager
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.Display
 *  android.view.WindowManager
 *  java.io.BufferedReader
 *  java.io.File
 *  java.io.FileReader
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Process
 *  java.lang.ProcessBuilder
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.text.DecimalFormat
 *  java.util.ArrayList
 *  java.util.Calendar
 *  java.util.HashMap
 *  java.util.TimeZone
 *  java.util.UUID
 *  java.util.regex.Pattern
 */
package com.splunk.mint;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.splunk.mint.Logger;
import com.splunk.mint.Mint;
import com.splunk.mint.MintLogLevel;
import com.splunk.mint.Properties;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;

class Utils {
    protected static final String CONNECTION = "connection";
    private static final int Debug = 20;
    private static final int Error = 60;
    private static final int Info = 30;
    protected static final String STATE = "state";
    private static final int Verbose = 10;
    private static final int Warning = 50;

    Utils() {
    }

    protected static boolean allowedToSendData() {
        return !Properties.flushOnlyOverWiFi || Utils.isWifi() != false;
    }

    protected static boolean checkForRoot() {
        for (String string2 : new String[]{"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"}) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("su");
            if (!new File(stringBuilder.toString()).exists()) continue;
            return true;
        }
        return false;
    }

    protected static int convertLoggingLevelToInt(MintLogLevel mintLogLevel) {
        if (mintLogLevel.equals((Object)MintLogLevel.Debug)) {
            return 20;
        }
        if (mintLogLevel.equals((Object)MintLogLevel.Error)) {
            return 60;
        }
        if (mintLogLevel.equals((Object)MintLogLevel.Info)) {
            return 30;
        }
        if (mintLogLevel.equals((Object)MintLogLevel.Verbose)) {
            return 10;
        }
        if (mintLogLevel.equals((Object)MintLogLevel.Warning)) {
            return 50;
        }
        return 10;
    }

    public static int getBatteryLevel(Context context) {
        Intent intent;
        if (Build.VERSION.SDK_INT >= 5 && (intent = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null) {
            int n = intent.getIntExtra("level", -1);
            int n2 = intent.getIntExtra("scale", -1);
            if (n != -1) {
                if (n2 == -1) {
                    return 50;
                }
                return Math.round((float)(100.0f * ((float)n / (float)n2)));
            }
        }
        return 50;
    }

    /*
     * Exception decompiling
     */
    protected static final String getCarrier(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33.1 : ALOAD_3 : trying to set 1 previously set to 0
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

    protected static HashMap<String, String> getConnectionInfo(Context context) {
        HashMap hashMap;
        block12 : {
            hashMap = new HashMap(2);
            hashMap.put((Object)CONNECTION, (Object)"NA");
            hashMap.put((Object)STATE, (Object)"NA");
            if (context == null) {
                if (Mint.DEBUG) {
                    Logger.logError("Context in getConnection is null!");
                    return hashMap;
                }
            } else {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    if (Mint.DEBUG) {
                        Logger.logError("PackageManager in CheckNetworkConnection is null!");
                        return hashMap;
                    }
                } else {
                    block13 : {
                        if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", Properties.APP_PACKAGE) != 0) break block12;
                        NetworkInfo networkInfo = ((ConnectivityManager)context.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (networkInfo == null) break block13;
                        if (networkInfo.getSubtypeName() != null && networkInfo.getSubtypeName().length() != 0) {
                            hashMap.put((Object)CONNECTION, (Object)networkInfo.getSubtypeName());
                        } else {
                            hashMap.put((Object)CONNECTION, (Object)networkInfo.getTypeName());
                        }
                        hashMap.put((Object)STATE, (Object)networkInfo.getState().toString());
                        return hashMap;
                    }
                    try {
                        hashMap.put((Object)CONNECTION, (Object)"No Connection");
                        return hashMap;
                    }
                    catch (Exception exception) {
                        if (!Mint.DEBUG) break block12;
                        Logger.logError("Could not get network connection state");
                        exception.printStackTrace();
                    }
                }
            }
        }
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected static final HashMap<String, String> getMemoryInfo() {
        InputStream inputStream;
        HashMap hashMap;
        block7 : {
            int n;
            boolean bl;
            boolean bl2;
            DecimalFormat decimalFormat;
            int n2;
            String[] arrstring;
            block6 : {
                hashMap = new HashMap(2);
                try {
                    String[] arrstring2 = new String[2];
                    n = 0;
                    arrstring2[0] = "/system/bin/cat";
                    arrstring2[1] = "/proc/meminfo";
                    inputStream = new ProcessBuilder(arrstring2).start().getInputStream();
                    StringBuilder stringBuilder = new StringBuilder();
                    byte[] arrby = new byte[1024];
                    while (inputStream.read(arrby) != -1) {
                        stringBuilder.append(new String(arrby));
                        arrstring = stringBuilder.toString().split("kB");
                        if (arrstring.length < 2) continue;
                        decimalFormat = new DecimalFormat("#.##");
                        n2 = arrstring.length;
                        bl2 = false;
                        bl = false;
                        break block6;
                    }
                    break block7;
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                    return hashMap;
                }
            }
            while (n < n2) {
                String string2 = arrstring[n];
                if (!bl2 && string2.contains((CharSequence)"MemTotal:")) {
                    hashMap.put((Object)"memTotal", (Object)String.valueOf((Object)decimalFormat.format((double)(Float.valueOf((String)string2.substring(string2.indexOf(" "), string2.lastIndexOf(" ")).trim()).floatValue() / 1024.0f))));
                    bl2 = true;
                }
                if (!bl && string2.contains((CharSequence)"MemFree:")) {
                    hashMap.put((Object)"memFree", (Object)String.valueOf((Object)decimalFormat.format((double)(Float.valueOf((String)string2.substring(string2.indexOf(" "), string2.lastIndexOf(" ")).trim()).floatValue() / 1024.0f))));
                    bl = true;
                }
                ++n;
            }
        }
        inputStream.close();
        return hashMap;
    }

    protected static final Long getMilisFromStart() {
        if (Properties.TIMESTAMP == 0L) {
            return 0L;
        }
        return System.currentTimeMillis() - Properties.TIMESTAMP;
    }

    protected static String getRandomSessionNumber() {
        return UUID.randomUUID().toString();
    }

    protected static String getScreenOrientation(Context context) {
        try {
            int n = ((WindowManager)context.getSystemService("window")).getDefaultDisplay().getRotation();
            if (n != 0) {
                if (n != 1) {
                    if (n != 2) {
                        if (n != 3) {
                            return "NA";
                        }
                        return "LandscapeLeft";
                    }
                    return "PortraitUpsideDown";
                }
                return "LandscapeRight";
            }
            return "Portrait";
        }
        catch (Exception exception) {
            if (Mint.DEBUG) {
                Logger.logError("Failed to get screen orientation!");
            }
            return "NA";
        }
    }

    protected static final String getTime() {
        String string2 = String.valueOf((long)System.currentTimeMillis());
        try {
            String string3 = String.valueOf((long)(Calendar.getInstance((TimeZone)TimeZone.getTimeZone((String)"UTC")).getTimeInMillis() / 1000L));
            return string3;
        }
        catch (Exception exception) {
            Logger.logWarning("Could not get the UTC time");
            return string2;
        }
    }

    /*
     * Exception decompiling
     */
    protected static String isFSEncrypted(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl21.1 : LDC : trying to set 0 previously set to 1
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected static byte isGPSOn(Context context) {
        boolean bl;
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.checkPermission("android.permission.ACCESS_FINE_LOCATION", Properties.APP_PACKAGE) != 0) return 2;
            bl = ((LocationManager)context.getSystemService("location")).isProviderEnabled("gps");
        }
        catch (Exception exception) {
            if (!Mint.DEBUG) return 2;
            Logger.logError("Could not get GPS state");
            exception.printStackTrace();
        }
        return (byte)(bl ^ true ? 1 : 0);
        return 2;
    }

    protected static final boolean isKitKat() {
        return Build.VERSION.SDK_INT == 19;
    }

    private static Boolean isWifi() {
        Boolean bl;
        block6 : {
            boolean bl2;
            block7 : {
                WifiManager wifiManager;
                Application application = Mint.getApplication();
                bl = false;
                if (application == null) {
                    return bl;
                }
                try {
                    wifiManager = (WifiManager)Mint.getApplication().getSystemService("wifi");
                    if (wifiManager == null) break block6;
                }
                catch (Exception exception) {
                    if (Mint.DEBUG) {
                        exception.printStackTrace();
                    }
                    return bl;
                }
                if (!wifiManager.isWifiEnabled()) break block6;
                int n = wifiManager.getConnectionInfo().getNetworkId();
                bl2 = false;
                if (n == -1) break block7;
                bl2 = true;
            }
            Boolean bl3 = bl2;
            return bl3;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    protected static String readFile(String string2) throws Exception {
        void var5_8;
        BufferedReader bufferedReader;
        block13 : {
            void var4_11;
            String string3;
            if (string2 == null) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("filePath Argument is null");
                throw illegalArgumentException;
            }
            StringBuilder stringBuilder = new StringBuilder();
            bufferedReader = null;
            BufferedReader bufferedReader2 = new BufferedReader((Reader)new FileReader(string2));
            while ((string3 = bufferedReader2.readLine()) != null) {
                stringBuilder.append(string3);
            }
            bufferedReader2.close();
            return stringBuilder.toString();
            catch (Throwable throwable) {
                bufferedReader = bufferedReader2;
                break block13;
            }
            catch (Exception exception) {
                bufferedReader = bufferedReader2;
                throw var4_11;
            }
            catch (Throwable throwable) {
                break block13;
            }
            catch (Exception exception) {
                // empty catch block
            }
            {
                throw var4_11;
            }
        }
        if (bufferedReader == null) throw var5_8;
        bufferedReader.close();
        throw var5_8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected static final String readLogs() {
        int n = Properties.LOG_LINES;
        if (n < 0) {
            n = 100;
        }
        String string2 = Properties.LOG_FILTER;
        StringBuilder stringBuilder = new StringBuilder();
        try {
            String string3;
            Runtime runtime = Runtime.getRuntime();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("logcat -d ");
            stringBuilder2.append(string2);
            BufferedReader bufferedReader = new BufferedReader((Reader)new InputStreamReader(runtime.exec(stringBuilder2.toString()).getInputStream()));
            ArrayList arrayList = new ArrayList();
            while ((string3 = bufferedReader.readLine()) != null) {
                arrayList.add((Object)string3);
            }
            if (arrayList.size() == 0) {
                return "You must add the android.permission.READ_LOGS permission to your manifest file!";
            }
            int n2 = arrayList.size() - n;
            if (n2 < 0) {
                n2 = 0;
            }
            while (n2 < arrayList.size()) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append((String)arrayList.get(n2));
                stringBuilder3.append("\n");
                stringBuilder.append(stringBuilder3.toString());
                ++n2;
            }
            return stringBuilder.toString().replaceAll(Pattern.quote((String)"}{^"), "}{ ^");
        }
        catch (Exception exception) {
            Logger.logError("Error reading logcat output!");
            return exception.getMessage();
        }
    }
}

