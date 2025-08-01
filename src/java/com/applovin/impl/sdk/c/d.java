/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashSet
 */
package com.applovin.impl.sdk.c;

import java.util.HashSet;

public class d<T> {
    public static final d<String> A;
    public static final d<String> B;
    public static final d<String> C;
    public static final d<String> D;
    public static final d<String> E;
    public static final d<HashSet> F;
    public static final d<String> G;
    public static final d<String> H;
    public static final d<HashSet> I;
    public static final d<Integer> J;
    public static final d<Boolean> K;
    public static final d<String> L;
    public static final d<String> M;
    public static final d<String> N;
    public static final d<String> O;
    public static final d<Boolean> P;
    public static final d<String> Q;
    public static final d<String> R;
    public static final d<String> S;
    public static final d<Long> T;
    public static final d<Boolean> U;
    public static final d<Boolean> V;
    public static final d<Boolean> W;
    public static final d<String> d;
    public static final d<Boolean> e;
    public static final d<String> f;
    public static final d<Long> g;
    public static final d<String> h;
    public static final d<String> i;
    public static final d<String> j;
    public static final d<String> k;
    public static final d<String> l;
    public static final d<String> m;
    public static final d<Boolean> n;
    public static final d<Boolean> o;
    public static final d<Boolean> p;
    public static final d<Boolean> q;
    public static final d<Boolean> r;
    public static final d<Boolean> s;
    public static final d<Boolean> t;
    public static final d<Boolean> u;
    public static final d<Boolean> v;
    public static final d<Integer> w;
    public static final d<String> x;
    public static final d<?> y;
    public static final d<String> z;
    private final String a;
    private final Class<T> b;

    static {
        d = new d<String>("com.applovin.sdk.impl.isFirstRun", String.class);
        e = new d<Boolean>("com.applovin.sdk.launched_before", Boolean.class);
        f = new d<String>("com.applovin.sdk.latest_installed_version", String.class);
        g = new d<Long>("com.applovin.sdk.install_date", Long.class);
        h = new d<String>("com.applovin.sdk.user_id", String.class);
        i = new d<String>("com.applovin.sdk.compass_id", String.class);
        j = new d<String>("com.applovin.sdk.compass_random_token", String.class);
        k = new d<String>("com.applovin.sdk.applovin_random_token", String.class);
        l = new d<String>("com.applovin.sdk.device_test_group", String.class);
        m = new d<String>("com.applovin.sdk.variables", String.class);
        n = new d<Boolean>("com.applovin.sdk.compliance.has_user_consent", Boolean.class);
        o = new d<Boolean>("com.applovin.sdk.compliance.is_age_restricted_user", Boolean.class);
        p = new d<Boolean>("com.applovin.sdk.compliance.is_do_not_sell", Boolean.class);
        q = new d<Boolean>("com.applovin.sdk.is_pending_unified_flow_generation", Boolean.class);
        r = new d<Boolean>("com.applovin.sdk.has_seen_but_not_accepted_privacy_policy", Boolean.class);
        s = new d<Boolean>("com.applovin.sdk.been_in_gdpr_region", Boolean.class);
        t = new d<Boolean>("com.applovin.sdk.gdpr_flow_advertising_partners_accepted", Boolean.class);
        u = new d<Boolean>("com.applovin.sdk.gdpr_flow_analytics_partners_accepted", Boolean.class);
        v = new d<Boolean>("com.applovin.sdk.gdpr_flow_privacy_policy_accepted", Boolean.class);
        w = new d<Integer>("IABTCF_CmpSdkID", Integer.class);
        x = new d<String>("IABTCF_TCString", String.class);
        y = new d<Object>("IABTCF_gdprApplies", Object.class);
        z = new d<String>("IABTCF_AddtlConsent", String.class);
        A = new d<String>("IABTCF_VendorConsents", String.class);
        B = new d<String>("IABTCF_VendorLegitimateInterests", String.class);
        C = new d<String>("IABTCF_PurposeConsents", String.class);
        D = new d<String>("IABTCF_PurposeLegitimateInterests", String.class);
        E = new d<String>("com.applovin.sdk.stats", String.class);
        F = new d<HashSet>("com.applovin.sdk.task.stats", HashSet.class);
        G = new d<String>("com.applovin.sdk.network_response_code_mapping", String.class);
        H = new d<String>("com.applovin.sdk.event_tracking.super_properties", String.class);
        I = new d<HashSet>("com.applovin.sdk.ad.stats", HashSet.class);
        J = new d<Integer>("com.applovin.sdk.last_video_position", Integer.class);
        K = new d<Boolean>("com.applovin.sdk.should_resume_video", Boolean.class);
        L = new d<String>("com.applovin.sdk.mediation.signal_providers", String.class);
        M = new d<String>("com.applovin.sdk.mediation.auto_init_adapters", String.class);
        N = new d<String>("com.applovin.sdk.persisted_data", String.class);
        O = new d<String>("com.applovin.sdk.mediation_provider", String.class);
        P = new d<Boolean>("com.applovin.sdk.mediation.test_mode_enabled", Boolean.class);
        Q = new d<String>("com.applovin.sdk.user_agent", String.class);
        R = new d<String>("com.applovin.sdk.last_os_version_user_agent_collected_for", String.class);
        S = new d<String>("com.taboola.api.user_id", String.class);
        T = new d<Long>("com.taboola.api.user_id_creation_date", Long.class);
        U = new d<Boolean>("com.applovin.impl.sdk.utils.enable_java_8_lambda_expression_feature_test", Boolean.class);
        V = new d<Boolean>("com.applovin.impl.sdk.utils.enable_java_8_method_reference_feature_test", Boolean.class);
        W = new d<Boolean>("com.applovin.impl.sdk.utils.enable_java_8_default_methods_feature_test", Boolean.class);
    }

    public d(String string2, Class<T> class_) {
        this.a = string2;
        this.b = class_;
    }

    public String a() {
        return this.a;
    }

    public Class<T> b() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Key{name='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append(", type=");
        stringBuilder.append(this.b);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

