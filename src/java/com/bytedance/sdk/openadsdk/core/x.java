/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  android.view.View
 *  android.webkit.JavascriptInterface
 *  android.webkit.WebView
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bytedance.JProtect
 *  com.bytedance.sdk.component.a.l
 *  com.bytedance.sdk.component.a.r
 *  com.bytedance.sdk.component.adexpress.b.k
 *  com.bytedance.sdk.component.adexpress.d.b
 *  com.bytedance.sdk.component.f.c.d
 *  com.bytedance.sdk.component.f.c.e
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.k
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.x
 *  com.bytedance.sdk.component.utils.x$a
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity
 *  com.bytedance.sdk.openadsdk.b.c.e
 *  com.bytedance.sdk.openadsdk.common.a
 *  com.bytedance.sdk.openadsdk.core.b.d
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.core.g.b.c$a
 *  com.bytedance.sdk.openadsdk.core.g.b.c$b
 *  com.bytedance.sdk.openadsdk.core.i
 *  com.bytedance.sdk.openadsdk.core.model.j
 *  com.bytedance.sdk.openadsdk.core.model.k
 *  com.bytedance.sdk.openadsdk.core.model.m
 *  com.bytedance.sdk.openadsdk.core.model.p
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.core.model.r
 *  com.bytedance.sdk.openadsdk.core.model.t
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.l
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.video.a.b
 *  com.bytedance.sdk.openadsdk.core.widget.a.a
 *  com.bytedance.sdk.openadsdk.core.widget.b
 *  com.bytedance.sdk.openadsdk.g.b
 *  com.bytedance.sdk.openadsdk.g.c
 *  com.bytedance.sdk.openadsdk.g.d
 *  com.bytedance.sdk.openadsdk.i.a
 *  com.bytedance.sdk.openadsdk.i.b
 *  com.bytedance.sdk.openadsdk.i.c
 *  com.bytedance.sdk.openadsdk.i.d
 *  com.bytedance.sdk.openadsdk.i.e
 *  com.bytedance.sdk.openadsdk.i.f
 *  com.bytedance.sdk.openadsdk.i.i
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.p
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.lang.reflect.Type
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.b.d;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.model.j;
import com.bytedance.sdk.openadsdk.core.model.k;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.r;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.nativeexpress.l;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.i.e;
import com.bytedance.sdk.openadsdk.i.f;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

