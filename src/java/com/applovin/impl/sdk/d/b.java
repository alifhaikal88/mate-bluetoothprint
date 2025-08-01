/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashSet
 *  java.util.Set
 */
package com.applovin.impl.sdk.d;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;

public class b {
    public static final b A;
    public static final b B;
    public static final b C;
    private static final Set<String> F;
    public static final b a;
    public static final b b;
    public static final b c;
    public static final b d;
    public static final b e;
    public static final b f;
    public static final b g;
    public static final b h;
    public static final b i;
    public static final b j;
    public static final b k;
    public static final b l;
    public static final b m;
    public static final b n;
    public static final b o;
    public static final b p;
    public static final b q;
    public static final b r;
    public static final b s;
    public static final b t;
    public static final b u;
    public static final b v;
    public static final b w;
    public static final b x;
    public static final b y;
    public static final b z;
    private final String D;
    private final String E;

    static {
        F = new HashSet(32);
        b.a("sisw", "IS_STREAMING_WEBKIT");
        b.a("surw", "UNABLE_TO_RETRIEVE_WEBKIT_HTML_STRING");
        b.a("surp", "UNABLE_TO_PERSIST_WEBKIT_HTML_PLACEMENT_REPLACED_STRING");
        b.a("swhp", "SUCCESSFULLY_PERSISTED_WEBKIT_HTML_STRING");
        b.a("skr", "STOREKIT_REDIRECTED");
        b.a("sklf", "STOREKIT_LOAD_FAILURE");
        b.a("skps", "STOREKIT_PRELOAD_SKIPPED");
        a = b.a("sas", "AD_SOURCE");
        b = b.a("srt", "AD_RENDER_TIME");
        c = b.a("sft", "AD_FETCH_TIME");
        d = b.a("sfs", "AD_FETCH_SIZE");
        e = b.a("sadb", "AD_DOWNLOADED_BYTES");
        f = b.a("sacb", "AD_CACHED_BYTES");
        g = b.a("stdl", "TIME_TO_DISPLAY_FROM_LOAD");
        h = b.a("stdi", "TIME_TO_DISPLAY_FROM_INIT");
        i = b.a("snas", "AD_NUMBER_IN_SESSION");
        j = b.a("snat", "AD_NUMBER_TOTAL");
        k = b.a("stah", "TIME_AD_HIDDEN_FROM_SHOW");
        l = b.a("stas", "TIME_TO_SKIP_FROM_SHOW");
        m = b.a("stac", "TIME_TO_CLICK_FROM_SHOW");
        n = b.a("stbe", "TIME_TO_EXPAND_FROM_SHOW");
        o = b.a("stbc", "TIME_TO_CONTRACT_FROM_SHOW");
        p = b.a("suvs", "INTERSTITIAL_USED_VIDEO_STREAM");
        q = b.a("sugs", "AD_USED_GRAPHIC_STREAM");
        r = b.a("svpv", "INTERSTITIAL_VIDEO_PERCENT_VIEWED");
        s = b.a("stpd", "INTERSTITIAL_PAUSED_DURATION");
        t = b.a("shsc", "HTML_RESOURCE_CACHE_SUCCESS_COUNT");
        u = b.a("shfc", "HTML_RESOURCE_CACHE_FAILURE_COUNT");
        v = b.a("schc", "AD_CANCELLED_HTML_CACHING");
        w = b.a("smwm", "AD_SHOWN_IN_MULTIWINDOW_MODE");
        x = b.a("vssc", "VIDEO_STREAM_STALLED_COUNT");
        y = b.a("wvem", "WEB_VIEW_ERROR_MESSAGES");
        z = b.a("wvhec", "WEB_VIEW_HTTP_ERROR_COUNT");
        A = b.a("wvrec", "WEB_VIEW_RENDER_ERROR_COUNT");
        B = b.a("wvsem", "WEB_VIEW_SSL_ERROR_MESSAGES");
        C = b.a("wvruc", "WEB_VIEW_RENDERER_UNRESPONSIVE_COUNT");
    }

    private b(String string2, String string3) {
        this.D = string2;
        this.E = string3;
    }

    private static b a(String string2, String string3) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            Set<String> set = F;
            if (!set.contains((Object)string2)) {
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    set.add((Object)string2);
                    return new b(string2, string3);
                }
                throw new IllegalArgumentException("No debug name specified");
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Key has already been used: ");
            stringBuilder.append(string2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        throw new IllegalArgumentException("No key name specified");
    }
}

