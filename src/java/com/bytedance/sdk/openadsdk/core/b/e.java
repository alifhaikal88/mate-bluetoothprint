/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.SparseArray
 *  android.view.View
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.b;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;

public abstract class e
extends a {
    public e(Context context, q q2, String string, int n2) {
        super(context, q2, string, n2);
    }

    protected abstract void a(View var1, float var2, float var3, float var4, float var5, SparseArray<c.a> var6, int var7, int var8, int var9, boolean var10);

    @Override
    public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
        if (this.a(view, bl)) {
            this.a(view, f2, f3, f4, f5, sparseArray, this.B, this.z, this.A, bl);
        }
        super.a(view, f2, f3, f4, f5, sparseArray, bl);
    }
}

