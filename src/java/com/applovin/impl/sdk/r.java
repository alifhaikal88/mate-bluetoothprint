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
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Point
 *  android.hardware.Sensor
 *  android.hardware.SensorManager
 *  android.media.AudioDeviceInfo
 *  android.media.AudioManager
 *  android.net.ConnectivityManager
 *  android.os.BatteryManager
 *  android.os.Build
 *  android.os.Environment
 *  android.os.LocaleList
 *  android.os.PowerManager
 *  android.preference.PreferenceManager
 *  android.provider.Settings
 *  android.provider.Settings$Global
 *  android.provider.Settings$Secure
 *  android.provider.Settings$SettingNotFoundException
 *  android.provider.Settings$System
 *  android.telephony.TelephonyManager
 *  android.text.TextUtils
 *  android.util.DisplayMetrics
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.i
 *  com.applovin.impl.sdk.e.i$a
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.i
 *  com.applovin.impl.sdk.utils.s
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdkSettings
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Date
 *  java.util.List
 *  java.util.Locale
 *  java.util.TimeZone
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.i;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.d;
import com.applovin.impl.sdk.utils.s;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.File;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

public class r {
    private static final AtomicReference<d.a> E = new AtomicReference();
    private static final AtomicReference<b> F = new AtomicReference();
    private static final AtomicReference<Integer> G = new AtomicReference();
    private final int A;
    private final int B;
    private final o C;
    private final Context D;
    private final i a;
    private final j b;
    private final c c;
    private final d d;
    private final f e;
    private final h f;
    private final String g;
    private final String h;
    private final double i;
    private final boolean j;
    private String k;
    private long l;
    private final a m;
    private final g n;
    private boolean o;
    private e p;
    private e q;
    private e r;
    private e s;
    private e t;
    private e u;
    private e v;
    private final int w;
    private final int x;
    private final int y;
    private final int z;

    protected r(o o2) {
        block5 : {
            Context context;
            this.C = o2;
            this.D = context = o.au();
            this.w = (Integer)o2.a(com.applovin.impl.sdk.c.b.eO);
            this.x = (Integer)o2.a(com.applovin.impl.sdk.c.b.eP);
            this.y = (Integer)o2.a(com.applovin.impl.sdk.c.b.eQ);
            this.z = (Integer)o2.a(com.applovin.impl.sdk.c.b.eR);
            this.A = (Integer)o2.a(com.applovin.impl.sdk.c.b.eS);
            this.B = (Integer)o2.a(com.applovin.impl.sdk.c.b.eT);
            this.a = new i();
            this.b = new j();
            this.c = new c();
            this.d = new d();
            this.e = new f();
            this.f = new h();
            String string = AppLovinSdkUtils.isFireOS((Context)context) ? "fireos" : "android";
            this.g = string;
            int n2 = AppLovinSdkUtils.getOrientation((Context)context);
            this.h = n2 == 1 ? "portrait" : (n2 == 2 ? "landscape" : "none");
            double d2 = TimeZone.getDefault().getOffset(new Date().getTime());
            Double.isNaN((double)d2);
            double d3 = Math.round((double)(d2 * 10.0 / 3600000.0));
            Double.isNaN((double)d3);
            this.i = d3 / 10.0;
            SensorManager sensorManager = (SensorManager)context.getSystemService("sensor");
            boolean bl = sensorManager != null && sensorManager.getDefaultSensor(4) != null;
            this.j = bl;
            if (com.applovin.impl.sdk.utils.h.f()) {
                LocaleList localeList = context.getResources().getConfiguration().getLocales();
                StringBuilder stringBuilder = new StringBuilder();
                for (int i2 = 0; i2 < localeList.size(); ++i2) {
                    stringBuilder.append((Object)localeList.get(i2));
                    stringBuilder.append(",");
                }
                if (stringBuilder.length() > 0 && stringBuilder.charAt(stringBuilder.length() - 1) == ',') {
                    stringBuilder.deleteCharAt(stringBuilder.length() - 1);
                }
                this.k = stringBuilder.toString();
            }
            try {
                this.l = Environment.getDataDirectory().getTotalSpace();
            }
            catch (Throwable throwable) {
                o2.F();
                if (!y.a()) break block5;
                o2.F().b("DataProvider", "Unable to collect total disk space.", throwable);
            }
        }
        this.n = new g();
        this.m = new a();
    }

