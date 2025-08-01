/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.core.p
 *  com.bytedance.sdk.openadsdk.core.p$a
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.a;

import com.bytedance.sdk.openadsdk.core.model.b;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.utils.aa;

public class a
implements p.a {
    private final p.a a;

    public a(p.a a2) {
        this.a = a2;
    }

    public void a(final int n2, final String string) {
        if (this.a != null) {
            if (aa.e()) {
                this.a.a(n2, string);
                return;
            }
            aa.a((Runnable)new Runnable(){

                public void run() {
                    a.this.a.a(n2, string);
                }
            });
        }
    }

    public void a(final com.bytedance.sdk.openadsdk.core.model.a a2, final b b2) {
        if (this.a != null) {
            if (aa.e()) {
                this.a.a(a2, b2);
                return;
            }
            aa.a((Runnable)new Runnable(){

                public void run() {
                    a.this.a.a(a2, b2);
                }
            });
        }
    }

}

