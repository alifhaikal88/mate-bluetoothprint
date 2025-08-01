/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.ActivityNotFoundException
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.content.res.Resources
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.net.Uri
 *  android.os.Handler
 *  android.text.Html
 *  android.util.DisplayMetrics
 *  android.util.Log
 *  android.view.Display
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$OnHierarchyChangeListener
 *  android.view.WindowManager
 *  android.widget.Button
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.RatingBar
 *  android.widget.TextView
 *  com.facebook.ads.Ad
 *  com.facebook.ads.AdError
 *  com.facebook.ads.AdListener
 *  com.facebook.ads.AdOptionsView
 *  com.facebook.ads.AdSettings
 *  com.facebook.ads.AdSize
 *  com.facebook.ads.AdView
 *  com.facebook.ads.AudienceNetworkAds
 *  com.facebook.ads.InterstitialAd
 *  com.facebook.ads.InterstitialAdListener
 *  com.facebook.ads.MediaView
 *  com.facebook.ads.NativeAd
 *  com.facebook.ads.NativeAdBase
 *  com.facebook.ads.NativeAdLayout
 *  com.facebook.ads.NativeAdListener
 *  com.google.ads.consent.ConsentInformation
 *  com.google.ads.consent.ConsentStatus
 *  com.google.android.gms.ads.AdListener
 *  com.google.android.gms.ads.AdLoader
 *  com.google.android.gms.ads.AdLoader$Builder
 *  com.google.android.gms.ads.AdRequest
 *  com.google.android.gms.ads.AdRequest$Builder
 *  com.google.android.gms.ads.AdSize
 *  com.google.android.gms.ads.AdView
 *  com.google.android.gms.ads.InterstitialAd
 *  com.google.android.gms.ads.MobileAds
 *  com.google.android.gms.ads.formats.NativeAdOptions
 *  com.google.android.gms.ads.formats.NativeAdOptions$Builder
 *  com.google.android.gms.ads.formats.UnifiedNativeAd
 *  com.google.android.gms.ads.formats.UnifiedNativeAd$OnUnifiedNativeAdLoadedListener
 *  com.google.android.gms.ads.formats.UnifiedNativeAdView
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.util.ArrayList
 *  java.util.Calendar
 *  java.util.Date
 *  java.util.List
 *  java.util.Random
 *  mate.bluetoothprint.background.ServerConnection
 *  mate.bluetoothprint.helpers.Advertisement$18$1
 *  mate.bluetoothprint.helpers.Advertisement$18$2
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint.helpers;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Handler;
import android.text.Html;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AdView;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.google.ads.consent.ConsentInformation;
import com.google.ads.consent.ConsentStatus;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.UnifiedNativeAdView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import mate.bluetoothprint.background.ServerConnection;
import mate.bluetoothprint.helpers.Advertisement;
import mate.bluetoothprint.helpers.Application;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.AdStatus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Advertisement
extends Application {
    private static final String ALLOWED_CHARACTERS = "0123456789qwertyuiopasdfghjklzxcvbnm";
    static String TAG = "Advrt";
    static Activity activity;
    static int adFormatBanner = 0;
    static int adFormatInerstitial = 1;
    static int adFormatMREC = 4;
    static int adFormatNatMREC = 5;
    static int adFormatNative = 2;
    static AdStatus adStatus;
    static ArrayList<AdbmobInterstitials> adbmobInterstitials;
    static ArrayList<Integer> adsInfoSubmittedIds;
    static ArrayList<ApplovinInterstitials> applovinInterstitials;
    static int bannerAlAdsLimit = 1;
    static int bannerAmAdsLimit = 1;
    static int bannerFbAdsLimit = 1;
    static boolean bannerShuffle = false;
    static String banneradnetlmt = "";
    static Context contextInterstitial;
    static String defAdmbobBannerPlaceId;
    static String defAdmbobInterstitialPlaceId;
    static String defAdmbobMRECPlaceId;
    static ArrayList<FacebookInterstitials> facebookInterstitials;
    static boolean initialized = false;
    static int interAlAdsLimit = 1;
    static int interAmAdsLimit = 1;
    static int interFbAdsLimit = 1;
    static boolean interShuffle = false;
    static String interadnetlmt = "";
    static boolean isItTablet = false;
    static String myBannerAd = "";
    static ArrayList<MyBanner> myBanners;
    static SQLiteDatabase myDatabase;
    static String myInterstitialAd = "";
    static ArrayList<MyInterstitials> myInterstitials;
    static String myNatMRECAd = "";
    static ArrayList<MyNatMREC> myNatMRECS;
    static int natMRECAlAdsLimit = 1;
    static int natMRECAmAdsLimit = 1;
    static int natMRECFbAdsLimit = 1;
    static boolean natMRECShuffle = false;
    static String natmrecadnetlmt = "";
    private static SharedPreferences pref;
    static ArrayList<RequestsSent> requestsSents;
    static String shortCodeAdmob = "am";
    static String shortCodeApplovin = "al";
    static String shortCodeFacebook = "fb";
    static String today = "";
    static boolean userOnline;

    static {
        adsInfoSubmittedIds = new ArrayList();
        isItTablet = false;
        userOnline = false;
        initialized = false;
        defAdmbobBannerPlaceId = "ca-app-pub-9404185335197855/8412647495";
        defAdmbobInterstitialPlaceId = "ca-app-pub-9404185335197855/7717057627";
        defAdmbobMRECPlaceId = "ca-app-pub-9404185335197855/2524943331";
    }

    private static void LogAdClicked(int n2, int n3, String string2, String string3) {
        SQLiteDatabase sQLiteDatabase = myDatabase;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UPDATE adentries SET clicks=clicks+1 WHERE format=");
        stringBuilder.append(n2);
        stringBuilder.append(" AND subformat='");
        stringBuilder.append(n3);
        stringBuilder.append("' AND adcode='");
        stringBuilder.append(string2);
        stringBuilder.append("' AND placementid='");
        stringBuilder.append(string3);
        stringBuilder.append("'");
        sQLiteDatabase.execSQL(stringBuilder.toString());
    }

    private static void LogAdImpression(int n2, int n3, String string2, String string3) {
        SQLiteDatabase sQLiteDatabase = myDatabase;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UPDATE adentries SET impressions=impressions+1 WHERE format=");
        stringBuilder.append(n2);
        stringBuilder.append(" AND subformat='");
        stringBuilder.append(n3);
        stringBuilder.append("' AND adcode='");
        stringBuilder.append(string2);
        stringBuilder.append("' AND placementid='");
        stringBuilder.append(string3);
        stringBuilder.append("'");
        sQLiteDatabase.execSQL(stringBuilder.toString());
    }

    private static void LogAdMatchedRequest(int n2, int n3, String string2, String string3) {
        SQLiteDatabase sQLiteDatabase = myDatabase;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UPDATE adentries SET matchedrequests=matchedrequests+1 WHERE format=");
        stringBuilder.append(n2);
        stringBuilder.append(" AND subformat='");
        stringBuilder.append(n3);
        stringBuilder.append("' AND adcode='");
        stringBuilder.append(string2);
        stringBuilder.append("' AND placementid='");
        stringBuilder.append(string3);
        stringBuilder.append("'");
        sQLiteDatabase.execSQL(stringBuilder.toString());
    }

    private static void LogAdRequestested(int n2, int n3, String string2, String string3) {
        SQLiteDatabase sQLiteDatabase = myDatabase;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UPDATE adentries SET requestssent=requestssent+1 WHERE format=");
        stringBuilder.append(n2);
        stringBuilder.append(" AND subformat='");
        stringBuilder.append(n3);
        stringBuilder.append("' AND adcode='");
        stringBuilder.append(string2);
        stringBuilder.append("' AND placementid='");
        stringBuilder.append(string3);
        stringBuilder.append("'");
        sQLiteDatabase.execSQL(stringBuilder.toString());
    }

    private static void LogRequestSent(String string2, int n2, String string3) {
        boolean bl;
        int n3 = 0;
        do {
            int n4 = requestsSents.size();
            bl = false;
            if (n3 >= n4) break;
            if (((RequestsSent)requestsSents.get(n3)).requestId.equals((Object)string2) && ((RequestsSent)requestsSents.get(n3)).adCode.equals((Object)string3) && ((RequestsSent)requestsSents.get(n3)).format == n2) {
                int n5 = ((RequestsSent)requestsSents.get(n3)).count;
                requestsSents.set(n3, (Object)new RequestsSent(string2, n2, string3, n5 + 1));
                bl = true;
                break;
            }
            ++n3;
        } while (true);
        if (!bl) {
            requestsSents.add((Object)new RequestsSent(string2, n2, string3, 1));
        }
    }

    /*
     * Exception decompiling
     */
    private static void assignNativeAdmob(UnifiedNativeAd var0, String var1, String var2, LinearLayout var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl75.1 : DCONST_0 : trying to set 1 previously set to 0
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

    private static void assignNativeFacebook(NativeAd nativeAd, String string2, String string3, LinearLayout linearLayout) {
        if (nativeAd != null) {
            if (!nativeAd.isAdLoaded()) {
                return;
            }
            if (nativeAd.isAdInvalidated()) {
                return;
            }
            nativeAd.unregisterView();
            linearLayout.removeAllViews();
            NativeAdLayout nativeAdLayout = (NativeAdLayout)LayoutInflater.from((Context)activity).inflate(2131558505, (ViewGroup)linearLayout, false);
            linearLayout.addView((View)nativeAdLayout);
            LinearLayout linearLayout2 = (LinearLayout)nativeAdLayout.findViewById(2131361869);
            linearLayout2.setVisibility(0);
            AdOptionsView adOptionsView = new AdOptionsView((Context)activity, (NativeAdBase)nativeAd, nativeAdLayout);
            linearLayout2.removeAllViews();
            linearLayout2.addView((View)adOptionsView, 0);
            TextView textView = (TextView)nativeAdLayout.findViewById(2131361864);
            ImageView imageView = (ImageView)nativeAdLayout.findViewById(2131362292);
            TextView textView2 = (TextView)nativeAdLayout.findViewById(2131361868);
            TextView textView3 = (TextView)nativeAdLayout.findViewById(2131361867);
            TextView textView4 = (TextView)nativeAdLayout.findViewById(2131361865);
            MediaView mediaView = (MediaView)nativeAdLayout.findViewById(2131361872);
            Button button = (Button)nativeAdLayout.findViewById(2131361863);
            String string4 = nativeAd.getAdvertiserName();
            String string5 = "";
            String string6 = string4 == null ? string5 : nativeAd.getAdvertiserName();
            textView2.setText((CharSequence)string6);
            String string7 = nativeAd.getAdBodyText() == null ? string5 : nativeAd.getAdBodyText();
            textView4.setText((CharSequence)string7);
            if (nativeAd.getAdSocialContext() != null) {
                string5 = nativeAd.getAdSocialContext();
            }
            textView3.setText((CharSequence)string5);
            int n2 = nativeAd.hasCallToAction() ? 0 : 4;
            button.setVisibility(n2);
            button.setText((CharSequence)nativeAd.getAdCallToAction());
            textView.setText((CharSequence)nativeAd.getSponsoredTranslation());
            ArrayList arrayList = new ArrayList();
            arrayList.add((Object)textView2);
            arrayList.add((Object)button);
            nativeAd.registerViewForInteraction((View)nativeAdLayout, mediaView, imageView, (List)arrayList);
        }
    }

    private static void checkIfTablet() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f2 = (float)displayMetrics.heightPixels / displayMetrics.ydpi;
        float f3 = (float)displayMetrics.widthPixels / displayMetrics.xdpi;
        if (Math.sqrt((double)(f3 * f3 + f2 * f2)) >= 6.5) {
            isItTablet = true;
        }
    }

    public static void checkRefreshAds(AdStatus adStatus) {
        Advertisement.adStatus = adStatus;
        SharedPreferences sharedPreferences = pref;
        if (sharedPreferences == null) {
            return;
        }
        long l2 = sharedPreferences.getLong("lastadsrefreshed", 0L);
        boolean bl = true;
        if (l2 == 0L) {
            Advertisement.refreshAdsAtServer();
        } else if (new Date().getTime() - l2 > 1000L * Application.getAdsRefreshLimit()) {
            Advertisement.refreshAdsAtServer();
        } else {
            bl = false;
        }
        if (!bl) {
            Advertisement.initAds(false);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static JSONArray getAdsSubmissionData() {
        adsInfoSubmittedIds.clear();
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray();
        Cursor cursor = myDatabase.rawQuery("SELECT * FROM adentries", null);
        if (cursor.getCount() > 0) {
            cursor.moveToFirst();
            do {
                int n2;
                String string2;
                int n3;
                boolean bl;
                String string3;
                String string4;
                int n4;
                int n5;
                int n6;
                int n7;
                block7 : {
                    int n8 = cursor.getInt(cursor.getColumnIndex("_id"));
                    adsInfoSubmittedIds.add((Object)n8);
                    n6 = cursor.getInt(cursor.getColumnIndex("requestssent"));
                    n3 = cursor.getInt(cursor.getColumnIndex("format"));
                    n2 = cursor.getInt(cursor.getColumnIndex("subformat"));
                    n5 = cursor.getInt(cursor.getColumnIndex("matchedrequests"));
                    n4 = cursor.getInt(cursor.getColumnIndex("impressions"));
                    n7 = cursor.getInt(cursor.getColumnIndex("clicks"));
                    string3 = cursor.getString(cursor.getColumnIndex("adcode"));
                    string2 = cursor.getString(cursor.getColumnIndex("placementid"));
                    string4 = cursor.getString(cursor.getColumnIndex("date_created"));
                    for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                        int n9 = ((AdsSubmission)arrayList.get(i2)).format;
                        int n10 = ((AdsSubmission)arrayList.get(i2)).subFormat;
                        String string5 = ((AdsSubmission)arrayList.get(i2)).adCode;
                        String string6 = ((AdsSubmission)arrayList.get(i2)).placeid;
                        String string7 = ((AdsSubmission)arrayList.get(i2)).date_created;
                        if (n3 != n9 || n2 != n10 || !string5.equals((Object)string3) || !string6.equals((Object)string2) || !string7.equals((Object)string4)) continue;
                        int n11 = n6 + ((AdsSubmission)arrayList.get(i2)).requestssent;
                        int n12 = n5 + ((AdsSubmission)arrayList.get(i2)).matchedrequests;
                        int n13 = n4 + ((AdsSubmission)arrayList.get(i2)).impressions;
                        int n14 = n7 + ((AdsSubmission)arrayList.get(i2)).clicks;
                        AdsSubmission adsSubmission = new AdsSubmission(n3, n10, string3, string2, n11, n12, n13, n14, string4);
                        arrayList.set(i2, (Object)adsSubmission);
                        bl = true;
                        break block7;
                    }
                    bl = false;
                }
                if (bl) continue;
                AdsSubmission adsSubmission = new AdsSubmission(n3, n2, string3, string2, n6, n5, n4, n7, string4);
                arrayList.add((Object)adsSubmission);
            } while (cursor.moveToNext());
        }
        cursor.close();
        try {
            if (arrayList.size() == 0) {
                return null;
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return jSONArray;
        }
        for (int i3 = 0; i3 < arrayList.size(); ++i3) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fmt", ((AdsSubmission)arrayList.get(i3)).format);
            jSONObject.put("sfmt", ((AdsSubmission)arrayList.get(i3)).subFormat);
            jSONObject.put("acd", (Object)((AdsSubmission)arrayList.get(i3)).adCode);
            jSONObject.put("pid", (Object)((AdsSubmission)arrayList.get(i3)).placeid);
            jSONObject.put("rqs", ((AdsSubmission)arrayList.get(i3)).requestssent);
            jSONObject.put("dt", (Object)((AdsSubmission)arrayList.get(i3)).date_created);
            jSONObject.put("mtc", ((AdsSubmission)arrayList.get(i3)).matchedrequests);
            jSONObject.put("ims", ((AdsSubmission)arrayList.get(i3)).impressions);
            jSONObject.put("clk", ((AdsSubmission)arrayList.get(i3)).clicks);
            jSONArray.put((Object)jSONObject);
        }
        return jSONArray;
    }

    /*
     * Exception decompiling
     */
    private static long getDatabaseId(int var0, int var1, String var2, String var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl106 : ALOAD : trying to set 1 previously set to 0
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

    private static boolean getJSONValue(JSONObject jSONObject, String string2, boolean bl) {
        if (jSONObject.has(string2)) {
            block5 : {
                if (!jSONObject.getString(string2).equals((Object)"yes")) break block5;
                return true;
            }
            try {
                boolean bl2 = jSONObject.getString(string2).equals((Object)"no");
                if (bl2) {
                    return false;
                }
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
        }
        return bl;
    }

    private static void getPreferencesData() {
        bannerShuffle = pref.getBoolean("bannershuffle", false);
        interShuffle = pref.getBoolean("intershuffle", false);
        natMRECShuffle = pref.getBoolean("natmrecshuffle", false);
        banneradnetlmt = pref.getString("banneradnetlmt", "am1#fb1#al1");
        interadnetlmt = pref.getString("interadnetlmt", "am1#fb1#al1");
        natmrecadnetlmt = pref.getString("natmrecadnetlmt", "am1#fb1#al1");
        myBannerAd = pref.getString("bannerad", "");
        myInterstitialAd = pref.getString("interad", "");
        myNatMRECAd = pref.getString("natmrecad", "");
    }

    private static String getRandomString(int n2) {
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append(ALLOWED_CHARACTERS.charAt(random.nextInt(36)));
        }
        return stringBuilder.toString();
    }

    public static void inflateAdBillingSoftware(Context context, final Activity activity, LinearLayout linearLayout) {
        linearLayout.setVisibility(0);
        UnifiedNativeAdView unifiedNativeAdView = (UnifiedNativeAdView)LayoutInflater.from((Context)context).inflate(2131558453, (ViewGroup)linearLayout, false);
        linearLayout.addView((View)unifiedNativeAdView);
        linearLayout.removeAllViews();
        linearLayout.addView((View)unifiedNativeAdView);
        ImageView imageView = (ImageView)unifiedNativeAdView.findViewById(2131362265);
        imageView.setVisibility(0);
        unifiedNativeAdView.findViewById(2131361872).setVisibility(8);
        TextView textView = (TextView)unifiedNativeAdView.findViewById(2131361868);
        ((TextView)unifiedNativeAdView.findViewById(2131361864)).setText((CharSequence)Html.fromHtml((String)"<small>Ad</small>"));
        TextView textView2 = (TextView)unifiedNativeAdView.findViewById(2131361865);
        Button button = (Button)unifiedNativeAdView.findViewById(2131361863);
        textView.setText((CharSequence)"Billing Software POS - Retail & Restaurant System");
        textView2.setText((CharSequence)Html.fromHtml((String)"No. 1 Retail and Restaurant Billing App<br />Manage customer billing quickly & efficiently"));
        button.setVisibility(0);
        button.setText((CharSequence)"DOWNLOAD");
        RatingBar ratingBar = (RatingBar)unifiedNativeAdView.findViewById(2131361866);
        ratingBar.setRating(4.5f);
        ratingBar.setVisibility(0);
        unifiedNativeAdView.findViewById(2131362356).setVisibility(8);
        unifiedNativeAdView.findViewById(2131361867).setVisibility(8);
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)textView);
        arrayList.add((Object)button);
        button.setOnClickListener(new View.OnClickListener("&referrer=utm_source%3Dbprint%26utm_medium%3Dad"){
            final /* synthetic */ String val$referrer;
            {
                this.val$referrer = string2;
            }

            public void onClick(View view) {
                try {
                    Activity activity2 = activity;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("market://details?id=com.billing.system");
                    stringBuilder.append(this.val$referrer);
                    activity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String)stringBuilder.toString())));
                    return;
                }
                catch (ActivityNotFoundException activityNotFoundException) {
                    Activity activity3 = activity;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("https://play.google.com/store/apps/details?id=com.billing.system");
                    stringBuilder.append(this.val$referrer);
                    activity3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String)stringBuilder.toString())));
                    return;
                }
            }
        });
        imageView.setOnClickListener(new View.OnClickListener("&referrer=utm_source%3Dbprint%26utm_medium%3Dad"){
            final /* synthetic */ String val$referrer;
            {
                this.val$referrer = string2;
            }

            public void onClick(View view) {
                try {
                    Activity activity2 = activity;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("market://details?id=com.billing.system");
                    stringBuilder.append(this.val$referrer);
                    activity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String)stringBuilder.toString())));
                    return;
                }
                catch (ActivityNotFoundException activityNotFoundException) {
                    Activity activity3 = activity;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("https://play.google.com/store/apps/details?id=com.billing.system");
                    stringBuilder.append(this.val$referrer);
                    activity3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String)stringBuilder.toString())));
                    return;
                }
            }
        });
        textView.setOnClickListener(new View.OnClickListener("&referrer=utm_source%3Dbprint%26utm_medium%3Dad"){
            final /* synthetic */ String val$referrer;
            {
                this.val$referrer = string2;
            }

            public void onClick(View view) {
                try {
                    Activity activity2 = activity;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("market://details?id=com.billing.system");
                    stringBuilder.append(this.val$referrer);
                    activity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String)stringBuilder.toString())));
                    return;
                }
                catch (ActivityNotFoundException activityNotFoundException) {
                    Activity activity3 = activity;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("https://play.google.com/store/apps/details?id=com.billing.system");
                    stringBuilder.append(this.val$referrer);
                    activity3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String)stringBuilder.toString())));
                    return;
                }
            }
        });
    }

    public static void initAds(boolean bl) {
        if (!bl) {
            Advertisement.getPreferencesData();
        }
        Advertisement.setAdNetworkLimit(adFormatBanner, banneradnetlmt);
        Advertisement.setAdNetworkLimit(adFormatInerstitial, interadnetlmt);
        Advertisement.setAdNetworkLimit(adFormatNatMREC, natmrecadnetlmt);
        AdStatus adStatus = Advertisement.adStatus;
        if (adStatus != null) {
            adStatus.adsRefreshed(bl);
        }
    }

    private static void initSDKs() {
        AudienceNetworkAds.initialize((Context)activity);
        MobileAds.initialize((Context)activity, (String)"ca-app-pub-9404185335197855~5177998904");
        boolean bl = pref.getBoolean("privacy_personalization", false);
        if (Application.isGDPRUser()) {
            ConsentInformation consentInformation = ConsentInformation.getInstance((Context)activity);
            ConsentStatus consentStatus = bl ? ConsentStatus.PERSONALIZED : ConsentStatus.NON_PERSONALIZED;
            consentInformation.setConsentStatus(consentStatus);
        }
        if (Application.isGDPRUser()) {
            AppLovinPrivacySettings.setHasUserConsent(bl, (Context)activity);
        }
        AppLovinPrivacySettings.setIsAgeRestrictedUser(false, (Context)activity);
    }

    /*
     * Exception decompiling
     */
    public static void initialize(Activity var0, Context var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl17 : GETSTATIC : trying to set 1 previously set to 0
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

    public static boolean isInterstitialReady() {
        return initialized && (adbmobInterstitials.size() > 0 || facebookInterstitials.size() > 0 || applovinInterstitials.size() > 0);
    }

    public static void loadBannerAd(LinearLayout linearLayout) {
        SQLiteDatabase sQLiteDatabase = myDatabase;
        if (sQLiteDatabase == null) {
            return;
        }
        if (!sQLiteDatabase.isOpen()) {
            return;
        }
        String string2 = Advertisement.getRandomString(5);
        if (myBannerAd.length() > 5) {
            if (myBannerAd.contains((CharSequence)"#")) {
                for (String string3 : myBannerAd.split("#")) {
                    if (string3.length() <= 5) continue;
                    String string4 = string3.substring(0, 2);
                    String string5 = string3.substring(2);
                    ArrayList<MyBanner> arrayList = myBanners;
                    MyBanner myBanner = new MyBanner(string2, 0, string4, string5, 0L);
                    arrayList.add((Object)myBanner);
                }
            } else {
                String string6 = myBannerAd.substring(0, 2);
                String string7 = myBannerAd.substring(2);
                ArrayList<MyBanner> arrayList = myBanners;
                MyBanner myBanner = new MyBanner(string2, 0, string6, string7, 0L);
                arrayList.add((Object)myBanner);
            }
        }
        ArrayList<MyBanner> arrayList = myBanners;
        MyBanner myBanner = new MyBanner(string2, 0, shortCodeAdmob, defAdmbobBannerPlaceId, 0L);
        arrayList.add((Object)myBanner);
        Advertisement.loadMyBannerAd(string2, linearLayout);
    }

    public static void loadInterstitialAd(boolean bl) {
        if (userOnline || bl) {
            String string2 = Advertisement.getRandomString(5);
            if (myInterstitialAd.length() > 5) {
                if (myInterstitialAd.contains((CharSequence)"#")) {
                    for (String string3 : myInterstitialAd.split("#")) {
                        if (string3.length() <= 5) continue;
                        String string4 = string3.substring(0, 2);
                        String string5 = string3.substring(2);
                        ArrayList<MyInterstitials> arrayList = myInterstitials;
                        MyInterstitials myInterstitials = new MyInterstitials(string2, 0, string4, string5, 0L);
                        arrayList.add((Object)myInterstitials);
                    }
                } else {
                    String string6 = myInterstitialAd.substring(0, 2);
                    String string7 = myInterstitialAd.substring(2);
                    ArrayList<MyInterstitials> arrayList = myInterstitials;
                    MyInterstitials myInterstitials = new MyInterstitials(string2, 0, string6, string7, 0L);
                    arrayList.add((Object)myInterstitials);
                }
            }
            ArrayList<MyInterstitials> arrayList = myInterstitials;
            MyInterstitials myInterstitials = new MyInterstitials(string2, 0, shortCodeAdmob, defAdmbobInterstitialPlaceId, 0L);
            arrayList.add((Object)myInterstitials);
            Advertisement.loadMyInterstitialAd(string2);
        }
    }

    /*
     * Exception decompiling
     */
    private static void loadMyBannerAd(String var0, LinearLayout var1) {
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

    /*
     * Exception decompiling
     */
    private static void loadMyInterstitialAd(String var0) {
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

    /*
     * Exception decompiling
     */
    private static void loadMyNatMRECAd(String var0, LinearLayout var1) {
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

    public static void loadNatMRECAd(LinearLayout linearLayout) {
        int n2 = 5;
        String string2 = Advertisement.getRandomString(n2);
        if (myNatMRECAd.length() > n2) {
            boolean bl = myNatMRECAd.contains((CharSequence)"#");
            int n3 = 3;
            if (bl) {
                for (String string3 : myNatMRECAd.split("#")) {
                    if (string3.length() > n2) {
                        String string4 = string3.substring(0, 1);
                        String string5 = string3.substring(1, n3);
                        String string6 = string3.substring(n3);
                        if (MyHelper.isValueInteger(string4)) {
                            ArrayList<MyNatMREC> arrayList = myNatMRECS;
                            MyNatMREC myNatMREC = new MyNatMREC(string2, 0, Integer.parseInt((String)string4), string5, string6, 0L);
                            arrayList.add((Object)myNatMREC);
                        }
                    }
                    n2 = 5;
                    n3 = 3;
                }
            } else {
                String string7 = myNatMRECAd.substring(0, 1);
                String string8 = myNatMRECAd.substring(1, 3);
                String string9 = myNatMRECAd.substring(3);
                if (MyHelper.isValueInteger(string7)) {
                    ArrayList<MyNatMREC> arrayList = myNatMRECS;
                    MyNatMREC myNatMREC = new MyNatMREC(string2, 0, Integer.parseInt((String)string7), string8, string9, 0L);
                    arrayList.add((Object)myNatMREC);
                }
            }
        }
        ArrayList<MyNatMREC> arrayList = myNatMRECS;
        MyNatMREC myNatMREC = new MyNatMREC(string2, 0, 0, shortCodeAdmob, defAdmbobMRECPlaceId, 0L);
        arrayList.add((Object)myNatMREC);
        Advertisement.loadMyNatMRECAd(string2, linearLayout);
    }

    public static String random() {
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder(10);
        for (int i2 = 0; i2 < 10; ++i2) {
            stringBuilder.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(random.nextInt(62)));
        }
        return stringBuilder.toString();
    }

    public static void refreshAdsAtServer() {
        Object object;
        JSONObject jSONObject;
        block3 : {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("auth", (Object)"hTgs");
                object = Advertisement.getAdsSubmissionData();
                if (object != null) break block3;
                object = "";
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
                Advertisement.initAds(false);
                return;
            }
        }
        jSONObject.put("adsdata", object);
        jSONObject.put("country", (Object)pref.getString("country", ""));
        new Thread(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                String string2;
                JSONObject jSONObject4;
                block16 : {
                    JSONObject jSONObject2;
                    String string3 = pref.getString("adsjsontype", "0");
                    SharedPreferences sharedPreferences = pref;
                    string2 = "";
                    String string4 = sharedPreferences.getString("adsjson", string2);
                    if (string3 == null) {
                        string3 = "0";
                    }
                    if (string4 == null) {
                        string4 = string2;
                    }
                    String string5 = jSONObject.toString();
                    ServerConnection serverConnection = new ServerConnection();
                    if (string3.equals((Object)"1")) {
                        try {
                            JSONObject jSONObject3;
                            jSONObject2 = jSONObject3 = new JSONObject(string4);
                        }
                        catch (JSONException jSONException) {
                            jSONException.printStackTrace();
                            jSONObject2 = null;
                        }
                    } else {
                        jSONObject2 = serverConnection.connectPostJSON("https://www.matetech.in/myfiles/bprint/refreshmyadsv1.php", string5);
                    }
                    if (string3.equals((Object)"2") && jSONObject2 == null) {
                        try {
                            jSONObject4 = new JSONObject(string4);
                            break block16;
                        }
                        catch (JSONException jSONException) {
                            jSONException.printStackTrace();
                        }
                    }
                    jSONObject4 = jSONObject2;
                }
                if (jSONObject4 == null) {
                    AppLovinSdkUtils.runOnUiThread((Runnable)new 2(this));
                    return;
                }
                Advertisement.bannerShuffle = Advertisement.getJSONValue(jSONObject4, "bannershuffle", false);
                Advertisement.interShuffle = Advertisement.getJSONValue(jSONObject4, "intershuffle", false);
                Advertisement.natMRECShuffle = Advertisement.getJSONValue(jSONObject4, "natmrecshuffle", false);
                try {
                    String string6 = jSONObject4.has("banner") ? jSONObject4.getString("banner") : string2;
                    Advertisement.myBannerAd = string6;
                    String string7 = jSONObject4.has("interstitial") ? jSONObject4.getString("interstitial") : string2;
                    Advertisement.myInterstitialAd = string7;
                    if (jSONObject4.has("natmrec")) {
                        string2 = jSONObject4.getString("natmrec");
                    }
                    Advertisement.myNatMRECAd = string2;
                    boolean bl = jSONObject4.has("banneradnetlmt");
                    String string8 = "am1#fb1#al1";
                    String string9 = bl ? jSONObject4.getString("banneradnetlmt") : string8;
                    Advertisement.banneradnetlmt = string9;
                    String string10 = jSONObject4.has("interadnetlmt") ? jSONObject4.getString("interadnetlmt") : string8;
                    Advertisement.interadnetlmt = string10;
                    if (jSONObject4.has("natmrecadnetlmt")) {
                        string8 = jSONObject4.getString("natmrecadnetlmt");
                    }
                    Advertisement.natmrecadnetlmt = string8;
                    SharedPreferences.Editor editor = pref.edit();
                    editor.putBoolean("bannershuffle", Advertisement.bannerShuffle);
                    editor.putBoolean("intershuffle", Advertisement.interShuffle);
                    editor.putBoolean("natmrecshuffle", Advertisement.natMRECShuffle);
                    editor.putString("banneradnetlmt", Advertisement.banneradnetlmt);
                    editor.putString("interadnetlmt", Advertisement.interadnetlmt);
                    editor.putString("natmrecadnetlmt", Advertisement.natmrecadnetlmt);
                    editor.putString("bannerad", Advertisement.myBannerAd);
                    editor.putString("interad", Advertisement.myInterstitialAd);
                    editor.putString("natmrecad", Advertisement.myNatMRECAd);
                    editor.putLong("lastadsrefreshed", new Date().getTime());
                    editor.apply();
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                }
                boolean bl = Advertisement.getJSONValue(jSONObject4, "adsinfosubmit", false);
                if (bl) {
                    for (int i2 = 0; i2 < Advertisement.adsInfoSubmittedIds.size(); ++i2) {
                        SQLiteDatabase sQLiteDatabase = Advertisement.myDatabase;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("DELETE FROM adentries WHERE _id=");
                        stringBuilder.append(Advertisement.adsInfoSubmittedIds.get(i2));
                        sQLiteDatabase.execSQL(stringBuilder.toString());
                    }
                }
                AppLovinSdkUtils.runOnUiThread((Runnable)new 1(this));
            }
        }).start();
    }

    private static void requestAdmobAd(final String string2, int n2, final int n3, final String string3, final LinearLayout linearLayout) {
        Advertisement.LogRequestSent(string2, n2, shortCodeAdmob);
        int n4 = adFormatBanner;
        if (n2 == n4) {
            final com.google.android.gms.ads.AdView adView = new com.google.android.gms.ads.AdView((Context)activity);
            AdRequest adRequest = new AdRequest.Builder().build();
            Display display = activity.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getMetrics(displayMetrics);
            float f2 = Advertisement.activity.getResources().getDisplayMetrics().density;
            float f3 = (float)displayMetrics.widthPixels / f2;
            if (f3 >= 728.0f) {
                adView.setAdSize(AdSize.LEADERBOARD);
            } else if (f3 >= 468.0f) {
                adView.setAdSize(AdSize.FULL_BANNER);
            } else if (Application.isBannerSmall()) {
                adView.setAdSize(AdSize.BANNER);
            } else {
                adView.setAdSize(AdSize.LARGE_BANNER);
            }
            adView.setAdUnitId(string3);
            adView.loadAd(adRequest);
            com.google.android.gms.ads.AdListener adListener = new com.google.android.gms.ads.AdListener(){

                public void onAdClicked() {
                }

                public void onAdClosed() {
                }

                public void onAdFailedToLoad(int n2) {
                    Advertisement.loadMyBannerAd(string2, linearLayout);
                }

                public void onAdLeftApplication() {
                    Advertisement.LogAdClicked(Advertisement.adFormatBanner, n3, Advertisement.shortCodeAdmob, string3);
                }

                public void onAdLoaded() {
                    linearLayout.removeAllViews();
                    linearLayout.addView((View)adView);
                    Advertisement.LogAdMatchedRequest(Advertisement.adFormatBanner, 0, Advertisement.shortCodeAdmob, string3);
                }

                public void onAdOpened() {
                    Advertisement.LogAdImpression(Advertisement.adFormatBanner, 0, Advertisement.shortCodeAdmob, string3);
                }
            };
            adView.setAdListener(adListener);
            Advertisement.LogAdRequestested(adFormatBanner, n3, shortCodeAdmob, string3);
            return;
        }
        if (n2 == adFormatInerstitial) {
            final InterstitialAd interstitialAd = new InterstitialAd((Context)activity);
            interstitialAd.setAdUnitId(string3);
            interstitialAd.loadAd(new AdRequest.Builder().build());
            interstitialAd.setAdListener(new com.google.android.gms.ads.AdListener(){

                public void onAdClicked() {
                }

                public void onAdClosed() {
                }

                public void onAdFailedToLoad(int n2) {
                    Advertisement.loadMyInterstitialAd(string2);
                }

                public void onAdLeftApplication() {
                    Advertisement.LogAdClicked(Advertisement.adFormatInerstitial, n3, Advertisement.shortCodeAdmob, string3);
                }

                public void onAdLoaded() {
                    Advertisement.adbmobInterstitials.add((Object)new AdbmobInterstitials(string2, interstitialAd));
                    Advertisement.LogAdMatchedRequest(Advertisement.adFormatInerstitial, n3, Advertisement.shortCodeAdmob, string3);
                }

                public void onAdOpened() {
                    Advertisement.LogAdImpression(Advertisement.adFormatInerstitial, n3, Advertisement.shortCodeAdmob, string3);
                }
            });
            Advertisement.LogAdRequestested(adFormatInerstitial, n3, shortCodeAdmob, string3);
            return;
        }
        if (n2 == adFormatNatMREC) {
            if (n3 == n4) {
                final com.google.android.gms.ads.AdView adView = new com.google.android.gms.ads.AdView((Context)activity);
                AdRequest adRequest = new AdRequest.Builder().build();
                adView.setAdSize(AdSize.MEDIUM_RECTANGLE);
                adView.setAdUnitId(string3);
                adView.loadAd(adRequest);
                com.google.android.gms.ads.AdListener adListener = new com.google.android.gms.ads.AdListener(){

                    public void onAdClicked() {
                    }

                    public void onAdClosed() {
                    }

                    public void onAdFailedToLoad(int n2) {
                        Advertisement.loadMyNatMRECAd(string2, linearLayout);
                    }

                    public void onAdLeftApplication() {
                        Advertisement.LogAdClicked(Advertisement.adFormatNatMREC, n3, Advertisement.shortCodeAdmob, string3);
                    }

                    public void onAdLoaded() {
                        linearLayout.removeAllViews();
                        linearLayout.addView((View)adView);
                        Advertisement.LogAdMatchedRequest(Advertisement.adFormatNatMREC, n3, Advertisement.shortCodeAdmob, string3);
                    }

                    public void onAdOpened() {
                        Advertisement.LogAdImpression(Advertisement.adFormatNatMREC, n3, Advertisement.shortCodeAdmob, string3);
                    }
                };
                adView.setAdListener(adListener);
                Advertisement.LogAdRequestested(adFormatNatMREC, n3, shortCodeAdmob, string3);
                return;
            }
            if (n3 == adFormatNative) {
                String string4 = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("admob native");
                stringBuilder.append(n2);
                stringBuilder.append(" ");
                stringBuilder.append(string3);
                Log.v((String)string4, (String)stringBuilder.toString());
                new AdLoader.Builder((Context)activity, string3).forUnifiedNativeAd(new UnifiedNativeAd.OnUnifiedNativeAdLoadedListener(){

                    public void onUnifiedNativeAdLoaded(UnifiedNativeAd unifiedNativeAd) {
                        Advertisement.assignNativeAdmob(unifiedNativeAd, string2, string3, linearLayout);
                        Advertisement.LogAdMatchedRequest(Advertisement.adFormatNatMREC, Advertisement.adFormatNative, Advertisement.shortCodeAdmob, string3);
                    }
                }).withAdListener(new com.google.android.gms.ads.AdListener(){

                    public void onAdFailedToLoad(int n2) {
                        String string22 = Advertisement.TAG;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("admob failed native ");
                        stringBuilder.append(n2);
                        Log.v((String)string22, (String)stringBuilder.toString());
                        Advertisement.loadMyNatMRECAd(string2, linearLayout);
                    }
                }).withNativeAdOptions(new NativeAdOptions.Builder().build()).build().loadAd(new AdRequest.Builder().build());
                Advertisement.LogAdRequestested(adFormatNatMREC, n3, shortCodeAdmob, string3);
            }
        }
    }

    private static void requestApplovinAd(final String string2, int n2, final int n3, final String string3, final LinearLayout linearLayout) {
        String string4 = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Applovin ");
        stringBuilder.append(n2);
        stringBuilder.append(" ");
        stringBuilder.append(string3);
        Log.v((String)string4, (String)stringBuilder.toString());
        Advertisement.LogRequestSent(string2, n2, shortCodeApplovin);
        if (n2 == adFormatInerstitial) {
            AppLovinSdk.getInstance(contextInterstitial).getAdService().loadNextAdForZoneId(string3, new AppLovinAdLoadListener(){

                @Override
                public void adReceived(AppLovinAd appLovinAd) {
                    Log.v((String)Advertisement.TAG, (String)"al inter loaded");
                    Advertisement.applovinInterstitials.add((Object)new ApplovinInterstitials(string2, string3, appLovinAd));
                    Advertisement.LogAdMatchedRequest(Advertisement.adFormatInerstitial, n3, Advertisement.shortCodeApplovin, string3);
                }

                @Override
                public void failedToReceiveAd(int n2) {
                    Log.v((String)Advertisement.TAG, (String)"al inter failed");
                    Advertisement.loadMyInterstitialAd(string2);
                }
            });
            Advertisement.LogAdRequestested(adFormatInerstitial, n3, shortCodeApplovin, string3);
            return;
        }
        if (n2 == adFormatBanner) {
            final AppLovinAdView appLovinAdView = isItTablet ? new AppLovinAdView(AppLovinAdSize.LEADER, string3, contextInterstitial) : (Application.isBannerSmall() ? new AppLovinAdView(AppLovinAdSize.BANNER, string3, contextInterstitial) : new AppLovinAdView(AppLovinAdSize.LEADER, string3, contextInterstitial));
            appLovinAdView.loadNextAd();
            AppLovinAdLoadListener appLovinAdLoadListener = new AppLovinAdLoadListener(){

                @Override
                public void adReceived(AppLovinAd appLovinAd) {
                    Log.v((String)Advertisement.TAG, (String)"reqalad receive");
                    linearLayout.removeAllViews();
                    try {
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(AppLovinSdkUtils.dpToPx(Advertisement.contextInterstitial, -1), AppLovinSdkUtils.dpToPx(Advertisement.contextInterstitial, AppLovinAdSize.BANNER.getHeight()));
                        linearLayout.addView((View)appLovinAdView, layoutParams);
                    }
                    catch (IllegalStateException illegalStateException) {}
                    Advertisement.LogAdMatchedRequest(Advertisement.adFormatBanner, n3, Advertisement.shortCodeApplovin, string3);
                }

                @Override
                public void failedToReceiveAd(int n2) {
                    Advertisement.loadMyBannerAd(string2, linearLayout);
                }
            };
            appLovinAdView.setAdLoadListener(appLovinAdLoadListener);
            appLovinAdView.setAdDisplayListener(new AppLovinAdDisplayListener(){

                @Override
                public void adDisplayed(AppLovinAd appLovinAd) {
                    Advertisement.LogAdImpression(Advertisement.adFormatBanner, n3, Advertisement.shortCodeApplovin, string3);
                }

                @Override
                public void adHidden(AppLovinAd appLovinAd) {
                }
            });
            appLovinAdView.setAdClickListener(new AppLovinAdClickListener(){

                @Override
                public void adClicked(AppLovinAd appLovinAd) {
                    Advertisement.LogAdClicked(Advertisement.adFormatBanner, n3, Advertisement.shortCodeApplovin, string3);
                }
            });
            Advertisement.LogAdRequestested(adFormatBanner, n3, shortCodeApplovin, string3);
            return;
        }
        if (n2 == adFormatNatMREC) {
            Advertisement.loadMyNatMRECAd(string2, linearLayout);
        }
    }

    private static void requestFacebookAd(final String string2, int n2, final int n3, final String string3, final LinearLayout linearLayout) {
        String string4 = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Facebook ");
        stringBuilder.append(n2);
        stringBuilder.append(" ");
        stringBuilder.append(n3);
        stringBuilder.append(" ");
        stringBuilder.append(string3);
        Log.v((String)string4, (String)stringBuilder.toString());
        AdSettings.addTestDevice((String)"48a8edcc-b1a9-4642-ac93-8e103206513f");
        Advertisement.LogRequestSent(string2, n2, shortCodeFacebook);
        if (n2 == adFormatBanner) {
            Context context = contextInterstitial;
            String string5 = string3.replace((CharSequence)"h4sFw8Uj", (CharSequence)"#");
            com.facebook.ads.AdSize adSize = Application.isBannerSmall() ? com.facebook.ads.AdSize.BANNER_HEIGHT_50 : com.facebook.ads.AdSize.BANNER_HEIGHT_90;
            final AdView adView = new AdView(context, string5, adSize);
            AdListener adListener = new AdListener(){

                public void onAdClicked(Ad ad) {
                    Advertisement.LogAdClicked(Advertisement.adFormatBanner, n3, Advertisement.shortCodeFacebook, string3);
                }

                public void onAdLoaded(Ad ad) {
                    linearLayout.removeAllViews();
                    linearLayout.addView((View)adView);
                    Advertisement.LogAdMatchedRequest(Advertisement.adFormatBanner, n3, Advertisement.shortCodeFacebook, string3);
                }

                public void onError(Ad ad, AdError adError) {
                    Advertisement.loadMyBannerAd(string2, linearLayout);
                }

                public void onLoggingImpression(Ad ad) {
                    Advertisement.LogAdImpression(Advertisement.adFormatBanner, n3, Advertisement.shortCodeFacebook, string3);
                }
            };
            adView.setAdListener(adListener);
            adView.loadAd();
            Advertisement.LogAdRequestested(adFormatBanner, n3, shortCodeFacebook, string3);
            return;
        }
        if (n2 == adFormatInerstitial) {
            Log.e((String)TAG, (String)"fb Interstitial ad requested.");
            final com.facebook.ads.InterstitialAd interstitialAd = new com.facebook.ads.InterstitialAd(contextInterstitial, string3.replace((CharSequence)"h4sFw8Uj", (CharSequence)"#"));
            interstitialAd.setAdListener(new InterstitialAdListener(){

                public void onAdClicked(Ad ad) {
                    Log.d((String)Advertisement.TAG, (String)"Interstitial ad clicked!");
                    Advertisement.LogAdClicked(Advertisement.adFormatInerstitial, n3, Advertisement.shortCodeFacebook, string3);
                }

                public void onAdLoaded(Ad ad) {
                    Log.d((String)Advertisement.TAG, (String)"fb Interstitial ad is loaded and ready to be displayed!");
                    Advertisement.facebookInterstitials.add((Object)new FacebookInterstitials(string2, interstitialAd));
                    Advertisement.LogAdMatchedRequest(Advertisement.adFormatInerstitial, n3, Advertisement.shortCodeFacebook, string3);
                }

                public void onError(Ad ad, AdError adError) {
                    String string22 = Advertisement.TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("fb Interstitial ad failed to load: ");
                    stringBuilder.append(adError.getErrorMessage());
                    Log.e((String)string22, (String)stringBuilder.toString());
                    Advertisement.loadMyInterstitialAd(string2);
                }

                public void onInterstitialDismissed(Ad ad) {
                    Log.e((String)Advertisement.TAG, (String)"fb Interstitial ad dismissed.");
                }

                public void onInterstitialDisplayed(Ad ad) {
                    Log.e((String)Advertisement.TAG, (String)"fb Interstitial ad displayed.");
                    Advertisement.LogAdImpression(Advertisement.adFormatInerstitial, n3, Advertisement.shortCodeFacebook, string3);
                }

                public void onLoggingImpression(Ad ad) {
                    Log.d((String)Advertisement.TAG, (String)"Interstitial ad impression logged!");
                }
            });
            interstitialAd.loadAd();
            Advertisement.LogAdRequestested(adFormatInerstitial, n3, shortCodeFacebook, string3);
            return;
        }
        if (n2 == adFormatNatMREC) {
            if (n3 == adFormatMREC) {
                String string6 = TAG;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("fb mrec ");
                stringBuilder2.append(string3.replace((CharSequence)"h4sFw8Uj", (CharSequence)"#"));
                Log.v((String)string6, (String)stringBuilder2.toString());
                final AdView adView = new AdView(contextInterstitial, string3.replace((CharSequence)"h4sFw8Uj", (CharSequence)"#"), com.facebook.ads.AdSize.RECTANGLE_HEIGHT_250);
                adView.setLayoutParams(new ViewGroup.LayoutParams((int)(0.5f + 300.0f * Advertisement.contextInterstitial.getResources().getDisplayMetrics().density), -2));
                AdListener adListener = new AdListener(){

                    public void onAdClicked(Ad ad) {
                        Advertisement.LogAdClicked(Advertisement.adFormatNatMREC, n3, Advertisement.shortCodeFacebook, string3);
                    }

                    public void onAdLoaded(Ad ad) {
                        Log.v((String)Advertisement.TAG, (String)"fb banner loaded");
                        linearLayout.removeAllViews();
                        linearLayout.addView((View)adView);
                        Advertisement.LogAdMatchedRequest(Advertisement.adFormatNatMREC, n3, Advertisement.shortCodeFacebook, string3);
                    }

                    public void onError(Ad ad, AdError adError) {
                        String string22 = Advertisement.TAG;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("fb banner failed ");
                        stringBuilder.append(adError.getErrorCode());
                        Log.v((String)string22, (String)stringBuilder.toString());
                        Advertisement.loadMyNatMRECAd(string2, linearLayout);
                    }

                    public void onLoggingImpression(Ad ad) {
                        Advertisement.LogAdImpression(Advertisement.adFormatNatMREC, n3, Advertisement.shortCodeFacebook, string3);
                    }
                };
                adView.setAdListener(adListener);
                adView.loadAd();
                Advertisement.LogAdRequestested(adFormatNatMREC, n3, shortCodeFacebook, string3);
                return;
            }
            if (n3 == adFormatNative) {
                final NativeAd nativeAd = new NativeAd((Context)activity, string3.replace((CharSequence)"h4sFw8Uj", (CharSequence)"#"));
                NativeAdListener nativeAdListener = new NativeAdListener(){

                    public void onAdClicked(Ad ad) {
                        Log.d((String)Advertisement.TAG, (String)"Native ad clicked!");
                        Advertisement.LogAdClicked(Advertisement.adFormatNatMREC, n3, Advertisement.shortCodeFacebook, string3);
                    }

                    public void onAdLoaded(Ad ad) {
                        Log.d((String)Advertisement.TAG, (String)"Native ad is loaded and ready to be displayed!");
                        Advertisement.assignNativeFacebook(nativeAd, string2, string3, linearLayout);
                        Advertisement.LogAdMatchedRequest(Advertisement.adFormatNatMREC, Advertisement.adFormatNative, Advertisement.shortCodeFacebook, string3);
                    }

                    public void onError(Ad ad, AdError adError) {
                        String string22 = Advertisement.TAG;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Native ad failed to load: ");
                        stringBuilder.append(adError.getErrorMessage());
                        Log.e((String)string22, (String)stringBuilder.toString());
                        Advertisement.loadMyNatMRECAd(string2, linearLayout);
                    }

                    public void onLoggingImpression(Ad ad) {
                        Log.d((String)Advertisement.TAG, (String)"Native ad impression logged!");
                        Advertisement.LogAdImpression(Advertisement.adFormatNatMREC, n3, Advertisement.shortCodeFacebook, string3);
                    }

                    public void onMediaDownloaded(Ad ad) {
                        Log.e((String)Advertisement.TAG, (String)"Native ad finished downloading all assets.");
                    }
                };
                nativeAd.setAdListener(nativeAdListener);
                nativeAd.loadAd();
                Advertisement.LogAdRequestested(adFormatNatMREC, n3, shortCodeFacebook, string3);
            }
        }
    }

    private static boolean requestWithinLimit(String string2, String string3, int n2) {
        int n3;
        block9 : {
            for (int i2 = 0; i2 < requestsSents.size(); ++i2) {
                String string4 = ((RequestsSent)requestsSents.get(i2)).requestId;
                String string5 = ((RequestsSent)requestsSents.get(i2)).adCode;
                int n4 = ((RequestsSent)requestsSents.get(i2)).format;
                if (!string4.equals((Object)string2) || !string3.equals((Object)string5) || n2 != n4) continue;
                n3 = ((RequestsSent)requestsSents.get(i2)).count;
                break block9;
            }
            n3 = 0;
        }
        if (n2 == adFormatBanner && string3.equals((Object)shortCodeAdmob) && n3 < bannerAmAdsLimit) {
            return true;
        }
        if (n2 == adFormatBanner && string3.equals((Object)shortCodeFacebook) && n3 < bannerFbAdsLimit) {
            return true;
        }
        if (n2 == adFormatBanner && string3.equals((Object)shortCodeApplovin) && n3 < bannerAlAdsLimit) {
            return true;
        }
        if (n2 == adFormatInerstitial && string3.equals((Object)shortCodeAdmob) && n3 < interAmAdsLimit) {
            return true;
        }
        if (n2 == adFormatInerstitial && string3.equals((Object)shortCodeFacebook) && n3 < interFbAdsLimit) {
            return true;
        }
        if (n2 == adFormatInerstitial && string3.equals((Object)shortCodeApplovin) && n3 < interAlAdsLimit) {
            return true;
        }
        if (n2 == adFormatNatMREC && string3.equals((Object)shortCodeAdmob) && n3 < natMRECAmAdsLimit) {
            return true;
        }
        if (n2 == adFormatNatMREC && string3.equals((Object)shortCodeFacebook) && n3 < natMRECFbAdsLimit) {
            return true;
        }
        return n2 == adFormatNatMREC && string3.equals((Object)shortCodeApplovin) && n3 < natMRECAlAdsLimit;
    }

    private static void setAdNetworkLimit(int n2, String string2) {
        if (string2 == null) {
            string2 = "";
        }
        if (string2.contains((CharSequence)"#")) {
            for (String string3 : string2.split("#")) {
                String string4 = string3.substring(0, 2);
                String string5 = string3.substring(2);
                if (!MyHelper.isValueInteger(string5)) continue;
                int n3 = Integer.parseInt((String)string5);
                if (string4.equals((Object)shortCodeAdmob)) {
                    if (n2 == adFormatBanner) {
                        bannerAmAdsLimit = n3;
                        continue;
                    }
                    if (n2 == adFormatInerstitial) {
                        interAmAdsLimit = n3;
                        continue;
                    }
                    if (n2 != adFormatNatMREC) continue;
                    natMRECAmAdsLimit = n3;
                    continue;
                }
                if (string4.equals((Object)shortCodeFacebook)) {
                    if (n2 == adFormatBanner) {
                        bannerFbAdsLimit = n3;
                        continue;
                    }
                    if (n2 == adFormatInerstitial) {
                        interFbAdsLimit = n3;
                        continue;
                    }
                    if (n2 != adFormatNatMREC) continue;
                    natMRECFbAdsLimit = n3;
                    continue;
                }
                if (!string4.equals((Object)shortCodeApplovin)) continue;
                if (n2 == adFormatBanner) {
                    bannerAlAdsLimit = n3;
                    continue;
                }
                if (n2 == adFormatInerstitial) {
                    interAlAdsLimit = n3;
                    continue;
                }
                if (n2 != adFormatNatMREC) continue;
                natMRECAlAdsLimit = n3;
            }
        }
    }

    private static void setLoadingInterstitial() {
        boolean bl = adbmobInterstitials.size() > 0 || facebookInterstitials.size() > 0 || applovinInterstitials.size() > 0;
        if (!bl) {
            long l2;
            long l3 = pref.getLong("lastmaininteradshown", 0L);
            if (l3 == 0L) {
                Advertisement.loadInterstitialAd(false);
                return;
            }
            long l4 = new Date().getTime() - l3;
            if (l4 > (l2 = (long)(1000 * Application.getInterstitialGap()))) {
                Advertisement.loadInterstitialAd(false);
                return;
            }
            new Handler().postDelayed(new Runnable(){

                public void run() {
                    Advertisement.loadInterstitialAd(false);
                }
            }, l2);
        }
    }

    private static void setToday() {
        Calendar calendar = Calendar.getInstance();
        int n2 = calendar.get(5);
        int n3 = 1 + calendar.get(2);
        int n4 = calendar.get(1);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n4);
        stringBuilder.append("-");
        stringBuilder.append(MyHelper.getTwoDigitsNo(n3));
        stringBuilder.append("-");
        stringBuilder.append(MyHelper.getTwoDigitsNo(n2));
        today = stringBuilder.toString();
    }

    public static void setUserOnline(boolean bl) {
        userOnline = bl;
    }

    public static void showInterstitialAd(boolean bl) {
        int n2;
        AppLovinAd appLovinAd;
        if (adbmobInterstitials == null) {
            adbmobInterstitials = new ArrayList();
        }
        if (facebookInterstitials == null) {
            facebookInterstitials = new ArrayList();
        }
        if (applovinInterstitials == null) {
            applovinInterstitials = new ArrayList();
        }
        if (adbmobInterstitials.size() > 0) {
            int n3 = -1 + adbmobInterstitials.size();
            InterstitialAd interstitialAd = ((AdbmobInterstitials)adbmobInterstitials.get(n3)).amInterstitialAd;
            if (interstitialAd.isLoaded()) {
                interstitialAd.show();
                adbmobInterstitials.remove(n3);
                pref.edit().putLong("lastmaininteradshown", new Date().getTime()).apply();
            }
            if (bl) {
                Advertisement.setLoadingInterstitial();
                return;
            }
        } else if (facebookInterstitials.size() > 0) {
            int n4 = -1 + facebookInterstitials.size();
            com.facebook.ads.InterstitialAd interstitialAd = ((FacebookInterstitials)facebookInterstitials.get(n4)).fbInterstitialAd;
            if (interstitialAd.isAdLoaded()) {
                interstitialAd.show();
                facebookInterstitials.remove(n4);
                pref.edit().putLong("lastmaininteradshown", new Date().getTime()).apply();
            }
            if (bl) {
                Advertisement.setLoadingInterstitial();
                return;
            }
        } else if (applovinInterstitials.size() > 0 && (appLovinAd = ((ApplovinInterstitials)applovinInterstitials.get(n2 = -1 + applovinInterstitials.size())).alInterstitial) != null) {
            final String string2 = ((ApplovinInterstitials)applovinInterstitials.get(n2)).placementId;
            AppLovinInterstitialAdDialog appLovinInterstitialAdDialog = AppLovinInterstitialAd.create(AppLovinSdk.getInstance(contextInterstitial), contextInterstitial);
            appLovinInterstitialAdDialog.showAndRender(appLovinAd);
            appLovinInterstitialAdDialog.setAdDisplayListener(new AppLovinAdDisplayListener(){

                @Override
                public void adDisplayed(AppLovinAd appLovinAd) {
                    Advertisement.LogAdImpression(Advertisement.adFormatInerstitial, 0, Advertisement.shortCodeApplovin, string2);
                }

                @Override
                public void adHidden(AppLovinAd appLovinAd) {
                }
            });
            appLovinInterstitialAdDialog.setAdClickListener(new AppLovinAdClickListener(){

                @Override
                public void adClicked(AppLovinAd appLovinAd) {
                    Advertisement.LogAdClicked(Advertisement.adFormatInerstitial, 0, Advertisement.shortCodeApplovin, string2);
                }
            });
            applovinInterstitials.remove(n2);
            pref.edit().putLong("lastmaininteradshown", new Date().getTime()).apply();
            if (bl) {
                Advertisement.setLoadingInterstitial();
            }
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
    }

    private static class AdbmobInterstitials {
        private InterstitialAd amInterstitialAd;
        private String requestId;

        private AdbmobInterstitials(String string2, InterstitialAd interstitialAd) {
            this.requestId = string2;
            this.amInterstitialAd = interstitialAd;
        }
    }

    public static class AdsSubmission {
        private String adCode;
        private int clicks;
        private String date_created;
        private int format;
        private int impressions;
        private int matchedrequests;
        private String placeid;
        private int requestssent;
        private int subFormat;

        private AdsSubmission(int n2, int n3, String string2, String string3, int n4, int n5, int n6, int n7, String string4) {
            this.format = n2;
            this.subFormat = n3;
            this.placeid = string3;
            this.adCode = string2;
            this.requestssent = n4;
            this.matchedrequests = n5;
            this.impressions = n6;
            this.clicks = n7;
            this.date_created = string4;
        }
    }

    public static class ApplovinInterstitials {
        private AppLovinAd alInterstitial;
        private String placementId;
        private String requestId;

        public ApplovinInterstitials(String string2, String string3, AppLovinAd appLovinAd) {
            this.requestId = string2;
            this.placementId = string3;
            this.alInterstitial = appLovinAd;
        }
    }

    private static class FacebookInterstitials {
        private com.facebook.ads.InterstitialAd fbInterstitialAd;
        private String requestId;

        private FacebookInterstitials(String string2, com.facebook.ads.InterstitialAd interstitialAd) {
            this.requestId = string2;
            this.fbInterstitialAd = interstitialAd;
        }
    }

    public static class MyBanner {
        private String adCode;
        private long dbid;
        private String placeid;
        private String requestId;
        private int status;

        public MyBanner(String string2, int n2, String string3, String string4, long l2) {
            this.requestId = string2;
            this.adCode = string3;
            this.status = n2;
            this.placeid = string4;
            this.dbid = l2;
        }

        static /* synthetic */ long access$1000(MyBanner myBanner) {
            return myBanner.dbid;
        }

        static /* synthetic */ int access$600(MyBanner myBanner) {
            return myBanner.status;
        }

        static /* synthetic */ String access$700(MyBanner myBanner) {
            return myBanner.requestId;
        }

        static /* synthetic */ String access$800(MyBanner myBanner) {
            return myBanner.adCode;
        }

        static /* synthetic */ String access$900(MyBanner myBanner) {
            return myBanner.placeid;
        }
    }

    public static class MyInterstitials {
        private String adCode;
        private long dbid;
        private String placeid;
        private String requestId;
        private int status;

        public MyInterstitials(String string2, int n2, String string3, String string4, long l2) {
            this.requestId = string2;
            this.adCode = string3;
            this.status = n2;
            this.placeid = string4;
            this.dbid = l2;
        }

        static /* synthetic */ int access$1100(MyInterstitials myInterstitials) {
            return myInterstitials.status;
        }

        static /* synthetic */ String access$1200(MyInterstitials myInterstitials) {
            return myInterstitials.requestId;
        }

        static /* synthetic */ String access$1300(MyInterstitials myInterstitials) {
            return myInterstitials.adCode;
        }

        static /* synthetic */ String access$1400(MyInterstitials myInterstitials) {
            return myInterstitials.placeid;
        }

        static /* synthetic */ long access$1500(MyInterstitials myInterstitials) {
            return myInterstitials.dbid;
        }
    }

    public static class MyNatMREC {
        private String adCode;
        private long dbid;
        private String placeid;
        private String requestId;
        private int status;
        private int subformat;

        public MyNatMREC(String string2, int n2, int n3, String string3, String string4, long l2) {
            this.requestId = string2;
            this.subformat = n3;
            this.adCode = string3;
            this.status = n2;
            this.placeid = string4;
            this.dbid = l2;
        }

        static /* synthetic */ int access$1600(MyNatMREC myNatMREC) {
            return myNatMREC.status;
        }

        static /* synthetic */ String access$1700(MyNatMREC myNatMREC) {
            return myNatMREC.requestId;
        }

        static /* synthetic */ int access$1800(MyNatMREC myNatMREC) {
            return myNatMREC.subformat;
        }

        static /* synthetic */ String access$1900(MyNatMREC myNatMREC) {
            return myNatMREC.adCode;
        }

        static /* synthetic */ String access$2000(MyNatMREC myNatMREC) {
            return myNatMREC.placeid;
        }

        static /* synthetic */ long access$2100(MyNatMREC myNatMREC) {
            return myNatMREC.dbid;
        }
    }

    public static class RequestsSent {
        private String adCode;
        private int count;
        private int format;
        private String requestId;

        public RequestsSent(String string2, int n2, String string3, int n3) {
            this.requestId = string2;
            this.format = n2;
            this.adCode = string3;
            this.count = n3;
        }
    }

}

