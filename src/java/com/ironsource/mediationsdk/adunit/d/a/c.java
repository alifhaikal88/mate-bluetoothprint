/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
 *  com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
 *  com.ironsource.mediationsdk.adunit.b.a
 *  com.ironsource.mediationsdk.adunit.b.b
 *  com.ironsource.mediationsdk.adunit.b.c
 *  com.ironsource.mediationsdk.adunit.b.d
 *  com.ironsource.mediationsdk.adunit.b.d$b
 *  com.ironsource.mediationsdk.adunit.b.e
 *  com.ironsource.mediationsdk.adunit.b.g
 *  com.ironsource.mediationsdk.adunit.b.h
 *  com.ironsource.mediationsdk.adunit.b.i
 *  com.ironsource.mediationsdk.adunit.b.j
 *  com.ironsource.mediationsdk.c.b
 *  com.ironsource.mediationsdk.c.b$a
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.model.a
 *  com.ironsource.mediationsdk.utils.d
 *  com.ironsource.mediationsdk.utils.m
 *  com.ironsource.mediationsdk.utils.m$a
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.d.a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.adunit.b.d;
import com.ironsource.mediationsdk.adunit.b.g;
import com.ironsource.mediationsdk.adunit.b.h;
import com.ironsource.mediationsdk.adunit.b.i;
import com.ironsource.mediationsdk.adunit.b.j;
import com.ironsource.mediationsdk.c.b;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.d;
import com.ironsource.mediationsdk.utils.m;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public abstract class c<Listener extends com.ironsource.mediationsdk.adunit.c.b.c>
implements AdapterAdListener,
NetworkInitializationListener,
com.ironsource.mediationsdk.adunit.b.c,
b.a,
m.a {
    private com.ironsource.mediationsdk.model.a a;
    private JSONObject b;
    protected com.ironsource.mediationsdk.adunit.d.a c;
    protected Listener d;
    protected BaseAdAdapter<?, AdapterAdListener> e;
    protected com.ironsource.mediationsdk.adunit.b.d f;
    protected a g;
    protected Placement h;
    protected AdData i;
    protected final Object j;
    private String k;
    private Long l;
    private d m;
    private b n;

    public c(com.ironsource.mediationsdk.adunit.d.a a2, BaseAdAdapter<?, ?> baseAdAdapter, com.ironsource.mediationsdk.model.a a3, Listener Listener) {
        this.c = a2;
        this.d = Listener;
        this.f = new com.ironsource.mediationsdk.adunit.b.d(a2.a, d.b.b, (com.ironsource.mediationsdk.adunit.b.c)this);
        this.a = a3;
        this.b = a3.b;
        this.e = baseAdAdapter;
        this.n = new b(1000L * (long)this.c.d);
        this.j = new Object();
        this.g = a.a;
    }

    private void a(AdapterErrorType adapterErrorType, int n2, String string, long l2) {
        if (this.f != null) {
            if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
                if (this.e()) {
                    this.f.c.c(l2, n2);
                    return;
                }
                this.f.c.b(l2, n2);
                return;
            }
            if (!TextUtils.isEmpty((CharSequence)string)) {
                if (this.e()) {
                    this.f.c.b(l2, n2, string);
                    return;
                }
                this.f.c.a(l2, n2, string);
                return;
            }
            this.f.c.a(l2, n2);
        }
    }

    private boolean y() {
        return this.g == a.b;
    }

    protected AdData a(String string, Map<String, Object> map) {
        return new AdData(string, this.v(), this.a(map));
    }

    /*
     * Exception decompiling
     */
    public Map<String, Object> a(com.ironsource.mediationsdk.adunit.b.b var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55 : ALOAD_2 : trying to set 1 previously set to 0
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

    protected Map<String, Object> a(Map<String, Object> hashMap) {
        if (hashMap == null) {
            hashMap = new HashMap();
        }
        hashMap.put((Object)"userId", (Object)this.c.b);
        return hashMap;
    }

    protected void a() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.e;
        if (baseAdAdapter instanceof AdapterAdFullScreenInterface) {
            ((AdapterAdFullScreenInterface)baseAdAdapter).loadAd(this.i, ContextProvider.getInstance().getCurrentActiveActivity(), (AdapterAdListener)this);
            return;
        }
        IronLog.INTERNAL.error(this.b("adapter not instance of AdapterAdFullScreenInterface"));
    }

    protected final void a(a a2) {
        this.g = a2;
    }

    public final void a(String string) {
        e.a();
        this.k = e.d(string);
    }

    protected final String b(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.c.a.name());
        stringBuilder.append(" - ");
        stringBuilder.append(this.o());
        stringBuilder.append(" - state = ");
        stringBuilder.append((Object)this.g);
        String string2 = stringBuilder.toString();
        if (TextUtils.isEmpty((CharSequence)string)) {
            return string2;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string2);
        stringBuilder2.append(" - ");
        stringBuilder2.append(string);
        return stringBuilder2.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b() {
        Object object;
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("state = ");
        stringBuilder.append((Object)this.g);
        stringBuilder.append(", isBidder = ");
        stringBuilder.append(this.k());
        ironLog.verbose(this.b(stringBuilder.toString()));
        long l2 = d.a((d)this.m);
        Object object2 = object = this.j;
        synchronized (object2) {
            if (this.f()) {
                this.g = a.g;
                com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
                if (d2 != null) {
                    d2.c.a(l2, 1025);
                    this.f.c.a(l2, 1025, "time out");
                }
                // MONITOREXIT [2, 5] lbl16 : w: MONITOREXIT : var14_5
                this.d.a(ErrorBuilder.buildLoadFailedError("time out"), this);
                return;
            }
            Object[] arrobject = new Object[]{this.o(), this.g, 1025};
            String string = String.format((String)"unexpected timeout for %s, state - %s, error - %s", (Object[])arrobject);
            com.ironsource.mediationsdk.adunit.b.d d3 = this.f;
            if (d3 != null) {
                d3.g.l(string);
            }
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void b(String var1_1, Map<String, Object> var2_2) {
        block12 : {
            block11 : {
                try {
                    IronLog.INTERNAL.verbose(this.b(null));
                    var8_3 = this.e();
                    var9_4 = false;
                    if (var8_3) {
                        this.f.c.a();
                    } else {
                        this.f.c.a(false);
                    }
                    this.l = null;
                    this.m = new d();
                    this.i = this.a(var1_1, var2_2);
                    var19_6 = var10_5 = this.j;
                    // MONITORENTER : var19_6
                    if (this.g == a.a) break block11;
                    var9_4 = true;
                    break block12;
                }
                catch (Throwable var3_12) {
                    var4_13 = new StringBuilder("loadAd - exception = ");
                    var4_13.append(var3_12.getLocalizedMessage());
                    var6_14 = var4_13.toString();
                    IronLog.INTERNAL.error(this.b(var6_14));
                    var7_15 = this.f;
                    if (var7_15 != null) {
                        var7_15.g.n(var6_14);
                    }
                    this.onInitFailed(com.ironsource.mediationsdk.adunit.a.a.a(this.c.a), var6_14);
                    return;
                }
            }
            this.g = a.b;
        }
        // MONITOREXIT : var19_6
        if (!var9_4) ** GOTO lbl40
        var16_7 = new StringBuilder("loadAd - incorrect state while loading, state = ");
        var16_7.append((Object)this.g);
        var18_8 = var16_7.toString();
        IronLog.INTERNAL.error(this.b(var18_8));
        this.f.g.n(var18_8);
        this.onInitFailed(com.ironsource.mediationsdk.adunit.a.a.a(this.c.a), var18_8);
        return;
lbl40: // 1 sources:
        this.n.a((b.a)this);
        var12_9 = this.e.getNetworkAdapter();
        if (var12_9 != null) {
            var12_9.init(this.i, ContextProvider.getInstance().getApplicationContext(), (NetworkInitializationListener)this);
            return;
        }
        var13_10 = new StringBuilder("loadAd - network adapter not available ");
        var13_10.append(this.o());
        var15_11 = var13_10.toString();
        IronLog.INTERNAL.error(this.b(var15_11));
        this.onInitFailed(com.ironsource.mediationsdk.adunit.a.a.a(this.c.a), var15_11);
    }

    public boolean b_() {
        return this.g();
    }

    protected boolean d() {
        return true;
    }

    protected boolean e() {
        return false;
    }

    public final boolean f() {
        return this.g == a.b || this.g == a.d;
        {
        }
    }

    public final boolean g() {
        return this.g == a.e;
    }

    public final boolean h() {
        return this.g == a.g;
    }

    public final void i() {
        IronLog.INTERNAL.verbose(this.b(null));
        com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
        if (d2 != null) {
            d2.f.a();
        }
    }

    public final Long j() {
        return this.l;
    }

    public final boolean k() {
        return this.a.d;
    }

    public final int l() {
        return this.a.f;
    }

    public final int m() {
        return this.a.g;
    }

    public final String n() {
        return this.a.a.getProviderName();
    }

    public final String o() {
        Object[] arrobject = new Object[]{this.n(), this.hashCode()};
        return String.format((String)"%s %s", (Object[])arrobject);
    }

    @Override
    public void onAdClicked() {
        IronLog.INTERNAL.verbose(this.b(null));
        com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
        if (d2 != null) {
            d2.f.c(this.x());
        }
        this.d.h(this);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onAdLoadFailed(AdapterErrorType adapterErrorType, int n2, String string) {
        Object object;
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("error = ");
        stringBuilder.append(n2);
        stringBuilder.append(", ");
        stringBuilder.append(string);
        ironLog.verbose(this.b(stringBuilder.toString()));
        b b2 = this.n;
        if (b2 != null) {
            b2.d();
        }
        long l2 = d.a((d)this.m);
        Object object2 = object = this.j;
        synchronized (object2) {
            if (this.g == a.d) {
                this.a(adapterErrorType, n2, string, l2);
                this.g = a.g;
                // MONITOREXIT [2, 10] lbl16 : w: MONITOREXIT : var19_9
                this.d.a(new IronSourceError(n2, string), this);
                return;
            }
            if (this.g == a.g) {
                this.a(adapterErrorType, n2, string, l2);
                return;
            }
            if (this.g == a.e && adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED) {
                this.l = System.currentTimeMillis();
                com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
                if (d2 != null) {
                    j j2 = d2.g;
                    Object[] arrobject = new Object[]{this.a.a.getProviderName(), this.g};
                    j2.p(String.format((String)"ad expired for %s, state = %s", (Object[])arrobject));
                }
                return;
            }
            Object[] arrobject = new Object[]{this.o(), this.g, n2, string};
            String string2 = String.format((String)"unexpected load failed for %s, state - %s, error - %s, %s", (Object[])arrobject);
            if (this.f != null) {
                if (this.e()) {
                    this.f.g.i(string2);
                } else if (this.c.a != IronSource.AD_UNIT.REWARDED_VIDEO || this.g != a.f) {
                    this.f.g.h(string2);
                }
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onAdLoadSuccess() {
        boolean bl;
        Object object;
        IronLog.INTERNAL.verbose(this.b(null));
        b b2 = this.n;
        if (b2 != null) {
            b2.d();
        }
        Object object2 = object = this.j;
        synchronized (object2) {
            if (this.g == a.d) {
                long l2 = d.a((d)this.m);
                if (this.f != null) {
                    if (this.e()) {
                        this.f.c.a(l2);
                    } else {
                        this.f.c.a(l2, false);
                    }
                }
                this.g = a.e;
                bl = this.d();
            } else {
                a a2 = this.g;
                a a3 = a.g;
                bl = false;
                if (a2 != a3) {
                    Object[] arrobject = new Object[]{this.o(), this.g};
                    String string = String.format((String)"unexpected load success for %s, state - %s", (Object[])arrobject);
                    com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
                    bl = false;
                    if (d2 != null) {
                        if (this.e()) {
                            this.f.g.g(string);
                            return;
                        }
                        this.f.g.f(string);
                    }
                }
            }
        }
        if (!bl) return;
        this.d.f(this);
    }

    @Override
    public void onAdOpened() {
        IronLog.INTERNAL.verbose(this.b(null));
        this.g = a.f;
        com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
        if (d2 != null) {
            d2.f.b(this.x());
        }
        this.d.g(this);
    }

    public void onInitFailed(int n2, String string) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("error = ");
        stringBuilder.append(n2);
        stringBuilder.append(", ");
        stringBuilder.append(string);
        ironLog.verbose(this.b(stringBuilder.toString()));
        if (this.y()) {
            b b2 = this.n;
            if (b2 != null) {
                b2.d();
            }
            this.g = a.g;
            long l2 = d.a((d)this.m);
            this.a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, n2, string, l2);
            this.d.a(new IronSourceError(n2, string), this);
            return;
        }
        if (this.g != a.g) {
            Object[] arrobject = new Object[]{this.o(), this.g, n2, string};
            String string2 = String.format((String)"unexpected init failed for %s, state - %s, error - %s, %s", (Object[])arrobject);
            com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
            if (d2 != null) {
                d2.g.c(string2);
            }
        }
    }

    public void onInitSuccess() {
        IronLog.INTERNAL.verbose(this.b(null));
        if (this.y()) {
            b b2 = this.n;
            if (b2 != null) {
                b2.d();
            }
            this.g = a.c;
            IronLog.INTERNAL.verbose(this.b(null));
            this.g = a.d;
            try {
                this.n.a((b.a)this);
                this.a();
                return;
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder("unexpected error while calling adapter.loadAd() - ");
                stringBuilder.append(throwable.getLocalizedMessage());
                stringBuilder.append(" - state = ");
                stringBuilder.append((Object)this.g);
                String string = stringBuilder.toString();
                IronLog.INTERNAL.error(this.b(string));
                com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
                if (d2 != null) {
                    d2.g.n(string);
                }
                this.onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, string);
                return;
            }
        }
        if (this.g != a.g) {
            Object[] arrobject = new Object[]{this.o(), this.g};
            String string = String.format((String)"unexpected init success for %s, state - %s", (Object[])arrobject);
            com.ironsource.mediationsdk.adunit.b.d d3 = this.f;
            if (d3 != null) {
                d3.g.b(string);
            }
        }
    }

    public final String p() {
        return this.a.a.getProviderTypeForReflection();
    }

    public final String q() {
        return this.c.g;
    }

    public final IronSource.AD_UNIT r() {
        return this.c.a;
    }

    public final void s() {
        com.ironsource.mediationsdk.adunit.b.d d2;
        b b2;
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.e;
        if (baseAdAdapter != null) {
            try {
                baseAdAdapter.releaseMemory();
                this.e = null;
            }
            catch (Exception exception) {
                StringBuilder stringBuilder = new StringBuilder("Exception while calling adapter.releaseMemory() from ");
                stringBuilder.append(this.a.a.getProviderName());
                stringBuilder.append(" - ");
                stringBuilder.append(exception.getLocalizedMessage());
                stringBuilder.append(" - state = ");
                stringBuilder.append((Object)this.g);
                String string = stringBuilder.toString();
                IronLog.INTERNAL.error(this.b(string));
                this.f.g.n(string);
            }
        }
        if ((d2 = this.f) != null) {
            d2.a = null;
            d2.d = null;
            d2.e = null;
            d2.b = null;
            d2.c = null;
            d2.f = null;
            d2.g = null;
            this.f = null;
        }
        if ((b2 = this.n) != null) {
            b2.c();
            this.n = null;
        }
    }

    public final Integer t() {
        com.ironsource.mediationsdk.adunit.d.a a2 = this.c;
        if (a2 != null) {
            return a2.e;
        }
        return null;
    }

    public final boolean u() {
        return this.g == a.f;
    }

    protected final Map<String, Object> v() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(com.ironsource.mediationsdk.d.c.a(this.b));
        return hashMap;
    }

    protected final String w() {
        return this.b(null);
    }

    protected final String x() {
        Placement placement = this.h;
        if (placement == null) {
            return "";
        }
        return placement.getPlacementName();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        public static final /* enum */ a f;
        public static final /* enum */ a g;
        private static final /* synthetic */ a[] h;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a a7;
            a a8;
            a = a3 = new a();
            b = a5 = new a();
            c = a8 = new a();
            d = a4 = new a();
            e = a2 = new a();
            f = a7 = new a();
            g = a6 = new a();
            h = new a[]{a3, a5, a8, a4, a2, a7, a6};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])h.clone();
        }
    }

}

