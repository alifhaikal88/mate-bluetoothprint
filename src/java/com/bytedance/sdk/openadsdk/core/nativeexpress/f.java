/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.SparseArray
 *  android.view.View
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ad;
import org.json.JSONObject;

public class f
extends a {
    public f(Context context, q q2, String string, int n2) {
        super(context, q2, string, n2);
    }

    protected i a(float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, long l2, long l3, View view, View view2, String string, float f6, int n2, float f7, int n3, JSONObject jSONObject) {
        float f8;
        int n4;
        float f9;
        int n5;
        float f10;
        long l4;
        float f11;
        long l5;
        int[] arrn = ad.a(view);
        if (arrn != null && arrn.length == 2) {
            n5 = arrn[0];
            n4 = arrn[1];
            if (this.s == 0) {
                float f12 = (float)(n5 + ad.b(this.c, f2)) - 0.5f;
                float f13 = (float)(n4 + ad.b(this.c, f3)) - 0.5f;
                float f14 = (float)(n5 + ad.b(this.c, f4)) - 0.5f;
                f11 = (float)(n4 + ad.b(this.c, f5)) - 0.5f;
                f8 = f14;
                f9 = f12;
                f10 = f13;
            } else {
                f9 = f2;
                f10 = f3;
                f8 = f4;
                f11 = f5;
            }
        } else {
            f9 = f2;
            f10 = f3;
            f8 = f4;
            f11 = f5;
            n5 = 0;
            n4 = 0;
        }
        int[] arrn2 = new int[2];
        int[] arrn3 = new int[2];
        if (this.d != null) {
            int n6;
            int n7;
            int n8;
            l5 = this.d.e;
            l4 = this.d.f;
            if (this.s == 0) {
                arrn2[0] = n5 + ad.b(this.c, (float)this.d.g);
                arrn2[1] = n4 + ad.b(this.c, (float)this.d.h);
                n8 = ad.b(this.c, (float)this.d.i);
                n6 = ad.b(this.c, (float)this.d.j);
                n7 = 1;
            } else {
                arrn2[0] = this.d.g;
                int n9 = this.d.h;
                n7 = 1;
                arrn2[n7] = n9;
                n8 = this.d.i;
                n6 = this.d.j;
            }
            arrn3[0] = n8;
            arrn3[n7] = n6;
            if (n8 == 0 && n6 == 0 && view2 != null) {
                arrn2 = ad.a(view2);
                arrn3 = ad.c(view2);
            }
        } else {
            l5 = l2;
            l4 = l3;
        }
        this.s = 0;
        i.a a2 = new i.a().f(f9).e(f10).d(f8).c(f11).b(l5).a(l4).b(arrn).a(arrn2).c(ad.c(view)).d(arrn3).d(this.z).e(this.A).f(this.B);
        int n10 = h.b().a() ? 1 : 2;
        return a2.b(n10).a(sparseArray).a(string).a(f6).c(n2).b(f7).a(n3).a(jSONObject).a();
    }

    public void a(m m2) {
        this.d = m2;
    }
}

