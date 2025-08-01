/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.content.Context
 *  android.media.AudioManager
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Looper
 *  android.util.Base64
 *  com.adcolony.sdk.AdColonyAdOptions
 *  com.adcolony.sdk.AdColonyAdSize
 *  com.adcolony.sdk.AdColonyAdViewListener
 *  com.adcolony.sdk.AdColonyAppOptions
 *  com.adcolony.sdk.AdColonyCustomMessageListener
 *  com.adcolony.sdk.AdColonyInterstitialListener
 *  com.adcolony.sdk.AdColonyRewardListener
 *  com.adcolony.sdk.AdColonyZone
 *  com.adcolony.sdk.a
 *  com.adcolony.sdk.b
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.g
 *  com.adcolony.sdk.g0
 *  com.adcolony.sdk.h
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.m0
 *  com.adcolony.sdk.o
 *  com.adcolony.sdk.o$b
 *  com.adcolony.sdk.o0
 *  com.adcolony.sdk.q0
 *  com.adcolony.sdk.r0
 *  com.adcolony.sdk.t0
 *  com.adcolony.sdk.v0
 *  com.adcolony.sdk.z0
 *  com.adcolony.sdk.z0$b
 *  com.adcolony.sdk.z0$c
 *  java.io.UnsupportedEncodingException
 *  java.lang.Deprecated
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.nio.charset.Charset
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Locale
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Base64;
import com.adcolony.sdk.AdColonyAdOptions;
import com.adcolony.sdk.AdColonyAdSize;
import com.adcolony.sdk.AdColonyAdViewListener;
import com.adcolony.sdk.AdColonyAppOptions;
import com.adcolony.sdk.AdColonyCustomMessageListener;
import com.adcolony.sdk.AdColonyInterstitialListener;
import com.adcolony.sdk.AdColonyRewardListener;
import com.adcolony.sdk.AdColonySignalsListener;
import com.adcolony.sdk.AdColonyZone;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.g0;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.m0;
import com.adcolony.sdk.o;
import com.adcolony.sdk.o0;
import com.adcolony.sdk.q;
import com.adcolony.sdk.q0;
import com.adcolony.sdk.r0;
import com.adcolony.sdk.t0;
import com.adcolony.sdk.v0;
import com.adcolony.sdk.z0;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

public class AdColony {
    private static ExecutorService a = z0.h();

    static AdColonyZone a(String string) {
        AdColonyZone adColonyZone = com.adcolony.sdk.a.c() ? (AdColonyZone)com.adcolony.sdk.a.b().C().get((Object)string) : (com.adcolony.sdk.a.d() ? (AdColonyZone)com.adcolony.sdk.a.b().C().get((Object)string) : null);
        if (adColonyZone == null) {
            adColonyZone = new AdColonyZone(string);
            adColonyZone.c(6);
        }
        return adColonyZone;
    }

    private static String a(k k2, t0 t02) {
        return AdColony.b(k2, t02, -1L);
    }

    static String a(byte[] arrby) {
        com.adcolony.sdk.g g2 = new com.adcolony.sdk.g("sa01", "", "{\"origin_store\":\"google\",\"app_id\":\",\"bundle_id\":\",\"os_name\":\"android\",\"zone_ids\":[\"],\"carrier_name\":\",\"screen_width\":,\"screen_height\":,\"device_type\":\"phonetablet\",\"locale_language_code\":\",\"ln\":\",\"locale_country_code\":\",\"locale\":\",\"manufacturer\":\",\"device_brand\":\",\"device_model\":\",\"sdk_type\":\"android_native\",\"sdk_version\":\"4.\",\"network_type\":\"cellwifi\",\"os_version\":\",\"platform\":\"android\",\"app_bundle_name\":\",\"app_bundle_version\":\",\"battery_level\":,\"cell_service_country_code\":\",\"controller_version\":\",\"current_orientation\":,\"cleartext_permitted\":,\"available_stores\":[\"],\"advertiser_id\":\",\"limit_tracking\":false,\"adc_alt_id\":\",\"odt_payload\":{\"config\":{\"Q1\":[\",\\\"session_start\\\"\"],\"Q2\":[\",\\\"configure\\\"\"],\"Q3\":[\"],\"Q4\":[\"],\"Q5\":[\"],\"Q6\":[\"]},\"session\":{},\"events\":{},\"version\":},\"signals_count\":,\"device_audio\":true}", "");
        try {
            byte[] arrby2 = g2.a(arrby);
            f1 f12 = c0.b();
            f12.a("a", g2.b());
            f12.a("b", Base64.encodeToString((byte[])arrby2, (int)0));
            String string = f12.toString();
            return string;
        }
        catch (UnsupportedEncodingException | JSONException throwable) {
            return Base64.encodeToString((byte[])arrby, (int)0);
        }
    }

