/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  android.view.View
 *  android.webkit.WebView
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.z0
 *  com.iab.omid.library.adcolony.adsession.AdEvents
 *  com.iab.omid.library.adcolony.adsession.AdSession
 *  com.iab.omid.library.adcolony.adsession.AdSessionConfiguration
 *  com.iab.omid.library.adcolony.adsession.AdSessionContext
 *  com.iab.omid.library.adcolony.adsession.ErrorType
 *  com.iab.omid.library.adcolony.adsession.ImpressionType
 *  com.iab.omid.library.adcolony.adsession.VerificationScriptResource
 *  com.iab.omid.library.adcolony.adsession.media.MediaEvents
 *  com.iab.omid.library.adcolony.adsession.media.VastProperties
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.math.BigDecimal
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.adcolony.sdk;

import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyCustomMessage;
import com.adcolony.sdk.AdColonyCustomMessageListener;
import com.adcolony.sdk.b1;
import com.adcolony.sdk.c;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.d;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.l0;
import com.adcolony.sdk.z0;
import com.iab.omid.library.adcolony.adsession.AdEvents;
import com.iab.omid.library.adcolony.adsession.AdSession;
import com.iab.omid.library.adcolony.adsession.AdSessionConfiguration;
import com.iab.omid.library.adcolony.adsession.AdSessionContext;
import com.iab.omid.library.adcolony.adsession.CreativeType;
import com.iab.omid.library.adcolony.adsession.ErrorType;
import com.iab.omid.library.adcolony.adsession.ImpressionType;
import com.iab.omid.library.adcolony.adsession.Owner;
import com.iab.omid.library.adcolony.adsession.Partner;
import com.iab.omid.library.adcolony.adsession.VerificationScriptResource;
import com.iab.omid.library.adcolony.adsession.media.MediaEvents;
import com.iab.omid.library.adcolony.adsession.media.Position;
import com.iab.omid.library.adcolony.adsession.media.VastProperties;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

class p0 {
    private AdSession a;
    private AdEvents b;
    private MediaEvents c;
    private List<VerificationScriptResource> d;
    private int e;
    private String f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private String n;
    private String o;

