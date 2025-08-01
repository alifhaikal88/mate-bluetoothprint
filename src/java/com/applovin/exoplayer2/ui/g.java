/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.content.res.Resources$Theme
 *  android.content.res.TypedArray
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.Matrix
 *  android.graphics.RectF
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Looper
 *  android.util.AttributeSet
 *  android.util.Pair
 *  android.view.KeyEvent
 *  android.view.LayoutInflater
 *  android.view.MotionEvent
 *  android.view.SurfaceView
 *  android.view.TextureView
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnLayoutChangeListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  android.widget.TextView
 *  androidx.core.content.ContextCompat
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ak
 *  com.applovin.exoplayer2.am
 *  com.applovin.exoplayer2.an
 *  com.applovin.exoplayer2.an$a
 *  com.applovin.exoplayer2.an$b
 *  com.applovin.exoplayer2.an$b$-CC
 *  com.applovin.exoplayer2.an$c
 *  com.applovin.exoplayer2.an$d
 *  com.applovin.exoplayer2.an$d$-CC
 *  com.applovin.exoplayer2.an$e
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.ba$a
 *  com.applovin.exoplayer2.g.a
 *  com.applovin.exoplayer2.h.ad
 *  com.applovin.exoplayer2.i
 *  com.applovin.exoplayer2.j.g
 *  com.applovin.exoplayer2.j.h
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.k
 *  com.applovin.exoplayer2.l.u
 *  com.applovin.exoplayer2.m.o
 *  com.applovin.exoplayer2.o
 *  com.applovin.exoplayer2.ui.SubtitleView
 *  com.applovin.exoplayer2.v
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$color
 *  com.applovin.sdk.R$drawable
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.applovin.sdk.R$string
 *  com.applovin.sdk.R$styleable
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Constructor
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.ak;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.i;
import com.applovin.exoplayer2.j.h;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.k;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.o;
import com.applovin.exoplayer2.ui.AspectRatioFrameLayout;
import com.applovin.exoplayer2.ui.SubtitleView;
import com.applovin.exoplayer2.ui.f;
import com.applovin.exoplayer2.v;
import com.applovin.sdk.R;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

