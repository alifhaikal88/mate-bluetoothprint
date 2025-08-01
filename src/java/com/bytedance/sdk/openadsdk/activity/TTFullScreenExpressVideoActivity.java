/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.MotionEvent
 *  android.widget.FrameLayout
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.j
 *  com.bytedance.sdk.openadsdk.component.reward.a.l
 *  com.bytedance.sdk.openadsdk.component.reward.b.b
 *  com.bytedance.sdk.openadsdk.component.reward.b.h
 *  com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView
 *  com.bytedance.sdk.openadsdk.component.reward.view.c
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.activity;

import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.b.h;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.component.reward.view.c;
import com.bytedance.sdk.openadsdk.component.reward.view.e;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class TTFullScreenExpressVideoActivity
extends TTFullScreenVideoActivity {
    @Override
    public boolean a(long l2, boolean bl) {
        g g2 = this.b.J != null && this.b.J.a() != null ? this.b.J.a().getAdShowTime() : new g();
        if (this.c != null && this.c instanceof h && !this.b.i) {
            this.b.G.a(((h)this.c).C(), g2);
        } else {
            this.b.G.a(this.b.J.b(), g2);
        }
        HashMap hashMap = new HashMap();
        if (this.b.J != null) {
            hashMap.put((Object)"dynamic_show_type", (Object)this.b.J.i());
        }
        this.b.G.a((Map)hashMap);
        this.b.G.a(new c.a(){
            boolean a;

            public void a() {
                TTFullScreenExpressVideoActivity.this.d.removeMessages(300);
                TTFullScreenExpressVideoActivity.this.m();
                com.bytedance.sdk.component.utils.l.a("TTAD.FSEVA", "fullscreen_interstitial_ad", "onTimeOut\u3001\u3001\u3001\u3001\u3001\u3001\u3001\u3001");
                if (TTFullScreenExpressVideoActivity.this.b.b) {
                    TTFullScreenExpressVideoActivity.this.a(false, 6);
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
                TTFullScreenExpressVideoActivity.this.b.G.a(true ^ TTFullScreenExpressVideoActivity.this.b.G.z(), true ^ TTFullScreenExpressVideoActivity.this.b.G.z());
                TTFullScreenExpressVideoActivity.this.b.G.m();
            }

            public void a(long l2, int n2) {
                if (this.a) {
                    return;
                }
                this.a = true;
                TTFullScreenExpressVideoActivity.this.d.removeMessages(300);
                TTFullScreenExpressVideoActivity.this.m();
                TTFullScreenExpressVideoActivity.this.b.J.b(true);
                if (TTFullScreenExpressVideoActivity.this.b.a.o() == 21 && !TTFullScreenExpressVideoActivity.this.b.a.c()) {
                    TTFullScreenExpressVideoActivity.this.b.a.b(true);
                    TTFullScreenExpressVideoActivity.this.b.T.r();
                }
                if (TTFullScreenExpressVideoActivity.this.b.b) {
                    TTFullScreenExpressVideoActivity.this.a(false, 5);
                    return;
                }
                if (q.c(TTFullScreenExpressVideoActivity.this.b.a)) {
                    TTFullScreenExpressVideoActivity.this.finish();
                    return;
                }
                if (TTFullScreenExpressVideoActivity.this.b.J != null && TTFullScreenExpressVideoActivity.this.b.J.a() != null) {
                    TTFullScreenExpressVideoActivity.this.b.J.a().a((CharSequence)"0", 0, 0, false);
                    if (TTFullScreenExpressVideoActivity.this.b.J.h()) {
                        TTFullScreenExpressVideoActivity.this.b.R.a("0", (CharSequence)"X");
                        TTFullScreenExpressVideoActivity.this.b.R.e(true);
                    }
                }
            }

            public void a(long l2, long l3) {
                if (!TTFullScreenExpressVideoActivity.this.b.e && TTFullScreenExpressVideoActivity.this.b.G.b()) {
                    TTFullScreenExpressVideoActivity.this.b.G.o();
                }
                if (TTFullScreenExpressVideoActivity.this.b.u.get()) {
                    return;
                }
                TTFullScreenExpressVideoActivity.this.d.removeMessages(300);
                if (l2 != TTFullScreenExpressVideoActivity.this.b.G.h()) {
                    TTFullScreenExpressVideoActivity.this.m();
                }
                if (!TTFullScreenExpressVideoActivity.this.b.G.b()) {
                    return;
                }
                TTFullScreenExpressVideoActivity.this.b.G.a(l2);
                TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                double d2 = tTFullScreenExpressVideoActivity.b.G.A();
                long l4 = l2 / 1000L;
                double d3 = l4;
                Double.isNaN((double)d3);
                tTFullScreenExpressVideoActivity.f = (int)(d2 - d3);
                int n2 = (int)l4;
                if ((TTFullScreenExpressVideoActivity.this.b.E.get() || TTFullScreenExpressVideoActivity.this.b.v.get()) && TTFullScreenExpressVideoActivity.this.b.G.b()) {
                    TTFullScreenExpressVideoActivity.this.b.G.o();
                }
                if (TTFullScreenExpressVideoActivity.this.b.J != null && TTFullScreenExpressVideoActivity.this.b.J.a() != null) {
                    TTFullScreenExpressVideoActivity.this.b.J.a().a((CharSequence)String.valueOf((int)TTFullScreenExpressVideoActivity.this.f), n2, 0, false);
                }
                if (TTFullScreenExpressVideoActivity.this.b.J.h() || TTFullScreenExpressVideoActivity.this.b.a.bd()) {
                    TTFullScreenExpressVideoActivity.this.b(n2);
                    if (TTFullScreenExpressVideoActivity.this.f >= 0) {
                        TTFullScreenExpressVideoActivity.this.b.R.d(true);
                        TTFullScreenExpressVideoActivity.this.b.R.a(String.valueOf((int)TTFullScreenExpressVideoActivity.this.f), null);
                    }
                }
            }

            public void b(long l2, int n2) {
                TTFullScreenExpressVideoActivity.this.d.removeMessages(300);
                if (TTFullScreenExpressVideoActivity.this.b.G.b()) {
                    TTFullScreenExpressVideoActivity.this.l();
                    return;
                }
                TTFullScreenExpressVideoActivity.this.b.G.m();
                com.bytedance.sdk.component.utils.l.d("TTAD.FSEVA", "fullscreen_interstitial_ad", "onError\u3001\u3001\u3001\u3001\u3001\u3001\u3001\u3001");
                TTFullScreenExpressVideoActivity.this.b.J.a(true);
                if (TTFullScreenExpressVideoActivity.this.b.b) {
                    TTFullScreenExpressVideoActivity.this.a(false, 3);
                    TTFullScreenExpressVideoActivity.this.b.G.a(true ^ TTFullScreenExpressVideoActivity.this.b.G.z(), 2);
                    return;
                }
                TTFullScreenExpressVideoActivity.this.finish();
            }
        });
        return this.b.G.a(l2, bl, (Map)hashMap, this.c);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected void f() {
    }

    @Override
    public boolean p() {
        return true;
    }

    @Override
    public boolean q() {
        return true;
    }

}

