/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.Typeface
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.openadsdk.activity.TTDelegateActivity
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView$a
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.g;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.RatioFrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.RatioImageView;
import com.bytedance.sdk.openadsdk.core.widget.TTBackUpAdImageView;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.dislike.b;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class BannerExpressBackupView
extends BackupView {
    public static com.bytedance.sdk.openadsdk.core.nativeexpress.m[] a;
    private static final AtomicInteger m;
    private a n;
    private NativeExpressView o;
    private String p;
    private PAGBannerAdWrapperListener q;

    static {
        com.bytedance.sdk.openadsdk.core.nativeexpress.m[] arrm = new com.bytedance.sdk.openadsdk.core.nativeexpress.m[]{new com.bytedance.sdk.openadsdk.core.nativeexpress.m(1, 6.4f, 320, 50), new com.bytedance.sdk.openadsdk.core.nativeexpress.m(4, 1.2f, 300, 250)};
        a = arrm;
        m = new AtomicInteger(1);
    }

    public BannerExpressBackupView(Context context) {
        super(context);
        this.b = context;
    }

    public static com.bytedance.sdk.openadsdk.core.nativeexpress.m a(int n2, int n3) {
        com.bytedance.sdk.openadsdk.core.nativeexpress.m m2;
        try {
            m2 = a[0];
        }
        catch (Throwable throwable) {
            return a[0];
        }
        double d2 = n3;
        double d3 = n2;
        Double.isNaN((double)d3);
        double d4 = d3 * 450.0 / 600.0;
        if (d2 >= Math.floor((double)d4)) {
            m2 = a[1];
        }
        return m2;
    }

    private void a(ImageView imageView) {
        com.bytedance.sdk.openadsdk.k.c.a().a((n)this.c.Q().get(0), imageView, this.c);
    }

    private void b() {
        ViewGroup.LayoutParams layoutParams;
        com.bytedance.sdk.openadsdk.core.nativeexpress.m m2 = BannerExpressBackupView.a(this.o.getExpectExpressWidth(), this.o.getExpectExpressHeight());
        if (this.o.getExpectExpressWidth() > 0 && this.o.getExpectExpressHeight() > 0) {
            this.g = ad.b(this.b, (float)this.o.getExpectExpressWidth());
            this.h = ad.b(this.b, (float)this.o.getExpectExpressHeight());
        } else {
            this.g = ad.c(this.b);
            this.h = Float.valueOf((float)((float)this.g / m2.b)).intValue();
        }
        if (this.g > 0 && this.g > ad.c(this.b)) {
            float f2 = (float)ad.c(this.b) / (float)this.g;
            this.g = ad.c(this.b);
            this.h = Float.valueOf((float)(f2 * (float)this.h)).intValue();
        }
        if ((layoutParams = this.getLayoutParams()) == null) {
            layoutParams = new ViewGroup.LayoutParams(this.g, this.h);
        }
        layoutParams.width = this.g;
        layoutParams.height = this.h;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams)layoutParams).gravity = 17;
        }
        this.setLayoutParams(layoutParams);
        if (m2.a == 1) {
            this.c();
            return;
        }
        if (m2.a == 4) {
            this.d();
            return;
        }
        this.d();
    }

    private void c() {
        a a2;
        float f2 = 1.0f * (float)this.h / (float)ad.b(this.b, 50.0f);
        if (1.0f * (float)this.h / (float)this.g > 0.21875f) {
            f2 = 1.0f * (float)this.g / (float)ad.b(this.b, 320.0f);
        }
        this.n = a2 = this.e();
        ImageView imageView = a2.j;
        ImageView imageView2 = this.n.d;
        TextView textView = this.n.e;
        TextView textView2 = this.n.f;
        TTRatingBar2 tTRatingBar2 = this.n.g;
        TextView textView3 = this.n.i;
        textView.setTextSize(2, f2 * (float)ad.a(this.b, textView.getTextSize()));
        textView2.setTextSize(2, f2 * (float)ad.a(this.b, textView2.getTextSize()));
        textView3.setTextSize(2, f2 * (float)ad.a(this.b, textView3.getTextSize()));
        View view = this.n.h;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TTWebsiteActivity.a(BannerExpressBackupView.this.b, BannerExpressBackupView.this.c, BannerExpressBackupView.this.f);
                }
            });
        }
        imageView.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                BannerExpressBackupView.this.a();
            }
        });
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int)(f2 * (float)ad.b(this.b, 45.0f));
            layoutParams.height = (int)(f2 * (float)ad.b(this.b, 45.0f));
        }
        if (this.c.N() != null && !TextUtils.isEmpty((CharSequence)this.c.N().a())) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.c.N().a(), this.c.N().b(), this.c.N().c(), imageView2, this.c);
        }
        textView.setText((CharSequence)this.getTitle());
        if (!TextUtils.isEmpty((CharSequence)this.c.X())) {
            textView3.setText((CharSequence)this.c.X());
        } else {
            textView3.setVisibility(8);
        }
        ad.a(textView2, tTRatingBar2, this.c);
        this.a((View)imageView2, true);
        imageView2.setTag(520093762, (Object)true);
        this.a((View)this, true);
        this.a((View)textView3, true);
    }

    /*
     * Exception decompiling
     */
    private void d() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl162.1 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    private a e() {
        int n2 = ad.b(this.b, 45.0f);
        int n3 = ad.b(this.b, 25.0f);
        double d2 = n3;
        Double.isNaN((double)d2);
        int n4 = (int)(d2 / 5.0);
        int n5 = ad.b(this.b, 10.0f);
        int n6 = ad.b(this.b, 2.0f);
        int n7 = ad.b(this.b, 3.0f);
        ad.b(this.b, 11.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.b);
        this.addView((View)relativeLayout, -1, -1);
        ImageView imageView = new ImageView(this.b);
        imageView.setId(520093738);
        TextView textView = new TextView(this.b);
        textView.setId(520093730);
        TextView textView2 = new TextView(this.b);
        textView2.setId(520093731);
        TTRatingBar2 tTRatingBar2 = new TTRatingBar2(this.b, null);
        tTRatingBar2.setId(520093735);
        TTBackUpAdImageView tTBackUpAdImageView = new TTBackUpAdImageView(this.b);
        tTBackUpAdImageView.setId(520093739);
        TextView textView3 = new TextView(this.b);
        textView3.setId(520093703);
        ImageView imageView2 = new ImageView(this.b);
        imageView2.setId(520093697);
        a a2 = new a(imageView, textView, textView2, tTRatingBar2, (View)tTBackUpAdImageView, textView3, imageView2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(n2, n2);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.addRule(20);
        }
        imageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        imageView.setBackgroundColor(s.h(this.b, "tt_white"));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView((View)imageView);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, n3);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.setMarginStart(n5);
            layoutParams2.addRule(16, textView3.getId());
            layoutParams2.addRule(17, imageView.getId());
            textView.setTextDirection(5);
        }
        layoutParams2.leftMargin = n5;
        layoutParams2.addRule(0, textView3.getId());
        layoutParams2.addRule(1, imageView.getId());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(80);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor((String)"#FF333333"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        relativeLayout.addView((View)textView);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, n3);
        layoutParams3.addRule(3, textView.getId());
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams3.setMarginStart(n5);
            layoutParams3.addRule(17, imageView.getId());
        }
        layoutParams3.leftMargin = n5;
        layoutParams3.topMargin = n6;
        layoutParams3.addRule(1, imageView.getId());
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(1);
        textView2.setTextColor(Color.parseColor((String)"#FF333333"));
        textView2.setTextSize(12.0f);
        textView2.setTypeface(Typeface.defaultFromStyle((int)1));
        textView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        relativeLayout.addView((View)textView2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = n6;
        layoutParams4.addRule(3, textView.getId());
        layoutParams4.addRule(6, textView2.getId());
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams4.setMarginStart(n6);
            layoutParams4.addRule(17, textView2.getId());
            layoutParams4.addRule(16, textView3.getId());
        }
        layoutParams4.leftMargin = n6;
        layoutParams4.addRule(1, textView2.getId());
        layoutParams4.addRule(0, textView3.getId());
        tTRatingBar2.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        relativeLayout.addView((View)tTRatingBar2);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(n7);
        }
        layoutParams5.addRule(11);
        layoutParams5.addRule(12);
        layoutParams5.topMargin = n7;
        layoutParams5.rightMargin = n7;
        tTBackUpAdImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        relativeLayout.addView((View)tTBackUpAdImageView);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams6.setMarginEnd(n3);
            layoutParams6.addRule(21);
        }
        layoutParams6.rightMargin = n3;
        textView3.setBackgroundResource(s.d(this.b, "tt_backup_btn_1"));
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity(17);
        textView3.setMaxLines(1);
        textView3.setPadding(n5, n4, n5, n4);
        textView3.setText((CharSequence)s.a(this.b, "tt_video_download_apk"));
        textView3.setTextColor(Color.parseColor((String)"#f0f0f0"));
        textView3.setTextSize(10.0f);
        textView3.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        relativeLayout.addView((View)textView3);
        int n8 = n7 * 5;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(n8, n8);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams7.addRule(21);
            layoutParams7.setMarginEnd(n7);
        }
        layoutParams7.addRule(11);
        layoutParams7.topMargin = n7;
        layoutParams7.rightMargin = n7;
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setImageResource(s.d(this.b, "tt_dislike_icon"));
        imageView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        relativeLayout.addView((View)imageView2);
        return a2;
    }

    private a f() {
        int n2;
        int n3;
        int n4;
        int n5;
        float f2 = ad.b(this.b, 5.0f);
        float f3 = ad.b(this.b, 7.0f);
        float f4 = ad.b(this.b, 8.0f);
        float f5 = ad.b(this.b, 18.0f);
        float f6 = ad.b(this.b, 15.0f);
        float f7 = ad.b(this.b, 45.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.b);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        int n6 = (int)f4;
        relativeLayout.setPadding(n6, n6, n6, n6);
        relativeLayout.setLayoutParams(layoutParams);
        this.addView((View)relativeLayout);
        TextView textView = new TextView(this.b);
        textView.setId(520093730);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -1;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.setMarginEnd((int)f5);
            textView.setTextDirection(5);
        }
        layoutParams2.rightMargin = n4 = (int)f5;
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(8388611);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor((String)"#FF3E3E3E"));
        textView.setTextSize(14.0f);
        textView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        relativeLayout.addView((View)textView);
        TextView textView2 = new TextView(this.b);
        textView2.setId(520093733);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -1;
        layoutParams3.addRule(3, textView.getId());
        layoutParams3.topMargin = (int)(f4 / 2.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams3.setMarginEnd(n4);
            textView2.setTextDirection(5);
        }
        layoutParams3.rightMargin = n4;
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(8388611);
        textView2.setMaxLines(2);
        textView2.setTextColor(Color.parseColor((String)"#FFAEAEAE"));
        textView2.setTextSize(12.0f);
        textView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        relativeLayout.addView((View)textView2);
        ImageView imageView = new ImageView(this.b);
        imageView.setId(520093697);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.width = n2 = (int)f6;
        layoutParams4.height = n2;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams4.addRule(21);
        }
        layoutParams4.addRule(11);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageResource(s.d(this.b, "tt_titlebar_close_press_for_dark"));
        imageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        relativeLayout.addView((View)imageView);
        LinearLayout linearLayout = new LinearLayout(this.b);
        if (Build.VERSION.SDK_INT >= 17) {
            n5 = 3;
            linearLayout.setLayoutDirection(n5);
        } else {
            n5 = 3;
        }
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(n5, textView2.getId());
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        linearLayout.setOrientation(0);
        relativeLayout.addView((View)linearLayout);
        FrameLayout frameLayout = new FrameLayout(this.b);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -1);
        layoutParams6.weight = 1.0f;
        frameLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        linearLayout.addView((View)frameLayout);
        RatioImageView ratioImageView = new RatioImageView(this.b);
        ratioImageView.setId(520093736);
        ratioImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        frameLayout.addView((View)ratioImageView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout2 = new LinearLayout(this.b);
        linearLayout2.setId(520093737);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -1);
        layoutParams7.weight = 1.0f;
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        linearLayout.addView((View)linearLayout2);
        ImageView imageView2 = new ImageView(this.b);
        imageView2.setId(520093738);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.width = n3 = (int)f7;
        layoutParams8.height = n3;
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        linearLayout2.addView((View)imageView2);
        TextView textView3 = new TextView(this.b);
        textView3.setId(520093730);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.topMargin = (int)f3;
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity(17);
        textView3.setMaxLines(1);
        textView3.setTextColor(Color.parseColor((String)"#FF3E3E3E"));
        textView3.setTextSize(12.0f);
        textView3.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
        linearLayout2.addView((View)textView3);
        TextView textView4 = new TextView(this.b);
        textView4.setId(520093703);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams10.topMargin = (int)(f4 * 2.0f);
        textView4.setBackgroundResource(s.d(this.b, "tt_backup_btn_1"));
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        textView4.setMaxLines(1);
        int n7 = (int)(2.0f * f2);
        int n8 = (int)f2;
        textView4.setPadding(n7, n8, n7, n8);
        textView4.setText((CharSequence)s.a(this.b, "tt_video_download_apk"));
        textView4.setTextColor(s.h(this.b, "tt_white"));
        textView4.setTextSize(10.0f);
        textView4.setLayoutParams((ViewGroup.LayoutParams)layoutParams10);
        linearLayout2.addView((View)textView4);
        TTBackUpAdImageView tTBackUpAdImageView = new TTBackUpAdImageView(this.b);
        tTBackUpAdImageView.setId(520093739);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams11.addRule(12);
        tTBackUpAdImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams11);
        relativeLayout.addView((View)tTBackUpAdImageView);
        a a2 = new a(imageView2, textView, (View)tTBackUpAdImageView, textView4, imageView, textView3, textView2, ratioImageView);
        return a2;
    }

    private a g() {
        int n2;
        float f2 = ad.b(this.b, 4.0f);
        float f3 = ad.b(this.b, 5.0f);
        float f4 = ad.b(this.b, 8.0f);
        float f5 = ad.b(this.b, 15.0f);
        float f6 = ad.b(this.b, 18.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.b);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        int n3 = (int)f4;
        relativeLayout.setPadding(n3, n3, n3, n3);
        relativeLayout.setLayoutParams(layoutParams);
        this.addView((View)relativeLayout);
        TextView textView = new TextView(this.b);
        textView.setId(520093730);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.width = -1;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.setMarginEnd((int)f6);
            textView.setTextDirection(5);
        }
        layoutParams2.rightMargin = (int)f6;
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(8388611);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor((String)"#FF3E3E3E"));
        textView.setTextSize(14.0f);
        textView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        relativeLayout.addView((View)textView);
        ImageView imageView = new ImageView(this.b);
        imageView.setId(520093697);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = n2 = (int)f5;
        layoutParams3.height = n2;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams3.addRule(21);
        }
        layoutParams3.addRule(11);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageResource(s.d(this.b, "tt_titlebar_close_press_for_dark"));
        imageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        relativeLayout.addView((View)imageView);
        TextView textView2 = new TextView(this.b);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        textView2.setId(520093703);
        layoutParams4.addRule(11);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams4.addRule(21);
        }
        layoutParams4.addRule(12);
        layoutParams4.topMargin = n3;
        textView2.setBackgroundResource(s.d(this.b, "tt_backup_btn_1"));
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        int n4 = (int)(2.0f * f3);
        int n5 = (int)f3;
        textView2.setPadding(n4, n5, n4, n5);
        textView2.setText((CharSequence)s.a(this.b, "tt_video_download_apk"));
        textView2.setTextColor(s.h(this.b, "tt_white"));
        textView2.setTextSize(10.0f);
        textView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        relativeLayout.addView((View)textView2);
        TextView textView3 = new TextView(this.b);
        textView3.setId(520093733);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(4, textView2.getId());
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.addRule(20);
            layoutParams5.addRule(16, textView2.getId());
            textView3.setTextDirection(5);
        }
        layoutParams5.addRule(12);
        layoutParams5.rightMargin = (int)f2;
        layoutParams5.addRule(0, textView2.getId());
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity(8388611);
        textView3.setMaxLines(1);
        textView3.setTextColor(Color.parseColor((String)"#FFAEAEAE"));
        textView3.setTextSize(12.0f);
        textView3.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        relativeLayout.addView((View)textView3);
        FrameLayout frameLayout = new FrameLayout(this.b);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams6.addRule(2, textView2.getId());
        layoutParams6.addRule(3, textView.getId());
        layoutParams6.topMargin = n3;
        frameLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        relativeLayout.addView((View)frameLayout);
        RatioFrameLayout ratioFrameLayout = new RatioFrameLayout(this.b);
        ratioFrameLayout.setId(520093736);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams7.gravity = 17;
        ratioFrameLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        frameLayout.addView((View)ratioFrameLayout);
        TTBackUpAdImageView tTBackUpAdImageView = new TTBackUpAdImageView(this.b);
        tTBackUpAdImageView.setId(520093739);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, textView2.getId());
        tTBackUpAdImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        relativeLayout.addView((View)tTBackUpAdImageView);
        a a2 = new a(textView, (View)tTBackUpAdImageView, textView2, imageView, textView3, ratioFrameLayout);
        return a2;
    }

    @Override
    public void a() {
        if (this.e != null) {
            this.e.show();
            return;
        }
        if (this.d != null) {
            this.d.a();
            return;
        }
        TTDelegateActivity.a((q)this.c, (String)this.p);
    }

    @Override
    protected void a(View view, int n2, m m2) {
        if (this.o != null) {
            a a2;
            if ((n2 == 1 || n2 == 2) && (a2 = this.n) != null) {
                ImageView imageView = a2.j;
                if (n2 == 1) {
                    this.o.getClickListener().b((View)imageView);
                } else {
                    this.o.getClickCreativeListener().b((View)imageView);
                }
            }
            this.o.a(view, n2, m2);
        }
    }

    void a(q q2, NativeExpressView nativeExpressView, com.com.bytedance.overseas.sdk.a.c c2) {
        this.setBackgroundColor(-1);
        this.c = q2;
        this.o = nativeExpressView;
        this.f = "banner_ad";
        this.o.addView((View)this, new ViewGroup.LayoutParams(-2, -2));
        this.b();
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.q = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String string) {
        this.p = string;
    }

    private static class a {
        public RatioImageView a;
        public TextView b;
        public TextView c;
        ImageView d;
        TextView e;
        TextView f;
        TTRatingBar2 g;
        View h;
        TextView i;
        ImageView j;
        private RatioFrameLayout k;

        a(ImageView imageView, TextView textView, View view, TextView textView2, ImageView imageView2, TextView textView3, TextView textView4, RatioImageView ratioImageView) {
            this(imageView, textView, null, null, view, textView2, imageView2);
            this.c = textView3;
            this.b = textView4;
            this.a = ratioImageView;
        }

        a(ImageView imageView, TextView textView, TextView textView2, TTRatingBar2 tTRatingBar2, View view, TextView textView3, ImageView imageView2) {
            this.d = imageView;
            this.e = textView;
            this.f = textView2;
            this.g = tTRatingBar2;
            this.h = view;
            this.i = textView3;
            this.j = imageView2;
        }

        a(TextView textView, View view, TextView textView2, ImageView imageView, TextView textView3, RatioFrameLayout ratioFrameLayout) {
            this(null, textView, null, null, view, textView2, imageView);
            this.b = textView3;
            this.k = ratioFrameLayout;
        }

        static /* synthetic */ RatioFrameLayout a(a a2) {
            return a2.k;
        }
    }

}

