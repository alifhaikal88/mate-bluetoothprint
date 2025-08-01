/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bykv.vk.openvk.component.video.api.c.c
 *  com.bykv.vk.openvk.component.video.api.e.b
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.o
 *  com.bytedance.sdk.component.utils.v
 *  com.bytedance.sdk.component.utils.v$a
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener
 *  com.bytedance.sdk.openadsdk.common.b
 *  com.bytedance.sdk.openadsdk.component.reward.b
 *  com.bytedance.sdk.openadsdk.component.reward.d
 *  com.bytedance.sdk.openadsdk.component.reward.d$a
 *  com.bytedance.sdk.openadsdk.component.reward.f
 *  com.bytedance.sdk.openadsdk.component.reward.n
 *  com.bytedance.sdk.openadsdk.core.g
 *  com.bytedance.sdk.openadsdk.core.model.b
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.p
 *  com.bytedance.sdk.openadsdk.core.p$a
 *  com.bytedance.sdk.openadsdk.core.video.a.b
 *  com.bytedance.sdk.openadsdk.core.video.b.a
 *  com.bytedance.sdk.openadsdk.core.video.b.a$a
 *  com.bytedance.sdk.openadsdk.j.a
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.e.a;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.o;
import com.bytedance.sdk.component.utils.v;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.component.reward.d;
import com.bytedance.sdk.openadsdk.component.reward.f;
import com.bytedance.sdk.openadsdk.component.reward.n;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.s;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.video.b.a;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public class e {
    private static volatile e a;
    private final Context b;
    private final AtomicBoolean c = new AtomicBoolean(false);
    private final List<b> d = Collections.synchronizedList((List)new ArrayList());
    private h e;
    private final v.a f = new v.a(){

        public void a(Context context, Intent intent, boolean bl, int n2) {
            if (!bl) {
                return;
            }
            if (e.this.e == null) {
                e e2 = e.this;
                e2.e = (h)new com.bytedance.sdk.openadsdk.component.reward.b("fsv net connect task", e2.d);
            }
            com.bytedance.sdk.component.utils.h.a().post((Runnable)e.this.e);
        }
    };

    private e(Context context) {
        Context context2 = context == null ? com.bytedance.sdk.openadsdk.core.o.a() : context.getApplicationContext();
        this.b = context2;
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static e a(Context context) {
        if (a != null) return a;
        Class<e> class_ = e.class;
        synchronized (e.class) {
            if (a != null) return a;
            a = new e(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    private void a(final AdSlot adSlot, boolean bl, com.bytedance.sdk.openadsdk.common.b b2) {
        final ab ab2 = ab.a();
        if (bl) {
            this.a(adSlot, true, ab2, b2);
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.a a2 = d.a((Context)this.b).b(adSlot.getCodeId());
        if (a2 != null && a2.d()) {
            n n2 = new n(this.b, a2);
            if (!a2.f() && !t.k(a2.e())) {
                n2.b();
            }
            int n3 = 0;
            if (b2 != null) {
                if (!a2.f() && b2 instanceof PAGInterstitialAdLoadListener && com.bytedance.sdk.openadsdk.core.o.d().s() == 0) {
                    ((PAGInterstitialAdLoadListener)b2).onAdLoaded((Object)n2.a());
                }
                a a3 = new a(b2, a2);
                int n4 = 0;
                do {
                    int n5 = a2.c().size();
                    n3 = 0;
                    if (n4 >= n5) break;
                    this.a((q)a2.c().get(n4), adSlot, a3, ab2, n2, a2.f());
                    ++n4;
                } while (true);
            }
            while (n3 < a2.c().size()) {
                final q q2 = (q)a2.c().get(n3);
                com.bytedance.sdk.openadsdk.core.video.b.a.a().a(q2, new a.a(){

                    public void a(boolean bl) {
                        if (t.k(q2)) {
                            c.b(q2, ac.c(adSlot.getDurationSlotType()), ab2);
                        }
                    }
                });
                ++n3;
            }
            l.b((String)"ScreenVideoLoadM", (String)"get cache data success");
            l.b((String)"bidding", (String)"full video get cache data success");
            return;
        }
        this.a(adSlot, false, ab2, b2);
    }

    private void a(final AdSlot adSlot, final boolean bl, final ab ab2, final com.bytedance.sdk.openadsdk.common.b b2) {
        final long l2 = System.currentTimeMillis();
        s s2 = new s();
        int n2 = bl ? 2 : 1;
        s2.c = n2;
        if (com.bytedance.sdk.openadsdk.core.o.d().k(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            s2.f = 2;
        }
        p p2 = com.bytedance.sdk.openadsdk.core.o.c();
        p.a a2 = new p.a(){

            public void a(int n2, String string) {
                com.bytedance.sdk.openadsdk.common.b b22;
                if (!bl && (b22 = b2) != null) {
                    b22.onError(n2, string);
                }
            }

            public void a(com.bytedance.sdk.openadsdk.core.model.a a2, com.bytedance.sdk.openadsdk.core.model.b b22) {
                com.bytedance.sdk.openadsdk.common.b b3;
                if (a2.c() != null && !a2.c().isEmpty()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("get material data success isPreload=");
                    stringBuilder.append(bl);
                    l.b((String)"ScreenVideoLoadM", (String)stringBuilder.toString());
                    n n2 = new n(e.this.b, a2);
                    if (!bl) {
                        if (!TextUtils.isEmpty((CharSequence)adSlot.getBidAdm())) {
                            long l22 = System.currentTimeMillis() - l2;
                            c.c(a2.e(), "fullscreen_interstitial_ad", l22);
                        }
                        if (!a2.f() && b2 instanceof PAGInterstitialAdLoadListener && com.bytedance.sdk.openadsdk.core.o.d().s() == 0) {
                            ((PAGInterstitialAdLoadListener)b2).onAdLoaded((Object)n2.a());
                        }
                    }
                    a a3 = new a(b2, a2);
                    for (int i2 = 0; i2 < a2.c().size(); ++i2) {
                        e.this.a(a2, (q)a2.c().get(i2), n2, adSlot, bl, ab2, a3, a2.f());
                    }
                } else if (!bl && (b3 = b2) != null) {
                    b3.onError(-3, g.a((int)-3));
                    b22.a(-3);
                    com.bytedance.sdk.openadsdk.core.model.b.a((com.bytedance.sdk.openadsdk.core.model.b)b22);
                }
            }
        };
        p2.a(adSlot, s2, 8, a2);
    }

    private void a(b b2) {
        if (b2 == null) {
            return;
        }
        if (this.d.size() >= 1) {
            this.d.remove(0);
        }
        this.d.add((Object)b2);
    }

    private void a(final com.bytedance.sdk.openadsdk.core.model.a a2, final q q2, final n n2, final AdSlot adSlot, final boolean bl, final ab ab2, final a a3, final boolean bl2) {
        int n3;
        block7 : {
            int n4;
            block5 : {
                block3 : {
                    block6 : {
                        block4 : {
                            com.bytedance.sdk.openadsdk.core.video.b.a a4 = com.bytedance.sdk.openadsdk.core.video.b.a.a();
                            a.a a5 = new a.a(){

                                public void a(boolean bl2) {
                                    q q22;
                                    if (!bl && (q22 = q2) != null && t.k(q22)) {
                                        c.b(q2, ac.c(adSlot.getDurationSlotType()), ab2);
                                    }
                                }
                            };
                            a4.a(q2, a5);
                            n4 = 1;
                            if (bl && !t.k(q2) && q.c(q2) && com.bytedance.sdk.openadsdk.core.o.d().z((String)adSlot.getCodeId()).d == n4 && !o.d((Context)this.b)) {
                                this.a(new b(q2, adSlot));
                                return;
                            }
                            if (a3 == null || !bl2 && com.bytedance.sdk.openadsdk.core.o.d().s() != n4) {
                                n4 = 0;
                            }
                            if (t.k(q2) || !q.c(q2)) break block3;
                            if (Build.VERSION.SDK_INT < 23) break block4;
                            final com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
                            if (b2 == null) break block5;
                            com.bytedance.sdk.openadsdk.core.video.a.b b3 = q.a(CacheDirFactory.getICacheDir((int)q2.aK()).a(), q2);
                            b3.a("material_meta", (Object)q2);
                            b3.a("ad_slot", (Object)adSlot);
                            l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog: preload video ");
                            com.bykv.vk.openvk.component.video.api.e.b b4 = new com.bykv.vk.openvk.component.video.api.e.b(){

                                public void a(com.bykv.vk.openvk.component.video.api.c.c c2, int n22) {
                                    l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog:  onVideoPreloadSuccess");
                                    if (!bl) {
                                        l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog: onFullScreenVideoCached");
                                        c.b(q2, ac.c(adSlot.getDurationSlotType()), ab2);
                                        if (a3 != null && (bl2 || com.bytedance.sdk.openadsdk.core.o.d().s() == 1)) {
                                            a3.a((PAGInterstitialAd)n2.a());
                                            return;
                                        }
                                    } else {
                                        d.a((Context)e.this.b).a(adSlot, a2);
                                        l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog:  ad json save");
                                    }
                                }

                                public void a(com.bykv.vk.openvk.component.video.api.c.c c2, int n22, String string) {
                                    l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog:  onVideoPreloadFail");
                                    if (b2.u()) {
                                        c.b(q2, ac.c(adSlot.getDurationSlotType()), ab2);
                                    }
                                    if (a3 != null && (bl2 || com.bytedance.sdk.openadsdk.core.o.d().s() == 1)) {
                                        a3.onError(n22, string);
                                    }
                                }
                            };
                            com.bytedance.sdk.openadsdk.core.video.d.a.a((com.bykv.vk.openvk.component.video.api.c.c)b3, (a.a)b4);
                            break block6;
                        }
                        d d2 = d.a((Context)this.b);
                        d.a<Object> a6 = new d.a<Object>(){

                            public void a(boolean bl3, Object object) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("download video file: ");
                                stringBuilder.append(bl3);
                                stringBuilder.append(", preload: ");
                                stringBuilder.append(bl);
                                l.b((String)"ScreenVideoLoadM", (String)stringBuilder.toString());
                                if (bl3) {
                                    n2.b();
                                }
                                if (!bl) {
                                    if (bl3) {
                                        c.b(q2, ac.c(adSlot.getDurationSlotType()), ab2);
                                        if (a3 != null && (bl2 || com.bytedance.sdk.openadsdk.core.o.d().s() == 1)) {
                                            a3.a((PAGInterstitialAd)n2.a());
                                            return;
                                        }
                                    } else if (a3 != null && (bl2 || com.bytedance.sdk.openadsdk.core.o.d().s() == 1)) {
                                        a3.onError(-1, "");
                                        return;
                                    }
                                } else if (bl3) {
                                    d.a((Context)e.this.b).a(adSlot, a2);
                                }
                            }
                        };
                        d2.a(q2, (d.a)a6);
                    }
                    n3 = 0;
                    break block7;
                }
                d.a((Context)this.b).a(adSlot, a2);
            }
            n3 = n4;
        }
        if (n3 != 0) {
            a3.onAdLoaded((Object)n2.a());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(final q q2, final AdSlot adSlot, final a a2, final ab ab2, final n n2, final boolean bl) {
        int n3 = 1;
        if (a2 == null || !bl && com.bytedance.sdk.openadsdk.core.o.d().s() != n3) {
            n3 = 0;
        }
        if (!t.k(q2) && q.c(q2)) {
            if (Build.VERSION.SDK_INT >= 23) {
                final com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
                com.bytedance.sdk.openadsdk.core.video.a.b b3 = q.a(CacheDirFactory.getICacheDir((int)q2.aK()).a(), q2);
                b3.a("material_meta", (Object)q2);
                b3.a("ad_slot", (Object)adSlot);
                com.bykv.vk.openvk.component.video.api.e.b b4 = new com.bykv.vk.openvk.component.video.api.e.b(){

                    public void a(com.bykv.vk.openvk.component.video.api.c.c c2, int n22) {
                        c.b(q2, ac.c(adSlot.getDurationSlotType()), ab2);
                        if (a2 != null && (bl || com.bytedance.sdk.openadsdk.core.o.d().s() == 1)) {
                            a2.a((PAGInterstitialAd)n2.a());
                        }
                    }

                    public void a(com.bykv.vk.openvk.component.video.api.c.c c2, int n22, String string) {
                        l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog: Cached ad onVideoPreloadFail");
                        if (b2.u()) {
                            c.b(q2, ac.c(adSlot.getDurationSlotType()), ab2);
                        }
                        if (a2 != null && (bl || com.bytedance.sdk.openadsdk.core.o.d().s() == 1)) {
                            a2.onError(n22, string);
                        }
                    }
                };
                com.bytedance.sdk.openadsdk.core.video.d.a.a((com.bykv.vk.openvk.component.video.api.c.c)b3, (a.a)b4);
                return;
            }
            c.b(q2, ac.c(adSlot.getDurationSlotType()), ab2);
        }
        int n4 = n3;
        if (n4 == 0) return;
        a2.onAdLoaded((Object)n2.a());
    }

    private void b() {
        if (this.c.get()) {
            return;
        }
        this.c.set(true);
        v.a((v.a)this.f, (Context)this.b);
    }

    private void c() {
        if (!this.c.get()) {
            return;
        }
        this.c.set(false);
        try {
            v.a((v.a)this.f);
        }
        catch (Exception exception) {}
    }

    public void a() {
        try {
            d.a((Context)this.b).a();
        }
        catch (Throwable throwable) {}
    }

    public void a(AdSlot adSlot) {
        if (adSlot != null) {
            if (TextUtils.isEmpty((CharSequence)adSlot.getCodeId())) {
                return;
            }
            if (d.a((Context)this.b).b(adSlot.getCodeId()) != null) {
                return;
            }
            this.b(adSlot);
        }
    }

    public void a(AdSlot adSlot, com.bytedance.sdk.openadsdk.common.b b2) {
        this.a(adSlot, false, b2);
    }

    public void a(String string) {
        d.a((Context)this.b).a(string);
    }

    public void b(AdSlot adSlot) {
        if (adSlot != null && !TextUtils.isEmpty((CharSequence)adSlot.getBidAdm())) {
            return;
        }
        this.a(adSlot, true, null);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.e != null) {
            try {
                com.bytedance.sdk.component.utils.h.a().removeCallbacks((Runnable)this.e);
            }
            catch (Exception exception) {}
            this.e = null;
        }
        this.c();
    }

    private static class a
    implements PAGInterstitialAdLoadListener {
        private final com.bytedance.sdk.openadsdk.common.b a;
        private final AtomicBoolean b = new AtomicBoolean(false);
        private final AtomicInteger c;
        private final com.bytedance.sdk.openadsdk.core.model.a d;

        private a(com.bytedance.sdk.openadsdk.common.b b2, com.bytedance.sdk.openadsdk.core.model.a a2) {
            this.a = b2;
            this.d = a2;
            this.c = new AtomicInteger(this.a());
        }

        private int a() {
            int n2;
            boolean bl = this.d.d();
            if (bl) {
                int n3 = 0;
                for (n2 = 0; n2 < this.d.c().size(); ++n2) {
                    q q2 = (q)this.d.c().get(n2);
                    if (q2 == null || t.k(q2) || q2.K() == null) continue;
                    ++n3;
                }
                n2 = n3;
            }
            return n2;
        }

        public void a(PAGInterstitialAd pAGInterstitialAd) {
            this.c.decrementAndGet();
            if (this.a instanceof PAGInterstitialAdLoadListener && this.b.compareAndSet(false, true)) {
                ((PAGInterstitialAdLoadListener)this.a).onAdLoaded((Object)pAGInterstitialAd);
            }
        }

        public /* synthetic */ void onAdLoaded(Object object) {
            this.a((PAGInterstitialAd)object);
        }

        public void onError(int n2, String string) {
            if (this.c.decrementAndGet() <= 0 && this.b.compareAndSet(false, true)) {
                this.a.onError(n2, string);
                com.bytedance.sdk.openadsdk.j.b.a((String)"choose_ad_load_error", (boolean)false, (com.bytedance.sdk.openadsdk.j.a)new com.bytedance.sdk.openadsdk.j.a(){

                    public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", (Object)a.this.d.a());
                        return com.bytedance.sdk.openadsdk.j.a.b.b().a("choose_ad_load_error").b(jSONObject.toString());
                    }
                });
            }
        }

    }

    private static class b
    extends h {
        q a;
        AdSlot b;
        com.bytedance.sdk.openadsdk.core.model.a c;

        b(q q2, AdSlot adSlot) {
            super("Fullscreen Task");
            this.a = q2;
            this.b = adSlot;
        }

        public void run() {
            if (this.a == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (this.a.K() != null) {
                    com.bytedance.sdk.openadsdk.core.video.a.b b2 = q.a(CacheDirFactory.getICacheDir((int)this.a.aK()).a(), this.a);
                    b2.a("material_meta", (Object)this.a);
                    b2.a("ad_slot", (Object)this.b);
                    l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog: preload video ");
                    com.bytedance.sdk.openadsdk.core.video.d.a.a((com.bykv.vk.openvk.component.video.api.c.c)b2, (a.a)new com.bykv.vk.openvk.component.video.api.e.b(){

                        public void a(com.bykv.vk.openvk.component.video.api.c.c c2, int n2) {
                            d.a((Context)com.bytedance.sdk.openadsdk.core.o.a()).a(b.this.b, b.this.c);
                            l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog: preload video success with net change ");
                        }

                        public void a(com.bykv.vk.openvk.component.video.api.c.c c2, int n2, String string) {
                            l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog: preload video success with net fail with net change ");
                        }
                    });
                    return;
                }
            } else {
                d.a((Context)com.bytedance.sdk.openadsdk.core.o.a()).a(this.a, (d.a)new d.a<Object>(){

                    public void a(boolean bl, Object object) {
                        if (bl) {
                            d.a((Context)com.bytedance.sdk.openadsdk.core.o.a()).a(b.this.b, b.this.c);
                            l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog: preload video success with net change ");
                            return;
                        }
                        l.c((String)"ScreenVideoLoadM", (String)"FullScreenLog: preload video success with net fail ");
                    }
                });
            }
        }

    }

}