    static void a(Context context, AdColonyAppOptions adColonyAppOptions) {
        k k2 = com.adcolony.sdk.a.b();
        q q2 = k2.n();
        if (adColonyAppOptions != null) {
            if (context == null) {
                return;
            }
            String string = z0.d((Context)context);
            String string2 = z0.c();
            int n = z0.d();
            String string3 = q2.m();
            String string4 = k2.s().e();
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"sessionId", (Object)"unknown");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Locale.getDefault().getDisplayLanguage());
            stringBuilder.append(" (");
            stringBuilder.append(Locale.getDefault().getDisplayCountry());
            stringBuilder.append(")");
            hashMap.put((Object)"countryLocale", (Object)stringBuilder.toString());
            hashMap.put((Object)"countryLocaleShort", (Object)com.adcolony.sdk.a.b().n().p());
            hashMap.put((Object)"manufacturer", (Object)com.adcolony.sdk.a.b().n().C());
            hashMap.put((Object)"model", (Object)com.adcolony.sdk.a.b().n().F());
            hashMap.put((Object)"osVersion", (Object)com.adcolony.sdk.a.b().n().H());
            hashMap.put((Object)"carrierName", (Object)string3);
            hashMap.put((Object)"networkType", (Object)string4);
            hashMap.put((Object)"platform", (Object)"android");
            hashMap.put((Object)"appName", (Object)string);
            hashMap.put((Object)"appVersion", (Object)string2);
            hashMap.put((Object)"appBuildNumber", (Object)n);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("");
            stringBuilder2.append(adColonyAppOptions.a());
            hashMap.put((Object)"appId", (Object)stringBuilder2.toString());
            hashMap.put((Object)"apiLevel", (Object)Build.VERSION.SDK_INT);
            hashMap.put((Object)"sdkVersion", (Object)com.adcolony.sdk.a.b().n().I());
            hashMap.put((Object)"controllerVersion", (Object)"unknown");
            f1 f12 = new f1(adColonyAppOptions.getMediationInfo());
            f1 f13 = new f1(adColonyAppOptions.getPluginInfo());
            if (!c0.h((f1)f12, (String)"mediation_network").equals((Object)"")) {
                hashMap.put((Object)"mediationNetwork", (Object)c0.h((f1)f12, (String)"mediation_network"));
                hashMap.put((Object)"mediationNetworkVersion", (Object)c0.h((f1)f12, (String)"mediation_network_version"));
            }
            if (!c0.h((f1)f13, (String)"plugin").equals((Object)"")) {
                hashMap.put((Object)"plugin", (Object)c0.h((f1)f13, (String)"plugin"));
                hashMap.put((Object)"pluginVersion", (Object)c0.h((f1)f13, (String)"plugin_version"));
            }
            k2.q().a(hashMap);
        }
    }

    static void a(AdColonyAdViewListener adColonyAdViewListener, final String string) {
        if (adColonyAdViewListener != null) {
            z0.b((Runnable)new Runnable(){

                public void run() {
                    AdColonyAdViewListener.this.onRequestNotFilled(AdColony.a(string));
                }
            });
        }
    }

    static void a(AdColonyInterstitialListener adColonyInterstitialListener, final String string) {
        if (adColonyInterstitialListener != null) {
            z0.b((Runnable)new Runnable(){

                public void run() {
                    AdColonyInterstitialListener.this.onRequestNotFilled(AdColony.a(string));
                }
            });
        }
    }

    private static boolean a(Context context, AdColonyAppOptions adColonyAppOptions, String string) {
        if (r0.a((int)0, null)) {
            new e0.a().a("Cannot configure AdColony; configuration mechanism requires 5 ").a("seconds between attempts.").a(e0.f);
            return false;
        }
        if (context == null) {
            context = com.adcolony.sdk.a.a();
        }
        if (context == null) {
            new e0.a().a("Ignoring call to AdColony.configure() as the provided Activity or ").a("Application context is null and we do not currently hold a ").a("reference to either for our use.").a(e0.f);
            return false;
        }
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        if (adColonyAppOptions == null) {
            adColonyAppOptions = new AdColonyAppOptions();
        }
        if (com.adcolony.sdk.a.d() && !c0.b((f1)com.adcolony.sdk.a.b().u().b(), (String)"reconfigurable") && !com.adcolony.sdk.a.b().u().a().equals((Object)string)) {
            new e0.a().a("Ignoring call to AdColony.configure() as the app id does not ").a("match what was used during the initial configuration.").a(e0.f);
            return false;
        }
        if (string.equals((Object)"")) {
            new e0.a().a("AdColony.configure() called with an empty app id String.").a(e0.h);
            return false;
        }
        com.adcolony.sdk.a.c = true;
        adColonyAppOptions.a(string);
        if (Build.VERSION.SDK_INT < 21) {
            new e0.a().a("The minimum API level for the AdColony SDK is ").a(21).a(".").a(e0.f);
            com.adcolony.sdk.a.a((Context)context, (AdColonyAppOptions)adColonyAppOptions, (boolean)true);
        } else {
            com.adcolony.sdk.a.a((Context)context, (AdColonyAppOptions)adColonyAppOptions, (boolean)false);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(com.adcolony.sdk.a.b().z().f());
        stringBuilder.append("/adc3/AppInfo");
        String string2 = stringBuilder.toString();
        f1 f12 = c0.b();
        c0.a((f1)f12, (String)"appId", (String)string);
        c0.j((f1)f12, (String)string2);
        return true;
    }

    static boolean a(Runnable runnable) {
        return z0.a((ExecutorService)a, (Runnable)runnable);
    }

    public static boolean addCustomMessageListener(AdColonyCustomMessageListener adColonyCustomMessageListener, String string) {
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to AdColony.addCustomMessageListener as AdColony ").a("has not yet been configured.").a(e0.f);
            return false;
        }
        if (!z0.e((String)string)) {
            new e0.a().a("Ignoring call to AdColony.addCustomMessageListener.").a(e0.f);
            return false;
        }
        com.adcolony.sdk.a.b().m().put((Object)string, (Object)adColonyCustomMessageListener);
        return true;
    }

    private static f1 b(long l2) {
        f1 f12 = c0.b();
        o.b b2 = l2 > 0L ? o0.c().a(l2) : o0.c().b();
        if (b2 != null) {
            c0.a((f1)f12, (String)"odt_payload", (f1)b2.b());
        }
        return f12;
    }

    private static String b(k k2, t0 t02, long l2) {
        q q2 = k2.n();
        Object[] arrobject = new f1[]{z0.c((f1)k2.u().b()), z0.a((f1)q2.d())};
        ArrayList arrayList = new ArrayList((Collection)Arrays.asList((Object[])arrobject));
        if (l2 > 0L) {
            q0 q02 = new q0();
            if (q2.N()) {
                arrayList.add((Object)q2.b());
            } else {
                q02.a(q2.a(l2));
            }
            if (q2.O()) {
                arrayList.add((Object)q2.c());
            } else {
                q02.a(q2.b(l2));
            }
            if (k2.G()) {
                q02.a((Callable)new Callable<f1>(){

                    public f1 b() {
                        return AdColony.b(a);
                    }
                });
            } else {
                arrayList.add((Object)AdColony.d());
            }
            if (!q02.b()) {
                arrayList.addAll((Collection)q02.a());
            }
        } else {
            arrayList.add((Object)q2.b());
            arrayList.add((Object)q2.c());
            arrayList.add((Object)AdColony.d());
        }
        arrayList.add((Object)k2.e());
        f1 f12 = c0.a((f1[])((f1[])arrayList.toArray((Object[])new f1[0])));
        t02.c();
        c0.b((f1)f12, (String)"signals_count", (int)t02.b());
        c0.b((f1)f12, (String)"device_audio", (boolean)AdColony.e());
        f12.e();
        byte[] arrby = f12.toString().getBytes(com.adcolony.sdk.h.a);
        if (k2.H()) {
            return AdColony.a(arrby);
        }
        return Base64.encodeToString((byte[])arrby, (int)0);
    }

    static boolean b() {
        k k2 = com.adcolony.sdk.a.b();
        k2.a(15000L);
        return k2.I();
    }

    static void c() {
        if (a.isShutdown()) {
            a = Executors.newSingleThreadExecutor();
        }
    }

    public static boolean clearCustomMessageListeners() {
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to AdColony.clearCustomMessageListeners as AdColony").a(" has not yet been configured.").a(e0.f);
            return false;
        }
        com.adcolony.sdk.a.b().m().clear();
        return true;
    }

    @Deprecated
    public static String collectSignals() {
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to AdColony.collectSignals() as AdColony has not yet been configured.").a(e0.f);
            return "";
        }
        k k2 = com.adcolony.sdk.a.b();
        return AdColony.a(k2, k2.x());
    }

    public static void collectSignals(AdColonySignalsListener adColonySignalsListener) {
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to AdColony.collectSignals() as AdColony has not yet been configured.").a(e0.f);
            adColonySignalsListener.onFailure();
            return;
        }
        k k2 = com.adcolony.sdk.a.b();
        if (!AdColony.a(new Runnable(k2.x(), adColonySignalsListener){
            final /* synthetic */ t0 b;
            final /* synthetic */ AdColonySignalsListener c;
            {
                this.b = t02;
                this.c = adColonySignalsListener;
            }

            public void run() {
                k k2 = k.this;
                z0.b((Runnable)new Runnable(AdColony.b(k2, this.b, k2.y())){
                    final /* synthetic */ String a;
                    {
                        this.a = string;
                    }

                    public void run() {
                        if (!this.a.isEmpty()) {
                            a.this.c.onSuccess(this.a);
                            return;
                        }
                        a.this.c.onFailure();
                    }
                });
            }

        })) {
            adColonySignalsListener.onFailure();
        }
    }

    public static boolean configure(Activity activity, AdColonyAppOptions adColonyAppOptions, String string) {
        return AdColony.a((Context)activity, adColonyAppOptions, string);
    }

    @Deprecated
    public static /* varargs */ boolean configure(Activity activity, AdColonyAppOptions adColonyAppOptions, String string, String ... arrstring) {
        return AdColony.a((Context)activity, adColonyAppOptions, string);
    }

    public static boolean configure(Activity activity, String string) {
        return AdColony.a((Context)activity, null, string);
    }

    @Deprecated
    public static /* varargs */ boolean configure(Activity activity, String string, String ... arrstring) {
        return AdColony.a((Context)activity, null, string);
    }

    public static boolean configure(Application application, AdColonyAppOptions adColonyAppOptions, String string) {
        return AdColony.a((Context)application, adColonyAppOptions, string);
    }

    @Deprecated
    public static /* varargs */ boolean configure(Application application, AdColonyAppOptions adColonyAppOptions, String string, String ... arrstring) {
        return AdColony.a((Context)application, adColonyAppOptions, string);
    }

    public static boolean configure(Application application, String string) {
        return AdColony.configure(application, null, string);
    }

    @Deprecated
    public static /* varargs */ boolean configure(Application application, String string, String ... arrstring) {
        return AdColony.configure(application, null, string);
    }

    private static f1 d() {
        return AdColony.b(-1L);
    }

    public static boolean disable() {
        if (!com.adcolony.sdk.a.e()) {
            return false;
        }
        Context context = com.adcolony.sdk.a.a();
        if (context != null && context instanceof com.adcolony.sdk.b) {
            ((Activity)context).finish();
        }
        k k2 = com.adcolony.sdk.a.b();
        k2.c().b();
        k2.R();
        k2.T();
        k2.b(true);
        return true;
    }

    private static boolean e() {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return false;
        }
        return z0.b((AudioManager)z0.a((Context)context));
    }

    private static void f() {
        new e0.a().a("The AdColony API is not available while AdColony is disabled.").a(e0.h);
    }

    static void g() {
        a.shutdown();
    }

    public static AdColonyAppOptions getAppOptions() {
        if (!com.adcolony.sdk.a.e()) {
            return null;
        }
        return com.adcolony.sdk.a.b().u();
    }

    public static AdColonyCustomMessageListener getCustomMessageListener(String string) {
        if (!com.adcolony.sdk.a.e()) {
            return null;
        }
        return (AdColonyCustomMessageListener)com.adcolony.sdk.a.b().m().get((Object)string);
    }

    public static AdColonyRewardListener getRewardListener() {
        if (!com.adcolony.sdk.a.e()) {
            return null;
        }
        return com.adcolony.sdk.a.b().w();
    }

    public static String getSDKVersion() {
        if (!com.adcolony.sdk.a.e()) {
            return "";
        }
        return com.adcolony.sdk.a.b().n().I();
    }

    public static AdColonyZone getZone(String string) {
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to AdColony.getZone() as AdColony has not yet been ").a("configured.").a(e0.f);
            return null;
        }
        HashMap hashMap = com.adcolony.sdk.a.b().C();
        if (hashMap.containsKey((Object)string)) {
            return (AdColonyZone)hashMap.get((Object)string);
        }
        AdColonyZone adColonyZone = new AdColonyZone(string);
        com.adcolony.sdk.a.b().C().put((Object)string, (Object)adColonyZone);
        return adColonyZone;
    }

    public static boolean notifyIAPComplete(String string, String string2) {
        return AdColony.notifyIAPComplete(string, string2, null, 0.0);
    }

    public static boolean notifyIAPComplete(final String string, final String string2, final String string3, double d2) {
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to notifyIAPComplete as AdColony has not yet been ").a("configured.").a(e0.f);
            return false;
        }
        if (z0.e((String)string) && z0.e((String)string2)) {
            Runnable runnable;
            if (string3 != null && string3.length() > 3) {
                new e0.a().a("You are trying to report an IAP event with a currency String ").a("containing more than 3 characters.").a(e0.f);
            }
            if (!AdColony.a(runnable = new Runnable(){

                public void run() {
                    String string4;
                    AdColony.b();
                    f1 f12 = c0.b();
                    double d2 = a;
                    if (d2 >= 0.0) {
                        c0.a((f1)f12, (String)"price", (double)d2);
                    }
                    if ((string4 = string3) != null && string4.length() <= 3) {
                        c0.a((f1)f12, (String)"currency_code", (String)string3);
                    }
                    c0.a((f1)f12, (String)"product_id", (String)string);
                    c0.a((f1)f12, (String)"transaction_id", (String)string2);
                    new h0("AdColony.on_iap_report", 1, f12).c();
                }
            })) {
                new e0.a().a("Executing AdColony.notifyIAPComplete failed").a(e0.i);
                return false;
            }
            return true;
        }
        new e0.a().a("Ignoring call to notifyIAPComplete as one of the passed Strings ").a("is greater than ").a(128).a(" characters.").a(e0.f);
        return false;
    }

    public static boolean removeCustomMessageListener(String string) {
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to AdColony.removeCustomMessageListener as AdColony").a(" has not yet been configured.").a(e0.f);
            return false;
        }
        com.adcolony.sdk.a.b().m().remove((Object)string);
        return true;
    }

    public static boolean removeRewardListener() {
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to AdColony.removeRewardListener() as AdColony has ").a("not yet been configured.").a(e0.f);
            return false;
        }
        com.adcolony.sdk.a.b().a(null);
        return true;
    }

    public static boolean requestAdView(String string, AdColonyAdViewListener adColonyAdViewListener, AdColonyAdSize adColonyAdSize) {
        return AdColony.requestAdView(string, adColonyAdViewListener, adColonyAdSize, null);
    }

    public static boolean requestAdView(final String string, final AdColonyAdViewListener adColonyAdViewListener, final AdColonyAdSize adColonyAdSize, final AdColonyAdOptions adColonyAdOptions) {
        if (adColonyAdViewListener == null) {
            new e0.a().a("AdColonyAdViewListener is set to null. ").a("It is required to be non null.").a(e0.f);
        }
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to requestAdView as AdColony has not yet been").a(" configured.").a(e0.f);
            AdColony.a(adColonyAdViewListener, string);
            return false;
        }
        if (adColonyAdSize.getHeight() > 0 && adColonyAdSize.getWidth() > 0) {
            Bundle bundle = new Bundle();
            bundle.putString("zone_id", string);
            if (r0.a((int)1, (Bundle)bundle)) {
                AdColony.a(adColonyAdViewListener, string);
                return false;
            }
            final z0.c c2 = new z0.c(com.adcolony.sdk.a.b().d());
            z0.b b2 = new z0.b(){
                private boolean a;

                public boolean a() {
                    return this.a;
                }

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public void run() {
                    e e2 = this;
                    synchronized (e2) {
                        if (this.a) {
                            return;
                        }
                        this.a = true;
                    }
                    AdColony.a(AdColonyAdViewListener.this, string);
                    if (c2.a()) {
                        e0.a a2 = new e0.a().a("RequestNotFilled called due to a native timeout. ");
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Timeout set to: ");
                        stringBuilder.append(c2.b());
                        stringBuilder.append(" ms. ");
                        e0.a a3 = a2.a(stringBuilder.toString());
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Execution took: ");
                        stringBuilder2.append(System.currentTimeMillis() - c2.c());
                        stringBuilder2.append(" ms. ");
                        a3.a(stringBuilder2.toString()).a("AdView request not yet started.").a(e0.i);
                    }
                }
            };
            z0.a((Runnable)b2, (long)c2.d());
            Runnable runnable = new Runnable(){

                public void run() {
                    k k2 = com.adcolony.sdk.a.b();
                    if (!k2.E() && !k2.F()) {
                        if (!AdColony.b() && com.adcolony.sdk.a.c()) {
                            z0.a((z0.b)b.this);
                            return;
                        }
                        z0.c((Runnable)b.this);
                        if (!b.this.a()) {
                            k2.c().a(string, adColonyAdViewListener, adColonyAdSize, adColonyAdOptions, c2.d());
                        }
                        return;
                    }
                    AdColony.f();
                    z0.a((z0.b)b.this);
                }
            };
            if (!AdColony.a(runnable)) {
                z0.a((z0.b)b2);
                return false;
            }
            return true;
        }
        new e0.a().a("Ignoring call to requestAdView as you've provided an AdColonyAdSize").a(" object with an invalid width or height.").a(e0.f);
        AdColony.a(adColonyAdViewListener, string);
        return false;
    }

    public static boolean requestInterstitial(String string, AdColonyInterstitialListener adColonyInterstitialListener) {
        return AdColony.requestInterstitial(string, adColonyInterstitialListener, null);
    }

    public static boolean requestInterstitial(final String string, final AdColonyInterstitialListener adColonyInterstitialListener, final AdColonyAdOptions adColonyAdOptions) {
        if (adColonyInterstitialListener == null) {
            new e0.a().a("AdColonyInterstitialListener is set to null. ").a("It is required to be non null.").a(e0.f);
        }
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to AdColony.requestInterstitial as AdColony has not").a(" yet been configured.").a(e0.f);
            AdColony.a(adColonyInterstitialListener, string);
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("zone_id", string);
        if (r0.a((int)1, (Bundle)bundle)) {
            AdColony.a(adColonyInterstitialListener, string);
            return false;
        }
        final z0.c c2 = new z0.c(com.adcolony.sdk.a.b().d());
        z0.b b2 = new z0.b(){
            private boolean a;

            public boolean a() {
                return this.a;
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                h h2 = this;
                synchronized (h2) {
                    if (this.a) {
                        return;
                    }
                    this.a = true;
                }
                AdColony.a(AdColonyInterstitialListener.this, string);
                if (c2.a()) {
                    e0.a a2 = new e0.a().a("RequestNotFilled called due to a native timeout. ");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Timeout set to: ");
                    stringBuilder.append(c2.b());
                    stringBuilder.append(" ms. ");
                    e0.a a3 = a2.a(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Execution took: ");
                    stringBuilder2.append(System.currentTimeMillis() - c2.c());
                    stringBuilder2.append(" ms. ");
                    a3.a(stringBuilder2.toString()).a("Interstitial request not yet started.").a(e0.i);
                }
            }
        };
        z0.a((Runnable)b2, (long)c2.d());
        Runnable runnable = new Runnable(){

            public void run() {
                k k2 = com.adcolony.sdk.a.b();
                if (!k2.E() && !k2.F()) {
                    if (!AdColony.b() && com.adcolony.sdk.a.c()) {
                        z0.a((z0.b)b.this);
                        return;
                    }
                    AdColonyZone adColonyZone = (AdColonyZone)k2.C().get((Object)string);
                    if (adColonyZone == null) {
                        adColonyZone = new AdColonyZone(string);
                    }
                    if (adColonyZone.getZoneType() != 2 && adColonyZone.getZoneType() != 1) {
                        z0.c((Runnable)b.this);
                        if (!b.this.a()) {
                            k2.c().a(string, adColonyInterstitialListener, adColonyAdOptions, c2.d());
                            return;
                        }
                    } else {
                        z0.a((z0.b)b.this);
                    }
                    return;
                }
                AdColony.f();
                z0.a((z0.b)b.this);
            }
        };
        if (!AdColony.a(runnable)) {
            z0.a((z0.b)b2);
            return false;
        }
        return true;
    }

    public static boolean setAppOptions(AdColonyAppOptions adColonyAppOptions) {
        k k2;
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to AdColony.setAppOptions() as AdColony has not yet").a(" been configured.").a(e0.f);
            return false;
        }
        if (adColonyAppOptions == null) {
            adColonyAppOptions = new AdColonyAppOptions();
        }
        com.adcolony.sdk.a.a((AdColonyAppOptions)adColonyAppOptions);
        if (com.adcolony.sdk.a.d() && (k2 = com.adcolony.sdk.a.b()).D()) {
            adColonyAppOptions.a(k2.u().a());
        }
        com.adcolony.sdk.a.b().b(adColonyAppOptions);
        Context context = com.adcolony.sdk.a.a();
        if (context != null) {
            adColonyAppOptions.b(context);
        }
        return AdColony.a(new Runnable(){

            public void run() {
                AdColony.b();
                f1 f12 = c0.b();
                c0.a((f1)f12, (String)"options", (f1)AdColonyAppOptions.this.b());
                new h0("Options.set_options", 1, f12).c();
            }
        });
    }

    public static boolean setRewardListener(AdColonyRewardListener adColonyRewardListener) {
        if (!com.adcolony.sdk.a.e()) {
            new e0.a().a("Ignoring call to AdColony.setRewardListener() as AdColony has not").a(" yet been configured.").a(e0.f);
            return false;
        }
        com.adcolony.sdk.a.b().a(adColonyRewardListener);
        return true;
    }

}

