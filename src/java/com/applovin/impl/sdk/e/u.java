/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.c.e
 *  com.applovin.impl.c.f
 *  com.applovin.impl.c.m
 *  com.applovin.impl.sdk.ad.b
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.aa
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.w
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.impl.sdk.utils.aa
 *  com.applovin.impl.sdk.utils.ab
 *  com.applovin.sdk.AppLovinAdLoadListener
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.c.e;
import com.applovin.impl.c.f;
import com.applovin.impl.c.m;
import com.applovin.impl.sdk.e.aa;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.w;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.ab;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.List;
import org.json.JSONObject;

public abstract class u
extends com.applovin.impl.sdk.e.d {
    private final AppLovinAdLoadListener a;
    private final a b;

    u(e e2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        super("TaskProcessVastResponse", o2);
        if (e2 != null) {
            this.a = appLovinAdLoadListener;
            this.b = (a)e2;
            return;
        }
        throw new IllegalArgumentException("No context specified.");
    }

    public static u a(com.applovin.impl.sdk.utils.aa aa2, e e2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        return new d(aa2, e2, appLovinAdLoadListener, o2);
    }

    public static u a(String string, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.ad.b b2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        return new b(string, new a(jSONObject, jSONObject2, b2, o2), appLovinAdLoadListener, o2);
    }

    public static u a(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.ad.b b2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        return new c(new a(jSONObject, jSONObject2, b2, o2), appLovinAdLoadListener, o2);
    }

    void a(f f2) {
        if (y.a()) {
            y y2 = this.h;
            String string = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to process VAST response due to VAST error code ");
            stringBuilder.append((Object)f2);
            y2.e(string, stringBuilder.toString());
        }
        m.a((e)this.b, (AppLovinAdLoadListener)this.a, (f)f2, (int)-6, (o)this.f);
    }

    void a(com.applovin.impl.sdk.utils.aa aa2) {
        int n2 = this.b.a();
        if (y.a()) {
            y y2 = this.h;
            String string = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Finished parsing XML at depth ");
            stringBuilder.append(n2);
            y2.b(string, stringBuilder.toString());
        }
        this.b.a(aa2);
        if (m.a((com.applovin.impl.sdk.utils.aa)aa2)) {
            int n3 = (Integer)this.f.a(com.applovin.impl.sdk.c.b.fg);
            if (n2 < n3) {
                if (y.a()) {
                    this.h.b(this.g, "VAST response is wrapper. Resolving...");
                }
                aa aa3 = new aa((e)this.b, this.a, this.f);
                this.f.G().a((com.applovin.impl.sdk.e.d)aa3);
                return;
            }
            if (y.a()) {
                y y3 = this.h;
                String string = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Reached beyond max wrapper depth of ");
                stringBuilder.append(n3);
                y3.e(string, stringBuilder.toString());
            }
            this.a(f.h);
            return;
        }
        if (m.b((com.applovin.impl.sdk.utils.aa)aa2)) {
            if (y.a()) {
                this.h.b(this.g, "VAST response is inline. Rendering ad...");
            }
            w w2 = new w((e)this.b, this.a, this.f);
            this.f.G().a((com.applovin.impl.sdk.e.d)w2);
            return;
        }
        if (y.a()) {
            this.h.e(this.g, "VAST response is an error");
        }
        this.a(f.i);
    }

    protected com.applovin.impl.sdk.utils.aa b(String string) {
        try {
            com.applovin.impl.sdk.utils.aa aa2 = ab.a((String)string, (o)this.f);
            return aa2;
        }
        catch (Throwable throwable) {
            if (y.a()) {
                this.h.b(this.g, "Failed to process VAST response", throwable);
            }
            this.a(f.e);
            return null;
        }
    }

    private static final class a
    extends e {
        a(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.ad.b b2, o o2) {
            super(jSONObject, jSONObject2, b2, o2);
        }

        void a(com.applovin.impl.sdk.utils.aa aa2) {
            if (aa2 != null) {
                this.a.add((Object)aa2);
                return;
            }
            throw new IllegalArgumentException("No aggregated vast response specified");
        }
    }

    private static final class b
    extends u {
        private final String a;

        b(String string, e e2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
            super(e2, appLovinAdLoadListener, o2);
            this.a = string;
        }

        public void run() {
            this.a(this.b(this.a));
        }
    }

    private static final class c
    extends u {
        private final JSONObject a;

        c(e e2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
            super(e2, appLovinAdLoadListener, o2);
            this.a = e2.c();
        }

        public void run() {
            String string;
            if (y.a()) {
                this.h.b(this.g, "Processing SDK JSON response...");
            }
            if (StringUtils.isValidString(string = JsonUtils.getString((JSONObject)this.a, (String)"xml", null))) {
                if (string.length() < (Integer)this.f.a(com.applovin.impl.sdk.c.b.ff)) {
                    this.a(this.b(string));
                    return;
                }
                if (y.a()) {
                    this.h.e(this.g, "VAST response is over max length");
                }
                this.a(f.e);
                return;
            }
            if (y.a()) {
                this.h.e(this.g, "No VAST response received.");
            }
            this.a(f.i);
        }
    }

    private static final class d
    extends u {
        private final com.applovin.impl.sdk.utils.aa a;

        d(com.applovin.impl.sdk.utils.aa aa2, e e2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
            super(e2, appLovinAdLoadListener, o2);
            if (aa2 != null) {
                if (e2 != null) {
                    if (appLovinAdLoadListener != null) {
                        this.a = aa2;
                        return;
                    }
                    throw new IllegalArgumentException("No callback specified.");
                }
                throw new IllegalArgumentException("No context specified.");
            }
            throw new IllegalArgumentException("No response specified.");
        }

        public void run() {
            if (y.a()) {
                this.h.b(this.g, "Processing VAST Wrapper response...");
            }
            this.a(this.a);
        }
    }

}