public class g
extends FrameLayout {
    private boolean A;
    private final a a;
    private final AspectRatioFrameLayout b;
    private final View c;
    private final View d;
    private final boolean e;
    private final ImageView f;
    private final SubtitleView g;
    private final View h;
    private final TextView i;
    private final f j;
    private final FrameLayout k;
    private final FrameLayout l;
    private an m;
    private boolean n;
    private f.d o;
    private boolean p;
    private Drawable q;
    private int r;
    private boolean s;
    private k<? super ak> t;
    private CharSequence u;
    private int v;
    private boolean w;
    private boolean x;
    private boolean y;
    private int z;

    public g(Context context) {
        this(context, null);
    }

    public g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public g(Context var1_1, AttributeSet var2_2, int var3_3) {
        block27 : {
            block26 : {
                super(var1_1, var2_2, var3_3);
                this.a = var4_4 = new a();
                if (this.isInEditMode()) {
                    this.b = null;
                    this.c = null;
                    this.d = null;
                    this.e = false;
                    this.f = null;
                    this.g = null;
                    this.h = null;
                    this.i = null;
                    this.j = null;
                    this.k = null;
                    this.l = null;
                    var54_5 = new ImageView(var1_1);
                    if (ai.a >= 23) {
                        g.a(this.getResources(), var54_5);
                    } else {
                        g.b(this.getResources(), var54_5);
                    }
                    this.addView((View)var54_5);
                    return;
                }
                var5_6 = R.layout.applovin_exo_player_view;
                if (var2_2 != null) {
                    var40_7 = var1_1.getTheme().obtainStyledAttributes(var2_2, R.styleable.AppLovinPlayerView, var3_3, 0);
                    try {
                        var42_8 = var40_7.hasValue(R.styleable.AppLovinPlayerView_al_shutter_background_color);
                        var43_9 = var40_7.getColor(R.styleable.AppLovinPlayerView_al_shutter_background_color, 0);
                        var44_10 = var40_7.getResourceId(R.styleable.AppLovinPlayerView_al_player_layout_id, var5_6);
                        var45_11 = var40_7.getBoolean(R.styleable.AppLovinPlayerView_al_use_artwork, true);
                        var46_12 = var40_7.getResourceId(R.styleable.AppLovinPlayerView_al_default_artwork, 0);
                        var47_13 = var40_7.getBoolean(R.styleable.AppLovinPlayerView_al_use_controller, true);
                        var48_14 = var40_7.getInt(R.styleable.AppLovinPlayerView_al_surface_type, 1);
                        var49_15 = var40_7.getInt(R.styleable.AppLovinPlayerView_al_resize_mode, 0);
                        var50_16 = var40_7.getInt(R.styleable.AppLovinPlayerView_al_show_timeout, 5000);
                        var51_17 = var40_7.getBoolean(R.styleable.AppLovinPlayerView_al_hide_on_touch, true);
                        var52_18 = var40_7.getBoolean(R.styleable.AppLovinPlayerView_al_auto_show, true);
                        var10_19 = var40_7.getInteger(R.styleable.AppLovinPlayerView_al_show_buffering, 0);
                        this.s = var40_7.getBoolean(R.styleable.AppLovinPlayerView_al_keep_content_on_player_reset, this.s);
                        var53_20 = var40_7.getBoolean(R.styleable.AppLovinPlayerView_al_hide_during_ads, true);
                        var11_21 = var51_17;
                        var7_22 = var52_18;
                        var8_23 = var49_15;
                        var17_24 = var47_13;
                        var16_25 = var46_12;
                        var15_26 = var45_11;
                        var14_27 = var43_9;
                        var13_28 = var42_8;
                        var12_29 = var48_14;
                        var5_6 = var44_10;
                        var6_30 = var50_16;
                        var9_31 = var53_20;
                    }
                    finally {
                        var40_7.recycle();
                    }
                } else {
                    var6_30 = 5000;
                    var7_22 = true;
                    var8_23 = 0;
                    var9_31 = true;
                    var10_19 = 0;
                    var11_21 = true;
                    var12_29 = 1;
                    var13_28 = false;
                    var14_27 = 0;
                    var15_26 = true;
                    var16_25 = 0;
                    var17_24 = true;
                }
                LayoutInflater.from((Context)var1_1).inflate(var5_6, (ViewGroup)this);
                this.setDescendantFocusability(262144);
                this.b = var19_33 = (AspectRatioFrameLayout)this.findViewById(R.id.al_exo_content_frame);
                if (var19_33 != null) {
                    g.a(var19_33, var8_23);
                }
                this.c = var20_34 = this.findViewById(R.id.al_exo_shutter);
                if (var20_34 != null && var13_28) {
                    var20_34.setBackgroundColor(var14_27);
                }
                if (var19_33 == null || var12_29 == 0) break block26;
                var36_35 = new ViewGroup.LayoutParams(-1, -1);
                if (var12_29 == 2) ** GOTO lbl94
                if (var12_29 != 3) {
                    if (var12_29 != 4) {
                        this.d = new SurfaceView(var1_1);
                    } else {
                        try {
                            this.d = (View)Class.forName((String)"com.applovin.exoplayer2.m.i").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{var1_1});
                        }
                        catch (Exception var39_36) {
                            throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", (Throwable)var39_36);
                        }
                    }
                } else {
                    try {
                        this.d = (View)Class.forName((String)"com.applovin.exoplayer2.m.a.i").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{var1_1});
                        var37_37 = true;
                    }
                    catch (Exception var38_38) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", (Throwable)var38_38);
                    }
lbl94: // 1 sources:
                    this.d = new TextureView(var1_1);
                }
                var37_37 = false;
                this.d.setLayoutParams(var36_35);
                this.d.setOnClickListener((View.OnClickListener)var4_4);
                this.d.setClickable(false);
                var19_33.addView(this.d, 0);
                var21_39 = var37_37;
                break block27;
            }
            this.d = null;
            var21_39 = false;
        }
        this.e = var21_39;
        this.k = (FrameLayout)this.findViewById(R.id.al_exo_ad_overlay);
        this.l = (FrameLayout)this.findViewById(R.id.al_exo_overlay);
        this.f = var22_40 = (ImageView)this.findViewById(R.id.al_exo_artwork);
        var23_41 = var15_26 != false && var22_40 != null;
        this.p = var23_41;
        if (var16_25 != 0) {
            this.q = ContextCompat.getDrawable((Context)this.getContext(), (int)var16_25);
        }
        this.g = var24_42 = (SubtitleView)this.findViewById(R.id.al_exo_subtitles);
        if (var24_42 != null) {
            var24_42.d();
            var24_42.c();
        }
        this.h = var25_43 = this.findViewById(R.id.al_exo_buffering);
        if (var25_43 != null) {
            var25_43.setVisibility(8);
        }
        this.r = var10_19;
        this.i = var26_44 = (TextView)this.findViewById(R.id.al_exo_error_message);
        if (var26_44 != null) {
            var26_44.setVisibility(8);
        }
        var27_45 = (f)this.findViewById(R.id.al_exo_controller);
        var28_46 = this.findViewById(R.id.al_exo_controller_placeholder);
        if (var27_45 != null) {
            this.j = var27_45;
        } else if (var28_46 != null) {
            this.j = var29_47 = new f(var1_1, null, 0, var2_2);
            var29_47.setId(R.id.al_exo_controller);
            var29_47.setLayoutParams(var28_46.getLayoutParams());
            var30_48 = (ViewGroup)var28_46.getParent();
            var31_49 = var30_48.indexOfChild(var28_46);
            var30_48.removeView(var28_46);
            var30_48.addView((View)var29_47, var31_49);
        } else {
            this.j = null;
        }
        var32_50 = this.j;
        var33_51 = var32_50 != null ? var6_30 : 0;
        this.v = var33_51;
        this.y = var11_21;
        this.w = var7_22;
        this.x = var9_31;
        var34_52 = var17_24 != false && var32_50 != null;
        this.n = var34_52;
        this.b();
        this.m();
        var35_53 = this.j;
        if (var35_53 == null) return;
        var35_53.a(var4_4);
    }

    private static void a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R.drawable.applovin_exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(R.color.al_exo_edit_mode_background_color, null));
    }

    private static void a(AspectRatioFrameLayout aspectRatioFrameLayout, int n2) {
        aspectRatioFrameLayout.setResizeMode(n2);
    }

    private void a(boolean bl) {
        if (this.g() && this.x) {
            return;
        }
        if (this.c()) {
            boolean bl2 = this.j.c() && this.j.getShowTimeoutMs() <= 0;
            boolean bl3 = this.f();
            if (bl || bl2 || bl3) {
                this.b(bl3);
            }
        }
    }

    private boolean a(int n2) {
        return n2 == 19 || n2 == 270 || n2 == 22 || n2 == 271 || n2 == 20 || n2 == 269 || n2 == 21 || n2 == 268 || n2 == 23;
        {
        }
    }

    private boolean a(Drawable drawable2) {
        if (drawable2 != null) {
            int n2 = drawable2.getIntrinsicWidth();
            int n3 = drawable2.getIntrinsicHeight();
            if (n2 > 0 && n3 > 0) {
                float f2 = (float)n2 / (float)n3;
                this.a(this.b, f2);
                this.f.setImageDrawable(drawable2);
                this.f.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private boolean a(ac ac2) {
        if (ac2.l == null) {
            return false;
        }
        Bitmap bitmap = BitmapFactory.decodeByteArray((byte[])ac2.l, (int)0, (int)ac2.l.length);
        return this.a((Drawable)new BitmapDrawable(this.getResources(), bitmap));
    }

    private static void b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R.drawable.applovin_exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R.color.al_exo_edit_mode_background_color));
    }

    private static void b(TextureView textureView, int n2) {
        Matrix matrix = new Matrix();
        float f2 = textureView.getWidth();
        float f3 = textureView.getHeight();
        if (f2 != 0.0f && f3 != 0.0f && n2 != 0) {
            float f4 = f2 / 2.0f;
            float f5 = f3 / 2.0f;
            matrix.postRotate((float)n2, f4, f5);
            RectF rectF = new RectF(0.0f, 0.0f, f2, f3);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(f2 / rectF2.width(), f3 / rectF2.height(), f4, f5);
        }
        textureView.setTransform(matrix);
    }

    private void b(boolean bl) {
        if (!this.c()) {
            return;
        }
        f f2 = this.j;
        int n2 = bl ? 0 : this.v;
        f2.setShowTimeoutMs(n2);
        this.j.a();
    }

    private void c(boolean bl) {
        an an2 = this.m;
        if (an2 != null && !an2.P().a()) {
            if (bl && !this.s) {
                this.j();
            }
            h h2 = an2.Q();
            for (int i2 = 0; i2 < h2.a; ++i2) {
                com.applovin.exoplayer2.j.g g2 = h2.a(i2);
                if (g2 == null) continue;
                for (int i3 = 0; i3 < g2.e(); ++i3) {
                    if (u.e((String)g2.a((int)i3).l) != 2) continue;
                    this.i();
                    return;
                }
            }
            this.j();
            if (this.d()) {
                if (this.a(an2.R())) {
                    return;
                }
                if (this.a(this.q)) {
                    return;
                }
            }
            this.i();
            return;
        }
        if (!this.s) {
            this.i();
            this.j();
        }
    }

    private boolean c() {
        if (this.n) {
            com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
            return true;
        }
        return false;
    }

    private boolean d() {
        if (this.p) {
            com.applovin.exoplayer2.l.a.a((Object)this.f);
            return true;
        }
        return false;
    }

    private boolean e() {
        if (this.c() && this.m != null) {
            if (!this.j.c()) {
                this.a(true);
                return true;
            }
            if (this.y) {
                this.j.b();
            }
            return true;
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean f() {
        an an2 = this.m;
        boolean bl = true;
        if (an2 == null) {
            return bl;
        }
        boolean bl2 = an2.t();
        if (!this.w) return false;
        if (bl2 == bl) return bl;
        if (bl2) return bl;
        if (this.m.x()) return false;
        return bl;
    }

    private boolean g() {
        an an2 = this.m;
        return an2 != null && an2.K() && this.m.x();
    }

    private void h() {
        an an2 = this.m;
        com.applovin.exoplayer2.m.o o2 = an2 != null ? an2.T() : com.applovin.exoplayer2.m.o.a;
        int n2 = o2.b;
        int n3 = o2.c;
        int n4 = o2.d;
        float f2 = n3 != 0 && n2 != 0 ? (float)n2 * o2.e / (float)n3 : 0.0f;
        View view = this.d;
        if (view instanceof TextureView) {
            if (f2 > 0.0f && (n4 == 90 || n4 == 270)) {
                f2 = 1.0f / f2;
            }
            if (this.z != 0) {
                view.removeOnLayoutChangeListener((View.OnLayoutChangeListener)this.a);
            }
            this.z = n4;
            if (n4 != 0) {
                this.d.addOnLayoutChangeListener((View.OnLayoutChangeListener)this.a);
            }
            g.b((TextureView)this.d, this.z);
        }
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        float f3 = this.e ? 0.0f : f2;
        this.a(aspectRatioFrameLayout, f3);
    }

    private void i() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f.setVisibility(4);
        }
    }

    private void j() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private void k() {
        if (this.h != null) {
            int n2;
            an an2 = this.m;
            int n3 = 1;
            if (an2 == null || an2.t() != 2 || (n2 = this.r) != 2 && (n2 != n3 || !this.m.x())) {
                n3 = 0;
            }
            View view = this.h;
            int n4 = n3 != 0 ? 0 : 8;
            view.setVisibility(n4);
        }
    }

    private void l() {
        TextView textView = this.i;
        if (textView != null) {
            k<? super ak> k2;
            CharSequence charSequence = this.u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.i.setVisibility(0);
                return;
            }
            an an2 = this.m;
            ak ak2 = an2 != null ? an2.e() : null;
            if (ak2 != null && (k2 = this.t) != null) {
                CharSequence charSequence2 = (CharSequence)k2.a((Throwable)ak2).second;
                this.i.setText(charSequence2);
                this.i.setVisibility(0);
                return;
            }
            this.i.setVisibility(8);
        }
    }

    private void m() {
        f f2 = this.j;
        if (f2 != null && this.n) {
            if (f2.getVisibility() == 0) {
                boolean bl = this.y;
                String string2 = null;
                if (bl) {
                    string2 = this.getResources().getString(R.string.al_exo_controls_hide);
                }
                this.setContentDescription(string2);
                return;
            }
            this.setContentDescription((CharSequence)this.getResources().getString(R.string.al_exo_controls_show));
            return;
        }
        this.setContentDescription(null);
    }

    private void n() {
        if (this.g() && this.x) {
            this.b();
            return;
        }
        this.a(false);
    }

    public void a() {
        this.b(this.f());
    }

    protected void a(AspectRatioFrameLayout aspectRatioFrameLayout, float f2) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f2);
        }
    }

    public boolean a(KeyEvent keyEvent) {
        return this.c() && this.j.a(keyEvent);
    }

    public void b() {
        f f2 = this.j;
        if (f2 != null) {
            f2.b();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        an an2 = this.m;
        if (an2 != null && an2.K()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean bl = this.a(keyEvent.getKeyCode());
        if (bl && this.c() && !this.j.c()) {
            this.a(true);
            return true;
        } else {
            if (!this.a(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                boolean bl2 = false;
                if (!bl) return bl2;
                boolean bl3 = this.c();
                bl2 = false;
                if (!bl3) return bl2;
                this.a(true);
                return false;
            }
            this.a(true);
        }
        return true;
    }

    public List<com.applovin.exoplayer2.ui.a> getAdOverlayInfos() {
        f f2;
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            arrayList.add((Object)new com.applovin.exoplayer2.ui.a((View)frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        if ((f2 = this.j) != null) {
            arrayList.add((Object)new com.applovin.exoplayer2.ui.a((View)f2, 0));
        }
        return s.a(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup)com.applovin.exoplayer2.l.a.a((Object)this.k, (Object)"exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.w;
    }

    public boolean getControllerHideOnTouch() {
        return this.y;
    }

    public int getControllerShowTimeoutMs() {
        return this.v;
    }

    public Drawable getDefaultArtwork() {
        return this.q;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.l;
    }

    public an getPlayer() {
        return this.m;
    }

    public int getResizeMode() {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.b));
        return this.b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.g;
    }

    public boolean getUseArtwork() {
        return this.p;
    }

    public boolean getUseController() {
        return this.n;
    }

    public View getVideoSurfaceView() {
        return this.d;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.c()) {
            if (this.m == null) {
                return false;
            }
            int n2 = motionEvent.getAction();
            if (n2 != 0) {
                if (n2 != 1) {
                    return false;
                }
                if (this.A) {
                    this.A = false;
                    this.performClick();
                    return true;
                }
                return false;
            }
            this.A = true;
            return true;
        }
        return false;
    }

    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (this.c() && this.m != null) {
            this.a(true);
            return true;
        }
        return false;
    }

    public boolean performClick() {
        super.performClick();
        return this.e();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.a a2) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.b));
        this.b.setAspectRatioListener(a2);
    }

    @Deprecated
    public void setControlDispatcher(i i2) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        this.j.setControlDispatcher(i2);
    }

    public void setControllerAutoShow(boolean bl) {
        this.w = bl;
    }

    public void setControllerHideDuringAds(boolean bl) {
        this.x = bl;
    }

    public void setControllerHideOnTouch(boolean bl) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        this.y = bl;
        this.m();
    }

    public void setControllerShowTimeoutMs(int n2) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        this.v = n2;
        if (this.j.c()) {
            this.a();
        }
    }

    public void setControllerVisibilityListener(f.d d2) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        f.d d3 = this.o;
        if (d3 == d2) {
            return;
        }
        if (d3 != null) {
            this.j.b(d3);
        }
        this.o = d2;
        if (d2 != null) {
            this.j.a(d2);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        boolean bl = this.i != null;
        com.applovin.exoplayer2.l.a.b((boolean)bl);
        this.u = charSequence;
        this.l();
    }

    public void setDefaultArtwork(Drawable drawable2) {
        if (this.q != drawable2) {
            this.q = drawable2;
            this.c(false);
        }
    }

    public void setErrorMessageProvider(k<? super ak> k2) {
        if (this.t != k2) {
            this.t = k2;
            this.l();
        }
    }

    public void setKeepContentOnPlayerReset(boolean bl) {
        if (this.s != bl) {
            this.s = bl;
            this.c(false);
        }
    }

    public void setPlayer(an an2) {
        SubtitleView subtitleView;
        boolean bl = Looper.myLooper() == Looper.getMainLooper();
        com.applovin.exoplayer2.l.a.b((boolean)bl);
        boolean bl2 = an2 == null || an2.r() == Looper.getMainLooper();
        com.applovin.exoplayer2.l.a.a((boolean)bl2);
        an an3 = this.m;
        if (an3 == an2) {
            return;
        }
        if (an3 != null) {
            an3.b((an.d)this.a);
            if (an3.a(26)) {
                View view = this.d;
                if (view instanceof TextureView) {
                    an3.b((TextureView)view);
                } else if (view instanceof SurfaceView) {
                    an3.b((SurfaceView)view);
                }
            }
        }
        if ((subtitleView = this.g) != null) {
            subtitleView.setCues(null);
        }
        this.m = an2;
        if (this.c()) {
            this.j.setPlayer(an2);
        }
        this.k();
        this.l();
        this.c(true);
        if (an2 != null) {
            if (an2.a(26)) {
                View view = this.d;
                if (view instanceof TextureView) {
                    an2.a((TextureView)view);
                } else if (view instanceof SurfaceView) {
                    an2.a((SurfaceView)view);
                }
                this.h();
            }
            if (this.g != null && an2.a(27)) {
                this.g.setCues(an2.V());
            }
            an2.a((an.d)this.a);
            this.a(false);
            return;
        }
        this.b();
    }

    public void setRepeatToggleModes(int n2) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        this.j.setRepeatToggleModes(n2);
    }

    public void setResizeMode(int n2) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.b));
        this.b.setResizeMode(n2);
    }

    public void setShowBuffering(int n2) {
        if (this.r != n2) {
            this.r = n2;
            this.k();
        }
    }

    public void setShowFastForwardButton(boolean bl) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        this.j.setShowFastForwardButton(bl);
    }

    public void setShowMultiWindowTimeBar(boolean bl) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        this.j.setShowMultiWindowTimeBar(bl);
    }

    public void setShowNextButton(boolean bl) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        this.j.setShowNextButton(bl);
    }

    public void setShowPreviousButton(boolean bl) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        this.j.setShowPreviousButton(bl);
    }

    public void setShowRewindButton(boolean bl) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        this.j.setShowRewindButton(bl);
    }

    public void setShowShuffleButton(boolean bl) {
        com.applovin.exoplayer2.l.a.a((Object)((Object)this.j));
        this.j.setShowShuffleButton(bl);
    }

    public void setShutterBackgroundColor(int n2) {
        View view = this.c;
        if (view != null) {
            view.setBackgroundColor(n2);
        }
    }

    public void setUseArtwork(boolean bl) {
        boolean bl2 = !bl || this.f != null;
        com.applovin.exoplayer2.l.a.b((boolean)bl2);
        if (this.p != bl) {
            this.p = bl;
            this.c(false);
        }
    }

    public void setUseController(boolean bl) {
        boolean bl2 = !bl || this.j != null;
        com.applovin.exoplayer2.l.a.b((boolean)bl2);
        if (this.n == bl) {
            return;
        }
        this.n = bl;
        if (this.c()) {
            this.j.setPlayer(this.m);
        } else {
            f f2 = this.j;
            if (f2 != null) {
                f2.b();
                this.j.setPlayer(null);
            }
        }
        this.m();
    }

    public void setVisibility(int n2) {
        super.setVisibility(n2);
        View view = this.d;
        if (view instanceof SurfaceView) {
            view.setVisibility(n2);
        }
    }

    private final class a
    implements View.OnClickListener,
    View.OnLayoutChangeListener,
    an.d,
    f.d {
        private final ba.a b = new ba.a();
        private Object c;

        public void a() {
            if (g.this.c != null) {
                g.this.c.setVisibility(4);
            }
        }

        public /* synthetic */ void a(float f2) {
            an.d.-CC.$default$a((an.d)this, (float)f2);
        }

        @Override
        public void a(int n2) {
            g.this.m();
        }

        public /* synthetic */ void a(int n2, int n3) {
            an.d.-CC.$default$a((an.d)this, (int)n2, (int)n3);
        }

        public /* synthetic */ void a(int n2, boolean bl) {
            an.d.-CC.$default$a((an.d)this, (int)n2, (boolean)bl);
        }

        public /* synthetic */ void a(ab ab2, int n2) {
            an.d.-CC.$default$a((an.d)this, (ab)ab2, (int)n2);
        }

        public /* synthetic */ void a(ac ac2) {
            an.d.-CC.$default$a((an.d)this, (ac)ac2);
        }

        public /* synthetic */ void a(ak ak2) {
            an.d.-CC.$default$a((an.d)this, (ak)ak2);
        }

        public /* synthetic */ void a(am am2) {
            an.d.-CC.$default$a((an.d)this, (am)am2);
        }

        public /* synthetic */ void a(an.a a2) {
            an.d.-CC.$default$a((an.d)this, (an.a)a2);
        }

        public void a(an.e e2, an.e e3, int n2) {
            if (g.this.g() && g.this.x) {
                g.this.b();
            }
        }

        public /* synthetic */ void a(an an2, an.c c2) {
            an.d.-CC.$default$a((an.d)this, (an)an2, (an.c)c2);
        }

        public /* synthetic */ void a(ba ba2, int n2) {
            an.d.-CC.$default$a((an.d)this, (ba)ba2, (int)n2);
        }

        public /* synthetic */ void a(com.applovin.exoplayer2.g.a a2) {
            an.d.-CC.$default$a((an.d)this, (com.applovin.exoplayer2.g.a)a2);
        }

        public void a(ad ad2, h h2) {
            an an2 = (an)com.applovin.exoplayer2.l.a.b((Object)g.this.m);
            ba ba2 = an2.S();
            if (ba2.d()) {
                this.c = null;
            } else if (!an2.P().a()) {
                this.c = ba2.a((int)an2.F(), (ba.a)this.b, (boolean)true).b;
            } else {
                Object object = this.c;
                if (object != null) {
                    int n2 = ba2.c(object);
                    if (n2 != -1) {
                        int n3 = ba2.a((int)n2, (ba.a)this.b).c;
                        if (an2.G() == n3) {
                            return;
                        }
                    }
                    this.c = null;
                }
            }
            g.this.c(false);
        }

        public void a(com.applovin.exoplayer2.m.o o2) {
            g.this.h();
        }

        public /* synthetic */ void a(o o2) {
            an.d.-CC.$default$a((an.d)this, (o)o2);
        }

        public void a(List<com.applovin.exoplayer2.i.a> list) {
            if (g.this.g != null) {
                g.this.g.setCues(list);
            }
        }

        public /* synthetic */ void a(boolean bl, int n2) {
            an.b.-CC.$default$a((an.b)this, (boolean)bl, (int)n2);
        }

        public /* synthetic */ void a_(boolean bl) {
            an.d.-CC.$default$a_((an.d)this, (boolean)bl);
        }

        public /* synthetic */ void b() {
            an.b.-CC.$default$b((an.b)this);
        }

        public void b(int n2) {
            g.this.k();
            g.this.l();
            g.this.n();
        }

        public /* synthetic */ void b(ak ak2) {
            an.d.-CC.$default$b((an.d)this, (ak)ak2);
        }

        public void b(boolean bl, int n2) {
            g.this.k();
            g.this.n();
        }

        public /* synthetic */ void b_(boolean bl) {
            an.d.-CC.$default$b_((an.d)this, (boolean)bl);
        }

        public /* synthetic */ void c(int n2) {
            an.d.-CC.$default$c((an.d)this, (int)n2);
        }

        public /* synthetic */ void c(boolean bl) {
            an.b.-CC.$default$c((an.b)this, (boolean)bl);
        }

        public /* synthetic */ void d(int n2) {
            an.d.-CC.$default$d((an.d)this, (int)n2);
        }

        public /* synthetic */ void d(boolean bl) {
            an.d.-CC.$default$d((an.d)this, (boolean)bl);
        }

        public /* synthetic */ void e(int n2) {
            an.b.-CC.$default$e((an.b)this, (int)n2);
        }

        public /* synthetic */ void e(boolean bl) {
            an.d.-CC.$default$e((an.d)this, (boolean)bl);
        }

        public void onClick(View view) {
            g.this.e();
        }

        public void onLayoutChange(View view, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
            g.b((TextureView)view, g.this.z);
        }
    }

}

