/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.widget.FrameLayout
 *  com.bytedance.sdk.component.adexpress.b.n
 *  com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
 *  com.bytedance.sdk.openadsdk.component.reward.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.e
 *  com.bytedance.sdk.openadsdk.component.reward.b.b
 *  com.bytedance.sdk.openadsdk.component.reward.b.c
 *  com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView
 *  com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout
 *  com.bytedance.sdk.openadsdk.component.reward.view.c
 *  com.bytedance.sdk.openadsdk.core.model.a
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.core.model.r
 *  com.bytedance.sdk.openadsdk.i.f
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward.b;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.a;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.b.c;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.r;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.i.f;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class e
extends b
implements f {
    private final r o;
    private boolean p;

    public e(com.bytedance.sdk.openadsdk.component.reward.a.a a2) {
        super(a2);
        this.o = (r)a2.a;
    }

    public static void a(q q2, boolean bl, String string2) {
        JSONObject jSONObject;
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"is_backup", (Object)bl);
        com.bytedance.sdk.openadsdk.b.c.a("choose_ad_start_show", q2, string2, (Map<String, Object>)hashMap);
        jSONObject = new JSONObject();
        try {
            jSONObject.put("req_id", (Object)q2.bc());
            jSONObject.put("is_backup", bl);
        }
        catch (JSONException jSONException) {}
        com.bytedance.sdk.openadsdk.j.b.a().a("choose_ad_start_show", jSONObject);
    }

    protected boolean B() {
        return false;
    }

    public void a(int n2, long l2) {
        this.p = true;
        r r2 = this.o;
        int n3 = n2 - 1;
        r2.K(n3);
        com.bytedance.sdk.openadsdk.b.c.a((q)this.o, this.a.g, n2, l2);
        a.a((com.bytedance.sdk.openadsdk.core.model.a)this.o.bv(), (int)n3);
        aa.a((Runnable)new Runnable(){

            public void run() {
                e.this.z();
                e.this.A();
                e.this.a.S.b();
            }
        });
    }

    public void a(FrameLayout frameLayout) {
    }

    public void a(n n2) {
        this.a.J.a().b(n2);
    }

    public void a(RewardFullBaseLayout rewardFullBaseLayout) {
        if (c.a((q)this.o)) {
            c.a((q)this.o, (FrameLayout)rewardFullBaseLayout);
            return;
        }
        super.a(rewardFullBaseLayout);
    }

    public void b(boolean bl) {
        if (!this.p) {
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"has_focus", (Object)bl);
            com.bytedance.sdk.openadsdk.b.c.a("choose_ad_focus_changed", (q)this.o, this.a.g, (Map<String, Object>)hashMap);
        }
    }

    public boolean b() {
        return this.p;
    }

    public boolean e() {
        return true;
    }

    public boolean f() {
        return true;
    }

    public void g() {
    }

    public void z() {
        if (this.a.V.isFinishing()) {
            return;
        }
        if (!this.a.J.h() && !this.p) {
            x x2;
            FullRewardExpressView fullRewardExpressView = this.a.J.a();
            if (fullRewardExpressView != null && (x2 = fullRewardExpressView.getJsObject()) != null) {
                x2.a(this);
                return;
            }
        } else {
            super.z();
            if (this.a.J.h()) {
                this.A();
                this.a.S.b();
            }
        }
    }

}

