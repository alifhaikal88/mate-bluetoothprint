/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewTreeObserver
 *  android.view.ViewTreeObserver$OnGlobalLayoutListener
 *  android.webkit.ValueCallback
 *  android.webkit.WebView
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Map
 *  java.util.Set
 *  java.util.Timer
 *  java.util.TimerTask
 *  java.util.UUID
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.l;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.l.b;
import com.bytedance.sdk.openadsdk.l.c;
import com.bytedance.sdk.openadsdk.l.d;
import com.bytedance.sdk.openadsdk.l.e;
import com.bytedance.sdk.openadsdk.l.f;
import com.bytedance.sdk.openadsdk.l.h;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import org.json.JSONObject;

public class g {
    private WeakReference<View> A;
    private e B;
    private com.bytedance.sdk.openadsdk.l.a C;
    private c D;
    private int E = 0;
    private int F = 0;
    private JSONObject G = new JSONObject();
    private String H;
    private String I;
    private String J;
    private Map<String, String> K = new HashMap();
    private JSONObject L;
    private String M;
    private JSONObject N;
    private float O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private int W;
    private int X;
    private int Y;
    private String Z;
    private final Handler a = new Handler(Looper.getMainLooper());
    private boolean aa;
    private boolean ab;
    private boolean ac;
    private boolean ad;
    private String ae;
    private String af;
    private boolean ag = false;
    private ViewTreeObserver.OnGlobalLayoutListener ah = new ViewTreeObserver.OnGlobalLayoutListener(){

        public void onGlobalLayout() {
            View view;
            block3 : {
                try {
                    view = (View)g.this.A.get();
                    if (view != null) break block3;
                    return;
                }
                catch (Throwable throwable) {
                    f.a("PlayablePlugin", "onSizeChanged error", throwable);
                    return;
                }
            }
            g.this.b(view);
        }
    };
    private Runnable b;
    private Runnable c;
    private Timer d = new Timer();
    private TimerTask e;
    private b f;
    private boolean g = true;
    private Set<String> h = new HashSet((Collection)Arrays.asList((Object[])new String[]{"adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"}));
    private String i = null;
    private String j = "embeded_ad";
    private boolean k = true;
    private boolean l = true;
    private boolean m = true;
    private long n = 10L;
    private long o = 10L;
    private long p = 0L;
    private long q = 0L;
    private long r = -1L;
    private long s = -1L;
    private long t = -1L;
    private long u = -1L;
    private int v = 0;
    private int w = 0;
    private a x = a.a;
    private Context y;
    private WebView z;

    private g(Context context, WebView webView, c c2, com.bytedance.sdk.openadsdk.l.a a2) {
        this.z = webView;
        h.a(webView);
        this.a((View)webView);
        this.a(context, c2, a2);
        this.x();
    }

    public static g a(Context context, WebView webView, c c2, com.bytedance.sdk.openadsdk.l.a a2) {
        if (webView != null && c2 != null && a2 != null) {
            return new g(context, webView, c2, a2);
        }
        return null;
    }

    private void a(Context context, c c2, com.bytedance.sdk.openadsdk.l.a a2) {
        this.i = UUID.randomUUID().toString();
        this.y = context;
        this.B = new e(this);
        this.C = a2;
        this.D = c2;
    }

    private String b(String string2, String string3) {
        return String.format((String)"rubeex://playable-lynx?accessKey=%1s&groupId=%2s&cardId=main", (Object[])new Object[]{string2, string3});
    }

    private void b(int n2, String string2) {
        if (this.C != null && this.y()) {
            this.C.a(n2, string2);
        }
    }

