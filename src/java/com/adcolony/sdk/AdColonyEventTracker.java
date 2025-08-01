/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.k
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.TimeZone
 *  org.json.JSONException
 */
package com.adcolony.sdk;

import com.adcolony.sdk.a;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import org.json.JSONException;

public class AdColonyEventTracker {
    public static final String CUSTOM_EVENT_1 = "ADCT_CUSTOM_EVENT_1";
    public static final String CUSTOM_EVENT_2 = "ADCT_CUSTOM_EVENT_2";
    public static final String CUSTOM_EVENT_3 = "ADCT_CUSTOM_EVENT_3";
    public static final String CUSTOM_EVENT_4 = "ADCT_CUSTOM_EVENT_4";
    public static final String CUSTOM_EVENT_5 = "ADCT_CUSTOM_EVENT_5";
    public static final String LOGIN_DEFAULT = "ADCT_DEFAULT_LOGIN";
    public static final String LOGIN_FACEBOOK = "ADCT_FACEBOOK_LOGIN";
    public static final String LOGIN_GOOGLE = "ADCT_GOOGLE_LOGIN";
    public static final String LOGIN_LINKEDIN = "ADCT_LINKEDIN_LOGIN";
    public static final String LOGIN_OPENID = "ADCT_OPENID_LOGIN";
    public static final String LOGIN_TWITTER = "ADCT_TWITTER_LOGIN";
    public static final String REGISTRATION_CUSTOM = "ADCT_CUSTOM_REGISTRATION";
    public static final String REGISTRATION_DEFAULT = "ADCT_DEFAULT_REGISTRATION";
    public static final String REGISTRATION_FACEBOOK = "ADCT_FACEBOOK_REGISTRATION";
    public static final String REGISTRATION_GOOGLE = "ADCT_GOOGLE_REGISTRATION";
    public static final String REGISTRATION_LINKEDIN = "ADCT_LINKEDIN_REGISTRATION";
    public static final String REGISTRATION_OPENID = "ADCT_OPENID_REGISTRATION";
    public static final String REGISTRATION_TWITTER = "ADCT_TWITTER_REGISTRATION";
    public static final String SOCIAL_SHARING_CUSTOM = "ADCT_CUSTOM_SHARING";
    public static final String SOCIAL_SHARING_FACEBOOK = "ADCT_FACEBOOK_SHARING";
    public static final String SOCIAL_SHARING_FLICKR = "ADCT_FLICKR_SHARING";
    public static final String SOCIAL_SHARING_FOURSQUARE = "ADCT_FOURSQUARE_SHARING";
    public static final String SOCIAL_SHARING_GOOGLE = "ADCT_GOOGLE_SHARING";
    public static final String SOCIAL_SHARING_INSTAGRAM = "ADCT_INSTAGRAM_SHARING";
    public static final String SOCIAL_SHARING_LINKEDIN = "ADCT_LINKEDIN_SHARING";
    public static final String SOCIAL_SHARING_PINTEREST = "ADCT_PINTEREST_SHARING";
    public static final String SOCIAL_SHARING_SNAPCHAT = "ADCT_SNAPCHAT_SHARING";
    public static final String SOCIAL_SHARING_TUMBLR = "ADCT_TUMBLR_SHARING";
    public static final String SOCIAL_SHARING_TWITTER = "ADCT_TWITTER_SHARING";
    public static final String SOCIAL_SHARING_VIMEO = "ADCT_VIMEO_SHARING";
    public static final String SOCIAL_SHARING_VINE = "ADCT_VINE_SHARING";
    public static final String SOCIAL_SHARING_YOUTUBE = "ADCT_YOUTUBE_SHARING";
    private static final List<f1> a = Collections.synchronizedList((List)new ArrayList());

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static void a(f1 f12) {
        List<f1> list;
        List<f1> list2 = list = a;
        synchronized (list2) {
            if (200 > list.size()) {
                list.add((Object)f12);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static boolean a() {
        List<f1> list;
        List<f1> list2 = list = a;
        synchronized (list2) {
            if (list.size() == 0) return false;
            return true;
        }
    }

    private static boolean a(String string, String string2) {
        if (string != null && string.length() > 512) {
            new e0.a().a("Description of event ").a(string2).a(" must be less").a(" than 512 characters").a(e0.h);
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static void b() {
        k k2 = a.b();
        if (!k2.v().equals((Object)"") && k2.I()) {
            List<f1> list;
            List<f1> list2 = list = a;
            synchronized (list2) {
                Iterator iterator = list.iterator();
                do {
                    if (!iterator.hasNext()) {
                        a.clear();
                        return;
                    }
                    AdColonyEventTracker.b((f1)iterator.next());
                } while (true);
            }
        }
    }

    private static void b(f1 f12) {
        k k2 = a.b();
        if (!k2.v().equals((Object)"") && k2.I()) {
            AdColonyEventTracker.c(f12);
            new h0("AdColony.log_event", 1, f12).c();
            return;
        }
        AdColonyEventTracker.a(f12);
    }

    private static void c(f1 f12) {
        f1 f13 = c0.f(f12, "payload");
        if (l.H) {
            c0.a(f13, "api_key", "bb2cf0647ba654d7228dd3f9405bbc6a");
        } else {
            c0.a(f13, "api_key", a.b().v());
        }
        try {
            f12.r("payload");
            f12.a("payload", f13);
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }

    private static void d(f1 f12) {
        c0.a(f12, "timezone", TimeZone.getDefault().getID());
        c0.a(f12, "action_time", String.valueOf((int)Math.round((float)(System.currentTimeMillis() / 1000L))));
    }

    public static void logAchievementUnlocked(String string) {
        if (AdColonyEventTracker.a(string, "logAchievementUnlocked")) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"description", (Object)string);
        AdColonyEventTracker.logEvent("achievement_unlocked", (HashMap<String, String>)hashMap);
    }

    public static void logActivated() {
        AdColonyEventTracker.logEvent("activated");
    }

    public static void logAdImpression() {
        AdColonyEventTracker.logEvent("ad_impression");
    }

    public static void logAddToCart(String string) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"item_id", (Object)string);
        AdColonyEventTracker.logEvent("add_to_cart", (HashMap<String, String>)hashMap);
    }

    public static void logAddToWishlist(String string) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"item_id", (Object)string);
        AdColonyEventTracker.logEvent("add_to_wishlist", (HashMap<String, String>)hashMap);
    }

    public static void logAppOpen() {
        AdColonyEventTracker.logEvent("app_open");
    }

    public static void logAppRated() {
        AdColonyEventTracker.logEvent("app_rated");
    }

    public static void logCheckoutInitiated() {
        AdColonyEventTracker.logEvent("checkout_initiated");
    }

    public static void logContentView(String string, String string2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"content_id", (Object)string);
        hashMap.put((Object)"content_type", (Object)string2);
        AdColonyEventTracker.logEvent("content_view", (HashMap<String, String>)hashMap);
    }

