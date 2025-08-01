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

public class f {
    public static final f a;
    public static final f b;
    public static final f c;
    public static final f d;
    public static final f e;
    public static final f f;
    public static final f g;
    public static final f h;
    public static final f i;
    public static final f j;
    public static final f k;
    public static final f l;
    public static final f m;
    public static final f n;
    public static final f o;
    public static final f p;
    public static final f q;
    public static final f r;
    public static final f s;
    public static final f t;
    private static final Set<String> u;
    private static final Set<f> w;
    private final String v;

    static {
        u = new HashSet(32);
        w = new HashSet(16);
        a = f.a("ad_req");
        b = f.a("ad_imp");
        c = f.a("max_ad_imp");
        d = f.a("ad_session_start");
        e = f.a("ad_imp_session");
        f = f.a("max_ad_imp_session");
        g = f.a("cached_files_expired");
        h = f.a("cache_drop_count");
        i = f.a("sdk_reset_state_count", true);
        j = f.a("ad_response_process_failures", true);
        k = f.a("response_process_failures", true);
        l = f.a("incent_failed_to_display_count", true);
        m = f.a("app_paused_and_resumed");
        n = f.a("ad_rendered_with_mismatched_sdk_key", true);
        o = f.a("ad_shown_outside_app_count");
        p = f.a("med_ad_req");
        q = f.a("med_ad_response_process_failures", true);
        r = f.a("med_waterfall_ad_no_fill", true);
        s = f.a("med_waterfall_ad_adapter_load_failed", true);
        t = f.a("med_waterfall_ad_invalid_response", true);
        f.a("fullscreen_ad_nil_vc_count");
        f.a("applovin_bundle_missing");
    }

    private f(String string2) {
        this.v = string2;
    }

    private static f a(String string2) {
        return f.a(string2, false);
    }

    private static f a(String string2, boolean bl) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            Set<String> set = u;
            if (!set.contains((Object)string2)) {
                set.add((Object)string2);
                f f2 = new f(string2);
                if (bl) {
                    w.add((Object)f2);
                }
                return f2;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Key has already been used: ");
            stringBuilder.append(string2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        throw new IllegalArgumentException("No key name specified");
    }

    public static Set<f> b() {
        return w;
    }

    public String a() {
        return this.v;
    }
}

