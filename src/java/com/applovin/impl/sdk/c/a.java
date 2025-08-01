/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.List
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.sdk.c;

import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.utils.w;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class a<T>
extends b<T> {
    public static final b<Boolean> A;
    public static final b<Boolean> B;
    public static final b<Long> C;
    public static final b<Long> D;
    public static final b<Boolean> E;
    public static final b<Long> F;
    public static final b<Long> G;
    public static final b<Boolean> H;
    public static final b<Long> I;
    public static final b<Boolean> J;
    public static final b<Integer> K;
    public static final b<String> L;
    public static final b<String> M;
    public static final b<Integer> N;
    public static final b<String> O;
    public static final b<Boolean> P;
    public static final b<Boolean> Q;
    public static final b<Boolean> R;
    public static final b<Boolean> S;
    public static final b<Boolean> T;
    public static final b<Boolean> U;
    public static final b<Boolean> V;
    public static final b<String> W;
    public static final b<Long> X;
    public static final b<Long> Y;
    public static final b<Long> Z;
    public static final b<String> a;
    public static final b<Boolean> aa;
    public static final b<Boolean> ab;
    public static final b<Long> b;
    public static final b<String> c;
    public static final b<String> d;
    public static final b<Long> e;
    public static final b<Long> f;
    public static final b<Long> g;
    public static final b<Boolean> h;
    public static final b<String> i;
    public static final b<Long> j;
    public static final b<Long> k;
    public static final b<Long> l;
    public static final b<Long> m;
    public static final b<String> n;
    public static final b<Long> o;
    public static final b<Boolean> p;
    public static final b<Boolean> q;
    public static final b<Boolean> r;
    public static final b<Boolean> s;
    public static final b<Boolean> t;
    public static final b<Long> u;
    public static final b<Boolean> v;
    public static final b<Long> w;
    public static final b<Long> x;
    public static final b<Boolean> y;
    public static final b<Boolean> z;

    static {
        a = a.a("afi", "");
        b = a.a("afi_ms", TimeUnit.SECONDS.toMillis(5L));
        c = a.a("mediation_endpoint", "https://ms.applovin.com/");
        d = a.a("mediation_backup_endpoint", "https://ms.applvn.com/");
        e = a.a("fetch_next_ad_retry_delay_ms", TimeUnit.SECONDS.toMillis(2L));
        f = a.a("fetch_next_ad_timeout_ms", TimeUnit.SECONDS.toMillis(5L));
        g = a.a("fetch_mediation_debugger_info_timeout_ms", TimeUnit.SECONDS.toMillis(7L));
        Boolean bl = true;
        h = a.a("auto_init_mediation_debugger", bl);
        i = a.a("postback_macros", "{\"{MCODE}\":\"mcode\",\"{BCODE}\":\"bcode\",\"{ICODE}\":\"icode\",\"{SCODE}\":\"scode\"}");
        j = a.a("max_signal_provider_latency_ms", TimeUnit.SECONDS.toMillis(30L));
        k = a.a("default_adapter_timeout_ms", TimeUnit.SECONDS.toMillis(10L));
        l = a.a("ad_refresh_ms", TimeUnit.SECONDS.toMillis(30L));
        m = a.a("ad_load_failure_refresh_ms", TimeUnit.SECONDS.toMillis(30L));
        n = a.a("ad_load_failure_refresh_ignore_error_codes", "204");
        o = a.a("refresh_ad_on_app_resume_elapsed_threshold_ms", 0L);
        p = a.a("refresh_ad_view_timer_responds_to_background", bl);
        q = a.a("refresh_ad_view_timer_responds_to_store_kit", bl);
        Boolean bl2 = false;
        r = a.a("refresh_ad_view_timer_responds_to_window_visibility_changed", bl2);
        s = a.a("avrsponse", bl2);
        t = a.a("allow_pause_auto_refresh_immediately", bl2);
        u = a.a("fullscreen_display_delay_ms", 600L);
        v = a.a("susaode", bl2);
        w = a.a("ahdm", 500L);
        x = a.a("ad_view_refresh_precache_request_viewability_undesired_flags", 246L);
        y = a.a("ad_view_refresh_precache_request_enabled", bl);
        z = a.a("fullscreen_ads_block_publisher_load_if_another_showing", bl);
        A = a.a("fabsina", bl2);
        B = a.a("fabsiaif", bl2);
        C = a.a("ad_expiration_ms", TimeUnit.HOURS.toMillis(4L));
        D = a.a("native_ad_expiration_ms", TimeUnit.HOURS.toMillis(4L));
        E = a.a("rena", bl);
        Long l2 = -1L;
        F = a.a("fullscreen_ad_displayed_timeout_ms", l2);
        G = a.a("ad_hidden_timeout_ms", l2);
        H = a.a("schedule_ad_hidden_on_ad_dismiss", bl2);
        I = a.a("ad_hidden_on_ad_dismiss_callback_delay_ms", TimeUnit.SECONDS.toMillis(1L));
        J = a.a("proe", bl2);
        K = a.a("mute_state", 2);
        L = a.a("saf", "");
        M = a.a("saui", "");
        N = a.a("mra", -1);
        O = a.a("mra_af", "INTER,REWARDED,REWARDED_INTER,BANNER,LEADER,MREC");
        P = a.a("sai", bl2);
        Q = a.a("init_adapter_for_sc", bl);
        R = a.a("init_adapter_for_al", bl);
        S = a.a("fadiafase", bl);
        T = a.a("fadwvcv", bl);
        U = a.a("bfarud", bl2);
        V = a.a("inacc", w.b((List<String>)Arrays.asList((Object[])new String[]{"com.textmeinc.textme", "com.textmeinc.freetone", "com.textmeinc.textme3", "com.jaumo", "com.jaumo.casual", "com.pinkapp", "com.jaumo.mature", "com.jaumo.prime", "com.jaumo.gay", "com.jaumo.lesbian"})));
        W = a.a("pbataipaf", "");
        X = a.a("bwt_ms", TimeUnit.SECONDS.toMillis(30L));
        Y = a.a("twt_ms", TimeUnit.SECONDS.toMillis(30L));
        Z = a.a("adiets_sec", TimeUnit.MINUTES.toSeconds(1L));
        aa = a.a("fetch_mediated_ad_gzip", bl2);
        ab = a.a("max_postback_gzip", bl2);
    }
}