    public static void logCreditsSpent(String string, Integer n2, Double d2, String string2) {
        if (string2 != null && string2.length() != 3) {
            new e0.a().a("Event logCreditsSpentWithName currency code is specified, but a three-letter ISO 4217 code, (e.g.: 'USD'). Event will not be sent.").a(e0.h);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"name", (Object)string);
        hashMap.put((Object)"quantity", (Object)String.valueOf((Object)n2));
        hashMap.put((Object)"value", (Object)String.valueOf((Object)d2));
        hashMap.put((Object)"currency_code", (Object)string2);
        AdColonyEventTracker.logEvent("credits_spent", (HashMap<String, String>)hashMap);
    }

    public static void logCustomEvent(String string, String string2) {
        if (AdColonyEventTracker.a(string2, "logCustomEvent")) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"event", (Object)string);
        hashMap.put((Object)"description", (Object)string2);
        AdColonyEventTracker.logEvent("custom_event", (HashMap<String, String>)hashMap);
    }

    public static void logEvent(String string) {
        AdColonyEventTracker.logEvent(string, null);
    }

    public static void logEvent(String string, HashMap<String, String> hashMap) {
        f1 f12 = c0.b();
        c0.a(f12, "event_name", string);
        f1 f13 = c0.b();
        if (hashMap != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() == null || ((String)entry.getValue()).equals((Object)"null")) continue;
                c0.a(f13, (String)entry.getKey(), (String)entry.getValue());
            }
        }
        AdColonyEventTracker.d(f13);
        c0.a(f12, "payload", f13);
        AdColonyEventTracker.b(f12);
    }

    public static void logInvite() {
        AdColonyEventTracker.logEvent("invite");
    }

    public static void logLevelAchieved(Integer n2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"level_achieved", (Object)String.valueOf((Object)n2));
        AdColonyEventTracker.logEvent("level_achieved", (HashMap<String, String>)hashMap);
    }

    public static void logLogin(String string) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"method", (Object)string);
        AdColonyEventTracker.logEvent("login", (HashMap<String, String>)hashMap);
    }

    public static void logPaymentInfoAdded() {
        AdColonyEventTracker.logEvent("payment_info_added");
    }

    public static void logRegistrationCompleted(String string, String string2) {
        if (AdColonyEventTracker.a(string2, "logRegistrationCompleted")) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"method", (Object)string);
        hashMap.put((Object)"description", (Object)string2);
        AdColonyEventTracker.logEvent("registration_completed", (HashMap<String, String>)hashMap);
    }

    public static void logReservation() {
        AdColonyEventTracker.logEvent("reservation");
    }

    public static void logSearch(String string) {
        if (string != null && string.length() > 512) {
            new e0.a().a("logSearch searchString cannot exceed 512 characters. Event will ").a("not be sent.").a(e0.h);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"search_string", (Object)string);
        AdColonyEventTracker.logEvent("search", (HashMap<String, String>)hashMap);
    }

    public static void logSocialSharingEvent(String string, String string2) {
        if (AdColonyEventTracker.a(string2, "logSocialSharingEvent")) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"network", (Object)string);
        hashMap.put((Object)"description", (Object)string2);
        AdColonyEventTracker.logEvent("social_sharing_event", (HashMap<String, String>)hashMap);
    }

    public static void logTransaction(String string, Integer n2, Double d2, String string2, String string3, String string4, String string5) {
        if (AdColonyEventTracker.a(string5, "logTransaction")) {
            return;
        }
        if (string2 != null && string2.length() != 3) {
            new e0.a().a("Event logCreditsSpentWithName currency code is specified, but a three-letter ISO 4217 code, (e.g.: 'USD'). Event will not be sent.").a(e0.h);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"item_id", (Object)string);
        hashMap.put((Object)"quantity", (Object)String.valueOf((Object)n2));
        hashMap.put((Object)"price", (Object)String.valueOf((Object)d2));
        hashMap.put((Object)"currency_code", (Object)string2);
        hashMap.put((Object)"receipt", (Object)string3);
        hashMap.put((Object)"store", (Object)string4);
        hashMap.put((Object)"description", (Object)string5);
        AdColonyEventTracker.logEvent("transaction", (HashMap<String, String>)hashMap);
    }

    public static void logTutorialCompleted() {
        AdColonyEventTracker.logEvent("tutorial_completed");
    }
}

