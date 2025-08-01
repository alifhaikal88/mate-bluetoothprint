/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.util.SparseArray
 *  android.view.View
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bytedance.sdk.openadsdk.api.PangleAd
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  com.bytedance.sdk.openadsdk.utils.i
 *  com.com.bytedance.overseas.sdk.a.c
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.b;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

public class b
extends c {
    private boolean G = false;
    private String a;
    private WeakReference<Activity> b;
    protected Context c;
    public m d;
    protected final q e;
    protected final String f;
    protected final int g;
    protected WeakReference<View> h;
    protected WeakReference<View> i;
    protected i j;
    protected a k;
    protected PAGNativeAd l;
    protected com.bykv.vk.openvk.component.video.api.d.c m;
    protected boolean n = false;
    protected com.com.bytedance.overseas.sdk.a.c o;
    protected Map<String, Object> p;
    protected PangleAd q;
    protected com.bytedance.sdk.openadsdk.core.nativeexpress.a r;
    protected int s = 0;

    public b(Context context, q q2, String string, int n2) {
        this.c = context;
        this.e = q2;
        this.f = string;
        this.g = n2;
    }

    public b(Context context, q q2, String string, int n2, boolean bl) {
        this(context, q2, string, n2);
        this.G = bl;
    }

    /*
     * Exception decompiling
     */
    public static boolean a(View var0, q var1, boolean var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public static boolean c(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || s.e(view.getContext(), "btn_native_creative") == view.getId() || com.bytedance.sdk.openadsdk.utils.i.at == view.getId() || com.bytedance.sdk.openadsdk.utils.i.bf == view.getId();
        {
        }
    }

    protected i a(float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, long l2, long l3, View view, View view2, String string, float f6, int n2, float f7, int n3, JSONObject jSONObject) {
        i.a a2 = new i.a().f(f2).e(f3).d(f4).c(f5).b(l2).a(l3).b(ad.a(view)).a(ad.a(view2)).c(ad.c(view)).d(ad.c(view2)).d(this.z).e(this.A).f(this.B).a(sparseArray);
        int n4 = h.b().a() ? 1 : 2;
        return a2.b(n4).a(string).a(f6).c(n2).b(f7).a(n3).a(jSONObject).a();
    }

    public void a(int n2) {
        this.B = n2;
    }

    public void a(Activity activity) {
        if (activity == null) {
            return;
        }
        this.b = new WeakReference((Object)activity);
    }

    public void a(View view) {
        if (view == null) {
            return;
        }
        this.h = new WeakReference((Object)view);
    }

    /*
     * Exception decompiling
     */
    public void a(View var1, float var2, float var3, float var4, float var5, SparseArray<c.a> var6, boolean var7) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl228.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public void a(com.bykv.vk.openvk.component.video.api.d.c c2) {
        this.m = c2;
    }

    public void a(PangleAd pangleAd) {
        this.q = pangleAd;
    }

    public void a(PAGNativeAd pAGNativeAd) {
        this.l = pAGNativeAd;
    }

    public void a(a a2) {
        this.k = a2;
    }

    public void a(com.bytedance.sdk.openadsdk.core.nativeexpress.a a2) {
        this.r = a2;
    }

    public void a(com.com.bytedance.overseas.sdk.a.c c2) {
        this.o = c2;
    }

    public void a(String string) {
        this.a = string;
    }

    public void a(Map<String, Object> map) {
        Map<String, Object> map2 = this.p;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.p);
        }
        this.p = map;
    }

    protected boolean a(View view, int n2, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
        if (this.r != null) {
            int[] arrn = new int[2];
            int[] arrn2 = new int[2];
            WeakReference<View> weakReference = this.i;
            if (weakReference != null) {
                arrn = ad.a((View)weakReference.get());
                arrn2 = ad.c((View)this.i.get());
            }
            m m2 = new m.a().d(f2).c(f3).b(f4).a(f5).b(this.x).a(this.y).c(arrn[0]).d(arrn[1]).e(arrn2[0]).f(arrn2[1]).a(sparseArray).a(bl).a();
            this.r.a(view, n2, m2);
            return true;
        }
        return false;
    }

    public boolean a(View view, boolean bl) {
        return b.a(view, this.e, bl);
    }

    public boolean a(i i2, Map<String, Object> map) {
        return false;
    }

    public void b(int n2) {
        this.A = n2;
    }

    public void b(View view) {
        if (view == null) {
            return;
        }
        this.i = new WeakReference((Object)view);
    }

    public void c(int n2) {
        this.z = n2;
    }

    public View d() {
        WeakReference<Activity> weakReference = this.b;
        if (weakReference != null && weakReference.get() != null) {
            return ((Activity)this.b.get()).findViewById(16908290);
        }
        return null;
    }

    public void d(int n2) {
        this.s = n2;
    }

    public void d(boolean bl) {
        this.n = bl;
    }

    public View e() {
        WeakReference<Activity> weakReference = this.b;
        if (weakReference != null && weakReference.get() != null) {
            View view = ((Activity)this.b.get()).findViewById(520093713);
            View view2 = ((Activity)this.b.get()).findViewById(520093713);
            if (view == null) {
                return view2;
            }
            return view;
        }
        return null;
    }

    public String f() {
        return this.a;
    }

    public static interface a {
        public void a(View var1, int var2);
    }

}

