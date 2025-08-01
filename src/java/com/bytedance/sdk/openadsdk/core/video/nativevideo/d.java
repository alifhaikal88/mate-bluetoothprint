/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.ColorStateList
 *  android.content.res.Resources
 *  android.graphics.Rect
 *  android.graphics.drawable.Drawable
 *  android.os.Message
 *  android.text.TextUtils
 *  android.util.DisplayMetrics
 *  android.util.TypedValue
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  android.view.ViewParent
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.SeekBar
 *  android.widget.SeekBar$OnSeekBarChangeListener
 *  android.widget.TextView
 *  com.bykv.vk.openvk.component.video.a.e.a
 *  com.bykv.vk.openvk.component.video.api.d.b
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.renderview.b
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.a
 *  com.bytedance.sdk.openadsdk.core.widget.CornerIV
 *  com.bytedance.sdk.openadsdk.core.widget.d
 *  com.bytedance.sdk.openadsdk.core.widget.d$a
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.text.SimpleDateFormat
 *  java.util.Date
 *  java.util.Locale
 */
package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.bykv.vk.openvk.component.video.api.d.b;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.a;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.core.widget.d;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class d
extends e {
    private TextView G;
    private ImageView H;
    private View I;
    private TextView J;
    private TextView K;
    private TextView L;
    private ImageView M;
    private View N;
    private ImageView O;
    private TextView P;
    private View Q;
    private SeekBar R;
    private TextView S;
    private TextView T;
    private ImageView U;
    private final x V = new x(this);
    private boolean W = false;
    private boolean X = false;
    private int Y = 0;
    private int Z = 0;
    private int aa = 0;
    private int ab = 0;
    private int ac = 0;
    private final Rect ad = new Rect();
    private ColorStateList ae;
    private float af;
    private final Rect ag = new Rect();
    private int ah = 0;
    private final int ai;
    private final int aj;
    private final com.bytedance.sdk.openadsdk.core.widget.d ak;
    private final View.OnTouchListener al = new View.OnTouchListener(){

        public boolean onTouch(View view, MotionEvent motionEvent) {
            int n2 = motionEvent.getActionMasked();
            if (n2 != 2) {
                if (n2 != 3) {
                    return false;
                }
                view.getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            view.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }
    };
    private float am;
    private ColorStateList an;
    private float ao;
    private final Rect ap = new Rect();
    private float aq;
    private ColorStateList ar;
    private float as;
    private final Rect at = new Rect();
    private final Rect au = new Rect();

    public d(Context context, ViewGroup viewGroup, boolean bl, int n2, q q2, c c2, boolean bl2) {
        com.bytedance.sdk.openadsdk.core.widget.d d2;
        super(context, viewGroup, bl, n2, q2, c2, bl2);
        this.x = o.a().getApplicationContext();
        this.d(bl2);
        this.a = viewGroup;
        this.s = bl;
        this.ak = d2 = new com.bytedance.sdk.openadsdk.core.widget.d((d.a)this);
        d2.a(this.s);
        DisplayMetrics displayMetrics = this.x.getResources().getDisplayMetrics();
        this.ai = displayMetrics.widthPixels;
        this.aj = displayMetrics.heightPixels;
        this.v = n2;
        this.C = c2;
        this.w = q2;
        this.d(8);
        this.a(context, (View)this.a);
        this.d();
        this.l();
    }

    private void e(boolean bl) {
        if (bl) {
            this.y();
            return;
        }
        this.z();
    }

    private void y() {
        View view;
        ViewGroup.LayoutParams layoutParams;
        ImageView imageView;
        TextView textView;
        TextView textView2;
        ImageView imageView2;
        DisplayMetrics displayMetrics = this.x.getResources().getDisplayMetrics();
        TextView textView3 = this.T;
        if (textView3 != null) {
            ColorStateList colorStateList;
            this.am = textView3.getTextSize();
            this.T.setTextSize(2, 14.0f);
            this.an = colorStateList = this.T.getTextColors();
            if (colorStateList != null) {
                this.T.setTextColor(s.h(this.x, "tt_ssxinzi15"));
            }
            this.ao = this.T.getAlpha();
            this.T.setAlpha(0.85f);
            this.T.setShadowLayer(0.0f, (float)ad.b(this.x, 0.5f), (float)ad.b(this.x, 0.5f), s.h(this.x, "tt_video_shaoow_color_fullscreen"));
            ViewGroup.LayoutParams layoutParams2 = this.T.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)layoutParams2;
                this.ap.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                ad.b((View)this.T, (int)TypedValue.applyDimension((int)1, (float)16.0f, (DisplayMetrics)displayMetrics), this.ap.top, (int)TypedValue.applyDimension((int)1, (float)14.0f, (DisplayMetrics)displayMetrics), this.ap.bottom);
            }
        }
        if ((textView = this.S) != null) {
            ColorStateList colorStateList;
            this.aq = textView.getTextSize();
            this.S.setTextSize(2, 14.0f);
            this.ar = colorStateList = this.S.getTextColors();
            if (colorStateList != null) {
                this.S.setTextColor(s.h(this.x, "tt_ssxinzi15"));
            }
            this.as = this.S.getAlpha();
            this.S.setAlpha(0.85f);
            this.S.setShadowLayer(0.0f, (float)ad.b(this.x, 0.5f), (float)ad.b(this.x, 0.5f), s.h(this.x, "tt_video_shaoow_color_fullscreen"));
            ViewGroup.LayoutParams layoutParams3 = this.S.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)layoutParams3;
                this.at.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                ad.b((View)this.S, (int)TypedValue.applyDimension((int)1, (float)14.0f, (DisplayMetrics)displayMetrics), this.at.top, this.at.right, this.at.bottom);
            }
        }
        if ((imageView = this.U) != null && (layoutParams = imageView.getLayoutParams()) instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)layoutParams;
            this.au.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            ad.b((View)this.U, this.au.left, this.au.top, (int)TypedValue.applyDimension((int)1, (float)16.0f, (DisplayMetrics)displayMetrics), this.au.bottom);
        }
        if ((imageView2 = this.U) != null) {
            imageView2.setImageDrawable(s.c(this.x, "tt_shrink_fullscreen"));
        }
        if ((textView2 = this.K) != null) {
            ColorStateList colorStateList;
            this.ae = colorStateList = textView2.getTextColors();
            if (colorStateList != null) {
                this.K.setTextColor(s.h(this.x, "tt_ssxinzi15"));
            }
            this.af = this.K.getAlpha();
            this.K.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.K.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)layoutParams4;
                this.ag.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                ad.b((View)this.K, (int)TypedValue.applyDimension((int)1, (float)1.0f, (DisplayMetrics)displayMetrics), this.at.top, this.at.right, this.at.bottom);
            }
        }
        if ((view = this.I) != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.ah = layoutParams5.height;
            layoutParams5.height = (int)TypedValue.applyDimension((int)1, (float)49.0f, (DisplayMetrics)displayMetrics);
            this.I.setLayoutParams(layoutParams5);
            this.I.setBackgroundResource(s.d(this.x, "tt_shadow_fullscreen_top"));
        }
        this.b(false, true);
    }

    private void z() {
        TextView textView;
        View view;
        ImageView imageView;
        TextView textView2;
        ImageView imageView2;
        TextView textView3 = this.T;
        if (textView3 != null) {
            textView3.setTextSize(0, this.am);
            ColorStateList colorStateList = this.an;
            if (colorStateList != null) {
                this.T.setTextColor(colorStateList);
            }
            this.T.setAlpha(this.ao);
            this.T.setShadowLayer((float)ad.b(this.x, 1.0f), 0.0f, 0.0f, s.h(this.x, "tt_video_shadow_color"));
            ad.b((View)this.T, this.ap.left, this.ap.top, this.ap.right, this.ap.bottom);
        }
        if ((textView2 = this.S) != null) {
            textView2.setTextSize(0, this.aq);
            ColorStateList colorStateList = this.ar;
            if (colorStateList != null) {
                this.S.setTextColor(colorStateList);
            }
            this.S.setAlpha(this.as);
            this.S.setShadowLayer((float)ad.b(this.x, 1.0f), 0.0f, 0.0f, s.h(this.x, "tt_video_shadow_color"));
            ad.b((View)this.S, this.at.left, this.at.top, this.at.right, this.at.bottom);
        }
        if ((imageView = this.U) != null) {
            ad.b((View)imageView, this.au.left, this.au.top, this.au.right, this.au.bottom);
        }
        if ((imageView2 = this.U) != null) {
            imageView2.setImageDrawable(s.c(this.x, "tt_enlarge_video"));
        }
        if ((textView = this.K) != null) {
            ColorStateList colorStateList = this.ae;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            this.K.setAlpha(this.af);
            ad.b((View)this.K, this.at.left, this.at.top, this.at.right, this.at.bottom);
        }
        if ((view = this.I) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.ah;
            this.I.setLayoutParams(layoutParams);
            this.I.setBackgroundResource(s.d(this.x, "tt_video_black_desc_gradient"));
        }
        this.b(false, true);
    }

    @Override
    public void a() {
        this.a(false, this.s);
        this.s();
    }

    @Override
    public void a(int n2) {
        View view = this.Q;
        if (view == null || view.getVisibility() != 0) {
            this.R.setProgress(n2);
        }
    }

    @Override
    public void a(long l2) {
        this.T.setText((CharSequence)com.bykv.vk.openvk.component.video.a.e.a.a((long)l2));
    }

    @Override
    public void a(long l2, long l3) {
        this.S.setText((CharSequence)com.bykv.vk.openvk.component.video.a.e.a.a((long)l3));
        this.T.setText((CharSequence)com.bykv.vk.openvk.component.video.a.e.a.a((long)l2));
        int n2 = com.bykv.vk.openvk.component.video.a.e.a.a((long)l2, (long)l3);
        this.R.setProgress(n2);
    }

    @Override
    protected void a(Context context, View view) {
        TextView textView;
        super.a(context, view);
        this.G = (TextView)view.findViewById(i.aZ);
        this.H = (ImageView)view.findViewById(i.aN);
        this.I = view.findViewById(i.aP);
        this.M = (ImageView)view.findViewById(i.aQ);
        this.J = (TextView)view.findViewById(i.aO);
        this.K = (TextView)view.findViewById(i.aR);
        this.L = (TextView)view.findViewById(i.aT);
        this.N = view.findViewById(i.aK);
        this.O = (ImageView)view.findViewById(i.aL);
        this.P = textView = (TextView)view.findViewById(i.aM);
        textView.setText((CharSequence)s.a(context, "tt_video_retry_des_txt"));
        this.R = (SeekBar)view.findViewById(i.aW);
        this.S = (TextView)view.findViewById(i.aX);
        this.T = (TextView)view.findViewById(i.aV);
        this.Q = view.findViewById(i.aU);
        this.U = (ImageView)view.findViewById(i.aY);
        this.g = view.findViewById(i.aD);
    }

    @Override
    public void a(Message message) {
        if (message.what != 1) {
            return;
        }
        this.k();
    }

    @Override
    public void a(View view, boolean bl) {
        if (this.j()) {
            String string = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            if (this.w != null && !TextUtils.isEmpty((CharSequence)this.w.V())) {
                this.a(this.w.V());
            }
            this.L.setText((CharSequence)string);
        } else {
            this.a("");
            this.L.setText((CharSequence)"");
        }
        if (!this.A) {
            boolean bl2 = this.s && !this.W;
            this.c(bl2);
            if (this.p()) {
                a a2 = this.z;
                int n2 = this.d.getVisibility();
                boolean bl3 = false;
                if (n2 != 0) {
                    bl3 = true;
                }
                a2.a((b)this, view, true, bl3);
            }
        }
    }

    @Override
    public void a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (!(this.a.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.W = true;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)this.a.getLayoutParams();
        this.Z = marginLayoutParams.leftMargin;
        this.Y = marginLayoutParams.topMargin;
        this.aa = marginLayoutParams.width;
        this.ab = marginLayoutParams.height;
        marginLayoutParams.width = -1;
        marginLayoutParams.height = -1;
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.leftMargin = 0;
        this.a.setLayoutParams((ViewGroup.LayoutParams)marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams)layoutParams;
            int[] arrn = layoutParams2.getRules();
            int n2 = arrn.length > 0 ? arrn[3] : 0;
            this.ac = n2;
            layoutParams2.addRule(3, 0);
            viewGroup.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams)layoutParams;
            this.ad.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
            ad.b((View)viewGroup, 0, 0, 0, 0);
        }
        this.b(true);
        this.U.setImageDrawable(s.c(this.x, "tt_shrink_video"));
        this.R.setThumb(s.c(this.x, "tt_seek_thumb_fullscreen_selector"));
        this.R.setThumbOffset(0);
        com.bykv.vk.openvk.component.video.a.e.a.a((View)this.a, (boolean)false);
        this.e(this.W);
        ad.a(this.I, 8);
        if (!this.s) {
            ad.a((View)this.H, 8);
            ad.a((View)this.G, 8);
            return;
        }
        if ((1 & this.v) == 1) {
            ad.a((View)this.H, 8);
        }
    }

    @Override
    public void a(q q2, WeakReference<Context> weakReference, boolean bl) {
        if (q2 == null) {
            return;
        }
        this.a((View)this.a, o.a());
        this.a(false, this.s);
        ad.a(this.h, 0);
        ad.a((View)this.i, 0);
        ad.a(this.j, 0);
        if (this.i != null && this.w != null && this.w.K() != null && this.w.K().j() != null) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.w.K().j(), this.w.K().c(), this.w.K().b(), this.i, this.w);
        }
        String string = !TextUtils.isEmpty((CharSequence)q2.L()) ? q2.L() : (!TextUtils.isEmpty((CharSequence)q2.V()) ? q2.V() : (!TextUtils.isEmpty((CharSequence)q2.W()) ? q2.W() : ""));
        if (this.w != null && this.w.N() != null && this.w.N().a() != null) {
            ad.a((View)this.k, 0);
            ad.a((View)this.l, 4);
            if (this.k != null) {
                com.bytedance.sdk.openadsdk.k.c.a().a(this.w.N(), (ImageView)this.k, q2);
                this.k.setOnClickListener((View.OnClickListener)this.D);
                this.k.setOnTouchListener((View.OnTouchListener)this.D);
            }
        } else if (!TextUtils.isEmpty((CharSequence)string)) {
            ad.a((View)this.k, 4);
            ad.a((View)this.l, 0);
            if (this.l != null) {
                this.l.setText((CharSequence)string.substring(0, 1));
                this.l.setOnClickListener((View.OnClickListener)this.D);
                this.l.setOnTouchListener((View.OnTouchListener)this.D);
            }
        }
        if (this.m != null && !TextUtils.isEmpty((CharSequence)string)) {
            this.m.setText((CharSequence)string);
        }
        ad.a((View)this.m, 0);
        ad.a((View)this.n, 0);
        int n2 = q2.M();
        String string2 = n2 != 4 ? (n2 != 5 ? s.a(this.x, "tt_video_mobile_go_detail") : s.a(this.x, "tt_video_dial_phone")) : s.a(this.x, "tt_video_download_apk");
        if (this.n != null) {
            this.n.setText((CharSequence)string2);
            this.n.setOnClickListener((View.OnClickListener)this.D);
            this.n.setOnTouchListener((View.OnTouchListener)this.D);
        }
    }

    @Override
    public void a(String string) {
        TextView textView;
        TextView textView2 = this.J;
        if (textView2 != null) {
            textView2.setText((CharSequence)string);
        }
        if ((textView = this.K) != null) {
            textView.setText((CharSequence)string);
        }
    }

    @Override
    public void a(boolean bl, boolean bl2) {
        ad.a(this.Q, 8);
        ad.a(this.I, 8);
        ad.a((View)this.c, 8);
        if (!this.s && !this.W) {
            ad.a((View)this.H, 8);
            if ((2 & this.v) != 2) {
                ad.a((View)this.G, 8);
            }
        } else if ((1 & this.v) == 1) {
            ad.a((View)this.H, 8);
        }
        if (bl2) {
            ad.a((View)this.H, 8);
            ad.a((View)this.G, 8);
        }
        this.c(false);
    }

    @Override
    public void a(boolean bl, boolean bl2, boolean bl3) {
        ad.a(this.Q, 0);
        boolean bl4 = this.W;
        int n2 = 8;
        if (bl4) {
            ad.a(this.I, 0);
            ad.a((View)this.K, 0);
        } else if (bl3) {
            ad.a(this.I, n2);
        }
        ImageView imageView = this.c;
        int n3 = bl && this.d.getVisibility() != 0 ? 0 : 8;
        ad.a((View)imageView, n3);
        if (!this.s && !this.W) {
            if ((1 & this.v) != 1 && !bl3) {
                ad.a((View)this.H, 0);
            }
            TextView textView = this.G;
            if (!bl3) {
                n2 = 0;
            }
            ad.a((View)textView, n2);
        }
        ad.a((View)this.S, 0);
        ad.a((View)this.T, 0);
        ad.a((View)this.R, 0);
    }

    @Override
    public void b(ViewGroup viewGroup) {
        l.e("FullScreen", "Detail exitFullScreen.....");
        if (viewGroup == null) {
            return;
        }
        if (this.a != null) {
            if (!(this.a.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            this.W = false;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)this.a.getLayoutParams();
            marginLayoutParams.width = this.aa;
            marginLayoutParams.height = this.ab;
            marginLayoutParams.leftMargin = this.Z;
            marginLayoutParams.topMargin = this.Y;
            this.a.setLayoutParams((ViewGroup.LayoutParams)marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams)layoutParams;
                layoutParams2.addRule(3, this.ac);
                viewGroup.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ad.b((View)viewGroup, this.ad.left, this.ad.top, this.ad.right, this.ad.bottom);
            }
            this.b(true);
            this.U.setImageDrawable(s.c(this.x, "tt_enlarge_video"));
            this.R.setThumb(s.c(this.x, "tt_seek_thumb_normal"));
            this.R.setThumbOffset(0);
            com.bykv.vk.openvk.component.video.a.e.a.a((View)this.a, (boolean)true);
            this.e(this.W);
            ad.a(this.I, 8);
            if ((2 & this.v) == 2) {
                ad.a((View)this.G, 0);
            }
        }
    }

    @Override
    public void b(boolean bl) {
        int n2 = this.j() ? this.aj : this.o;
        int n3 = this.j() ? this.ai : this.p;
        if (this.r > 0) {
            int n4;
            if (this.q <= 0) {
                return;
            }
            if (n2 <= 0) {
                return;
            }
            if (!this.u() && !this.j() && (8 & this.v) != 8) {
                n3 = this.x.getResources().getDimensionPixelSize(s.g(this.x, "tt_video_container_maxheight"));
            }
            if ((n4 = (int)(1.0f * (float)n2 / (float)this.q * (float)this.r)) > n3) {
                n2 = (int)(1.0f * (float)n3 / (float)this.r * (float)this.q);
            } else {
                n3 = n4;
            }
            if (!bl && !this.j()) {
                n2 = this.o;
                n3 = this.p;
            }
            this.b.a(n2, n3);
        }
    }

    @Override
    public boolean b(int n2) {
        SeekBar seekBar = this.R;
        return seekBar != null && n2 > seekBar.getSecondaryProgress();
    }

    @Override
    public void c(boolean bl) {
        if (this.J != null) {
            boolean bl2 = this.s;
            int n2 = 8;
            if (bl2) {
                ad.a((View)this.J, n2);
                return;
            }
            TextView textView = this.J;
            if (bl) {
                n2 = 0;
            }
            ad.a((View)textView, n2);
        }
    }

    @Override
    protected void d() {
        super.d();
        this.ak.a((View)this.a);
        ImageView imageView = this.H;
        boolean bl = this.s;
        int n2 = 8;
        int n3 = !bl && (1 & this.v) != 1 ? 0 : 8;
        ad.a((View)imageView, n3);
        this.H.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (d.this.p()) {
                    d.this.z.c((b)d.this, view);
                }
            }
        });
        TextView textView = this.G;
        if (!this.s || (2 & this.v) == 2) {
            n2 = 0;
        }
        ad.a((View)textView, n2);
        this.G.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (d.this.p()) {
                    d.this.z.d((b)d.this, view);
                }
            }
        });
        this.M.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (d.this.p()) {
                    d.this.z.e((b)d.this, view);
                }
            }
        });
        this.O.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                d.this.b(false, true);
                d.this.h();
                d.this.g();
                if (d.this.p()) {
                    d.this.z.f((b)d.this, view);
                }
            }
        });
        this.U.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (d.this.p()) {
                    d.this.z.b((b)d.this, view);
                }
            }
        });
        this.R.setThumbOffset(0);
        this.R.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){

            public void onProgressChanged(SeekBar seekBar, int n2, boolean bl) {
                if (d.this.p()) {
                    d.this.z.a((b)d.this, n2, bl);
                }
            }

            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!d.this.W && d.this.x != null) {
                    seekBar.setThumb(s.c(o.a(), "tt_seek_thumb_press"));
                }
                if (d.this.p()) {
                    seekBar.setThumbOffset(0);
                    d.this.z.b((b)d.this, seekBar.getProgress());
                }
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!d.this.W && d.this.x != null) {
                    seekBar.setThumb(s.c(o.a(), "tt_seek_thumb_normal"));
                }
                if (d.this.p()) {
                    seekBar.setThumbOffset(0);
                    d.this.z.a((b)d.this, seekBar.getProgress());
                }
            }
        });
        this.R.setOnTouchListener(this.al);
    }

    @Override
    public void e() {
        this.V.removeMessages(1);
        Message message = this.V.obtainMessage(1);
        this.V.sendMessageDelayed(message, 2000L);
    }

    @Override
    public void f() {
        this.V.removeMessages(1);
    }

    @Override
    public void g() {
        ad.f(this.d);
        ad.f(this.e);
        ad.e(this.N);
        if (this.f != null && this.w != null && this.w.K() != null && this.w.K().j() != null) {
            ad.f((View)this.f);
            com.bytedance.sdk.openadsdk.k.c.a().a(this.w.K().j(), this.w.K().c(), this.w.K().b(), this.f, this.w);
        }
        if (this.c.getVisibility() == 0) {
            ad.a((View)this.c, 8);
        }
    }

    @Override
    public void h() {
        ad.e(this.d);
        ad.e(this.N);
    }

    @Override
    public void i() {
        this.R.setProgress(0);
        this.R.setSecondaryProgress(0);
        this.S.setText(s.b(this.x, "tt_00_00"));
        this.T.setText(s.b(this.x, "tt_00_00"));
        this.d(8);
        if (this.x()) {
            this.b.setVisibility(8);
        }
        if (this.f != null) {
            this.f.setImageDrawable(null);
        }
        this.d(8);
        ad.a(this.Q, 8);
        ad.a(this.h, 8);
        ad.a((View)this.i, 8);
        ad.a(this.j, 8);
        ad.a((View)this.k, 8);
        ad.a((View)this.l, 8);
        ad.a((View)this.m, 8);
        if (this.y != null) {
            this.y.a(true);
        }
    }

    @Override
    public boolean j() {
        return this.W;
    }

    @Override
    public void k() {
        this.a(true, false);
    }

}

