/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.MutableContextWrapper
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.util.Log
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.webkit.WebView
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.d;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.g;
import com.bytedance.sdk.component.adexpress.b.h;
import com.bytedance.sdk.component.adexpress.b.i;
import com.bytedance.sdk.component.adexpress.b.k;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.adexpress.c;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.d.e;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.utils.b;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.widget.SSWebView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public abstract class a
implements com.bytedance.sdk.component.adexpress.a,
com.bytedance.sdk.component.adexpress.b.d<SSWebView>,
k,
com.bytedance.sdk.component.adexpress.theme.a {
    protected boolean a;
    protected SSWebView b;
    protected int c = 8;
    protected com.bytedance.sdk.component.adexpress.a.c.b d;
    protected AtomicBoolean e = new AtomicBoolean(false);
    private Context f;
    private String g;
    private JSONObject h;
    private String i;
    private volatile g j;
    private boolean k = false;
    private h l;
    private m m;
    private boolean n;
    private int o;

    public a(Context context, m m2, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        SSWebView sSWebView;
        this.f = context;
        this.m = m2;
        this.g = m2.d();
        themeStatusBroadcastReceiver.a(this);
        if (d.b()) {
            this.n();
            return;
        }
        this.b = sSWebView = e.a().a(this.f, this.g);
        if (sSWebView == null) {
            Log.d((String)"WebViewRender", (String)"initWebView: create WebView");
            if (d.a() != null) {
                this.b = new SSWebView(d.a());
                return;
            }
        } else {
            this.k = true;
            Log.d((String)"WebViewRender", (String)"initWebView: reuse WebView");
        }
    }

    private void a(float f2, float f3) {
        this.m.e().c();
        int n2 = (int)com.bytedance.sdk.component.adexpress.c.e.a(this.f, f2);
        int n3 = (int)com.bytedance.sdk.component.adexpress.c.e.a(this.f, f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.a().getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(n2, n3);
        }
        layoutParams.width = n2;
        layoutParams.height = n3;
        this.a().setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    private void a(n n2, float f2, float f3) {
        boolean bl = this.a;
        if (bl && !this.n) {
            this.a(f2, f3);
            this.a(this.c);
            if (this.j != null) {
                this.j.a((View)this.a(), n2);
                return;
            }
        } else {
            if (!bl) {
                e.a().c(this.b);
                return;
            }
            this.c(n2.j());
        }
    }

    private void c(int n2) {
        if (this.j != null) {
            this.j.a(n2);
        }
    }

    private void n() {
        if (this.f != null) {
            SSWebView sSWebView;
            this.b = sSWebView = e.a().a(this.f, this.g);
            if (sSWebView == null) {
                Log.d((String)"WebViewRender", (String)"initWebView: create WebView by act");
                this.b = new SSWebView((Context)new MutableContextWrapper(this.f));
                return;
            }
            this.k = true;
            Log.d((String)"WebViewRender", (String)"initWebView: reuse WebView");
            return;
        }
        if (d.a() != null) {
            Log.d((String)"WebViewRender", (String)"initWebView: create  WebView by global context");
            this.b = new SSWebView((Context)new MutableContextWrapper(d.a()));
        }
    }

    public SSWebView a() {
        return this.b;
    }

    public abstract void a(int var1);

    @Override
    public void a(Activity activity) {
        if (this.o != 0) {
            if (activity == null) {
                return;
            }
            if (activity.hashCode() == this.o) {
                l.b("WebViewRender", "release from activity onDestroy");
                this.d();
                this.l();
            }
        }
    }

    @Override
    public void a(View view, int n2, c c2) {
        h h2 = this.l;
        if (h2 != null) {
            h2.a(view, n2, c2);
        }
    }

    @Override
    public void a(g g2) {
        this.j = g2;
        if (this.a() != null && this.a().getWebView() != null) {
            if (!com.bytedance.sdk.component.adexpress.a.b.a.f()) {
                this.j.a(102);
                return;
            }
            if (TextUtils.isEmpty((CharSequence)this.i)) {
                this.j.a(102);
                return;
            }
            if (this.d == null && !com.bytedance.sdk.component.adexpress.a.b.a.a(this.h)) {
                this.j.a(103);
                return;
            }
            this.m.e().a(this.k);
            if (this.k) {
                try {
                    this.b.m();
                    this.m.e().b();
                    com.bytedance.sdk.component.utils.k.a(this.b.getWebView(), "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();");
                    return;
                }
                catch (Exception exception) {
                    l.b("WebViewRender", "reuse webview load fail ");
                    e.a().c(this.b);
                    this.j.a(102);
                    return;
                }
            }
            SSWebView sSWebView = this.a();
            sSWebView.m();
            this.m.e().b();
            sSWebView.a_(this.i);
            return;
        }
        this.j.a(102);
    }

    public void a(h h2) {
        this.l = h2;
    }

    @Override
    public void a(final n n2) {
        if (n2 == null) {
            if (this.j != null) {
                this.j.a(105);
            }
            return;
        }
        boolean bl = n2.c();
        final float f2 = (float)n2.d();
        final float f3 = (float)n2.e();
        if (!(f2 <= 0.0f) && !(f3 <= 0.0f)) {
            this.a = bl;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.a(n2, f2, f3);
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable(){

                public void run() {
                    a.this.a(n2, f2, f3);
                }
            });
            return;
        }
        if (this.j != null) {
            this.j.a(105);
        }
    }

    public void a(String string2) {
        this.i = string2;
    }

    public void a(JSONObject jSONObject) {
        this.h = jSONObject;
    }

    public void a(boolean bl) {
        this.n = bl;
    }

    public SSWebView b() {
        return this.a();
    }

    @Override
    public int c() {
        return 0;
    }

    public void d() {
        if (this.e.get()) {
            return;
        }
        this.e.set(true);
        this.g();
        if (this.b.getParent() != null) {
            ((ViewGroup)this.b.getParent()).removeView((View)this.b);
        }
        if (this.a) {
            e.a().a(this.b);
            return;
        }
        e.a().c(this.b);
    }

    @Override
    public /* synthetic */ View e() {
        return this.b();
    }

    public void f() {
        if (this.a() == null) {
            return;
        }
        try {
            this.a().getWebView().resumeTimers();
        }
        catch (Exception exception) {}
    }

    public abstract void g();

    public void h() {
    }

    public void i() {
    }

    public void j() {
        this.k();
        Activity activity = b.a((View)this.b);
        if (activity != null) {
            this.o = activity.hashCode();
        }
    }

    protected void k() {
    }

    protected void l() {
    }

    public m m() {
        return this.m;
    }

}

