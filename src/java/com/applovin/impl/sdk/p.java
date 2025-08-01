/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.ActivityManager
 *  android.app.ActivityManager$MemoryInfo
 *  android.content.BroadcastReceiver
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.content.SharedPreferences
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Point
 *  android.hardware.Sensor
 *  android.hardware.SensorManager
 *  android.media.AudioDeviceInfo
 *  android.media.AudioManager
 *  android.net.ConnectivityManager
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Environment
 *  android.os.LocaleList
 *  android.os.PowerManager
 *  android.os.SystemClock
 *  android.preference.PreferenceManager
 *  android.provider.Settings
 *  android.provider.Settings$Global
 *  android.provider.Settings$Secure
 *  android.provider.Settings$SettingNotFoundException
 *  android.provider.Settings$System
 *  android.telephony.TelephonyManager
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.util.DisplayMetrics
 *  com.applovin.impl.b.a
 *  com.applovin.impl.sdk.AppLovinTargetingDataImpl
 *  com.applovin.impl.sdk.af
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.d.f
 *  com.applovin.impl.sdk.d.g
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.i
 *  com.applovin.impl.sdk.e.i$a
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.network.b
 *  com.applovin.impl.sdk.network.b$c
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.i
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.utils.r$a
 *  com.applovin.impl.sdk.utils.s
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdkSettings
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinUserSegment
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.nio.charset.Charset
 *  java.util.Arrays
 *  java.util.Date
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.TimeZone
 *  java.util.UUID
 *  java.util.concurrent.atomic.AtomicReference
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.applovin.impl.sdk.AppLovinTargetingDataImpl;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.af;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.c.e;
import com.applovin.impl.sdk.d.f;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.i;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.j;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.d;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.utils.s;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.x;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinUserSegment;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

public class p {
    private static final AtomicReference<d.a> h = new AtomicReference();
    private static final AtomicReference<a> j = new AtomicReference();
    private final o a;
    private final y b;
    private final Context c;
    private final Map<String, Object> d;
    private final Object e = new Object();
    private final Map<String, Object> f;
    private boolean g;
    private final AtomicReference<Integer> i = new AtomicReference();

