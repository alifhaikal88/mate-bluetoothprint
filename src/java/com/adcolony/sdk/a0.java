/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.k
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Map
 */
package com.adcolony.sdk;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.d;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.q;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;

class a0
extends ImageView {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;
    private boolean h;
    private String i;
    private String j;
    private h0 k;
    private com.adcolony.sdk.c l;

    a0(Context context, h0 h02, int n2, com.adcolony.sdk.c c2) {
        super(context);
        this.a = n2;
        this.k = h02;
        this.l = c2;
    }

    private boolean a(h0 h02) {
        f1 f12 = h02.a();
        return c0.d(f12, "id") == this.a && c0.d(f12, "container_id") == this.l.c() && c0.h(f12, "ad_session_id").equals((Object)this.l.a());
    }

    private void b(h0 h02) {
        f1 f12 = h02.a();
        this.b = c0.d(f12, "x");
        this.c = c0.d(f12, "y");
        this.d = c0.d(f12, "width");
        this.e = c0.d(f12, "height");
        if (this.f) {
            int n2;
            float f2 = com.adcolony.sdk.a.b().n().s() * (float)this.e / (float)this.getDrawable().getIntrinsicHeight();
            this.e = (int)(f2 * (float)this.getDrawable().getIntrinsicHeight());
            this.d = n2 = (int)(f2 * (float)this.getDrawable().getIntrinsicWidth());
            this.b -= n2;
            this.c -= this.e;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.getLayoutParams();
        layoutParams.setMargins(this.b, this.c, 0, 0);
        layoutParams.width = this.d;
        layoutParams.height = this.e;
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    private void c(h0 h02) {
        this.i = c0.h(h02.a(), "filepath");
        this.setImageURI(Uri.fromFile((File)new File(this.i)));
    }

    private void d(h0 h02) {
        if (c0.b(h02.a(), "visible")) {
            this.setVisibility(0);
            return;
        }
        this.setVisibility(4);
    }

    void a() {
        f1 f12 = this.k.a();
        this.j = c0.h(f12, "ad_session_id");
        this.b = c0.d(f12, "x");
        this.c = c0.d(f12, "y");
        this.d = c0.d(f12, "width");
        this.e = c0.d(f12, "height");
        this.i = c0.h(f12, "filepath");
        this.f = c0.b(f12, "dpi");
        this.g = c0.b(f12, "invert_y");
        this.h = c0.b(f12, "wrap_content");
        this.setImageURI(Uri.fromFile((File)new File(this.i)));
        if (this.f) {
            int n2;
            float f2 = com.adcolony.sdk.a.b().n().s() * (float)this.e / (float)this.getDrawable().getIntrinsicHeight();
            this.e = (int)(f2 * (float)this.getDrawable().getIntrinsicHeight());
            this.d = n2 = (int)(f2 * (float)this.getDrawable().getIntrinsicWidth());
            this.b -= n2;
            int n3 = this.g ? this.c + this.e : this.c - this.e;
            this.c = n3;
        }
        this.setVisibility(4);
        FrameLayout.LayoutParams layoutParams = this.h ? new FrameLayout.LayoutParams(-2, -2) : new FrameLayout.LayoutParams(this.d, this.e);
        layoutParams.setMargins(this.b, this.c, 0, 0);
        layoutParams.gravity = 0;
        this.l.addView((View)this, (ViewGroup.LayoutParams)layoutParams);
        this.l.i().add((Object)com.adcolony.sdk.a.a("ImageView.set_visible", new j0(){

            @Override
            public void a(h0 h02) {
                if (a0.this.a(h02)) {
                    a0.this.d(h02);
                }
            }
        }, true));
        this.l.i().add((Object)com.adcolony.sdk.a.a("ImageView.set_bounds", new j0(){

            @Override
            public void a(h0 h02) {
                if (a0.this.a(h02)) {
                    a0.this.b(h02);
                }
            }
        }, true));
        this.l.i().add((Object)com.adcolony.sdk.a.a("ImageView.set_image", new j0(){

            @Override
            public void a(h0 h02) {
                if (a0.this.a(h02)) {
                    a0.this.c(h02);
                }
            }
        }, true));
        this.l.j().add((Object)"ImageView.set_visible");
        this.l.j().add((Object)"ImageView.set_bounds");
        this.l.j().add((Object)"ImageView.set_image");
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        k k2 = com.adcolony.sdk.a.b();
        d d2 = k2.c();
        int n2 = 255 & motionEvent.getAction();
        if (n2 != 0 && n2 != 1 && n2 != 3 && n2 != 2 && n2 != 5 && n2 != 6) {
            return false;
        }
        int n3 = (int)motionEvent.getX();
        int n4 = (int)motionEvent.getY();
        f1 f12 = c0.b();
        c0.b(f12, "view_id", this.a);
        c0.a(f12, "ad_session_id", this.j);
        c0.b(f12, "container_x", n3 + this.b);
        c0.b(f12, "container_y", n4 + this.c);
        c0.b(f12, "view_x", n3);
        c0.b(f12, "view_y", n4);
        c0.b(f12, "id", this.l.getId());
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 5) {
                            if (n2 == 6) {
                                int n5 = (65280 & motionEvent.getAction()) >> 8;
                                int n6 = (int)motionEvent.getX(n5);
                                int n7 = (int)motionEvent.getY(n5);
                                c0.b(f12, "container_x", (int)motionEvent.getX(n5) + this.b);
                                c0.b(f12, "container_y", (int)motionEvent.getY(n5) + this.c);
                                c0.b(f12, "view_x", (int)motionEvent.getX(n5));
                                c0.b(f12, "view_y", (int)motionEvent.getY(n5));
                                if (!this.l.p()) {
                                    k2.a((AdColonyAdView)((Object)d2.d().get((Object)this.j)));
                                }
                                if (n6 > 0 && n6 < this.d && n7 > 0 && n7 < this.e) {
                                    new h0("AdContainer.on_touch_ended", this.l.k(), f12).c();
                                } else {
                                    new h0("AdContainer.on_touch_cancelled", this.l.k(), f12).c();
                                }
                            }
                        } else {
                            int n8 = (65280 & motionEvent.getAction()) >> 8;
                            c0.b(f12, "container_x", (int)motionEvent.getX(n8) + this.b);
                            c0.b(f12, "container_y", (int)motionEvent.getY(n8) + this.c);
                            c0.b(f12, "view_x", (int)motionEvent.getX(n8));
                            c0.b(f12, "view_y", (int)motionEvent.getY(n8));
                            new h0("AdContainer.on_touch_began", this.l.k(), f12).c();
                        }
                    } else {
                        new h0("AdContainer.on_touch_cancelled", this.l.k(), f12).c();
                    }
                } else {
                    new h0("AdContainer.on_touch_moved", this.l.k(), f12).c();
                }
            } else {
                if (!this.l.p()) {
                    k2.a((AdColonyAdView)((Object)d2.d().get((Object)this.j)));
                }
                if (n3 > 0 && n3 < this.d && n4 > 0 && n4 < this.e) {
                    new h0("AdContainer.on_touch_ended", this.l.k(), f12).c();
                } else {
                    new h0("AdContainer.on_touch_cancelled", this.l.k(), f12).c();
                }
            }
        } else {
            new h0("AdContainer.on_touch_began", this.l.k(), f12).c();
        }
        return true;
    }

}

