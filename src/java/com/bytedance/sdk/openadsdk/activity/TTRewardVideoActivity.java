/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.FrameLayout
 *  com.bykv.vk.openvk.component.video.api.b.a
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.o
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.component.utils.x
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
 *  com.bytedance.sdk.openadsdk.apiImpl.d.a
 *  com.bytedance.sdk.openadsdk.b.d.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.c
 *  com.bytedance.sdk.openadsdk.component.reward.a.g
 *  com.bytedance.sdk.openadsdk.component.reward.a.h
 *  com.bytedance.sdk.openadsdk.component.reward.a.j
 *  com.bytedance.sdk.openadsdk.component.reward.a.l
 *  com.bytedance.sdk.openadsdk.component.reward.a.m
 *  com.bytedance.sdk.openadsdk.component.reward.b.b
 *  com.bytedance.sdk.openadsdk.component.reward.b.b$a
 *  com.bytedance.sdk.openadsdk.component.reward.top.b
 *  com.bytedance.sdk.openadsdk.component.reward.view.c
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.p
 *  com.bytedance.sdk.openadsdk.core.p$b
 *  com.bytedance.sdk.openadsdk.core.r
 *  com.bytedance.sdk.openadsdk.core.s
 *  com.bytedance.sdk.openadsdk.core.widget.a
 *  com.bytedance.sdk.openadsdk.core.widget.a$a
 *  com.bytedance.sdk.openadsdk.i.h
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.n.a.e
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.r
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.apiImpl.d.a;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.a.g;
import com.bytedance.sdk.openadsdk.component.reward.a.h;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.m;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.top.b;
import com.bytedance.sdk.openadsdk.core.g.d;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.model.w;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.q;
import com.bytedance.sdk.openadsdk.core.r;
import com.bytedance.sdk.openadsdk.core.widget.a;
import com.bytedance.sdk.openadsdk.n.a.e;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class TTRewardVideoActivity
extends TTBaseVideoActivity {
    private static String n;
    private static String o;
    private static String p;
    private static String q;
    private static String r;
    private static a u;
    protected int k;
    protected int l;
    protected a m;
    private String s;
    private String t;
    private final AtomicBoolean v = new AtomicBoolean(false);
    private int w = -1;
    private boolean x;

    static /* synthetic */ void a(TTRewardVideoActivity tTRewardVideoActivity, boolean bl, boolean bl2) {
        tTRewardVideoActivity.a(bl, bl2);
    }

    private void a(final String string, final boolean bl, final int n2, final String string2, final int n3, final String string3) {
        com.bytedance.sdk.component.g.h h2 = new com.bytedance.sdk.component.g.h("Reward_executeMultiProcessCallback"){

            public void run() {
                try {
                    TTRewardVideoActivity.this.a(0).executeRewardVideoCallback(TTRewardVideoActivity.this.b.c, string, bl, n2, string2, n3, string3);
                    return;
                }
                catch (Throwable throwable) {
                    com.bytedance.sdk.component.utils.l.a((String)"TTAD.RVA", (String)"rewarded_video", (String)"executeRewardVideoCallback execute throw Exception : ", (Throwable)throwable);
                    return;
                }
            }
        };
        aa.c((com.bytedance.sdk.component.g.h)h2, (int)5);
    }

    private void a(final boolean bl, boolean bl2) {
        String string;
        com.bytedance.sdk.openadsdk.core.widget.a a2;
        com.bytedance.sdk.openadsdk.core.widget.a a3;
        if (!bl2 && this.x && t.c(this.b.a)) {
            this.b.Q.g();
            return;
        }
        if (!com.bytedance.sdk.openadsdk.core.o.d().h(String.valueOf((int)this.b.o))) {
            if (!bl2 && this.b.u.get() && t.c(this.b.a)) {
                this.b.Q.g();
                return;
            }
            if (bl) {
                this.finish();
                return;
            }
            this.t();
            return;
        }
        if (this.v.get()) {
            if (t.c(this.b.a)) {
                this.b.Q.g();
                return;
            }
            if (bl) {
                this.finish();
                return;
            }
            this.t();
            return;
        }
        if (t.c(this.b.a) && this.b.Q.i().getVisibility() == 0) {
            this.b.Q.g();
            return;
        }
        this.b.E.set(true);
        this.b.G.o();
        if (bl) {
            this.b.I.n();
        }
        com.bytedance.sdk.openadsdk.core.widget.a a4 = this.c.m = (a3 = new com.bytedance.sdk.openadsdk.core.widget.a((Context)this));
        if (bl) {
            a2 = a4.a(o);
            string = r;
        } else {
            a2 = a4.a(n);
            string = q;
        }
        a2.b(string).c(p);
        this.c.m.a(new a.a(){

            public void a() {
                TTRewardVideoActivity.this.b.G.n();
                if (bl) {
                    TTRewardVideoActivity.this.b.I.a(1000L);
                }
                a3.dismiss();
                TTRewardVideoActivity.this.b.E.set(false);
            }

            public void b() {
                a3.dismiss();
                TTRewardVideoActivity.this.x = true;
                TTRewardVideoActivity.this.b.E.set(false);
                TTRewardVideoActivity.this.b.I.f(Integer.MAX_VALUE);
                if (bl) {
                    if (t.c(TTRewardVideoActivity.this.b.a)) {
                        TTRewardVideoActivity.this.b.Q.g();
                        return;
                    }
                    TTRewardVideoActivity.this.b.L.f();
                    TTRewardVideoActivity.this.finish();
                    return;
                }
                TTRewardVideoActivity.this.t();
            }
        }).show();
    }

    private void t() {
        com.bytedance.sdk.openadsdk.core.g.a a2;
        block5 : {
            block4 : {
                o.a a3 = new o.a();
                a3.a(this.b.G.g());
                a3.c(this.b.G.s());
                a3.b(this.b.G.k());
                a3.c(3);
                a3.d(this.b.G.r());
                com.bytedance.sdk.openadsdk.b.d.a.a.a((com.bykv.vk.openvk.component.video.api.b.a)this.b.G.c(), (o.a)a3, (com.bytedance.sdk.openadsdk.b.g)this.b.G.a());
                r.c((int)this.b.o);
                this.b.G.a("skip");
                if (!this.b.b) break block4;
                this.a(true, 4);
                if (!o.a(this.b.a) || this.b.A.get()) break block5;
            }
            this.finish();
        }
        if ((a2 = this.b.a.au()) != null) {
            d d2 = a2.a();
            long l2 = this.b.G.g();
            d2.f(l2);
            d2.e(l2);
        }
        e.a((q)this.b.a, (int)5);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private JSONObject u() {
        JSONObject jSONObject = new JSONObject();
        int n2 = (int)this.b.G.t();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("reward_name", (Object)this.b.a.s());
            jSONObject.put("reward_amount", this.b.a.t());
            jSONObject.put("network", com.bytedance.sdk.component.utils.o.c((Context)this.getApplicationContext()));
            jSONObject.put("sdk_version", (Object)"5.5.0.9");
            int n3 = this.b.a.H();
            String string = "unKnow";
            if (n3 == 2) {
                string = ac.b();
            } else if (n3 == 1) {
                string = ac.c();
            }
            jSONObject.put("user_agent", (Object)string);
            jSONObject.put("extra", (Object)this.b.a.aR());
            jSONObject.put("media_extra", (Object)this.s);
            jSONObject.put("video_duration", this.b.a.K().f());
            jSONObject.put("play_start_ts", this.k);
            jSONObject.put("play_end_ts", this.l);
            jSONObject.put("duration", n2);
            jSONObject.put("user_id", (Object)this.t);
            jSONObject.put("trans_id", (Object)com.bytedance.sdk.openadsdk.utils.r.a().replace((CharSequence)"-", (CharSequence)""));
            return jSONObject;
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.c((String)"TTAD.RVA", (String)"", (Throwable)throwable);
            return null;
        }
    }

    private void v() {
        if (!this.g) {
            this.g = true;
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                this.a("onAdClose");
                return;
            }
            a a2 = this.m;
            if (a2 != null) {
                a2.c();
            }
        }
    }

    protected void a() {
        this.b.R.a(null, (CharSequence)TTAdDislikeToast.getSkipText());
        this.b.R.e(true);
    }

    protected void a(long l2, long l3) {
        long l4 = l2 + 1000L * (long)this.b.h;
        if (this.w == -1) {
            this.w = com.bytedance.sdk.openadsdk.core.o.d().z((String)String.valueOf((int)this.b.o)).f;
        }
        if (l3 <= 0L) {
            return;
        }
        if (l3 >= 30000L && l4 >= 27000L) {
            com.bytedance.sdk.component.utils.l.b((String)"TTAD.RVA", (String)"try verify reward 1");
            this.s();
            return;
        }
        if ((float)(l4 * 100L) / (float)l3 >= (float)this.w) {
            com.bytedance.sdk.component.utils.l.b((String)"TTAD.RVA", (String)"try verify reward 2");
            this.s();
        }
    }

    protected void a(Intent intent) {
        super.a(intent);
        this.s = intent.getStringExtra("media_extra");
        this.t = intent.getStringExtra("user_id");
    }

    public void a(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.m = com.bytedance.sdk.openadsdk.core.s.a().c();
        }
        if (this.m == null && bundle != null) {
            this.m = u;
            u = null;
        }
    }

    protected void a(String string) {
        this.a(string, false, 0, "", 0, "");
    }

    public boolean a(long l2, boolean bl) {
        boolean bl2;
        com.bytedance.sdk.openadsdk.b.g g2 = new com.bytedance.sdk.openadsdk.b.g();
        g2.a(System.currentTimeMillis(), 1.0f);
        this.b.G.a(this.b.T.f(), g2);
        c.a a2 = new c.a(){
            boolean a;

            public void a() {
                TTRewardVideoActivity.this.d.removeMessages(300);
                TTRewardVideoActivity.this.m();
                TTRewardVideoActivity.this.s();
                if (TTRewardVideoActivity.this.b.b) {
                    TTRewardVideoActivity.this.a(false, true, 6);
                } else {
                    TTRewardVideoActivity.this.finish();
                }
                TTRewardVideoActivity.this.b.G.a(true ^ TTRewardVideoActivity.this.b.G.z(), true ^ TTRewardVideoActivity.this.b.G.z());
                TTRewardVideoActivity.this.b.G.m();
            }

            public void a(long l2, int n2) {
                if (this.a) {
                    return;
                }
                this.a = true;
                TTRewardVideoActivity.this.d.removeMessages(300);
                TTRewardVideoActivity.this.m();
                TTRewardVideoActivity.this.s();
                TTRewardVideoActivity.this.b.D.set(true);
                if (TTRewardVideoActivity.this.b.a.bg()) {
                    TTRewardVideoActivity.this.b.a.E(1);
                    TTRewardVideoActivity.this.b.T.r();
                }
                if (TTRewardVideoActivity.this.b.a.o() == 21 && !TTRewardVideoActivity.this.b.a.c()) {
                    TTRewardVideoActivity.this.b.a.b(true);
                    TTRewardVideoActivity.this.b.T.r();
                }
                TTRewardVideoActivity.this.l = (int)(System.currentTimeMillis() / 1000L);
                if (!o.c(TTRewardVideoActivity.this.b.a) && !o.b(TTRewardVideoActivity.this.b.a)) {
                    if (o.a(TTRewardVideoActivity.this.b.a) && !TTRewardVideoActivity.this.b.A.get()) {
                        TTRewardVideoActivity.this.b.a(true);
                        TTRewardVideoActivity.this.b.R.e(true);
                        return;
                    }
                    if (TTRewardVideoActivity.this.b.b) {
                        TTRewardVideoActivity.this.a(false, 5);
                        return;
                    }
                    TTRewardVideoActivity.this.finish();
                    return;
                }
                TTRewardVideoActivity.this.a(false, 5);
            }

            public void a(long l2, long l3) {
                if (!TTRewardVideoActivity.this.b.e && TTRewardVideoActivity.this.b.G.b()) {
                    TTRewardVideoActivity.this.b.G.o();
                }
                if (TTRewardVideoActivity.this.b.u.get()) {
                    return;
                }
                TTRewardVideoActivity.this.d.removeMessages(300);
                if (l2 != TTRewardVideoActivity.this.b.G.h()) {
                    TTRewardVideoActivity.this.m();
                }
                TTRewardVideoActivity.this.b.G.a(l2);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                double d2 = tTRewardVideoActivity.b.G.A();
                long l4 = l2 / 1000L;
                double d3 = l4;
                Double.isNaN((double)d3);
                tTRewardVideoActivity.f = (int)(d2 - d3);
                if (TTRewardVideoActivity.this.f >= 0) {
                    TTRewardVideoActivity.this.b.R.a(String.valueOf((int)TTRewardVideoActivity.this.f), null);
                }
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                double d4 = tTRewardVideoActivity2.b.G.A();
                Double.isNaN((double)d3);
                tTRewardVideoActivity2.f = (int)(d4 - d3);
                int n2 = (int)l4;
                int n3 = com.bytedance.sdk.openadsdk.core.o.d().j(String.valueOf((int)TTRewardVideoActivity.this.b.o));
                boolean bl = n3 >= 0;
                if ((TTRewardVideoActivity.this.b.E.get() || TTRewardVideoActivity.this.b.v.get()) && TTRewardVideoActivity.this.b.G.b()) {
                    TTRewardVideoActivity.this.b.G.o();
                }
                TTRewardVideoActivity.this.b.T.e(n2);
                TTRewardVideoActivity.this.a(l2, l3);
                if (TTRewardVideoActivity.this.f > 0) {
                    TTRewardVideoActivity.this.b.R.d(true);
                    if (bl && n2 >= n3) {
                        TTRewardVideoActivity.this.b.a(true);
                        TTRewardVideoActivity.this.b.R.a(String.valueOf((int)TTRewardVideoActivity.this.f), (CharSequence)TTAdDislikeToast.getSkipText());
                        TTRewardVideoActivity.this.b.R.e(true);
                        return;
                    }
                    TTRewardVideoActivity.this.b.R.a(String.valueOf((int)TTRewardVideoActivity.this.f), null);
                }
            }

            public void b(long l2, int n2) {
                TTRewardVideoActivity.this.d.removeMessages(300);
                if (TTRewardVideoActivity.this.b.G.b()) {
                    TTRewardVideoActivity.this.l();
                    return;
                }
                TTRewardVideoActivity.this.b.G.m();
                TTRewardVideoActivity.this.s();
                if (TTRewardVideoActivity.this.b.b) {
                    TTRewardVideoActivity.this.a(false, true, 3);
                } else {
                    TTRewardVideoActivity.this.finish();
                }
                TTRewardVideoActivity.this.b.G.a(true ^ TTRewardVideoActivity.this.b.G.z(), 2);
            }
        };
        this.b.G.a(a2);
        if (this.b.T.o != null) {
            this.b.T.o.a(a2);
        }
        if ((bl2 = this.b.G.a(l2, bl, null, this.c)) && !bl) {
            this.k = (int)(System.currentTimeMillis() / 1000L);
        }
        return bl2;
    }

    public void c(int n2) {
        if (n2 == 10000) {
            this.s();
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void finalize() throws Throwable {
        Object.super.finalize();
        u = null;
    }

    public void finish() {
        this.v();
        super.finish();
    }

    protected void h() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("onAdShow");
        } else {
            a a2 = this.m;
            if (a2 != null) {
                a2.a();
            }
        }
        if (this.p()) {
            this.b.J.j();
        }
    }

    public void i() {
        this.s();
    }

    /*
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public void j() {
        int n2;
        block8 : {
            int n3;
            int n4;
            int n5;
            block7 : {
                block6 : {
                    block5 : {
                        int n6;
                        block4 : {
                            n6 = com.bytedance.sdk.openadsdk.core.o.d().z((String)String.valueOf((int)this.b.o)).f;
                            boolean bl = t.l(this.b.a);
                            n4 = 1;
                            if (!bl) break block4;
                            double d2 = this.b.G.A();
                            double d3 = this.f;
                            Double.isNaN((double)d3);
                            if (!(100.0 * (1.0 - d3 / d2) >= (double)n6)) break block5;
                            break block6;
                        }
                        float f2 = this.b.a.aq();
                        n5 = 100.0f * (1.0f - (float)this.b.I.k() / f2) >= (float)n6 ? 1 : 0;
                        n3 = com.bytedance.sdk.openadsdk.core.o.d().a(String.valueOf((int)this.b.o));
                        if (n3 != 0) break block7;
                        if (n5 != 0 && this.b.Q.j().e()) break block6;
                    }
                    n4 = 0;
                }
                n2 = n4;
                break block8;
            }
            n2 = 0;
            if (n3 == n4) {
                n2 = n5;
            }
        }
        if (n2 == 0) return;
        this.s();
    }

    protected void n() {
        View view = this.b.T.j();
        if (view != null) {
            View.OnClickListener onClickListener = new View.OnClickListener(){

                /*
                 * Exception decompiling
                 */
                public void onClick(View var1) {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl117.1 : ILOAD_3 : trying to set 1 previously set to 0
                    // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                    // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                    // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                    // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                    // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                    // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                    // org.benf.cfr.reader.entities.g.p(Method.java:396)
                    // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                    // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                    // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
            };
            view.setOnClickListener(onClickListener);
            view.setTag(view.getId(), (Object)onClickListener);
        }
        this.b.R.a(new b(){

            /*
             * Exception decompiling
             */
            public void a(View var1) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl54.1 : ALOAD_0 : trying to set 0 previously set to 1
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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

            public void b(View view) {
                if (TTRewardVideoActivity.this.c != null && TTRewardVideoActivity.this.c.d() != null) {
                    TTRewardVideoActivity.this.c.d().a(TTRewardVideoActivity.this.b.d);
                }
                TTRewardVideoActivity.this.b.d = true ^ TTRewardVideoActivity.this.b.d;
                Object[] arrobject = new Object[2];
                arrobject[0] = "rewarded_video";
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("will set is Mute ");
                stringBuilder.append(TTRewardVideoActivity.this.b.d);
                stringBuilder.append(" mLastVolume=");
                stringBuilder.append(TTRewardVideoActivity.this.b.O.a());
                arrobject[1] = stringBuilder.toString();
                com.bytedance.sdk.component.utils.l.a((String)"TTAD.RVA", (Object[])arrobject);
                TTRewardVideoActivity.this.b.G.b(TTRewardVideoActivity.this.b.d);
                if (t.l(TTRewardVideoActivity.this.b.a) && !TTRewardVideoActivity.this.b.u.get()) {
                    return;
                }
                if (t.b(TTRewardVideoActivity.this.b.a)) {
                    TTRewardVideoActivity.this.b.O.a(TTRewardVideoActivity.this.b.d, true);
                }
                TTRewardVideoActivity.this.b.Q.d(TTRewardVideoActivity.this.b.d);
                if (TTRewardVideoActivity.this.b.a != null && TTRewardVideoActivity.this.b.a.au() != null && TTRewardVideoActivity.this.b.a.au().a() != null && TTRewardVideoActivity.this.b.G != null) {
                    if (TTRewardVideoActivity.this.b.d) {
                        TTRewardVideoActivity.this.b.a.au().a().h(TTRewardVideoActivity.this.b.G.g());
                        return;
                    }
                    TTRewardVideoActivity.this.b.a.au().a().i(TTRewardVideoActivity.this.b.G.g());
                }
            }

            public void c(View view) {
                TTRewardVideoActivity.this.b.N.a(TTRewardVideoActivity.this.c);
            }
        });
    }

    public boolean o() {
        return true;
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTRewardVideoActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_TTRewardVideoActivity_onCreate_cfe92b0506825d69acf0e1af69baaaa3(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        this.v();
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("recycleRes");
        }
        this.m = null;
    }

    public void onRewardBarClick(View view) {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("onAdVideoBarClick");
            return;
        }
        a a2 = this.m;
        if (a2 != null) {
            a2.b();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        u = this.m;
        super.onSaveInstanceState(bundle);
    }

    public void r() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("onAdVideoBarClick");
        } else {
            a a2 = this.m;
            if (a2 != null) {
                a2.b();
            }
        }
        this.b.a.bl();
        this.b.a.a(true);
        if (q.c(this.b.a)) {
            c.b(this.b.a, this.b.g, this.b.a.bm());
        }
    }

    protected void s() {
        if (this.v.get()) {
            return;
        }
        this.v.set(true);
        boolean bl = com.bytedance.sdk.openadsdk.core.o.d().o(String.valueOf((int)this.b.o));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("verifyRewardVideo: dir=");
        stringBuilder.append(bl);
        com.bytedance.sdk.component.utils.l.b((String)"TTAD.RVA", (String)stringBuilder.toString());
        if (bl) {
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                this.a("onRewardVerify", true, this.b.a.t(), this.b.a.s(), 0, "");
                return;
            }
            this.d.post(new Runnable(){

                public void run() {
                    if (TTRewardVideoActivity.this.m != null) {
                        TTRewardVideoActivity.this.m.a(true, TTRewardVideoActivity.this.b.a.t(), TTRewardVideoActivity.this.b.a.s(), 0, "");
                    }
                }
            });
            return;
        }
        JSONObject jSONObject = this.u();
        com.bytedance.sdk.openadsdk.core.o.c().a(jSONObject, new p.b(){

            public void a(final int n2, final String string) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onError: ");
                stringBuilder.append(n2);
                stringBuilder.append(", ");
                stringBuilder.append(string);
                com.bytedance.sdk.component.utils.l.b((String)"TTAD.RVA", (String)stringBuilder.toString());
                if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                    TTRewardVideoActivity.this.a("onRewardVerify", false, 0, "", n2, string);
                    return;
                }
                TTRewardVideoActivity.this.d.post(new Runnable(){

                    public void run() {
                        if (TTRewardVideoActivity.this.m != null) {
                            TTRewardVideoActivity.this.m.a(false, 0, "", n2, string);
                        }
                    }
                });
            }

            public void a(final q.b b2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onVerify: ");
                stringBuilder.append(b2.b);
                com.bytedance.sdk.component.utils.l.b((String)"TTAD.RVA", (String)stringBuilder.toString());
                final int n2 = b2.c.a();
                final String string = b2.c.b();
                if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                    TTRewardVideoActivity.this.a("onRewardVerify", b2.b, n2, string, 0, "");
                    return;
                }
                TTRewardVideoActivity.this.d.post(new Runnable(){

                    public void run() {
                        if (TTRewardVideoActivity.this.m != null) {
                            TTRewardVideoActivity.this.m.a(b2.b, n2, string, 0, "");
                        }
                    }
                });
            }

        });
    }

    protected void safedk_TTRewardVideoActivity_onCreate_cfe92b0506825d69acf0e1af69baaaa3(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (n == null) {
                n = s.a((Context)((Context)this), (String)"tt_reward_msg");
                o = s.a((Context)((Context)this), (String)"tt_msgPlayable");
                p = s.a((Context)((Context)this), (String)"tt_negtiveBtnBtnText");
                q = s.a((Context)((Context)this), (String)"tt_postiveBtnText");
                r = s.a((Context)((Context)this), (String)"tt_postiveBtnTextPlayable");
                return;
            }
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.e((String)"TTAD.RVA", (String)throwable.getMessage());
        }
    }

}

