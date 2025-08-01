/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.dynamic.animation.view.AnimationImageView
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  com.bytedance.sdk.component.adexpress.widget.TTRoundRectImageView
 *  com.bytedance.sdk.component.d.h
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.n
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.d.u
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.c.a;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.AnimationImageView;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.widget.TTRoundRectImageView;
import com.bytedance.sdk.component.d.h;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.n;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.utils.s;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class DynamicImageView
extends DynamicBaseWidgetImp {
    private String a;

    public DynamicImageView(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.b.h h2) {
        super(context, dynamicRootView, h2);
        if (this.l.o() > 0.0f) {
            this.o = new TTRoundRectImageView(context);
            ((TTRoundRectImageView)this.o).setXRound((int)e.a(context, this.l.o()));
            ((TTRoundRectImageView)this.o).setYRound((int)e.a(context, this.l.o()));
        } else if (!this.h() && "arrowButton".equals((Object)h2.j().b())) {
            AnimationImageView animationImageView = new AnimationImageView(context);
            animationImageView.setBrickNativeValue(this.l);
            this.o = animationImageView;
        } else {
            this.o = new ImageView(context);
        }
        this.a = this.getImageKey();
        this.o.setTag((Object)this.getClickArea());
        if ("arrowButton".equals((Object)h2.j().b())) {
            if (this.l.b() <= 0 && this.l.a() <= 0) {
                this.g = Math.max((int)this.g, (int)this.h);
                this.h = Math.max((int)this.g, (int)this.h);
            } else {
                this.g = Math.min((int)this.g, (int)this.h);
                this.h = Math.min((int)this.g, (int)this.h);
                this.i = (int)((float)this.i + e.a(context, 0.5f + (float)(this.l.b() + this.l.a() / 2)));
            }
            this.l.a((float)(this.g / 2));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.g, this.h);
        this.addView(this.o, (ViewGroup.LayoutParams)layoutParams);
    }

    private boolean a() {
        float f2;
        String string = this.l.l();
        if (this.l.t()) {
            return true;
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            int n2 = jSONObject.optInt("width");
            int n3 = jSONObject.optInt("height");
            f2 = Math.abs((float)((float)this.g / (1.0f * (float)this.h) - (float)n2 / (1.0f * (float)n3)));
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return false;
        }
        return !(f2 <= 0.01f);
    }

    private String getImageKey() {
        Map map = this.n.getRenderRequest().k();
        if (map != null && map.size() > 0) {
            return (String)map.get((Object)this.l.k());
        }
        return null;
    }

    public boolean i() {
        super.i();
        if ("arrowButton".equals((Object)this.m.j().b())) {
            ((ImageView)this.o).setImageResource(s.d(this.k, "tt_white_righterbackicon_titlebar"));
            if (Build.VERSION.SDK_INT >= 19 && ((ImageView)this.o).getDrawable() != null) {
                ((ImageView)this.o).getDrawable().setAutoMirrored(true);
            }
            this.o.setPadding(0, 0, 0, 0);
            ((ImageView)this.o).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.o.setBackgroundColor(this.l.y());
        String string = this.m.j().c();
        if ("user".equals((Object)string)) {
            ((ImageView)this.o).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView)this.o).setColorFilter(this.l.g());
            ((ImageView)this.o).setImageDrawable(s.c(this.getContext(), "tt_user"));
            ((ImageView)this.o).setPadding(this.g / 10, this.h / 5, this.g / 10, 0);
        } else if (string != null && string.startsWith("@")) {
            try {
                int n2 = Integer.parseInt((String)string.substring(1));
                ((ImageView)this.o).setImageResource(n2);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        j j2 = com.bytedance.sdk.component.adexpress.a.a.a.a().e().a(this.l.k()).a(this.a);
        String string2 = this.n.getRenderRequest().n();
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            j2.b(string2);
        }
        if (!d.b()) {
            j2.a((ImageView)this.o);
        }
        if (this.a() && Build.VERSION.SDK_INT >= 17) {
            ((ImageView)this.o).setScaleType(ImageView.ScaleType.FIT_CENTER);
            com.bytedance.sdk.component.adexpress.a.a.a.a().e().a(this.l.k()).a(u.b).a(new h(){

                public Bitmap a(Bitmap bitmap) {
                    return a.a(DynamicImageView.this.k, bitmap, 25);
                }
            }).a((o)new o<Bitmap>(){

                public void a(int n2, String string, Throwable throwable) {
                }

                public void a(k<Bitmap> k2) {
                    Bitmap bitmap = (Bitmap)k2.b();
                    if (bitmap != null) {
                        if (k2.c() == null) {
                            return;
                        }
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(DynamicImageView.this.getResources(), bitmap);
                        DynamicImageView.this.o.setBackground((Drawable)bitmapDrawable);
                    }
                }
            });
        } else {
            if (d.b()) {
                j2.a((ImageView)this.o);
            }
            ((ImageView)this.o).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if (this.o instanceof ImageView && "cover".equals((Object)this.getImageObjectFit())) {
            ((ImageView)this.o).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        return true;
    }

}

