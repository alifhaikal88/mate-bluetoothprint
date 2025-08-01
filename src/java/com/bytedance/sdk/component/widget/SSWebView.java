/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.graphics.Paint
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.webkit.DownloadListener
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.WebChromeClient
 *  android.webkit.WebSettings
 *  android.webkit.WebSettings$LayoutAlgorithm
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.AbsListView
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.HorizontalScrollView
 *  android.widget.ScrollView
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.t;
import com.bytedance.sdk.component.widget.PangleWebView;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class SSWebView
extends FrameLayout {
    private static c x;
    private com.bytedance.sdk.component.widget.b.a a;
    private String b;
    private JSONObject c;
    private boolean d;
    private float e = 0.0f;
    private float f = 0.0f;
    private long g = 0L;
    private long h = 0L;
    private long i = 0L;
    private boolean j = false;
    private volatile WebView k;
    private float l = 20.0f;
    private float m;
    private float n = 50.0f;
    private int o;
    private b p;
    private t q;
    private AttributeSet r;
    private Context s;
    private AtomicBoolean t = new AtomicBoolean();
    private AtomicBoolean u = new AtomicBoolean();
    private AtomicBoolean v = new AtomicBoolean();
    private d w;
    private long y;
    private long z;

    public SSWebView(Context context) {
        this(SSWebView.a(context), false);
    }

    public SSWebView(Context context, boolean bl) {
        super(SSWebView.a(context));
        this.s = context;
        if (bl) {
            return;
        }
        try {
            this.k = this.a(null, 0);
            this.b();
        }
        catch (Throwable throwable) {}
        this.b(SSWebView.a(context));
    }

    private static Context a(Context context) {
        if (Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT < 23) {
            context = context.createConfigurationContext(new Configuration());
        }
        return context;
    }

    private WebView a(AttributeSet attributeSet, int n2) {
        c c2 = x;
        if (c2 != null) {
            return c2.createWebView(this.getContext(), attributeSet, n2);
        }
        if (attributeSet == null) {
            return new WebView(SSWebView.a(this.s));
        }
        return new WebView(SSWebView.a(this.s), attributeSet);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(MotionEvent motionEvent) {
        if (!this.d) return;
        if (this.a == null) return;
        if (this.b == null) {
            if (this.c == null) return;
        }
        if (motionEvent == null) {
            return;
        }
        try {
            int n2 = motionEvent.getAction();
            if (n2 == 0) {
                this.e = motionEvent.getRawX();
                this.f = motionEvent.getRawY();
                this.g = System.currentTimeMillis();
                this.c = new JSONObject();
                if (this.k == null) return;
                this.y = this.g;
                return;
            }
            if (n2 != 1 && n2 != 3) {
                return;
            }
            this.c.put("start_x", (Object)String.valueOf((float)this.e));
            this.c.put("start_y", (Object)String.valueOf((float)this.f));
            this.c.put("offset_x", (Object)String.valueOf((float)(motionEvent.getRawX() - this.e)));
            this.c.put("offset_y", (Object)String.valueOf((float)(motionEvent.getRawY() - this.f)));
            this.c.put("url", (Object)String.valueOf((Object)this.getUrl()));
            this.c.put("tag", (Object)"");
            this.h = System.currentTimeMillis();
            if (this.k != null) {
                this.z = this.h;
            }
            this.c.put("down_time", this.g);
            this.c.put("up_time", this.h);
            if (com.bytedance.sdk.component.widget.a.a.a().b() == null) return;
            long l2 = this.i;
            long l3 = this.g;
            if (l2 == l3) return;
            this.i = l3;
            com.bytedance.sdk.component.widget.a.a.a().b().a(this.a, this.b, "in_web_click", this.c, this.h - this.g);
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    private void b(Context context) {
        SSWebView.c(context);
        this.p();
        this.o();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean b(View view) {
        try {
            boolean bl;
            Class class_ = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (class_ != null && (bl = class_.isInstance((Object)view))) {
                return true;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        try {
            boolean bl;
            Class class_ = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (class_ == null || !(bl = class_.isInstance((Object)view))) return false;
            return true;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private static void c(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean c(View view) {
        try {
            boolean bl;
            Class class_ = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (class_ != null && (bl = class_.isInstance((Object)view))) {
                return true;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        try {
            boolean bl;
            Class class_ = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (class_ == null || !(bl = class_.isInstance((Object)view))) return false;
            return true;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return false;
    }

    private void o() {
        if (this.k == null) {
            return;
        }
        try {
            this.k.removeJavascriptInterface("searchBoxJavaBridge_");
            this.k.removeJavascriptInterface("accessibility");
            this.k.removeJavascriptInterface("accessibilityTraversal");
        }
        catch (Throwable throwable) {}
    }

    /*
     * Exception decompiling
     */
    private void p() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private void q() {
        if (this.q == null) {
            this.v.set(false);
            this.q = new t(this.getContext());
        }
        this.q.a(this.l);
        this.q.c(this.m);
        this.q.b(this.n);
        this.q.a(this.o);
        this.q.a(new t.a(){});
        this.v.set(true);
        this.q.a();
    }

    public static void setDataDirectorySuffix(String string) {
        if (Build.VERSION.SDK_INT >= 28) {
            WebView.setDataDirectorySuffix((String)string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void setJavaScriptEnabled(String string) {
        try {
            if (TextUtils.isEmpty((CharSequence)string)) {
                return;
            }
            WebSettings webSettings = this.k.getSettings();
            if (webSettings == null) {
                return;
            }
            boolean bl = !Uri.parse((String)string).getScheme().equals((Object)"file");
            webSettings.setJavaScriptEnabled(bl);
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public static void setWebViewProvider(c c2) {
        x = c2;
    }

    protected ViewParent a(View view) {
        ViewParent viewParent = view.getParent();
        if (!(viewParent instanceof AbsListView) && !(viewParent instanceof ScrollView)) {
            View view2;
            if (viewParent instanceof HorizontalScrollView) {
                return viewParent;
            }
            if (viewParent instanceof View && !SSWebView.b(view2 = (View)viewParent)) {
                if (SSWebView.c(view2)) {
                    return viewParent;
                }
                viewParent = this.a(view2);
            }
        }
        return viewParent;
    }

    public void a(Object object, String string) {
        try {
            this.k.addJavascriptInterface(object, string);
        }
        catch (Throwable throwable) {}
    }

    public void a(String string, String string2, String string3, String string4, String string5) {
        try {
            this.setJavaScriptEnabled(string);
            this.k.loadDataWithBaseURL(string, string2, string3, string4, string5);
        }
        catch (Throwable throwable) {}
    }

    public void a(String string, Map<String, String> map) {
        try {
            this.setJavaScriptEnabled(string);
            this.k.loadUrl(string, map);
        }
        catch (Throwable throwable) {}
    }

    public void a(boolean bl) {
        try {
            this.k.clearCache(bl);
        }
        catch (Throwable throwable) {}
    }

    public void a_(String string) {
        try {
            this.setJavaScriptEnabled(string);
            this.k.loadUrl(string);
        }
        catch (Throwable throwable) {}
    }

    public void b() {
        if (this.k != null) {
            this.removeAllViews();
            this.setBackground(null);
            try {
                this.k.setId(520093704);
            }
            catch (Throwable throwable) {}
            this.addView((View)this.k, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void b_(String string) {
        try {
            this.k.removeJavascriptInterface(string);
        }
        catch (Throwable throwable) {}
    }

    public void c() {
        try {
            this.k.stopLoading();
        }
        catch (Throwable throwable) {}
    }

    public void c_() {
        try {
            this.k = this.a(this.r, 0);
            this.b();
            this.b(SSWebView.a(this.s));
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("initWebview: ");
            stringBuilder.append(throwable.getMessage());
            l.e("SSWebView.TAG", stringBuilder.toString());
            return;
        }
    }

    public void computeScroll() {
        if (this.k == null) {
            return;
        }
        try {
            this.k.computeScroll();
        }
        catch (Throwable throwable) {}
    }

    public void d() {
        try {
            this.k.reload();
        }
        catch (Throwable throwable) {}
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        d d2 = this.w;
        if (d2 != null) {
            d2.a(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean e() {
        if (this.k == null) {
            return false;
        }
        try {
            boolean bl = this.k.canGoBack();
            return bl;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public void f() {
        try {
            this.k.goBack();
        }
        catch (Throwable throwable) {}
    }

    public boolean g() {
        if (this.k == null) {
            return false;
        }
        try {
            boolean bl = this.k.canGoForward();
            return bl;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public int getContentHeight() {
        if (this.k == null) {
            return 0;
        }
        try {
            int n2 = this.k.getContentHeight();
            return n2;
        }
        catch (Throwable throwable) {
            return 1;
        }
    }

    public long getLandingPageClickBegin() {
        return this.y;
    }

    public long getLandingPageClickEnd() {
        return this.z;
    }

    public com.bytedance.sdk.component.widget.b.a getMaterialMeta() {
        return this.a;
    }

    public String getOriginalUrl() {
        String string;
        block5 : {
            String string2;
            if (this.k == null) {
                return null;
            }
            try {
                string = this.k.getOriginalUrl();
                if (string == null) break block5;
            }
            catch (Throwable throwable) {
                return null;
            }
            if (!string.startsWith("data:text/html") || (string2 = this.k.getUrl()) == null) break block5;
            boolean bl = string2.startsWith("file://");
            if (!bl) break block5;
            string = string2;
        }
        return string;
    }

    public int getProgress() {
        if (this.k == null) {
            return 0;
        }
        try {
            int n2 = this.k.getProgress();
            return n2;
        }
        catch (Throwable throwable) {
            return 100;
        }
    }

    public String getTag() {
        return this.b;
    }

    public String getUrl() {
        if (this.k == null) {
            return null;
        }
        try {
            String string = this.k.getUrl();
            return string;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    public String getUserAgentString() {
        if (this.k == null) {
            return "";
        }
        try {
            String string = this.k.getSettings().getUserAgentString();
            return string;
        }
        catch (Throwable throwable) {
            return "";
        }
    }

    public WebView getWebView() {
        return this.k;
    }

    public void h() {
        try {
            this.k.goForward();
        }
        catch (Throwable throwable) {}
    }

    public boolean hasOverlappingRendering() {
        return false;
    }

    public void i() {
        if (this.k != null) {
            this.k.onResume();
        }
    }

    public void j() {
        try {
            this.k.clearHistory();
        }
        catch (Throwable throwable) {}
    }

    /*
     * Exception decompiling
     */
    public void k() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void l() {
        if (this.k == null) {
            return;
        }
        try {
            this.k.destroy();
        }
        catch (Throwable throwable) {}
    }

    public void m() {
        try {
            this.k.clearView();
        }
        catch (Throwable throwable) {}
    }

    public void n() {
        try {
            this.k.pauseTimers();
        }
        catch (Throwable throwable) {}
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.t.set(true);
        if (this.u.get() && !this.v.get()) {
            this.q();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.t.set(false);
        t t2 = this.q;
        if (t2 != null) {
            t2.b();
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean bl;
        block3 : {
            ViewParent viewParent;
            try {
                this.a(motionEvent);
                bl = super.onInterceptTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() != 2 && motionEvent.getActionMasked() != 0 || !this.j || (viewParent = this.a((View)this)) == null) break block3;
            }
            catch (Throwable throwable) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            viewParent.requestDisallowInterceptTouchEvent(true);
        }
        return bl;
    }

    public void onWindowFocusChanged(boolean bl) {
        t t2 = this.q;
        if (t2 != null) {
            if (bl) {
                t2.a();
                return;
            }
            t2.b();
        }
    }

    public void removeAllViews() {
        try {
            this.k.removeAllViews();
        }
        catch (Throwable throwable) {}
    }

    public void setAllowFileAccess(boolean bl) {
        try {
            this.k.getSettings().setAllowFileAccess(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setAlpha(float f2) {
        try {
            super.setAlpha(f2);
            this.k.setAlpha(f2);
        }
        catch (Throwable throwable) {}
    }

    public void setAppCacheEnabled(boolean bl) {
        try {
            this.k.getSettings().setAppCacheEnabled(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setBackgroundColor(int n2) {
        try {
            this.k.setBackgroundColor(n2);
        }
        catch (Throwable throwable) {}
    }

    public void setBuiltInZoomControls(boolean bl) {
        try {
            this.k.getSettings().setBuiltInZoomControls(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setCacheMode(int n2) {
        try {
            this.k.getSettings().setCacheMode(n2);
        }
        catch (Throwable throwable) {}
    }

    public void setCalculationMethod(int n2) {
        this.o = n2;
    }

    public void setDatabaseEnabled(boolean bl) {
        try {
            this.k.getSettings().setDatabaseEnabled(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setDeepShakeValue(float f2) {
        this.m = f2;
    }

    public void setDefaultFontSize(int n2) {
        try {
            this.k.getSettings().setDefaultFontSize(n2);
        }
        catch (Throwable throwable) {}
    }

    public void setDefaultTextEncodingName(String string) {
        try {
            this.k.getSettings().setDefaultTextEncodingName(string);
        }
        catch (Throwable throwable) {}
    }

    public void setDisplayZoomControls(boolean bl) {
        try {
            this.k.getSettings().setDisplayZoomControls(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setDomStorageEnabled(boolean bl) {
        try {
            this.k.getSettings().setDomStorageEnabled(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            this.k.setDownloadListener(downloadListener);
        }
        catch (Throwable throwable) {}
    }

    public void setIsPreventTouchEvent(boolean bl) {
        this.j = bl;
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean bl) {
        try {
            this.k.getSettings().setJavaScriptCanOpenWindowsAutomatically(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setJavaScriptEnabled(boolean bl) {
        try {
            this.k.getSettings().setJavaScriptEnabled(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setLandingPage(boolean bl) {
        this.d = bl;
    }

    public void setLandingPageClickBegin(long l2) {
        this.y = l2;
    }

    public void setLandingPageClickEnd(long l2) {
        this.z = l2;
    }

    public void setLayerType(int n2, Paint paint) {
        try {
            this.k.setLayerType(n2, paint);
        }
        catch (Throwable throwable) {}
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        try {
            this.k.getSettings().setLayoutAlgorithm(layoutAlgorithm);
        }
        catch (Throwable throwable) {}
    }

    public void setLoadWithOverviewMode(boolean bl) {
        try {
            this.k.getSettings().setLoadWithOverviewMode(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setMaterialMeta(com.bytedance.sdk.component.widget.b.a a2) {
        this.a = a2;
    }

    /*
     * Exception decompiling
     */
    public void setMixedContentMode(int var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void setNetworkAvailable(boolean bl) {
        try {
            this.k.setNetworkAvailable(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setOnShakeListener(b b2) {
        this.p = b2;
    }

    public void setOverScrollMode(int n2) {
        try {
            this.k.setOverScrollMode(n2);
            super.setOverScrollMode(n2);
        }
        catch (Throwable throwable) {}
    }

    public void setRecycler(boolean bl) {
        if (this.k != null && this.k instanceof PangleWebView) {
            ((PangleWebView)this.k).setRecycler(bl);
        }
    }

    public void setShakeValue(float f2) {
        this.l = f2;
    }

    public void setSupportZoom(boolean bl) {
        try {
            this.k.getSettings().setSupportZoom(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setTag(String string) {
        this.b = string;
    }

    public void setTouchStateListener(d d2) {
        this.w = d2;
    }

    public void setUseWideViewPort(boolean bl) {
        try {
            this.k.getSettings().setUseWideViewPort(bl);
        }
        catch (Throwable throwable) {}
    }

    public void setUserAgentString(String string) {
        try {
            this.k.getSettings().setUserAgentString(string);
        }
        catch (Throwable throwable) {}
    }

    public void setVisibility(int n2) {
        try {
            super.setVisibility(n2);
            this.k.setVisibility(n2);
        }
        catch (Throwable throwable) {}
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            this.k.setWebChromeClient(webChromeClient);
        }
        catch (Throwable throwable) {}
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            if (webViewClient instanceof d) {
                this.setTouchStateListener((d)webViewClient);
            } else {
                this.setTouchStateListener(null);
            }
            if (webViewClient == null) {
                webViewClient = new a();
            }
            this.k.setWebViewClient(webViewClient);
            return;
        }
        catch (Throwable throwable) {}
    }

    public void setWriggleValue(float f2) {
        this.n = f2;
    }

    public static class a
    extends WebViewClient {
        public boolean onRenderProcessGone(final WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (Build.VERSION.SDK_INT < 26) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            if (webView != null) {
                webView.post(new Runnable(){

                    /*
                     * Enabled aggressive block sorting
                     * Enabled unnecessary exception pruning
                     * Enabled aggressive exception aggregation
                     */
                    public void run() {
                        try {
                            ViewGroup viewGroup = (ViewGroup)webView.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView((View)webView);
                            }
                            webView.destroy();
                            return;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return;
                        }
                    }
                });
            }
            return true;
        }

    }

    public static interface b {
    }

    public static interface c {
        public WebView createWebView(Context var1, AttributeSet var2, int var3);
    }

    public static interface d {
        public void a(boolean var1);
    }

}

