/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.content.pm.PackageManager
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.adcolony.sdk.AdColonyInterstitialListener
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.k
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyAdViewActivity;
import com.adcolony.sdk.AdColonyAdViewListener;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.AdColonyInterstitialListener;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.z0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class x0 {
    x0() {
    }

    private boolean a(h0 h02) {
        String string = c0.h(h02.a(), "ad_session_id");
        Activity activity = com.adcolony.sdk.a.a() instanceof Activity ? (Activity)com.adcolony.sdk.a.a() : null;
        boolean bl = activity instanceof AdColonyAdViewActivity;
        if (!(activity instanceof com.adcolony.sdk.b)) {
            return false;
        }
        if (bl) {
            ((AdColonyAdViewActivity)activity).b();
        } else {
            f1 f12 = c0.b();
            c0.a(f12, "id", string);
            new h0("AdSession.on_request_close", ((com.adcolony.sdk.b)activity).c, f12).c();
        }
        return true;
    }

    private boolean b(String string) {
        if ((AdColonyAdView)((Object)com.adcolony.sdk.a.b().c().d().get((Object)string)) == null) {
            return false;
        }
        f1 f12 = c0.b();
        c0.a(f12, "ad_session_id", string);
        new h0("MRAID.on_event", 1, f12).c();
        return true;
    }

    private void d(final String string) {
        if (!z0.a(new Runnable(this){

            public void run() {
                f1 f12 = c0.b();
                c0.a(f12, "type", "open_hook");
                c0.a(f12, "message", string);
                new h0("CustomMessage.controller_send", 0, f12).c();
            }
        })) {
            new e0.a().a("Executing ADCSystem.sendOpenCustomMessage failed").a(e0.i);
        }
    }

    private boolean f(h0 h02) {
        f1 f12 = h02.a();
        com.adcolony.sdk.d d2 = com.adcolony.sdk.a.b().c();
        String string = c0.h(f12, "ad_session_id");
        AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)d2.f().get((Object)string);
        AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)d2.d().get((Object)string));
        if (adColonyInterstitial != null && adColonyInterstitial.getListener() != null && adColonyInterstitial.d() != null || adColonyAdView != null && adColonyAdView.getListener() != null) {
            if (adColonyAdView == null) {
                new h0("AdUnit.make_in_app_purchase", adColonyInterstitial.d().k()).c();
            }
            this.a(string);
            this.b(string);
            return true;
        }
        return false;
    }

    private boolean i(h0 h02) {
        f1 f12 = h02.a();
        String string = c0.h(c0.f(f12, "clickOverride"), "url");
        String string2 = c0.h(f12, "ad_session_id");
        com.adcolony.sdk.d d2 = com.adcolony.sdk.a.b().c();
        AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)d2.f().get((Object)string2);
        AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)d2.d().get((Object)string2));
        if (adColonyInterstitial != null) {
            adColonyInterstitial.b(string);
            return true;
        }
        if (adColonyAdView != null) {
            adColonyAdView.setClickOverride(string);
            return true;
        }
        return false;
    }

    private boolean j(h0 h02) {
        f1 f12 = h02.a();
        String string = c0.h(f12, "ad_session_id");
        int n2 = c0.d(f12, "orientation");
        com.adcolony.sdk.d d2 = com.adcolony.sdk.a.b().c();
        AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)d2.d().get((Object)string));
        AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)d2.f().get((Object)string);
        Context context = com.adcolony.sdk.a.a();
        if (adColonyAdView != null) {
            adColonyAdView.setOrientation(n2);
        } else if (adColonyInterstitial != null) {
            adColonyInterstitial.a(n2);
        }
        if (adColonyInterstitial == null && adColonyAdView == null) {
            new e0.a().a("Invalid ad session id sent with set orientation properties message: ").a(string).a(e0.i);
            return false;
        }
        if (context instanceof com.adcolony.sdk.b) {
            com.adcolony.sdk.b b2 = (com.adcolony.sdk.b)context;
            int n3 = adColonyAdView == null ? adColonyInterstitial.f() : adColonyAdView.getOrientation();
            b2.a(n3);
        }
        return true;
    }

    private boolean n(h0 h02) {
        String string = c0.h(h02.a(), "ad_session_id");
        AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)com.adcolony.sdk.a.b().c().d().get((Object)string));
        if (adColonyAdView == null) {
            return false;
        }
        adColonyAdView.setNoCloseButton(c0.b(h02.a(), "use_custom_close"));
        return true;
    }

    void a() {
        com.adcolony.sdk.a.a("System.open_store", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.h(h02);
            }
        });
        com.adcolony.sdk.a.a("System.telephone", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.m(h02);
            }
        });
        com.adcolony.sdk.a.a("System.sms", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.k(h02);
            }
        });
        com.adcolony.sdk.a.a("System.vibrate", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.o(h02);
            }
        });
        com.adcolony.sdk.a.a("System.open_browser", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.g(h02);
            }
        });
        com.adcolony.sdk.a.a("System.mail", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.e(h02);
            }
        });
        com.adcolony.sdk.a.a("System.launch_app", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.d(h02);
            }
        });
        com.adcolony.sdk.a.a("System.create_calendar_event", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.b(h02);
            }
        });
        com.adcolony.sdk.a.a("System.social_post", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.l(h02);
            }
        });
        com.adcolony.sdk.a.a("System.make_in_app_purchase", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.f(h02);
            }
        });
        com.adcolony.sdk.a.a("System.close", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.a(h02);
            }
        });
        com.adcolony.sdk.a.a("System.expand", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.c(h02);
            }
        });
        com.adcolony.sdk.a.a("System.use_custom_close", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.n(h02);
            }
        });
        com.adcolony.sdk.a.a("System.set_orientation_properties", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.j(h02);
            }
        });
        com.adcolony.sdk.a.a("System.click_override", new j0(){

            @Override
            public void a(h0 h02) {
                x0.this.i(h02);
            }
        });
    }

    void a(String string) {
        com.adcolony.sdk.d d2 = com.adcolony.sdk.a.b().c();
        AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)d2.f().get((Object)string);
        if (adColonyInterstitial != null && adColonyInterstitial.getListener() != null && adColonyInterstitial.h()) {
            adColonyInterstitial.getListener().onClicked(adColonyInterstitial);
            return;
        }
        AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)d2.d().get((Object)string));
        AdColonyAdViewListener adColonyAdViewListener = adColonyAdView != null ? adColonyAdView.getListener() : null;
        if (adColonyAdView != null && adColonyAdViewListener != null && adColonyAdView.c()) {
            adColonyAdViewListener.onClicked(adColonyAdView);
        }
    }

    /*
     * Exception decompiling
     */
    boolean b(h0 var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    void c(String string) {
        com.adcolony.sdk.d d2 = com.adcolony.sdk.a.b().c();
        AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial)d2.f().get((Object)string);
        if (adColonyInterstitial != null && adColonyInterstitial.getListener() != null) {
            adColonyInterstitial.getListener().onLeftApplication(adColonyInterstitial);
            return;
        }
        AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)d2.d().get((Object)string));
        AdColonyAdViewListener adColonyAdViewListener = adColonyAdView != null ? adColonyAdView.getListener() : null;
        if (adColonyAdView != null && adColonyAdViewListener != null) {
            adColonyAdViewListener.onLeftApplication(adColonyAdView);
        }
    }

    boolean c(h0 h02) {
        f1 f12 = h02.a();
        Context context = com.adcolony.sdk.a.a();
        if (context != null) {
            if (!com.adcolony.sdk.a.d()) {
                return false;
            }
            String string = c0.h(f12, "ad_session_id");
            com.adcolony.sdk.k k2 = com.adcolony.sdk.a.b();
            AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)k2.c().d().get((Object)string));
            if (adColonyAdView != null && (adColonyAdView.getTrustedDemandSource() || adColonyAdView.c())) {
                if (k2.k() == adColonyAdView) {
                    return false;
                }
                adColonyAdView.setExpandMessage(h02);
                adColonyAdView.setExpandedWidth(c0.d(f12, "width"));
                adColonyAdView.setExpandedHeight(c0.d(f12, "height"));
                adColonyAdView.setOrientation(c0.a(f12, "orientation", -1));
                adColonyAdView.setNoCloseButton(c0.b(f12, "use_custom_close"));
                k2.a(adColonyAdView);
                k2.a(adColonyAdView.getContainer());
                Intent intent = new Intent(context, AdColonyAdViewActivity.class);
                this.b(string);
                this.a(string);
                z0.a(intent);
                return true;
            }
        }
        return false;
    }

    boolean d(h0 h02) {
        f1 f12 = c0.b();
        f1 f13 = h02.a();
        String string = c0.h(f13, "ad_session_id");
        if (c0.b(f13, "deep_link")) {
            return this.h(h02);
        }
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return false;
        }
        if (z0.a(context.getPackageManager().getLaunchIntentForPackage(c0.h(f13, "handle")))) {
            c0.b(f12, "success", true);
            h02.a(f12).c();
            this.c(string);
            this.a(string);
            this.b(string);
            return true;
        }
        z0.a("Failed to launch external application.", 0);
        c0.b(f12, "success", false);
        h02.a(f12).c();
        return false;
    }

    boolean e(h0 h02) {
        f1 f12 = c0.b();
        f1 f13 = h02.a();
        e1 e12 = c0.a(f13, "recipients");
        boolean bl = c0.b(f13, "html");
        String string = c0.h(f13, "subject");
        String string2 = c0.h(f13, "body");
        String string3 = c0.h(f13, "ad_session_id");
        String[] arrstring = new String[e12.b()];
        for (int i2 = 0; i2 < e12.b(); ++i2) {
            arrstring[i2] = c0.b(e12, i2);
        }
        Intent intent = new Intent("android.intent.action.SEND");
        if (!bl) {
            intent.setType("plain/text");
        }
        intent.putExtra("android.intent.extra.SUBJECT", string).putExtra("android.intent.extra.TEXT", string2).putExtra("android.intent.extra.EMAIL", arrstring);
        if (z0.a(intent)) {
            c0.b(f12, "success", true);
            h02.a(f12).c();
            this.c(string3);
            this.a(string3);
            this.b(string3);
            return true;
        }
        z0.a("Failed to send email.", 0);
        c0.b(f12, "success", false);
        h02.a(f12).c();
        return false;
    }

    boolean g(h0 h02) {
        f1 f12 = c0.b();
        f1 f13 = h02.a();
        String string = c0.h(f13, "url");
        String string2 = c0.h(f13, "ad_session_id");
        AdColonyAdView adColonyAdView = (AdColonyAdView)((Object)com.adcolony.sdk.a.b().c().d().get((Object)string2));
        if (adColonyAdView != null && !adColonyAdView.getTrustedDemandSource() && !adColonyAdView.c()) {
            return false;
        }
        if (string.startsWith("browser")) {
            string = string.replaceFirst("browser", "http");
        }
        if (string.startsWith("safari")) {
            string = string.replaceFirst("safari", "http");
        }
        this.d(string);
        if (z0.a(new Intent("android.intent.action.VIEW", Uri.parse((String)string)))) {
            c0.b(f12, "success", true);
            h02.a(f12).c();
            this.c(string2);
            this.a(string2);
            this.b(string2);
            return true;
        }
        z0.a("Failed to launch browser.", 0);
        c0.b(f12, "success", false);
        h02.a(f12).c();
        return false;
    }

    boolean h(h0 h02) {
        f1 f12 = c0.b();
        f1 f13 = h02.a();
        String string = c0.h(f13, "product_id");
        String string2 = c0.h(f13, "ad_session_id");
        if (string.equals((Object)"")) {
            string = c0.h(f13, "handle");
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse((String)string));
        this.d(string);
        if (z0.a(intent)) {
            c0.b(f12, "success", true);
            h02.a(f12).c();
            this.c(string2);
            this.a(string2);
            this.b(string2);
            return true;
        }
        z0.a("Unable to open.", 0);
        c0.b(f12, "success", false);
        h02.a(f12).c();
        return false;
    }

    boolean k(h0 h02) {
        f1 f12 = h02.a();
        f1 f13 = c0.b();
        String string = c0.h(f12, "ad_session_id");
        e1 e12 = c0.a(f12, "recipients");
        String string2 = "";
        for (int i2 = 0; i2 < e12.b(); ++i2) {
            if (i2 != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(";");
                string2 = stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(c0.b(e12, i2));
            string2 = stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("smsto:");
        stringBuilder.append(string2);
        if (z0.a(new Intent("android.intent.action.VIEW", Uri.parse((String)stringBuilder.toString())).putExtra("sms_body", c0.h(f12, "body")))) {
            c0.b(f13, "success", true);
            h02.a(f13).c();
            this.c(string);
            this.a(string);
            this.b(string);
            return true;
        }
        z0.a("Failed to create sms.", 0);
        c0.b(f13, "success", false);
        h02.a(f13).c();
        return false;
    }

    boolean l(h0 h02) {
        f1 f12 = c0.b();
        f1 f13 = h02.a();
        Intent intent = new Intent("android.intent.action.SEND").setType("text/plain");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(c0.h(f13, "text"));
        stringBuilder.append(" ");
        stringBuilder.append(c0.h(f13, "url"));
        Intent intent2 = intent.putExtra("android.intent.extra.TEXT", stringBuilder.toString());
        String string = c0.h(f13, "ad_session_id");
        if (z0.a(intent2, true)) {
            c0.b(f12, "success", true);
            h02.a(f12).c();
            this.c(string);
            this.a(string);
            this.b(string);
            return true;
        }
        z0.a("Unable to create social post.", 0);
        c0.b(f12, "success", false);
        h02.a(f12).c();
        return false;
    }

    boolean m(h0 h02) {
        f1 f12 = c0.b();
        f1 f13 = h02.a();
        Intent intent = new Intent("android.intent.action.DIAL");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tel:");
        stringBuilder.append(c0.h(f13, "phone_number"));
        Intent intent2 = intent.setData(Uri.parse((String)stringBuilder.toString()));
        String string = c0.h(f13, "ad_session_id");
        if (z0.a(intent2)) {
            c0.b(f12, "success", true);
            h02.a(f12).c();
            this.c(string);
            this.a(string);
            this.b(string);
            return true;
        }
        z0.a("Failed to dial number.", 0);
        c0.b(f12, "success", false);
        h02.a(f12).c();
        return false;
    }

    boolean o(h0 h02) {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return false;
        }
        int n2 = c0.a(h02.a(), "length_ms", 500);
        f1 f12 = c0.b();
        e1 e12 = z0.e(context);
        boolean bl = false;
        for (int i2 = 0; i2 < e12.b(); ++i2) {
            if (!c0.b(e12, i2).equals((Object)"android.permission.VIBRATE")) continue;
            bl = true;
        }
        if (!bl) {
            new e0.a().a("No vibrate permission detected.").a(e0.f);
            c0.b(f12, "success", false);
            h02.a(f12).c();
            return false;
        }
        if (Build.VERSION.SDK_INT >= 11 && z0.a(context, (long)n2)) {
            c0.b(f12, "success", true);
            h02.a(f12).c();
            return true;
        }
        c0.b(f12, "success", false);
        h02.a(f12).c();
        return false;
    }

}

