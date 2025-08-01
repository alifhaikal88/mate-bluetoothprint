/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.AnimatorSet
 *  android.animation.AnimatorSet$Builder
 *  android.animation.ObjectAnimator
 *  android.animation.TimeInterpolator
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Color
 *  android.graphics.Paint
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.animation.Animation
 *  android.view.animation.AnimationUtils
 *  android.view.animation.LinearInterpolator
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.TextView
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingFourLayout
 *  com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingThreeLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGLoadingBaseLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingFourLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingOneLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingThreeLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingTwoLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView;
import com.bytedance.sdk.openadsdk.f.b;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.lang.ref.WeakReference;

public class k {
    TTRoundRectImageView a;
    TextView b;
    PAGProgressBar c;
    TextView d;
    private final q e;
    private final Context f;
    private int g = 0;
    private PAGLoadingBaseLayout h;
    private LinearLayout i;
    private TwoSemicirclesView j;
    private TwoSemicirclesView k;
    private TextView l;
    private final String m;
    private final int n;
    private AnimatorSet o;
    private AnimatorSet p;

    public k(com.bytedance.sdk.openadsdk.component.reward.a.a a2) {
        this.f = a2.W;
        this.e = a2.a;
        this.m = a2.g;
        this.n = a2.j;
    }

