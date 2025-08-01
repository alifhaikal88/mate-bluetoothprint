/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.impl.sdk.a.f
 *  com.applovin.impl.sdk.ad.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.a
 *  com.applovin.impl.sdk.e.b
 *  com.applovin.impl.sdk.e.c
 *  com.applovin.impl.sdk.e.c$a
 *  com.applovin.impl.sdk.e.f
 *  com.applovin.impl.sdk.e.f$a
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.List
 */
package com.applovin.impl.sdk.e;

import android.net.Uri;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.d.d;
import com.applovin.impl.sdk.e.a;
import com.applovin.impl.sdk.e.b;
import com.applovin.impl.sdk.e.c;
import com.applovin.impl.sdk.e.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class g
extends f {
    private final com.applovin.impl.sdk.ad.a j;
    private boolean k;
    private boolean l;

    public g(com.applovin.impl.sdk.ad.a a2, o o2, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheAppLovinAd", (e)a2, o2, appLovinAdLoadListener);
        this.j = a2;
    }

    private void l() {
        if (y.a()) {
            this.h.b(this.g, "Caching HTML resources...");
        }
        String string2 = this.a(this.j.b(), this.j.L(), (e)this.j);
        if (this.j.q() && this.j.isOpenMeasurementEnabled()) {
            string2 = this.f.ad().a(string2);
        }
        this.j.a(string2);
        this.j.a(true);
        if (y.a()) {
            y y2 = this.h;
            String string3 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Finish caching non-video resources for ad #");
            stringBuilder.append(this.j.getAdIdNumber());
            y2.b(string3, stringBuilder.toString());
        }
        y y3 = this.h;
        String string4 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Ad updated with cachedHTML = ");
        stringBuilder.append(this.j.b());
        y3.a(string4, stringBuilder.toString());
    }

    private void m() {
        if (this.b()) {
            return;
        }
        Uri uri = this.b(this.j.i());
        if (uri != null) {
            if (this.j.aR()) {
                String string2 = this.j.b().replaceFirst(this.j.e(), uri.toString());
                this.j.a(string2);
                if (y.a()) {
                    this.h.b(this.g, "Replaced video URL with cached video URI in HTML for web video ad");
                }
            }
            this.j.g();
            this.j.a(uri);
        }
    }

    private c n() {
        return this.b(this.j.i(), new c.a(){

            public void a(Uri uri) {
                if (uri != null) {
                    if (g.this.j.aR()) {
                        String string2 = g.this.j.b().replaceFirst(g.this.j.e(), uri.toString());
                        g.this.j.a(string2);
                        if (y.a()) {
                            g.this.h.b(g.this.g, "Replaced video URL with cached video URI in HTML for web video ad");
                        }
                    }
                    g.this.j.g();
                    g.this.j.a(uri);
                }
            }
        });
    }

    private b o() {
        if (y.a()) {
            this.h.b(this.g, "Caching HTML resources...");
        }
        return this.a(this.j.b(), this.j.L(), new f.a(){

            public void a(String string2) {
                if (g.this.j.q() && g.this.j.isOpenMeasurementEnabled()) {
                    string2 = g.this.f.ad().a(string2);
                }
                g.this.j.a(string2);
                g.this.j.a(true);
                if (y.a()) {
                    y y2 = g.this.h;
                    String string3 = g.this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Finish caching non-video resources for ad #");
                    stringBuilder.append(g.this.j.getAdIdNumber());
                    y2.b(string3, stringBuilder.toString());
                }
                y y3 = g.this.h;
                String string4 = g.this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Ad updated with cachedHTML = ");
                stringBuilder.append(g.this.j.b());
                y3.a(string4, stringBuilder.toString());
            }
        });
    }

    public void b(boolean bl) {
        this.k = bl;
    }

    public void c(boolean bl) {
        this.l = bl;
    }

    public void run() {
        super.run();
        boolean bl = this.j.f();
        boolean bl2 = this.l;
        if (!bl && !bl2) {
            if (y.a()) {
                y y2 = this.h;
                String string2 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Begin processing for non-streaming ad #");
                stringBuilder.append(this.j.getAdIdNumber());
                stringBuilder.append("...");
                y2.b(string2, stringBuilder.toString());
            }
            if (((Boolean)this.f.a(com.applovin.impl.sdk.c.b.bH)).booleanValue()) {
                c c2;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((Collection)this.h());
                b b2 = this.o();
                if (b2 != null) {
                    arrayList.add((Object)b2);
                }
                if ((c2 = this.n()) != null) {
                    arrayList.add((Object)c2);
                }
                this.a((List)arrayList);
                this.k();
            } else {
                this.i();
                this.l();
                this.m();
                this.k();
            }
        } else {
            if (y.a()) {
                y y3 = this.h;
                String string3 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Begin caching for streaming ad #");
                stringBuilder.append(this.j.getAdIdNumber());
                stringBuilder.append("...");
                y3.b(string3, stringBuilder.toString());
            }
            if (((Boolean)this.f.a(com.applovin.impl.sdk.c.b.bH)).booleanValue()) {
                this.a(this.h());
                ArrayList arrayList = new ArrayList();
                if (bl) {
                    if (this.k) {
                        c c3;
                        this.k();
                        b b3 = this.o();
                        if (b3 != null) {
                            arrayList.add((Object)b3);
                        }
                        if ((c3 = this.n()) != null) {
                            arrayList.add((Object)c3);
                        }
                    } else {
                        b b4 = this.o();
                        if (b4 != null) {
                            this.a(Arrays.asList((Object[])new a[]{b4}));
                        }
                        this.k();
                        c c4 = this.n();
                        if (c4 != null) {
                            arrayList.add((Object)c4);
                        }
                    }
                } else {
                    this.k();
                    b b5 = this.o();
                    if (b5 != null) {
                        arrayList.add((Object)b5);
                    }
                }
                this.a((List)arrayList);
                this.k();
            } else {
                this.i();
                if (bl) {
                    if (this.k) {
                        this.k();
                    }
                    this.l();
                    if (!this.k) {
                        this.k();
                    }
                    this.m();
                } else {
                    this.k();
                    this.l();
                }
            }
        }
        long l2 = System.currentTimeMillis() - this.j.getCreatedAtMillis();
        d.a((AppLovinAdBase)this.j, this.f);
        d.a(l2, (AppLovinAdBase)this.j, this.f);
        this.a((AppLovinAdBase)this.j);
        this.a();
    }

}

