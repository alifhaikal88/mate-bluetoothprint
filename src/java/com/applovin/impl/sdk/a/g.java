/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.webkit.WebView
 *  com.iab.omid.library.applovin.adsession.AdSession
 *  com.iab.omid.library.applovin.adsession.AdSessionConfiguration
 *  com.iab.omid.library.applovin.adsession.AdSessionContext
 *  com.iab.omid.library.applovin.adsession.CreativeType
 *  com.iab.omid.library.applovin.adsession.ImpressionType
 *  com.iab.omid.library.applovin.adsession.Owner
 *  com.iab.omid.library.applovin.adsession.Partner
 *  com.iab.omid.library.applovin.adsession.VerificationScriptResource
 *  com.iab.omid.library.applovin.adsession.media.MediaEvents
 *  com.iab.omid.library.applovin.adsession.media.Position
 *  com.iab.omid.library.applovin.adsession.media.VastProperties
 *  java.lang.AssertionError
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.net.URL
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk.a;

import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.a.a;
import com.applovin.impl.a.c;
import com.applovin.impl.a.j;
import com.applovin.impl.a.l;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.a.b;
import com.applovin.impl.sdk.a.f;
import com.applovin.impl.sdk.a.g;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.w;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.Partner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.adsession.media.Position;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public class g
extends b {
    static final /* synthetic */ boolean h;
    private final a i;
    private final AtomicBoolean j = new AtomicBoolean();
    private MediaEvents k;
    private final VastProperties l;
    private final AtomicBoolean m = new AtomicBoolean();
    private final AtomicBoolean n = new AtomicBoolean();
    private final AtomicBoolean o = new AtomicBoolean();
    private final AtomicBoolean p = new AtomicBoolean();

    static {
        h = true ^ g.class.desiredAssertionStatus();
    }

    public g(a a2) {
        super(a2);
        this.i = a2;
        float f2 = a2.e();
        VastProperties vastProperties = a2.e() == -1L ? VastProperties.createVastPropertiesForNonSkippableMedia((boolean)true, (Position)Position.STANDALONE) : VastProperties.createVastPropertiesForSkippableMedia((float)f2, (boolean)true, (Position)Position.STANDALONE);
        this.l = vastProperties;
    }

    static /* synthetic */ VastProperties a(g g2) {
        return g2.l;
    }

    static /* synthetic */ MediaEvents b(g g2) {
        return g2.k;
    }

    @Override
    protected AdSessionConfiguration a() {
        try {
            AdSessionConfiguration adSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration((CreativeType)CreativeType.VIDEO, (ImpressionType)ImpressionType.BEGIN_TO_RENDER, (Owner)Owner.NATIVE, (Owner)Owner.NATIVE, (boolean)false);
            return adSessionConfiguration;
        }
        catch (Throwable throwable) {
            if (w.a()) {
                this.c.b(this.d, "Failed to create ad session configuration", throwable);
            }
            return null;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    protected AdSessionContext a(WebView var1_1) {
        if (!g.h) {
            if (this.i.aR() == null) throw new AssertionError();
        }
        var2_2 = new ArrayList();
        var3_3 = this.i.aR().a().iterator();
        block4 : do {
            block14 : {
                block12 : {
                    block11 : {
                        block13 : {
                            if (!var3_3.hasNext()) break block11;
                            var7_4 = (com.applovin.impl.a.b)var3_3.next();
                            var8_5 = var7_4.b();
                            if (var8_5.isEmpty()) break block12;
                            var9_6 = new ArrayList();
                            for (com.applovin.impl.a.g var24_19 : var8_5) {
                                if (!"omid".equalsIgnoreCase(var24_19.a())) continue;
                                var9_6.add((Object)var24_19);
                            }
                            if (!var9_6.isEmpty()) break block13;
                            var19_15 = var7_4.d();
                            var20_16 = com.applovin.impl.a.f.c;
                            ** GOTO lbl39
                        }
                        var11_8 = new ArrayList();
                        var12_9 = var9_6.iterator();
                        break block14;
                    }
                    var4_20 = this.b.al().e();
                    if (TextUtils.isEmpty((CharSequence)var4_20)) {
                        if (w.a() == false) return null;
                        this.c.e(this.d, "JavaScript SDK content not loaded successfully");
                        return null;
                    }
                    try {
                        return AdSessionContext.createNativeAdSessionContext((Partner)this.b.al().d(), (String)var4_20, (List)var2_2, (String)this.i.getOpenMeasurementContentUrl(), (String)this.i.getOpenMeasurementCustomReferenceData());
                    }
                    catch (Throwable var5_22) {
                        if (w.a() == false) return null;
                        this.c.b(this.d, "Failed to create ad session context", var5_22);
                        return null;
                    }
                }
lbl36: // 3 sources:
                do {
                    var19_15 = var7_4.d();
                    var20_16 = com.applovin.impl.a.f.d;
lbl39: // 2 sources:
                    l.a(var19_15, var20_16, this.b);
                    continue block4;
                    break;
                } while (true);
            }
            while (var12_9.hasNext()) {
                var21_17 = (com.applovin.impl.a.g)var12_9.next();
                try {
                    var11_8.add((Object)new URL(var21_17.b()));
                }
                catch (Throwable var22_18) {
                    if (!w.a()) continue;
                    this.c.b(this.d, "Failed to parse JavaScript resource url", var22_18);
                }
            }
            if (var11_8.isEmpty()) ** GOTO lbl36
            var13_10 = var7_4.c();
            var14_11 = var7_4.a();
            if (StringUtils.isValidString(var13_10) && !StringUtils.isValidString(var14_11)) ** continue;
            var15_12 = var11_8.iterator();
            do {
                if (var15_12.hasNext()) ** break;
                continue block4;
                var16_13 = (URL)var15_12.next();
                var17_14 = StringUtils.isValidString(var13_10) != false ? VerificationScriptResource.createVerificationScriptResourceWithParameters((String)var14_11, (URL)var16_13, (String)var13_10) : VerificationScriptResource.createVerificationScriptResourceWithoutParameters((URL)var16_13);
                var2_2.add((Object)var17_14);
            } while (true);
            break;
        } while (true);
    }

    public void a(float f2, boolean bl) {
        if (this.m.compareAndSet(false, true)) {
            this.a("track started", new Runnable(this, f2, bl){
                final /* synthetic */ float a;
                final /* synthetic */ boolean b;
                final /* synthetic */ g c;
                {
                    this.c = g2;
                    this.a = f2;
                    this.b = bl;
                }

                public void run() {
                    MediaEvents mediaEvents = g.b(this.c);
                    float f2 = this.a;
                    float f3 = this.b ? 0.0f : 1.0f;
                    mediaEvents.start(f2, f3);
                }
            });
        }
    }

    @Override
    protected void a(AdSession adSession) {
        try {
            this.k = MediaEvents.createMediaEvents((AdSession)adSession);
            return;
        }
        catch (Throwable throwable) {
            if (w.a()) {
                this.c.b(this.d, "Failed to create media events", throwable);
            }
            return;
        }
    }

    public void a(boolean bl) {
        this.a("track volume changed", new Runnable(this, bl){
            final /* synthetic */ boolean a;
            final /* synthetic */ g b;
            {
                this.b = g2;
                this.a = bl;
            }

            public void run() {
                MediaEvents mediaEvents = g.b(this.b);
                float f2 = this.a ? 0.0f : 1.0f;
                mediaEvents.volumeChange(f2);
            }
        });
    }

    @Override
    public void c() {
        this.a("track loaded", new Runnable(this){
            final /* synthetic */ g a;
            {
                this.a = g2;
            }

            public void run() {
                this.a.g.loaded(g.a(this.a));
            }
        });
    }

    public void f() {
        if (this.n.compareAndSet(false, true)) {
            this.a("track first quartile", new Runnable(this){
                final /* synthetic */ g a;
                {
                    this.a = g2;
                }

                public void run() {
                    g.b(this.a).firstQuartile();
                }
            });
        }
    }

    public void g() {
        if (this.o.compareAndSet(false, true)) {
            this.a("track midpoint", new Runnable(this){
                final /* synthetic */ g a;
                {
                    this.a = g2;
                }

                public void run() {
                    g.b(this.a).midpoint();
                }
            });
        }
    }

    public void h() {
        if (this.p.compareAndSet(false, true)) {
            this.a("track third quartile", new Runnable(this){
                final /* synthetic */ g a;
                {
                    this.a = g2;
                }

                public void run() {
                    g.b(this.a).thirdQuartile();
                }
            });
        }
    }

    public void i() {
        this.a("track completed", new Runnable(this){
            final /* synthetic */ g a;
            {
                this.a = g2;
            }

            public void run() {
                g.b(this.a).complete();
            }
        });
    }

    public void j() {
        this.a("track paused", new Runnable(this){
            final /* synthetic */ g a;
            {
                this.a = g2;
            }

            public void run() {
                g.b(this.a).pause();
            }
        });
    }

    public void k() {
        this.a("track resumed", new Runnable(this){
            final /* synthetic */ g a;
            {
                this.a = g2;
            }

            public void run() {
                g.b(this.a).resume();
            }
        });
    }

    public void l() {
        if (this.j.compareAndSet(false, true)) {
            this.a("buffer started", new Runnable(this){
                final /* synthetic */ g a;
                {
                    this.a = g2;
                }

                public void run() {
                    g.b(this.a).bufferStart();
                }
            });
        }
    }

    public void m() {
        if (this.j.compareAndSet(true, false)) {
            this.a("buffer finished", new Runnable(this){
                final /* synthetic */ g a;
                {
                    this.a = g2;
                }

                public void run() {
                    g.b(this.a).bufferFinish();
                }
            });
        }
    }

    public void n() {
        this.a("track skipped", new Runnable(this){
            final /* synthetic */ g a;
            {
                this.a = g2;
            }

            public void run() {
                g.b(this.a).skipped();
            }
        });
    }

    public void o() {
        this.a("track clicked", new Runnable(this){
            final /* synthetic */ g a;
            {
                this.a = g2;
            }

            public void run() {
                g.b(this.a).adUserInteraction(com.iab.omid.library.applovin.adsession.media.InteractionType.CLICK);
            }
        });
    }
}

