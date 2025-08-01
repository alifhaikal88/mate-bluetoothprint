/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.SystemClock
 *  android.util.SparseArray
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.Window
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.e
 *  com.bytedance.sdk.openadsdk.component.reward.a.g
 *  com.bytedance.sdk.openadsdk.component.reward.a.l
 *  com.bytedance.sdk.openadsdk.component.reward.view.c
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.a$a
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  com.bytedance.sdk.openadsdk.core.b.e
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.n.a.e
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  com.bytedance.sdk.openadsdk.utils.i
 *  com.com.bytedance.overseas.sdk.a.c
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.d;
import com.bytedance.sdk.openadsdk.component.reward.a.e;
import com.bytedance.sdk.openadsdk.component.reward.a.g;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.m;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.r;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.j.b;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class h {
    private final a a;
    private final View.OnClickListener b;
    private final com.bytedance.sdk.openadsdk.core.b.e c;

    public h(a a2) {
        com.bytedance.sdk.openadsdk.core.b.e e2;
        this.a = a2;
        TTBaseVideoActivity tTBaseVideoActivity = a2.V;
        q q2 = a2.a;
        String string = a2.g;
        int n2 = a2.f ? 7 : 5;
        this.c = e2 = new com.bytedance.sdk.openadsdk.core.b.e((Context)tTBaseVideoActivity, q2, string, n2){

            public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int n2, int n3, int n4, boolean bl) {
                Object object;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onRewardBarClick , x = ");
                stringBuilder.append(f2);
                com.bytedance.sdk.component.utils.l.b("TTAD.RFReportManager", stringBuilder.toString());
                if (h.a((h)h.this).a.at() && view != null && (object = view.getTag(570425345)) instanceof String) {
                    this.a((String)object);
                }
                HashMap hashMap = new HashMap();
                hashMap.put((Object)"duration", (Object)h.a((h)h.this).G.g());
                if (h.a((h)h.this).u.get()) {
                    hashMap.put((Object)"click_scence", (Object)2);
                } else if (t.k(h.a((h)h.this).a)) {
                    hashMap.put((Object)"click_scence", (Object)3);
                } else {
                    hashMap.put((Object)"click_scence", (Object)1);
                }
                this.a((Map)hashMap);
                h.a((h)h.this).V.onRewardBarClick(view);
                if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.bf && t.k(h.a((h)h.this).a)) {
                    JSONObject jSONObject = new JSONObject();
                    if (h.a((h)h.this).a.K() != null) {
                        try {
                            jSONObject.put("playable_url", (Object)h.a((h)h.this).a.K().l());
                        }
                        catch (JSONException jSONException) {
                            com.bytedance.sdk.component.utils.l.c("TTAD.RFReportManager", "onRewardBarClick json error", jSONException);
                        }
                    }
                    c.b(h.a((h)h.this).a, h.a((h)h.this).g, "click_playable_download_button_loading", jSONObject);
                }
                h.a((h)h.this).H.a(view, f2, f3, f4, f5, sparseArray, n2, n3, n4, new d.a(){

                    @Override
                    public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int n2, int n3, int n4) {
                        h.this.a(view, f2, f3, f4, f5, (SparseArray<c.a>)sparseArray, n2, n3, n4);
                    }

                    @Override
                    public void a(String string, JSONObject jSONObject) {
                        h.this.a(string, jSONObject);
                    }
                });
                com.bytedance.sdk.openadsdk.n.a.e.a((q)h.a((h)h.this).a, (int)9);
            }

        };
        TTBaseVideoActivity tTBaseVideoActivity2 = a2.V;
        q q3 = a2.a;
        String string2 = a2.g;
        int n3 = a2.f ? 7 : 5;
        com.bytedance.sdk.openadsdk.core.b.b b2 = new com.bytedance.sdk.openadsdk.core.b.b((Context)tTBaseVideoActivity2, q3, string2, n3){

            @Override
            public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
                try {
                    h.this.a(view, f2, f3, f4, f5, (SparseArray<c.a>)sparseArray, this.B, this.z, this.A);
                }
                catch (Exception exception) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onClickReport error :");
                    stringBuilder.append(exception.getMessage());
                    com.bytedance.sdk.component.utils.l.e("TTAD.RFReportManager", stringBuilder.toString());
                }
                com.bytedance.sdk.openadsdk.n.a.e.a((q)h.a((h)h.this).a, (int)9);
            }
        };
        this.b = b2;
    }

    static /* synthetic */ a a(h h2) {
        return h2.a;
    }

    private void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int n2, int n3, int n4) {
        if (view == null) {
            return;
        }
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.e) {
            this.a("click_play_star_level", null);
        } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.i.d && view.getId() != com.bytedance.sdk.openadsdk.utils.i.g) {
            if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.c) {
                this.a("click_play_source", null);
            } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.b) {
                this.a("click_play_logo", null);
            } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.i.l && view.getId() != com.bytedance.sdk.openadsdk.utils.i.aq && view.getId() != com.bytedance.sdk.openadsdk.utils.i.p) {
                if (view.getId() == 520093705) {
                    this.a("click_start_play", this.h());
                } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.k) {
                    this.a("click_video", this.h());
                } else if (view.getId() == 520093707 || view.getId() == com.bytedance.sdk.openadsdk.utils.i.h) {
                    this.a("fallback_endcard_click", this.h());
                }
            } else {
                this.a("click_start_play_bar", this.h());
            }
        } else {
            this.a("click_play_star_nums", null);
        }
        this.b(view, f2, f3, f4, f5, sparseArray, n2, n3, n4);
    }

    private void a(String string, JSONObject jSONObject) {
        q q2 = this.a.a;
        String string2 = this.a.g;
        if (!this.a.f) {
            jSONObject = null;
        }
        c.a(q2, string2, string, jSONObject);
    }

    private void b(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int n2, int n3, int n4) {
        if (this.g() && this.a.a != null) {
            if (view == null) {
                return;
            }
            int n5 = view.getId();
            if (n5 == com.bytedance.sdk.openadsdk.utils.i.e || n5 == com.bytedance.sdk.openadsdk.utils.i.d || n5 == com.bytedance.sdk.openadsdk.utils.i.c || n5 == com.bytedance.sdk.openadsdk.utils.i.b || n5 == com.bytedance.sdk.openadsdk.utils.i.l || n5 == com.bytedance.sdk.openadsdk.utils.i.aq || n5 == com.bytedance.sdk.openadsdk.utils.i.p || n5 == 520093705 || n5 == com.bytedance.sdk.openadsdk.utils.i.k || n5 == 520093707 || n5 == com.bytedance.sdk.openadsdk.utils.i.g) {
                int n6 = ad.g(com.bytedance.sdk.openadsdk.core.o.a());
                float f6 = ad.e(com.bytedance.sdk.openadsdk.core.o.a());
                float f7 = ad.f(com.bytedance.sdk.openadsdk.core.o.a());
                i.a a2 = new i.a().f(f2).e(f3).d(f4).c(f5).b(System.currentTimeMillis()).a(0L).b(ad.a(this.a.T.k())).a(ad.a(null)).c(ad.c(this.a.T.k())).d(ad.c(null)).d(n3).e(n4).f(n2).a(sparseArray);
                int n7 = com.bytedance.sdk.openadsdk.core.h.b().a() ? 1 : 2;
                i i2 = a2.b(n7).c(n6).a(f6).b(f7).a();
                HashMap hashMap = new HashMap();
                hashMap.put((Object)"duration", (Object)this.a.G.g());
                c.a("click_other", this.a.a, i2, this.a.g, true, (Map<String, Object>)hashMap, -1);
            }
        }
    }

    private boolean g() {
        if (this.a.a == null) {
            return false;
        }
        int n2 = this.a.a.J();
        boolean bl = false;
        if (n2 == 1) {
            bl = true;
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    private JSONObject h() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33 : ALOAD_1 : trying to set 0 previously set to 1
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

    public void a() {
        JSONObject jSONObject = new JSONObject();
        q q2 = this.a.a;
        if (q2 instanceof r && ((r)q2).bz()) {
            try {
                jSONObject.put("choose_one_ad_real_show", true);
            }
            catch (JSONException jSONException) {
                com.bytedance.sdk.component.utils.l.c("TTAD.RFReportManager", "reportShow json error", jSONException);
            }
        }
        if (this.a.x.get() && o.c(q2)) {
            return;
        }
        this.a.x.set(true);
        c.a(q2, this.a.g, jSONObject);
        if (this.a.V instanceof com.bytedance.sdk.openadsdk.core.video.c.b) {
            this.a.V.g();
        }
        com.bytedance.sdk.openadsdk.n.a.e.a((View)this.a.V.findViewById(16908290), (q)q2, (int)-1);
    }

    public void a(final Map<String, Object> map) {
        this.a.x.set(true);
        final View view = this.a.V.findViewById(16908290);
        if (view == null) {
            view = this.a.V.getWindow().getDecorView();
        }
        view.post(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                Map map3;
                AtomicBoolean atomicBoolean = h.a((h)h.this).y;
                boolean bl = true;
                if (atomicBoolean.getAndSet(bl)) {
                    return;
                }
                q q2 = h.a((h)h.this).a;
                JSONObject jSONObject = null;
                try {
                    Map map2 = map;
                    jSONObject = null;
                    JSONObject jSONObject2 = map2 != null ? new JSONObject(map) : new JSONObject();
                    jSONObject = jSONObject2;
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("width", view.getWidth());
                    jSONObject3.put("height", view.getHeight());
                    jSONObject3.put("alpha", (double)view.getAlpha());
                    jSONObject.put("root_view", (Object)jSONObject3.toString());
                    if (q2 instanceof r && ((r)q2).bz()) {
                        jSONObject.put("choose_one_ad_real_show", bl);
                    }
                }
                catch (Throwable throwable) {
                    com.bytedance.sdk.component.utils.l.c("TTAD.RFReportManager", "run: ", throwable);
                }
                c.a(q2, h.a((h)h.this).g, jSONObject);
                if (h.a((h)h.this).V instanceof com.bytedance.sdk.openadsdk.core.video.c.b) {
                    h.a((h)h.this).V.g();
                }
                if (h.a((h)h.this).J == null || (map3 = map) == null || !map3.containsKey((Object)"dynamic_show_type")) {
                    bl = false;
                }
                View view2 = h.a((h)h.this).V.findViewById(16908290);
                int n2 = bl ? h.a((h)h.this).J.i() : -1;
                com.bytedance.sdk.openadsdk.n.a.e.a((View)view2, (q)q2, (int)n2);
            }
        });
    }

    public void a(boolean bl) {
        if (this.a.a == null) {
            return;
        }
        int n2 = this.a.a.aZ();
        String string = this.a.a.bc();
        com.bytedance.sdk.openadsdk.j.a.b<com.bytedance.sdk.openadsdk.j.a.b> b2 = com.bytedance.sdk.openadsdk.j.a.b.b();
        int n3 = bl ? 7 : 8;
        Object t2 = ((com.bytedance.sdk.openadsdk.j.a.b)b2.a(n3).c(String.valueOf((int)n2))).e(string);
        ((com.bytedance.sdk.openadsdk.j.a.b)((com.bytedance.sdk.openadsdk.j.a.b)t2).b(this.a.Q.t())).f(this.a.Q.u());
        ((com.bytedance.sdk.openadsdk.j.a.b)((com.bytedance.sdk.openadsdk.j.a.b)t2).g(this.a.a.ac())).d(this.a.a.Y());
        b.a().c(t2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void b() {
        var1_1 = new JSONObject();
        if (this.a.V.p() && this.a.J != null) {
            var1_1.put("dynamic_show_type", this.a.J.i());
            var3_2 = true;
        } else {
            var3_2 = false;
        }
        if ((var4_3 = this.a.a) instanceof r && ((r)var4_3).bz()) {
            var1_1.put("choose_one_ad_real_show", true);
        }
        var5_4 = this.a.V.findViewById(16908290);
        var6_5 = new JSONObject();
        {
            catch (JSONException var2_8) {
                com.bytedance.sdk.component.utils.l.c("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", var2_8);
                return;
            }
        }
        try {
            var6_5.put("width", var5_4.getWidth());
            var6_5.put("height", var5_4.getHeight());
            var6_5.put("alpha", (double)var5_4.getAlpha());
            ** GOTO lbl-1000
        }
        catch (Throwable v0) {
            var1_1.put("root_view", (Object)var6_5.toString());
            this.a.x.set(true);
            c.a(var4_3, this.a.g, var1_1);
            if (this.a.V instanceof com.bytedance.sdk.openadsdk.core.video.c.b) {
                this.a.V.g();
            }
            var9_6 = this.a.V.findViewById(16908290);
            var10_7 = var3_2 != false ? this.a.J.i() : -1;
            com.bytedance.sdk.openadsdk.n.a.e.a((View)var9_6, (q)var4_3, (int)var10_7);
            return;
        }
    }

    public void b(boolean bl) {
        a a2 = this.a;
        if (a2 == null) {
            return;
        }
        if (!bl && a2.x.get() && this.a.r > 0L) {
            c.a(String.valueOf((long)(SystemClock.elapsedRealtime() - this.a.r)), this.a.a, this.a.V.a, this.a.G.a());
            this.a.r = 0L;
        } else {
            this.a.r = SystemClock.elapsedRealtime();
        }
        q q2 = this.a.a;
        int n2 = bl ? 4 : 8;
        com.bytedance.sdk.openadsdk.n.a.e.a((q)q2, (int)n2);
    }

    public com.bytedance.sdk.openadsdk.core.b.e c() {
        this.c.a(this.a.V.findViewById(16908290));
        this.c.b(this.a.V.findViewById(520093713));
        if (this.a.H.c() != null) {
            this.c.a(this.a.H.c());
        }
        this.a.I.a(this.c);
        this.c.a(new a.a(){

            public long getVideoProgress() {
                return h.a((h)h.this).G.g();
            }
        });
        com.bytedance.sdk.openadsdk.component.reward.view.e e2 = this.a.T;
        com.bytedance.sdk.openadsdk.core.b.e e3 = this.c;
        e2.a((com.bytedance.sdk.openadsdk.core.b.c)e3, (View.OnTouchListener)e3, this.b);
        this.a.S.a(this.c);
        return this.c;
    }

    public void c(boolean bl) {
        a a2 = this.a;
        if (a2 == null) {
            return;
        }
        if (bl && a2.a.bj() && !this.a.a.bo()) {
            this.a.a.f(true);
            c.a(this.a.a, this.a.g, this.a.a.bk());
        }
    }

    public View.OnClickListener d() {
        return this.b;
    }

    public com.bytedance.sdk.openadsdk.core.b.e e() {
        return this.c;
    }

    /*
     * Exception decompiling
     */
    public void f() {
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

}

