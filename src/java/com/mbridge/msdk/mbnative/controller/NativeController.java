/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.drawable.BitmapDrawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Message
 *  android.text.TextUtils
 *  android.util.DisplayMetrics
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnGlobalLayoutListener
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.a.b
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.e
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.click.a
 *  com.mbridge.msdk.click.b
 *  com.mbridge.msdk.foundation.db.f
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.j
 *  com.mbridge.msdk.foundation.db.k
 *  com.mbridge.msdk.foundation.db.q
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignUnit
 *  com.mbridge.msdk.foundation.entity.e
 *  com.mbridge.msdk.foundation.entity.f
 *  com.mbridge.msdk.foundation.entity.g
 *  com.mbridge.msdk.foundation.entity.j
 *  com.mbridge.msdk.foundation.entity.k
 *  com.mbridge.msdk.foundation.entity.n
 *  com.mbridge.msdk.foundation.same.a
 *  com.mbridge.msdk.foundation.same.a.d
 *  com.mbridge.msdk.foundation.same.net.c.b
 *  com.mbridge.msdk.foundation.same.net.e
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.net.g.d
 *  com.mbridge.msdk.foundation.same.report.n
 *  com.mbridge.msdk.foundation.same.report.p
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.u
 *  com.mbridge.msdk.foundation.tools.w
 *  com.mbridge.msdk.mbnative.a.b
 *  com.mbridge.msdk.mbnative.a.c
 *  com.mbridge.msdk.mbnative.b.a
 *  com.mbridge.msdk.mbnative.controller.a
 *  com.mbridge.msdk.mbnative.controller.a$a
 *  com.mbridge.msdk.mbnative.controller.b
 *  com.mbridge.msdk.mbnative.e.a.a
 *  com.mbridge.msdk.mbnative.e.a.b
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.Frame
 *  com.mbridge.msdk.out.NativeListener
 *  com.mbridge.msdk.out.NativeListener$NativeAdListener
 *  com.mbridge.msdk.out.NativeListener$NativeTrackingListener
 *  com.mbridge.msdk.videocommon.download.a
 *  com.mbridge.msdk.videocommon.download.c
 *  com.mbridge.msdk.videocommon.download.g
 *  com.mbridge.msdk.videocommon.download.g$b
 *  com.mbridge.msdk.videocommon.download.g$d
 *  com.mbridge.msdk.videocommon.download.n
 *  com.mbridge.msdk.widget.a
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Hashtable
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Queue
 *  java.util.Timer
 *  java.util.TimerTask
 *  java.util.concurrent.CopyOnWriteArrayList
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.db.q;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.e.a;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbnative.controller.a;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.out.OnImageLoadListener;
import com.mbridge.msdk.videocommon.download.g;
import com.mbridge.msdk.videocommon.download.n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

public class NativeController {
    private static boolean A = false;
    public static Map<String, Long> c = new HashMap();
    private static final String e = "NativeController";
    private int B;
    private int C;
    private int D;
    private int E;
    private com.mbridge.msdk.foundation.same.e.b F;
    private List<com.mbridge.msdk.mbnative.controller.a> G;
    private List<a.a> H;
    private CopyOnWriteArrayList<com.mbridge.msdk.foundation.same.e.a> I;
    private Hashtable<String, AdSession> J;
    private int K;
    private int L;
    private a M;
    private boolean N;
    private boolean O;
    private Timer P;
    private String Q;
    private String R;
    private ViewTreeObserver.OnGlobalLayoutListener S;
    private com.mbridge.msdk.c.f T;
    private long U;
    private int V;
    private int W;
    private boolean X;
    private int Y;
    private int Z;
    protected List<Integer> a;
    private boolean aa;
    protected List<Integer> b;
    Map<String, Object> d;
    private com.mbridge.msdk.c.e f;
    private com.mbridge.msdk.mbnative.c.a g;
    private NativeListener.NativeTrackingListener h;
    private Context i;
    private String j;
    private String k;
    private Queue<Integer> l;
    private Queue<Long> m;
    private String n;
    private e o;
    private p p;
    private String q;
    private com.mbridge.msdk.click.a r;
    private int s;
    private int t;
    private int u;
    private int v;
    private String w;
    private boolean x;
    private boolean y;
    private boolean z;

    public NativeController() {
        this.s = 1;
        this.t = 1;
        this.u = -1;
        this.v = 0;
        this.x = false;
        this.y = false;
        this.z = false;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.I = new CopyOnWriteArrayList();
        this.J = new Hashtable();
        this.K = 1;
        this.L = 2;
        this.Q = "";
        this.R = "";
    }

