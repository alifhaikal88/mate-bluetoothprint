/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.View$OnClickListener
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.l
 *  com.bytedance.sdk.openadsdk.component.reward.a.n
 *  com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout
 *  com.bytedance.sdk.openadsdk.core.b.e
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.n;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.b.e;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class b {
    private final a a;
    private RFEndCardBackUpLayout b;
    private boolean c;
    private n d;

    public b(a a2) {
        this.a = a2;
    }

    public void a() {
        RFEndCardBackUpLayout rFEndCardBackUpLayout;
        if (this.c) {
            return;
        }
        this.c = true;
        this.b = rFEndCardBackUpLayout = (RFEndCardBackUpLayout)this.a.U.findViewById(i.ap);
        rFEndCardBackUpLayout.a(this.a);
        if (this.a.a.at()) {
            this.d = new n(this.a);
        }
    }

    public void a(e e2) {
        ad.a((View)this.b, new View.OnClickListener(){

            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        n n2 = this.d;
        if (n2 != null) {
            n2.a(e2);
        }
    }

    public boolean a(l l2) {
        n n2 = this.d;
        if (n2 == null) {
            return false;
        }
        if (n2.a(l2)) {
            ad.a((View)this.b, 0);
            return true;
        }
        return false;
    }

    public void b() {
        com.bytedance.sdk.component.utils.l.b("TTAD.RFBackUpEndCard", "show: ");
        ad.a((View)this.b, 0);
    }

    public void c() {
        n n2 = this.d;
        if (n2 != null) {
            n2.a();
        }
    }

    public void d() {
        n n2 = this.d;
        if (n2 != null) {
            n2.b();
        }
    }

    public boolean e() {
        n n2 = this.d;
        if (n2 != null) {
            return n2.c();
        }
        return false;
    }

}

