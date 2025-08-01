/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.SystemClock
 *  android.view.ViewGroup
 *  androidx.lifecycle.Lifecycle
 *  java.lang.Boolean
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.b;
import com.applovin.impl.sdk.e;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.j;
import com.applovin.impl.sdk.w;
import com.applovin.impl.sdk.x;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkSettings;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class MaxFullscreenAdImpl
extends com.applovin.impl.mediation.ads.a
implements b.a,
e.a {
    private final a a;
    private final com.applovin.impl.sdk.b b;
    private final com.applovin.impl.mediation.b c;
    private final Object d = new Object();
    private com.applovin.impl.mediation.a.c e = null;
    private c f = c.a;
    private final AtomicBoolean g = new AtomicBoolean();
    private boolean h;
    private boolean i;
    private WeakReference<Activity> j = new WeakReference(null);
    private WeakReference<ViewGroup> k = new WeakReference(null);
    private WeakReference<Lifecycle> l = new WeakReference(null);
    protected final b listenerWrapper;

    public MaxFullscreenAdImpl(String string2, MaxAdFormat maxAdFormat, a a2, String string3, n n2) {
        super(string2, maxAdFormat, string3, n2);
        this.a = a2;
        this.listenerWrapper = new b();
        this.b = new com.applovin.impl.sdk.b(n2, this);
        this.c = new com.applovin.impl.mediation.b(n2, this.listenerWrapper);
        n2.B().a(this);
        if (w.a()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Created new ");
            stringBuilder.append(string3);
            stringBuilder.append(" (");
            stringBuilder.append((Object)this);
            stringBuilder.append(")");
            w.f(string3, stringBuilder.toString());
        }
    }

    static /* synthetic */ Object a(MaxFullscreenAdImpl maxFullscreenAdImpl) {
        return maxFullscreenAdImpl.d;
    }

    static /* synthetic */ WeakReference a(MaxFullscreenAdImpl maxFullscreenAdImpl, WeakReference weakReference) {
        maxFullscreenAdImpl.j = weakReference;
        return weakReference;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a() {
        com.applovin.impl.mediation.a.c c2;
        Object object;
        Object object2 = object = this.d;
        synchronized (object2) {
            c2 = this.e;
            this.e = null;
        }
        this.sdk.E().destroyAd(c2);
    }

    private void a(com.applovin.impl.mediation.a.c c2) {
        long l2 = SystemClock.elapsedRealtime() - c2.q();
        long l3 = c2.u() - l2;
        if (l3 > TimeUnit.SECONDS.toMillis(2L)) {
            this.e = c2;
            if (w.a()) {
                w w2 = this.logger;
                String string2 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Handle ad loaded for regular ad: ");
                stringBuilder.append((Object)c2);
                w2.b(string2, stringBuilder.toString());
                w w3 = this.logger;
                String string3 = this.tag;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Scheduling ad expiration ");
                stringBuilder2.append(TimeUnit.MILLISECONDS.toSeconds(l3));
                stringBuilder2.append(" seconds from now for ");
                stringBuilder2.append(this.getAdUnitId());
                stringBuilder2.append("...");
                w3.b(string3, stringBuilder2.toString());
            }
            this.b.a(l3);
            return;
        }
        if (w.a()) {
            this.logger.b(this.tag, "Loaded an expired ad, running expire logic...");
        }
        this.onAdExpired();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a(c c2, Runnable runnable) {
        boolean bl;
        block15 : {
            block13 : {
                String string3;
                w w2;
                String string2;
                block17 : {
                    block28 : {
                        String string4;
                        String string5;
                        block16 : {
                            c c3;
                            block24 : {
                                block27 : {
                                    block26 : {
                                        block25 : {
                                            block21 : {
                                                block23 : {
                                                    block22 : {
                                                        block18 : {
                                                            block20 : {
                                                                block19 : {
                                                                    block12 : {
                                                                        block14 : {
                                                                            Object object;
                                                                            c3 = this.f;
                                                                            Object object2 = object = this.d;
                                                                            // MONITORENTER : object2
                                                                            if (c3 != c.a) break block12;
                                                                            if (c2 == c.b || c2 == c.e) break block13;
                                                                            if (c2 != c.d) break block14;
                                                                            boolean bl2 = w.a();
                                                                            bl = false;
                                                                            if (!bl2) break block15;
                                                                            string4 = this.tag;
                                                                            string5 = "No ad is loading or loaded";
                                                                            break block16;
                                                                        }
                                                                        boolean bl3 = w.a();
                                                                        bl = false;
                                                                        if (!bl3) break block15;
                                                                        w2 = this.logger;
                                                                        string2 = this.tag;
                                                                        StringBuilder stringBuilder = new StringBuilder();
                                                                        stringBuilder.append("Unable to transition to: ");
                                                                        stringBuilder.append((Object)c2);
                                                                        string3 = stringBuilder.toString();
                                                                        break block17;
                                                                    }
                                                                    if (c3 != c.b) break block18;
                                                                    if (c2 == c.a) break block13;
                                                                    if (c2 != c.b) break block19;
                                                                    boolean bl4 = w.a();
                                                                    bl = false;
                                                                    if (!bl4) break block15;
                                                                    string4 = this.tag;
                                                                    string5 = "An ad is already loading";
                                                                    break block16;
                                                                }
                                                                if (c2 == c.c) break block13;
                                                                if (c2 != c.d) break block20;
                                                                boolean bl5 = w.a();
                                                                bl = false;
                                                                if (!bl5) break block15;
                                                                string4 = this.tag;
                                                                string5 = "An ad is not ready to be shown yet";
                                                                break block16;
                                                            }
                                                            if (c2 == c.e) break block13;
                                                            boolean bl6 = w.a();
                                                            bl = false;
                                                            if (!bl6) break block15;
                                                            w2 = this.logger;
                                                            string2 = this.tag;
                                                            StringBuilder stringBuilder = new StringBuilder();
                                                            stringBuilder.append("Unable to transition to: ");
                                                            stringBuilder.append((Object)c2);
                                                            string3 = stringBuilder.toString();
                                                            break block17;
                                                        }
                                                        if (c3 != c.c) break block21;
                                                        if (c2 == c.a) break block13;
                                                        if (c2 != c.b) break block22;
                                                        boolean bl7 = w.a();
                                                        bl = false;
                                                        if (!bl7) break block15;
                                                        string4 = this.tag;
                                                        string5 = "An ad is already loaded";
                                                        break block16;
                                                    }
                                                    if (c2 != c.c) break block23;
                                                    boolean bl8 = w.a();
                                                    bl = false;
                                                    if (!bl8) break block15;
                                                    w2 = this.logger;
                                                    string2 = this.tag;
                                                    string3 = "An ad is already marked as ready";
                                                    break block17;
                                                }
                                                if (c2 == c.d || c2 == c.e) break block13;
                                                boolean bl9 = w.a();
                                                bl = false;
                                                if (!bl9) break block15;
                                                w2 = this.logger;
                                                string2 = this.tag;
                                                StringBuilder stringBuilder = new StringBuilder();
                                                stringBuilder.append("Unable to transition to: ");
                                                stringBuilder.append((Object)c2);
                                                string3 = stringBuilder.toString();
                                                break block17;
                                            }
                                            if (c3 != c.d) break block24;
                                            if (c2 == c.a) break block13;
                                            if (c2 != c.b) break block25;
                                            boolean bl10 = w.a();
                                            bl = false;
                                            if (!bl10) break block15;
                                            string4 = this.tag;
                                            string5 = "Can not load another ad while the ad is showing";
                                            break block16;
                                        }
                                        if (c2 != c.c) break block26;
                                        boolean bl11 = w.a();
                                        bl = false;
                                        if (!bl11) break block15;
                                        w2 = this.logger;
                                        string2 = this.tag;
                                        string3 = "An ad is already showing, ignoring";
                                        break block17;
                                    }
                                    if (c2 != c.d) break block27;
                                    boolean bl12 = w.a();
                                    bl = false;
                                    if (!bl12) break block15;
                                    string4 = this.tag;
                                    string5 = "The ad is already showing, not showing another one";
                                    break block16;
                                }
                                if (c2 == c.e) break block13;
                                boolean bl13 = w.a();
                                bl = false;
                                if (!bl13) break block15;
                                w2 = this.logger;
                                string2 = this.tag;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Unable to transition to: ");
                                stringBuilder.append((Object)c2);
                                string3 = stringBuilder.toString();
                                break block17;
                            }
                            if (c3 != c.e) break block28;
                            boolean bl14 = w.a();
                            bl = false;
                            if (!bl14) break block15;
                            string4 = this.tag;
                            string5 = "No operations are allowed on a destroyed instance";
                        }
                        w.i(string4, string5);
                        bl = false;
                        break block15;
                    }
                    boolean bl15 = w.a();
                    bl = false;
                    if (!bl15) break block15;
                    w2 = this.logger;
                    string2 = this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown state: ");
                    stringBuilder.append((Object)this.f);
                    string3 = stringBuilder.toString();
                }
                w2.e(string2, string3);
                bl = false;
                break block15;
            }
            bl = true;
        }
        if (bl) {
            if (w.a()) {
                w w3 = this.logger;
                String string6 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Transitioning from ");
                stringBuilder.append((Object)this.f);
                stringBuilder.append(" to ");
                stringBuilder.append((Object)c2);
                stringBuilder.append("...");
                w3.b(string6, stringBuilder.toString());
            }
            this.f = c2;
        } else if (w.a()) {
            w w4 = this.logger;
            String string7 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Not allowed transition from ");
            stringBuilder.append((Object)this.f);
            stringBuilder.append(" to ");
            stringBuilder.append((Object)c2);
            w4.d(string7, stringBuilder.toString());
        }
        // MONITOREXIT : object2
        if (!bl) return;
        if (runnable == null) return;
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : object2
                throw throwable;
            }
        }
        runnable.run();
    }

    static /* synthetic */ void a(MaxFullscreenAdImpl maxFullscreenAdImpl, MaxAd maxAd) {
        maxFullscreenAdImpl.a(maxAd);
    }

    static /* synthetic */ void a(MaxFullscreenAdImpl maxFullscreenAdImpl, String string2, String string3) {
        maxFullscreenAdImpl.a(string2, string3);
    }

    private void a(MaxAd maxAd) {
        this.b.a();
        this.a();
        this.sdk.F().b((com.applovin.impl.mediation.a.a)maxAd);
    }

    private void a(String string2, String string3) {
        this.c.b(this.e);
        this.e.d(string2);
        this.e.e(string3);
        if (w.a()) {
            w w2 = this.logger;
            String string4 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Showing ad for '");
            stringBuilder.append(this.adUnitId);
            stringBuilder.append("'; loaded ad: ");
            stringBuilder.append((Object)this.e);
            stringBuilder.append("...");
            w2.b(string4, stringBuilder.toString());
        }
        this.a(this.e);
    }

    private boolean a(Activity activity) {
        if (activity != null) {
            if (!this.isReady()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Attempting to show ad before it is ready - please check ad readiness using ");
                stringBuilder.append(this.tag);
                stringBuilder.append("#isReady()");
                String string2 = stringBuilder.toString();
                if (w.a()) {
                    w.i(this.tag, string2);
                }
                MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, string2);
                j.a(this.adListener, (MaxAd)this.e, (MaxError)maxErrorImpl, true);
                return false;
            }
            if (Utils.getAlwaysFinishActivitiesSetting((Context)activity) != 0 && this.sdk.p().shouldFailAdDisplayIfDontKeepActivitiesIsEnabled()) {
                if (!Utils.isPubInDebugMode((Context)activity, this.sdk)) {
                    if (this.sdk.a(com.applovin.impl.sdk.c.a.S).booleanValue()) {
                        if (w.a()) {
                            w.i(this.tag, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                        }
                        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-5602, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                        j.a(this.adListener, (MaxAd)this.e, (MaxError)maxErrorImpl, true);
                        return false;
                    }
                } else {
                    throw new IllegalStateException("Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                }
            }
            if (this.sdk.a(com.applovin.impl.sdk.c.a.A).booleanValue() && (this.sdk.ae().a() || this.sdk.ae().b())) {
                if (w.a()) {
                    w.i(this.tag, "Attempting to show ad when another fullscreen ad is already showing");
                }
                MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-23, "Attempting to show ad when another fullscreen ad is already showing");
                j.a(this.adListener, (MaxAd)this.e, (MaxError)maxErrorImpl, true);
                return false;
            }
            if (this.sdk.a(com.applovin.impl.sdk.c.a.B).booleanValue() && !h.a((Context)activity)) {
                if (w.a()) {
                    w.i(this.tag, "Attempting to show ad with no internet connection");
                }
                MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1009);
                j.a(this.adListener, (MaxAd)this.e, (MaxError)maxErrorImpl, true);
                return false;
            }
            return true;
        }
        throw new IllegalArgumentException("Attempting to show ad without a valid activity.");
    }

    static /* synthetic */ boolean a(MaxFullscreenAdImpl maxFullscreenAdImpl, boolean bl) {
        maxFullscreenAdImpl.h = bl;
        return bl;
    }

    static /* synthetic */ com.applovin.impl.mediation.a.c b(MaxFullscreenAdImpl maxFullscreenAdImpl) {
        return maxFullscreenAdImpl.e;
    }

    static /* synthetic */ WeakReference b(MaxFullscreenAdImpl maxFullscreenAdImpl, WeakReference weakReference) {
        maxFullscreenAdImpl.k = weakReference;
        return weakReference;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b() {
        if (this.g.compareAndSet(true, false)) {
            com.applovin.impl.mediation.a.c c2;
            Object object;
            Object object2 = object = this.d;
            synchronized (object2) {
                c2 = this.e;
                this.e = null;
            }
            this.sdk.E().destroyAd(c2);
            this.extraParameters.remove((Object)"expired_ad_ad_unit_id");
            return;
        }
    }

    static /* synthetic */ WeakReference c(MaxFullscreenAdImpl maxFullscreenAdImpl, WeakReference weakReference) {
        maxFullscreenAdImpl.l = weakReference;
        return weakReference;
    }

    static /* synthetic */ void c(MaxFullscreenAdImpl maxFullscreenAdImpl) {
        super.destroy();
    }

    static /* synthetic */ WeakReference f(MaxFullscreenAdImpl maxFullscreenAdImpl) {
        return maxFullscreenAdImpl.j;
    }

    static /* synthetic */ boolean g(MaxFullscreenAdImpl maxFullscreenAdImpl) {
        return maxFullscreenAdImpl.h;
    }

    static /* synthetic */ WeakReference h(MaxFullscreenAdImpl maxFullscreenAdImpl) {
        return maxFullscreenAdImpl.k;
    }

    static /* synthetic */ WeakReference i(MaxFullscreenAdImpl maxFullscreenAdImpl) {
        return maxFullscreenAdImpl.l;
    }

    static /* synthetic */ a m(MaxFullscreenAdImpl maxFullscreenAdImpl) {
        return maxFullscreenAdImpl.a;
    }

    @Override
    public void destroy() {
        this.a(c.e, new Runnable(this){
            final /* synthetic */ MaxFullscreenAdImpl a;
            {
                this.a = maxFullscreenAdImpl;
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Object object;
                Object object2 = object = MaxFullscreenAdImpl.a(this.a);
                synchronized (object2) {
                    if (MaxFullscreenAdImpl.b(this.a) != null) {
                        if (w.a()) {
                            w w2 = this.a.logger;
                            String string2 = this.a.tag;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Destroying ad for '");
                            stringBuilder.append(this.a.adUnitId);
                            stringBuilder.append("'; current ad: ");
                            stringBuilder.append((Object)MaxFullscreenAdImpl.b(this.a));
                            stringBuilder.append("...");
                            w2.b(string2, stringBuilder.toString());
                        }
                        this.a.sdk.E().destroyAd(MaxFullscreenAdImpl.b(this.a));
                    }
                }
                this.a.sdk.B().b(this.a);
                MaxFullscreenAdImpl.c(this.a);
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean isReady() {
        Object object;
        Object object2 = object = this.d;
        synchronized (object2) {
            if (this.e == null) return false;
            if (!this.e.e()) return false;
            if (this.f != c.c) return false;
            return true;
        }
    }

    public void loadAd(Activity activity) {
        if (w.a()) {
            w w2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading ad for '");
            stringBuilder.append(this.adUnitId);
            stringBuilder.append("'...");
            w2.b(string2, stringBuilder.toString());
        }
        if (this.isReady()) {
            if (w.a()) {
                w w3 = this.logger;
                String string3 = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("An ad is already loaded for '");
                stringBuilder.append(this.adUnitId);
                stringBuilder.append("'");
                w3.b(string3, stringBuilder.toString());
            }
            j.a(this.adListener, (MaxAd)this.e, true);
            return;
        }
        this.a(c.b, new Runnable(this, activity){
            final /* synthetic */ Activity a;
            final /* synthetic */ MaxFullscreenAdImpl b;
            {
                this.b = maxFullscreenAdImpl;
                this.a = activity;
            }

            /*
             * Enabled aggressive block sorting
             */
            public void run() {
                Object object = this.a;
                if (object == null) {
                    object = this.b.sdk.an() != null ? this.b.sdk.an() : this.b.sdk.L();
                }
                Activity activity = object;
                this.b.sdk.E().loadAd(this.b.adUnitId, null, this.b.adFormat, (Map<String, Object>)this.b.localExtraParameters, (Map<String, Object>)this.b.extraParameters, (Context)activity, this.b.listenerWrapper);
            }
        });
    }

    @Override
    public void onAdExpired() {
        if (w.a()) {
            w w2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ad expired ");
            stringBuilder.append(this.getAdUnitId());
            w2.b(string2, stringBuilder.toString());
        }
        this.g.set(true);
        Activity activity = this.a.getActivity();
        if (activity == null && (activity = this.sdk.af().a()) == null) {
            this.b();
            this.listenerWrapper.onAdLoadFailed(this.adUnitId, MaxAdapterError.MISSING_ACTIVITY);
            return;
        }
        Activity activity2 = activity;
        this.extraParameters.put((Object)"expired_ad_ad_unit_id", (Object)this.getAdUnitId());
        this.sdk.E().loadAd(this.adUnitId, null, this.adFormat, (Map<String, Object>)this.localExtraParameters, (Map<String, Object>)this.extraParameters, (Context)activity2, this.listenerWrapper);
    }

    @Override
    public void onCreativeIdGenerated(String string2, String string3) {
        com.applovin.impl.mediation.a.c c2 = this.e;
        if (c2 != null && c2.f().equalsIgnoreCase(string2)) {
            j.a(this.adReviewListener, string3, this.e);
        }
    }

    public void showAd(String string2, String string3, Activity activity) {
        if (activity == null) {
            activity = this.sdk.an();
        }
        if (this.a(activity)) {
            this.a(c.d, new Runnable(this, string2, string3, activity){
                final /* synthetic */ String a;
                final /* synthetic */ String b;
                final /* synthetic */ Activity c;
                final /* synthetic */ MaxFullscreenAdImpl d;
                {
                    this.d = maxFullscreenAdImpl;
                    this.a = string2;
                    this.b = string3;
                    this.c = activity;
                }

                public void run() {
                    MaxFullscreenAdImpl.a(this.d, this.a, this.b);
                    MaxFullscreenAdImpl.a(this.d, false);
                    MaxFullscreenAdImpl.a(this.d, new WeakReference((Object)this.c));
                    this.d.sdk.E().showFullscreenAd(MaxFullscreenAdImpl.b(this.d), this.c, this.d.listenerWrapper);
                }
            });
        }
    }

    public void showAd(String string2, String string3, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        if (viewGroup != null && lifecycle != null) {
            if (activity == null) {
                activity = this.sdk.an();
            }
            Activity activity2 = activity;
            if (this.a(activity2)) {
                c c2 = c.d;
                Runnable runnable = new Runnable(this, string2, string3, activity2, viewGroup, lifecycle){
                    final /* synthetic */ String a;
                    final /* synthetic */ String b;
                    final /* synthetic */ Activity c;
                    final /* synthetic */ ViewGroup d;
                    final /* synthetic */ Lifecycle e;
                    final /* synthetic */ MaxFullscreenAdImpl f;
                    {
                        this.f = maxFullscreenAdImpl;
                        this.a = string2;
                        this.b = string3;
                        this.c = activity;
                        this.d = viewGroup;
                        this.e = lifecycle;
                    }

                    public void run() {
                        MaxFullscreenAdImpl.a(this.f, this.a, this.b);
                        MaxFullscreenAdImpl.a(this.f, true);
                        MaxFullscreenAdImpl.a(this.f, new WeakReference((Object)this.c));
                        MaxFullscreenAdImpl.b(this.f, new WeakReference((Object)this.d));
                        MaxFullscreenAdImpl.c(this.f, new WeakReference((Object)this.e));
                        this.f.sdk.E().showFullscreenAd(MaxFullscreenAdImpl.b(this.f), this.d, this.e, this.c, this.f.listenerWrapper);
                    }
                };
                this.a(c2, runnable);
            }
            return;
        }
        if (w.a()) {
            w.i(this.tag, "Attempting to show ad with null containerView or lifecycle.");
        }
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, "Attempting to show ad with null containerView or lifecycle.");
        j.a(this.adListener, (MaxAd)this.e, (MaxError)maxErrorImpl, true);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.tag);
        stringBuilder.append("{adUnitId='");
        stringBuilder.append(this.adUnitId);
        stringBuilder.append('\'');
        stringBuilder.append(", adListener=");
        Object object = this.adListener == this.a ? "this" : this.adListener;
        stringBuilder.append(object);
        stringBuilder.append(", revenueListener=");
        stringBuilder.append((Object)this.revenueListener);
        stringBuilder.append(", isReady=");
        stringBuilder.append(this.isReady());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    private class b
    implements a.a,
    MaxAdListener,
    MaxAdRevenueListener,
    MaxRewardedAdListener {
        private b() {
        }

        @Override
        public void onAdClicked(MaxAd maxAd) {
            j.d(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        @Override
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            boolean bl = MaxFullscreenAdImpl.this.i;
            MaxFullscreenAdImpl.this.i = false;
            com.applovin.impl.mediation.a.c c2 = (com.applovin.impl.mediation.a.c)maxAd;
            MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
            c c3 = c.a;
            Runnable runnable = new Runnable(this, maxAd, bl, c2, maxError){
                final /* synthetic */ MaxAd a;
                final /* synthetic */ boolean b;
                final /* synthetic */ com.applovin.impl.mediation.a.c c;
                final /* synthetic */ MaxError d;
                final /* synthetic */ b e;
                {
                    this.e = b2;
                    this.a = maxAd;
                    this.b = bl;
                    this.c = c2;
                    this.d = maxError;
                }

                public void run() {
                    MaxFullscreenAdImpl.a(this.e.MaxFullscreenAdImpl.this, this.a);
                    if (!this.b && this.c.B() && this.e.MaxFullscreenAdImpl.this.sdk.I().a(this.e.MaxFullscreenAdImpl.this.adUnitId)) {
                        com.applovin.sdk.AppLovinSdkUtils.runOnUiThread(true, new Runnable(this){
                            final /* synthetic */ 4 a;
                            {
                                this.a = var1_1;
                            }

                            public void run() {
                                MaxFullscreenAdImpl.b(this.a.e.MaxFullscreenAdImpl.this, true);
                                this.a.e.MaxFullscreenAdImpl.this.loadAd(MaxFullscreenAdImpl.m(this.a.e.MaxFullscreenAdImpl.this).getActivity());
                            }
                        });
                        return;
                    }
                    j.a(this.e.MaxFullscreenAdImpl.this.adListener, this.a, this.d, true);
                }
            };
            maxFullscreenAdImpl.a(c3, runnable);
        }

        @Override
        public void onAdDisplayed(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.i = false;
            MaxFullscreenAdImpl.this.b.a();
            j.b(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        @Override
        public void onAdHidden(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.i = false;
            MaxFullscreenAdImpl.this.c.a(maxAd);
            MaxFullscreenAdImpl.this.a(c.a, new Runnable(this, maxAd){
                final /* synthetic */ MaxAd a;
                final /* synthetic */ b b;
                {
                    this.b = b2;
                    this.a = maxAd;
                }

                public void run() {
                    MaxFullscreenAdImpl.a(this.b.MaxFullscreenAdImpl.this, this.a);
                    j.c(this.b.MaxFullscreenAdImpl.this.adListener, this.a, true);
                }
            });
        }

        @Override
        public void onAdLoadFailed(String string2, MaxError maxError) {
            MaxFullscreenAdImpl.this.b();
            MaxFullscreenAdImpl.this.a(c.a, new Runnable(this, string2, maxError){
                final /* synthetic */ String a;
                final /* synthetic */ MaxError b;
                final /* synthetic */ b c;
                {
                    this.c = b2;
                    this.a = string2;
                    this.b = maxError;
                }

                public void run() {
                    j.a(this.c.MaxFullscreenAdImpl.this.adListener, this.a, this.b, true);
                }
            });
        }

        @Override
        public void onAdLoaded(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.a((com.applovin.impl.mediation.a.c)maxAd);
            if (MaxFullscreenAdImpl.this.g.compareAndSet(true, false)) {
                MaxFullscreenAdImpl.this.extraParameters.remove((Object)"expired_ad_ad_unit_id");
                return;
            }
            MaxFullscreenAdImpl.this.a(c.c, new Runnable(this, maxAd){
                final /* synthetic */ MaxAd a;
                final /* synthetic */ b b;
                {
                    this.b = b2;
                    this.a = maxAd;
                }

                public void run() {
                    if (MaxFullscreenAdImpl.e(this.b.MaxFullscreenAdImpl.this)) {
                        Activity activity = (Activity)MaxFullscreenAdImpl.f(this.b.MaxFullscreenAdImpl.this).get();
                        if (activity == null) {
                            activity = this.b.MaxFullscreenAdImpl.this.sdk.an();
                        }
                        Activity activity2 = activity;
                        if (MaxFullscreenAdImpl.g(this.b.MaxFullscreenAdImpl.this)) {
                            this.b.MaxFullscreenAdImpl.this.showAd(MaxFullscreenAdImpl.b(this.b.MaxFullscreenAdImpl.this).getPlacement(), MaxFullscreenAdImpl.b(this.b.MaxFullscreenAdImpl.this).Y(), (ViewGroup)MaxFullscreenAdImpl.h(this.b.MaxFullscreenAdImpl.this).get(), (Lifecycle)MaxFullscreenAdImpl.i(this.b.MaxFullscreenAdImpl.this).get(), activity2);
                            return;
                        }
                        this.b.MaxFullscreenAdImpl.this.showAd(MaxFullscreenAdImpl.b(this.b.MaxFullscreenAdImpl.this).getPlacement(), MaxFullscreenAdImpl.b(this.b.MaxFullscreenAdImpl.this).Y(), activity2);
                        return;
                    }
                    j.a(this.b.MaxFullscreenAdImpl.this.adListener, this.a, true);
                }
            });
        }

        @Override
        public void onAdRevenuePaid(MaxAd maxAd) {
            j.a(MaxFullscreenAdImpl.this.revenueListener, maxAd);
        }

        @Override
        public void onRewardedVideoCompleted(MaxAd maxAd) {
            j.f(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        @Override
        public void onRewardedVideoStarted(MaxAd maxAd) {
            j.e(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        @Override
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            j.a(MaxFullscreenAdImpl.this.adListener, maxAd, maxReward, true);
        }
    }

}

