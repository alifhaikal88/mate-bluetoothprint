/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.Log
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.bykv.vk.openvk.component.video.api.d.b
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.a
 *  com.bytedance.sdk.openadsdk.layout.TTVideoTrafficTipsLayout
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.Double
 *  java.lang.Enum
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.layout.TTVideoTrafficTipsLayout;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class e {
    private View a;
    private TextView b;
    private Context c;
    private com.bytedance.sdk.openadsdk.core.video.nativevideo.a d;
    private b e;
    private boolean f = false;
    private com.bykv.vk.openvk.component.video.api.c.b g;
    private ViewGroup h;

    private ViewGroup.LayoutParams a(ViewGroup viewGroup) {
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof LinearLayout) {
            return new LinearLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        return null;
    }

    private void a(Context context, View view, boolean bl) {
        if (context != null && view != null) {
            if (this.a != null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.a(this.h);
            if (layoutParams == null) {
                return;
            }
            TTVideoTrafficTipsLayout tTVideoTrafficTipsLayout = new TTVideoTrafficTipsLayout(context);
            this.a = tTVideoTrafficTipsLayout;
            tTVideoTrafficTipsLayout.setLayoutParams(layoutParams);
            this.h.addView(this.a);
            this.b = (TextView)this.a.findViewById(i.bb);
            View view2 = this.a.findViewById(i.bc);
            if (bl) {
                view2.setClickable(true);
                view2.setOnClickListener(new View.OnClickListener(){

                    public void onClick(View view) {
                        e.this.c();
                        if (e.this.d != null) {
                            e.this.d.a(a.c, null);
                        }
                    }
                });
                return;
            }
            view2.setOnClickListener(null);
            view2.setClickable(false);
        }
    }

    private void a(com.bykv.vk.openvk.component.video.api.c.b b2, boolean bl) {
        View view;
        if (b2 != null && (view = this.a) != null) {
            String string;
            View view2;
            if (this.c == null) {
                return;
            }
            if (view.getVisibility() == 0) {
                return;
            }
            b b3 = this.e;
            if (b3 != null) {
                b3.k();
            }
            double d2 = b2.e();
            Double.isNaN((double)d2);
            double d3 = Math.ceil((double)(d2 * 1.0 / 1048576.0));
            if (bl) {
                String string2 = s.a(this.c, "tt_video_without_wifi_tips");
                Object[] arrobject = new Object[]{Float.valueOf((float)Double.valueOf((double)d3).floatValue())};
                string = String.format((String)string2, (Object[])arrobject);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(s.a(this.c, "tt_video_without_wifi_tips"));
                stringBuilder.append(s.a(this.c, "tt_video_bytesize"));
                string = stringBuilder.toString();
            }
            ad.a(this.a, 0);
            ad.a(this.b, string);
            Log.i((String)"VideoTrafficTipLayout", (String)"showTrafficTipCover: ");
            if (ad.d(this.a) && (view2 = this.a) != null) {
                view2.bringToFront();
                Log.i((String)"VideoTrafficTipLayout", (String)"showTrafficTipCover: bringToFront");
            }
        }
    }

    private boolean a(int n2) {
        if (this.a()) {
            return true;
        }
        if (!this.f) {
            b b2;
            if (this.d != null && (b2 = this.e) != null) {
                if (b2.j()) {
                    this.d.e(null, null);
                }
                this.d.a(a.a, null);
            }
            this.a(this.g, true);
            return false;
        }
        return true;
    }

    private void b() {
        this.g = null;
    }

    private void c() {
        if (this.c == null) {
            return;
        }
        this.d();
    }

    private void d() {
        View view = this.a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public void a(Context context, ViewGroup viewGroup) {
        if (context != null && viewGroup instanceof ViewGroup) {
            this.h = viewGroup;
            this.c = o.a().getApplicationContext();
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.a a2, b b2) {
        this.e = b2;
        this.d = a2;
    }

    public void a(boolean bl) {
        if (bl) {
            this.b();
        }
        this.d();
    }

    public boolean a() {
        View view = this.a;
        return view != null && view.getVisibility() == 0;
    }

    public boolean a(int n2, com.bykv.vk.openvk.component.video.api.c.b b2, boolean bl) {
        Context context = this.c;
        if (context != null) {
            if (b2 == null) {
                return true;
            }
            this.a(context, (View)this.h, bl);
            this.g = b2;
            if (n2 != 1 && n2 != 2) {
                return true;
            }
            return this.a(n2);
        }
        return true;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        private static final /* synthetic */ a[] d;

        static {
            a a2;
            a a3;
            a a4;
            a = a3 = new a();
            b = a2 = new a();
            c = a4 = new a();
            d = new a[]{a3, a2, a4};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])d.clone();
        }
    }

    public static interface b {
        public boolean j();

        public void k();
    }

}