    /*
     * Exception decompiling
     */
    public NativeController(com.mbridge.msdk.mbnative.c.a var1, NativeListener.NativeTrackingListener var2, Map<String, Object> var3, Context var4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl524 : RETURN : trying to set 1 previously set to 0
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

    private int a(String string) {
        block5 : {
            int n2;
            JSONArray jSONArray;
            if (string == null) {
                return 0;
            }
            try {
                jSONArray = new JSONArray(string);
                if (jSONArray.length() <= 0) break block5;
                n2 = 0;
            }
            catch (Exception exception) {
                aa.d((String)e, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)exception));
            }
            do {
                block6 : {
                    if (n2 >= jSONArray.length()) break block5;
                    JSONObject jSONObject = (JSONObject)jSONArray.opt(n2);
                    if (2 != jSONObject.optInt("id", 0)) break block6;
                    int n3 = jSONObject.optInt("ad_num");
                    return n3;
                }
                ++n2;
            } while (true);
        }
        return 0;
    }

    private AdSession a(CampaignEx campaignEx) {
        String string;
        AdSession adSession;
        if (this.J == null) {
            this.J = new Hashtable();
        }
        if ((adSession = (AdSession)this.J.get((Object)(string = campaignEx.getRequestIdNotice()))) == null && campaignEx.isActiveOm()) {
            adSession = com.mbridge.msdk.a.b.a((Context)this.i, (boolean)true, (String)campaignEx.getOmid(), (String)campaignEx.getRequestId(), (String)campaignEx.getId(), (String)this.j, (String)"", (String)campaignEx.getRequestIdNotice());
        }
        if (adSession != null) {
            this.J.put((Object)string, (Object)adSession);
        }
        return adSession;
    }

    private List<Campaign> a(int n2, List<Campaign> list) {
        int n3 = 1;
        if (n2 == n3 && this.d.containsKey((Object)"native_info") && list != null && list.size() > 0) {
            int n4;
            int n5;
            CampaignEx campaignEx = (CampaignEx)list.get(0);
            if (campaignEx != null) {
                n3 = campaignEx.getTemplate();
            }
            if (n3 == 2) {
                int n6;
                int n7;
                if (list != null && (n6 = list.size()) >= (n7 = this.Y)) {
                    return list.subList(0, n7);
                }
            } else if (n3 == 3 && list != null && (n5 = list.size()) >= (n4 = this.Z)) {
                list = list.subList(0, n4);
            }
        }
        return list;
    }

    static /* synthetic */ List a(NativeController nativeController, int n2, List list) {
        return nativeController.a(n2, (List<Campaign>)list);
    }

    static /* synthetic */ List a(NativeController nativeController, List list, boolean bl) {
        if (list != null) {
            for (int i2 = -1 + list.size(); i2 >= 0; --i2) {
                CampaignEx campaignEx;
                Campaign campaign = (Campaign)list.get(i2);
                String string = campaign.getId();
                boolean bl2 = campaign instanceof CampaignEx;
                if (bl2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string);
                    CampaignEx campaignEx2 = (CampaignEx)campaign;
                    stringBuilder.append(campaignEx2.getVideoUrlEncode());
                    stringBuilder.append(campaignEx2.getBidToken());
                    string = stringBuilder.toString();
                }
                com.mbridge.msdk.videocommon.download.a a2 = com.mbridge.msdk.videocommon.download.c.getInstance().a(nativeController.j, string);
                if (bl) {
                    if (a2 != null && n.a((com.mbridge.msdk.videocommon.download.a)a2, (int)nativeController.e().f())) continue;
                    Campaign campaign2 = (Campaign)list.remove(i2);
                    com.mbridge.msdk.mbnative.a.c.a((int)campaign.getType()).a(nativeController.j, campaign2, nativeController.Q);
                    continue;
                }
                if (!bl2 || !TextUtils.isEmpty((CharSequence)(campaignEx = (CampaignEx)campaign).getImageUrl()) || TextUtils.isEmpty((CharSequence)campaignEx.getVideoUrlEncode()) || a2 != null && n.a((com.mbridge.msdk.videocommon.download.a)a2, (int)nativeController.e().f())) continue;
                Campaign campaign3 = (Campaign)list.remove(i2);
                com.mbridge.msdk.mbnative.a.c.a((int)campaign.getType()).a(nativeController.j, campaign3, nativeController.Q);
            }
        }
        return list;
    }

    private void a(int n2, long l2, int n3, String string) {
        com.mbridge.msdk.mbnative.a.b b2;
        if (n3 == 0 && (b2 = com.mbridge.msdk.mbnative.a.c.a((int)n2)) != null) {
            this.t = (n2 == 1 || n2 == 2) && this.d.containsKey((Object)"native_info") ? this.K : this.s;
            if (this.a(this.a(n2, this.d((List<Campaign>)((List)b2.b((Object)this.j, this.t)))))) {
                return;
            }
        }
        if (n2 != 1) {
            if (n2 != 2) {
                this.b(n2, l2, n3, string);
                return;
            }
            this.b(2, l2, n3, string);
            return;
        }
        this.b(1, l2, n3, this.Q);
    }

    /*
     * Exception decompiling
     */
    private void a(View var1, View.OnClickListener var2, Class var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl37.1 : RETURN : trying to set 1 previously set to 0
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(final View view, CampaignEx campaignEx) {
        int n2;
        int n3;
        BitmapDrawable bitmapDrawable;
        block10 : {
            if (view instanceof FrameLayout && (bitmapDrawable = com.mbridge.msdk.foundation.controller.b.d().a(this.j, campaignEx.getAdType())) != null) {
                try {
                    n2 = ((ViewGroup)view).getChildCount();
                    n3 = 0;
                    break block10;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            return;
        }
        do {
            block12 : {
                ImageView imageView;
                block11 : {
                    imageView = null;
                    if (n3 >= n2) break block11;
                    View view2 = ((ViewGroup)view).getChildAt(n3);
                    if (!(view2 instanceof ImageView) || view2.getTag() == null || !"mb_wm".equals((Object)((String)view2.getTag()))) break block12;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
                    ((ImageView)view2).setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                    imageView = (ImageView)view2;
                }
                if (imageView == null) {
                    imageView = new ImageView(com.mbridge.msdk.foundation.controller.b.d().g());
                    imageView.setTag((Object)"mb_wm");
                    af.a(imageView, bitmapDrawable, view.getResources().getDisplayMetrics());
                    if (imageView.getParent() == null) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
                        ((FrameLayout)view).addView((View)imageView, (ViewGroup.LayoutParams)layoutParams);
                    }
                }
                this.S = new ViewTreeObserver.OnGlobalLayoutListener(){

                    public final void onGlobalLayout() {
                        if (imageView != null) {
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
                            imageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                        }
                    }
                };
                view.getViewTreeObserver().addOnGlobalLayoutListener(this.S);
                return;
            }
            ++n3;
        } while (true);
    }

    /*
     * Exception decompiling
     */
    private void a(View var1, Class var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl34.1 : RETURN : trying to set 1 previously set to 0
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(CampaignEx campaignEx, View view, List<View> list) {
        try {
            Context context = this.i;
            AdSession adSession = null;
            if (context != null) {
                adSession = null;
                if (campaignEx != null && (adSession = this.a(campaignEx)) != null) {
                    adSession.registerAdView(view);
                    adSession.start();
                }
            }
            AdSession adSession2 = adSession;
            com.mbridge.msdk.c.f f2 = this.T;
            int n2 = f2 != null ? f2.e() : 0;
            int n3 = campaignEx != null && campaignEx.getImpReportType() == 1 ? 0 : n2;
            final f f3 = new f(campaignEx, view, list, this, adSession2);
            if (this.I == null) {
                this.I = new CopyOnWriteArrayList();
            }
            this.I.add((Object)f3);
            f3.d = new a.b(){

                @Override
                public final void a(a.a a2) {
                    if (a2 == a.a.e && NativeController.this.I != null && NativeController.this.I.size() > 0 && NativeController.this.I.contains((Object)f3)) {
                        NativeController.this.I.remove((Object)f3);
                    }
                }
            };
            e e2 = this.o;
            if (e2 == null) return;
            {
                e2.postDelayed((Runnable)f3, (long)(n3 * 1000));
                return;
            }
        }
        catch (Exception exception) {
            aa.d((String)e, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)exception));
        }
    }

    private void a(final com.mbridge.msdk.mbnative.c.a a2, final String string, final CampaignEx campaignEx) {
        this.o.post(new Runnable(){

            public final void run() {
                a2.a(campaignEx, string);
            }
        });
    }

    static /* synthetic */ void a(NativeController nativeController, CampaignEx campaignEx) {
        if (!campaignEx.isReportClick()) {
            campaignEx.setReportClick(true);
            if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().l() != null) {
                com.mbridge.msdk.click.a.a((Context)nativeController.i, (CampaignEx)campaignEx, (String)campaignEx.getCampaignUnitId(), (String[])campaignEx.getNativeVideoTracking().l(), (boolean)false, (boolean)false);
            }
        }
    }

    /*
     * Exception decompiling
     */
    static /* synthetic */ void a(NativeController var0, CampaignEx var1, View var2, List var3, AdSession var4) {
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
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:885)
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

    private void a(final List<Campaign> list, final int n2, final NativeListener.NativeAdListener nativeAdListener) {
        this.o.post(new Runnable(){

            public final void run() {
                List list2 = list;
                if (list2 != null && list2.size() > 0) {
                    CampaignEx campaignEx = (CampaignEx)list.get(0);
                    NativeController.this.R = campaignEx.getRequestId();
                }
                NativeController.this.x = true;
                nativeAdListener.onAdLoaded(list, n2);
                com.mbridge.msdk.mbnative.d.a.a(NativeController.this.i, (List<Campaign>)list, NativeController.this.j);
            }
        });
    }

    private void a(final List<Campaign> list, final b b2) {
        Timer timer;
        this.f();
        final long l2 = System.currentTimeMillis();
        this.P = timer = new Timer();
        TimerTask timerTask = new TimerTask(){

            public final void run() {
                boolean bl;
                if (System.currentTimeMillis() - l2 >= 60000L) {
                    b2.a();
                    NativeController.this.f();
                    return;
                }
                int n2 = w.r((Context)NativeController.this.i);
                int n3 = NativeController.this.e().k();
                if (n2 != 9 && n3 == 2) {
                    b2.a();
                    NativeController.this.f();
                    return;
                }
                if (n3 == 3) {
                    b2.a();
                    NativeController.this.f();
                    return;
                }
                Iterator iterator = list.iterator();
                block0 : do {
                    bl = false;
                    while (iterator.hasNext()) {
                        com.mbridge.msdk.videocommon.download.a a2;
                        Campaign campaign = (Campaign)iterator.next();
                        String string = campaign.getId();
                        if (campaign instanceof CampaignEx) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(string);
                            CampaignEx campaignEx = (CampaignEx)campaign;
                            stringBuilder.append(campaignEx.getVideoUrlEncode());
                            stringBuilder.append(campaignEx.getBidToken());
                            string = stringBuilder.toString();
                        }
                        if ((a2 = com.mbridge.msdk.videocommon.download.c.getInstance().a(NativeController.this.j, string)) == null || !n.a((com.mbridge.msdk.videocommon.download.a)a2, (int)NativeController.this.e().f())) continue block0;
                        bl = true;
                    }
                    break;
                } while (true);
                if (bl) {
                    b2.a();
                    NativeController.this.f();
                }
            }
        };
        timer.schedule(timerTask, 0L, 1000L);
    }

    /*
     * Exception decompiling
     */
    private boolean a(int var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl349 : ILOAD : trying to set 1 previously set to 0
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

    private boolean a(final List<Campaign> list) {
        if (!TextUtils.isEmpty((CharSequence)this.Q) && list != null && list.size() == 0) {
            return false;
        }
        if (list != null && list.size() > 0) {
            final com.mbridge.msdk.mbnative.c.a a2 = this.g;
            if (a2 != null) {
                CampaignEx campaignEx = (CampaignEx)list.get(0);
                final int n2 = campaignEx != null ? campaignEx.getTemplate() : 2;
                k k2 = k.a((com.mbridge.msdk.foundation.db.g)h.a((Context)this.i));
                k2.b();
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    CampaignEx campaignEx2 = (CampaignEx)list.get(i2);
                    if (k2.a(campaignEx2.getId())) continue;
                    com.mbridge.msdk.foundation.entity.g g2 = new com.mbridge.msdk.foundation.entity.g();
                    g2.a(campaignEx2.getId());
                    g2.a(campaignEx2.getFca());
                    g2.b(campaignEx2.getFcb());
                    g2.d(0);
                    g2.c(0);
                    g2.a(System.currentTimeMillis());
                    k2.a(g2);
                }
                campaignEx.getType();
                if (this.O && this.N) {
                    if (this.e().h() == 3) {
                        final List<Campaign> list2 = this.b(list);
                        if (list != null && list.size() > 0) {
                            b b2 = new b(){

                                @Override
                                public final void a() {
                                    List list3 = NativeController.a(NativeController.this, list2, true);
                                    if (list3 != null && list3.size() > 0) {
                                        NativeController.this.a((List<Campaign>)list3, n2, a2);
                                        return;
                                    }
                                    NativeController.this.a(a2, "has no ads", (CampaignEx)list.get(0));
                                }
                            };
                            this.a(list, b2);
                        } else {
                            this.a(a2, "has no ads", null);
                        }
                    } else {
                        List<Campaign> list3 = this.c(list);
                        if (list3 != null && list3.size() > 0) {
                            this.a(list3, new b(){

                                @Override
                                public final void a() {
                                    List list2 = NativeController.a(NativeController.this, list, false);
                                    if (list2 != null && list2.size() > 0) {
                                        NativeController.this.a((List<Campaign>)list2, n2, a2);
                                        return;
                                    }
                                    NativeController.this.a(a2, "has no ads", null);
                                }
                            });
                        } else {
                            this.a(list, n2, a2);
                        }
                    }
                } else if (list != null && list.size() > 0) {
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext()) {
                        ((Campaign)iterator.next()).setVideoLength(0);
                    }
                    this.a(list, n2, a2);
                } else {
                    this.a(a2, "has no ads", null);
                }
            }
            return true;
        }
        return false;
    }

    public static boolean a(Map<String, Object> map) {
        if (map != null) {
            try {
                Object object;
                if (map.containsKey((Object)"app_id") && map.containsKey((Object)"app_key") && map.containsKey((Object)"key_word") && (object = map.get((Object)"key_word")) != null) {
                    return true;
                }
            }
            catch (Exception exception) {
                aa.d((String)e, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)exception));
            }
        }
        return false;
    }

    private List<Campaign> b(List<Campaign> list) {
        if (list != null) {
            int n2 = list.size();
            CampaignEx campaignEx = null;
            for (int i2 = n2 - 1; i2 >= 0; --i2) {
                try {
                    CampaignEx campaignEx2;
                    campaignEx = campaignEx2 = (CampaignEx)list.get(i2);
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
                if (campaignEx == null || !TextUtils.isEmpty((CharSequence)campaignEx.getVideoUrlEncode())) continue;
                Campaign campaign = (Campaign)list.remove(i2);
                com.mbridge.msdk.mbnative.a.c.a((int)campaignEx.getType()).a(this.j, campaign, this.Q);
                String string = e;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("remove no videoURL ads:");
                stringBuilder.append((Object)campaign);
                aa.a((String)string, (String)stringBuilder.toString());
            }
        }
        return list;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List<String> b(Map<String, Object> map) {
        ArrayList arrayList;
        block7 : {
            void var2_11;
            block8 : {
                ArrayList arrayList2;
                JSONArray jSONArray;
                arrayList = null;
                try {
                    boolean bl = map.get((Object)"key_word") instanceof String;
                    arrayList = null;
                    if (!bl) break block7;
                    String string = (String)map.get((Object)"key_word");
                    if (TextUtils.isEmpty((CharSequence)string)) {
                        return null;
                    }
                    jSONArray = new JSONArray(string);
                    if (jSONArray.length() == 0) {
                        return null;
                    }
                    arrayList2 = new ArrayList();
                }
                catch (Exception exception) {
                    // empty catch block
                    break block8;
                }
                try {
                    for (int n2 = 0; n2 < jSONArray.length(); ++n2) {
                        String string;
                        JSONObject jSONObject = jSONArray.optJSONObject(n2);
                        if (jSONObject == null || TextUtils.isEmpty((CharSequence)(string = jSONObject.optString("p")))) continue;
                        arrayList2.add((Object)string);
                    }
                    return arrayList2;
                }
                catch (Exception exception) {
                    arrayList = arrayList2;
                }
            }
            aa.d((String)e, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)var2_11));
        }
        return arrayList;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void b(int n2, long l2, int n3, String string) {
        JSONArray jSONArray;
        com.mbridge.msdk.foundation.entity.k k2;
        String string2;
        block43 : {
            boolean bl;
            block44 : {
                boolean bl2;
                NativeController nativeController = this;
                // MONITORENTER : nativeController
                if (this.d.containsKey((Object)"native_info")) {
                    this.t = Math.max((int)this.Y, (int)this.Z);
                }
                if (n3 != 0) break block43;
                com.mbridge.msdk.mbnative.a.b b2 = com.mbridge.msdk.mbnative.a.c.a((int)n2);
                if (b2 == null || !(bl2 = this.a(this.a(1, this.d((List<Campaign>)((List)b2.b((Object)this.j, this.t))))))) break block44;
                // MONITOREXIT : nativeController
                return;
            }
            a a2 = this.M;
            if (a2 != null && !this.X) {
                a2.b(true);
            }
            if (this.X && !this.x) {
                this.a("mb load failed", n3, string, null);
            }
            if (bl = this.aa) break block43;
            // MONITOREXIT : nativeController
            return;
        }
        int n4 = this.u;
        if (n4 == -1) {
            this.u = n2;
        } else if (n4 != n2) {
            this.v = 0;
        }
        com.mbridge.msdk.foundation.db.f.a((com.mbridge.msdk.foundation.db.g)h.a((Context)this.i)).a();
        com.mbridge.msdk.mbnative.e.a.a a3 = new com.mbridge.msdk.mbnative.e.a.a(this.i);
        com.mbridge.msdk.foundation.same.net.g.d d2 = new com.mbridge.msdk.foundation.same.net.g.d();
        String string3 = com.mbridge.msdk.foundation.controller.b.d().h();
        String string4 = com.mbridge.msdk.foundation.controller.b.d().j();
        Map<String, Object> map = this.d;
        if (map != null && map.containsKey((Object)"app_id") && this.d.containsKey((Object)"app_key") && this.d.containsKey((Object)"key_word") && this.d.get((Object)"key_word") != null) {
            if (this.d.get((Object)"app_id") instanceof String) {
                string3 = (String)this.d.get((Object)"app_id");
            }
            if (this.d.get((Object)"app_key") instanceof String) {
                string4 = (String)this.d.get((Object)"app_key");
            }
            boolean bl = this.d.get((Object)"key_word") instanceof String;
            String string5 = null;
            if (bl) {
                string5 = (String)this.d.get((Object)"key_word");
            }
            if (!TextUtils.isEmpty(string5)) {
                d2.a("smart", u.a((String)string5));
            }
        }
        d2.a("app_id", string3);
        d2.a("unit_id", this.j);
        if (!TextUtils.isEmpty((CharSequence)this.k)) {
            d2.a(MBridgeConstans.PLACEMENT_ID, this.k);
        }
        d2.a("req_type", "2");
        if (!TextUtils.isEmpty((CharSequence)this.w)) {
            d2.a("category", this.w);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(string4);
        d2.a("sign", SameMD5.getMD5(stringBuilder.toString()));
        if (this.W > 0 && n3 == 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.W);
            stringBuilder2.append("");
            d2.a("ad_num", stringBuilder2.toString());
        } else {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(this.s);
            stringBuilder3.append("");
            d2.a("ad_num", stringBuilder3.toString());
        }
        String string6 = af.h(this.j);
        if (!TextUtils.isEmpty((CharSequence)string6)) {
            d2.a("j", string6);
        }
        d2.a("only_impression", "1");
        d2.a("ping_mode", "1");
        if (this.D != 0) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(this.D);
            stringBuilder4.append("");
            d2.a("frame_num", stringBuilder4.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)this.n)) {
            d2.a("native_info", this.n);
            if (n2 == 1 && !com.mbridge.msdk.click.a.a) {
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append(this.K);
                stringBuilder5.append("");
                d2.a("tnum", stringBuilder5.toString());
            }
        } else if (n2 == 1 && !com.mbridge.msdk.click.a.a) {
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(this.s);
            stringBuilder6.append("");
            d2.a("tnum", stringBuilder6.toString());
        }
        if (!TextUtils.isEmpty((CharSequence)(string2 = com.mbridge.msdk.foundation.same.a.d.a((String)this.j, (String)"native")))) {
            d2.a(com.mbridge.msdk.foundation.same.net.g.d.b, string2);
        }
        if (Build.VERSION.SDK_INT >= 14) {
            if (this.d.containsKey((Object)"native_video_width") && this.d.get((Object)"native_video_width") instanceof Integer) {
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append(((Integer)this.d.get((Object)"native_video_width")).intValue());
                stringBuilder7.append("");
                d2.a("video_width", stringBuilder7.toString());
            }
            if (this.d.containsKey((Object)"native_video_height") && this.d.get((Object)"native_video_height") instanceof Integer) {
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append(((Integer)this.d.get((Object)"native_video_height")).intValue());
                stringBuilder8.append("");
                d2.a("video_height", stringBuilder8.toString());
            }
            if (this.d.containsKey((Object)"videoSupport") && this.d.get((Object)"videoSupport") instanceof Boolean) {
                ((Boolean)this.d.get((Object)"videoSupport")).booleanValue();
            }
            d2.a("video_version", "2.0");
        }
        if (com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h()) == null) {
            com.mbridge.msdk.c.d.a().b();
        }
        if (!NativeController.a(this.d) && (jSONArray = af.a(this.i, this.j)).length() > 0) {
            d2.a(com.mbridge.msdk.foundation.same.net.g.d.c, af.a(jSONArray));
        }
        if (com.mbridge.msdk.mbnative.controller.b.b().containsKey((Object)this.j) && ((Boolean)com.mbridge.msdk.mbnative.controller.b.b().get((Object)this.j)).booleanValue() && com.mbridge.msdk.mbnative.controller.b.c().get((Object)this.j) != null && (k2 = (com.mbridge.msdk.foundation.entity.k)com.mbridge.msdk.mbnative.controller.b.c().get((Object)this.j)) != null) {
            if (n2 == 1) {
                this.v = k2.b();
            } else if (n2 == 2) {
                this.v = k2.a();
            }
        }
        StringBuilder stringBuilder9 = new StringBuilder();
        stringBuilder9.append(this.v);
        stringBuilder9.append("");
        d2.a("offset", stringBuilder9.toString());
        d2.a("ad_type", "42");
        StringBuilder stringBuilder10 = new StringBuilder();
        stringBuilder10.append(n2);
        stringBuilder10.append("");
        d2.a("ad_source_id", stringBuilder10.toString());
        if (!TextUtils.isEmpty((CharSequence)this.q)) {
            d2.a(com.mbridge.msdk.foundation.same.net.g.d.a, this.q);
        }
        a a4 = new a();
        a4.a(NativeController.b(this.d));
        a4.setUnitId(this.j);
        a4.setPlacementId(this.k);
        a4.setAdType(42);
        a4.b(true);
        c c2 = new c(1, a4, n3, string);
        a4.a(c2);
        a4.e(n3);
        a4.a(string);
        if (n3 == 0) {
            if (!TextUtils.isEmpty((CharSequence)string)) {
                d2.a("token", string);
            }
            a3.choiceV3OrV5BySetting(1, d2, (com.mbridge.msdk.foundation.same.net.e)a4, string);
        }
        if (n3 == 1) {
            a3.getLoadOrSetting(1, com.mbridge.msdk.foundation.same.net.f.d.a().u, d2, (com.mbridge.msdk.foundation.same.net.e)a4);
        }
        this.o.postDelayed((Runnable)c2, l2);
        return;
        catch (Exception exception) {
            String string7 = e;
            aa.d((String)string7, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)exception));
            aa.d((String)string7, (String)exception.getMessage());
        }
        // MONITOREXIT : nativeController
    }

    private void b(int n2, String string) {
        com.mbridge.msdk.mbnative.c.a a2;
        Queue<Integer> queue = this.l;
        if (queue != null && queue.size() > 0) {
            int n3 = (Integer)this.l.poll();
            this.U = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.m;
            if (queue2 != null && queue2.size() > 0) {
                this.U = (Long)this.m.poll();
            }
            this.a(n3, this.U, n2, string);
            return;
        }
        if (!this.x && (a2 = this.g) != null) {
            this.x = true;
            a2.onAdLoadError("no ad source");
        }
    }

    /*
     * Exception decompiling
     */
    static /* synthetic */ void b(NativeController var0, List var1) {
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
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:885)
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

    static /* synthetic */ List c(NativeController nativeController, List list) {
        return nativeController.d((List<Campaign>)list);
    }

    private List<Campaign> c(List<Campaign> list) {
        ArrayList arrayList = null;
        if (list != null) {
            for (Campaign campaign : list) {
                CampaignEx campaignEx;
                if (!(campaign instanceof CampaignEx) || !TextUtils.isEmpty((CharSequence)(campaignEx = (CampaignEx)campaign).getImageUrl()) || TextUtils.isEmpty((CharSequence)campaignEx.getVideoUrlEncode())) continue;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((Object)campaign);
            }
        }
        return arrayList;
    }

    private List<Campaign> d(List<Campaign> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        for (Campaign campaign : list) {
            if (campaign instanceof CampaignEx) {
                CampaignEx campaignEx = (CampaignEx)campaign;
                if (TextUtils.isEmpty((CharSequence)this.Q) && TextUtils.isEmpty((CharSequence)campaignEx.getBidToken()) && !campaignEx.isBidCampaign()) {
                    arrayList2.add((Object)campaignEx);
                    continue;
                }
                if (TextUtils.isEmpty((CharSequence)this.Q) || !TextUtils.equals((CharSequence)campaignEx.getBidToken(), (CharSequence)this.Q)) continue;
                arrayList.add((Object)campaign);
                continue;
            }
            arrayList2.add((Object)campaign);
        }
        if (TextUtils.isEmpty((CharSequence)this.Q)) {
            return arrayList2;
        }
        return arrayList;
    }

    private com.mbridge.msdk.c.f e() {
        com.mbridge.msdk.c.f f2;
        this.T = f2 = com.mbridge.msdk.c.d.a().e("", this.j);
        if (f2 == null) {
            this.T = com.mbridge.msdk.c.f.d((String)this.j);
        }
        return this.T;
    }

    private void f() {
        Timer timer = this.P;
        if (timer != null) {
            timer.cancel();
            this.P = null;
        }
    }

    public static void insertExcludeId(String string, CampaignEx campaignEx) {
        if (!TextUtils.isEmpty((CharSequence)string) && campaignEx != null && com.mbridge.msdk.foundation.controller.b.d().g() != null) {
            j j2 = j.a((com.mbridge.msdk.foundation.db.g)h.a((Context)com.mbridge.msdk.foundation.controller.b.d().g()));
            com.mbridge.msdk.foundation.entity.f f2 = new com.mbridge.msdk.foundation.entity.f();
            f2.a(System.currentTimeMillis());
            f2.b(string);
            f2.a(campaignEx.getId());
            j2.a(f2);
        }
    }

    static /* synthetic */ int o(NativeController nativeController) {
        return nativeController.v;
    }

    public final List<Campaign> a(String string, int n2, String string2) {
        List<Integer> list = this.a;
        List<Campaign> list2 = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList(this.a);
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                com.mbridge.msdk.mbnative.a.b b2 = com.mbridge.msdk.mbnative.a.c.a((int)((Integer)arrayList.get(i2)));
                if (b2 == null) continue;
                int n3 = ((Integer)arrayList.get(i2) == 1 || (Integer)arrayList.get(i2) == 2) && this.d.containsKey((Object)"native_info") ? this.K : this.s;
                List list3 = (List)b2.b((Object)string, n3);
                list2 = this.a((int)((Integer)arrayList.get(i2)), (List<Campaign>)list3);
                if (list2 != null) break;
            }
            if (list2 == null) {
                for (int i3 = 0; i3 < arrayList.size(); ++i3) {
                    com.mbridge.msdk.mbnative.a.b b3 = com.mbridge.msdk.mbnative.a.c.a((int)((Integer)arrayList.get(i3)));
                    int n4 = ((Integer)arrayList.get(i3) == 1 || (Integer)arrayList.get(i3) == 2) && this.d.containsKey((Object)"native_info") ? this.K : this.s;
                    List list4 = (List)b3.a((Object)string, n4);
                    list2 = this.a((int)((Integer)arrayList.get(i3)), (List<Campaign>)list4);
                    if (list2 != null) break;
                }
            }
        }
        return this.d(list2);
    }

    /*
     * Exception decompiling
     */
    public final void a() {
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

    /*
     * Exception decompiling
     */
    public final void a(int var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl405.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    /*
     * Exception decompiling
     */
    public final void a(Campaign var1, View var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl47 : ALOAD_0 : trying to set 1 previously set to 0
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

    /*
     * Exception decompiling
     */
    public final void a(Campaign var1, View var2, List<View> var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl118 : RETURN : trying to set 1 previously set to 0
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

    public final void a(String string, int n2, String string2, CampaignEx campaignEx) {
        Queue<Integer> queue = this.l;
        if (queue != null && queue.size() <= 0 || this.l == null) {
            com.mbridge.msdk.mbnative.c.a a2 = this.g;
            if (a2 != null && !this.x) {
                this.x = true;
                a2.a(campaignEx, string);
                return;
            }
        } else {
            this.b(n2, string2);
        }
    }

    public final String b() {
        return this.R;
    }

    public final void b(Campaign campaign, View view) {
        this.b(campaign, view, null);
    }

    /*
     * Exception decompiling
     */
    public final void b(Campaign var1, View var2, List<View> var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33.1 : ALOAD_3 : trying to set 1 previously set to 0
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

    /*
     * Exception performing whole class analysis ignored.
     */
    public final class a
    extends com.mbridge.msdk.mbnative.e.a.b
    implements com.mbridge.msdk.foundation.same.e.d {
        private boolean b = false;
        private Runnable c;
        private boolean d = true;
        private List<String> e = null;

        public a() {
        }

        public final void a(int n2, String string) {
            NativeController.this.X = true;
            if (!this.b) {
                if (n2 == -1) {
                    com.mbridge.msdk.mbnative.controller.b.b((int)NativeController.this.u, (String)this.unitId);
                    NativeController.this.v = 0;
                }
                if (this.c != null) {
                    NativeController.this.o.removeCallbacks(this.c);
                }
                if (!NativeController.this.x && (this.b() == 1 || this.d)) {
                    NativeController.this.a(string, this.b(), this.a(), null);
                    return;
                }
            } else if (!NativeController.this.x && this.d) {
                NativeController.this.a(string, this.b(), this.a(), null);
            }
        }

        public final void a(Runnable runnable) {
            this.c = runnable;
        }

        public final void a(List<String> list) {
            this.e = list;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void a(List<com.mbridge.msdk.foundation.same.net.c.b> list, CampaignUnit campaignUnit) {
            int n2;
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            NativeController nativeController = NativeController.this;
            int n3 = 1;
            nativeController.X = (boolean)n3;
            k k2 = k.a((com.mbridge.msdk.foundation.db.g)h.a((Context)NativeController.this.i));
            k2.b();
            if (this.c != null) {
                NativeController.this.o.removeCallbacks(this.c);
            }
            if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                NativeController.this.q = campaignUnit.getSessionId();
                arrayList = new ArrayList();
                arrayList3 = new ArrayList();
                arrayList2 = new ArrayList();
                if (NativeController.this.V <= 0) {
                    if (NativeController.this.V == -3) {
                        NativeController.this.V = campaignUnit.getAds().size();
                    } else {
                        NativeController nativeController2 = NativeController.this;
                        nativeController2.V = nativeController2.t;
                    }
                    if (NativeController.this.Y != 0 && campaignUnit.getTemplate() == 2) {
                        NativeController nativeController3 = NativeController.this;
                        nativeController3.V = nativeController3.Y;
                    }
                    if (NativeController.this.Z != 0 && campaignUnit.getTemplate() == 3) {
                        NativeController nativeController4 = NativeController.this;
                        nativeController4.V = nativeController4.Z;
                    }
                }
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("0_");
                stringBuilder.append(this.unitId);
                this.unitId = stringBuilder.toString();
                com.mbridge.msdk.mbnative.controller.b.b((int)NativeController.this.u, (String)this.unitId);
                NativeController.this.v = 0;
                return;
            }
            for (int i2 = 0; i2 < campaignUnit.getAds().size(); ++i2) {
                CampaignEx campaignEx = (CampaignEx)campaignUnit.getAds().get(i2);
                campaignEx.setCampaignUnitId(this.unitId);
                if (!TextUtils.isEmpty((CharSequence)NativeController.this.Q)) {
                    campaignEx.setBidToken(NativeController.this.Q);
                    campaignEx.setIsBidCampaign((boolean)n3);
                }
                if (A) {
                    campaignEx.loadIconUrlAsyncWithBlock(null);
                    campaignEx.loadImageUrlAsyncWithBlock(null);
                }
                if (campaignEx == null) continue;
                boolean bl = af.c(NativeController.this.i, campaignEx.getPackageName());
                if (i2 < NativeController.this.t && campaignEx.getOfferType() != 99) {
                    if (af.b(campaignEx)) {
                        int n4 = bl ? 1 : 2;
                        campaignEx.setRtinsType(n4);
                    }
                    if (campaignEx.getWtick() != n3 && bl) {
                        if (af.b(campaignEx)) {
                            arrayList.add((Object)campaignEx);
                            if (!TextUtils.isEmpty((CharSequence)campaignEx.getVideoUrlEncode())) {
                                arrayList2.add((Object)campaignEx);
                            }
                        } else {
                            af.a(this.unitId, campaignEx, com.mbridge.msdk.foundation.same.a.w);
                        }
                    } else {
                        arrayList.add((Object)campaignEx);
                        if (!TextUtils.isEmpty((CharSequence)campaignEx.getVideoUrlEncode())) {
                            arrayList2.add((Object)campaignEx);
                        }
                    }
                }
                if (i2 < NativeController.this.V && campaignEx.getOfferType() != 99) {
                    if (af.b(campaignEx)) {
                        int n5 = bl ? 1 : 2;
                        campaignEx.setRtinsType(n5);
                    }
                    if (!bl) {
                        arrayList3.add((Object)campaignEx);
                    } else if (af.b(campaignEx)) {
                        arrayList3.add((Object)campaignEx);
                    }
                }
                if (!k2.a(campaignEx.getId())) {
                    com.mbridge.msdk.foundation.entity.g g2 = new com.mbridge.msdk.foundation.entity.g();
                    g2.a(campaignEx.getId());
                    g2.a(campaignEx.getFca());
                    g2.b(campaignEx.getFcb());
                    g2.d(0);
                    g2.c(0);
                    g2.a(System.currentTimeMillis());
                    k2.a(g2);
                }
                com.mbridge.msdk.click.b.a((Context)NativeController.this.i, (int)campaignEx.getMaitve(), (String)campaignEx.getMaitve_src());
            }
            NativeController.b(NativeController.this, (List)arrayList2);
            int n6 = campaignUnit.getAds().get(0) != null ? ((CampaignEx)campaignUnit.getAds().get(0)).getType() : 1;
            com.mbridge.msdk.mbnative.a.b b2 = com.mbridge.msdk.mbnative.a.c.a((int)n6);
            if (b2 != null) {
                b2.a((Object)this.unitId, (Object)arrayList3, NativeController.d(NativeController.this));
            }
            if (arrayList.size() == 0) {
                NativeController.this.a("APP ALREADY INSTALLED", this.b(), this.a(), (CampaignEx)campaignUnit.getAds().get(0));
                try {
                    com.mbridge.msdk.foundation.entity.e e2 = new com.mbridge.msdk.foundation.entity.e(11, "APP ALREADY INSTALLED");
                    com.mbridge.msdk.mbnative.c.a a2 = NativeController.g(NativeController.this);
                    boolean bl = false;
                    if (a2 != null) {
                        bl = NativeController.g(NativeController.this).a();
                    }
                    com.mbridge.msdk.foundation.same.report.q.a((Context)com.mbridge.msdk.foundation.controller.b.d().g(), (com.mbridge.msdk.foundation.entity.e)e2, (String)this.unitId, (boolean)bl, (CampaignUnit)campaignUnit);
                    return;
                }
                catch (Exception exception) {
                    if (MBridgeConstans.DEBUG) {
                        exception.printStackTrace();
                    }
                    return;
                }
            }
            NativeController nativeController5 = NativeController.this;
            NativeController.a(nativeController5, NativeController.a(nativeController5, n6, NativeController.c(nativeController5, (List)arrayList)));
            if (com.mbridge.msdk.mbnative.controller.b.b().containsKey((Object)this.unitId) && ((Boolean)com.mbridge.msdk.mbnative.controller.b.b().get((Object)this.unitId)).booleanValue()) {
                com.mbridge.msdk.mbnative.controller.b.a((int)NativeController.n(NativeController.this), (String)this.unitId);
                return;
            }
            if (com.mbridge.msdk.mbnative.controller.b.e().containsKey((Object)this.unitId)) {
                n3 = (Integer)com.mbridge.msdk.mbnative.controller.b.e().get((Object)this.unitId);
            }
            int n7 = (n2 = NativeController.c(NativeController.this) + NativeController.o(NativeController.this)) > n3 ? 0 : n2;
            NativeController.b(NativeController.this, n7);
        }

        @Override
        public final void a(boolean bl) {
            this.b = bl;
        }

        public final void b(List<Frame> list) {
            if (!this.b) {
                if (this.c != null) {
                    NativeController.j(NativeController.this).removeCallbacks(this.c);
                }
                if (list != null && list.size() != 0) {
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext()) {
                        List list2 = ((Frame)iterator.next()).getCampaigns();
                        if (list2 != null && list2.size() != 0) {
                            for (Campaign campaign : list2) {
                                if (!NativeController.d()) continue;
                                campaign.loadImageUrlAsyncWithBlock(null);
                                campaign.loadIconUrlAsyncWithBlock(null);
                            }
                            continue;
                        }
                        if (NativeController.g(NativeController.this) != null) {
                            NativeController.c(NativeController.this, true);
                            NativeController.g(NativeController.this).onAdLoadError("ads in frame is empty");
                        }
                        return;
                    }
                    if (NativeController.g(NativeController.this) != null) {
                        NativeController.g(NativeController.this).onAdFramesLoaded(list);
                        return;
                    }
                } else if (NativeController.g(NativeController.this) != null) {
                    NativeController.c(NativeController.this, true);
                    NativeController.g(NativeController.this).onAdLoadError("frame is empty");
                }
            }
        }

        public final void b(boolean bl) {
            this.d = bl;
        }
    }

    public static interface b {
        public void a();
    }

    public final class c
    implements Runnable {
        private int b;
        private com.mbridge.msdk.foundation.same.e.d c;
        private int d;
        private String e;

        public c(int n2, com.mbridge.msdk.foundation.same.e.d d2, int n3, String string) {
            this.b = n2;
            this.c = d2;
            this.d = n3;
            this.e = string;
        }

        public final void run() {
            this.c.a(true);
            int n2 = this.b;
            if (n2 != 1) {
                if (n2 != 2) {
                    return;
                }
                if (!NativeController.this.x || this.d == 1) {
                    NativeController.this.a("REQUEST_TIMEOUT", this.d, this.e, null);
                    return;
                }
            } else {
                NativeController.this.X = true;
                NativeController.this.a("REQUEST_TIMEOUT", this.d, this.e, null);
            }
        }
    }

    private static final class d
    implements g.b {
        private String a;
        private CampaignEx b;
        private long c = System.currentTimeMillis();
        private boolean d = true;

        public d(String string, CampaignEx campaignEx, boolean bl) {
            this.a = string;
            this.b = campaignEx;
            this.d = bl;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void a(String string, String string2) {
            try {
                CampaignEx campaignEx;
                if (!this.d) return;
                long l2 = System.currentTimeMillis() - this.c;
                q.a((com.mbridge.msdk.foundation.db.g)h.a((Context)com.mbridge.msdk.foundation.controller.b.d().g()));
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(l2);
                stringBuilder.append("");
                com.mbridge.msdk.foundation.entity.n n2 = new com.mbridge.msdk.foundation.entity.n("2000043", 21, stringBuilder.toString(), string, this.b.getId(), this.a, string2, "2");
                n2.m(this.b.getRequestId());
                n2.n(this.b.getCurrentLRid());
                n2.o(this.b.getRequestIdNotice());
                CampaignEx campaignEx2 = this.b;
                if (campaignEx2 != null && !TextUtils.isEmpty((CharSequence)campaignEx2.getId())) {
                    n2.q(this.b.getId());
                }
                if ((campaignEx = this.b) != null) {
                    n2.c(campaignEx.getAdSpaceT());
                }
                n2.h("1");
                com.mbridge.msdk.foundation.same.report.n.a((com.mbridge.msdk.foundation.entity.n)n2, (String)this.a, (CampaignEx)this.b);
                return;
            }
            catch (Exception exception) {
                aa.d((String)e, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)exception));
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void a(String string, boolean bl) {
            try {
                CampaignEx campaignEx;
                if (!this.d) return;
                long l2 = System.currentTimeMillis() - this.c;
                q.a((com.mbridge.msdk.foundation.db.g)h.a((Context)com.mbridge.msdk.foundation.controller.b.d().g()));
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(l2);
                stringBuilder.append("");
                com.mbridge.msdk.foundation.entity.n n2 = new com.mbridge.msdk.foundation.entity.n("2000043", 20, stringBuilder.toString(), string, this.b.getId(), this.a, "", "2");
                CampaignEx campaignEx2 = this.b;
                if (campaignEx2 != null && !TextUtils.isEmpty((CharSequence)campaignEx2.getId())) {
                    n2.q(this.b.getId());
                }
                if ((campaignEx = this.b) != null) {
                    n2.m(campaignEx.getRequestId());
                    n2.o(this.b.getRequestIdNotice());
                    n2.n(this.b.getCurrentLRid());
                    n2.c(this.b.getAdSpaceT());
                }
                n2.h("1");
                com.mbridge.msdk.foundation.same.report.n.a((com.mbridge.msdk.foundation.entity.n)n2, (String)this.a, (CampaignEx)this.b);
                return;
            }
            catch (Exception exception) {
                aa.d((String)e, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)exception));
            }
        }
    }

    private static final class e
    extends Handler {
        private WeakReference<NativeController> a;

        public e(NativeController nativeController) {
            this.a = new WeakReference((Object)nativeController);
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                WeakReference<NativeController> weakReference;
                NativeController nativeController;
                if (message.what == 0 && (weakReference = this.a) != null && (nativeController = (NativeController)weakReference.get()) != null) {
                    nativeController.p.a(message.arg1, (String)message.obj);
                }
                if (message.what != 1) return;
                WeakReference<NativeController> weakReference2 = this.a;
                NativeController nativeController2 = null;
                if (weakReference2 != null) {
                    Object object = weakReference2.get();
                    nativeController2 = null;
                    if (object != null) {
                        nativeController2 = (NativeController)this.a.get();
                    }
                }
                if (nativeController2 == null) return;
                nativeController2.y = true;
                List<Campaign> list = nativeController2.a(nativeController2.j, nativeController2.t, nativeController2.Q);
                if (nativeController2.x) {
                    return;
                }
                nativeController2.a((List<Campaign>)list);
                return;
            }
            catch (Exception exception) {
                aa.d((String)e, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)exception));
            }
        }
    }

    /*
     * Exception performing whole class analysis ignored.
     */
    private static final class f
    extends com.mbridge.msdk.foundation.same.e.a {
        private CampaignEx a;
        private WeakReference<View> e;
        private WeakReference<List<View>> f;
        private WeakReference<NativeController> g;
        private WeakReference<AdSession> h;

        public f(CampaignEx campaignEx, View view, List<View> list, NativeController nativeController, AdSession adSession) {
            this.a = campaignEx;
            this.e = new WeakReference((Object)view);
            this.f = new WeakReference(list);
            this.g = new WeakReference((Object)nativeController);
            this.h = new WeakReference((Object)adSession);
        }

        @Override
        public final void a() {
            block6 : {
                AdSession adSession;
                NativeController nativeController;
                List list;
                View view;
                block7 : {
                    WeakReference<View> weakReference;
                    if (this.g == null || (weakReference = this.e) == null) break block6;
                    if (this.f == null) break block6;
                    view = (View)weakReference.get();
                    list = (List)this.f.get();
                    nativeController = (NativeController)this.g.get();
                    WeakReference<AdSession> weakReference2 = this.h;
                    adSession = null;
                    if (weakReference2 == null) break block7;
                    try {
                        adSession = (AdSession)weakReference2.get();
                    }
                    catch (Exception exception) {
                        aa.d((String)e, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)exception));
                    }
                }
                if (view != null && nativeController != null) {
                    NativeController.a(nativeController, this.a, view, list, adSession);
                    return;
                }
            }
        }

        @Override
        public final void b() {
        }
    }

    private static final class g
    implements g.d {
        String a;
        CampaignEx b;
        private long c = System.currentTimeMillis();
        private boolean d = true;

        public g(String string, CampaignEx campaignEx, boolean bl) {
            this.a = string;
            this.b = campaignEx;
            this.d = bl;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void a(String string, String string2) {
            try {
                CampaignEx campaignEx;
                if (!this.d) return;
                long l2 = System.currentTimeMillis() - this.c;
                q.a((com.mbridge.msdk.foundation.db.g)h.a((Context)com.mbridge.msdk.foundation.controller.b.d().g()));
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(l2);
                stringBuilder.append("");
                com.mbridge.msdk.foundation.entity.n n2 = new com.mbridge.msdk.foundation.entity.n("2000043", 3, stringBuilder.toString(), string2, this.b.getId(), this.a, string, "1");
                CampaignEx campaignEx2 = this.b;
                if (campaignEx2 != null && !TextUtils.isEmpty((CharSequence)campaignEx2.getId())) {
                    n2.q(this.b.getId());
                }
                if ((campaignEx = this.b) != null) {
                    n2.m(campaignEx.getRequestId());
                    n2.n(this.b.getCurrentLRid());
                    n2.o(this.b.getRequestIdNotice());
                    n2.c(this.b.getAdSpaceT());
                }
                n2.h("2");
                com.mbridge.msdk.foundation.same.report.n.a((com.mbridge.msdk.foundation.entity.n)n2, (String)this.a, (CampaignEx)this.b);
                return;
            }
            catch (Exception exception) {
                aa.d((String)e, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)exception));
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void a(String string, boolean bl) {
            try {
                CampaignEx campaignEx;
                if (!this.d) return;
                long l2 = System.currentTimeMillis() - this.c;
                q.a((com.mbridge.msdk.foundation.db.g)h.a((Context)com.mbridge.msdk.foundation.controller.b.d().g()));
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(l2);
                stringBuilder.append("");
                com.mbridge.msdk.foundation.entity.n n2 = new com.mbridge.msdk.foundation.entity.n("2000043", 14, stringBuilder.toString(), string, this.b.getId(), this.a, "", "1");
                CampaignEx campaignEx2 = this.b;
                if (campaignEx2 != null && !TextUtils.isEmpty((CharSequence)campaignEx2.getId())) {
                    n2.q(this.b.getId());
                }
                if ((campaignEx = this.b) != null) {
                    n2.m(campaignEx.getRequestId());
                    n2.n(this.b.getCurrentLRid());
                    n2.o(this.b.getRequestIdNotice());
                    n2.c(this.b.getAdSpaceT());
                }
                n2.h("2");
                com.mbridge.msdk.foundation.same.report.n.a((com.mbridge.msdk.foundation.entity.n)n2, (String)this.a, (CampaignEx)this.b);
                return;
            }
            catch (Exception exception) {
                aa.d((String)e, (String)com.mbridge.msdk.mbnative.b.a.a((Exception)exception));
            }
        }
    }

}

