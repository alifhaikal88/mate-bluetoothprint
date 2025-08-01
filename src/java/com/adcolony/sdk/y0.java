/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Typeface
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.k
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Map
 */
package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.q;
import com.adcolony.sdk.z0;
import java.util.ArrayList;
import java.util.Map;

class y0
extends Button {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private String k;
    private String l;
    private String m;
    private String n;
    private com.adcolony.sdk.c o;
    private h0 p;

    y0(Context context, int n2, h0 h02, int n3, com.adcolony.sdk.c c2) {
        super(context, null, n2);
        this.a = n3;
        this.p = h02;
        this.o = c2;
    }

    y0(Context context, h0 h02, int n2, com.adcolony.sdk.c c2) {
        super(context);
        this.a = n2;
        this.p = h02;
        this.o = c2;
    }

    int a(boolean bl, int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    return 17;
                }
                if (bl) {
                    return 8388613;
                }
                return 80;
            }
            if (bl) {
                return 8388611;
            }
            return 48;
        }
        if (bl) {
            return 1;
        }
        return 16;
    }

    void a() {
        int n2;
        int n3;
        f1 f12 = this.p.a();
        this.n = c0.h(f12, "ad_session_id");
        this.b = c0.d(f12, "x");
        this.c = c0.d(f12, "y");
        this.d = c0.d(f12, "width");
        this.e = c0.d(f12, "height");
        this.g = c0.d(f12, "font_family");
        this.f = c0.d(f12, "font_style");
        this.h = c0.d(f12, "font_size");
        this.k = c0.h(f12, "background_color");
        this.l = c0.h(f12, "font_color");
        this.m = c0.h(f12, "text");
        this.i = c0.d(f12, "align_x");
        this.j = c0.d(f12, "align_y");
        k k2 = com.adcolony.sdk.a.b();
        if (this.m.equals((Object)"")) {
            this.m = "Learn More";
        }
        this.setVisibility(4);
        FrameLayout.LayoutParams layoutParams = c0.b(f12, "wrap_content") ? new FrameLayout.LayoutParams(-2, -2) : new FrameLayout.LayoutParams(this.d, this.e);
        layoutParams.gravity = 0;
        this.setText((CharSequence)this.m);
        this.setTextSize((float)this.h);
        if (c0.b(f12, "overlay")) {
            this.b = 0;
            this.c = 0;
            n3 = (int)(6.0f * k2.n().s());
            n2 = (int)(6.0f * k2.n().s());
            int n4 = (int)(4.0f * k2.n().s());
            this.setPadding(n4, n4, n4, n4);
            layoutParams.gravity = 8388693;
        } else {
            n3 = 0;
            n2 = 0;
        }
        layoutParams.setMargins(this.b, this.c, n3, n2);
        this.o.addView((View)this, (ViewGroup.LayoutParams)layoutParams);
        int n5 = this.g;
        if (n5 != 0) {
            if (n5 != 1) {
                if (n5 != 2) {
                    if (n5 == 3) {
                        this.setTypeface(Typeface.MONOSPACE);
                    }
                } else {
                    this.setTypeface(Typeface.SANS_SERIF);
                }
            } else {
                this.setTypeface(Typeface.SERIF);
            }
        } else {
            this.setTypeface(Typeface.DEFAULT);
        }
        int n6 = this.f;
        if (n6 != 0) {
            if (n6 != 1) {
                if (n6 != 2) {
                    if (n6 == 3) {
                        this.setTypeface(this.getTypeface(), 3);
                    }
                } else {
                    this.setTypeface(this.getTypeface(), 2);
                }
            } else {
                this.setTypeface(this.getTypeface(), 1);
            }
        } else {
            this.setTypeface(this.getTypeface(), 0);
        }
        this.setGravity(this.a(true, this.i) | this.a(false, this.j));
        if (!this.k.equals((Object)"")) {
            this.setBackgroundColor(z0.f(this.k));
        }
        if (!this.l.equals((Object)"")) {
            this.setTextColor(z0.f(this.l));
        }
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_visible", new j0(){

            @Override
            public void a(h0 h02) {
                if (y0.this.c(h02)) {
                    y0.this.k(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_bounds", new j0(){

            @Override
            public void a(h0 h02) {
                if (y0.this.c(h02)) {
                    y0.this.e(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_font_color", new j0(){

            @Override
            public void a(h0 h02) {
                if (y0.this.c(h02)) {
                    y0.this.f(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_background_color", new j0(){

            @Override
            public void a(h0 h02) {
                if (y0.this.c(h02)) {
                    y0.this.d(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_typeface", new j0(){

            @Override
            public void a(h0 h02) {
                if (y0.this.c(h02)) {
                    y0.this.j(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_font_size", new j0(){

            @Override
            public void a(h0 h02) {
                if (y0.this.c(h02)) {
                    y0.this.g(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_font_style", new j0(){

            @Override
            public void a(h0 h02) {
                if (y0.this.c(h02)) {
                    y0.this.h(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.get_text", new j0(){

            @Override
            public void a(h0 h02) {
                if (y0.this.c(h02)) {
                    y0.this.b(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_text", new j0(){

            @Override
            public void a(h0 h02) {
                if (y0.this.c(h02)) {
                    y0.this.i(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.align", new j0(){

            @Override
            public void a(h0 h02) {
                if (y0.this.c(h02)) {
                    y0.this.a(h02);
                }
            }
        }, true));
        this.o.j().add((Object)"TextView.set_visible");
        this.o.j().add((Object)"TextView.set_bounds");
        this.o.j().add((Object)"TextView.set_font_color");
        this.o.j().add((Object)"TextView.set_background_color");
        this.o.j().add((Object)"TextView.set_typeface");
        this.o.j().add((Object)"TextView.set_font_size");
        this.o.j().add((Object)"TextView.set_font_style");
        this.o.j().add((Object)"TextView.get_text");
        this.o.j().add((Object)"TextView.set_text");
        this.o.j().add((Object)"TextView.align");
    }

    void a(h0 h02) {
        f1 f12 = h02.a();
        this.i = c0.d(f12, "x");
        this.j = c0.d(f12, "y");
        this.setGravity(this.a(true, this.i) | this.a(false, this.j));
    }

    void b(h0 h02) {
        f1 f12 = c0.b();
        c0.a(f12, "text", this.getText().toString());
        h02.a(f12).c();
    }

    boolean c(h0 h02) {
        f1 f12 = h02.a();
        return c0.d(f12, "id") == this.a && c0.d(f12, "container_id") == this.o.c() && c0.h(f12, "ad_session_id").equals((Object)this.o.a());
    }

    void d(h0 h02) {
        String string;
        this.k = string = c0.h(h02.a(), "background_color");
        this.setBackgroundColor(z0.f(string));
    }

    void e(h0 h02) {
        f1 f12 = h02.a();
        this.b = c0.d(f12, "x");
        this.c = c0.d(f12, "y");
        this.d = c0.d(f12, "width");
        this.e = c0.d(f12, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.getLayoutParams();
        layoutParams.setMargins(this.b, this.c, 0, 0);
        layoutParams.width = this.d;
        layoutParams.height = this.e;
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    void f(h0 h02) {
        String string;
        this.l = string = c0.h(h02.a(), "font_color");
        this.setTextColor(z0.f(string));
    }

    void g(h0 h02) {
        int n2;
        this.h = n2 = c0.d(h02.a(), "font_size");
        this.setTextSize((float)n2);
    }

    void h(h0 h02) {
        int n2;
        this.f = n2 = c0.d(h02.a(), "font_style");
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        return;
                    }
                    this.setTypeface(this.getTypeface(), 3);
                    return;
                }
                this.setTypeface(this.getTypeface(), 2);
                return;
            }
            this.setTypeface(this.getTypeface(), 1);
            return;
        }
        this.setTypeface(this.getTypeface(), 0);
    }

    void i(h0 h02) {
        String string;
        this.m = string = c0.h(h02.a(), "text");
        this.setText((CharSequence)string);
    }

    void j(h0 h02) {
        int n2;
        this.g = n2 = c0.d(h02.a(), "font_family");
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        return;
                    }
                    this.setTypeface(Typeface.MONOSPACE);
                    return;
                }
                this.setTypeface(Typeface.SANS_SERIF);
                return;
            }
            this.setTypeface(Typeface.SERIF);
            return;
        }
        this.setTypeface(Typeface.DEFAULT);
    }

    void k(h0 h02) {
        if (c0.b(h02.a(), "visible")) {
            this.setVisibility(0);
            return;
        }
        this.setVisibility(4);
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
        com.adcolony.sdk.d d2 = k2.c();
        int n2 = 255 & motionEvent.getAction();
        if (n2 != 0 && n2 != 1 && n2 != 3 && n2 != 2 && n2 != 5 && n2 != 6) {
            return false;
        }
        int n3 = (int)motionEvent.getX();
        int n4 = (int)motionEvent.getY();
        f1 f12 = c0.b();
        c0.b(f12, "view_id", this.a);
        c0.a(f12, "ad_session_id", this.n);
        c0.b(f12, "container_x", n3 + this.b);
        c0.b(f12, "container_y", n4 + this.c);
        c0.b(f12, "view_x", n3);
        c0.b(f12, "view_y", n4);
        c0.b(f12, "id", this.o.getId());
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
                                if (!this.o.p()) {
                                    k2.a((AdColonyAdView)((Object)d2.d().get((Object)this.n)));
                                }
                                if (n6 > 0 && n6 < this.getWidth() && n7 > 0 && n7 < this.getHeight()) {
                                    new h0("AdContainer.on_touch_ended", this.o.k(), f12).c();
                                } else {
                                    new h0("AdContainer.on_touch_cancelled", this.o.k(), f12).c();
                                }
                            }
                        } else {
                            int n8 = (65280 & motionEvent.getAction()) >> 8;
                            c0.b(f12, "container_x", (int)motionEvent.getX(n8) + this.b);
                            c0.b(f12, "container_y", (int)motionEvent.getY(n8) + this.c);
                            c0.b(f12, "view_x", (int)motionEvent.getX(n8));
                            c0.b(f12, "view_y", (int)motionEvent.getY(n8));
                            new h0("AdContainer.on_touch_began", this.o.k(), f12).c();
                        }
                    } else {
                        new h0("AdContainer.on_touch_cancelled", this.o.k(), f12).c();
                    }
                } else {
                    new h0("AdContainer.on_touch_moved", this.o.k(), f12).c();
                }
            } else {
                if (!this.o.p()) {
                    k2.a((AdColonyAdView)((Object)d2.d().get((Object)this.n)));
                }
                if (n3 > 0 && n3 < this.getWidth() && n4 > 0 && n4 < this.getHeight()) {
                    new h0("AdContainer.on_touch_ended", this.o.k(), f12).c();
                } else {
                    new h0("AdContainer.on_touch_cancelled", this.o.k(), f12).c();
                }
            }
        } else {
            new h0("AdContainer.on_touch_began", this.o.k(), f12).c();
        }
        return true;
    }

}