    private void e() {
        PAGPAGLoadingOneLayout pAGPAGLoadingOneLayout = new PAGPAGLoadingOneLayout(this.f);
        this.h = pAGPAGLoadingOneLayout;
        this.a = pAGPAGLoadingOneLayout.getLoadingIcon();
        this.b = this.h.getLoadingAppName();
        this.c = this.h.getLoadingProgressBar();
        this.d = this.h.getLoadingProgressNumber();
        this.l = this.h.getLoadingLogo();
        if (this.n == 1 && this.e.aa() != null && !TextUtils.isEmpty((CharSequence)this.e.aa().b())) {
            this.b.setText((CharSequence)this.e.aa().b());
        } else if (!TextUtils.isEmpty((CharSequence)this.e.V())) {
            this.b.setText((CharSequence)this.e.V());
        } else {
            this.b.setVisibility(8);
        }
        this.m();
        this.l.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                TTWebsiteActivity.a(k.this.f, k.this.e, k.this.m);
            }
        });
    }

    private void f() {
        PAGPAGLoadingTwoLayout pAGPAGLoadingTwoLayout = new PAGPAGLoadingTwoLayout(this.f);
        this.h = pAGPAGLoadingTwoLayout;
        this.a = pAGPAGLoadingTwoLayout.getLoadingIcon();
        this.d = this.h.getLoadingProgressNumber();
        this.l = this.h.getLoadingLogo();
        this.m();
        this.l.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                TTWebsiteActivity.a(k.this.f, k.this.e, k.this.m);
            }
        });
    }

    private void g() {
        PAGPAGLoadingThreeLayout pAGPAGLoadingThreeLayout = new PAGPAGLoadingThreeLayout(this.f);
        this.h = pAGPAGLoadingThreeLayout;
        this.i = pAGPAGLoadingThreeLayout.getWaveContainer();
        this.d = this.h.getLoadingProgressNumber();
        PAGTextView pAGTextView = this.h.getLoadingLogo();
        this.l = pAGTextView;
        pAGTextView.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                TTWebsiteActivity.a(k.this.f, k.this.e, k.this.m);
            }
        });
    }

    private void h() {
        PAGPAGLoadingFourLayout pAGPAGLoadingFourLayout = new PAGPAGLoadingFourLayout(this.f);
        this.h = pAGPAGLoadingFourLayout;
        this.j = pAGPAGLoadingFourLayout.getInnerCircle();
        this.k = this.h.getOuterCircle();
        this.j.setRadius((float)ad.b(this.f, 80.0f));
        Paint paint = this.j.getPaintTwo();
        paint.setColor(Color.parseColor((String)"#C4C4C4"));
        this.j.setPaintTwo(paint);
        this.k.setRadius((float)ad.b(this.f, 95.0f));
        Paint paint2 = this.k.getPaintTwo();
        paint2.setStrokeWidth(6.0f);
        paint2.setColor(Color.parseColor((String)"#118BFF"));
        this.k.setPaintTwo(paint2);
        this.d = this.h.getLoadingProgressNumber();
        PAGTextView pAGTextView = this.h.getLoadingLogo();
        this.l = pAGTextView;
        pAGTextView.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                TTWebsiteActivity.a(k.this.f, k.this.e, k.this.m);
            }
        });
    }

    private void i() {
        this.n();
    }

    private void j() {
        Context context = this.f;
        Animation animation = AnimationUtils.loadAnimation((Context)context, (int)s.j(context, "tt_loading_two_icon_scale"));
        this.a.setAnimation(animation);
        this.n();
    }

    private void k() {
        this.o = new AnimatorSet();
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)linearLayout.getChildAt(0), (String)"translationY", (float[])new float[]{-9.0f, 9.0f}).setDuration(300L);
            objectAnimator.setRepeatMode(2);
            objectAnimator.setRepeatCount(-1);
            AnimatorSet.Builder builder = this.o.play((Animator)objectAnimator);
            for (int i2 = 1; i2 < this.i.getChildCount(); ++i2) {
                float f2 = i2 % 2 == 0 ? 9.0f : -9.0f;
                View view = this.i.getChildAt(i2);
                float[] arrf = new float[]{-f2, f2};
                ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)view, (String)"translationY", (float[])arrf).setDuration(300L);
                objectAnimator2.setRepeatMode(2);
                objectAnimator2.setRepeatCount(-1);
                builder = builder.with((Animator)objectAnimator2);
            }
            this.o.start();
        }
        this.n();
    }

    private void l() {
        this.o = new AnimatorSet();
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.j, (String)"rotation", (float[])new float[]{0.0f, 360.0f}).setDuration(1500L);
        objectAnimator.setInterpolator((TimeInterpolator)new LinearInterpolator());
        objectAnimator.setRepeatCount(-1);
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)this.k, (String)"rotation", (float[])new float[]{0.0f, 360.0f}).setDuration(2500L);
        objectAnimator2.setRepeatCount(-1);
        this.o.playTogether(new Animator[]{objectAnimator, objectAnimator2});
        this.o.start();
        this.n();
    }

    private void m() {
        if (this.e.N() != null && !TextUtils.isEmpty((CharSequence)this.e.N().a())) {
            try {
                j j2 = d.a(this.e.N());
                q q2 = this.e;
                j2.a(new b<Bitmap>(q2, q2.N().a(), new a((ImageView)this.a)));
                return;
            }
            catch (Throwable throwable) {
                this.a.setVisibility(8);
                return;
            }
        }
        this.a.setVisibility(8);
    }

    private void n() {
        AnimatorSet animatorSet;
        ValueAnimator valueAnimator = ValueAnimator.ofInt((int[])new int[]{1, 80});
        valueAnimator.setDuration(2000L);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int n2 = (Integer)valueAnimator.getAnimatedValue();
                if (k.this.c != null) {
                    k.this.c.setProgress(n2);
                }
                k.this.d.setText((CharSequence)String.valueOf((int)n2));
            }
        });
        ValueAnimator valueAnimator2 = ValueAnimator.ofInt((int[])new int[]{81, 99});
        valueAnimator2.setDuration(3000L);
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int n2 = (Integer)valueAnimator.getAnimatedValue();
                if (k.this.c != null) {
                    k.this.c.setProgress(n2);
                }
                k.this.d.setText((CharSequence)String.valueOf((int)n2));
            }
        });
        this.p = animatorSet = new AnimatorSet();
        animatorSet.play((Animator)valueAnimator).before((Animator)valueAnimator2);
        this.p.start();
    }

    /*
     * Exception decompiling
     */
    public void a() {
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b() {
        try {
            int n2 = this.g;
            if (n2 == 1) {
                this.i();
                return;
            }
            if (n2 == 2) {
                this.j();
                return;
            }
            if (n2 == 3) {
                this.k();
                return;
            }
            if (n2 != 4) {
                return;
            }
            this.l();
            return;
        }
        catch (Throwable throwable) {}
    }

    public void c() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.o;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        if ((animatorSet = this.p) != null) {
            animatorSet.cancel();
        }
    }

    public View d() {
        return this.h;
    }

    private static class a
    implements o<Bitmap> {
        private final WeakReference<ImageView> a;

        public a(ImageView imageView) {
            this.a = new WeakReference((Object)imageView);
        }

        public void a(int n2, String string, Throwable throwable) {
            ImageView imageView = (ImageView)this.a.get();
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public void a(com.bytedance.sdk.component.d.k<Bitmap> var1_1) {
            var2_2 = (ImageView)this.a.get();
            if (var2_2 == null) {
                return;
            }
            if (var1_1 == null) ** GOTO lbl9
            try {
                if (var1_1.b() != null) {
                    var2_2.setImageBitmap((Bitmap)var1_1.b());
                    return;
                }
lbl9: // 3 sources:
                var2_2.setVisibility(8);
                return;
            }
            catch (Throwable v0) {
                var2_2.setVisibility(8);
                return;
            }
        }
    }

}