public class x
implements com.bytedance.sdk.component.adexpress.d.b,
x.a,
com.bytedance.sdk.openadsdk.g.b {
    private static final Map<String, Boolean> h;
    private com.bytedance.sdk.openadsdk.i.b A;
    private com.bytedance.sdk.openadsdk.i.i B;
    private boolean C = true;
    private List<q> D;
    private HashMap<String, i> E;
    private boolean F = false;
    private boolean G = false;
    private com.bytedance.sdk.openadsdk.b.c.e H;
    private com.bytedance.sdk.component.a.r I;
    private String J;
    private boolean K = false;
    private com.bytedance.sdk.openadsdk.core.widget.a.a L;
    private f M;
    private boolean N;
    private boolean O;
    private Context P;
    private a Q;
    protected Map<String, Object> a;
    boolean b;
    boolean c = false;
    private WeakReference<SSWebView> d;
    private final com.bytedance.sdk.component.utils.x e;
    private String f;
    private com.bytedance.sdk.openadsdk.core.widget.b g;
    private com.bytedance.sdk.openadsdk.g.c i;
    private String j;
    private WeakReference<View> k;
    private String l;
    private int m;
    private String n;
    private int o;
    private boolean p = true;
    private q q;
    private com.bytedance.sdk.component.adexpress.b.k r;
    private l s;
    private JSONObject t;
    private com.bytedance.sdk.openadsdk.g.d u;
    private com.bytedance.sdk.openadsdk.i.a v;
    private e w;
    private com.bytedance.sdk.openadsdk.i.d x;
    private JSONObject y;
    private d z;

    static {
        ConcurrentHashMap concurrentHashMap;
        h = concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put((Object)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"lne\\asci|"), (Object)Boolean.TRUE);
        concurrentHashMap.put((Object)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"pskueqc"), (Object)Boolean.TRUE);
        concurrentHashMap.put((Object)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"dhqseqeoWdoxlij"), (Object)Boolean.TRUE);
        concurrentHashMap.put((Object)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"ctqwkhYb~ld"), (Object)Boolean.TRUE);
        concurrentHashMap.put((Object)com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"lne\\asci|V|8"), (Object)Boolean.TRUE);
    }

    public x(Context context) {
        this.P = context;
        this.e = new com.bytedance.sdk.component.utils.x(Looper.getMainLooper(), (x.a)this);
    }

    static /* synthetic */ String a(x x2, String string2) {
        x2.J = string2;
        return string2;
    }

    private void a(final b b2, final JSONObject jSONObject) {
        if (b2 == null) {
            return;
        }
        try {
            this.a(b2.d, new com.bytedance.sdk.openadsdk.i.c(){});
        }
        catch (Exception exception) {}
    }

    private void a(String string2, boolean bl) {
        if (this.H != null) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return;
            }
            if (bl) {
                this.H.a(string2);
                return;
            }
            this.H.b(string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @JProtect
    private void a(JSONObject jSONObject, int n2) throws Exception {
        String string2;
        String string3;
        JSONArray jSONArray = new JSONArray();
        Iterator iterator = this.q().iterator();
        while (iterator.hasNext()) {
            jSONArray.put((Object)((String)iterator.next()));
        }
        jSONObject.put(j.j1699434667891dc((String)"aqrMehc"), (Object)com.bytedance.sdk.openadsdk.common.a.a());
        jSONObject.put(j.j1699434667891dc((String)"iolfvDvwFhgn"), (Object)com.bytedance.sdk.openadsdk.common.a.e());
        jSONObject.put(j.j1699434667891dc((String)"ahf"), (Object)com.bytedance.sdk.openadsdk.common.a.b());
        jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"seiF`lrngg"), (Object)com.bytedance.sdk.openadsdk.common.a.c());
        jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"aqrUawungg"), (Object)com.bytedance.sdk.openadsdk.common.a.d());
        jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ndvW}uc"), (Object)com.bytedance.sdk.openadsdk.common.a.f());
        jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"strskwrKaz~"), (Object)jSONArray);
        jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ddtjg`Oc"), (Object)com.bytedance.sdk.openadsdk.common.a.a((Context)com.bytedance.sdk.openadsdk.core.o.a()));
        if (DeviceUtils.a(com.bytedance.sdk.openadsdk.core.o.a())) {
            string3 = com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ddtjg`Ywdh~mcc");
            string2 = "AofqklbXXhn";
        } else {
            string3 = com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ddtjg`Ywdh~mcc");
            string2 = "Aofqklb";
        }
        jSONObject.put(string3, (Object)com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)string2));
        jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ddtjg`Ysqyo"), (Object)Build.VERSION.RELEASE);
    }

    private static void a(JSONObject jSONObject, q q2) throws Exception {
        String string2;
        String string3;
        String string4 = q2.Y();
        if (!TextUtils.isEmpty((CharSequence)string4)) {
            jSONObject.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"chf"), (Object)string4);
        }
        if (!TextUtils.isEmpty((CharSequence)(string2 = q2.ac()))) {
            jSONObject.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"lne\\a}rui"), (Object)string2);
        }
        if (!TextUtils.isEmpty((CharSequence)(string3 = q2.bb()))) {
            jSONObject.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"dnumhjgcW|xg"), (Object)string3);
        }
        String string5 = com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"db");
        String string6 = TextUtils.isEmpty((CharSequence)com.bytedance.sdk.openadsdk.core.o.d().M()) ? com.bytedance.sdk.openadsdk.core.o.d().M() : com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"SF");
        jSONObject.put(string5, (Object)string6);
        jSONObject.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"l`ldqdab"), (Object)ac.h((Context)com.bytedance.sdk.openadsdk.core.o.a()));
        jSONObject.put(com.bytedance.sdk.component.f.c.e.e1699434667871dc((String)"irPWH"), o.ai().ae());
    }

    @JProtect
    private boolean a(String string2, int n2, m m2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            HashMap<String, i> hashMap = this.E;
            if (hashMap == null) {
                return false;
            }
            i i2 = (i)hashMap.get((Object)string2);
            if (i2 != null) {
                i2.a(n2, m2);
                return true;
            }
        }
        return false;
    }

    public static JSONArray b(List<q> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            jSONArray.put((Object)((q)list.get(i2)).ao());
        }
        return jSONArray;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(String string2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(c.a.c$a1699434667851dc((String)"_^opcZr~xl"), (Object)c.a.c$a1699434667851dc((String)"c`nofdel"));
            jSONObject2.put(c.a.c$a1699434667851dc((String)"_^abhidfkbUbh"), (Object)string2);
            if (jSONObject != null) {
                jSONObject2.put(c.a.c$a1699434667851dc((String)"_^rbvdkt"), (Object)jSONObject);
            }
            this.q(jSONObject2);
            return;
        }
        catch (Exception exception) {}
    }

    static /* synthetic */ boolean b(x x2, String string2) {
        return x2.i(string2);
    }

    /*
     * Exception decompiling
     */
    static /* synthetic */ int c(x var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:885)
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

    static /* synthetic */ String c(x x2, String string2) {
        return x2.j(string2);
    }

    static /* synthetic */ JSONObject c(x x2, JSONObject jSONObject) {
        return x2.r(jSONObject);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(String string2, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(p.p1699434667886dc((String)"_^opcZr~xl"), (Object)p.p1699434667886dc((String)"ewgmp"));
            jSONObject2.put(p.p1699434667886dc((String)"_^guakrXam"), (Object)string2);
            if (jSONObject != null) {
                jSONObject2.put(p.p1699434667886dc((String)"_^rbvdkt"), (Object)jSONObject);
            }
            this.q(jSONObject2);
            return;
        }
        catch (Exception exception) {}
    }

    static /* synthetic */ String d(x x2) {
        return x2.f;
    }

    static /* synthetic */ q e(x x2) {
        return x2.q;
    }

    private void e(JSONObject jSONObject) throws Exception {
        q q2;
        if (this.N && (q2 = this.q) instanceof r && ((r)q2).bw()) {
            JSONArray jSONArray = new JSONArray();
            jSONObject.put(p.p1699434667886dc((String)"aeKmbju"), (Object)jSONArray);
            for (q q3 : ((r)this.q).by()) {
                JSONObject jSONObject2 = new JSONObject();
                x.a(jSONObject2, q3);
                jSONArray.put((Object)jSONObject2);
            }
        } else {
            x.a(jSONObject, this.q);
        }
    }

    private void f(JSONObject jSONObject) throws Exception {
        if (!TextUtils.isEmpty((CharSequence)t.d((q)this.q))) {
            jSONObject.put(j.j1699434667891dc((String)"pmczegjbWz~r`h"), (Object)t.d((q)this.q));
        }
    }

    private void g(JSONObject jSONObject) {
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.b.c.e e2 = this.H;
            if (e2 == null) {
                return;
            }
            e2.b(jSONObject);
        }
    }

    /*
     * Exception decompiling
     */
    private void h(String var1) {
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

    private void h(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.i.b b2 = this.A;
        if (b2 != null) {
            if (jSONObject == null) {
                return;
            }
            b2.a(jSONObject.optBoolean(c.b.c$b1699434667869dc((String)"irPfjacu[|i"), false), jSONObject.optInt(c.b.c$b1699434667869dc((String)"cnff"), -1), jSONObject.optString(c.b.c$b1699434667869dc((String)"mre"), ""));
        }
    }

    /*
     * Exception decompiling
     */
    private void i(JSONObject var1) {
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

    private boolean i(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return true;
        }
        if (!com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"cmk`oZis`lx").equals((Object)string2)) {
            return true;
        }
        return this.j();
    }

    private String j(String string2) {
        if (this.A != null) {
            return ac.a((int)this.m);
        }
        if (this.r == null) {
            string2 = ac.b((int)this.m);
        }
        return string2;
    }

    /*
     * Exception decompiling
     */
    private void j(JSONObject var1) {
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
     * Exception decompiling
     */
    private void k(String var1) {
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
     * Exception decompiling
     */
    private boolean k(JSONObject var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49.1 : ICONST_0 : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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
     * Exception decompiling
     */
    @JProtect
    private void l(JSONObject var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl199 : BIPUSH : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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
     * Exception decompiling
     */
    private boolean m(JSONObject var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:328)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:462)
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
     * Exception decompiling
     */
    private void n(JSONObject var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl34.1 : RETURN : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    private WebView o() {
        WeakReference<SSWebView> weakReference = this.d;
        if (weakReference != null && weakReference.get() != null) {
            return ((SSWebView)this.d.get()).getWebView();
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    private void o(JSONObject var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36 : RETURN : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    @JProtect
    private JSONObject p() {
        block6 : {
            block7 : {
                View view;
                View view2;
                try {
                    view = (View)this.k.get();
                    view2 = (View)this.d.get();
                    if (view == null || view2 == null) break block6;
                }
                catch (Throwable throwable) {
                    com.bytedance.sdk.component.utils.l.a((String)c.b.c$b1699434667869dc((String)"TUCG*DhczfcoCodjse"), (String)c.b.c$b1699434667869dc((String)"sdv@hjubJ|~ccGav~2vfgye"), (Throwable)throwable);
                    return null;
                }
                int[] arrn = ad.b((View)view);
                int[] arrn2 = ad.b((View)view2);
                if (arrn == null || arrn2 == null) break block7;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(c.b.c$b1699434667869dc((String)"x"), ad.c((Context)com.bytedance.sdk.openadsdk.core.o.a(), (float)(arrn[0] - arrn2[0])));
                jSONObject.put(c.b.c$b1699434667869dc((String)"y"), ad.c((Context)com.bytedance.sdk.openadsdk.core.o.a(), (float)(arrn[1] - arrn2[1])));
                jSONObject.put(c.b.c$b1699434667869dc((String)"w"), ad.c((Context)com.bytedance.sdk.openadsdk.core.o.a(), (float)view.getWidth()));
                jSONObject.put(c.b.c$b1699434667869dc((String)"h"), ad.c((Context)com.bytedance.sdk.openadsdk.core.o.a(), (float)view.getHeight()));
                jSONObject.put(c.b.c$b1699434667869dc((String)"irG{mvr"), true);
                return jSONObject;
            }
            com.bytedance.sdk.component.utils.l.e((String)c.b.c$b1699434667869dc((String)"TUCG*DhczfcoCodjse"), (String)c.b.c$b1699434667869dc((String)"sdv@hjubJ|~ccGav~2vfgye8iuhuiwpN\u0001MQ\u0004RCE~@O\\|B]FDX]]\u0014\\E\u0017VLVW"));
            return null;
        }
        com.bytedance.sdk.component.utils.l.e((String)c.b.c$b1699434667869dc((String)"TUCG*DhczfcoCodjse"), (String)c.b.c$b1699434667869dc((String)"sdv@hjubJ|~ccGav~2vfgye8zvtox\\jTUMM\u0004LU\u0007F\\FG"));
        return null;
    }

    /*
     * Exception decompiling
     */
    private boolean p(JSONObject var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    private List<String> q() {
        Object[] arrobject = new String[]{k.k1699434667889dc((String)"aqrJjci"), k.k1699434667889dc((String)"aeKmbj"), k.k1699434667889dc((String)"gdvWahvki}oBbka"), k.k1699434667889dc((String)"gdvWaHgnImy")};
        return Arrays.asList((Object[])arrobject);
    }

    private void q(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        WebView webView = this.o();
        if (webView != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(p.p1699434667886dc((String)"j`tbwftnx}0_cxzfq~X@Vgs|4Dt|p{LDoFWVG@MoXDAyAZDXS\\\u001c"));
            stringBuilder.append((Object)jSONObject);
            stringBuilder.append(p.p1699434667886dc((String)")"));
            String string2 = stringBuilder.toString();
            com.bytedance.sdk.component.utils.k.a((WebView)webView, (String)string2);
            if (com.bytedance.sdk.component.utils.l.a()) {
                String string3 = p.p1699434667886dc((String)"TUCG*DhczfcoCodjse");
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(p.p1699434667886dc((String)"jr]nwb&"));
                stringBuilder2.append(string2);
                com.bytedance.sdk.component.utils.l.a((String)string3, (String)stringBuilder2.toString());
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private JSONObject r(JSONObject jSONObject) {
        if (this.a != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String string2 = jSONObject.optString(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ae]f|qtfWmkm"), null);
                if (string2 != null) {
                    jSONObject2 = new JSONObject(string2);
                }
                Iterator iterator = this.a.entrySet().iterator();
                do {
                    if (!iterator.hasNext()) {
                        jSONObject.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"ae]f|qtfWmkm"), (Object)jSONObject2.toString());
                        return jSONObject;
                    }
                    Map.Entry entry = (Map.Entry)iterator.next();
                    jSONObject2.put((String)entry.getKey(), entry.getValue());
                } while (true);
            }
            catch (Exception exception) {
                com.bytedance.sdk.component.utils.l.d((String)exception.toString());
            }
        }
        return jSONObject;
    }

    private void r() {
        com.bytedance.sdk.openadsdk.i.i i2 = this.B;
        if (i2 == null) {
            return;
        }
        i2.a();
    }

    private void s() {
        com.bytedance.sdk.openadsdk.i.i i2 = this.B;
        if (i2 == null) {
            return;
        }
        i2.b();
    }

    /*
     * Exception decompiling
     */
    private void t() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[CASE]], but top level block is 4[SWITCH]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void u() {
        block20 : {
            var1_1 = this.P;
            var2_2 = 55;
            if (var1_1 == null) break block20;
            if (TextUtils.isEmpty((CharSequence)com.bytedance.sdk.openadsdk.core.o.d().J())) {
                return;
            }
            TTWebsiteActivity.a((Context)this.P, (q)this.q, (String)this.J);
            ** GOTO lbl-1000
        }
        var3_3 = 0;
        block15 : do {
            var4_4 = 72;
            block16 : do {
                switch (var4_4) {
                    default: {
                        continue block15;
                    }
                    case 74: {
                        block17 : do {
                            switch (var3_3) {
                                case 52: {
                                    continue block15;
                                }
                                default: {
                                    return;
                                }
                                case 54: lbl-1000: // 2 sources:
                                {
                                    var4_4 = 73;
                                    var3_3 = 16;
                                    continue block16;
                                }
                                case 53: 
                            }
                            do {
                                switch (var2_2) {
                                    case 30: {
                                        continue block15;
                                    }
                                    case 31: {
                                        continue block17;
                                    }
                                    default: {
                                        break;
                                    }
                                    case 29: {
                                        return;
                                    }
                                }
                                var2_2 = 30;
                            } while (true);
                            break;
                        } while (true);
                    }
                    case 73: {
                        if (var3_3 > 57) return;
                        continue block15;
                    }
                    case 72: 
                }
                break;
            } while (true);
            break;
        } while (true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @JProtect
    private JSONObject v() {
        int n2;
        int n3;
        int n4;
        boolean bl;
        int n5;
        boolean bl2;
        int n6;
        block7 : do {
            int n7 = 11;
            block8 : do {
                switch (n7) {
                    default: {
                        continue block7;
                    }
                    do {
                        case 12: {
                            continue;
                        }
                        break;
                    } while (true);
                    case 11: {
                        n7 = 10;
                        continue block8;
                    }
                    case 10: 
                }
                break;
            } while (true);
            break;
        } while (true);
        JSONObject jSONObject = new JSONObject();
        if (com.bytedance.sdk.openadsdk.core.o.d() == null) {
            return jSONObject;
        }
        try {
            q q2 = this.q;
            n4 = q2 != null ? q2.aZ() : 0;
            q q3 = this.q;
            n6 = q3 != null ? q3.aS() : 0;
            n2 = com.bytedance.sdk.openadsdk.core.o.d().j(String.valueOf((int)n4));
            n5 = com.bytedance.sdk.openadsdk.core.o.d().q(String.valueOf((int)n4));
            bl = com.bytedance.sdk.openadsdk.core.o.d().f(String.valueOf((int)n4));
            boolean bl3 = q.c((q)this.q);
            n3 = 1;
            bl2 = !bl3 && com.bytedance.sdk.openadsdk.core.o.d().l(String.valueOf((int)n4)) == n3;
        }
        catch (Exception exception) {}
        return jSONObject;
        boolean bl4 = n6 != 7 && n6 != 8 ? com.bytedance.sdk.openadsdk.core.o.d().c(String.valueOf((int)n4)) : com.bytedance.sdk.openadsdk.core.o.d().p(String.valueOf((int)n4));
        jSONObject.put(c.a.c$a1699434667851dc((String)"vnk`aZehf}xd`"), bl4);
        jSONObject.put(c.a.c$a1699434667851dc((String)"rw]polvX|`gn"), n2);
        jSONObject.put(c.a.c$a1699434667851dc((String)"fw]polvX{ae|"), bl);
        jSONObject.put(c.a.c$a1699434667851dc((String)"iw]polvX|`gn"), n5);
        String string2 = c.a.c$a1699434667851dc((String)"simt[aotd`an");
        q q4 = this.q;
        if (q4 == null || !q4.an()) {
            n3 = 0;
        }
        jSONObject.put(string2, (boolean)n3);
        String string3 = c.a.c$a1699434667851dc((String)"vhffkZgciy~jxdaa");
        q q5 = this.q;
        int n8 = 0;
        if (q5 != null) {
            n8 = q5.A();
        }
        jSONObject.put(string3, n8);
        jSONObject.put(c.a.c$a1699434667851dc((String)"sjks[fnffnoTxbQl|~av"), bl2);
        return jSONObject;
    }

    private boolean w() {
        q q2 = this.q;
        if (q2 != null && q2.aj() != null && !t.b((q)this.q)) {
            if (this.F) {
                return false;
            }
            if (this.q.aj().optInt(com.bykv.vk.openvk.component.video.api.c.b.b1699434667889dc((String)"p`pfjqYsqyo")) != 2) {
                return false;
            }
            int n2 = this.q.aS();
            if (n2 != 8 && n2 != 7) {
                return false;
            }
            this.F = true;
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private void x() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    public com.bytedance.sdk.component.a.r a() {
        return this.I;
    }

    public x a(int n2) {
        this.o = n2;
        return this;
    }

    /*
     * Exception decompiling
     */
    public x a(View var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    public x a(com.bytedance.sdk.component.adexpress.b.k k2) {
        this.r = k2;
        return this;
    }

    /*
     * Exception decompiling
     */
    public x a(SSWebView var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    public x a(com.bytedance.sdk.openadsdk.b.c.e e2) {
        this.H = e2;
        return this;
    }

    public x a(d d2) {
        this.z = d2;
        return this;
    }

    public x a(q q2) {
        this.q = q2;
        return this;
    }

    public x a(l l2) {
        this.s = l2;
        return this;
    }

    public x a(com.bytedance.sdk.openadsdk.core.widget.a.a a2) {
        this.L = a2;
        return this;
    }

    public x a(com.bytedance.sdk.openadsdk.core.widget.b b2) {
        this.g = b2;
        return this;
    }

    public x a(com.bytedance.sdk.openadsdk.g.d d2) {
        this.u = d2;
        return this;
    }

    public x a(com.bytedance.sdk.openadsdk.i.a a2) {
        this.v = a2;
        return this;
    }

    public x a(com.bytedance.sdk.openadsdk.i.b b2) {
        this.A = b2;
        return this;
    }

    public x a(com.bytedance.sdk.openadsdk.i.d d2) {
        this.x = d2;
        return this;
    }

    public x a(e e2) {
        this.w = e2;
        return this;
    }

    public x a(f f2) {
        this.M = f2;
        return this;
    }

    public x a(com.bytedance.sdk.openadsdk.i.i i2) {
        this.B = i2;
        return this;
    }

    public x a(List<q> list) {
        this.D = list;
        return this;
    }

    public x a(Map<String, Object> map) {
        this.a = map;
        return this;
    }

    public x a(JSONObject jSONObject) {
        this.t = jSONObject;
        return this;
    }

    public x a(boolean bl) {
        this.b = bl;
        return this;
    }

    /*
     * Exception decompiling
     */
    @JProtect
    public JSONObject a(b var1, int var2) throws Exception {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl773.1 : LDC_W : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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
     * Exception decompiling
     */
    public void a(Message var1) {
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

    public void a(a a2) {
        this.Q = a2;
    }

    public void a(String string2) {
    }

    public void a(String string2, JSONObject jSONObject) {
        this.c(string2, jSONObject);
    }

    /*
     * Exception decompiling
     */
    @JProtect
    public void a(JSONObject var1_1, com.bytedance.sdk.openadsdk.i.c var2_2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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
     * Exception decompiling
     */
    public boolean a(Uri var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24.1 : ICONST_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            this.e(jSONObject);
        }
        catch (Exception exception) {}
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            this.a(jSONObject, 0);
        }
        catch (Exception exception) {}
        return jSONObject.toString();
    }

    public x b(int n2) {
        this.m = n2;
        return this;
    }

    /*
     * Exception decompiling
     */
    public x b(SSWebView var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    public x b(boolean bl) {
        this.G = bl;
        return this;
    }

    public void b() {
        com.bytedance.sdk.component.a.r r2 = this.I;
        if (r2 == null) {
            return;
        }
        r2.a();
        this.I = null;
    }

    /*
     * Exception decompiling
     */
    public void b(Uri var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    public void b(String string2) {
    }

    /*
     * Exception decompiling
     */
    public void b(JSONObject var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27.1 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    public q c() {
        return this.q;
    }

    public x c(String string2) {
        this.f = string2;
        return this;
    }

    public x c(boolean bl) {
        this.C = bl;
        return this;
    }

    public void c(int n2) {
        l l2 = this.s;
        if (l2 != null) {
            l2.b(n2);
        }
    }

    /*
     * Exception decompiling
     */
    public void c(JSONObject var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl213 : RETURN : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    @JavascriptInterface
    public void changeVideoState(String string2) {
        try {
            aa.a((Runnable)new Runnable(new JSONObject(string2)){
                final /* synthetic */ JSONObject a;
                {
                    this.a = jSONObject;
                }

                public void run() {
                    x.this.j(this.a);
                }
            });
        }
        catch (Exception exception) {}
    }

    /*
     * Exception decompiling
     */
    @JavascriptInterface
    public void chooseAdResult(String var1) {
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

    @JavascriptInterface
    public void clickEvent(String string2) {
        try {
            aa.a((Runnable)new Runnable(new JSONObject(string2)){
                final /* synthetic */ JSONObject a;
                {
                    this.a = jSONObject;
                }

                public void run() {
                    x.this.c(this.a);
                }
            });
        }
        catch (Exception exception) {}
    }

    public x d(String string2) {
        this.j = string2;
        return this;
    }

    /*
     * Exception decompiling
     */
    public void d(JSONObject var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    public void d(boolean bl) {
        this.c = bl;
    }

    /*
     * Exception decompiling
     */
    public boolean d() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[CASE]], but top level block is 5[SWITCH]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    @JavascriptInterface
    public void dynamicTrack(String string2) {
        try {
            this.n(new JSONObject(string2));
        }
        catch (Exception exception) {}
    }

    public x e(String string2) {
        this.l = string2;
        return this;
    }

    public void e(boolean bl) {
        this.N = bl;
    }

    /*
     * Exception decompiling
     */
    public boolean e() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:328)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:462)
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

    public x f(String string2) {
        this.n = string2;
        return this;
    }

    public void f() {
        com.bytedance.sdk.openadsdk.i.b b2;
        if (this.O && (b2 = this.A) != null) {
            b2.a();
            return;
        }
        Context context = this.P;
        if (context instanceof Activity && com.bytedance.sdk.openadsdk.utils.p.a((Activity)((Activity)context))) {
            ((Activity)this.P).finish();
        }
    }

    public void f(boolean bl) {
        this.O = bl;
    }

    /*
     * Exception decompiling
     */
    public void g() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[CASE]], but top level block is 4[SWITCH]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public void g(String string2) {
        this.J = string2;
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        this.k(jSONObject);
        return jSONObject.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @JavascriptInterface
    public String getTemplateInfo() {
        this.a(p.p1699434667886dc((String)"gdvWahvki}oBbka"), true);
        try {
            JSONObject jSONObject = this.t;
            if (jSONObject != null) {
                jSONObject.put(p.p1699434667886dc((String)"sdvwmka"), (Object)this.v());
                if (this.q != null) {
                    this.t.put(p.p1699434667886dc((String)"eyvfjvohf"), (Object)this.q.ay());
                }
            }
            this.a(p.p1699434667886dc((String)"gdvWahvki}oBbka"), false);
            return this.t.toString();
        }
        catch (Exception exception) {
            return "";
        }
    }

    /*
     * Exception decompiling
     */
    @JProtect
    public void h() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:328)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:462)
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
     * Exception decompiling
     */
    public boolean i() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:328)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:462)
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

    @JavascriptInterface
    public void initRenderFinish() {
        com.bytedance.sdk.component.utils.l.b((String)p.p1699434667886dc((String)"TUCG*DhczfcoCodjse"), (String)p.p1699434667886dc((String)"iokwV`hcm{Lbbd}g"));
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (x.this.L != null) {
                    x.this.L.a();
                }
            }
        });
        block5 : do {
            int n2 = 15;
            do {
                switch (n2) {
                    case 13: {
                        continue block5;
                    }
                    default: {
                        break;
                    }
                    case 14: {
                        return;
                    }
                    case 15: 
                }
                n2 = 14;
            } while (true);
            break;
        } while (true);
    }

    boolean j() {
        q q2 = this.q;
        if (q2 == null) {
            return false;
        }
        int n2 = q2.J();
        boolean bl = false;
        if (n2 == 1) {
            bl = true;
        }
        return bl;
    }

    public void k() {
        com.bytedance.sdk.openadsdk.g.c c2 = this.i;
        if (c2 != null) {
            c2.a();
        }
        if (this.w()) {
            this.h();
        }
    }

    /*
     * Exception decompiling
     */
    public void l() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[CASE]], but top level block is 4[SWITCH]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public void m() {
        com.bytedance.sdk.openadsdk.g.c c2 = this.i;
        if (c2 != null) {
            c2.c();
        }
        this.P = null;
    }

    @JavascriptInterface
    public void muteVideo(String string2) {
        try {
            aa.a((Runnable)new Runnable(new JSONObject(string2)){
                final /* synthetic */ JSONObject a;
                {
                    this.a = jSONObject;
                }

                public void run() {
                    x.this.i(this.a);
                }
            });
            return;
        }
        catch (Exception exception) {
            com.bytedance.sdk.component.utils.l.e((String)com.bytedance.sdk.openadsdk.core.video.a.b.b1699434667886dc((String)"TUCG*DhczfcoCodjse"), (String)"");
            return;
        }
    }

    public void n() {
        a a2 = this.Q;
        if (a2 != null) {
            a2.a();
            block4 : do {
                int n2 = 15;
                block5 : do {
                    switch (n2) {
                        case 13: {
                            continue block4;
                        }
                        default: {
                            n2 = 14;
                            continue block5;
                        }
                        case 14: 
                    }
                    break;
                } while (true);
                break;
            } while (true);
        }
    }

    @JavascriptInterface
    public void renderDidFinish(String string2) {
        try {
            this.l(new JSONObject(string2));
        }
        catch (Exception exception) {}
    }

    @JavascriptInterface
    public void skipVideo() {
        aa.a((Runnable)new Runnable(){

            public void run() {
                x.this.t();
            }
        });
    }

    public static interface a {
        public void a();
    }

    public static class b {
        public String a;
        public String b;
        public String c;
        public JSONObject d;
        public int e;
    }

}

