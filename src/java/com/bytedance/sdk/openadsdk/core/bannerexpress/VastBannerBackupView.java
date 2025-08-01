/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.util.Pair
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$c
 *  com.bykv.vk.openvk.component.video.api.d.c$d
 *  com.bytedance.sdk.component.adexpress.c
 *  com.bytedance.sdk.openadsdk.activity.TTDelegateActivity
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.g.f
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView$a
 *  com.bytedance.sdk.openadsdk.core.widget.RatioFrameLayout
 *  com.com.bytedance.overseas.sdk.a.c
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.g.d;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.g;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.widget.RatioFrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.core.widget.TTBackUpAdImageView;
import com.bytedance.sdk.openadsdk.dislike.b;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.List;

public class VastBannerBackupView
extends BackupView
implements c.c,
c.d {
    public boolean a = true;
    private NativeExpressView m;
    private com.com.bytedance.overseas.sdk.a.c n;
    private NativeVideoTsView o;
    private ShadowImageView p;
    private String q;
    private long r;
    private PAGBannerAdWrapperListener s;

    public VastBannerBackupView(Context context) {
        super(context);
        this.b = context;
    }

    private void f() {
        ViewGroup.LayoutParams layoutParams;
        com.bytedance.sdk.openadsdk.core.nativeexpress.m m2 = BannerExpressBackupView.a((int)this.m.getExpectExpressWidth(), (int)this.m.getExpectExpressHeight());
        if (this.m.getExpectExpressWidth() > 0 && this.m.getExpectExpressHeight() > 0) {
            this.g = ad.b(this.b, (float)this.m.getExpectExpressWidth());
            this.h = ad.b(this.b, (float)this.m.getExpectExpressHeight());
        } else {
            this.g = ad.c(this.b);
            this.h = Float.valueOf((float)((float)this.g / m2.b)).intValue();
        }
        if (this.g > 0 && this.g > ad.c(this.b)) {
            float f2 = (float)ad.c(this.b) / (float)this.g;
            this.g = ad.c(this.b);
            this.h = Float.valueOf((float)(f2 * (float)this.h)).intValue();
        }
        if ((layoutParams = this.getLayoutParams()) == null) {
            layoutParams = new ViewGroup.LayoutParams(this.g, this.h);
        }
        layoutParams.width = this.g;
        layoutParams.height = this.h;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams)layoutParams).gravity = 17;
        }
        this.setLayoutParams(layoutParams);
        this.g();
    }

    private void g() {
        if (this.c != null) {
            int n2 = this.c.ad();
            a a2 = this.h();
            if (a2 != null) {
                ShadowImageView shadowImageView;
                if (a2.a == null) {
                    return;
                }
                this.addView((View)a2.a);
                ShadowImageView shadowImageView2 = a2.d;
                TTBackUpAdImageView tTBackUpAdImageView = a2.e;
                PAGImageView pAGImageView = a2.f;
                if (pAGImageView != null && this.c.h()) {
                    ad.a((View)pAGImageView, 0);
                    com.bytedance.sdk.openadsdk.k.c.a().a((int)ad.a(o.a(), 11.0f, true), (ImageView)pAGImageView, this.c);
                }
                this.p = a2.c;
                NativeVideoTsView nativeVideoTsView = this.getVideoView();
                if (nativeVideoTsView instanceof NativeVideoTsView) {
                    NativeVideoTsView nativeVideoTsView2;
                    this.o = nativeVideoTsView2 = nativeVideoTsView;
                    nativeVideoTsView2.setVideoAdLoadListener((c.d)this);
                    this.o.setVideoAdInteractionListener((c.c)this);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((Object)new Pair((Object)shadowImageView2, (Object)FriendlyObstructionPurpose.CLOSE_AD));
                    arrayList.add((Object)new Pair((Object)tTBackUpAdImageView, (Object)FriendlyObstructionPurpose.OTHER));
                    arrayList.add((Object)new Pair((Object)pAGImageView, (Object)FriendlyObstructionPurpose.OTHER));
                    arrayList.add((Object)new Pair((Object)this.p, (Object)FriendlyObstructionPurpose.VIDEO_CONTROLS));
                    this.o.a((List)arrayList);
                    this.o.setAdCreativeClickListener(new NativeVideoTsView.a(){

                        public void a(View view, int n2) {
                            if (VastBannerBackupView.this.s != null) {
                                VastBannerBackupView.this.s.onAdClicked(view, n2);
                            }
                        }
                    });
                }
                if (tTBackUpAdImageView != null) {
                    tTBackUpAdImageView.setOnClickListener(new View.OnClickListener(){

                        public void onClick(View view) {
                            TTWebsiteActivity.a(VastBannerBackupView.this.b, VastBannerBackupView.this.c, VastBannerBackupView.this.f);
                        }
                    });
                }
                if (shadowImageView2 != null) {
                    shadowImageView2.setOnClickListener(new View.OnClickListener(){

                        public void onClick(View view) {
                            VastBannerBackupView.this.a();
                        }
                    });
                    NativeExpressView nativeExpressView = this.m;
                    if (nativeExpressView != null) {
                        if (nativeExpressView.getClickListener() != null) {
                            this.m.getClickListener().b((View)shadowImageView2);
                        }
                        if (this.m.getClickCreativeListener() != null) {
                            this.m.getClickCreativeListener().b((View)shadowImageView2);
                        }
                    }
                }
                if ((shadowImageView = this.p) != null) {
                    shadowImageView.setOnClickListener(new View.OnClickListener(){

                        public void onClick(View view) {
                            if (VastBannerBackupView.this.o != null) {
                                boolean bl = true ^ VastBannerBackupView.this.o.i();
                                VastBannerBackupView vastBannerBackupView = VastBannerBackupView.this;
                                int n2 = bl ? s.d(vastBannerBackupView.getContext(), "tt_mute_wrapper") : s.d(vastBannerBackupView.getContext(), "tt_unmute_wrapper");
                                VastBannerBackupView.this.o.setIsQuiet(bl);
                                VastBannerBackupView.this.p.setImageResource(n2);
                                if (VastBannerBackupView.this.c != null && VastBannerBackupView.this.c.au() != null && VastBannerBackupView.this.c.au().a() != null) {
                                    if (bl) {
                                        VastBannerBackupView.this.c.au().a().h(VastBannerBackupView.this.r);
                                        return;
                                    }
                                    VastBannerBackupView.this.c.au().a().i(VastBannerBackupView.this.r);
                                }
                            }
                        }
                    });
                }
                RatioFrameLayout ratioFrameLayout = a2.b;
                if (this.c != null && this.c.au() != null && ratioFrameLayout != null) {
                    int n3 = this.c.au().l();
                    float f2 = this.c.au().m();
                    if (n3 > 0 && f2 > 0.0f) {
                        ratioFrameLayout.setRatio((float)n3 / f2);
                    } else if (n2 == 15) {
                        ratioFrameLayout.setRatio(0.5625f);
                    } else if (n2 == 5) {
                        ratioFrameLayout.setRatio(1.7777778f);
                    } else {
                        ratioFrameLayout.setRatio(1.0f);
                    }
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                if (nativeVideoTsView != null && ratioFrameLayout != null) {
                    ratioFrameLayout.addView((View)nativeVideoTsView, (ViewGroup.LayoutParams)layoutParams);
                    nativeVideoTsView.setTag(520093762, (Object)true);
                }
                this.a((View)nativeVideoTsView, true);
                this.a((View)this, true);
                this.a((View)ratioFrameLayout);
            }
        }
    }

    private a h() {
        a a2 = new a();
        a2.a = new FrameLayout(this.b);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        a2.a.setLayoutParams(layoutParams);
        a2.b = new RatioFrameLayout(this.b);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        a2.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        a2.a.addView((View)a2.b);
        int n2 = ad.b(this.b, 20.0f);
        int n3 = ad.b(this.b, 5.0f);
        a2.c = new ShadowImageView(this.b);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(n2, n2);
        layoutParams3.setMargins(n3, n3, n3, n3);
        a2.c.setScaleType(ImageView.ScaleType.CENTER);
        a2.c.setImageDrawable(s.c(this.b, "tt_mute_wrapper"));
        a2.c.setBackground(s.c(this.b, "tt_mute_btn_bg"));
        a2.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        a2.a.addView((View)a2.c);
        a2.d = new ShadowImageView(this.b);
        a2.d.setId(520093697);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(n2, n2);
        layoutParams4.gravity = 8388613;
        int n4 = ad.b(this.b, 7.0f);
        int n5 = ad.b(this.b, 3.0f);
        layoutParams4.setMargins(n4, n4, n4, n4);
        a2.d.setScaleType(ImageView.ScaleType.FIT_CENTER);
        a2.d.setPadding(n5, n5, n5, n5);
        a2.d.setImageDrawable(s.c(this.b, "tt_pangle_ad_close_drawable"));
        a2.d.setBackground(s.c(this.b, "tt_mute_btn_bg"));
        a2.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        a2.a.addView((View)a2.d);
        a2.e = new TTBackUpAdImageView(this.b);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 8388691;
        layoutParams5.setMargins(n3, n3, n3, n3);
        a2.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        a2.a.addView((View)a2.e);
        a2.f = new PAGImageView(this.b);
        int n6 = ad.b(this.b, 11.0f);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(n6, n6);
        layoutParams6.gravity = 8388693;
        layoutParams6.rightMargin = n3;
        layoutParams6.bottomMargin = n3;
        a2.f.setVisibility(8);
        a2.f.setScaleType(ImageView.ScaleType.FIT_CENTER);
        a2.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        a2.a.addView((View)a2.f);
        return a2;
    }

    @Override
    public void a() {
        if (this.e != null) {
            this.e.show();
            return;
        }
        if (this.d != null) {
            this.d.a();
            return;
        }
        TTDelegateActivity.a((q)this.c, (String)this.q);
    }

    public void a(int n2, int n3) {
        ShadowImageView shadowImageView = this.p;
        if (shadowImageView != null) {
            shadowImageView.setVisibility(8);
        }
    }

    public void a(long l2, long l3) {
        this.r = l2;
    }

    @Override
    protected void a(View view, int n2, m m2) {
        NativeExpressView nativeExpressView = this.m;
        if (nativeExpressView != null) {
            nativeExpressView.a(view, n2, m2);
            NativeVideoTsView nativeVideoTsView = this.o;
            if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() instanceof c) {
                ((c)this.o.getNativeVideoController()).G();
            }
        }
    }

    public void a(q q2, NativeExpressView nativeExpressView, com.com.bytedance.overseas.sdk.a.c c2) {
        this.setBackgroundColor(-16777216);
        this.c = q2;
        this.m = nativeExpressView;
        this.n = c2;
        this.f = "banner_ad";
        this.m.addView((View)this, new ViewGroup.LayoutParams(-2, -2));
        this.f();
    }

    public void a_() {
    }

    public void d_() {
    }

    public void e_() {
    }

    public void f_() {
        ShadowImageView shadowImageView = this.p;
        if (shadowImageView != null) {
            shadowImageView.setVisibility(8);
        }
    }

    public void g_() {
    }

    public long getVideoProgress() {
        return this.r;
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.s = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String string) {
        this.q = string;
    }

    private static class a {
        public FrameLayout a;
        public RatioFrameLayout b;
        public ShadowImageView c;
        public ShadowImageView d;
        public TTBackUpAdImageView e;
        public PAGImageView f;

        private a() {
        }
    }

}

