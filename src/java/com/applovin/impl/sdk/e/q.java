/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.net.Uri
 *  com.applovin.impl.mediation.debugger.b
 *  com.applovin.impl.sdk.a.f
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.f
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.sdk.e;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.applovin.impl.b.a.b;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.a;
import com.applovin.impl.sdk.af;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.c.c;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.e;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.f;
import com.applovin.impl.sdk.network.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.u;
import com.applovin.impl.sdk.utils.d;
import com.applovin.impl.sdk.utils.s;
import com.applovin.impl.sdk.utils.v;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class q
extends d {
    private final o a;

    public q(o o2) {
        super("TaskInitializeSdk", o2, true);
        this.a = o2;
    }

    private void a() {
        if (this.a.al().a()) {
            return;
        }
        Activity activity = this.a.at();
        if (activity != null) {
            this.a.al().a(activity);
            return;
        }
        this.a.G().a((d)new ac(this.a, true, "initializeAdapters", new Runnable(){

            public void run() {
                q.this.a.al().a(q.this.a.E().a());
            }
        }), r.b.a, TimeUnit.SECONDS.toMillis(1L));
    }

    private void b() {
        if (!this.a.e()) {
            Map<String, Object> map;
            Map<String, Object> map2;
            boolean bl = this.a.H().d();
            com.applovin.impl.sdk.q q2 = this.a.M();
            String string2 = "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
            if (q2 != null) {
                if (bl) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.a.L().d().b());
                    stringBuilder.append(" (use this for test devices)");
                    string2 = stringBuilder.toString();
                }
                map2 = this.a.M().b();
                map = this.a.M().h();
            } else {
                if (bl) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.a.K().l().b());
                    stringBuilder.append(" (use this for test devices)");
                    string2 = stringBuilder.toString();
                }
                map2 = this.a.K().d();
                map = this.a.K().c();
            }
            com.applovin.impl.sdk.utils.p p2 = new com.applovin.impl.sdk.utils.p();
            p2.a().a("=====AppLovin SDK=====");
            p2.a("===SDK Versions===").a("Version", AppLovinSdk.VERSION).a("Plugin Version", this.a.a(com.applovin.impl.sdk.c.b.eo)).a("Ad Review Version", f.a()).a("OM SDK Version", this.a.ad().c());
            p2.a("===Device Info===").a("OS", w.f()).a("GAID", string2).a("Model", map2.get((Object)"model")).a("Locale", map2.get((Object)"locale")).a("Emulator", map2.get((Object)"sim")).a("Tablet", map2.get((Object)"is_tablet"));
            p2.a("===App Info===").a("Application ID", map.get((Object)"package_name")).a("Target SDK", map.get((Object)"target_sdk")).a("ExoPlayer Version", w.g());
            p2.a("===SDK Settings===").a("SDK Key", this.a.ax()).a("Mediation Provider", this.a.u()).a("TG", v.a(this.a)).a("AEI", this.a.a(com.applovin.impl.sdk.c.b.aw)).a("MEI", this.a.a(com.applovin.impl.sdk.c.b.ax)).a("Test Mode On", this.a.as().a()).a("Verbose Logging On", bl);
            p2.a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").a(com.applovin.impl.b.a.a(this.f()));
            b b2 = this.a.aa();
            p2.a("===MAX Terms Flow===").a("Enabled", b2.b()).a("Privacy Policy URI", (Object)b2.d()).a("Terms of Service URI", (Object)b2.e());
            p2.a();
            y.f("AppLovinSdk", p2.toString());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        block14 : {
            String string2;
            StringBuilder stringBuilder;
            long l2;
            String string3;
            y y2;
            block15 : {
                block16 : {
                    block13 : {
                        string2 = "succeeded";
                        l2 = System.currentTimeMillis();
                        if (y.a()) {
                            y y3 = this.h;
                            String string4 = this.g;
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Initializing AppLovin SDK v");
                            stringBuilder2.append(AppLovinSdk.VERSION);
                            stringBuilder2.append("...");
                            y3.b(string4, stringBuilder2.toString());
                        }
                        try {
                            this.a.J().d();
                            this.a.J().c(com.applovin.impl.sdk.d.f.e);
                            this.a.J().c(com.applovin.impl.sdk.d.f.f);
                            this.a.S().a(this.f());
                            this.a.S().b(this.f());
                            this.a.G().a((d)new e(this.a), r.b.a);
                            if (this.a.M() != null) {
                                this.a.M().c();
                            } else {
                                this.a.K().e();
                            }
                            this.a.Y().a();
                            this.a.ac().a();
                            this.a.G().f();
                            if (w.a(this.f(), this.a)) {
                                this.a.j();
                            }
                            this.a.af().collectAppHubData();
                            this.b();
                            if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.eJ)).booleanValue()) {
                                AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                                    public void run() {
                                        af.a(q.this.a);
                                    }
                                });
                            }
                            this.a();
                            this.a.a(true);
                            this.a.ai().c();
                            this.a.x().maybeTrackAppOpenEvent();
                            if ((!this.a.ap().b() || this.a.e()) && (!((Boolean)this.a.a(com.applovin.impl.sdk.c.a.h)).booleanValue() || !w.a(o.au(), this.a) || !this.a.f())) break block13;
                            this.a.ap().a();
                        }
                        catch (Throwable throwable) {
                            try {
                                y.c("AppLovinSdk", "Failed to initialize SDK!", throwable);
                                this.a.a(false);
                                this.a(throwable);
                                if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.af)).booleanValue()) {
                                    this.a.m();
                                }
                            }
                            finally {
                                this.a.ad().a();
                                if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.aO)).booleanValue()) {
                                    long l3 = (Long)this.a.a(com.applovin.impl.sdk.c.b.aP);
                                    this.a.a(l3);
                                }
                                if (!y.a()) break block14;
                                y2 = this.h;
                                string3 = this.g;
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("AppLovin SDK ");
                                stringBuilder.append(AppLovinSdk.VERSION);
                                stringBuilder.append(" initialization ");
                                if (this.a.d()) break block15;
                            }
                        }
                    }
                    this.a.ad().a();
                    if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.aO)).booleanValue()) {
                        long l4 = (Long)this.a.a(com.applovin.impl.sdk.c.b.aP);
                        this.a.a(l4);
                    }
                    if (!y.a()) break block14;
                    y2 = this.h;
                    string3 = this.g;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("AppLovin SDK ");
                    stringBuilder.append(AppLovinSdk.VERSION);
                    stringBuilder.append(" initialization ");
                    if (!this.a.d()) break block16;
                    break block15;
                }
                string2 = "failed";
            }
            stringBuilder.append(string2);
            stringBuilder.append(" in ");
            stringBuilder.append(System.currentTimeMillis() - l2);
            stringBuilder.append("ms");
            y2.b(string3, stringBuilder.toString());
        }
    }

}