    /*
     * Exception decompiling
     */
    p0(f1 var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl106 : IINC : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private int a(f1 f12) {
        if (this.e == -1) {
            int n2 = c0.d((f1)f12, (String)"ad_unit_type");
            String string = c0.h((f1)f12, (String)"ad_type");
            if (n2 == 0) {
                return 0;
            }
            if (n2 == 1) {
                if (string.equals((Object)"video")) {
                    return 0;
                }
                if (string.equals((Object)"display")) {
                    return 1;
                }
                if (string.equals((Object)"banner_display") || string.equals((Object)"interstitial_display")) {
                    return 2;
                }
            }
        }
        return this.e;
    }

    private void b(c c2) {
        AdSession adSession;
        this.b("register_ad_view");
        b1 b12 = (b1)((Object)com.adcolony.sdk.a.b().B().get((Object)c2.k()));
        if (b12 == null && !c2.n().isEmpty()) {
            b12 = (b1)((Object)((Map.Entry)c2.n().entrySet().iterator().next()).getValue());
        }
        if ((adSession = this.a) != null && b12 != null) {
            adSession.registerAdView((View)b12);
            if (b12 instanceof l0) {
                ((l0)((Object)b12)).p();
                return;
            }
        } else if (adSession != null) {
            adSession.registerAdView((View)c2);
            c2.a(this.a);
            this.b("register_obstructions");
        }
    }

    private void b(final String string) {
        if (!z0.a((Runnable)new Runnable(){

            public void run() {
                f1 f12 = c0.b();
                f1 f13 = c0.b();
                c0.b((f1)f13, (String)"session_type", (int)p0.this.e);
                c0.a((f1)f13, (String)"session_id", (String)p0.this.f);
                c0.a((f1)f13, (String)"event", (String)string);
                c0.a((f1)f12, (String)"type", (String)"iab_hook");
                c0.a((f1)f12, (String)"message", (String)f13.toString());
                new h0("CustomMessage.controller_send", 0, f12).c();
            }
        })) {
            new e0.a().a("Executing ADCOmidManager.sendIabCustomMessage failed").a(e0.i);
        }
    }

    private void e() {
        AdColony.addCustomMessageListener(new AdColonyCustomMessageListener(){

            @Override
            public void onAdColonyCustomMessage(AdColonyCustomMessage adColonyCustomMessage) {
                f1 f12 = c0.b((String)adColonyCustomMessage.getMessage());
                final String string = c0.h((f1)f12, (String)"event_type");
                final float f2 = BigDecimal.valueOf((double)c0.c((f1)f12, (String)"duration")).floatValue();
                boolean bl = c0.b((f1)f12, (String)"replay");
                boolean bl2 = c0.h((f1)f12, (String)"skip_type").equals((Object)"dec");
                final String string2 = c0.h((f1)f12, (String)"asi");
                if (string.equals((Object)"skip") && bl2) {
                    p0.this.k = true;
                    return;
                }
                if (!(bl && (string.equals((Object)"start") || string.equals((Object)"first_quartile") || string.equals((Object)"midpoint") || string.equals((Object)"third_quartile") || string.equals((Object)"complete")))) {
                    z0.b((Runnable)new Runnable(){

                        public void run() {
                            if (string2.equals((Object)p0.this.o)) {
                                p0.this.a(string, f2);
                                return;
                            }
                            AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)com.adcolony.sdk.a.b().c().d().get((Object)string2));
                            p0 p02 = adColonyAdView != null ? adColonyAdView.getOmidManager() : null;
                            if (p02 != null) {
                                p02.a(string, f2);
                            }
                        }
                    });
                }
            }

        }, "viewability_ad_event");
    }

    void a() throws IllegalArgumentException {
        this.a((WebView)null);
    }

    void a(WebView webView) throws IllegalArgumentException {
        List<VerificationScriptResource> list;
        String string;
        if (!(this.e < 0 || (string = this.n) == null || string.equals((Object)"") || (list = this.d) == null || list.isEmpty() && this.d() != 2)) {
            AdSession adSession;
            k k2 = com.adcolony.sdk.a.b();
            Owner owner = Owner.NATIVE;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            int n2 = this.d();
            if (n2 != 0) {
                AdSession adSession2;
                if (n2 != 1) {
                    AdSession adSession3;
                    if (n2 != 2) {
                        return;
                    }
                    CreativeType creativeType = CreativeType.HTML_DISPLAY;
                    AdSessionContext adSessionContext = AdSessionContext.createHtmlAdSessionContext((Partner)k2.t(), (WebView)webView, (String)"", null);
                    this.a = adSession3 = AdSession.createAdSession((AdSessionConfiguration)AdSessionConfiguration.createAdSessionConfiguration((CreativeType)creativeType, (ImpressionType)impressionType, (Owner)owner, null, (boolean)false), (AdSessionContext)adSessionContext);
                    this.f = adSession3.getAdSessionId();
                    return;
                }
                CreativeType creativeType = CreativeType.NATIVE_DISPLAY;
                AdSessionContext adSessionContext = AdSessionContext.createNativeAdSessionContext((Partner)k2.t(), (String)this.n, this.d, null, null);
                this.a = adSession2 = AdSession.createAdSession((AdSessionConfiguration)AdSessionConfiguration.createAdSessionConfiguration((CreativeType)creativeType, (ImpressionType)impressionType, (Owner)owner, null, (boolean)false), (AdSessionContext)adSessionContext);
                this.f = adSession2.getAdSessionId();
                this.b("inject_javascript");
                return;
            }
            CreativeType creativeType = CreativeType.VIDEO;
            AdSessionContext adSessionContext = AdSessionContext.createNativeAdSessionContext((Partner)k2.t(), (String)this.n, this.d, null, null);
            this.a = adSession = AdSession.createAdSession((AdSessionConfiguration)AdSessionConfiguration.createAdSessionConfiguration((CreativeType)creativeType, (ImpressionType)impressionType, (Owner)owner, (Owner)owner, (boolean)false), (AdSessionContext)adSessionContext);
            this.f = adSession.getAdSessionId();
            this.b("inject_javascript");
        }
    }

    void a(c c2) {
        if (this.i) {
            return;
        }
        if (this.e >= 0 && this.a != null) {
            this.b(c2);
            this.e();
            MediaEvents mediaEvents = this.e != 0 ? null : MediaEvents.createMediaEvents((AdSession)this.a);
            this.c = mediaEvents;
            try {
                this.a.start();
            }
            catch (NullPointerException nullPointerException) {
                AdSession adSession = this.a;
                ErrorType errorType = ErrorType.GENERIC;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Exception occurred on AdSession.start: ");
                stringBuilder.append(Log.getStackTraceString((Throwable)nullPointerException));
                adSession.error(errorType, stringBuilder.toString());
                this.b();
                e0.a a2 = new e0.a().a("Exception in ADCOmidManager on AdSession.start: ").a(Log.getStackTraceString((Throwable)nullPointerException));
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(" Ad with adSessionId: ");
                stringBuilder2.append(this.o);
                stringBuilder2.append(".");
                a2.a(stringBuilder2.toString()).a(e0.i);
            }
            this.b = AdEvents.createAdEvents((AdSession)this.a);
            this.b("start_session");
            if (this.c != null) {
                Position position = Position.PREROLL;
                VastProperties vastProperties = this.j ? VastProperties.createVastPropertiesForSkippableMedia((float)this.l, (boolean)true, (Position)position) : VastProperties.createVastPropertiesForNonSkippableMedia((boolean)true, (Position)position);
                this.b.loaded(vastProperties);
            } else {
                this.b.loaded();
            }
            this.i = true;
            return;
        }
    }

    void a(String string) {
        this.a(string, 0.0f);
    }

    /*
     * Exception decompiling
     */
    void a(String var1_1, float var2_2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[CASE]], but top level block is 1[TRYBLOCK]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    void b() {
        AdColony.removeCustomMessageListener("viewability_ad_event");
        this.a.finish();
        this.b("end_session");
        this.a = null;
    }

    AdSession c() {
        return this.a;
    }

    int d() {
        return this.e;
    }

    void f() {
        this.h = true;
    }

}

