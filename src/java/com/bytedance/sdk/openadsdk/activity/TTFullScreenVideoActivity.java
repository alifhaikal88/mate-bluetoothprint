/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.text.SpannableStringBuilder
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.FrameLayout
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.component.utils.x
 *  com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
 *  com.bytedance.sdk.openadsdk.apiImpl.b.b
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.c
 *  com.bytedance.sdk.openadsdk.component.reward.a.g
 *  com.bytedance.sdk.openadsdk.component.reward.a.j
 *  com.bytedance.sdk.openadsdk.component.reward.a.l
 *  com.bytedance.sdk.openadsdk.component.reward.a.m
 *  com.bytedance.sdk.openadsdk.component.reward.b.b
 *  com.bytedance.sdk.openadsdk.component.reward.b.b$a
 *  com.bytedance.sdk.openadsdk.component.reward.b.h
 *  com.bytedance.sdk.openadsdk.component.reward.top.b
 *  com.bytedance.sdk.openadsdk.component.reward.view.c
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.s
 *  com.bytedance.sdk.openadsdk.i.h
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.g;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.m;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.top.b;
import com.bytedance.sdk.openadsdk.component.reward.view.e;
import com.bytedance.sdk.openadsdk.core.g.d;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class TTFullScreenVideoActivity
extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.apiImpl.b.b l;
    private com.bytedance.sdk.openadsdk.apiImpl.b.b k;
    private boolean m;

    private void a(final String string) {
        aa.c((h)new h("FullScreen_executeMultiProcessCallback"){

            public void run() {
                try {
                    TTFullScreenVideoActivity.this.a(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.b.c, string);
                    return;
                }
                catch (Throwable throwable) {
                    com.bytedance.sdk.component.utils.l.a((String)"TTAD.FSVA", (String)"fullscreen_interstitial_ad", (String)"executeFullVideoCallback execute throw Exception : ", (Throwable)throwable);
                    return;
                }
            }
        }, (int)5);
    }

    private boolean a(q q2) {
        if (q2 == null) {
            return true;
        }
        return q2.al() == 100.0f;
    }

    private boolean b(q q2) {
        if (q2 == null) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.core.o.d().r(String.valueOf((int)this.b.o));
    }

    private void d(int n2) {
        String string = s.a((Context)com.bytedance.sdk.openadsdk.core.o.a(), (String)"tt_skip_ad_time_text");
        Object[] arrobject = new Object[]{n2};
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)String.format((String)string, (Object[])arrobject));
        this.b.R.a(null, (CharSequence)spannableStringBuilder);
    }

    private void s() {
        if (!this.g) {
            this.g = true;
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                this.a("onAdClose");
                return;
            }
            com.bytedance.sdk.openadsdk.apiImpl.b.b b2 = this.k;
            if (b2 != null) {
                b2.c();
            }
        }
    }

    protected void a() {
        if (!q.c(this.b.a) && !this.b.b) {
            this.b.R.a(null, (CharSequence)"X");
        } else {
            this.b.R.a(null, (CharSequence)TTAdDislikeToast.getSkipText());
        }
        this.b.R.e(true);
    }

    protected void a(Intent intent) {
        super.a(intent);
        this.b.q = intent.getBooleanExtra("is_verity_playable", false);
    }

    public void a(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.k = com.bytedance.sdk.openadsdk.core.s.a().d();
        }
        if (this.k == null && bundle != null) {
            this.k = l;
            l = null;
        }
    }

    public boolean a(long l2, boolean bl) {
        com.bytedance.sdk.openadsdk.b.g g2 = new com.bytedance.sdk.openadsdk.b.g();
        g2.a(System.currentTimeMillis(), 1.0f);
        if (this.c != null && this.c instanceof com.bytedance.sdk.openadsdk.component.reward.b.h) {
            this.b.G.a(((com.bytedance.sdk.openadsdk.component.reward.b.h)this.c).C(), g2);
        } else {
            this.b.G.a(this.b.T.f(), g2);
        }
        c.a a2 = new c.a(){
            boolean a;

            public void a() {
                TTFullScreenVideoActivity.this.d.removeMessages(300);
                TTFullScreenVideoActivity.this.m();
                com.bytedance.sdk.component.utils.l.a((String)"TTAD.FSVA", (Object[])new Object[]{"fullscreen_interstitial_ad", "onTimeOut\u3001\u3001\u3001\u3001\u3001\u3001\u3001\u3001"});
                if (TTFullScreenVideoActivity.this.b.b) {
                    TTFullScreenVideoActivity.this.a(false, true, 6);
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
                TTFullScreenVideoActivity.this.b.G.a(true ^ TTFullScreenVideoActivity.this.b.G.z(), true ^ TTFullScreenVideoActivity.this.b.G.z());
                TTFullScreenVideoActivity.this.b.G.m();
            }

            public void a(long l2, int n2) {
                if (this.a) {
                    return;
                }
                this.a = true;
                TTFullScreenVideoActivity.this.d.removeMessages(300);
                TTFullScreenVideoActivity.this.m();
                TTFullScreenVideoActivity.this.b.D.set(true);
                if (TTFullScreenVideoActivity.this.b.a.bg()) {
                    TTFullScreenVideoActivity.this.b.a.E(1);
                    TTFullScreenVideoActivity.this.b.T.r();
                }
                if (TTFullScreenVideoActivity.this.b.a.o() == 21 && !TTFullScreenVideoActivity.this.b.a.c()) {
                    TTFullScreenVideoActivity.this.b.a.b(true);
                    TTFullScreenVideoActivity.this.b.T.r();
                }
                if (TTFullScreenVideoActivity.this.b.b) {
                    TTFullScreenVideoActivity.this.a(false, 5);
                    return;
                }
                TTFullScreenVideoActivity.this.finish();
            }

            public void a(long l2, long l3) {
                if (!TTFullScreenVideoActivity.this.b.e && TTFullScreenVideoActivity.this.b.G.b()) {
                    TTFullScreenVideoActivity.this.b.G.o();
                }
                if (TTFullScreenVideoActivity.this.b.u.get()) {
                    return;
                }
                TTFullScreenVideoActivity.this.d.removeMessages(300);
                if (l2 != TTFullScreenVideoActivity.this.b.G.h()) {
                    TTFullScreenVideoActivity.this.m();
                }
                TTFullScreenVideoActivity.this.b.G.a(l2);
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                double d2 = tTFullScreenVideoActivity.b.G.A();
                long l4 = l2 / 1000L;
                double d3 = l4;
                Double.isNaN((double)d3);
                tTFullScreenVideoActivity.f = (int)(d2 - d3);
                int n2 = (int)l4;
                if ((TTFullScreenVideoActivity.this.b.E.get() || TTFullScreenVideoActivity.this.b.v.get()) && TTFullScreenVideoActivity.this.b.G.b()) {
                    TTFullScreenVideoActivity.this.b.G.o();
                }
                TTFullScreenVideoActivity.this.b(n2);
                if (TTFullScreenVideoActivity.this.f >= 0) {
                    TTFullScreenVideoActivity.this.b.R.a(String.valueOf((int)TTFullScreenVideoActivity.this.f), null);
                }
            }

            public void b(long l2, int n2) {
                TTFullScreenVideoActivity.this.d.removeMessages(300);
                if (TTFullScreenVideoActivity.this.b.G.b()) {
                    TTFullScreenVideoActivity.this.l();
                    return;
                }
                TTFullScreenVideoActivity.this.b.G.m();
                com.bytedance.sdk.component.utils.l.d((String)"TTAD.FSVA", (Object[])new Object[]{"fullscreen_interstitial_ad", "onError\u3001\u3001\u3001\u3001\u3001\u3001\u3001\u3001"});
                if (TTFullScreenVideoActivity.this.b.b) {
                    TTFullScreenVideoActivity.this.a(false, true, 3);
                    TTFullScreenVideoActivity.this.b.G.a(true ^ TTFullScreenVideoActivity.this.b.G.z(), 2);
                    return;
                }
                TTFullScreenVideoActivity.this.finish();
            }
        };
        this.b.G.a(a2);
        if (this.b.T.o != null) {
            this.b.T.o.a(a2);
        }
        return this.b.G.a(l2, bl, null, this.c);
    }

    protected void b(int n2) {
        int n3 = com.bytedance.sdk.openadsdk.core.o.d().q(String.valueOf((int)this.b.o));
        if (n3 < 0) {
            n3 = 5;
        }
        if (com.bytedance.sdk.openadsdk.core.o.d().f(String.valueOf((int)this.b.o)) && (q.c(this.b.a) || this.b.b)) {
            if (!this.b.p) {
                this.b.a(true);
            }
            if (n2 <= n3) {
                this.d(n3 - n2);
                this.b.R.e(false);
                return;
            }
            this.a();
            return;
        }
        if (n2 >= n3) {
            if (!this.b.p) {
                this.b.a(true);
            }
            this.a();
        }
    }

    public void c(int n2) {
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void finalize() throws Throwable {
        Object.super.finalize();
        l = null;
    }

    public void finish() {
        if (this.b != null) {
            this.b.I.b(this.b.q);
        }
        try {
            this.s();
        }
        catch (Exception exception) {}
        super.finish();
    }

    protected void h() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.apiImpl.b.b b2 = this.k;
            if (b2 != null) {
                b2.a();
            }
        }
        if (this.p()) {
            this.b.J.j();
        }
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
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl97.1 : NEW : trying to set 0 previously set to 1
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
                TTFullScreenVideoActivity.this.b.d = true ^ TTFullScreenVideoActivity.this.b.d;
                if (TTFullScreenVideoActivity.this.c != null && TTFullScreenVideoActivity.this.c.d() != null) {
                    TTFullScreenVideoActivity.this.c.d().a(TTFullScreenVideoActivity.this.b.d);
                }
                TTFullScreenVideoActivity.this.b.G.b(TTFullScreenVideoActivity.this.b.d);
                if (t.l(TTFullScreenVideoActivity.this.b.a) && !TTFullScreenVideoActivity.this.b.u.get()) {
                    return;
                }
                if (t.b(TTFullScreenVideoActivity.this.b.a)) {
                    TTFullScreenVideoActivity.this.b.O.a(TTFullScreenVideoActivity.this.b.d, true);
                }
                TTFullScreenVideoActivity.this.b.Q.d(TTFullScreenVideoActivity.this.b.d);
                if (TTFullScreenVideoActivity.this.b.a != null && TTFullScreenVideoActivity.this.b.a.au() != null && TTFullScreenVideoActivity.this.b.a.au().a() != null && TTFullScreenVideoActivity.this.b.G != null) {
                    if (TTFullScreenVideoActivity.this.b.d) {
                        TTFullScreenVideoActivity.this.b.a.au().a().h(TTFullScreenVideoActivity.this.b.G.g());
                        return;
                    }
                    TTFullScreenVideoActivity.this.b.a.au().a().i(TTFullScreenVideoActivity.this.b.G.g());
                }
            }

            public void c(View view) {
                TTFullScreenVideoActivity.this.b.N.a(TTFullScreenVideoActivity.this.c);
            }
        });
    }

    public boolean o() {
        return false;
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTFullScreenVideoActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_TTFullScreenVideoActivity_onCreate_58e9bdb07381f22d2973f07ecff6b8f5(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        this.s();
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("recycleRes");
        }
        this.k = null;
    }

    public void onRewardBarClick(View view) {
        if (this.b.a.al() != 100.0f) {
            this.m = true;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.apiImpl.b.b b2 = this.k;
        if (b2 != null) {
            b2.b();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        l = this.k;
        super.onSaveInstanceState(bundle);
    }

    protected void onStop() {
        super.onStop();
        if (this.b == null) {
            return;
        }
        if (this.b(this.b.a)) {
            if (this.a(this.b.a)) {
                return;
            }
            if (this.m) {
                this.m = false;
                this.finish();
                return;
            }
            if (this.b.Q.E()) {
                this.finish();
            }
        }
    }

    public void r() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            this.a("onAdVideoBarClick");
        } else {
            com.bytedance.sdk.openadsdk.apiImpl.b.b b2 = this.k;
            if (b2 != null) {
                b2.b();
            }
        }
        this.b.a.bl();
        this.b.a.a(true);
        if (q.c(this.b.a)) {
            c.b(this.b.a, this.b.g, this.b.a.bm());
        }
    }

    protected void safedk_TTFullScreenVideoActivity_onCreate_58e9bdb07381f22d2973f07ecff6b8f5(Bundle bundle) {
        super.onCreate(bundle);
        if (this.b != null && !q.c(this.b.a)) {
            com.bykv.vk.openvk.component.video.api.c.b b2 = this.b.a.K();
            if (b2 == null) {
                com.bykv.vk.openvk.component.video.api.c.b b3 = new com.bykv.vk.openvk.component.video.api.c.b();
                b3.a(10.0);
                this.b.a.a(b3);
                return;
            }
            if (b2.f() <= 0.0) {
                b2.a(10.0);
            }
        }
    }

}

