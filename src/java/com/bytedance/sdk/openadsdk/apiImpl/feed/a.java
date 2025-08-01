/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.SparseArray
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.bytedance.sdk.component.d.h
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.d.u
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  com.bytedance.sdk.openadsdk.core.g.f
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.n.a.b
 *  com.bytedance.sdk.openadsdk.n.a.e
 *  com.bytedance.sdk.openadsdk.utils.b
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.h;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.apiImpl.feed.c;
import com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.g;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.n.a.e;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.lang.ref.WeakReference;
import java.util.List;

public class a {
    protected final q a;
    private final Context b;
    private final String c;
    private boolean d;
    private WeakReference<NativeVideoTsView> e;
    private com.bytedance.sdk.openadsdk.apiImpl.feed.b f;
    private b g;
    private PAGMediaView h;
    private NativeExpressView i;
    private PAGMediaView j;
    private com.bytedance.sdk.openadsdk.core.b.a k;
    private com.bytedance.sdk.openadsdk.core.b.b l;
    private boolean m = false;
    private WeakReference<com.bytedance.sdk.openadsdk.core.g.f> n;

    public a(Context context, q q2, String string) {
        this.b = context;
        this.a = q2;
        this.c = string;
    }

    private PAGMediaView a(final View view) {
        int n2;
        NativeExpressView nativeExpressView;
        com.bytedance.sdk.openadsdk.core.b.b b2;
        com.bytedance.sdk.openadsdk.core.b.a a2;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup)view.getParent()).removeView(view);
        }
        if ((nativeExpressView = this.i) != null) {
            nativeExpressView.setClickListener(null);
            this.i.setClickCreativeListener(null);
        }
        if ((b2 = this.l) != null && b2 instanceof g && view instanceof NativeExpressView) {
            ((NativeExpressView)view).setClickListener((g)b2);
        }
        if ((a2 = this.k) != null && a2 instanceof f && view instanceof NativeExpressView) {
            ((NativeExpressView)view).setClickCreativeListener((f)a2);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.b){

            private void a(boolean bl) {
                if (this.a != null) {
                    com.bytedance.sdk.openadsdk.n.a.b b2 = e.a((Integer)this.a);
                    int n2 = bl ? 4 : 8;
                    e.a((com.bytedance.sdk.openadsdk.n.a.b)b2, (int)n2);
                }
            }

            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.c.a((ViewGroup)this, a.this.a);
            }

            @Override
            protected void onMeasure(int n2, int n3) {
                if (!true) {
                    this.setMeasuredDimension(0, 0);
                    return;
                }
                super.onMeasure(n2, n3);
            }

            public void onWindowFocusChanged(boolean bl) {
                super.onWindowFocusChanged(bl);
                if (!(view instanceof NativeExpressView)) {
                    this.a(bl);
                }
            }

            @Override
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                a.this.a(pAGVideoAdListener);
            }
        };
        int n3 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(n3, n3));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            n3 = layoutParams.width;
            n2 = layoutParams.height;
        } else {
            n2 = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(n3, n2);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, (ViewGroup.LayoutParams)layoutParams2);
        if (view instanceof NativeExpressView) {
            this.i = (NativeExpressView)view;
        }
        return pAGMediaView;
    }

    /*
     * Exception decompiling
     */
    private void a(PAGMediaView var1) {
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

    private c b(final PAGVideoAdListener pAGVideoAdListener) {
        return new c(){

            @Override
            public void a(int n2, int n3) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override
            public void a(long l2, long l3) {
            }

            @Override
            public void a(PAGNativeAd pAGNativeAd) {
            }

            @Override
            public void b(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override
            public void c(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override
            public void d(PAGNativeAd pAGNativeAd) {
            }

            @Override
            public void e(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }
        };
    }

    private String n() {
        List<n> list = this.a.Q();
        if (list.isEmpty()) {
            return null;
        }
        n n2 = (n)list.get(0);
        if (n2 == null) {
            return null;
        }
        return n2.a();
    }

    private PAGMediaView o() {
        boolean bl = q.c(this.a);
        Boolean bl2 = true;
        if (bl) {
            b b2 = this.g;
            if (b2 != null && b2 instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a) {
                NativeExpressVideoView nativeExpressVideoView = (NativeExpressVideoView)b2.d();
                nativeExpressVideoView.setTag(520093762, (Object)bl2);
                if (!this.m) {
                    this.g.e();
                }
                this.m = true;
                return this.a((View)nativeExpressVideoView);
            }
        } else {
            b b3 = this.g;
            if (b3 != null) {
                NativeExpressView nativeExpressView = b3.d();
                nativeExpressView.setTag(520093762, (Object)bl2);
                if (!this.m) {
                    this.g.e();
                }
                this.m = true;
                return this.a((View)nativeExpressView);
            }
        }
        return null;
    }

    public PAGMediaView a() {
        return this.h;
    }

    public void a(PAGVideoAdListener pAGVideoAdListener) {
        b b2;
        if (this.a.u() == 2 && q.c(this.a) && (b2 = this.g) != null && b2 instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a) {
            NativeExpressVideoView nativeExpressVideoView = (NativeExpressVideoView)b2.d();
            if (nativeExpressVideoView != null) {
                nativeExpressVideoView.setVideoAdListener(this.b(pAGVideoAdListener));
                return;
            }
        } else {
            com.bytedance.sdk.openadsdk.apiImpl.feed.b b3 = this.f;
            if (b3 != null) {
                b3.a(this.b(pAGVideoAdListener));
            }
        }
    }

    public void a(com.bytedance.sdk.openadsdk.apiImpl.feed.b b2) {
        this.f = b2;
    }

    public void a(b b2) {
        this.g = b2;
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.a a2) {
        this.k = a2;
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.b b2) {
        this.l = b2;
    }

    public void a(com.bytedance.sdk.openadsdk.core.g.f f2) {
        this.n = new WeakReference((Object)f2);
    }

    public void a(NativeVideoTsView nativeVideoTsView) {
        this.e = new WeakReference((Object)nativeVideoTsView);
    }

    public void a(boolean bl) {
        this.d = bl;
    }

    public NativeExpressView b() {
        return this.i;
    }

    public PAGImageItem c() {
        q q2 = this.a;
        if (q2 != null && q2.N() != null) {
            return new PAGImageItem(this.a.N().c(), this.a.N().b(), this.a.N().a(), (float)this.a.N().d());
        }
        return null;
    }

    public String d() {
        q q2 = this.a;
        if (q2 != null) {
            return q2.V();
        }
        return null;
    }

    public String e() {
        q q2 = this.a;
        if (q2 != null) {
            return q2.W();
        }
        return null;
    }

    public String f() {
        q q2 = this.a;
        if (q2 != null) {
            return q2.X();
        }
        return null;
    }

    public PAGMediaView g() {
        PAGMediaView pAGMediaView;
        com.bytedance.sdk.openadsdk.utils.b.a((q)this.a);
        if (this.a.u() == 2) {
            pAGMediaView = this.o();
            this.a(pAGMediaView);
        } else {
            pAGMediaView = this.i();
        }
        if (pAGMediaView != null) {
            pAGMediaView.setMrcTrackerKey(e.b((q)this.a));
        } else {
            pAGMediaView = new PAGMediaView(this.b){

                protected void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.c.a((ViewGroup)this, a.this.a);
                }

                @Override
                protected void onMeasure(int n2, int n3) {
                    if (!true) {
                        this.setMeasuredDimension(0, 0);
                        return;
                    }
                    super.onMeasure(n2, n3);
                }
            };
        }
        if (pAGMediaView instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView)pAGMediaView).setMaterialMeta(this.a);
        }
        this.j = pAGMediaView;
        return pAGMediaView;
    }

    public PAGMediaView h() {
        return this.j;
    }

    public PAGMediaView i() {
        boolean bl = q.c(this.a);
        Boolean bl2 = true;
        if (bl) {
            com.bytedance.sdk.openadsdk.apiImpl.feed.b b2 = this.f;
            if (b2 != null) {
                View view = b2.f();
                if (view != null) {
                    PAGMediaView pAGMediaView;
                    if (view.getParent() instanceof ViewGroup) {
                        ((ViewGroup)view.getParent()).removeView(view);
                    }
                    if ((pAGMediaView = this.h) != null) {
                        pAGMediaView.setOnClickListener(null);
                        this.h.setOnTouchListener(null);
                    }
                    PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.b, view, this);
                    pAGVideoMediaView.setTag(520093762, (Object)bl2);
                    if (this.k != null && o.ai().d(String.valueOf((int)this.a.aZ()))) {
                        pAGVideoMediaView.setOnClickListener((View.OnClickListener)this.k);
                        pAGVideoMediaView.setOnTouchListener((View.OnTouchListener)this.k);
                    } else {
                        com.bytedance.sdk.openadsdk.core.b.c c2 = new com.bytedance.sdk.openadsdk.core.b.c(){

                            protected void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
                                try {
                                    ((PAGVideoMediaView)view).handleInterruptVideo();
                                }
                                catch (Exception exception) {}
                            }
                        };
                        pAGVideoMediaView.setOnClickListener((View.OnClickListener)c2);
                        pAGVideoMediaView.setOnTouchListener((View.OnTouchListener)c2);
                    }
                    this.h = pAGVideoMediaView;
                    pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    return pAGVideoMediaView;
                }
                ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", (Throwable)new RuntimeException());
                return null;
            }
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", (Throwable)new RuntimeException());
            return null;
        }
        List<n> list = this.a.Q();
        if (list != null && !list.isEmpty()) {
            ImageView imageView = new ImageView(this.b);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            n n2 = (n)list.get(0);
            if (n2 != null) {
                d.a(n2).a(u.b).a(com.bytedance.sdk.openadsdk.f.c.a(this.a, n2.a(), imageView));
            }
            PAGMediaView pAGMediaView = this.a((View)imageView);
            if (this.k != null && o.ai().d(String.valueOf((int)this.a.aZ()))) {
                pAGMediaView.setOnClickListener((View.OnClickListener)this.k);
                pAGMediaView.setOnTouchListener((View.OnTouchListener)this.k);
            } else {
                pAGMediaView.setOnClickListener(null);
                pAGMediaView.setOnTouchListener(null);
            }
            pAGMediaView.setTag(520093762, (Object)bl2);
            PAGMediaView pAGMediaView2 = this.h;
            if (pAGMediaView2 != null) {
                pAGMediaView2.setOnClickListener(null);
                this.h.setOnTouchListener(null);
            }
            this.h = pAGMediaView;
            return pAGMediaView;
        }
        ApmHelper.reportCustomError("images empty", "getMediaView return null", (Throwable)new RuntimeException());
        return null;
    }

    public View j() {
        if (com.bytedance.sdk.openadsdk.core.o.a() == null) {
            l.e("TTNativeAdImpl", "getAdLogoView mContext == null");
            return null;
        }
        ImageView imageView = new ImageView(com.bytedance.sdk.openadsdk.core.o.a());
        imageView.setImageResource(s.d(com.bytedance.sdk.openadsdk.core.o.a(), "tt_ad_logo_new"));
        imageView.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                a.this.l();
            }
        });
        return imageView;
    }

    public View k() {
        q q2;
        if (com.bytedance.sdk.openadsdk.core.o.a() != null && (q2 = this.a) != null) {
            if (q2.at()) {
                if (!this.a.h()) {
                    return null;
                }
                ImageView imageView = new ImageView(com.bytedance.sdk.openadsdk.core.o.a());
                com.bytedance.sdk.openadsdk.k.c.a().a((int)ad.a(com.bytedance.sdk.openadsdk.core.o.a(), 14.0f, true), imageView, this.a);
                return imageView;
            }
            return null;
        }
        l.e("TTNativeAdImpl", "getAdChoicesView mContext == null");
        return null;
    }

    public void l() {
        Context context = this.b;
        if (context != null) {
            TTWebsiteActivity.a(context, this.a, this.c);
        }
    }

    public void m() {
        com.bytedance.sdk.openadsdk.core.g.f f2;
        WeakReference<com.bytedance.sdk.openadsdk.core.g.f> weakReference = this.n;
        if (weakReference != null && (f2 = (com.bytedance.sdk.openadsdk.core.g.f)weakReference.get()) != null) {
            f2.a(13);
        }
    }

}

