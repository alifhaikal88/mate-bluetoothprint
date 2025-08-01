/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.c.e
 *  com.applovin.impl.c.f
 *  com.applovin.impl.c.m
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.aa
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.c.e;
import com.applovin.impl.c.f;
import com.applovin.impl.c.m;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.u;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAdLoadListener;

class aa
extends d {
    private final e a;
    private final AppLovinAdLoadListener b;

    aa(e e2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        super("TaskResolveVastWrapper", o2);
        this.b = appLovinAdLoadListener;
        this.a = e2;
    }

    private void a(int n2) {
        if (y.a()) {
            y y2 = this.h;
            String string = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to resolve VAST wrapper due to error code ");
            stringBuilder.append(n2);
            y2.e(string, stringBuilder.toString());
        }
        if (n2 == -1009) {
            AppLovinAdLoadListener appLovinAdLoadListener = this.b;
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(n2);
                return;
            }
        } else {
            f f2 = n2 == -1001 ? f.g : f.f;
            m.a((e)this.a, (AppLovinAdLoadListener)this.b, (f)f2, (int)n2, (o)this.f);
        }
    }

    public void run() {
        String string = m.a((e)this.a);
        if (StringUtils.isValidString(string)) {
            if (y.a()) {
                y y2 = this.h;
                String string2 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Resolving VAST ad with depth ");
                stringBuilder.append(this.a.a());
                stringBuilder.append(" at ");
                stringBuilder.append(string);
                y2.b(string2, stringBuilder.toString());
            }
            try {
                x<com.applovin.impl.sdk.utils.aa> x2 = new x<com.applovin.impl.sdk.utils.aa>(c.a(this.f).a(string).b("GET").a(com.applovin.impl.sdk.utils.aa.a).a((com.applovin.impl.sdk.utils.aa)((Integer)this.f.a(b.fl))).b((Integer)this.f.a(b.fm)).d(false).a(), this.f){

                    @Override
                    public void a(int n2, String string, com.applovin.impl.sdk.utils.aa aa2) {
                        if (y.a()) {
                            y y2 = this.h;
                            String string2 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unable to resolve VAST wrapper. Server returned ");
                            stringBuilder.append(n2);
                            y2.e(string2, stringBuilder.toString());
                        }
                        aa.this.a(n2);
                    }

                    @Override
                    public void a(com.applovin.impl.sdk.utils.aa aa2, int n2) {
                        u u2 = u.a(aa2, aa.this.a, aa.this.b, aa.this.f);
                        this.f.G().a((d)u2);
                    }
                };
                this.f.G().a((d)x2);
                return;
            }
            catch (Throwable throwable) {
                if (y.a()) {
                    this.h.b(this.g, "Unable to resolve VAST wrapper", throwable);
                }
                this.a(-1);
                return;
            }
        }
        if (y.a()) {
            this.h.e(this.g, "Resolving VAST failed. Could not find resolution URL");
        }
        this.a(-1);
    }

}

