/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.Typeface
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.widget.Button
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.ScrollView
 *  android.widget.TextView
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.openadsdk.core.customview.PAGImageView
 *  com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.common;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.a;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import org.json.JSONException;
import org.json.JSONObject;

public class h
extends Dialog {
    private static final String[] b = new String[]{"SDK version", "App", "App version", "OS", "Device", "Creative info"};
    private final Handler a = new Handler(Looper.getMainLooper());
    private String c = "";
    private TextView d;
    private Button e;
    private ImageView f;

    public h(Context context) {
        super(context, s.f((Context)context, (String)"tt_privacy_dialog_theme_ad_report"));
    }

    private int a(float f2) {
        return ad.b((Context)this.getContext(), (float)f2);
    }

    private View a(Context context) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        pAGLinearLayout.setBackground(s.c((Context)context, (String)"tt_ad_report_info_bg"));
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(layoutParams);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, this.a(44.0f)));
        PAGTextView pAGTextView = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(this.a(191.0f), this.a(24.0f));
        layoutParams2.addRule(13);
        pAGTextView.setGravity(17);
        pAGTextView.setText((CharSequence)"Ad Report");
        pAGTextView.setTextColor(Color.parseColor((String)"#161823"));
        pAGTextView.setTextSize(1, 17.0f);
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.f = new PAGImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(this.a(40.0f), this.a(44.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = this.a(8.0f);
        this.f.setPadding(this.a(12.0f), this.a(14.0f), this.a(12.0f), this.a(14.0f));
        this.f.setImageResource(s.d((Context)context, (String)"tt_ad_xmark"));
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        View view = new View(context);
        ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, this.a(0.5f));
        view.setBackgroundColor(Color.parseColor((String)"#1F161823"));
        view.setLayoutParams(layoutParams4);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.leftMargin = this.a(16.0f);
        layoutParams5.rightMargin = this.a(16.0f);
        layoutParams5.weight = 1.0f;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams5.setMarginStart(this.a(16.0f));
            layoutParams5.setMarginEnd(this.a(16.0f));
        }
        scrollView.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        ViewGroup.LayoutParams layoutParams6 = new ViewGroup.LayoutParams(-1, -1);
        pAGLinearLayout2.setOrientation(1);
        pAGLinearLayout2.setLayoutParams(layoutParams6);
        String string = ac.e();
        String string2 = ac.g();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Android ");
        stringBuilder.append(Build.VERSION.RELEASE);
        String string3 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(Build.BRAND);
        stringBuilder2.append(" ");
        stringBuilder2.append(Build.MODEL);
        String string4 = stringBuilder2.toString();
        PAGLinearLayout pAGLinearLayout3 = this.a(context, "SDK version", "5.5.0.9");
        PAGLinearLayout pAGLinearLayout4 = this.a(context, "App", string);
        PAGLinearLayout pAGLinearLayout5 = this.a(context, "App version", string2);
        PAGLinearLayout pAGLinearLayout6 = this.a(context, "OS", string3);
        PAGLinearLayout pAGLinearLayout7 = this.a(context, "Device", string4);
        PAGLinearLayout pAGLinearLayout8 = this.a(context, "Creative info", "loading ...");
        PAGLinearLayout pAGLinearLayout9 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, this.a(76.0f));
        pAGLinearLayout9.setBackgroundColor(Color.parseColor((String)"#ffffff"));
        pAGLinearLayout9.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        this.e = new Button(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -1);
        int n2 = this.a(16.0f);
        layoutParams8.setMargins(n2, n2, n2, n2);
        this.e.setBackground(s.c((Context)context, (String)"tt_ad_report_info_button_bg"));
        this.e.setText((CharSequence)"copy all");
        this.e.setTextColor(Color.parseColor((String)"#333333"));
        this.e.setTextSize(14.0f);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        pAGLinearLayout.addView((View)pAGRelativeLayout);
        pAGRelativeLayout.addView((View)pAGTextView);
        pAGRelativeLayout.addView((View)this.f);
        pAGLinearLayout.addView(view);
        pAGLinearLayout.addView((View)scrollView);
        scrollView.addView((View)pAGLinearLayout2);
        pAGLinearLayout2.addView((View)pAGLinearLayout3);
        pAGLinearLayout2.addView((View)pAGLinearLayout4);
        pAGLinearLayout2.addView((View)pAGLinearLayout5);
        pAGLinearLayout2.addView((View)pAGLinearLayout6);
        pAGLinearLayout2.addView((View)pAGLinearLayout7);
        pAGLinearLayout2.addView((View)pAGLinearLayout8);
        pAGLinearLayout.addView((View)pAGLinearLayout9);
        pAGLinearLayout9.addView((View)this.e);
        return pAGLinearLayout;
    }

    private PAGLinearLayout a(Context context, String string, String string2) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        int n2 = string.equals((Object)"Creative info") ? -2 : this.a(74.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, n2);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setPadding(0, this.a(16.0f), 0, this.a(16.0f));
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        PAGTextView pAGTextView = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = this.a(7.0f);
        pAGTextView.setIncludeFontPadding(false);
        pAGTextView.setText((CharSequence)string);
        pAGTextView.setTextColor(Color.parseColor((String)"#333333"));
        pAGTextView.setTextSize(16.0f);
        pAGTextView.setTypeface(Typeface.defaultFromStyle((int)1));
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        pAGLinearLayout.addView((View)pAGTextView);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        if (string.equals((Object)"Creative info")) {
            this.d = pAGTextView2;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        pAGTextView2.setIncludeFontPadding(false);
        pAGTextView2.setTextColor(Color.parseColor((String)"#666666"));
        pAGTextView2.setText((CharSequence)string2);
        pAGTextView2.setTextSize(14.0f);
        pAGTextView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        pAGLinearLayout.addView((View)pAGTextView2);
        return pAGLinearLayout;
    }

    static /* synthetic */ String[] a() {
        return b;
    }

    private void b() {
        final String string = ac.e();
        final String string2 = ac.g();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Android ");
        stringBuilder.append(Build.VERSION.RELEASE);
        final String string3 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(Build.BRAND);
        stringBuilder2.append(" ");
        stringBuilder2.append(Build.MODEL);
        final String string4 = stringBuilder2.toString();
        Button button = this.e;
        View.OnClickListener onClickListener = new View.OnClickListener(){

            /*
             * Exception decompiling
             */
            public void onClick(View var1) {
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
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
        };
        button.setOnClickListener(onClickListener);
        this.f.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                h.this.d.setText((CharSequence)"loading ...");
                h.this.cancel();
            }
        });
    }

    public void a(String string) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string)) {
                this.c = a.a(new JSONObject(string)).toString();
                return;
            }
        }
        catch (JSONException jSONException) {
            l.e((String)"TTPrivacyAdReportDialog", (String)jSONException.getMessage());
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View view = this.a(this.getContext());
        int n2 = ad.c((Context)this.getContext());
        double d2 = ad.d((Context)this.getContext());
        Double.isNaN((double)d2);
        this.setContentView(view, new ViewGroup.LayoutParams(n2, (int)(d2 * 0.9)));
        this.b();
        if (this.getWindow() != null) {
            this.getWindow().setGravity(80);
        }
    }

    public void show() {
        super.show();
        this.a.postDelayed(new Runnable(){

            public void run() {
                h.this.d.setText((CharSequence)h.this.c);
            }
        }, 1000L);
    }

}

