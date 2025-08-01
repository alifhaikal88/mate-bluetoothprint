/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.openadsdk.component.reward.top.a
 *  com.bytedance.sdk.openadsdk.component.reward.top.b
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.widget.ShadowImageView
 *  com.bytedance.sdk.openadsdk.core.widget.ShadowTextView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.reward.top.a;
import com.bytedance.sdk.openadsdk.component.reward.top.b;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowTextView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class TopLayoutDislike2
extends PAGLinearLayout
implements a<TopLayoutDislike2> {
    private View a;
    private ImageView b;
    private ShadowImageView c;
    private TextView d;
    private int e;
    private int f;
    private boolean g;
    private boolean h;
    private b i;
    private boolean j;
    private boolean k;
    private CharSequence l = "";
    private boolean m;

    public TopLayoutDislike2(Context context) {
        this(context, null);
    }

    public TopLayoutDislike2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayoutDislike2(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.setOrientation(0);
    }

    private void a(q q2) {
        this.f();
    }

    private void a(boolean bl) {
        if (!this.k) {
            if (this.j) {
                this.b.setVisibility(8);
                this.d.setVisibility(0);
                return;
            }
            if (bl) {
                this.d.setVisibility(0);
                this.b.setVisibility(8);
                return;
            }
            this.b.setVisibility(0);
            this.d.setVisibility(8);
        }
    }

    private void f() {
        int n2;
        this.c = new ShadowImageView(this.getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ad.b(this.getContext(), 28.0f), ad.b(this.getContext(), 28.0f));
        layoutParams.leftMargin = ad.b(this.getContext(), 16.0f);
        layoutParams.topMargin = ad.b(this.getContext(), 20.0f);
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.c.setScaleType(ImageView.ScaleType.CENTER);
        ShadowImageView shadowImageView = new ShadowImageView(this.getContext());
        this.a = shadowImageView;
        shadowImageView.setId(520093713);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ad.b(this.getContext(), 28.0f), ad.b(this.getContext(), 28.0f));
        layoutParams2.topMargin = ad.b(this.getContext(), 20.0f);
        layoutParams2.leftMargin = ad.b(this.getContext(), 16.0f);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        ((ImageView)this.a).setScaleType(ImageView.ScaleType.CENTER);
        View view = new View(this.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        view.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        ShadowTextView shadowTextView = new ShadowTextView(this.getContext());
        this.d = shadowTextView;
        shadowTextView.setId(520093714);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, ad.b(this.getContext(), 28.0f));
        layoutParams4.topMargin = ad.b(this.getContext(), 20.0f);
        layoutParams2.rightMargin = n2 = ad.b(this.getContext(), 16.0f);
        layoutParams4.rightMargin = n2;
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.d.setGravity(17);
        this.d.setTextColor(Color.parseColor((String)"#ffffff"));
        this.d.setTextSize(14.0f);
        this.d.setVisibility(8);
        this.b = new ShadowImageView(this.getContext());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(ad.b(this.getContext(), 28.0f), ad.b(this.getContext(), 28.0f));
        layoutParams5.topMargin = ad.b(this.getContext(), 20.0f);
        layoutParams5.rightMargin = ad.b(this.getContext(), 16.0f);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.b.setPadding(ad.b(this.getContext(), 4.0f), ad.b(this.getContext(), 4.0f), ad.b(this.getContext(), 4.0f), ad.b(this.getContext(), 4.0f));
        this.b.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.addView((View)this.c);
        this.addView(this.a);
        this.addView(view);
        this.addView((View)this.d);
        this.addView((View)this.b);
    }

    private void g() {
        ShadowImageView shadowImageView;
        ImageView imageView;
        View view = this.a;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (TopLayoutDislike2.this.i != null) {
                        TopLayoutDislike2.this.i.c(view);
                    }
                }
            });
        }
        if ((shadowImageView = this.c) != null) {
            shadowImageView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TopLayoutDislike2 topLayoutDislike2 = TopLayoutDislike2.this;
                    topLayoutDislike2.h = true ^ topLayoutDislike2.h;
                    int n2 = TopLayoutDislike2.this.b != null ? (TopLayoutDislike2.this.h ? s.d(TopLayoutDislike2.this.getContext(), "tt_reward_full_mute") : s.d(TopLayoutDislike2.this.getContext(), "tt_reward_full_unmute")) : (TopLayoutDislike2.this.h ? s.d(TopLayoutDislike2.this.getContext(), "tt_mute_wrapper") : s.d(TopLayoutDislike2.this.getContext(), "tt_unmute_wrapper"));
                    TopLayoutDislike2.this.c.setImageResource(n2);
                    if (Build.VERSION.SDK_INT >= 19 && TopLayoutDislike2.this.c.getDrawable() != null) {
                        TopLayoutDislike2.this.c.getDrawable().setAutoMirrored(true);
                    }
                    if (TopLayoutDislike2.this.i != null) {
                        TopLayoutDislike2.this.i.b(view);
                    }
                }
            });
        }
        if ((imageView = this.b) != null) {
            imageView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (TopLayoutDislike2.this.i != null) {
                        TopLayoutDislike2.this.i.a(view);
                    }
                }
            });
            return;
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    if (TopLayoutDislike2.this.i != null) {
                        TopLayoutDislike2.this.i.a(view);
                    }
                }
            });
        }
    }

    public TopLayoutDislike2 a(boolean bl, q q2) {
        this.a(q2);
        this.a.setVisibility(0);
        ((ImageView)this.a).setImageResource(s.d(com.bytedance.sdk.openadsdk.core.o.a(), "tt_reward_full_feedback"));
        this.b.setImageResource(s.d(com.bytedance.sdk.openadsdk.core.o.a(), "tt_skip_btn"));
        if (Build.VERSION.SDK_INT >= 19 && this.b.getDrawable() != null) {
            this.b.getDrawable().setAutoMirrored(true);
        }
        this.b.setVisibility(8);
        int n2 = q2.K() == null ? 0 : (int)q2.K().f() * q2.K().w();
        this.e = n2;
        if (o.c(q2) && q2.i() != null) {
            this.e = (int)q2.i().b();
        }
        if (this.e <= 0) {
            this.e = 10;
        }
        this.f = q2.aS() == 8 && q2.D() != null ? com.bytedance.sdk.openadsdk.core.o.d().q(q2.D().getCodeId()) : com.bytedance.sdk.openadsdk.core.o.d().j(q2.D().getCodeId());
        int n3 = this.f;
        boolean bl2 = n3 == -1 || n3 >= this.e;
        this.j = bl2;
        if (q2.at()) {
            this.a.setVisibility(8);
            this.g = true;
        }
        this.d.setVisibility(0);
        this.d.setText((CharSequence)"");
        this.d.setEnabled(false);
        this.d.setClickable(false);
        this.g();
        return this;
    }

    public void a() {
        TextView textView;
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.performClick();
        }
        if ((textView = this.d) != null) {
            textView.performClick();
        }
    }

    /*
     * Exception decompiling
     */
    public void a(CharSequence var1, CharSequence var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void b() {
        ShadowImageView shadowImageView = this.c;
        if (shadowImageView != null) {
            shadowImageView.performClick();
        }
    }

    public void c() {
        this.d.setWidth(20);
        this.d.setVisibility(4);
        this.b.setVisibility(4);
        this.k = true;
    }

    public void d() {
        this.d.setVisibility(0);
    }

    public void e() {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.d.setVisibility(8);
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setListener(b b2) {
        this.i = b2;
    }

    public void setShouldShowSkipTime(boolean bl) {
        this.j = bl;
    }

    public void setShowDislike(boolean bl) {
        View view = this.a;
        if (view != null && !this.g) {
            int n2 = bl ? 0 : 8;
            view.setVisibility(n2);
        }
    }

    public void setShowSkip(boolean bl) {
        TextView textView = this.d;
        if (textView != null) {
            if (!bl) {
                textView.setText((CharSequence)"");
            }
            if (this.b.getVisibility() == 4) {
                return;
            }
            this.k = bl ^ true;
            ImageView imageView = this.b;
            int n2 = bl && this.m ? 0 : 8;
            imageView.setVisibility(n2);
            TextView textView2 = this.d;
            int n3 = bl ? 0 : 8;
            textView2.setVisibility(n3);
        }
    }

    public void setShowSound(boolean bl) {
        ShadowImageView shadowImageView = this.c;
        if (shadowImageView != null) {
            int n2 = bl ? 0 : 8;
            shadowImageView.setVisibility(n2);
        }
    }

    public void setSkipEnable(boolean bl) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setEnabled(bl);
            this.b.setClickable(bl);
            return;
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setEnabled(bl);
            this.d.setClickable(bl);
        }
    }

    public void setSkipText(CharSequence charSequence) {
        if (TextUtils.isEmpty((CharSequence)charSequence)) {
            return;
        }
        this.d.setText(charSequence);
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void setSoundMute(boolean bl) {
        this.h = bl;
        int n2 = this.b != null ? (bl ? s.d(this.getContext(), "tt_reward_full_mute") : s.d(this.getContext(), "tt_reward_full_unmute")) : (bl ? s.d(this.getContext(), "tt_mute_wrapper") : s.d(this.getContext(), "tt_unmute_wrapper"));
        this.c.setImageResource(n2);
        if (Build.VERSION.SDK_INT >= 19 && this.c.getDrawable() != null) {
            this.c.getDrawable().setAutoMirrored(true);
        }
    }

}

