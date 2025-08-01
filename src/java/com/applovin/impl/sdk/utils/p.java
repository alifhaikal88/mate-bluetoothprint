/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Set
 */
package com.applovin.impl.sdk.utils;

import android.os.Bundle;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.j;
import com.applovin.impl.adview.u;
import com.applovin.impl.mediation.a.a;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.x;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdkSettings;
import java.util.Set;

public class p {
    private final StringBuilder a = new StringBuilder();

    public p a() {
        this.a.append("\n========================================");
        return this;
    }

    public p a(Bundle bundle) {
        if (bundle == null) {
            return this;
        }
        for (String string2 : bundle.keySet()) {
            this.a(string2, bundle.get(string2));
        }
        return this;
    }

    public p a(AppLovinAdView appLovinAdView) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(appLovinAdView.getSize().getWidth());
        stringBuilder.append("x");
        stringBuilder.append(appLovinAdView.getSize().getHeight());
        return this.a("Size", stringBuilder.toString()).a("Alpha", (Object)Float.valueOf((float)appLovinAdView.getAlpha())).a("Visibility", x.b(appLovinAdView.getVisibility()));
    }

    public p a(a a2) {
        p p2 = this.a("Network", a2.ac()).a("Adapter Version", a2.n()).a("Format", a2.getFormat().getLabel()).a("Ad Unit ID", a2.getAdUnitId()).a("Placement", a2.getPlacement()).a("Network Placement", a2.x()).a("Serve ID", a2.j());
        boolean bl = StringUtils.isValidString(a2.getCreativeId());
        String string2 = "None";
        String string3 = bl ? a2.getCreativeId() : string2;
        p p3 = p2.a("Creative ID", string3);
        String string4 = StringUtils.isValidString(a2.getAdReviewCreativeId()) ? a2.getAdReviewCreativeId() : string2;
        p p4 = p3.a("Ad Review Creative ID", string4);
        String string5 = StringUtils.isValidString(a2.k()) ? a2.k() : string2;
        p p5 = p4.a("Ad Domain", string5);
        String string6 = StringUtils.isValidString(a2.getDspName()) ? a2.getDspName() : string2;
        p p6 = p5.a("DSP Name", string6);
        if (StringUtils.isValidString(a2.getDspId())) {
            string2 = a2.getDspId();
        }
        return p6.a("DSP ID", string2).a("Server Parameters", (Object)a2.al());
    }

    public p a(e e2) {
        String string2 = e2.getAdZone().b() != null ? e2.getAdZone().b().getLabel() : null;
        p p2 = this.a("Format", string2).a("Ad ID", e2.getAdIdNumber()).a("Zone ID", e2.getAdZone().a()).a("Source", (Object)e2.getSource());
        boolean bl = e2 instanceof com.applovin.impl.c.a;
        String string3 = bl ? "VastAd" : "AdServerAd";
        p2.a("Ad Class", string3);
        String string4 = e2.getDspName();
        if (StringUtils.isValidString(string4)) {
            this.a("DSP Name", string4);
        }
        if (bl) {
            this.a("VAST DSP", ((com.applovin.impl.c.a)e2).n());
        }
        return this;
    }

    public p a(o o2) {
        return this.a("Muted", o2.ay().isMuted());
    }

    public p a(String string2) {
        StringBuilder stringBuilder = this.a;
        stringBuilder.append("\n");
        stringBuilder.append(string2);
        return this;
    }

    public p a(String string2, Object object) {
        return this.a(string2, object, "");
    }

    public p a(String string2, Object object, String string3) {
        StringBuilder stringBuilder = this.a;
        stringBuilder.append("\n");
        stringBuilder.append(string2);
        stringBuilder.append(": ");
        stringBuilder.append(object);
        stringBuilder.append(string3);
        return this;
    }

    public p b(e e2) {
        this.a("Target", (Object)e2.p()).a("close_style", (Object)e2.v()).a("close_delay_graphic", e2.t(), "s");
        if (e2 instanceof com.applovin.impl.sdk.ad.a) {
            com.applovin.impl.sdk.ad.a a2 = (com.applovin.impl.sdk.ad.a)e2;
            this.a("HTML", a2.b().substring(0, Math.min((int)a2.b().length(), (int)64)));
        }
        if (e2.hasVideoUrl()) {
            this.a("close_delay", e2.r(), "s").a("skip_style", (Object)e2.x()).a("Streaming", e2.f()).a("Video Location", e2.d()).a("video_button_properties", e2.D());
        }
        return this;
    }

    public p b(String string2) {
        this.a.append(string2);
        return this;
    }

    public String toString() {
        return this.a.toString();
    }
}

