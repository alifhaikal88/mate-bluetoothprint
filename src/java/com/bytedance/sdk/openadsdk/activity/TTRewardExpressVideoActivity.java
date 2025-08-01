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
 *  com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView
 *  com.bytedance.sdk.openadsdk.component.reward.view.c
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.activity;

import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.component.reward.view.c;
import com.bytedance.sdk.openadsdk.component.reward.view.e;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class TTRewardExpressVideoActivity
extends TTRewardVideoActivity {
    @Override
    public boolean a(long l2, boolean bl) {
        g g2 = this.b.J != null && this.b.J.a() != null ? this.b.J.a().getAdShowTime() : new g();
        this.b.G.a(this.b.J.b(), g2);
        HashMap hashMap = new HashMap();
        if (this.b.J != null) {
            hashMap.put((Object)"dynamic_show_type", (Object)this.b.J.i());
        }
        this.b.G.a((Map)hashMap);
        this.b.G.a(new c.a(){
            boolean a;

            public void a() {
                TTRewardExpressVideoActivity.this.d.removeMessages(300);
                TTRewardExpressVideoActivity.this.m();
                TTRewardExpressVideoActivity.this.s();
                if (TTRewardExpressVideoActivity.this.b.b) {
                    TTRewardExpressVideoActivity.this.a(false, 6);
                } else {
                    TTRewardExpressVideoActivity.this.finish();
                }
                TTRewardExpressVideoActivity.this.b.G.a(true ^ TTRewardExpressVideoActivity.this.b.G.z(), true ^ TTRewardExpressVideoActivity.this.b.G.z());
                TTRewardExpressVideoActivity.this.b.G.m();
            }

            public void a(long l2, int n2) {
                if (this.a) {
                    return;
                }
                this.a = true;
                TTRewardExpressVideoActivity.this.d.removeMessages(300);
                TTRewardExpressVideoActivity.this.m();
                TTRewardExpressVideoActivity.this.b.J.b(true);
                if (TTRewardExpressVideoActivity.this.b.a.o() == 21 && !TTRewardExpressVideoActivity.this.b.a.c()) {
                    TTRewardExpressVideoActivity.this.b.a.b(true);
                    TTRewardExpressVideoActivity.this.b.T.r();
                }
                if (TTRewardExpressVideoActivity.this.b.b) {
                    TTRewardExpressVideoActivity.this.a(false, 5);
                } else {
                    TTRewardExpressVideoActivity.this.finish();
                }
                TTRewardExpressVideoActivity.this.l = (int)(System.currentTimeMillis() / 1000L);
                TTRewardExpressVideoActivity.this.s();
            }

            public void a(long l2, long l3) {
                if (!TTRewardExpressVideoActivity.this.b.e && TTRewardExpressVideoActivity.this.b.G.b()) {
                    TTRewardExpressVideoActivity.this.b.G.o();
                }
                if (TTRewardExpressVideoActivity.this.b.u.get()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.d.removeMessages(300);
                if (l2 != TTRewardExpressVideoActivity.this.b.G.h()) {
                    TTRewardExpressVideoActivity.this.m();
                }
                if (!TTRewardExpressVideoActivity.this.b.G.b()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.b.G.a(l2);
                int n2 = o.d().j(String.valueOf((int)TTRewardExpressVideoActivity.this.b.o));
                boolean bl = TTRewardExpressVideoActivity.this.b.J.h() && n2 != -1 && n2 >= 0;
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                double d2 = tTRewardExpressVideoActivity.b.G.A();
                long l4 = l2 / 1000L;
                double d3 = l4;
                Double.isNaN((double)d3);
                tTRewardExpressVideoActivity.f = (int)(d2 - d3);
                int n3 = (int)l4;
                if ((TTRewardExpressVideoActivity.this.b.E.get() || TTRewardExpressVideoActivity.this.b.v.get()) && TTRewardExpressVideoActivity.this.b.G.b()) {
                    TTRewardExpressVideoActivity.this.b.G.o();
                }
                if (TTRewardExpressVideoActivity.this.f >= 0) {
                    TTRewardExpressVideoActivity.this.b.R.a(String.valueOf((int)TTRewardExpressVideoActivity.this.f), null);
                }
                TTRewardExpressVideoActivity.this.b.T.e(n3);
                TTRewardExpressVideoActivity.this.a(l2, l3);
                if (TTRewardExpressVideoActivity.this.b.J != null && TTRewardExpressVideoActivity.this.b.J.a() != null) {
                    TTRewardExpressVideoActivity.this.b.J.a().a((CharSequence)String.valueOf((int)TTRewardExpressVideoActivity.this.f), n3, 0, false);
                }
                if (TTRewardExpressVideoActivity.this.f > 0) {
                    if (bl && n3 >= n2 && TTRewardExpressVideoActivity.this.b.a.o() != 5) {
                        TTRewardExpressVideoActivity.this.b.a(true);
                        TTRewardExpressVideoActivity.this.b.R.a(String.valueOf((int)TTRewardExpressVideoActivity.this.f), (CharSequence)TTAdDislikeToast.getSkipText());
                        TTRewardExpressVideoActivity.this.b.R.e(true);
                        return;
                    }
                    TTRewardExpressVideoActivity.this.b.R.a(String.valueOf((int)TTRewardExpressVideoActivity.this.f), null);
                }
            }

            public void b(long l2, int n2) {
                TTRewardExpressVideoActivity.this.d.removeMessages(300);
                if (TTRewardExpressVideoActivity.this.b.G.b()) {
                    TTRewardExpressVideoActivity.this.l();
                    return;
                }
                TTRewardExpressVideoActivity.this.s();
                TTRewardExpressVideoActivity.this.b.G.m();
                if (TTRewardExpressVideoActivity.this.b.b) {
                    TTRewardExpressVideoActivity.this.a(false, 3);
                } else {
                    TTRewardExpressVideoActivity.this.finish();
                }
                TTRewardExpressVideoActivity.this.b.J.a(true);
                TTRewardExpressVideoActivity.this.b.G.a(true ^ TTRewardExpressVideoActivity.this.b.G.z(), 2);
            }
        });
        boolean bl2 = this.b.G.a(l2, bl, (Map)hashMap, this.c);
        if (bl2 && !bl) {
            this.k = (int)(System.currentTimeMillis() / 1000L);
        }
        return bl2;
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

