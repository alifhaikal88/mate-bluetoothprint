/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Typeface
 *  android.text.Editable
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.EditText
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.adcolony.sdk.AdColonyAdView
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.j0
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.z0
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Map
 */
package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.z0;
import java.util.ArrayList;
import java.util.Map;

class u
extends EditText {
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

    u(Context context, h0 h02, int n2, com.adcolony.sdk.c c2) {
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
        f1 f12 = this.p.a();
        this.k = c0.h((f1)f12, (String)"ad_session_id");
        this.b = c0.d((f1)f12, (String)"x");
        this.c = c0.d((f1)f12, (String)"y");
        this.d = c0.d((f1)f12, (String)"width");
        this.e = c0.d((f1)f12, (String)"height");
        this.g = c0.d((f1)f12, (String)"font_family");
        this.f = c0.d((f1)f12, (String)"font_style");
        this.h = c0.d((f1)f12, (String)"font_size");
        this.l = c0.h((f1)f12, (String)"background_color");
        this.m = c0.h((f1)f12, (String)"font_color");
        this.n = c0.h((f1)f12, (String)"text");
        this.i = c0.d((f1)f12, (String)"align_x");
        this.j = c0.d((f1)f12, (String)"align_y");
        this.setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.d, this.e);
        layoutParams.setMargins(this.b, this.c, 0, 0);
        layoutParams.gravity = 0;
        this.o.addView((View)this, (ViewGroup.LayoutParams)layoutParams);
        int n2 = this.g;
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 == 3) {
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
        int n3 = this.f;
        if (n3 != 0) {
            if (n3 != 1) {
                if (n3 != 2) {
                    if (n3 == 3) {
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
        this.setText((CharSequence)this.n);
        this.setTextSize((float)this.h);
        this.setGravity(this.a(true, this.i) | this.a(false, this.j));
        if (!this.l.equals((Object)"")) {
            this.setBackgroundColor(z0.f((String)this.l));
        }
        if (!this.m.equals((Object)"")) {
            this.setTextColor(z0.f((String)this.m));
        }
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_visible", new j0(){

            public void a(h0 h02) {
                if (u.this.c(h02)) {
                    u.this.k(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_bounds", new j0(){

            public void a(h0 h02) {
                if (u.this.c(h02)) {
                    u.this.e(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_font_color", new j0(){

            public void a(h0 h02) {
                if (u.this.c(h02)) {
                    u.this.f(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_background_color", new j0(){

            public void a(h0 h02) {
                if (u.this.c(h02)) {
                    u.this.d(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_typeface", new j0(){

            public void a(h0 h02) {
                if (u.this.c(h02)) {
                    u.this.j(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_font_size", new j0(){

            public void a(h0 h02) {
                if (u.this.c(h02)) {
                    u.this.g(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_font_style", new j0(){

            public void a(h0 h02) {
                if (u.this.c(h02)) {
                    u.this.h(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.get_text", new j0(){

            public void a(h0 h02) {
                if (u.this.c(h02)) {
                    u.this.b(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.set_text", new j0(){

            public void a(h0 h02) {
                if (u.this.c(h02)) {
                    u.this.i(h02);
                }
            }
        }, true));
        this.o.i().add((Object)com.adcolony.sdk.a.a("TextView.align", new j0(){

            public void a(h0 h02) {
                if (u.this.c(h02)) {
                    u.this.a(h02);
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
        this.i = c0.d((f1)f12, (String)"x");
        this.j = c0.d((f1)f12, (String)"y");
        this.setGravity(this.a(true, this.i) | this.a(false, this.j));
    }

    void b(h0 h02) {
        f1 f12 = c0.b();
        c0.a((f1)f12, (String)"text", (String)this.getText().toString());
        h02.a(f12).c();
    }

    boolean c(h0 h02) {
        f1 f12 = h02.a();
        return c0.d((f1)f12, (String)"id") == this.a && c0.d((f1)f12, (String)"container_id") == this.o.c() && c0.h((f1)f12, (String)"ad_session_id").equals((Object)this.o.a());
    }

    void d(h0 h02) {
        String string2;
        this.l = string2 = c0.h((f1)h02.a(), (String)"background_color");
        this.setBackgroundColor(z0.f((String)string2));
    }

    void e(h0 h02) {
        f1 f12 = h02.a();
        this.b = c0.d((f1)f12, (String)"x");
        this.c = c0.d((f1)f12, (String)"y");
        this.d = c0.d((f1)f12, (String)"width");
        this.e = c0.d((f1)f12, (String)"height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.getLayoutParams();
        layoutParams.setMargins(this.b, this.c, 0, 0);
        layoutParams.width = this.d;
        layoutParams.height = this.e;
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    void f(h0 h02) {
        String string2;
        this.m = string2 = c0.h((f1)h02.a(), (String)"font_color");
        this.setTextColor(z0.f((String)string2));
    }

    void g(h0 h02) {
        int n2;
        this.h = n2 = c0.d((f1)h02.a(), (String)"font_size");
        this.setTextSize((float)n2);
    }

    void h(h0 h02) {
        int n2;
        this.f = n2 = c0.d((f1)h02.a(), (String)"font_style");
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
        String string2;
        this.n = string2 = c0.h((f1)h02.a(), (String)"text");
        this.setText((CharSequence)string2);
    }

    void j(h0 h02) {
        int n2;
        this.g = n2 = c0.d((f1)h02.a(), (String)"font_family");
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
        if (c0.b((f1)h02.a(), (String)"visible")) {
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
        c0.b((f1)f12, (String)"view_id", (int)this.a);
        c0.a((f1)f12, (String)"ad_session_id", (String)this.k);
        c0.b((f1)f12, (String)"container_x", (int)(n3 + this.b));
        c0.b((f1)f12, (String)"container_y", (int)(n4 + this.c));
        c0.b((f1)f12, (String)"view_x", (int)n3);
        c0.b((f1)f12, (String)"view_y", (int)n4);
        c0.b((f1)f12, (String)"id", (int)this.o.c());
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 5) {
                            if (n2 != 6) {
                                return true;
                            }
                            int n5 = (65280 & motionEvent.getAction()) >> 8;
                            c0.b((f1)f12, (String)"container_x", (int)((int)motionEvent.getX(n5) + this.b));
                            c0.b((f1)f12, (String)"container_y", (int)((int)motionEvent.getY(n5) + this.c));
                            c0.b((f1)f12, (String)"view_x", (int)((int)motionEvent.getX(n5)));
                            c0.b((f1)f12, (String)"view_y", (int)((int)motionEvent.getY(n5)));
                            if (!this.o.p()) {
                                k2.a((AdColonyAdView)d2.d().get((Object)this.k));
                            }
                            new h0("AdContainer.on_touch_ended", this.o.k(), f12).c();
                            return true;
                        }
                        int n6 = (65280 & motionEvent.getAction()) >> 8;
                        c0.b((f1)f12, (String)"container_x", (int)((int)motionEvent.getX(n6) + this.b));
                        c0.b((f1)f12, (String)"container_y", (int)((int)motionEvent.getY(n6) + this.c));
                        c0.b((f1)f12, (String)"view_x", (int)((int)motionEvent.getX(n6)));
                        c0.b((f1)f12, (String)"view_y", (int)((int)motionEvent.getY(n6)));
                        new h0("AdContainer.on_touch_began", this.o.k(), f12).c();
                        return true;
                    }
                    new h0("AdContainer.on_touch_cancelled", this.o.k(), f12).c();
                    return true;
                }
                new h0("AdContainer.on_touch_moved", this.o.k(), f12).c();
                return true;
            }
            if (!this.o.p()) {
                k2.a((AdColonyAdView)d2.d().get((Object)this.k));
            }
            new h0("AdContainer.on_touch_ended", this.o.k(), f12).c();
            return true;
        }
        new h0("AdContainer.on_touch_began", this.o.k(), f12).c();
        return true;
    }

}

