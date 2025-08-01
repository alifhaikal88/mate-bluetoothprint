/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  android.view.View
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.core;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.g;

public class i {
    private final g a;
    private final f b;
    private final View c;

    public void a(int n2, m m2) {
        if (n2 != -1) {
            if (m2 == null) {
                return;
            }
            float f2 = m2.a;
            float f3 = m2.b;
            float f4 = m2.c;
            float f5 = m2.d;
            SparseArray<c.a> sparseArray = m2.n;
            if (n2 != 1) {
                if (n2 != 2) {
                    return;
                }
                f f6 = this.b;
                if (f6 != null) {
                    f6.a(m2);
                    this.b.a(this.c, f2, f3, f4, f5, sparseArray, true);
                    return;
                }
            } else {
                g g2 = this.a;
                if (g2 != null) {
                    g2.a(m2);
                    this.a.a(this.c, f2, f3, f4, f5, sparseArray, true);
                }
            }
        }
    }
}

