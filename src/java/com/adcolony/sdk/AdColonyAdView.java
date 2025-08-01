/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Rect
 *  android.net.Uri
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  com.adcolony.sdk.AdColonyAdViewActivity
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.z0
 *  com.iab.omid.library.adcolony.adsession.AdSession
 *  com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose
 *  java.io.File
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.util.HashMap
 */
package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.adcolony.sdk.AdColonyAdSize;
import com.adcolony.sdk.AdColonyAdViewActivity;
import com.adcolony.sdk.AdColonyAdViewListener;
import com.adcolony.sdk.b1;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.d;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.p0;
import com.adcolony.sdk.q;
import com.adcolony.sdk.z0;
import com.iab.omid.library.adcolony.adsession.AdSession;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import java.io.File;
import java.util.HashMap;

public class AdColonyAdView
extends FrameLayout {
    private com.adcolony.sdk.c a;
    private AdColonyAdViewListener b;
    private AdColonyAdSize c;
    private String d;
    private String e;
    private String f;
    private String g;
    private ImageView h;
    private p0 i;
    private h0 j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p = true;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private c v;

    AdColonyAdView(Context context, h0 h02, AdColonyAdViewListener adColonyAdViewListener) throws RuntimeException {
        com.adcolony.sdk.c c2;
        super(context);
        this.b = adColonyAdViewListener;
        this.e = adColonyAdViewListener.c();
        f1 f12 = h02.a();
        this.d = c0.h((f1)f12, (String)"id");
        this.f = c0.h((f1)f12, (String)"close_button_filepath");
        this.k = c0.b((f1)f12, (String)"trusted_demand_source");
        this.o = c0.b((f1)f12, (String)"close_button_snap_to_webview");
        this.t = c0.d((f1)f12, (String)"close_button_width");
        this.u = c0.d((f1)f12, (String)"close_button_height");
        this.a = c2 = (com.adcolony.sdk.c)((Object)com.adcolony.sdk.a.b().c().c().get((Object)this.d));
        if (c2 != null) {
            this.c = adColonyAdViewListener.a();
            this.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(this.a.d(), this.a.b()));
            this.setBackgroundColor(0);
            this.addView((View)this.a);
            return;
        }
        throw new RuntimeException("AdColonyAdView container cannot be null");
    }

    void a() {
        ImageView imageView;
        if (!this.k && !this.n) {
            return;
        }
        float f2 = com.adcolony.sdk.a.b().n().s();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int)(f2 * (float)this.c.getWidth()), (int)(f2 * (float)this.c.getHeight()));
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        b1 b12 = this.getWebView();
        if (b12 != null) {
            h0 h02 = new h0("WebView.set_bounds", 0);
            f1 f12 = c0.b();
            c0.b((f1)f12, (String)"x", (int)b12.getInitialX());
            c0.b((f1)f12, (String)"y", (int)b12.getInitialY());
            c0.b((f1)f12, (String)"width", (int)b12.getInitialWidth());
            c0.b((f1)f12, (String)"height", (int)b12.getInitialHeight());
            h02.b(f12);
            b12.a(h02);
            f1 f13 = c0.b();
            c0.a((f1)f13, (String)"ad_session_id", (String)this.d);
            new h0("MRAID.on_close", this.a.k(), f13).c();
        }
        if ((imageView = this.h) != null) {
            this.a.removeView((View)imageView);
            this.a.a((View)this.h);
        }
        this.addView((View)this.a);
        AdColonyAdViewListener adColonyAdViewListener = this.b;
        if (adColonyAdViewListener != null) {
            adColonyAdViewListener.onClosed(this);
        }
    }

    boolean b() {
        Context context;
        ImageView imageView;
        if (!this.k && !this.n) {
            if (this.j != null) {
                f1 f12 = c0.b();
                c0.b((f1)f12, (String)"success", (boolean)false);
                this.j.a(f12).c();
                this.j = null;
            }
            return false;
        }
        q q2 = com.adcolony.sdk.a.b().n();
        Rect rect = q2.w();
        int n2 = this.r;
        if (n2 <= 0) {
            n2 = rect.width();
        }
        int n3 = this.s;
        if (n3 <= 0) {
            n3 = rect.height();
        }
        int n4 = (rect.width() - n2) / 2;
        int n5 = (rect.height() - n3) / 2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height());
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        b1 b12 = this.getWebView();
        if (b12 != null) {
            h0 h02 = new h0("WebView.set_bounds", 0);
            f1 f13 = c0.b();
            c0.b((f1)f13, (String)"x", (int)n4);
            c0.b((f1)f13, (String)"y", (int)n5);
            c0.b((f1)f13, (String)"width", (int)n2);
            c0.b((f1)f13, (String)"height", (int)n3);
            h02.b(f13);
            b12.a(h02);
            float f2 = q2.s();
            f1 f14 = c0.b();
            c0.b((f1)f14, (String)"app_orientation", (int)z0.d((String)z0.f()));
            c0.b((f1)f14, (String)"width", (int)((int)((float)n2 / f2)));
            c0.b((f1)f14, (String)"height", (int)((int)((float)n3 / f2)));
            c0.b((f1)f14, (String)"x", (int)z0.a((View)b12));
            c0.b((f1)f14, (String)"y", (int)z0.b((View)b12));
            c0.a((f1)f14, (String)"ad_session_id", (String)this.d);
            new h0("MRAID.on_size_change", this.a.k(), f14).c();
        }
        if ((imageView = this.h) != null) {
            this.a.removeView((View)imageView);
        }
        if ((context = com.adcolony.sdk.a.a()) != null && !this.m && b12 != null) {
            ImageView imageView2;
            float f3 = com.adcolony.sdk.a.b().n().s();
            int n6 = (int)(f3 * (float)this.t);
            int n7 = (int)(f3 * (float)this.u);
            int n8 = this.o ? b12.getCurrentX() + b12.getCurrentWidth() : rect.width();
            int n9 = this.o ? b12.getCurrentY() : 0;
            this.h = imageView2 = new ImageView(context.getApplicationContext());
            imageView2.setImageURI(Uri.fromFile((File)new File(this.f)));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(n6, n7);
            layoutParams2.setMargins(n8 - n6, n9, 0, 0);
            this.h.setOnClickListener(new View.OnClickListener(this){

                public void onClick(View view) {
                    Context context2 = context;
                    if (context2 instanceof AdColonyAdViewActivity) {
                        ((AdColonyAdViewActivity)context2).b();
                    }
                }
            });
            this.a.addView((View)this.h, (ViewGroup.LayoutParams)layoutParams2);
            this.a.a((View)this.h, FriendlyObstructionPurpose.CLOSE_AD);
        }
        if (this.j != null) {
            f1 f15 = c0.b();
            c0.b((f1)f15, (String)"success", (boolean)true);
            this.j.a(f15).c();
            this.j = null;
        }
        return true;
    }

    boolean c() {
        return this.n;
    }

    boolean d() {
        return this.l;
    }

    public boolean destroy() {
        if (this.l) {
            new e0.a().a("Ignoring duplicate call to destroy().").a(e0.f);
            return false;
        }
        this.l = true;
        p0 p02 = this.i;
        if (p02 != null && p02.c() != null) {
            this.i.b();
        }
        z0.b((Runnable)new Runnable(){

            public void run() {
                Context context = com.adcolony.sdk.a.a();
                if (context instanceof AdColonyAdViewActivity) {
                    ((AdColonyAdViewActivity)context).b();
                }
                d d2 = com.adcolony.sdk.a.b().c();
                d2.a(AdColonyAdView.this.d);
                d2.a(AdColonyAdView.this.a);
                f1 f12 = c0.b();
                c0.a((f1)f12, (String)"id", (String)AdColonyAdView.this.d);
                new h0("AdSession.on_ad_view_destroyed", 1, f12).c();
                if (AdColonyAdView.this.v != null) {
                    AdColonyAdView.this.v.a();
                }
            }
        });
        return true;
    }

    void e() {
        b1 b12 = this.getWebView();
        if (this.i != null && b12 != null) {
            b12.f();
        }
    }

    public AdColonyAdSize getAdSize() {
        return this.c;
    }

    String getClickOverride() {
        return this.g;
    }

    com.adcolony.sdk.c getContainer() {
        return this.a;
    }

    public AdColonyAdViewListener getListener() {
        return this.b;
    }

    p0 getOmidManager() {
        return this.i;
    }

    int getOrientation() {
        return this.q;
    }

    boolean getTrustedDemandSource() {
        return this.k;
    }

    b1 getWebView() {
        com.adcolony.sdk.c c2 = this.a;
        if (c2 == null) {
            return null;
        }
        return (b1)((Object)c2.n().get((Object)2));
    }

    public String getZoneId() {
        return this.e;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.p && !this.l) {
            this.p = false;
            AdColonyAdViewListener adColonyAdViewListener = this.b;
            if (adColonyAdViewListener != null) {
                adColonyAdViewListener.onShow(this);
            }
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    void setClickOverride(String string) {
        this.g = string;
    }

    void setExpandMessage(h0 h02) {
        this.j = h02;
    }

    void setExpandedHeight(int n2) {
        this.s = (int)((float)n2 * com.adcolony.sdk.a.b().n().s());
    }

    void setExpandedWidth(int n2) {
        this.r = (int)((float)n2 * com.adcolony.sdk.a.b().n().s());
    }

    public void setListener(AdColonyAdViewListener adColonyAdViewListener) {
        this.b = adColonyAdViewListener;
    }

    void setNoCloseButton(boolean bl) {
        boolean bl2 = this.k && bl;
        this.m = bl2;
    }

    void setOmidManager(p0 p02) {
        this.i = p02;
    }

    void setOnDestroyListenerOrCall(c c2) {
        if (this.l) {
            c2.a();
            return;
        }
        this.v = c2;
    }

    void setOrientation(int n2) {
        this.q = n2;
    }

    void setUserInteraction(boolean bl) {
        this.n = bl;
    }

    static interface c {
        public void a();
    }

}

