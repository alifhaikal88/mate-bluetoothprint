/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$c
 *  com.bykv.vk.openvk.component.video.api.d.c$d
 *  com.bytedance.sdk.openadsdk.core.g.f
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView$a
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView$b
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.content.Context;
import android.view.View;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.apiImpl.feed.a;
import com.bytedance.sdk.openadsdk.apiImpl.feed.c;
import com.bytedance.sdk.openadsdk.apiImpl.feed.h;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.g.f;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.multipro.b.a;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.List;

public class b
extends h
implements c.c,
c.d,
a.a {
    private c h;
    private final com.bytedance.sdk.openadsdk.multipro.b.a i;
    private boolean j = false;
    private boolean k = true;
    private AdSlot l;
    private long m;

    public b(Context context, q q2, int n2, AdSlot adSlot) {
        super(context, q2, n2, true);
        this.e = n2;
        this.l = adSlot;
        this.i = new com.bytedance.sdk.openadsdk.multipro.b.a();
        this.a(this.f);
        this.a("embeded_ad");
        this.d.a(this);
    }

    public b(Context context, q q2, int n2, AdSlot adSlot, a a2, n n3) {
        super(context, q2, n2, false);
        this.d = a2;
        this.a = n3;
        this.e = n2;
        this.l = adSlot;
        this.i = new com.bytedance.sdk.openadsdk.multipro.b.a();
        this.a(this.f);
        this.a("embeded_ad");
        a2.a(this);
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.multipro.b.a a(b b2) {
        return b2.i;
    }

    private void a(int n2) {
        int n3 = o.d().b(n2);
        int n4 = com.bytedance.sdk.component.utils.o.c(o.a());
        if (3 == n3) {
            this.j = false;
            this.k = false;
        } else if (1 == n3 && ac.d(n4)) {
            this.j = false;
            this.k = true;
        } else if (2 == n3) {
            if (ac.e(n4) || ac.d(n4) || ac.f(n4)) {
                this.j = false;
                this.k = true;
            }
        } else if (4 == n3) {
            this.j = true;
        } else if (5 == n3 && (ac.d(n4) || ac.f(n4))) {
            this.k = true;
        }
        if (this.d != null) {
            this.d.a(this.j);
        }
    }

    public void a(int n2, int n3) {
        c c2 = this.h;
        if (c2 != null) {
            c2.a(n2, n3);
        }
    }

    public void a(long l2, long l3) {
        this.m = l2;
        c c2 = this.h;
        if (c2 != null) {
            c2.a(l2, l3);
        }
    }

    public void a(c c2) {
        this.h = c2;
    }

    @Override
    protected void a(String string) {
        super.a(string);
    }

    public void a_() {
        c c2 = this.h;
        if (c2 != null) {
            c2.b(this);
        }
    }

    public void d_() {
        c c2 = this.h;
        if (c2 != null) {
            c2.c(this);
        }
    }

    public void e_() {
        c c2 = this.h;
        if (c2 != null) {
            c2.d(this);
        }
    }

    public View f() {
        if (this.b != null) {
            NativeVideoTsView nativeVideoTsView;
            block11 : {
                if (this.c == null) {
                    return null;
                }
                if (q.c(this.b)) {
                    try {
                        nativeVideoTsView = new NativeVideoTsView(this.c, this.b, this.a.a());
                        if (this.b != null && this.b.at()) {
                            f f2 = nativeVideoTsView.a(null);
                            if (this.d != null) {
                                this.d.a(f2);
                            }
                        }
                        this.a.a(nativeVideoTsView.getNativeVideoController());
                        if (this.d != null) {
                            this.d.a(nativeVideoTsView);
                        }
                        nativeVideoTsView.setVideoAdClickListenerTTNativeAd((PAGNativeAd)this);
                        nativeVideoTsView.setAdCreativeClickListener(new NativeVideoTsView.a(){

                            public void a(View view, int n2) {
                                if (b.this.a != null) {
                                    b.this.a.a(view, n2);
                                }
                            }
                        });
                        nativeVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.b(){

                            public void a(boolean bl, long l2, long l3, long l4, boolean bl2) {
                                b.a((b)b.this).a = bl;
                                b.a((b)b.this).e = l2;
                                b.a((b)b.this).f = l3;
                                b.a((b)b.this).g = l4;
                                b.a((b)b.this).d = bl2;
                            }
                        });
                        nativeVideoTsView.setVideoAdLoadListener((c.d)this);
                        nativeVideoTsView.setVideoAdInteractionListener((c.c)this);
                        if (5 == this.e) {
                            boolean bl = this.j ? this.l.isAutoPlay() : this.k;
                            nativeVideoTsView.setIsAutoPlay(bl);
                        } else {
                            nativeVideoTsView.setIsAutoPlay(this.k);
                        }
                        nativeVideoTsView.setIsQuiet(o.d().c(String.valueOf((int)this.f)));
                        break block11;
                    }
                    catch (Exception exception) {
                        ApmHelper.reportCustomError("", "getAdView null", exception);
                    }
                }
                nativeVideoTsView = null;
            }
            if (q.c(this.b) && nativeVideoTsView != null && nativeVideoTsView.a(0L, true, false)) {
                return nativeVideoTsView;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.b.ad());
            stringBuilder.append(",");
            stringBuilder.append((Object)nativeVideoTsView);
            ApmHelper.reportCustomError(stringBuilder.toString(), "getAdView null", (Throwable)new RuntimeException());
        }
        return null;
    }

    public void f_() {
        c c2 = this.h;
        if (c2 != null) {
            c2.e(this);
        }
    }

    @Override
    public com.bytedance.sdk.openadsdk.multipro.b.a g() {
        return this.i;
    }

    public void g_() {
        c c2 = this.h;
        if (c2 != null) {
            c2.a(this);
        }
    }

    @Override
    public void showPrivacyActivity() {
        if (this.d != null) {
            this.d.l();
        }
    }

}

