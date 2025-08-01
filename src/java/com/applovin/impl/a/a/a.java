/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.ActivityNotFoundException
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.StateListDrawable
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewParent
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnGlobalLayoutListener
 *  android.view.animation.AlphaAnimation
 *  android.view.animation.Animation
 *  android.widget.FrameLayout
 *  com.applovin.creative.MaxCreativeDebuggerActivity
 *  com.applovin.impl.a.a.a.a
 *  com.applovin.impl.a.a.b.a.b
 *  com.applovin.impl.mediation.a.a
 *  com.applovin.impl.mediation.d.c
 *  com.applovin.impl.sdk.a
 *  com.applovin.impl.sdk.ad.c
 *  com.applovin.impl.sdk.ad.d
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.f
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.p
 *  com.applovin.impl.sdk.q
 *  com.applovin.impl.sdk.r
 *  com.applovin.impl.sdk.utils.BundleUtils
 *  com.applovin.impl.sdk.utils.StringUtils
 *  com.applovin.impl.sdk.utils.a
 *  com.applovin.impl.sdk.utils.k
 *  com.applovin.impl.sdk.utils.k$a
 *  com.applovin.impl.sdk.utils.p
 *  com.applovin.impl.sdk.utils.t
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.impl.sdk.y
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkSettings
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.applovin.impl.a.a;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.applovin.creative.MaxCreativeDebuggerActivity;
import com.applovin.impl.a.a.b.a.b;
import com.applovin.impl.mediation.d.c;
import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.k;
import com.applovin.impl.sdk.utils.t;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class a
implements k.a {
    private static WeakReference<MaxCreativeDebuggerActivity> f;
    private static final AtomicBoolean l;
    private final o a;
    private final Context b;
    private final List<com.applovin.impl.a.a.a.a> c = new ArrayList(10);
    private final Object d = new Object();
    private final b e;
    private WeakReference<View> g = new WeakReference(null);
    private k h;
    private t i;
    private int j;
    private boolean k;

    static {
        l = new AtomicBoolean();
    }

    public a(o o2) {
        Context context;
        this.a = o2;
        this.b = context = o.au();
        this.e = new b(context);
    }

    /*
     * Exception decompiling
     */
    private View a(Activity var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl69 : ALOAD : trying to set 1 previously set to 0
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

    private boolean c(Object object) {
        Object object2 = object instanceof e ? ((e)object).getAdZone().b() : (object instanceof com.applovin.impl.mediation.a.a ? ((com.applovin.impl.mediation.a.a)object).getFormat() : null);
        return object2 != null && object2.isFullscreenAd();
    }

    private Bundle d(Object object) {
        String string2 = w.a((Object)object);
        Bundle bundle = this.a.aj().a(string2);
        if (bundle != null) {
            for (String string3 : bundle.keySet()) {
                Object object2 = bundle.get(string3);
                bundle.remove(string3);
                BundleUtils.put((String)StringUtils.toHumanReadableString((String)string3), (Object)object2, (Bundle)bundle);
            }
            return bundle;
        }
        return null;
    }

    private boolean i() {
        WeakReference<MaxCreativeDebuggerActivity> weakReference = f;
        return weakReference != null && weakReference.get() != null;
    }

    private void j() {
        this.a.E().a(new com.applovin.impl.sdk.utils.a(){

            public void onActivityCreated(Activity activity, Bundle bundle) {
                if (activity instanceof MaxCreativeDebuggerActivity) {
                    y.f((String)"AppLovinSdk", (String)"Started Creative Debugger");
                    if (!a.this.i() || f.get() != activity) {
                        MaxCreativeDebuggerActivity maxCreativeDebuggerActivity = (MaxCreativeDebuggerActivity)activity;
                        f = new WeakReference((Object)maxCreativeDebuggerActivity);
                        maxCreativeDebuggerActivity.a(a.this.e, a.this.a.E());
                    }
                    l.set(false);
                }
            }

            public void onActivityDestroyed(Activity activity) {
                if (activity instanceof MaxCreativeDebuggerActivity) {
                    y.f((String)"AppLovinSdk", (String)"Creative Debugger destroyed");
                    f = null;
                }
            }
        });
    }

    private void k() {
        if (this.d() && this.g.get() == null) {
            if (this.i()) {
                return;
            }
            Activity activity = this.a.E().a();
            if (activity == null) {
                this.a.F();
                if (y.a()) {
                    this.a.F().e("AppLovinSdk", "Failed to display Creative Debugger button");
                }
                return;
            }
            View view = activity.findViewById(16908290);
            if (view instanceof FrameLayout) {
                final FrameLayout frameLayout = (FrameLayout)view;
                final View view2 = this.a(activity);
                frameLayout.addView(view2);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(150L);
                view2.startAnimation((Animation)alphaAnimation);
                final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener(){

                    public void onGlobalLayout() {
                        if (view2.getParent() == null && a.this.g.get() != null) {
                            frameLayout.addView(view2);
                        }
                    }
                };
                viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
                Runnable runnable = new Runnable(){

                    public void run() {
                        frameLayout.removeView(view2);
                        a.this.g = new WeakReference(null);
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
                        }
                    }
                };
                AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)runnable, (long)TimeUnit.SECONDS.toMillis(5L));
                this.g = new WeakReference((Object)view2);
            }
        }
    }

    private Drawable l() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.rgb((int)5, (int)131, (int)170));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(Color.rgb((int)2, (int)98, (int)127));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, (Drawable)gradientDrawable2);
        stateListDrawable.addState(new int[0], (Drawable)gradientDrawable);
        return stateListDrawable;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.applovin");
        context.startActivity(intent);
    }

    public String a(com.applovin.impl.a.a.a.a a2) {
        Object object = a2.c();
        com.applovin.impl.sdk.utils.p p2 = new com.applovin.impl.sdk.utils.p();
        p2.b("Ad Info:\n");
        if (object instanceof e) {
            e e2 = (e)object;
            p2.a("Network", (Object)"APPLOVIN").a(e2).b(e2);
        } else if (object instanceof com.applovin.impl.mediation.a.a) {
            p2.a((com.applovin.impl.mediation.a.a)object);
        }
        p2.a(this.a);
        p2.a("Epoch Timestamp (ms)", (Object)a2.d());
        String string2 = this.a.M() != null ? this.a.L().v() : this.a.K().f();
        com.applovin.impl.sdk.utils.p p3 = p2.a("\nDebug Info:\n");
        String string3 = "fireos".equals((Object)string2) ? "Fire OS" : "Android";
        com.applovin.impl.sdk.utils.p p4 = p3.a("Platform", (Object)string3).a("AppLovin SDK Version", (Object)AppLovinSdk.VERSION).a("Plugin Version", this.a.a(com.applovin.impl.sdk.c.b.eo)).a("App Package Name", (Object)this.b.getPackageName());
        Object[] arrobject = new Object[]{Build.BRAND, Build.MODEL, Build.DEVICE};
        com.applovin.impl.sdk.utils.p p5 = p4.a("Device", (Object)String.format((String)"%s %s (%s)", (Object[])arrobject)).a("OS Version", (Object)Build.VERSION.RELEASE).a("AppLovin Random Token", (Object)this.a.s()).a("Ad Review Version", (Object)f.a()).a(this.d(object));
        String string4 = this.a.q() != null ? this.a.q() : "None";
        p5.a("User ID", (Object)string4);
        return p2.toString();
    }

    public void a() {
        if (!this.d()) {
            return;
        }
        if (this.h == null) {
            this.h = new k(this.a, (k.a)this);
        }
        this.h.a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(com.applovin.impl.a.a.a.a a2, Context context, boolean bl) {
        String string2;
        com.applovin.impl.sdk.utils.p p2;
        Intent intent;
        block5 : {
            Object object = a2.c();
            String string3 = this.a(a2);
            p2 = new com.applovin.impl.sdk.utils.p();
            if (bl) {
                p2.b("Please describe the issue you had with this ad:\n\n\n\n");
            }
            p2.b(string3);
            String string4 = this.a.ac().b(object);
            if (string4 != null) {
                p2.a("\nBid Response:\n");
                p2.a(string4);
            }
            Intent intent2 = new Intent("android.intent.action.SEND").setType("text/plain");
            boolean bl2 = object instanceof e;
            string2 = "AppLovin Ad Report";
            String string5 = bl2 ? string2 : "MAX Ad Report";
            Intent intent3 = Intent.createChooser((Intent)intent2.putExtra("android.intent.extra.SUBJECT", string5).putExtra("android.intent.extra.TEXT", p2.toString()).setPackage(null), (CharSequence)"Share Ad Report");
            if (!bl) {
                a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent3);
                return;
            }
            try {
                intent = new Intent("android.intent.action.SENDTO", Uri.parse((String)"mailto:"));
                if (object instanceof e) break block5;
            }
            catch (ActivityNotFoundException activityNotFoundException) {
                a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent3);
                return;
            }
            string2 = "MAX Ad Report";
        }
        a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent.putExtra("android.intent.extra.SUBJECT", string2).putExtra("android.intent.extra.TEXT", p2.toString()).setPackage("com.google.android.gm"));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object object) {
        Object object2;
        if (!this.d()) {
            return;
        }
        if (object == null) {
            return;
        }
        if (c.a((Object)object) && !this.c(object)) {
            return;
        }
        if (c.b((Object)object) && this.c(object)) {
            return;
        }
        Object object3 = object2 = this.d;
        synchronized (object3) {
            this.c.add(0, (Object)new com.applovin.impl.a.a.a.a(object, System.currentTimeMillis()));
            if (this.c.size() > 10) {
                List<com.applovin.impl.a.a.a.a> list = this.c;
                list.remove(-1 + list.size());
            }
            return;
        }
    }

    public String b(Object object) {
        if (object instanceof e) {
            return ((e)object).getOriginalFullResponse().toString();
        }
        if (object instanceof com.applovin.impl.mediation.a.a) {
            JSONObject jSONObject;
            String string2 = ((com.applovin.impl.mediation.a.a)object).p();
            if (c.b((Object)object) && (jSONObject = new com.applovin.impl.sdk.ad.c(string2, this.a).d()) != null) {
                return jSONObject.toString();
            }
            return string2;
        }
        return null;
    }

    public void b() {
        k k2 = this.h;
        if (k2 != null) {
            k2.b();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c() {
        if (!this.i() && l.compareAndSet(false, true)) {
            Object object;
            ArrayList arrayList;
            Object object2 = object = this.d;
            synchronized (object2) {
                arrayList = new ArrayList(this.c);
            }
            this.e.a((List)arrayList, this.a);
            if (!this.k) {
                this.j();
                this.k = true;
            }
            Intent intent = new Intent(this.b, MaxCreativeDebuggerActivity.class);
            intent.setFlags(268435456);
            y.f((String)"AppLovinSdk", (String)"Starting Creative Debugger...");
            a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.b, intent);
            return;
        }
        y.j((String)"AppLovinSdk", (String)"Creative Debugger is already showing");
    }

    public boolean d() {
        return (Boolean)this.a.a(com.applovin.impl.sdk.c.b.bZ) != false && this.a.ay().isCreativeDebuggerEnabled();
    }

    public void e() {
        int n2;
        if (this.j == 0) {
            this.i = t.a((long)TimeUnit.SECONDS.toMillis(3L), (o)this.a, (Runnable)new Runnable(){

                public void run() {
                    a.this.j = 0;
                }
            });
        }
        if ((n2 = this.j) % 2 == 0) {
            this.j = n2 + 1;
        }
    }

    public void f() {
        int n2 = this.j;
        if (n2 % 2 == 1) {
            this.j = n2 + 1;
        }
        if (this.j / 2 == 2) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    a.this.k();
                }
            });
            this.j = 0;
            this.i.d();
        }
    }

}