    private boolean G() {
        String string = Build.TAGS;
        return string != null && string.contains((CharSequence)this.a("lz}$blpz"));
    }

    private boolean H() {
        String[] arrstring = new String[]{"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        for (int i2 = 0; i2 < 9; ++i2) {
            if (!new File(this.a(arrstring[i2])).exists()) continue;
            return true;
        }
        return false;
    }

    private String a(String string) {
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

    public static void a(b b2) {
        F.set((Object)b2);
    }

    public static void a(d.a a2) {
        E.set((Object)a2);
    }

    private boolean b(String string) {
        return this.c(string) == 1;
    }

    private int c(String string) {
        try {
            int n2 = Settings.Secure.getInt((ContentResolver)this.D.getContentResolver(), (String)string);
            return n2;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

    public long A() {
        return this.l;
    }

    public a B() {
        return this.m;
    }

    public g C() {
        return this.n;
    }

    public boolean D() {
        return this.o;
    }

    public b a() {
        return (b)F.get();
    }

    protected d.a b() {
        return (d.a)E.get();
    }

    protected Integer c() {
        return (Integer)G.get();
    }

    public d.a d() {
        d.a a2 = com.applovin.impl.sdk.utils.d.a(this.D);
        if (a2 == null) {
            return new d.a();
        }
        if (((Boolean)this.C.a(com.applovin.impl.sdk.c.b.ec)).booleanValue()) {
            if (a2.a() && !((Boolean)this.C.a(com.applovin.impl.sdk.c.b.eb)).booleanValue()) {
                a2.a("");
            }
            E.set((Object)a2);
        } else {
            a2 = new d.a();
        }
        if (StringUtils.isValidString(a2.b())) {
            List list = this.C.ay().getTestDeviceAdvertisingIds();
            boolean bl = false;
            if (list != null) {
                boolean bl2 = list.contains((Object)a2.b());
                bl = false;
                if (bl2) {
                    bl = true;
                }
            }
            this.o = bl;
            return a2;
        }
        this.o = false;
        return a2;
    }

    protected void e() {
        this.C.G().a((com.applovin.impl.sdk.e.d)new com.applovin.impl.sdk.e.i(this.C, new i.a(){

            public void a(d.a a2) {
                E.set((Object)a2);
            }
        }), r.b.d);
        this.C.G().a((com.applovin.impl.sdk.e.d)new ac(this.C, true, "setDeviceVolume", new Runnable(){

            public void run() {
                G.set((Object)r.this.c.b());
            }
        }), r.b.i);
    }

    protected String f() {
        e e2;
        e e3 = this.u;
        if (e3 != null && !e3.a()) {
            return (String)this.u.b;
        }
        this.u = e2 = new e(com.applovin.impl.sdk.utils.i.f((o)this.C), this.B);
        return (String)e2.b;
    }

    protected Long g() {
        e e2 = this.q;
        if (e2 != null && !e2.a()) {
            return (long)((Long)this.q.b);
        }
        try {
            e e3;
            long l2 = Environment.getDataDirectory().getFreeSpace();
            this.q = e3 = new e(l2, this.z);
            Long l3 = (long)((Long)e3.b);
            return l3;
        }
        catch (Throwable throwable) {
            this.C.F();
            if (y.a()) {
                this.C.F().b("DataProvider", "Unable to collect free space.", throwable);
            }
            return null;
        }
    }

    protected Float h() {
        e e2;
        e e3 = this.s;
        if (e3 != null && !e3.a()) {
            return Float.valueOf((float)((Float)this.s.b).floatValue());
        }
        if (this.C.Y() == null) {
            return null;
        }
        this.s = e2 = new e((Object)Float.valueOf((float)this.C.Y().c()), this.w);
        return Float.valueOf((float)((Float)e2.b).floatValue());
    }

    protected Float i() {
        e e2;
        e e3 = this.t;
        if (e3 != null && !e3.a()) {
            return Float.valueOf((float)((Float)this.t.b).floatValue());
        }
        if (this.C.Y() == null) {
            return null;
        }
        this.t = e2 = new e((Object)Float.valueOf((float)this.C.Y().b()), this.w);
        return Float.valueOf((float)((Float)e2.b).floatValue());
    }

    protected Integer j() {
        e e2 = this.v;
        if (e2 != null && !e2.a()) {
            return (int)((Integer)this.v.b);
        }
        try {
            e e3;
            float f2 = (float)Settings.System.getInt((ContentResolver)this.D.getContentResolver(), (String)"screen_brightness") / 255.0f;
            this.v = e3 = new e((int)(f2 * 100.0f), this.x);
            Integer n2 = (int)((Integer)e3.b);
            return n2;
        }
        catch (Settings.SettingNotFoundException settingNotFoundException) {
            this.C.F();
            if (y.a()) {
                this.C.F().b("DataProvider", "Unable to collect screen brightness", settingNotFoundException);
            }
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    protected long k() {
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
                                                    List list = Arrays.asList((Object[])StringUtils.emptyIfNull(Settings.Secure.getString((ContentResolver)this.D.getContentResolver(), (String)"enabled_accessibility_services")).split(":"));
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
                                                    if ((48 & this.D.getResources().getConfiguration().uiMode) == 32) {
                                                        l3 |= 1024L;
                                                    }
                                                    if (this.b("accessibility_enabled")) {
                                                        l3 |= 8L;
                                                    }
                                                    if (this.b("touch_exploration_enabled")) {
                                                        l3 |= 16L;
                                                    }
                                                    if (com.applovin.impl.sdk.utils.h.d()) {
                                                        if (this.b("accessibility_display_inversion_enabled")) {
                                                            l3 |= 32L;
                                                        }
                                                        if (this.b("skip_first_use_hints")) {
                                                            l3 |= 64L;
                                                        }
                                                    }
                                                    if (this.b("lock_screen_allow_remote_input")) {
                                                        l3 |= 2048L;
                                                    }
                                                    if (this.b("enabled_accessibility_audio_description_by_default")) {
                                                        l3 |= 4096L;
                                                    }
                                                    if (this.b("accessibility_shortcut_on_lock_screen")) {
                                                        l3 |= 8192L;
                                                    }
                                                    if (this.b("wear_talkback_enabled")) {
                                                        l3 |= 16384L;
                                                    }
                                                    if (this.b("hush_gesture_used")) {
                                                        l3 |= 32768L;
                                                    }
                                                    if (this.b("high_text_contrast_enabled")) {
                                                        l3 |= 65536L;
                                                    }
                                                    if (this.b("accessibility_display_magnification_enabled")) {
                                                        l3 |= 131072L;
                                                    }
                                                    if (this.b("accessibility_display_magnification_navbar_enabled")) {
                                                        l3 |= 262144L;
                                                    }
                                                    if (this.b("accessibility_captioning_enabled")) {
                                                        l3 |= 524288L;
                                                    }
                                                    if (this.b("accessibility_display_daltonizer_enabled")) {
                                                        l3 |= 0x100000L;
                                                    }
                                                    if (this.b("accessibility_autoclick_enabled")) {
                                                        l3 |= 0x200000L;
                                                    }
                                                    if (this.b("accessibility_large_pointer_icon")) {
                                                        l3 |= 0x400000L;
                                                    }
                                                    if (this.b("reduce_bright_colors_activated")) {
                                                        l3 |= 0x800000L;
                                                    }
                                                    if (this.b("reduce_bright_colors_persist_across_reboots")) {
                                                        l3 |= 0x1000000L;
                                                    }
                                                    if (this.b("tty_mode_enabled")) {
                                                        l3 |= 0x2000000L;
                                                    }
                                                    if (this.b("rtt_calling_mode")) {
                                                        l3 |= 0x4000000L;
                                                    }
                                                    if (this.b("accessibility_floating_menu_fade_enabled")) {
                                                        l3 |= 0x8000000L;
                                                    }
                                                    if (this.b("accessibility_show_window_magnification_prompt")) {
                                                        l3 |= 0x10000000L;
                                                    }
                                                    if (this.b("accessibility_floating_menu_migration_tooltip_prompt")) {
                                                        l3 |= 0x20000000L;
                                                    }
                                                    if ((n5 = this.c("accessibility_magnification_mode")) != 0) break block39;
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
                                if ((n4 = this.c("accessibility_button_mode")) != 0) break block44;
                                l5 = 0x400000000L;
                                break block45;
                            }
                            if (n4 != 1) break block46;
                            l5 = 0x800000000L;
                        }
                        l3 |= l5;
                    }
                    if ((n3 = this.c("accessibility_floating_menu_size")) != 0) break block47;
                    l4 = 0x1000000000L;
                    break block48;
                }
                if (n3 != 1) break block49;
                l4 = 0x2000000000L;
            }
            l3 |= l4;
        }
        if ((n2 = this.c("accessibility_floating_menu_icon_type")) == 0) {
            l2 = 0x4000000000L;
            return l3 | l2;
        }
        if (n2 != 1) return l3;
        l2 = 0x8000000000L;
        return l3 | l2;
    }

    protected float l() {
        try {
            float f2 = Settings.System.getFloat((ContentResolver)this.D.getContentResolver(), (String)"font_scale");
            return f2;
        }
        catch (Settings.SettingNotFoundException settingNotFoundException) {
            this.C.F();
            if (y.a()) {
                this.C.F().b("DataProvider", "Error collecting font scale", settingNotFoundException);
            }
            return -1.0f;
        }
    }

    protected boolean m() {
        e e2;
        e e3 = this.r;
        if (e3 != null && !e3.a()) {
            return (Boolean)this.r.b;
        }
        this.r = e2 = new e(w.d(), this.z);
        return (Boolean)e2.b;
    }

    protected boolean n() {
        if (!com.applovin.impl.sdk.utils.h.f()) {
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager)this.D.getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        try {
            int n2 = connectivityManager.getRestrictBackgroundStatus();
            boolean bl = false;
            if (n2 == 3) {
                bl = true;
            }
            return bl;
        }
        catch (Throwable throwable) {
            this.C.F();
            if (y.a()) {
                this.C.F().b("DataProvider", "Unable to collect constrained network info.", throwable);
            }
            return false;
        }
    }

    /*
     * Exception decompiling
     */
    protected boolean o() {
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

    public i p() {
        return this.a;
    }

    public j q() {
        return this.b;
    }

    public c r() {
        return this.c;
    }

    public d s() {
        return this.d;
    }

    public f t() {
        return this.e;
    }

    public h u() {
        return this.f;
    }

    public String v() {
        return this.g;
    }

    public String w() {
        return this.h;
    }

    public double x() {
        return this.i;
    }

    public boolean y() {
        return this.j;
    }

    public String z() {
        return this.k;
    }

    public class a {
        private final String b;
        private final String c;
        private final String d;
        private final String e;
        private final String f;
        private final Long g;
        private final long h;
        private final int i;
        private final int j;

        private a() {
            String string;
            PackageManager packageManager = r.this.D.getPackageManager();
            ApplicationInfo applicationInfo = r.this.D.getApplicationInfo();
            File file = new File(applicationInfo.sourceDir);
            PackageInfo packageInfo = packageManager.getPackageInfo(r.this.D.getPackageName(), 0);
            this.b = packageManager.getApplicationLabel(applicationInfo).toString();
            this.c = packageInfo.versionName;
            this.i = packageInfo.versionCode;
            this.d = string = applicationInfo.packageName;
            this.e = StringUtils.toShortSHA1Hash(string);
            this.h = file.lastModified();
            this.g = packageInfo.firstInstallTime;
            this.j = applicationInfo.targetSdkVersion;
            this.f = packageManager.getInstallerPackageName(string);
            return;
        }

        protected Long a() {
            Long l2 = (Long)r.this.C.a(com.applovin.impl.sdk.c.d.g);
            if (l2 != null) {
                return l2;
            }
            r.this.C.a(com.applovin.impl.sdk.c.d.g, (Object)this.h);
            return null;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public String f() {
            return this.f;
        }

        public Long g() {
            return this.g;
        }

        public long h() {
            return this.h;
        }

        public int i() {
            return this.i;
        }

        public int j() {
            return this.j;
        }
    }

    public static class b {
        private final String a;
        private final int b;

        public b(String string, int n2) {
            this.a = string;
            this.b = n2;
        }

        public String a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }
    }

    protected class c {
        private e b;
        private e c;
        private e d;
        private e e;
        private e f;
        private final AudioManager g;

        private c() {
            this.g = (AudioManager)r.this.D.getSystemService("audio");
        }

        protected int a() {
            e e2;
            e e3 = this.d;
            if (e3 != null && !e3.a()) {
                return (Integer)this.d.b;
            }
            r r2 = r.this;
            this.d = e2 = r2.new e(r2.C.Z().a(), r.this.y);
            return (Integer)e2.b;
        }

        protected Integer b() {
            e e2 = this.b;
            if (e2 != null && !e2.a()) {
                return (int)((Integer)this.b.b);
            }
            if (this.g == null) {
                return null;
            }
            Float f2 = (Float)r.this.C.a(com.applovin.impl.sdk.c.b.eB);
            try {
                e e3;
                int n2 = (int)((float)this.g.getStreamVolume(3) * f2.floatValue());
                this.b = e3 = new e(n2, r.this.x);
                Integer n3 = (int)((Integer)e3.b);
                return n3;
            }
            catch (Throwable throwable) {
                r.this.C.F();
                if (y.a()) {
                    r.this.C.F().b("DataProvider", "Unable to collect device volume", throwable);
                }
                return null;
            }
        }

        protected String c() {
            e e2;
            String string;
            e e3 = this.c;
            if (e3 != null && !e3.a()) {
                return (String)this.c.b;
            }
            if (this.g == null) {
                return null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            if (com.applovin.impl.sdk.utils.h.e()) {
                AudioDeviceInfo[] arraudioDeviceInfo = this.g.getDevices(2);
                int n2 = arraudioDeviceInfo.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    stringBuilder.append(arraudioDeviceInfo[i2].getType());
                    stringBuilder.append(",");
                }
            } else {
                if (this.g.isWiredHeadsetOn()) {
                    stringBuilder.append(3);
                    stringBuilder.append(",");
                }
                if (this.g.isBluetoothScoOn()) {
                    stringBuilder.append(7);
                    stringBuilder.append(",");
                }
                if (this.g.isBluetoothA2dpOn()) {
                    stringBuilder.append(8);
                }
            }
            if (stringBuilder.length() > 0 && stringBuilder.charAt(-1 + stringBuilder.length()) == ',') {
                stringBuilder.deleteCharAt(-1 + stringBuilder.length());
            }
            if (TextUtils.isEmpty((CharSequence)(string = stringBuilder.toString()))) {
                r.this.C.F();
                if (y.a()) {
                    r.this.C.F().b("DataProvider", "No sound outputs detected");
                }
            }
            r r2 = r.this;
            this.c = e2 = r2.new e(string, r2.z);
            return (String)e2.b;
        }

        protected Boolean d() {
            e e2;
            e e3 = this.e;
            if (e3 != null && !e3.a()) {
                return (boolean)((Boolean)this.e.b);
            }
            AudioManager audioManager = this.g;
            if (audioManager == null) {
                return null;
            }
            this.e = e2 = new e(audioManager.isMusicActive(), r.this.z);
            return (boolean)((Boolean)e2.b);
        }

        protected Boolean e() {
            e e2;
            e e3 = this.f;
            if (e3 != null && !e3.a()) {
                return (boolean)((Boolean)this.f.b);
            }
            AudioManager audioManager = this.g;
            if (audioManager == null) {
                return null;
            }
            this.f = e2 = new e(audioManager.isSpeakerphoneOn(), r.this.z);
            return (boolean)((Boolean)e2.b);
        }
    }

    protected class d {
        private e b;
        private e c;
        private e d;
        private final Intent e;
        private BatteryManager f;

        private d() {
            IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            this.e = r.this.D.registerReceiver(null, intentFilter);
            if (com.applovin.impl.sdk.utils.h.d()) {
                this.f = (BatteryManager)r.this.D.getSystemService("batterymanager");
            }
        }

        protected Integer a() {
            block8 : {
                int n2;
                e e2;
                block7 : {
                    block6 : {
                        BatteryManager batteryManager;
                        e e3 = this.b;
                        if (e3 != null && !e3.a()) {
                            return (int)((Integer)this.b.b);
                        }
                        if (!com.applovin.impl.sdk.utils.h.d() || (batteryManager = this.f) == null) break block6;
                        n2 = batteryManager.getIntProperty(4);
                        break block7;
                    }
                    Intent intent = this.e;
                    if (intent == null) {
                        return null;
                    }
                    int n3 = intent.getIntExtra("level", -1);
                    int n4 = this.e.getIntExtra("scale", -1);
                    if (n3 < 0) break block8;
                    if (n4 < 0) {
                        return null;
                    }
                    n2 = (int)(100.0f * ((float)n3 / (float)n4));
                }
                this.b = e2 = new e(n2, r.this.y);
                return (int)((Integer)e2.b);
            }
            return null;
        }

        protected Integer b() {
            e e2;
            int n2;
            BatteryManager batteryManager;
            e e3 = this.c;
            if (e3 != null && !e3.a()) {
                return (int)((Integer)this.c.b);
            }
            if (com.applovin.impl.sdk.utils.h.g() && (batteryManager = this.f) != null) {
                n2 = batteryManager.getIntProperty(6);
            } else {
                Intent intent = this.e;
                if (intent == null) {
                    return null;
                }
                n2 = intent.getIntExtra("status", -1);
                if (n2 < 0) {
                    return null;
                }
            }
            this.c = e2 = new e(n2, r.this.y);
            return (int)((Integer)e2.b);
        }

        protected Boolean c() {
            e e2 = this.d;
            if (e2 != null && !e2.a()) {
                return (boolean)((Boolean)this.d.b);
            }
            if (com.applovin.impl.sdk.utils.h.b()) {
                e e3;
                int n2 = Settings.Global.getInt((ContentResolver)r.this.D.getContentResolver(), (String)"stay_on_while_plugged_in", (int)-1);
                boolean bl = false;
                if (n2 > 0) {
                    bl = true;
                }
                this.d = e3 = new e(bl, r.this.y);
            } else {
                e e4;
                Intent intent = this.e;
                if (intent == null) {
                    return null;
                }
                int n3 = 8 | (4 | (2 | 1 & intent.getIntExtra("plugged", -1)));
                r r2 = r.this;
                boolean bl = false;
                if (n3 > 0) {
                    bl = true;
                }
                this.d = e4 = r2.new e(bl, r.this.y);
            }
            return (boolean)((Boolean)this.d.b);
        }
    }

    private class e {
        private final Object b;
        private final long c;

        private e(Object object, long l2) {
            this.b = object;
            this.c = l2 + this.b();
        }

        private boolean a() {
            if (!((Boolean)r.this.C.a(com.applovin.impl.sdk.c.b.ea)).booleanValue()) {
                return true;
            }
            return this.c - this.b() <= 0L;
        }

        private long b() {
            return System.currentTimeMillis() / 1000L;
        }
    }

    protected class f {
        private int b;
        private int c;
        private int d;
        private float e;
        private float f;
        private float g;
        private double h;

        private f() {
            DisplayMetrics displayMetrics = r.this.D.getResources().getDisplayMetrics();
            if (displayMetrics == null) {
                return;
            }
            this.g = displayMetrics.density;
            this.e = displayMetrics.xdpi;
            this.f = displayMetrics.ydpi;
            this.d = displayMetrics.densityDpi;
            Point point = com.applovin.impl.sdk.utils.h.a(r.this.D);
            this.b = point.x;
            this.c = point.y;
            double d2 = Math.sqrt((double)(Math.pow((double)this.b, (double)2.0) + Math.pow((double)this.c, (double)2.0)));
            double d3 = this.e;
            Double.isNaN((double)d3);
            this.h = d2 / d3;
        }

        public int a() {
            return this.b;
        }

        public int b() {
            return this.c;
        }

        public int c() {
            return this.d;
        }

        public float d() {
            return this.e;
        }

        public float e() {
            return this.f;
        }

        public float f() {
            return this.g;
        }

        public double g() {
            return this.h;
        }
    }

    public class g {
        private final SharedPreferences b;

        private g() {
            this.b = PreferenceManager.getDefaultSharedPreferences((Context)r.this.D);
        }

        public String a() {
            return (String)r.this.C.b(com.applovin.impl.sdk.c.d.x, null, this.b);
        }

        protected Object b() {
            String string = com.applovin.impl.sdk.c.d.y.a();
            if (!this.b.contains(string)) {
                return null;
            }
            String string2 = com.applovin.impl.sdk.c.e.a(string, "", String.class, this.b, false);
            Integer n2 = com.applovin.impl.sdk.c.e.a(string, Integer.MAX_VALUE, Integer.class, this.b, false);
            Long l2 = com.applovin.impl.sdk.c.e.a(string, Long.MAX_VALUE, Long.class, this.b, false);
            Boolean bl = com.applovin.impl.sdk.c.e.a(string, false, Boolean.class, this.b, false);
            if (StringUtils.isValidString(string2)) {
                return string2;
            }
            if (n2 != null && n2 != Integer.MAX_VALUE) {
                return n2;
            }
            if (l2 != null && l2 != Long.MAX_VALUE) {
                return l2;
            }
            return bl;
        }

        public String c() {
            return (String)r.this.C.b(com.applovin.impl.sdk.c.d.z, null, this.b);
        }
    }

    protected class h {
        private long b;
        private e c;
        private e d;
        private e e;
        private final ActivityManager f;

        private h() {
            ActivityManager activityManager;
            this.f = activityManager = (ActivityManager)r.this.D.getSystemService("activity");
            if (activityManager == null) {
                return;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            try {
                activityManager.getMemoryInfo(memoryInfo);
                this.b = memoryInfo.totalMem;
                return;
            }
            catch (Throwable throwable) {
                r.this.C.F();
                if (y.a()) {
                    r.this.C.F().b("DataProvider", "Unable to collect memory info.", throwable);
                }
                return;
            }
        }

        protected Long a() {
            e e2 = this.c;
            if (e2 != null && !e2.a()) {
                return (long)((Long)this.c.b);
            }
            if (this.f == null) {
                return null;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            try {
                e e3;
                this.f.getMemoryInfo(memoryInfo);
                this.c = e3 = new e(memoryInfo.availMem, r.this.w);
                Long l2 = (long)((Long)e3.b);
                return l2;
            }
            catch (Throwable throwable) {
                r.this.C.F();
                if (y.a()) {
                    r.this.C.F().b("DataProvider", "Unable to collect available memory.", throwable);
                }
                return null;
            }
        }

        protected Long b() {
            e e2 = this.d;
            if (e2 != null && !e2.a()) {
                return (long)((Long)this.d.b);
            }
            if (this.f == null) {
                return null;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            try {
                e e3;
                this.f.getMemoryInfo(memoryInfo);
                this.d = e3 = new e(memoryInfo.threshold, r.this.w);
                Long l2 = (long)((Long)e3.b);
                return l2;
            }
            catch (Throwable throwable) {
                r.this.C.F();
                if (y.a()) {
                    r.this.C.F().b("DataProvider", "Unable to collect low memory threshold.", throwable);
                }
                return null;
            }
        }

        protected Boolean c() {
            e e2 = this.e;
            if (e2 != null && !e2.a()) {
                return (boolean)((Boolean)this.e.b);
            }
            if (this.f == null) {
                return null;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            try {
                e e3;
                this.f.getMemoryInfo(memoryInfo);
                this.e = e3 = new e(memoryInfo.lowMemory, r.this.w);
                Boolean bl = (boolean)((Boolean)e3.b);
                return bl;
            }
            catch (Throwable throwable) {
                r.this.C.F();
                if (y.a()) {
                    r.this.C.F().b("DataProvider", "Unable to collect has low memory.", throwable);
                }
                return null;
            }
        }

        public long d() {
            return this.b;
        }
    }

    protected class i {
        private final PowerManager b;

        private i() {
            this.b = (PowerManager)r.this.D.getSystemService("power");
        }

        protected Integer a() {
            if (r.this.p != null && !r.this.p.a()) {
                return (int)((Integer)r.this.p.b);
            }
            if (this.b != null && com.applovin.impl.sdk.utils.h.d()) {
                r r2 = r.this;
                e e2 = r2.new e((int)this.b.isPowerSaveMode(), r.this.y);
                r2.p = e2;
                return (int)((Integer)r.this.p.b);
            }
            return null;
        }
    }

    protected class j {
        private final TelephonyManager b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private e h;

        private j() {
            block7 : {
                block6 : {
                    TelephonyManager telephonyManager;
                    this.b = telephonyManager = (TelephonyManager)r.this.D.getSystemService("phone");
                    if (telephonyManager == null) {
                        return;
                    }
                    this.d = telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH);
                    try {
                        this.e = telephonyManager.getNetworkOperatorName();
                    }
                    catch (Throwable throwable) {
                        r.this.C.F();
                        if (!y.a()) break block6;
                        r.this.C.F().b("DataProvider", "Unable to collect carrier", throwable);
                    }
                }
                try {
                    this.c = this.b.getNetworkOperator();
                }
                catch (Throwable throwable) {
                    r.this.C.F();
                    if (!y.a()) break block7;
                    r.this.C.F().b("DataProvider", "Unable to collect get network operator", throwable);
                }
            }
            String string = this.c;
            if (string == null) {
                return;
            }
            int n2 = Math.min((int)3, (int)string.length());
            this.f = this.c.substring(0, n2);
            this.g = this.c.substring(n2);
        }

        protected Integer a() {
            e e2 = this.h;
            if (e2 != null && !e2.a()) {
                return (int)((Integer)this.h.b);
            }
            if (com.applovin.impl.sdk.utils.h.a("android.permission.READ_PHONE_STATE", r.this.D) && this.b != null && com.applovin.impl.sdk.utils.h.f()) {
                e e3;
                int n2 = this.b.getDataNetworkType();
                this.h = e3 = new e(n2, r.this.B);
                return (int)((Integer)e3.b);
            }
            return null;
        }

        public String b() {
            return this.d;
        }

        public String c() {
            return this.e;
        }

        public String d() {
            return this.f;
        }

        public String e() {
            return this.g;
        }
    }

}