    protected p(o o2) {
        if (o2 != null) {
            this.a = o2;
            this.b = o2.F();
            this.c = o.au();
            this.d = this.q();
            this.f = this.s();
            return;
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    private Integer A() {
        AudioManager audioManager = (AudioManager)this.c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        Float f2 = (Float)this.a.a(com.applovin.impl.sdk.c.b.eB);
        try {
            Integer n2 = (int)((float)audioManager.getStreamVolume(3) * f2.floatValue());
            return n2;
        }
        catch (Throwable throwable) {
            this.a.F();
            if (y.a()) {
                this.a.F().b("DataCollector", "Unable to collect device volume", throwable);
            }
            return null;
        }
    }

    private Boolean B() {
        AudioManager audioManager = (AudioManager)this.c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return audioManager.isMusicActive();
    }

    private Boolean C() {
        AudioManager audioManager = (AudioManager)this.c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return audioManager.isSpeakerphoneOn();
    }

    private double D() {
        double d2 = TimeZone.getDefault().getOffset(new Date().getTime());
        Double.isNaN((double)d2);
        double d3 = Math.round((double)(d2 * 10.0 / 3600000.0));
        Double.isNaN((double)d3);
        return d3 / 10.0;
    }

    private boolean E() {
        SensorManager sensorManager = (SensorManager)this.c.getSystemService("sensor");
        return sensorManager != null && sensorManager.getDefaultSensor(4) != null;
    }

    private String F() {
        TelephonyManager telephonyManager = (TelephonyManager)this.c.getSystemService("phone");
        if (telephonyManager != null) {
            return telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH);
        }
        return "";
    }

    private String G() {
        block3 : {
            TelephonyManager telephonyManager = (TelephonyManager)this.c.getSystemService("phone");
            if (telephonyManager != null) {
                try {
                    String string = telephonyManager.getNetworkOperator();
                    String string2 = string.substring(0, Math.min((int)3, (int)string.length()));
                    return string2;
                }
                catch (Throwable throwable) {
                    if (!y.a()) break block3;
                    this.b.b("DataCollector", "Unable to collect mobile country code", throwable);
                }
            }
        }
        return "";
    }

    private String H() {
        block3 : {
            TelephonyManager telephonyManager = (TelephonyManager)this.c.getSystemService("phone");
            if (telephonyManager != null) {
                try {
                    String string = telephonyManager.getNetworkOperator();
                    String string2 = string.substring(Math.min((int)3, (int)string.length()));
                    return string2;
                }
                catch (Throwable throwable) {
                    if (!y.a()) break block3;
                    this.b.b("DataCollector", "Unable to collect mobile network code", throwable);
                }
            }
        }
        return "";
    }

    private String I() {
        block3 : {
            TelephonyManager telephonyManager = (TelephonyManager)this.c.getSystemService("phone");
            if (telephonyManager != null) {
                try {
                    String string = telephonyManager.getNetworkOperatorName();
                    return string;
                }
                catch (Throwable throwable) {
                    if (!y.a()) break block3;
                    this.b.b("DataCollector", "Unable to collect carrier", throwable);
                }
            }
        }
        return "";
    }

    /*
     * Exception decompiling
     */
    private boolean J() {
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

    private boolean K() {
        String string = Build.TAGS;
        return string != null && string.contains((CharSequence)this.c("lz}$blpz"));
    }

    private boolean L() {
        String[] arrstring = new String[]{"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        for (int i2 = 0; i2 < 9; ++i2) {
            if (!new File(this.c(arrstring[i2])).exists()) continue;
            return true;
        }
        return false;
    }

    private Map<String, Object> a(Map<String, Object> map, boolean bl) {
        ArrayService arrayService;
        Map map2;
        PowerManager powerManager;
        String string;
        block37 : {
            block36 : {
                block35 : {
                    Boolean bl2;
                    Boolean bl3;
                    Integer n2;
                    Boolean bl4;
                    d.a a2;
                    map2 = CollectionUtils.map(map);
                    Point point = h.a(this.c);
                    map2.put((Object)"dx", (Object)point.x);
                    map2.put((Object)"dy", (Object)point.y);
                    if (bl) {
                        a2 = (d.a)h.get();
                        if (a2 != null) {
                            this.n();
                        } else if (w.b()) {
                            a2 = new d.a();
                            map2.put((Object)"inc", (Object)true);
                        } else {
                            a2 = this.a.K().l();
                        }
                    } else {
                        a2 = this.a.K().l();
                    }
                    String string2 = a2.b();
                    if (StringUtils.isValidString(string2)) {
                        map2.put((Object)"idfa", (Object)string2);
                    }
                    map2.put((Object)"dnt", (Object)a2.a());
                    map2.put((Object)"dnt_code", (Object)a2.c().a());
                    a a3 = (a)j.get();
                    if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.ed)).booleanValue() && a3 != null) {
                        map2.put((Object)"idfv", (Object)a3.a);
                        map2.put((Object)"idfv_scope", (Object)a3.b);
                    }
                    if ((bl3 = com.applovin.impl.b.a.b().a(this.c)) != null) {
                        map2.put((Object)"huc", (Object)bl3);
                    }
                    if ((bl4 = com.applovin.impl.b.a.a().a(this.c)) != null) {
                        map2.put((Object)"aru", (Object)bl4);
                    }
                    if ((bl2 = com.applovin.impl.b.a.c().a(this.c)) != null) {
                        map2.put((Object)"dns", (Object)bl2);
                    }
                    if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.ep)).booleanValue()) {
                        b b2 = this.v();
                        CollectionUtils.putIntegerIfValid((String)"act", (Integer)b2.a, (Map)map2);
                        CollectionUtils.putIntegerIfValid((String)"acm", (Integer)b2.b, (Map)map2);
                        CollectionUtils.putBooleanIfValid((String)"sowpie", (Boolean)b2.c, (Map)map2);
                    }
                    if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.ex)).booleanValue()) {
                        map2.put((Object)"mtl", (Object)this.a.U().getLastTrimMemoryLevel());
                    }
                    if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eA)).booleanValue()) {
                        map2.put((Object)"adr", (Object)this.J());
                    }
                    if ((n2 = bl ? (Integer)this.i.get() : this.A()) != null) {
                        map2.put((Object)"volume", (Object)n2);
                    }
                    CollectionUtils.putBooleanIfValid((String)"ma", (Boolean)this.B(), (Map)map2);
                    CollectionUtils.putBooleanIfValid((String)"spo", (Boolean)this.C(), (Map)map2);
                    try {
                        map2.put((Object)"sb", (Object)((int)(100.0f * ((float)Settings.System.getInt((ContentResolver)this.c.getContentResolver(), (String)"screen_brightness") / 255.0f))));
                    }
                    catch (Settings.SettingNotFoundException settingNotFoundException) {
                        if (!y.a()) break block35;
                        this.b.b("DataCollector", "Unable to collect screen brightness", settingNotFoundException);
                    }
                }
                if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eD)).booleanValue() && w.d((o)this.a)) {
                    af.b((o)this.a);
                    String string3 = af.a();
                    if (StringUtils.isValidString(string3)) {
                        map2.put((Object)"ua", (Object)string3);
                    }
                }
                if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.er)).booleanValue()) {
                    try {
                        map2.put((Object)"fs", (Object)Environment.getDataDirectory().getFreeSpace());
                        map2.put((Object)"tds", (Object)Environment.getDataDirectory().getTotalSpace());
                    }
                    catch (Throwable throwable) {
                        map2.put((Object)"fs", (Object)-1);
                        map2.put((Object)"tds", (Object)-1);
                        if (!y.a()) break block36;
                        this.b.b("DataCollector", "Unable to collect total & free space.", throwable);
                    }
                }
            }
            if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.es)).booleanValue()) {
                ActivityManager activityManager = (ActivityManager)this.c.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager != null) {
                    try {
                        activityManager.getMemoryInfo(memoryInfo);
                        map2.put((Object)"fm", (Object)memoryInfo.availMem);
                        map2.put((Object)"tm", (Object)memoryInfo.totalMem);
                        map2.put((Object)"lmt", (Object)memoryInfo.threshold);
                        map2.put((Object)"lm", (Object)memoryInfo.lowMemory);
                    }
                    catch (Throwable throwable) {
                        map2.put((Object)"fm", (Object)-1);
                        map2.put((Object)"tm", (Object)-1);
                        map2.put((Object)"lmt", (Object)-1);
                        if (!y.a()) break block37;
                        this.b.b("DataCollector", "Unable to collect memory info.", throwable);
                    }
                }
            }
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.et)).booleanValue() && h.a("android.permission.READ_PHONE_STATE", this.c) && h.f()) {
            map2.put((Object)"rat", (Object)((TelephonyManager)this.c.getSystemService("phone")).getDataNetworkType());
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eq)).booleanValue() && !TextUtils.isEmpty((CharSequence)(string = this.y()))) {
            map2.put((Object)"so", (Object)string);
        }
        map2.put((Object)"orientation_lock", (Object)this.r());
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eu)).booleanValue()) {
            map2.put((Object)"vs", (Object)w.d());
        }
        if (h.d() && (powerManager = (PowerManager)this.c.getSystemService("power")) != null) {
            map2.put((Object)"lpm", (Object)((int)powerManager.isPowerSaveMode()));
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eE)).booleanValue() && this.a.Y() != null) {
            map2.put((Object)"da", (Object)Float.valueOf((float)this.a.Y().c()));
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eF)).booleanValue() && this.a.Y() != null) {
            map2.put((Object)"dm", (Object)Float.valueOf((float)this.a.Y().b()));
        }
        map2.put((Object)"mute_switch", (Object)this.a.Z().a());
        map2.put((Object)"network", (Object)com.applovin.impl.sdk.utils.i.f((o)this.a));
        String string4 = this.z();
        if (StringUtils.isValidString(string4)) {
            map2.put((Object)"kb", (Object)string4);
        }
        if ((arrayService = this.a.af()).isAppHubInstalled()) {
            if (arrayService.getIsDirectDownloadEnabled() != null) {
                map2.put((Object)"ah_dd_enabled", (Object)arrayService.getIsDirectDownloadEnabled());
            }
            map2.put((Object)"ah_sdk_version_code", (Object)arrayService.getAppHubVersionCode());
            map2.put((Object)"ah_random_user_token", (Object)StringUtils.emptyIfNull(arrayService.getRandomUserToken()));
            map2.put((Object)"ah_sdk_package_name", (Object)StringUtils.emptyIfNull(arrayService.getAppHubPackageName()));
        }
        return map2;
    }

    public static void a(a a2) {
        j.set((Object)a2);
    }

    public static void a(d.a a2) {
        h.set((Object)a2);
    }

    private void a(Map<String, Object> map) {
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.ev)).booleanValue() && !map.containsKey((Object)"af")) {
            map.put((Object)"af", (Object)this.w());
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.ew)).booleanValue() && !map.containsKey((Object)"font")) {
            map.put((Object)"font", (Object)Float.valueOf((float)this.x()));
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eD)).booleanValue() && w.d((o)this.a)) {
            af.b((o)this.a);
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eC)).booleanValue() && !map.containsKey((Object)"sua")) {
            map.put((Object)"sua", (Object)System.getProperty((String)"http.agent"));
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.ey)).booleanValue() && !map.containsKey((Object)"network_restricted")) {
            map.put((Object)"network_restricted", (Object)this.u());
        }
    }

    private boolean a(String string) {
        return this.b(string) == 1;
    }

    private int b(String string) {
        try {
            int n2 = Settings.Secure.getInt((ContentResolver)this.c.getContentResolver(), (String)string);
            return n2;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    private String c(String string) {
        int n2 = string.length();
        int[] arrn = new int[]{11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] arrc = new char[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrc[i2] = string.charAt(i2);
            for (int i3 = 9; i3 >= 0; --i3) {
                arrc[i2] = (char)(arrc[i2] ^ arrn[i3]);
            }
        }
        return new String(arrc);
    }

    private Map<String, String> p() {
        return w.a(this.a(null, true, false));
    }

    private Map<String, Object> q() {
        HashMap hashMap = new HashMap(34);
        hashMap.put((Object)"api_level", (Object)Build.VERSION.SDK_INT);
        hashMap.put((Object)"brand", (Object)Build.MANUFACTURER);
        hashMap.put((Object)"brand_name", (Object)Build.BRAND);
        hashMap.put((Object)"hardware", (Object)Build.HARDWARE);
        hashMap.put((Object)"sim", (Object)AppLovinSdkUtils.isEmulator());
        hashMap.put((Object)"aida", (Object)com.applovin.impl.sdk.utils.d.a());
        hashMap.put((Object)"locale", (Object)Locale.getDefault().toString());
        hashMap.put((Object)"model", (Object)Build.MODEL);
        hashMap.put((Object)"os", (Object)Build.VERSION.RELEASE);
        hashMap.put((Object)"platform", (Object)this.f());
        hashMap.put((Object)"revision", (Object)Build.DEVICE);
        hashMap.put((Object)"tz_offset", (Object)this.D());
        hashMap.put((Object)"gy", (Object)this.E());
        hashMap.put((Object)"country_code", (Object)this.F());
        hashMap.put((Object)"mcc", (Object)this.G());
        hashMap.put((Object)"mnc", (Object)this.H());
        hashMap.put((Object)"carrier", (Object)this.I());
        hashMap.put((Object)"is_tablet", (Object)AppLovinSdkUtils.isTablet((Context)this.c));
        hashMap.put((Object)"tv", (Object)AppLovinSdkUtils.isTv((Context)this.c));
        hashMap.put((Object)"pc", (Object)Runtime.getRuntime().availableProcessors());
        DisplayMetrics displayMetrics = this.c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            hashMap.put((Object)"adns", (Object)Float.valueOf((float)displayMetrics.density));
            hashMap.put((Object)"adnsd", (Object)displayMetrics.densityDpi);
            hashMap.put((Object)"xdpi", (Object)Float.valueOf((float)displayMetrics.xdpi));
            hashMap.put((Object)"ydpi", (Object)Float.valueOf((float)displayMetrics.ydpi));
            Point point = h.a(this.c);
            double d2 = Math.sqrt((double)(Math.pow((double)point.x, (double)2.0) + Math.pow((double)point.y, (double)2.0)));
            double d3 = displayMetrics.xdpi;
            Double.isNaN((double)d3);
            hashMap.put((Object)"screen_size_in", (Object)(d2 / d3));
            h.a a2 = h.a(this.c, this.a);
            if (a2 != null) {
                hashMap.put((Object)"tl_cr", (Object)a2.a());
                hashMap.put((Object)"tr_cr", (Object)a2.b());
                hashMap.put((Object)"bl_cr", (Object)a2.c());
                hashMap.put((Object)"br_cr", (Object)a2.d());
            }
        }
        hashMap.put((Object)"bt_ms", (Object)(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        this.a((Map<String, Object>)hashMap);
        return hashMap;
    }

    private String r() {
        int n2 = AppLovinSdkUtils.getOrientation((Context)this.c);
        if (n2 == 1) {
            return "portrait";
        }
        if (n2 == 2) {
            return "landscape";
        }
        return "none";
    }

    /*
     * Exception decompiling
     */
    private Map<String, Object> s() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40 : ALOAD_1 : trying to set 1 previously set to 0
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

    private Map<String, Object> t() {
        String string;
        String string2;
        HashMap hashMap = new HashMap();
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)this.c);
        String string3 = (String)this.a.b(d.x, null, sharedPreferences);
        if (StringUtils.isValidString(string3)) {
            hashMap.put((Object)"IABTCF_TCString", (Object)string3);
        }
        if (sharedPreferences.contains(string2 = d.y.a())) {
            String string4 = e.a(string2, "", String.class, sharedPreferences, false);
            Integer n2 = e.a(string2, Integer.MAX_VALUE, Integer.class, sharedPreferences, false);
            Long l2 = e.a(string2, Long.MAX_VALUE, Long.class, sharedPreferences, false);
            Boolean bl = e.a(string2, false, Boolean.class, sharedPreferences, false);
            if (StringUtils.isValidString(string4)) {
                hashMap.put((Object)"IABTCF_gdprApplies", (Object)string4);
            } else if (n2 != null && n2 != Integer.MAX_VALUE) {
                hashMap.put((Object)"IABTCF_gdprApplies", (Object)n2);
            } else if (l2 != null && l2 != Long.MAX_VALUE) {
                hashMap.put((Object)"IABTCF_gdprApplies", (Object)l2);
            } else {
                hashMap.put((Object)"IABTCF_gdprApplies", (Object)bl);
            }
        }
        if (StringUtils.isValidString(string = (String)this.a.b(d.z, null, sharedPreferences))) {
            hashMap.put((Object)"IABTCF_AddtlConsent", (Object)string);
        }
        return hashMap;
    }

    private boolean u() {
        block5 : {
            if (!h.f()) {
                return false;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager)this.c.getSystemService("connectivity");
            if (connectivityManager != null) {
                try {
                    int n2 = connectivityManager.getRestrictBackgroundStatus();
                    boolean bl = false;
                    if (n2 == 3) {
                        bl = true;
                    }
                    return bl;
                }
                catch (Throwable throwable) {
                    this.a.F();
                    if (!y.a()) break block5;
                    this.a.F().b("DataCollector", "Unable to collect constrained network info.", throwable);
                }
            }
        }
        return false;
    }

    private b v() {
        b b2 = new b();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent intent = this.c.registerReceiver(null, intentFilter);
        int n2 = intent != null ? intent.getIntExtra("level", -1) : -1;
        int n3 = intent != null ? intent.getIntExtra("scale", -1) : -1;
        b2.b = n2 > 0 && n3 > 0 ? (int)(100.0f * ((float)n2 / (float)n3)) : -1;
        int n4 = intent != null ? intent.getIntExtra("status", -1) : -1;
        b2.a = n4;
        if (h.b()) {
            int n5 = Settings.Global.getInt((ContentResolver)this.c.getContentResolver(), (String)"stay_on_while_plugged_in", (int)-1);
            boolean bl = false;
            if (n5 > 0) {
                bl = true;
            }
            b2.c = bl;
            return b2;
        }
        int n6 = 8 | (4 | (2 | 1 & intent.getIntExtra("plugged", -1)));
        boolean bl = false;
        if (n6 > 0) {
            bl = true;
        }
        b2.c = bl;
        return b2;
    }

    /*
     * Enabled aggressive block sorting
     */
    private long w() {
        long l2;
        int n2;
        long l3;
        block49 : {
            long l4;
            block48 : {
                int n3;
                block47 : {
                    block46 : {
                        long l5;
                        block45 : {
                            int n4;
                            block44 : {
                                block43 : {
                                    long l6;
                                    block40 : {
                                        int n5;
                                        block42 : {
                                            block41 : {
                                                block39 : {
                                                    List list = Arrays.asList((Object[])StringUtils.emptyIfNull(Settings.Secure.getString((ContentResolver)this.c.getContentResolver(), (String)"enabled_accessibility_services")).split(":"));
                                                    l3 = list.contains((Object)"AccessibilityMenuService") ? 256L : 0L;
                                                    if (list.contains((Object)"SelectToSpeakService")) {
                                                        l3 |= 512L;
                                                    }
                                                    if (list.contains((Object)"SoundAmplifierService")) {
                                                        l3 |= 2L;
                                                    }
                                                    if (list.contains((Object)"SpeechToTextAccessibilityService")) {
                                                        l3 |= 128L;
                                                    }
                                                    if (list.contains((Object)"SwitchAccessService")) {
                                                        l3 |= 4L;
                                                    }
                                                    if ((48 & this.c.getResources().getConfiguration().uiMode) == 32) {
                                                        l3 |= 1024L;
                                                    }
                                                    if (this.a("accessibility_enabled")) {
                                                        l3 |= 8L;
                                                    }
                                                    if (this.a("touch_exploration_enabled")) {
                                                        l3 |= 16L;
                                                    }
                                                    if (h.d()) {
                                                        if (this.a("accessibility_display_inversion_enabled")) {
                                                            l3 |= 32L;
                                                        }
                                                        if (this.a("skip_first_use_hints")) {
                                                            l3 |= 64L;
                                                        }
                                                    }
                                                    if (this.a("lock_screen_allow_remote_input")) {
                                                        l3 |= 2048L;
                                                    }
                                                    if (this.a("enabled_accessibility_audio_description_by_default")) {
                                                        l3 |= 4096L;
                                                    }
                                                    if (this.a("accessibility_shortcut_on_lock_screen")) {
                                                        l3 |= 8192L;
                                                    }
                                                    if (this.a("wear_talkback_enabled")) {
                                                        l3 |= 16384L;
                                                    }
                                                    if (this.a("hush_gesture_used")) {
                                                        l3 |= 32768L;
                                                    }
                                                    if (this.a("high_text_contrast_enabled")) {
                                                        l3 |= 65536L;
                                                    }
                                                    if (this.a("accessibility_display_magnification_enabled")) {
                                                        l3 |= 131072L;
                                                    }
                                                    if (this.a("accessibility_display_magnification_navbar_enabled")) {
                                                        l3 |= 262144L;
                                                    }
                                                    if (this.a("accessibility_captioning_enabled")) {
                                                        l3 |= 524288L;
                                                    }
                                                    if (this.a("accessibility_display_daltonizer_enabled")) {
                                                        l3 |= 0x100000L;
                                                    }
                                                    if (this.a("accessibility_autoclick_enabled")) {
                                                        l3 |= 0x200000L;
                                                    }
                                                    if (this.a("accessibility_large_pointer_icon")) {
                                                        l3 |= 0x400000L;
                                                    }
                                                    if (this.a("reduce_bright_colors_activated")) {
                                                        l3 |= 0x800000L;
                                                    }
                                                    if (this.a("reduce_bright_colors_persist_across_reboots")) {
                                                        l3 |= 0x1000000L;
                                                    }
                                                    if (this.a("tty_mode_enabled")) {
                                                        l3 |= 0x2000000L;
                                                    }
                                                    if (this.a("rtt_calling_mode")) {
                                                        l3 |= 0x4000000L;
                                                    }
                                                    if (this.a("accessibility_floating_menu_fade_enabled")) {
                                                        l3 |= 0x8000000L;
                                                    }
                                                    if (this.a("accessibility_show_window_magnification_prompt")) {
                                                        l3 |= 0x10000000L;
                                                    }
                                                    if (this.a("accessibility_floating_menu_migration_tooltip_prompt")) {
                                                        l3 |= 0x20000000L;
                                                    }
                                                    if ((n5 = this.b("accessibility_magnification_mode")) != 0) break block39;
                                                    l6 = 0x40000000L;
                                                    break block40;
                                                }
                                                if (n5 != 1) break block41;
                                                l6 = 0x80000000L;
                                                break block40;
                                            }
                                            if (n5 != 2) break block42;
                                            l6 = 0x100000000L;
                                            break block40;
                                        }
                                        if (n5 != 3) break block43;
                                        l6 = 0x200000000L;
                                    }
                                    l3 |= l6;
                                }
                                if ((n4 = this.b("accessibility_button_mode")) != 0) break block44;
                                l5 = 0x400000000L;
                                break block45;
                            }
                            if (n4 != 1) break block46;
                            l5 = 0x800000000L;
                        }
                        l3 |= l5;
                    }
                    if ((n3 = this.b("accessibility_floating_menu_size")) != 0) break block47;
                    l4 = 0x1000000000L;
                    break block48;
                }
                if (n3 != 1) break block49;
                l4 = 0x2000000000L;
            }
            l3 |= l4;
        }
        if ((n2 = this.b("accessibility_floating_menu_icon_type")) == 0) {
            l2 = 0x4000000000L;
            return l3 | l2;
        }
        if (n2 != 1) return l3;
        l2 = 0x8000000000L;
        return l3 | l2;
    }

    private float x() {
        try {
            float f2 = Settings.System.getFloat((ContentResolver)this.c.getContentResolver(), (String)"font_scale");
            return f2;
        }
        catch (Settings.SettingNotFoundException settingNotFoundException) {
            if (y.a()) {
                this.b.b("DataCollector", "Error collecting font scale", settingNotFoundException);
            }
            return -1.0f;
        }
    }

    private String y() {
        AudioManager audioManager = (AudioManager)this.c.getSystemService("audio");
        if (audioManager != null) {
            String string;
            StringBuilder stringBuilder = new StringBuilder();
            if (h.e()) {
                AudioDeviceInfo[] arraudioDeviceInfo = audioManager.getDevices(2);
                int n2 = arraudioDeviceInfo.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    stringBuilder.append(arraudioDeviceInfo[i2].getType());
                    stringBuilder.append(",");
                }
            } else {
                if (audioManager.isWiredHeadsetOn()) {
                    stringBuilder.append(3);
                    stringBuilder.append(",");
                }
                if (audioManager.isBluetoothScoOn()) {
                    stringBuilder.append(7);
                    stringBuilder.append(",");
                }
                if (audioManager.isBluetoothA2dpOn()) {
                    stringBuilder.append(8);
                }
            }
            if (stringBuilder.length() > 0 && stringBuilder.charAt(-1 + stringBuilder.length()) == ',') {
                stringBuilder.deleteCharAt(-1 + stringBuilder.length());
            }
            if (TextUtils.isEmpty((CharSequence)(string = stringBuilder.toString())) && y.a()) {
                this.b.b("DataCollector", "No sound outputs detected");
            }
            return string;
        }
        return null;
    }

    private String z() {
        if (!h.f()) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        LocaleList localeList = this.c.getResources().getConfiguration().getLocales();
        int n2 = 0;
        do {
            if (n2 >= localeList.size()) break;
            stringBuilder.append((Object)localeList.get(n2));
            stringBuilder.append(",");
            ++n2;
        } while (true);
        try {
            if (stringBuilder.length() > 0 && stringBuilder.charAt(-1 + stringBuilder.length()) == ',') {
                stringBuilder.deleteCharAt(-1 + stringBuilder.length());
            }
            String string = stringBuilder.toString();
            return string;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    String a() {
        String string = Base64.encodeToString((byte[])new JSONObject(this.p()).toString().getBytes(Charset.defaultCharset()), (int)2);
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.fz)).booleanValue()) {
            return com.applovin.impl.sdk.utils.r.a((String)string, (long)w.a((o)this.a), (r.a)r.a.a((int)((Integer)this.a.a(com.applovin.impl.sdk.c.b.fA))), (String)this.a.ax(), (o)this.a);
        }
        return string;
    }

    public Map<String, Object> a(Map<String, String> map, boolean bl, boolean bl2) {
        HashMap hashMap = new HashMap(64);
        Map<String, Object> map2 = this.a(bl);
        Map<String, Object> map3 = this.h();
        Map<String, Object> map4 = this.j();
        Map<String, Object> map5 = this.k();
        Map map6 = this.a.t().getAllData();
        if (bl2) {
            hashMap.put((Object)"device_info", map2);
            hashMap.put((Object)"app_info", map3);
            if (map4 != null) {
                hashMap.put((Object)"connection_info", map4);
            }
            if (map != null) {
                hashMap.put((Object)"ad_info", map);
            }
            if (map5 != null) {
                hashMap.put((Object)"location_info", map5);
            }
            if (!map6.isEmpty()) {
                hashMap.put((Object)"targeting_data", (Object)map6);
            }
        } else {
            hashMap.putAll(map2);
            hashMap.putAll(map3);
            if (map4 != null) {
                hashMap.putAll(map4);
            }
            if (map != null) {
                hashMap.putAll(map);
            }
            if (map5 != null) {
                hashMap.putAll(map5);
            }
            if (!map6.isEmpty()) {
                hashMap.putAll(map6);
            }
        }
        hashMap.put((Object)"accept", (Object)"custom_size,launch_app,video");
        hashMap.put((Object)"format", (Object)"json");
        CollectionUtils.putStringIfValid((String)"mediation_provider", (String)this.a.u(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"mediation_provider_v2", (String)this.a.aC(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"plugin_version", (String)((String)this.a.a(com.applovin.impl.sdk.c.b.eo)), (Map)hashMap);
        CollectionUtils.putLongIfValid((String)"tssf_ms", (Long)this.a.p(), (Map)hashMap);
        if (!((Boolean)this.a.a(com.applovin.impl.sdk.c.b.fx)).booleanValue()) {
            hashMap.put((Object)"sdk_key", (Object)this.a.ax());
        }
        hashMap.putAll(this.i());
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eX)).booleanValue()) {
            g g2 = this.a.J();
            hashMap.put((Object)"li", (Object)g2.b(f.b));
            hashMap.put((Object)"si", (Object)g2.b(f.e));
            hashMap.put((Object)"mad", (Object)g2.b(f.c));
            hashMap.put((Object)"msad", (Object)g2.b(f.f));
            hashMap.put((Object)"pf", (Object)g2.b(f.j));
            hashMap.put((Object)"mpf", (Object)g2.b(f.q));
            hashMap.put((Object)"gpf", (Object)g2.b(f.k));
            hashMap.put((Object)"asoac", (Object)g2.b(f.o));
        }
        hashMap.put((Object)"rid", (Object)UUID.randomUUID().toString());
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Map<String, Object> a(boolean bl) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            Map map = CollectionUtils.map(this.d);
            return this.a((Map<String, Object>)map, bl);
        }
    }

    public Map<String, Object> b() {
        return CollectionUtils.map(this.d);
    }

    public Map<String, Object> c() {
        return CollectionUtils.map(this.f);
    }

    public Map<String, Object> d() {
        return this.a(false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            this.a(this.d);
            return;
        }
    }

    public String f() {
        if (AppLovinSdkUtils.isFireOS((Context)this.c)) {
            return "fireos";
        }
        return "android";
    }

    public boolean g() {
        return this.g;
    }

    public Map<String, Object> h() {
        String string;
        Map map = CollectionUtils.map(this.f);
        map.put((Object)"first_install", (Object)this.a.aB());
        map.put((Object)"first_install_v2", (Object)(true ^ this.a.C()));
        map.put((Object)"test_ads", (Object)this.g);
        map.put((Object)"muted", (Object)this.a.ay().isMuted());
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.ee)).booleanValue()) {
            CollectionUtils.putStringIfValid((String)"cuid", (String)this.a.q(), (Map)map);
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eh)).booleanValue()) {
            map.put((Object)"compass_random_token", (Object)this.a.r());
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.ej)).booleanValue()) {
            map.put((Object)"applovin_random_token", (Object)this.a.s());
        }
        if (StringUtils.isValidString(string = this.a.az().getName())) {
            map.put((Object)"user_segment_name", (Object)string);
        }
        map.putAll(this.t());
        return map;
    }

    public Map<String, Object> i() {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"sc", this.a.a(com.applovin.impl.sdk.c.b.aj));
        hashMap.put((Object)"sc2", this.a.a(com.applovin.impl.sdk.c.b.ak));
        hashMap.put((Object)"sc3", this.a.a(com.applovin.impl.sdk.c.b.al));
        hashMap.put((Object)"server_installed_at", this.a.a(com.applovin.impl.sdk.c.b.am));
        CollectionUtils.putStringIfValid((String)"persisted_data", (String)((String)this.a.a(d.N)), (Map)hashMap);
        return hashMap;
    }

    public Map<String, Object> j() {
        b.c c2 = this.a.I().a();
        if (c2 == null) {
            return null;
        }
        HashMap hashMap = new HashMap(4);
        hashMap.put((Object)"lrm_ts_ms", (Object)String.valueOf((long)c2.a()));
        hashMap.put((Object)"lrm_url", (Object)c2.b());
        hashMap.put((Object)"lrm_ct_ms", (Object)String.valueOf((long)c2.d()));
        hashMap.put((Object)"lrm_rs", (Object)String.valueOf((long)c2.c()));
        return hashMap;
    }

    public Map<String, Object> k() {
        if (!this.a.ay().isLocationCollectionEnabled()) {
            return null;
        }
        if (!((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eU)).booleanValue()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        x x2 = this.a.ae();
        boolean bl = x2.b();
        hashMap.put((Object)"loc_services_enabled", (Object)bl);
        if (!bl) {
            return hashMap;
        }
        hashMap.put((Object)"loc_auth", (Object)x2.a());
        if (x2.c()) {
            hashMap.put((Object)"loc_lat", (Object)w.a((double)x2.d(), (int)((Integer)this.a.a(com.applovin.impl.sdk.c.b.eW))));
            hashMap.put((Object)"loc_long", (Object)w.a((double)x2.e(), (int)((Integer)this.a.a(com.applovin.impl.sdk.c.b.eW))));
        }
        return hashMap;
    }

    public d.a l() {
        d.a a2 = com.applovin.impl.sdk.utils.d.a(this.c);
        if (a2 == null) {
            return new d.a();
        }
        if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.ec)).booleanValue()) {
            if (a2.a() && !((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eb)).booleanValue()) {
                a2.a("");
            }
            h.set((Object)a2);
        } else {
            a2 = new d.a();
        }
        if (StringUtils.isValidString(a2.b())) {
            List list = this.a.ay().getTestDeviceAdvertisingIds();
            boolean bl = false;
            if (list != null) {
                boolean bl2 = list.contains((Object)a2.b());
                bl = false;
                if (bl2) {
                    bl = true;
                }
            }
            this.g = bl;
            return a2;
        }
        this.g = false;
        return a2;
    }

    public a m() {
        return (a)j.get();
    }

    public void n() {
        this.a.G().a((com.applovin.impl.sdk.e.d)new i(this.a, new i.a(){

            public void a(d.a a2) {
                h.set((Object)a2);
            }
        }), r.b.d);
        this.a.G().a((com.applovin.impl.sdk.e.d)new ac(this.a, true, "setDeviceVolume", new Runnable(){

            public void run() {
                p.this.i.set((Object)p.this.A());
            }
        }), r.b.i);
    }

    public static class a {
        public final String a;
        public final int b;

        public a(String string, int n2) {
            this.a = string;
            this.b = n2;
        }
    }

    public static class b {
        public int a = -1;
        public int b = -1;
        public Boolean c = null;
    }

}

