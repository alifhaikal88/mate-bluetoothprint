/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.c.n
 *  com.applovin.impl.sdk.a.g
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinAdType
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.c.a;
import com.applovin.impl.c.c;
import com.applovin.impl.c.e;
import com.applovin.impl.c.f;
import com.applovin.impl.c.j;
import com.applovin.impl.c.k;
import com.applovin.impl.c.m;
import com.applovin.impl.c.n;
import com.applovin.impl.sdk.a.g;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.h;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdType;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

class w
extends d {
    private final e a;
    private final AppLovinAdLoadListener b;

    w(e e2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        super("TaskRenderVastAd", o2);
        this.b = appLovinAdLoadListener;
        this.a = e2;
    }

    public void run() {
        if (y.a()) {
            this.h.b(this.g, "Rendering VAST ad...");
        }
        int n2 = this.a.b().size();
        HashSet hashSet = new HashSet(n2);
        HashSet hashSet2 = new HashSet(n2);
        Iterator iterator = this.a.b().iterator();
        String string2 = "";
        j j2 = null;
        n n3 = null;
        com.applovin.impl.c.d d2 = null;
        c c2 = null;
        String string3 = string2;
        while (iterator.hasNext()) {
            aa aa2;
            String string4 = m.a(aa2 = (aa)iterator.next()) ? "Wrapper" : "InLine";
            aa aa3 = aa2.c(string4);
            if (aa3 != null) {
                aa aa4;
                aa aa5 = aa3.c("AdSystem");
                if (aa5 != null) {
                    j2 = j.a(aa5, j2, this.f);
                }
                string2 = m.a(aa3, "AdTitle", string2);
                string3 = m.a(aa3, "Description", string3);
                m.a(aa3.a("Impression"), (Set<k>)hashSet, this.a, this.f);
                aa aa6 = aa3.b("ViewableImpression");
                if (aa6 != null) {
                    m.a(aa6.a("Viewable"), (Set<k>)hashSet, this.a, this.f);
                }
                if ((aa4 = aa3.c("AdVerifications")) != null) {
                    c2 = c.a(aa4, c2, this.a, this.f);
                }
                m.a(aa3.a("Error"), (Set<k>)hashSet2, this.a, this.f);
                aa aa7 = aa3.b("Creatives");
                if (aa7 == null) continue;
                for (aa aa8 : aa7.d()) {
                    aa aa9 = aa8.b("Linear");
                    if (aa9 != null) {
                        n3 = n.a((aa)aa9, n3, (e)this.a, (o)this.f);
                        continue;
                    }
                    aa aa10 = aa8.c("CompanionAds");
                    if (aa10 != null) {
                        aa aa11 = aa10.c("Companion");
                        if (aa11 == null) continue;
                        d2 = com.applovin.impl.c.d.a(aa11, d2, this.a, this.f);
                        continue;
                    }
                    if (!y.a()) continue;
                    y y2 = this.h;
                    String string5 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Received and will skip rendering for an unidentified creative: ");
                    stringBuilder.append((Object)aa8);
                    y2.e(string5, stringBuilder.toString());
                }
                continue;
            }
            if (!y.a()) continue;
            y y3 = this.h;
            String string6 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Did not find wrapper or inline response for node: ");
            stringBuilder.append((Object)aa2);
            y3.e(string6, stringBuilder.toString());
        }
        a a2 = new a.a().a(this.f).a(this.a.c()).b(this.a.d()).a(this.a.e()).a(this.a.f()).a(string2).b(string3).a(j2).a(n3).a(d2).a(c2).a((Set<k>)hashSet).a(c2).b((Set<k>)hashSet2).a();
        f f2 = m.a(a2);
        if (f2 == null) {
            if (y.a()) {
                y y4 = this.h;
                String string7 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Finished rendering VAST ad: ");
                stringBuilder.append((Object)a2);
                y4.b(string7, stringBuilder.toString());
            }
            a2.g().b();
            h h2 = new h(a2, this.f, this.b);
            r.b b2 = r.b.i;
            if (((Boolean)this.f.a(b.bx)).booleanValue()) {
                if (a2.getType() == AppLovinAdType.REGULAR) {
                    b2 = r.b.f;
                } else if (a2.getType() == AppLovinAdType.INCENTIVIZED) {
                    b2 = r.b.g;
                } else if (a2.getType() == AppLovinAdType.NATIVE) {
                    b2 = r.b.h;
                }
            }
            this.f.G().a((d)h2, b2);
            return;
        }
        m.a(this.a, this.b, f2, -6, this.f);
    }
}

