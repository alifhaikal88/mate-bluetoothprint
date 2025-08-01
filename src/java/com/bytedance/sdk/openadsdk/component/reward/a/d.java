/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.SparseArray
 *  android.view.View
 *  com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.utils.i
 *  com.com.bytedance.overseas.sdk.a.c
 *  com.com.bytedance.overseas.sdk.a.d
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.i;
import com.com.bytedance.overseas.sdk.a.c;
import org.json.JSONObject;

public class d {
    c a;
    private final q b;
    private final String c;
    private boolean d;
    private final com.bytedance.sdk.openadsdk.component.reward.a.a e;

    public d(com.bytedance.sdk.openadsdk.component.reward.a.a a2) {
        this.e = a2;
        this.b = a2.a;
        this.c = a2.g;
    }

    private void d() {
        if (!b.c() && this.b.M() == 4) {
            this.a = com.com.bytedance.overseas.sdk.a.d.a((Context)this.e.W, (q)this.b, (String)this.c);
        }
        if (this.a == null) {
            this.a = com.com.bytedance.overseas.sdk.a.d.a((Context)this.e.V, (q)this.b, (String)this.c);
        }
    }

    public void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.d();
    }

    public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int n2, int n3, int n4, a a2) {
        if (this.a != null) {
            int n5 = view.getId();
            if (n5 == i.e) {
                a2.a("click_play_star_level", null);
                return;
            }
            if (n5 == i.d) {
                a2.a("click_play_star_nums", null);
                return;
            }
            if (n5 == i.c) {
                a2.a("click_play_source", null);
                return;
            }
            if (n5 == i.b) {
                a2.a("click_play_logo", null);
                return;
            }
        } else {
            a2.a(view, f2, f3, f4, f5, sparseArray, n2, n3, n4);
        }
    }

    public void b() {
        c c2 = this.a;
        if (c2 != null) {
            c2.d();
        }
    }

    public c c() {
        return this.a;
    }

    public static interface a {
        public void a(View var1, float var2, float var3, float var4, float var5, SparseArray<c.a> var6, int var7, int var8, int var9);

        public void a(String var1, JSONObject var2);
    }

}

