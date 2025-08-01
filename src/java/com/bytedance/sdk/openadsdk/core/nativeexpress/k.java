/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.adexpress.b.i
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.c.e;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.i;
import com.bytedance.sdk.openadsdk.utils.aa;

public class k
implements com.bytedance.sdk.component.adexpress.b.i {
    private final e a;
    private final String b;
    private final q c;
    private final String d;
    private long e;

    public k(e e2, String string, q q2, String string2) {
        this.a = e2;
        this.b = string;
        this.d = string2;
        this.c = q2;
    }

    public void a() {
        this.a.a();
        l.b("ExpressRenderEventMonitor", "start render ");
    }

    public void a(int n2) {
        this.a.a(n2, null);
        i.a(n2, this.b, this.d, this.c);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onWebViewFail() called with: errorCode = [");
        stringBuilder.append(n2);
        stringBuilder.append("]");
        l.b("ExpressRenderEventMonitor", stringBuilder.toString());
    }

    public void a(int n2, int n3, boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onDynamicFail() called with: renderType = [");
        stringBuilder.append(n2);
        stringBuilder.append("], errorCode = [");
        stringBuilder.append(n3);
        stringBuilder.append("], hasNext = [");
        stringBuilder.append(bl);
        stringBuilder.append("]");
        l.b("ExpressRenderEventMonitor", stringBuilder.toString());
        if (!bl) {
            this.a.a(true);
        }
        if (n2 == 3) {
            this.a.b(n3, "dynamic_render2_error");
        } else {
            this.a.b(n3, "dynamic_render_error");
        }
        i.a(n3, this.b, this.d, this.c);
    }

    public void a(boolean bl) {
        this.a.a((int)bl);
        l.b("ExpressRenderEventMonitor", "webview start request");
    }

    public void b() {
        l.b("ExpressRenderEventMonitor", "WebView start load");
    }

    public void b(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onDynamicStart() called with: renderType = [");
        stringBuilder.append(n2);
        stringBuilder.append("]");
        l.b("ExpressRenderEventMonitor", stringBuilder.toString());
        this.e = System.currentTimeMillis();
        if (n2 == 3) {
            this.a.c("dynamic_render2_start");
            return;
        }
        this.a.c("dynamic_render_start");
    }

    public void c() {
        l.b("ExpressRenderEventMonitor", "webview render success");
        this.a.b();
    }

    public void c(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onDynamicParseStart() called with: renderType = [");
        stringBuilder.append(n2);
        stringBuilder.append("]");
        l.b("ExpressRenderEventMonitor", stringBuilder.toString());
        if (n2 == 3) {
            this.a.d("dynamic_sub_analysis2_start");
            return;
        }
        this.a.d("dynamic_sub_analysis_start");
    }

    public void d() {
        l.b("ExpressRenderEventMonitor", "native render start");
        this.a.c();
    }

    public void d(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onDynamicParseEnd() called with: renderType = [");
        stringBuilder.append(n2);
        stringBuilder.append("]");
        l.b("ExpressRenderEventMonitor", stringBuilder.toString());
        if (n2 == 3) {
            this.a.d("dynamic_sub_analysis2_end");
            return;
        }
        this.a.d("dynamic_sub_analysis_end");
    }

    public void e() {
        l.b("ExpressRenderEventMonitor", "native success");
        this.a.a(true);
        this.a.m();
        aa.b((h)new h("native_success"){

            public void run() {
                c.b(k.this.c, k.this.b, "dynamic_backup_render", null);
            }
        }, (int)10);
    }

    public void e(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onDynamicRealRenderStart() called with: renderType = [");
        stringBuilder.append(n2);
        stringBuilder.append("]");
        l.b("ExpressRenderEventMonitor", stringBuilder.toString());
        if (n2 == 3) {
            this.a.d("dynamic_sub_render2_start");
            return;
        }
        this.a.d("dynamic_sub_render_start");
    }

    public void f() {
        l.b("ExpressRenderEventMonitor", "no native render");
        this.a.n();
    }

    public void f(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onDynamicRealRenderEnd() called with: renderType = [");
        stringBuilder.append(n2);
        stringBuilder.append("]");
        l.b("ExpressRenderEventMonitor", stringBuilder.toString());
        if (n2 == 3) {
            this.a.d("dynamic_sub_render2_end");
            return;
        }
        this.a.d("dynamic_sub_render_end");
    }

    public void g() {
        l.b("ExpressRenderEventMonitor", "render fail");
        this.a.o();
    }

    public void g(int n2) {
        String string;
        long l2 = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("dynamic render success render type: ");
        stringBuilder.append(n2);
        stringBuilder.append("; ****cost time(ms): ");
        stringBuilder.append(l2 - this.e);
        stringBuilder.append("****");
        l.b("ExpressRenderEventMonitor", stringBuilder.toString());
        if (n2 == 3) {
            this.a.e("dynamic_render2_success");
            string = "dynamic2_render";
        } else {
            this.a.e("dynamic_render_success");
            string = "dynamic_backup_native_render";
        }
        this.a.a(true);
        aa.b((h)new h("dynamic_success"){

            public void run() {
                c.b(k.this.c, k.this.b, string, null);
            }
        }, (int)10);
    }

    public void h() {
        l.b("ExpressRenderEventMonitor", "render success");
        this.a.b();
    }

    public void i() {
        this.a.k();
        this.a.l();
    }

}

