/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.util.SparseArray
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnLayoutChangeListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bytedance.JProtect
 *  com.bytedance.sdk.component.f.c.d
 *  com.bytedance.sdk.component.f.c.e
 *  com.bytedance.sdk.component.utils.j
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.a
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.f
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b
 *  com.bytedance.sdk.openadsdk.b.g
 *  com.bytedance.sdk.openadsdk.core.EmptyView
 *  com.bytedance.sdk.openadsdk.core.EmptyView$a
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.b
 *  com.bytedance.sdk.openadsdk.core.b.b$a
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  com.bytedance.sdk.openadsdk.core.g.a
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.model.p
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.f
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.g
 *  com.bytedance.sdk.openadsdk.core.y
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.ae
 *  com.bytedance.sdk.openadsdk.utils.ae$b
 *  com.com.bytedance.overseas.sdk.a.c
 *  com.com.bytedance.overseas.sdk.a.d
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.f.c.e;
import com.bytedance.sdk.component.utils.j;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.g.d;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.g;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class n {
    private final q a;
    private com.com.bytedance.overseas.sdk.a.c b;
    private final Context c;
    private final PAGNativeAd d;
    private List<View> e = new ArrayList();
    private final String f;
    private com.bytedance.sdk.openadsdk.apiImpl.feed.f g;
    private long h;
    private final com.bytedance.sdk.openadsdk.b.g i = new com.bytedance.sdk.openadsdk.b.g();
    private final com.bytedance.sdk.openadsdk.apiImpl.feed.a j;
    private com.bykv.vk.openvk.component.video.api.d.c k;
    private final AtomicBoolean l = new AtomicBoolean(false);
    private b m;
    private com.bytedance.sdk.openadsdk.core.b.a n;

    public n(Context context, PAGNativeAd pAGNativeAd, q q2, String string2, com.bytedance.sdk.openadsdk.apiImpl.feed.a a2) {
        this.d = pAGNativeAd;
        this.a = q2;
        this.c = context;
        this.f = string2;
        this.j = a2;
        if (q2.M() == 4) {
            this.b = com.com.bytedance.overseas.sdk.a.d.a((Context)context, (q)q2, (String)string2);
        }
    }

    private void a(final ViewGroup viewGroup) {
        ae.a((ViewGroup)viewGroup, (boolean)true, (int)5, (ae.b)new ae.b(){

            public void a() {
                n.this.b(viewGroup);
            }

            public void a(View view, boolean bl) {
                if (!bl) {
                    return;
                }
                n.this.b(viewGroup, view);
            }

            public void a(boolean bl) {
                n.this.a(bl, viewGroup);
            }

            public void b() {
                n.this.b();
            }
        }, null);
    }

    private void a(ViewGroup viewGroup, View view) {
        g g2;
        f f2;
        HashMap hashMap = new HashMap();
        hashMap.put((Object)e.e1699434667871dc((String)"cmk`oZudmgin"), (Object)1);
        if (this.a.u() == 2) {
            Context context = this.c;
            q q2 = this.a;
            String string2 = this.f;
            g2 = new g(context, q2, string2, ac.a((String)string2));
        } else {
            Context context = this.c;
            q q3 = this.a;
            String string3 = this.f;
            g2 = new b(context, q3, string3, ac.a((String)string3));
        }
        this.m = g2;
        this.m.a((View)viewGroup);
        this.m.a(this.k);
        this.m.b(view);
        this.m.a(this.b);
        this.m.a(this.d);
        this.m.a((Map)hashMap);
        this.m.a(new b.a(){

            public void a(View view, int n2) {
                if (n.this.g != null) {
                    n.this.g.a(view, n.this.d);
                }
            }
        });
        if (this.a.u() == 2) {
            Context context = this.c;
            q q4 = this.a;
            String string4 = this.f;
            f2 = new f(context, q4, string4, ac.a((String)string4));
        } else {
            Context context = this.c;
            q q5 = this.a;
            String string5 = this.f;
            f2 = new com.bytedance.sdk.openadsdk.core.b.a(context, q5, string5, ac.a((String)string5));
        }
        this.n = f2;
        this.n.a((View)viewGroup);
        this.n.a(this.k);
        this.n.b(view);
        this.n.a(this.b);
        this.n.a(this.d);
        this.n.a((Map)hashMap);
        this.n.a(new b.a(){

            /*
             * Exception decompiling
             */
            public void a(View var1_1, int var2_2) {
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
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
        });
    }

    private void a(ViewGroup viewGroup, EmptyView emptyView, List<View> list, List<View> list2) {
        b b2 = this.m;
        if (b2 != null) {
            if (this.n == null) {
                return;
            }
            emptyView.a(list, (c)b2);
            emptyView.a(list2, (c)this.n);
            this.a(this.m, this.n);
            this.a(emptyView, viewGroup);
        }
    }

    private void a(ViewGroup viewGroup, List<View> list, List<View> list2) {
        b b2 = this.m;
        if (b2 != null) {
            if (this.n == null) {
                return;
            }
            this.a(list, (c)b2);
            this.a(list2, (c)this.n);
            this.a(this.m, this.n);
            this.a(viewGroup);
        }
    }

    private void a(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.apiImpl.feed.f f2) {
        this.g = f2;
        viewGroup.addOnLayoutChangeListener((View.OnLayoutChangeListener)new a(this.i, viewGroup));
        this.e = list;
        this.a(list2, null);
        if (list != null) {
            for (View view : this.e) {
                if (view == null) continue;
                view.setTag(520093762, (Object)true);
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        this.a(list3, null);
    }

    private void a(EmptyView emptyView, final ViewGroup viewGroup) {
        emptyView.setCallback(new EmptyView.a(){

            public void a() {
                n.this.b(viewGroup);
            }

            @JProtect
            public void a(View view) {
                n.this.b(viewGroup, view);
            }

            public void a(boolean bl) {
                n.this.a(bl, viewGroup);
            }

            public void b() {
                n.this.b();
            }
        });
    }

    private void a(com.bytedance.sdk.openadsdk.core.b.a a2) {
        if (o.ai().d(String.valueOf((int)this.a.aZ()))) {
            com.bytedance.sdk.openadsdk.apiImpl.feed.a a3;
            com.bytedance.sdk.openadsdk.apiImpl.feed.a a4 = this.j;
            if (a4 != null && a4.a() != null) {
                this.j.a().setOnClickListener((View.OnClickListener)a2);
                this.j.a().setOnTouchListener((View.OnTouchListener)a2);
            }
            if ((a3 = this.j) != null) {
                a3.a(a2);
                return;
            }
        } else {
            com.bytedance.sdk.openadsdk.apiImpl.feed.a a5;
            com.bytedance.sdk.openadsdk.apiImpl.feed.a a6 = this.j;
            if (a6 != null && a6.a() != null) {
                PAGMediaView pAGMediaView = this.j.a();
                c c2 = new c(){

                    protected void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
                        if (view instanceof PAGVideoMediaView) {
                            ((PAGVideoMediaView)view).handleInterruptVideo();
                        }
                    }
                };
                pAGMediaView.setOnClickListener((View.OnClickListener)c2);
                pAGMediaView.setOnTouchListener((View.OnTouchListener)c2);
            }
            if ((a5 = this.j) != null) {
                a5.a(null);
            }
        }
    }

    /*
     * Exception decompiling
     */
    private void a(b var1_1, com.bytedance.sdk.openadsdk.core.b.a var2_2) {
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

    private void a(List<View> list, c c2) {
        if (j.b(list)) {
            for (View view : list) {
                if (view == null) continue;
                view.setOnClickListener((View.OnClickListener)c2);
                view.setOnTouchListener((View.OnTouchListener)c2);
            }
        }
    }

    private void a(boolean bl, ViewGroup viewGroup) {
        if (bl && this.a.bj() && !this.a.bo()) {
            this.a.f(true);
            q q2 = this.a;
            com.bytedance.sdk.openadsdk.b.c.a(q2, this.f, q2.bk());
        }
        if (!bl && this.h > 0L) {
            String string2 = String.valueOf((long)(SystemClock.elapsedRealtime() - this.h));
            this.i.a(System.currentTimeMillis(), y.a((View)viewGroup));
            com.bytedance.sdk.openadsdk.b.c.a(string2, this.a, this.f, this.i);
            this.h = 0L;
            return;
        }
        this.i.a(System.currentTimeMillis(), y.a((View)viewGroup));
        this.h = SystemClock.elapsedRealtime();
        block4 : do {
            int n2 = 27;
            block5 : do {
                switch (n2) {
                    default: {
                        continue block4;
                    }
                    case 27: {
                        n2 = 25;
                        continue block5;
                    }
                    case 25: 
                    case 26: 
                }
                break;
            } while (true);
            break;
        } while (true);
    }

    private EmptyView b(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.apiImpl.feed.f f2) {
        this.g = f2;
        viewGroup.addOnLayoutChangeListener((View.OnLayoutChangeListener)new a(this.i, viewGroup));
        this.e = list;
        EmptyView emptyView = this.d(viewGroup);
        if (emptyView == null) {
            emptyView = new EmptyView(this.c, (View)viewGroup);
            viewGroup.addView((View)emptyView);
        }
        emptyView.a();
        emptyView.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.e) {
                if (view == null) continue;
                view.setTag(520093762, (Object)true);
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        emptyView.setRefCreativeViews(list3);
        return emptyView;
    }

    /*
     * Exception decompiling
     */
    private void b() {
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

    private void b(ViewGroup viewGroup) {
        this.i.a(System.currentTimeMillis(), y.a((View)viewGroup));
    }

    private void b(ViewGroup viewGroup, View view) {
        if (this.l.get()) {
            return;
        }
        this.l.set(true);
        if (this.d instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b) {
            NativeExpressView nativeExpressView = this.j.b();
            if (nativeExpressView != null) {
                nativeExpressView.i();
            }
            ((com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b)this.d).a(true);
        }
        this.i.a(System.currentTimeMillis(), y.a((View)viewGroup));
        this.h = SystemClock.elapsedRealtime();
        this.c(viewGroup);
        com.bytedance.sdk.openadsdk.apiImpl.feed.f f2 = this.g;
        if (f2 != null) {
            f2.a(this.d);
        }
        if (this.a.ah()) {
            ac.a((q)this.a, (View)view);
        }
        if (this.a.au() != null) {
            this.a.au().a().a(0L);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void b(b var1_1, com.bytedance.sdk.openadsdk.core.b.a var2_2) {
        block7 : {
            var3_3 = this.j;
            if (var3_3 != null && var3_3.b() != null) {
                var7_4 = this.j.b();
                if (var1_1 instanceof g && var2_2 instanceof f) {
                    var7_4.setClickListener((g)var1_1);
                    var7_4.setClickCreativeListener((f)var2_2);
                }
            }
            if ((var4_5 = this.j) != null && var4_5.a() != null) {
                this.j.a().setOnClickListener((View.OnClickListener)var2_2);
                this.j.a().setOnTouchListener((View.OnTouchListener)var2_2);
            }
            if ((var5_6 = this.j) == null) break block7;
            var5_6.a(var2_2);
            this.j.a(var1_1);
            var6_7 = 93;
            ** GOTO lbl18
        }
        block3 : do {
            var6_7 = 92;
lbl18: // 2 sources:
            switch (var6_7) {
                default: {
                    continue block3;
                }
                case 92: 
                case 93: 
                case 94: 
            }
            break;
        } while (true);
    }

    static /* synthetic */ q c(n n2) {
        return n2.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void c(ViewGroup var1_1) {
        var2_2 = new JSONObject();
        var4_3 = this.e;
        if (var4_3 == null) ** GOTO lbl20
        var18_4 = new JSONArray();
        for (View var21_6 : this.e) {
            if (var21_6 == null) continue;
            var22_7 = new JSONObject();
        }
        ** GOTO lbl19
        {
            try {
                var22_7.put(p.p1699434667886dc((String)"whfwl"), var21_6.getWidth());
                var22_7.put(p.p1699434667886dc((String)"hdkdlq"), var21_6.getHeight());
                var22_7.put(p.p1699434667886dc((String)"amrke"), (double)var21_6.getAlpha());
                ** GOTO lbl-1000
            }
            catch (Throwable v0) {
                var18_4.put((Object)var22_7);
                continue;
lbl19: // 1 sources:
                var2_2.put(p.p1699434667886dc((String)"ilcdaZpnm~"), (Object)var18_4.toString());
lbl20: // 2 sources:
                if (var1_1 == null) ** GOTO lbl30
                var5_8 = new JSONObject();
                try {
                    var5_8.put(p.p1699434667886dc((String)"whfwl"), var1_1.getWidth());
                    var5_8.put(p.p1699434667886dc((String)"hdkdlq"), var1_1.getHeight());
                    var5_8.put(p.p1699434667886dc((String)"amrke"), (double)var1_1.getAlpha());
                    ** GOTO lbl-1000
                }
                catch (Throwable v1) {
                    var2_2.put(p.p1699434667886dc((String)"rnmw[sob"), (Object)var5_8.toString());
lbl30: // 2 sources:
                    if ((var8_9 = this.j.h()) == null) ** GOTO lbl39
                    var9_10 = new JSONObject();
                    try {
                        var9_10.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"whfwl"), (double)(1.0f * (float)ad.c((Context)this.c, (float)var8_9.getWidth())));
                        var9_10.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"hdkdlq"), (double)(1.0f * (float)ad.c((Context)this.c, (float)var8_9.getHeight())));
                        ** GOTO lbl-1000
                    }
                    catch (Throwable v2) {
                        try lbl-1000: // 2 sources:
                        {
                            var2_2.put(p.p1699434667886dc((String)"mdfjeZpnm~"), (Object)var9_10.toString());
lbl39: // 2 sources:
                            if (this.j.b() != null && this.a != null) {
                                var2_2.put(com.bytedance.sdk.component.f.c.d.d1699434667873dc((String)"dxlbileX{ae|Sywu"), this.a.x());
                            }
                            com.bytedance.sdk.openadsdk.b.c.a(this.a, this.f, var2_2);
                            return;
                        }
                        catch (JSONException var3_11) {
                            l.c((String)p.p1699434667886dc((String)"IovfvdesafdFmcohuc"), (String)p.p1699434667886dc((String)"ooQkkr@rf)`xcc.jbc}a"), (Throwable)var3_11);
                            return;
                            break;
                        }
                    }
                }
            }
        }
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.feed.a d(n n2) {
        return n2.j;
    }

    private EmptyView d(ViewGroup viewGroup) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); ++i2) {
            View view = viewGroup.getChildAt(i2);
            if (!(view instanceof EmptyView)) continue;
            return (EmptyView)view;
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.b.g a() {
        return this.i;
    }

    /*
     * Exception decompiling
     */
    public void a(View var1_1, int var2_2) {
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

    public void a(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, com.bytedance.sdk.openadsdk.apiImpl.feed.f f2) {
        if (Build.VERSION.SDK_INT < 18) {
            EmptyView emptyView = this.b(viewGroup, list, list2, list3, f2);
            this.a(viewGroup, view);
            this.a(viewGroup, emptyView, list2, list3);
            emptyView.setNeedCheckingShow(true);
            return;
        }
        this.a(viewGroup, list, list2, list3, f2);
        this.a(viewGroup, view);
        this.a(viewGroup, list2, list3);
    }

    public void a(com.bykv.vk.openvk.component.video.api.d.c c2) {
        com.bytedance.sdk.openadsdk.core.b.a a2;
        this.k = c2;
        b b2 = this.m;
        if (b2 != null) {
            b2.a(c2);
        }
        if ((a2 = this.n) != null) {
            a2.a(c2);
        }
    }

    private static class a
    implements View.OnLayoutChangeListener {
        private final com.bytedance.sdk.openadsdk.b.g a;
        private final ViewGroup b;

        public a(com.bytedance.sdk.openadsdk.b.g g2, ViewGroup viewGroup) {
            this.a = g2;
            this.b = viewGroup;
        }

        public void onLayoutChange(View view, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
            this.a.a(System.currentTimeMillis(), y.a((View)this.b));
            block5 : do {
                int n10 = 15;
                do {
                    switch (n10) {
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
                    n10 = 14;
                } while (true);
                break;
            } while (true);
        }
    }

}