    private void b(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.E == view.getWidth() && this.F == view.getHeight()) {
                return;
            }
            this.E = view.getWidth();
            this.F = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.E);
            jSONObject.put("height", this.F);
            this.a("resize", jSONObject);
            this.G = jSONObject;
            return;
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "resetViewDataJsonByView error", throwable);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(String string2, JSONObject jSONObject) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("playable_event", (Object)string2);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.ab);
            jSONObject.put("playable_session_id", (Object)this.i);
            a a2 = this.x;
            a a3 = a.a;
            if (a2 == a3) {
                jSONObject.put("playable_url", (Object)this.M);
            } else {
                jSONObject.put("playable_url", (Object)this.b(this.ae, this.af));
            }
            jSONObject.put("playable_is_prerender", this.ad);
            jSONObject.put("playable_render_type", this.x.ordinal());
            jSONObject.put("playable_sdk_version", (Object)"5.2.2");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_extra_data", (Object)jSONObject);
            jSONObject2.put("tag", (Object)this.j);
            jSONObject2.put("nt", 4);
            jSONObject2.put("category", (Object)"umeng");
            jSONObject2.put("is_ad_event", (Object)"1");
            jSONObject2.put("refer", (Object)"playable");
            jSONObject2.put("value", this.L.opt("cid"));
            jSONObject2.put("log_extra", this.L.opt("log_extra"));
            if (this.C != null) {
                a a4 = this.x;
                a a5 = a.a;
                if (a4 == a5 && this.y()) {
                    f.a("PlayablePlugin", "reportEvent by ActionProxy");
                    this.C.a("playable_track", jSONObject2);
                    this.C.a(jSONObject);
                    return;
                }
                if (this.x != a.a) {
                    f.a("PlayablePlugin", "reportEvent by ActionProxy");
                    this.C.a("playable_track", jSONObject2);
                    this.C.a(jSONObject);
                    return;
                }
                f.a("PlayablePlugin", "reportEvent error no not playable url");
                return;
            }
            f.a("PlayablePlugin", "reportEvent error no impl");
            return;
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "reportEvent error", throwable);
            return;
        }
    }

    static /* synthetic */ int h(g g2) {
        int n2 = g2.v;
        g2.v = n2 + 1;
        return n2;
    }

    static /* synthetic */ int i(g g2) {
        int n2 = g2.w;
        g2.w = n2 + 1;
        return n2;
    }

    private void x() {
        this.f = new b(this);
        this.b = new Runnable(){

            public void run() {
                if (g.this.l) {
                    g.this.l = false;
                    g.this.a.removeCallbacks(g.this.c);
                    g.this.a(2, "ContainerLoadTimeOut");
                }
            }
        };
        this.c = new Runnable(){

            public void run() {
                if (g.this.l) {
                    g.this.l = false;
                    g.this.a.removeCallbacks(g.this.b);
                    g.this.a(3, "JSSDKLoadTimeOut");
                }
            }
        };
        this.e = new TimerTask(){

            public void run() {
                g.this.a.post(new Runnable(){

                    public void run() {
                        if (Build.VERSION.SDK_INT >= 19 && g.this.z != null) {
                            g.this.z.evaluateJavascript("javascript:playable_callJS()", (ValueCallback)new ValueCallback<String>(){

                                public void a(String string2) {
                                    if (g.this.f != null) {
                                        g.this.f.a(System.currentTimeMillis());
                                    }
                                }

                                public /* synthetic */ void onReceiveValue(Object object) {
                                    this.a((String)object);
                                }
                            });
                        }
                    }

                });
            }

        };
    }

    private boolean y() {
        String string2 = this.M;
        return string2 != null && (string2.contains((CharSequence)"/union-fe/playable/") || this.M.contains((CharSequence)"/union-fe-sg/playable/") || this.M.contains((CharSequence)"/union-fe-i18n/playable/"));
    }

    public Context a() {
        return this.y;
    }

    public g a(String string2) {
        this.H = string2;
        return this;
    }

    public g a(String string2, String string3) {
        this.K.put((Object)string2, (Object)string3);
        return this;
    }

    public g a(JSONObject jSONObject) {
        this.L = jSONObject;
        return this;
    }

    public g a(boolean bl) {
        this.aa = bl;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.aa);
            this.a("volumeChange", jSONObject);
            return this;
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "setIsMute error", throwable);
            return this;
        }
    }

    protected void a(int n2, String string2) {
        this.b(n2, string2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", n2);
            jSONObject.put("playable_msg", (Object)string2);
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "reportRenderFatal error", throwable);
        }
        this.d("PL_sdk_global_faild", jSONObject);
    }

    public void a(int n2, String string2, String string3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorCode", n2);
            jSONObject.put("description", (Object)string2);
            jSONObject.put("failingUrl", (Object)string3);
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "onWebReceivedError error", throwable);
        }
        this.d("PL_sdk_html_load_error", jSONObject);
        if (this.l) {
            this.l = false;
            this.a.removeCallbacks(this.b);
            this.a.removeCallbacks(this.c);
            this.a(1, "ContainerLoadFail");
        }
    }

    public void a(View view) {
        if (view == null) {
            return;
        }
        try {
            this.A = new WeakReference((Object)view);
            this.b(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.ah);
            return;
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "setViewForScreenSize error", throwable);
            return;
        }
    }

    public void a(String string2, JSONObject jSONObject) {
        c c2;
        if (f.a()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CALL JS [");
            stringBuilder.append(string2);
            stringBuilder.append("] ");
            String string3 = jSONObject != null ? jSONObject.toString() : "";
            stringBuilder.append(string3);
            f.a("PlayablePlugin", stringBuilder.toString());
        }
        if ((c2 = this.D) != null) {
            c2.a(string2, jSONObject);
        }
    }

    public void a(boolean bl, String string2, int n2) {
        if (bl) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errorCode", n2);
                jSONObject.put("failingUrl", (Object)string2);
            }
            catch (Throwable throwable) {
                f.a("PlayablePlugin", "onWebReceivedHttpError error", throwable);
            }
            this.d("PL_sdk_html_load_error", jSONObject);
            if (this.l) {
                this.l = false;
                this.a.removeCallbacks(this.b);
                this.a.removeCallbacks(this.c);
                this.a(1, "ContainerLoadFail");
            }
        }
    }

    public g b(String string2) {
        this.I = string2;
        return this;
    }

    public g b(boolean bl) {
        if (this.ab == bl) {
            return this;
        }
        this.ab = bl;
        String string2 = bl ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false";
        this.d(string2, null);
        if (this.s == -1L && this.ab) {
            this.s = System.currentTimeMillis();
            this.d("PL_sdk_page_show", null);
        }
        if (this.ab) {
            this.r = System.currentTimeMillis();
        } else if (this.r != -1L) {
            long l2 = System.currentTimeMillis() - this.r;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("playable show time +");
            stringBuilder.append(l2);
            f.a("PlayablePlugin", stringBuilder.toString());
            this.p = l2 + this.p;
            this.r = -1L;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", this.ab);
            this.a("viewableChange", jSONObject);
            return this;
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "setViewable error", throwable);
            return this;
        }
    }

    public Map<String, String> b() {
        return this.K;
    }

    protected void b(String string2, JSONObject jSONObject) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        this.d(string2, jSONObject);
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject != null && !jSONObject.optBoolean("success", true) && this.l) {
            this.l = false;
            this.a.removeCallbacks(this.b);
            this.a.removeCallbacks(this.c);
            this.a(4, "CaseRenderFail");
        }
    }

    public g c(String string2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_style", (Object)string2);
            this.N = jSONObject;
            return this;
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "setPlayableStyle error", throwable);
            return this;
        }
    }

    public g c(boolean bl) {
        this.ac = bl;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.ac);
            this.a("change_playable_click", jSONObject);
            return this;
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "setPlayableClick error", throwable);
            return this;
        }
    }

    public JSONObject c() {
        return this.N;
    }

    public JSONObject c(String string2, JSONObject jSONObject) {
        long l2 = System.currentTimeMillis();
        boolean bl = f.a();
        String string3 = "";
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PlayablePlugin JSB-REQ [");
            stringBuilder.append(string2);
            stringBuilder.append("] ");
            String string4 = jSONObject != null ? jSONObject.toString() : string3;
            stringBuilder.append(string4);
            f.a("PlayablePlugin", stringBuilder.toString());
        }
        JSONObject jSONObject2 = this.B.a(string2, jSONObject);
        if (f.a()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PlayablePlugin JSB-RSP [");
            stringBuilder.append(string2);
            stringBuilder.append("] time:");
            stringBuilder.append(System.currentTimeMillis() - l2);
            stringBuilder.append(" ");
            if (jSONObject2 != null) {
                string3 = jSONObject2.toString();
            }
            stringBuilder.append(string3);
            f.a("PlayablePlugin", stringBuilder.toString());
        }
        return jSONObject2;
    }

    protected void c(JSONObject jSONObject) {
        this.C.d(jSONObject);
    }

    public g d(String string2) {
        this.J = string2;
        return this;
    }

    public String d() {
        return this.I;
    }

    protected void d(JSONObject jSONObject) {
        this.C.e(jSONObject);
    }

    public g e(String string2) {
        this.Z = string2;
        return this;
    }

    public String e() {
        return this.H;
    }

    protected void e(JSONObject jSONObject) {
        this.C.f(jSONObject);
    }

    /*
     * Exception decompiling
     */
    public g f(String var1) {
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

    public String f() {
        return this.J;
    }

    public String g() {
        return this.Z;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(String string2) {
        JSONObject jSONObject = new JSONObject();
        try {
            this.t = System.currentTimeMillis();
            jSONObject.put("playable_full_url", (Object)string2);
            long l2 = 0L;
            long l3 = this.s;
            if (l3 != -1L) {
                l2 = this.t - l3;
            }
            jSONObject.put("playable_page_show_duration", l2);
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "reportUrlLoadStart error", throwable);
        }
        this.d("PL_sdk_html_load_start", jSONObject);
        if (this.k && this.x == a.a) {
            this.a.postDelayed(this.b, 1000L * this.n);
            this.a.postDelayed(this.c, 1000L * this.o);
            this.k = false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(String string2) {
        JSONObject jSONObject = new JSONObject();
        try {
            this.u = System.currentTimeMillis();
            jSONObject.put("playable_full_url", (Object)string2);
            long l2 = 0L;
            long l3 = this.t;
            if (l3 != -1L) {
                l2 = this.u - l3;
            }
            jSONObject.put("playable_html_load_start_duration", l2);
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "reportUrlLoadFinish error", throwable);
        }
        this.d("PL_sdk_html_load_finish", jSONObject);
        this.a.removeCallbacks(this.b);
        if (Build.VERSION.SDK_INT >= 19 && this.g) {
            this.g = false;
            this.z.evaluateJavascript(this.w(), (ValueCallback)new ValueCallback<String>(){

                public void a(String string2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("load inject js=");
                    stringBuilder.append(string2);
                    f.a("Playable_CrashMonitor", stringBuilder.toString());
                }

                public /* synthetic */ void onReceiveValue(Object object) {
                    this.a((String)object);
                }
            });
        }
        try {
            if (this.x != a.a) return;
            if (!this.m) return;
            b b2 = this.f;
            if (b2 == null) return;
            this.m = false;
            b2.a(System.currentTimeMillis());
            this.d.schedule(this.e, 0L, 1500L);
            this.f.a(1000);
            return;
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "crashMonitor error", throwable);
        }
    }

    public boolean h() {
        return this.aa;
    }

    public void i(String string2) {
        this.a.post(new Runnable(){

            public void run() {
                g.h(g.this);
            }
        });
    }

    public boolean i() {
        return this.ab;
    }

    public Set<String> j() {
        return this.B.a();
    }

    public void j(String string2) {
        this.a.post(new Runnable(){

            public void run() {
                g.i(g.this);
            }
        });
    }

    public d k() {
        return this.C.a();
    }

    public com.bytedance.sdk.openadsdk.l.a l() {
        return this.C;
    }

    public JSONObject m() {
        return this.G;
    }

    public JSONObject n() {
        return this.L;
    }

    public JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", (double)this.O);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.P);
            jSONObject2.put("height", this.Q);
            jSONObject.put("screen", (Object)jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.S);
            jSONObject3.put("y", this.R);
            jSONObject3.put("width", this.T);
            jSONObject3.put("height", this.U);
            jSONObject.put("webview", (Object)jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.W);
            jSONObject4.put("y", this.V);
            jSONObject4.put("width", this.X);
            jSONObject4.put("height", this.Y);
            jSONObject.put("visible", (Object)jSONObject4);
            return jSONObject;
        }
        catch (Throwable throwable) {
            f.a("PlayablePlugin", "getViewport error", throwable);
            return jSONObject;
        }
    }

    public void p() {
        this.C.b();
    }

    public void q() {
    }

    public void r() {
    }

    public void s() {
        this.a.removeCallbacks(this.b);
        this.a.removeCallbacks(this.c);
    }

    public void t() {
        f.a("Playable_CrashMonitor", "-- Detected that the page is stuck for more than 2s and needs to be reported");
        this.d("PL_sdk_page_stuck", null);
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
        }
    }

    public void u() {
        this.O = 0.0f;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
    }

    /*
     * Exception decompiling
     */
    public void v() {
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

    public String w() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        private static final /* synthetic */ a[] c;

        static {
            a a2;
            a a3;
            a = a3 = new a();
            b = a2 = new a();
            c = new a[]{a3, a2};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])c.clone();
        }
    }

}

