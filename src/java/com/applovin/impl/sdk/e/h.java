/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  android.webkit.URLUtil
 *  com.applovin.impl.c.n
 *  com.applovin.impl.sdk.a.f
 *  com.applovin.impl.sdk.a.g
 *  com.applovin.impl.sdk.e.a
 *  com.applovin.impl.sdk.e.c
 *  com.applovin.impl.sdk.e.c$a
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 *  java.util.concurrent.Future
 */
package com.applovin.impl.sdk.e;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.c.a;
import com.applovin.impl.c.d;
import com.applovin.impl.c.i;
import com.applovin.impl.c.n;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.a.g;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.e.a;
import com.applovin.impl.sdk.e.b;
import com.applovin.impl.sdk.e.c;
import com.applovin.impl.sdk.e.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Future;

class h
extends f {
    private final com.applovin.impl.c.a j;

    public h(com.applovin.impl.c.a a2, o o2, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheVastAd", a2, o2, appLovinAdLoadListener);
        this.j = a2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void o() {
        if (this.b()) {
            return;
        }
        if (this.j.bb()) {
            d d2 = this.j.aV();
            if (d2 != null) {
                i i2 = d2.b();
                if (i2 != null) {
                    Uri uri = i2.b();
                    String string2 = uri != null ? uri.toString() : "";
                    String string3 = i2.c();
                    if (!URLUtil.isValidUrl((String)string2) && !StringUtils.isValidString(string3)) {
                        if (!y.a()) return;
                        this.h.d(this.g, "Companion ad does not have any resources attached. Skipping...");
                        return;
                    }
                    if (i2.a() == i.a.b) {
                        Uri uri2;
                        if (y.a()) {
                            y y2 = this.h;
                            String string4 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Caching static companion ad at ");
                            stringBuilder.append(string2);
                            stringBuilder.append("...");
                            y2.b(string4, stringBuilder.toString());
                        }
                        if ((uri2 = this.b(string2, (List<String>)Collections.emptyList(), false)) != null) {
                            i2.a(uri2);
                            this.j.a(true);
                            return;
                        }
                        if (!y.a()) return;
                        this.h.e(this.g, "Failed to cache static companion ad");
                        return;
                    }
                    if (i2.a() == i.a.d) {
                        if (StringUtils.isValidString(string2)) {
                            String string5;
                            if (y.a()) {
                                y y3 = this.h;
                                String string6 = this.g;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Begin caching HTML companion ad. Fetching from ");
                                stringBuilder.append(string2);
                                stringBuilder.append("...");
                                y3.b(string6, stringBuilder.toString());
                            }
                            if (StringUtils.isValidString(string5 = this.d(string2))) {
                                if (y.a()) {
                                    this.h.b(this.g, "HTML fetched. Caching HTML now...");
                                }
                                i2.a(this.a(string5, (List<String>)Collections.emptyList(), this.j));
                                this.j.a(true);
                                return;
                            }
                            if (!y.a()) return;
                            y y4 = this.h;
                            String string7 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unable to load companion ad resources from ");
                            stringBuilder.append(string2);
                            y4.e(string7, stringBuilder.toString());
                            return;
                        }
                        if (y.a()) {
                            y y5 = this.h;
                            String string8 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Caching provided HTML for companion ad. No fetch required. HTML: ");
                            stringBuilder.append(string3);
                            y5.b(string8, stringBuilder.toString());
                        }
                        i2.a(this.a(string3, (List<String>)Collections.emptyList(), this.j));
                        this.j.a(true);
                        return;
                    }
                    if (i2.a() != i.a.c || !y.a()) return;
                    this.h.b(this.g, "Skip caching of iFrame resource...");
                    return;
                }
                if (!y.a()) return;
                this.h.e(this.g, "Failed to retrieve non-video resources from companion ad. Skipping...");
                return;
            }
            if (!y.a()) return;
            this.h.b(this.g, "No companion ad provided. Skipping...");
            return;
        }
        if (!y.a()) return;
        this.h.b(this.g, "Companion ad caching disabled. Skipping...");
    }

    private void p() {
        if (this.b()) {
            return;
        }
        if (this.j.bc()) {
            com.applovin.impl.c.o o2;
            Uri uri;
            if (this.j.aT() != null && (o2 = this.j.aU()) != null && (uri = o2.b()) != null) {
                Uri uri2 = this.a(uri.toString(), (List<String>)Collections.emptyList(), false);
                if (uri2 != null) {
                    if (y.a()) {
                        y y2 = this.h;
                        String string2 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Video file successfully cached into: ");
                        stringBuilder.append((Object)uri2);
                        y2.b(string2, stringBuilder.toString());
                    }
                    o2.a(uri2);
                    return;
                }
                if (y.a()) {
                    y y3 = this.h;
                    String string3 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to cache video file: ");
                    stringBuilder.append((Object)o2);
                    y3.e(string3, stringBuilder.toString());
                    return;
                }
            }
        } else if (y.a()) {
            this.h.b(this.g, "Video caching disabled. Skipping...");
        }
    }

    private void q() {
        String string2;
        if (this.b()) {
            return;
        }
        if (this.j.ba() != null) {
            if (y.a()) {
                y y2 = this.h;
                String string3 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Begin caching HTML template. Fetching from ");
                stringBuilder.append((Object)this.j.ba());
                stringBuilder.append("...");
                y2.b(string3, stringBuilder.toString());
            }
            string2 = this.a(this.j.ba().toString(), this.j.L());
        } else {
            string2 = this.j.aZ();
        }
        if (StringUtils.isValidString(string2)) {
            String string4 = this.a(string2, this.j.L(), this.a);
            if (this.j.q() && this.j.isOpenMeasurementEnabled()) {
                string4 = this.f.ad().a(string4);
            }
            this.j.a(string4);
            if (y.a()) {
                y y3 = this.h;
                String string5 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Finish caching HTML template ");
                stringBuilder.append(this.j.aZ());
                stringBuilder.append(" for ad #");
                stringBuilder.append(this.j.getAdIdNumber());
                y3.b(string5, stringBuilder.toString());
                return;
            }
        } else if (y.a()) {
            this.h.b(this.g, "Unable to load HTML template");
        }
    }

    private void r() {
        Uri uri;
        Uri uri2;
        if (y.a()) {
            this.h.b(this.g, "Caching play & pause images...");
        }
        if ((uri = this.a(this.a.aH(), "play")) != null) {
            this.a.c(uri);
        }
        if ((uri2 = this.a(this.a.aI(), "pause")) != null) {
            this.a.d(uri2);
        }
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ad updated with playImageFilename = ");
            stringBuilder.append((Object)this.a.aH());
            stringBuilder.append(", pauseImageFilename = ");
            stringBuilder.append((Object)this.a.aI());
            y2.b(string2, stringBuilder.toString());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private a s() {
        if (!this.j.bb()) {
            if (!y.a()) return null;
            this.h.b(this.g, "Companion ad caching disabled. Skipping...");
            return null;
        }
        d d2 = this.j.aV();
        if (d2 == null) {
            if (!y.a()) return null;
            this.h.b(this.g, "No companion ad provided. Skipping...");
            return null;
        }
        final i i2 = d2.b();
        if (i2 == null) {
            if (!y.a()) return null;
            this.h.e(this.g, "Failed to retrieve non-video resources from companion ad. Skipping...");
            return null;
        }
        Uri uri = i2.b();
        String string2 = uri != null ? uri.toString() : "";
        String string3 = string2;
        String string4 = i2.c();
        if (!URLUtil.isValidUrl((String)string3) && !StringUtils.isValidString(string4)) {
            if (!y.a()) return null;
            this.h.d(this.g, "Companion ad does not have any resources attached. Skipping...");
            return null;
        }
        if (i2.a() == i.a.b) {
            if (!y.a()) return new c(string3, (e)this.j, Collections.emptyList(), false, this.b, this.f, new c.a(){

                public void a(Uri uri) {
                    if (uri != null) {
                        i2.a(uri);
                        h.this.j.a(true);
                        return;
                    }
                    if (y.a()) {
                        h.this.h.e(h.this.g, "Failed to cache static companion ad");
                    }
                }
            });
            y y2 = this.h;
            String string5 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Caching static companion ad at ");
            stringBuilder.append(string3);
            stringBuilder.append("...");
            y2.b(string5, stringBuilder.toString());
            return new c(string3, (e)this.j, Collections.emptyList(), false, this.b, this.f, new /* invalid duplicate definition of identical inner class */);
        }
        if (i2.a() == i.a.d) {
            if (StringUtils.isValidString(string3)) {
                String string6;
                if (y.a()) {
                    y y3 = this.h;
                    String string7 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Begin caching HTML companion ad. Fetching from ");
                    stringBuilder.append(string3);
                    stringBuilder.append("...");
                    y3.b(string7, stringBuilder.toString());
                }
                if (StringUtils.isValidString(string6 = this.d(string3))) {
                    if (!y.a()) return this.a(string6, (List<String>)Collections.emptyList(), new f.a(){

                        @Override
                        public void a(String string2) {
                            i2.a(string2);
                            h.this.j.a(true);
                        }
                    });
                    this.h.b(this.g, "HTML fetched. Caching HTML now...");
                    return this.a(string6, (List<String>)Collections.emptyList(), new /* invalid duplicate definition of identical inner class */);
                }
                if (!y.a()) return null;
                y y4 = this.h;
                String string8 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to load companion ad resources from ");
                stringBuilder.append(string3);
                y4.e(string8, stringBuilder.toString());
                return null;
            }
            if (!y.a()) return this.a(string4, (List<String>)Collections.emptyList(), new f.a(){

                @Override
                public void a(String string2) {
                    i2.a(string2);
                    h.this.j.a(true);
                }
            });
            y y5 = this.h;
            String string9 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Caching provided HTML for companion ad. No fetch required. HTML: ");
            stringBuilder.append(string4);
            y5.b(string9, stringBuilder.toString());
            return this.a(string4, (List<String>)Collections.emptyList(), new /* invalid duplicate definition of identical inner class */);
        }
        if (i2.a() != i.a.c) return null;
        if (!y.a()) return null;
        this.h.b(this.g, "Skip caching of iFrame resource...");
        return null;
    }

    @Override
    void j() {
        this.j.g().e();
        super.j();
    }

    @Override
    void k() {
        this.j.g().c();
        super.k();
    }

    protected List<c> l() {
        if (y.a()) {
            this.h.b(this.g, "Caching play & pause images...");
        }
        ArrayList arrayList = new ArrayList();
        if (this.a.aH() != null) {
            arrayList.add((Object)this.a(this.a.aH().toString(), new c.a(){

                public void a(Uri uri) {
                    h.this.a.c(uri);
                    if (y.a()) {
                        y y2 = h.this.h;
                        String string2 = h.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ad updated with playImageUri = ");
                        stringBuilder.append((Object)uri);
                        y2.b(string2, stringBuilder.toString());
                    }
                }
            }));
        }
        if (this.a.aI() != null) {
            arrayList.add((Object)this.a(this.a.aI().toString(), new c.a(){

                public void a(Uri uri) {
                    h.this.a.d(uri);
                    if (y.a()) {
                        y y2 = h.this.h;
                        String string2 = h.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ad updated with pauseImageUri = ");
                        stringBuilder.append((Object)uri);
                        y2.b(string2, stringBuilder.toString());
                    }
                }
            }));
        }
        return arrayList;
    }

    protected c m() {
        if (!this.j.bc()) {
            if (y.a()) {
                this.h.b(this.g, "Video caching disabled. Skipping...");
            }
            return null;
        }
        if (this.j.aT() == null) {
            return null;
        }
        final com.applovin.impl.c.o o2 = this.j.aU();
        if (o2 == null) {
            return null;
        }
        Uri uri = o2.b();
        if (uri == null) {
            return null;
        }
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Caching video file ");
            stringBuilder.append((Object)o2);
            stringBuilder.append(" creative...");
            y2.b(string2, stringBuilder.toString());
        }
        return this.a(uri.toString(), (List<String>)Collections.emptyList(), false, new c.a(){

            public void a(Uri uri) {
                if (uri != null) {
                    if (y.a()) {
                        y y2 = h.this.h;
                        String string2 = h.this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Video file successfully cached into: ");
                        stringBuilder.append((Object)uri);
                        y2.b(string2, stringBuilder.toString());
                    }
                    o2.a(uri);
                    return;
                }
                if (y.a()) {
                    y y3 = h.this.h;
                    String string3 = h.this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to cache video file: ");
                    stringBuilder.append((Object)o2);
                    y3.e(string3, stringBuilder.toString());
                }
            }
        });
    }

    protected b n() {
        if (TextUtils.isEmpty((CharSequence)this.j.aZ())) {
            if (y.a()) {
                this.h.b(this.g, "Unable to load HTML template");
            }
            return null;
        }
        return this.a(this.j.aZ(), this.j.L(), new f.a(){

            @Override
            public void a(String string2) {
                if (h.this.j.q() && h.this.j.isOpenMeasurementEnabled()) {
                    string2 = h.this.f.ad().a(string2);
                }
                h.this.j.a(string2);
                if (y.a()) {
                    y y2 = h.this.h;
                    String string3 = h.this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Finish caching HTML template ");
                    stringBuilder.append(h.this.j.aZ());
                    stringBuilder.append(" for ad #");
                    stringBuilder.append(h.this.j.getAdIdNumber());
                    y2.b(string3, stringBuilder.toString());
                }
            }
        });
    }

    @Override
    public void run() {
        super.run();
        boolean bl = this.j.f();
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Begin caching for VAST ");
            String string3 = bl ? "streaming " : "";
            stringBuilder.append(string3);
            stringBuilder.append("ad #");
            stringBuilder.append(this.a.getAdIdNumber());
            stringBuilder.append("...");
            y2.b(string2, stringBuilder.toString());
        }
        if (bl) {
            if (((Boolean)this.f.a(com.applovin.impl.sdk.c.b.bH)).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.h());
                arrayList.addAll(this.l());
                this.a((List<a>)arrayList);
                if (this.j.m()) {
                    c c2;
                    b b2;
                    this.k();
                    ArrayList arrayList2 = new ArrayList();
                    a a2 = this.s();
                    if (a2 != null) {
                        arrayList2.add((Object)a2);
                    }
                    if ((b2 = this.n()) != null) {
                        arrayList2.add((Object)b2);
                    }
                    if ((c2 = this.m()) != null) {
                        arrayList2.add((Object)c2);
                    }
                    this.a((List<a>)arrayList2);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    if (this.j.l() == a.b.a) {
                        b b3;
                        a a3 = this.s();
                        if (a3 != null) {
                            arrayList3.add((Object)a3);
                        }
                        if ((b3 = this.n()) != null) {
                            arrayList3.add((Object)b3);
                        }
                        this.a((List<a>)arrayList3);
                        this.k();
                        c c3 = this.m();
                        if (c3 != null) {
                            arrayList4.add((Object)c3);
                        }
                        this.a((List<a>)arrayList4);
                    } else {
                        b b4;
                        c c4 = this.m();
                        if (c4 != null) {
                            arrayList3.add((Object)c4);
                        }
                        this.a((List<a>)arrayList3);
                        this.k();
                        a a4 = this.s();
                        if (a4 != null) {
                            arrayList4.add((Object)a4);
                        }
                        if ((b4 = this.n()) != null) {
                            arrayList4.add((Object)b4);
                        }
                        this.a((List<a>)arrayList4);
                    }
                }
            } else {
                this.i();
                this.r();
                if (this.j.m()) {
                    this.k();
                }
                if (this.j.l() == a.b.a) {
                    this.o();
                    this.q();
                } else {
                    this.p();
                }
                if (!this.j.m()) {
                    this.k();
                }
                if (this.j.l() == a.b.a) {
                    this.p();
                } else {
                    this.o();
                    this.q();
                }
            }
        } else if (((Boolean)this.f.a(com.applovin.impl.sdk.c.b.bH)).booleanValue()) {
            b b5;
            c c5;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.l());
            arrayList.addAll(this.h());
            a a5 = this.s();
            if (a5 != null) {
                arrayList.add((Object)a5);
            }
            if ((c5 = this.m()) != null) {
                arrayList.add((Object)c5);
            }
            if ((b5 = this.n()) != null) {
                arrayList.add((Object)b5);
            }
            this.a((List<a>)arrayList);
            this.k();
        } else {
            this.i();
            this.r();
            this.o();
            this.p();
            this.q();
            this.k();
        }
        if (y.a()) {
            y y3 = this.h;
            String string4 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Finished caching VAST ad #");
            stringBuilder.append(this.j.getAdIdNumber());
            y3.b(string4, stringBuilder.toString());
        }
        long l2 = System.currentTimeMillis() - this.j.getCreatedAtMillis();
        com.applovin.impl.sdk.d.d.a(this.j, this.f);
        com.applovin.impl.sdk.d.d.a(l2, (AppLovinAdBase)this.j, this.f);
        this.a(this.j);
        this.j.b();
        this.a();
    }

}

