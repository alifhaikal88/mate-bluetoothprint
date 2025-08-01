/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.impl.sdk.y
 *  com.applovin.sdk.AppLovinSdkSettings
 *  com.applovin.sdk.AppLovinSdkSettings$TermsFlowSettings
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.impl.b.a;

import android.net.Uri;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkSettings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class c
implements AppLovinSdkSettings.TermsFlowSettings {
    private boolean a;
    private a b;
    private Uri c;
    private Uri d;
    private List<Uri> e;
    private final Object f = new Object();
    private boolean g;
    private List<Uri> h;
    private final Object i = new Object();
    private boolean j;

    public c(boolean bl, Uri uri, Uri uri2) {
        this(bl, a.a, uri, uri2, (List<Uri>)Collections.emptyList(), false, (List<Uri>)Collections.emptyList(), false);
    }

    public c(boolean bl, a a2, Uri uri, Uri uri2, List<Uri> list, boolean bl2, List<Uri> list2, boolean bl3) {
        this.a = bl;
        this.b = a2;
        this.c = uri;
        this.d = uri2;
        this.e = list;
        this.g = bl2;
        this.h = list2;
        this.j = bl3;
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Creating with initial values: isEnabled=");
            stringBuilder.append(bl);
            stringBuilder.append(",\n\tprivacyPolicyUri=");
            stringBuilder.append((Object)uri);
            stringBuilder.append(",\n\ttermsOfServiceUri=");
            stringBuilder.append((Object)uri2);
            stringBuilder.append(",\n\tadvertisingPartnerUris=");
            stringBuilder.append(list);
            stringBuilder.append(",\n\tshouldIncludeDefaultAdvertisingPartnerUris=");
            stringBuilder.append(bl2);
            stringBuilder.append(",\n\tanalyticsPartnerUris=");
            stringBuilder.append(list2);
            stringBuilder.append(",\n\tshouldIncludeDefaultAnalyticsPartnerUris=");
            stringBuilder.append(bl3);
            y.f((String)"ConsentFlowSettings", (String)stringBuilder.toString());
        }
    }

    public a a() {
        return this.b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<Uri> b() {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            return new ArrayList(this.e);
        }
    }

    public boolean c() {
        return this.g;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<Uri> d() {
        Object object;
        Object object2 = object = this.i;
        synchronized (object2) {
            return new ArrayList(this.h);
        }
    }

    public boolean e() {
        return this.j;
    }

    public Uri getPrivacyPolicyUri() {
        return this.c;
    }

    public Uri getTermsOfServiceUri() {
        return this.d;
    }

    public boolean isEnabled() {
        return this.a;
    }

    public void setEnabled(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Setting consent flow enabled: ");
        stringBuilder.append(bl);
        y.f((String)"ConsentFlowSettingsImpl", (String)stringBuilder.toString());
        this.a = bl;
    }

    public void setPrivacyPolicyUri(Uri uri) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Setting privacy policy: ");
        stringBuilder.append((Object)uri);
        y.f((String)"ConsentFlowSettingsImpl", (String)stringBuilder.toString());
        this.c = uri;
    }

    public void setTermsOfServiceUri(Uri uri) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Setting terms of service: ");
        stringBuilder.append((Object)uri);
        y.f((String)"ConsentFlowSettingsImpl", (String)stringBuilder.toString());
        this.d = uri;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConsentFlowSettings{isEnabled=");
        stringBuilder.append(this.a);
        stringBuilder.append(", privacyPolicyUri=");
        stringBuilder.append((Object)this.c);
        stringBuilder.append(", termsOfServiceUri=");
        stringBuilder.append((Object)this.d);
        stringBuilder.append(", advertisingPartnerUris=");
        stringBuilder.append(this.e);
        stringBuilder.append(", analyticsPartnerUris=");
        stringBuilder.append(this.h);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        private static final /* synthetic */ a[] d;
        private final String c;

        static {
            a a2;
            a a3;
            a = a2 = new a("default");
            b = a3 = new a("unified");
            d = new a[]{a2, a3};
        }

        private a(String string3) {
            this.c = string3;
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])d.clone();
        }

        public String a() {
            return this.c;
        }
    }

}

