/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.animation.Animation
 *  android.view.animation.Animation$AnimationListener
 *  android.view.animation.Interpolator
 *  android.view.animation.LinearInterpolator
 *  android.widget.TextSwitcher
 *  android.widget.TextView
 *  android.widget.ViewSwitcher
 *  android.widget.ViewSwitcher$ViewFactory
 *  com.bytedance.sdk.component.adexpress.dynamic.c.j
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bytedance.sdk.component.adexpress.dynamic.c.j;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import java.util.ArrayList;
import java.util.List;

public class AnimationText
extends TextSwitcher
implements ViewSwitcher.ViewFactory,
x.a {
    Animation.AnimationListener a = new Animation.AnimationListener(){

        public void onAnimationEnd(Animation animation) {
            if (AnimationText.this.f != null) {
                AnimationText.this.f.setText((CharSequence)"");
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    };
    private List<String> b = new ArrayList();
    private int c = 0;
    private final int d = 1;
    private Context e;
    private TextView f;
    private int g;
    private int h;
    private float i;
    private int j;
    private int k;
    private int l;
    private int m;
    private Handler n = new x(Looper.getMainLooper(), this);

    public AnimationText(Context context, int n2, float f2, int n3, int n4) {
        super(context);
        this.h = n2;
        this.i = f2;
        this.j = n3;
        this.m = n4;
        this.c();
    }

    private void c() {
        this.setFactory((ViewSwitcher.ViewFactory)this);
    }

    public void a() {
        int n2 = this.l;
        if (n2 == 1) {
            this.setInAnimation(this.getContext(), s.j(this.e, "tt_text_animation_y_in"));
            this.setOutAnimation(this.getContext(), s.j(this.e, "tt_text_animation_y_out"));
        } else if (n2 == 0) {
            this.setInAnimation(this.getContext(), s.j(this.e, "tt_text_animation_x_in"));
            this.setOutAnimation(this.getContext(), s.j(this.e, "tt_text_animation_x_in"));
            this.getInAnimation().setInterpolator((Interpolator)new LinearInterpolator());
            this.getOutAnimation().setInterpolator((Interpolator)new LinearInterpolator());
            this.getInAnimation().setAnimationListener(this.a);
            this.getOutAnimation().setAnimationListener(this.a);
        }
        this.n.sendEmptyMessage(1);
    }

    @Override
    public void a(Message message) {
        if (message.what != 1) {
            return;
        }
        this.b();
        this.n.sendEmptyMessageDelayed(1, (long)this.g);
    }

    public void b() {
        List<String> list = this.b;
        if (list != null && list.size() > 0) {
            int n2 = this.c;
            this.c = n2 + 1;
            this.k = n2;
            this.setText((CharSequence)this.b.get(n2));
            if (this.c > -1 + this.b.size()) {
                this.c = 0;
            }
        }
    }

    public View makeView() {
        TextView textView;
        this.f = textView = new TextView(this.getContext());
        textView.setTextColor(this.h);
        this.f.setTextSize(this.i);
        this.f.setMaxLines(this.j);
        if (Build.VERSION.SDK_INT >= 17) {
            this.f.setTextAlignment(this.m);
        }
        return this.f;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.removeMessages(1);
    }

    protected void onMeasure(int n2, int n3) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int)j.b((String)((String)this.b.get(this.k)), (float)this.i, (boolean)false)[0], (int)1073741824), n2);
            return;
        }
        catch (Exception exception) {
            super.onMeasure(n2, n3);
            return;
        }
    }

    public void setAnimationDuration(int n2) {
        this.g = n2;
    }

    public void setAnimationText(List<String> list) {
        this.b = list;
    }

    public void setAnimationType(int n2) {
        this.l = n2;
    }

    public void setMaxLines(int n2) {
        this.j = n2;
    }

    public void setTextColor(int n2) {
        this.h = n2;
    }

    public void setTextSize(float f2) {
        this.i = f2;
    }

}

