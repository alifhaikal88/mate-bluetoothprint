/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.res.ColorStateList
 *  android.content.res.Resources
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.Window
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  android.widget.CompoundButton
 *  android.widget.CompoundButton$OnCheckedChangeListener
 *  android.widget.RadioButton
 *  android.widget.RadioGroup
 *  android.widget.RadioGroup$LayoutParams
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.c$b
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.widget.FeedBackButton
 *  com.mbridge.msdk.widget.FeedbackRadioGroup
 *  com.mbridge.msdk.widget.dialog.MBFeedBackDialog
 *  com.mbridge.msdk.widget.dialog.a
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 */
package com.mbridge.msdk.foundation.c.a;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.c.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.FeedbackRadioGroup;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

public final class a {
    private static String B;
    private static int u = -1;
    private com.mbridge.msdk.widget.dialog.a A = new com.mbridge.msdk.widget.dialog.a(){

        public final void a() {
            a.a(a.this);
        }

        public final void b() {
            a.b(a.this);
        }

        public final void c() {
            a.c(a.this);
        }
    };
    private String a;
    private CampaignEx b;
    private FeedBackButton c;
    private int d;
    private int e;
    private String f = "";
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private int j = -1;
    private float k = -1.0f;
    private JSONArray l;
    private int m = -1;
    private int n = -1;
    private int o = -1;
    private int p = -1;
    private String q;
    private String r;
    private float s = 1.0f;
    private int t = af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 20.0f);
    private int v = u;
    private MBFeedBackDialog w;
    private List<a> x = new ArrayList();
    private String y = "";
    private Dialog z;

    public a(String string2) {
        this.a = string2;
        if (this.x == null) {
            this.x = new ArrayList();
        }
        this.i();
        this.l();
        this.j();
    }

    private FeedbackRadioGroup a(c.b b2) {
        JSONArray jSONArray = b2.f();
        Context context = com.mbridge.msdk.foundation.controller.b.d().g();
        if (jSONArray != null && jSONArray.length() > 0 && context != null) {
            FeedbackRadioGroup feedbackRadioGroup = new FeedbackRadioGroup(context);
            feedbackRadioGroup.setOrientation(0);
            return feedbackRadioGroup;
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    private void a(Context var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl14 : RETURN : trying to set 0 previously set to 1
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

    private void a(RadioButton radioButton) {
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(){

                public final void onCheckedChanged(CompoundButton compoundButton, boolean bl) {
                    if (bl) {
                        B = (String)compoundButton.getText();
                    }
                    if (a.this.w != null) {
                        a.this.w.setCancelButtonClickable(true ^ TextUtils.isEmpty((CharSequence)B));
                    }
                }
            });
        }
    }

    static /* synthetic */ void a(a a2) {
        List<a> list;
        b.a().a(a2.a, 0, 4, B, a2.f);
        Context context = com.mbridge.msdk.foundation.controller.b.d().c();
        if (context == null) {
            context = com.mbridge.msdk.foundation.controller.b.d().g();
        }
        if ((list = a2.x) != null) {
            for (a a3 : list) {
                if (a3 == null) continue;
                a3.c();
            }
        }
        a2.a(context);
        B = "";
    }

    private void a(FeedbackRadioGroup feedbackRadioGroup, c.b b2) {
        JSONArray jSONArray = b2.f();
        Context context = com.mbridge.msdk.foundation.controller.b.d().g();
        if (jSONArray != null && jSONArray.length() > 0 && context != null) {
            t.a(context, "mbridge_cm_feedback_choice_btn_bg", "drawable");
            Resources resources = t.a(context);
            int n2 = t.a(context, "mbridge_cm_feedback_rb_text_color_color_list", "color");
            ColorStateList colorStateList = null;
            if (resources != null) {
                try {
                    colorStateList = resources.getColorStateList(n2);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            int n3 = af.b(context, 1.0f);
            int n4 = af.b(context, 1.0f);
            int n5 = af.b(context, 1.0f);
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                String string2 = jSONArray.optString(i2);
                RadioButton radioButton = new RadioButton(context);
                if (Build.VERSION.SDK_INT >= 21) {
                    radioButton.setButtonTintList(colorStateList);
                }
                radioButton.setText((CharSequence)string2);
                if (colorStateList != null) {
                    radioButton.setTextColor(colorStateList);
                }
                radioButton.setCompoundDrawablePadding(n3);
                radioButton.setPadding(n3, n4, n3, n4);
                radioButton.setEllipsize(TextUtils.TruncateAt.END);
                RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-1, -2);
                int n6 = n5 / 4;
                layoutParams.setMargins(n5, n6, n5, n6);
                this.a(radioButton);
                feedbackRadioGroup.addView((View)radioButton, (ViewGroup.LayoutParams)layoutParams);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void b(a a2) {
        b.a().a(a2.a, 1, 4, B, a2.f);
        List<a> list = a2.x;
        if (list != null) {
            for (a a3 : list) {
                if (a3 == null) continue;
                a3.b();
            }
        }
        if (!TextUtils.isEmpty((CharSequence)a2.y)) {
            try {
                Activity activity = b.a().a(com.mbridge.msdk.foundation.controller.b.d().g());
                if (activity != null) {
                    Dialog dialog;
                    View view = LayoutInflater.from((Context)activity).inflate(t.a((Context)activity, "mbridge_cm_feedback_notice_layout", "layout"), null);
                    a2.z = dialog = new Dialog((Context)activity, 3);
                    dialog.requestWindowFeature(1);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    Window window = a2.z.getWindow();
                    layoutParams.copyFrom(window.getAttributes());
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                    a2.z.setContentView(view);
                    a2.z.show();
                    window.setAttributes(layoutParams);
                    view.postDelayed(new Runnable(){

                        public final void run() {
                            try {
                                if (a.this.z != null && a.this.z.isShowing()) {
                                    a.this.z.dismiss();
                                    return;
                                }
                            }
                            catch (Exception exception) {
                                exception.printStackTrace();
                            }
                        }
                    }, 2000L);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        B = "";
    }

    static /* synthetic */ void c(a a2) {
        b.a().a(a2.a, 0, 4, B, a2.f);
        List<a> list = a2.x;
        if (list != null) {
            for (a a3 : list) {
                if (a3 == null) continue;
                a3.c();
            }
        }
        B = "";
    }

    private void i() {
        if (this.A == null) {
            this.A = new com.mbridge.msdk.widget.dialog.a(){

                public final void a() {
                    a.a(a.this);
                }

                public final void b() {
                    a.b(a.this);
                }

                public final void c() {
                    a.c(a.this);
                }
            };
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j() {
        try {
            if (b.a().a(com.mbridge.msdk.foundation.controller.b.d().g()) == null) return;
            {
                c.b b2;
                c c2 = d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                if (c2 == null) {
                    c2 = d.a().b();
                }
                if ((b2 = c2.au()) == null) {
                    aa.b("", "feedback fbk is null");
                    return;
                }
                this.i();
                this.w = new MBFeedBackDialog((Context)b.a().a(com.mbridge.msdk.foundation.controller.b.d().g()), this.A);
                FeedbackRadioGroup feedbackRadioGroup = this.a(b2);
                this.w.setCancelText(b2.c());
                this.w.setConfirmText(b2.b());
                this.w.setPrivacyText(b2.e());
                this.y = b2.d();
                this.w.setTitle(b2.a());
                this.w.setContent((ViewGroup)feedbackRadioGroup);
                MBFeedBackDialog mBFeedBackDialog = this.w;
                boolean bl = !TextUtils.isEmpty((CharSequence)B);
                mBFeedBackDialog.setCancelButtonClickable(bl);
                this.a(feedbackRadioGroup, b2);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void k() {
        FeedBackButton feedBackButton = this.c;
        if (feedBackButton != null) {
            float f2;
            int n2;
            int n3;
            JSONArray jSONArray;
            float f3;
            int n4 = this.g;
            if (n4 > -1) {
                feedBackButton.setX((float)n4);
            }
            if ((n2 = this.h) > -1) {
                this.c.setY((float)n2);
            }
            if ((f2 = this.s) >= 0.0f) {
                this.c.setAlpha(f2);
                FeedBackButton feedBackButton2 = this.c;
                boolean bl = this.s != 0.0f;
                feedBackButton2.setEnabled(bl);
            }
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            int n5 = this.i;
            if (n5 > 0) {
                this.c.setWidth(n5);
                if (layoutParams != null) {
                    layoutParams.width = this.i;
                }
            }
            if ((n3 = this.j) > 0) {
                this.c.setHeight(n3);
                if (layoutParams != null) {
                    layoutParams.height = this.j;
                }
            }
            if (layoutParams != null) {
                this.c.setLayoutParams(layoutParams);
            }
            try {
                if (!TextUtils.isEmpty((CharSequence)this.q)) {
                    this.c.setTextColor(Color.parseColor((String)this.q));
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            if ((f3 = this.k) > 0.0f) {
                this.c.setTextSize(f3);
            }
            if ((jSONArray = this.l) != null && jSONArray.length() == 4) {
                Context context = com.mbridge.msdk.foundation.controller.b.d().g();
                this.c.setPadding(af.b(context, (float)this.l.optDouble(0)), af.b(context, (float)this.l.optDouble(1)), af.b(context, (float)this.l.optDouble(2)), af.b(context, (float)this.l.optDouble(3)));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            int n6 = this.t;
            if (n6 > 0) {
                gradientDrawable.setCornerRadius((float)n6);
            }
            if (!TextUtils.isEmpty((CharSequence)this.r)) {
                gradientDrawable.setColor(Color.parseColor((String)this.r));
            } else {
                gradientDrawable.setColor(Color.parseColor((String)FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
            }
            this.c.setBackground((Drawable)gradientDrawable);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void l() {
        FeedBackButton feedBackButton;
        int n2;
        block3 : {
            block4 : {
                Context context = com.mbridge.msdk.foundation.controller.b.d().g();
                if (context != null) {
                    try {
                        this.c = feedBackButton = new FeedBackButton(context);
                        int n3 = this.v;
                        n2 = 8;
                        if (n3 == n2) break block3;
                        break block4;
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
                return;
            }
            n2 = 0;
        }
        feedBackButton.setVisibility(n2);
        this.c.setOnClickListener(new View.OnClickListener(){

            public final void onClick(View view) {
                a.this.a();
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        try {
            int n2;
            boolean bl;
            b.a().a(this.a, 0, 1, B, this.f);
            Activity activity = b.a().a(com.mbridge.msdk.foundation.controller.b.d().g());
            MBFeedBackDialog mBFeedBackDialog = this.w;
            if (mBFeedBackDialog == null || mBFeedBackDialog.getContext() != activity) {
                this.j();
            }
            Context context = com.mbridge.msdk.foundation.controller.b.d().g();
            FeedBackButton feedBackButton = this.c;
            if (feedBackButton != null) {
                context = feedBackButton.getContext();
            }
            if ((n2 = (bl = b.a().a(this.a, context, this.w)) ? 2 : 3) == 2) {
                b.a().a(this.a, 0, 2, B, this.f);
            } else {
                b.a().a(this.a, 0, 3, B, this.f);
            }
            List<a> list = this.x;
            if (list != null) {
                for (a a2 : list) {
                    if (a2 == null) continue;
                    a2.a(n2);
                }
            }
            if (bl) return;
            {
                this.a(context);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void a(int n2) {
        this.v = n2;
        FeedBackButton feedBackButton = this.c;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(n2);
        }
    }

    public final void a(int n2, int n3, int n4, int n5, int n6, float f2, String string2, String string3, float f3, JSONArray jSONArray) {
        if (n2 > -1) {
            this.g = n2;
        }
        if (n3 > -1) {
            this.h = n3;
        }
        if (n4 > -1) {
            this.i = n4;
        }
        if (n5 > -1) {
            this.j = n5;
        }
        if (f3 > -1.0f) {
            this.k = f3;
        }
        if (jSONArray != null) {
            this.l = jSONArray;
        }
        this.q = string2;
        this.r = string3;
        this.s = f2;
        this.t = n6;
        this.k();
    }

    public final void a(a a2) {
        if (this.x == null) {
            this.x = new ArrayList();
        }
        this.x.add((Object)a2);
    }

    public final void a(CampaignEx campaignEx) {
        this.b = campaignEx;
    }

    public final void a(FeedBackButton feedBackButton) {
        FeedBackButton feedBackButton2 = this.c;
        int n2 = 8;
        if (feedBackButton2 != null) {
            feedBackButton2.setVisibility(n2);
        }
        if (feedBackButton != null) {
            feedBackButton.setAlpha(this.s);
            boolean bl = this.s != 0.0f;
            feedBackButton.setEnabled(bl);
            if (this.v != n2) {
                n2 = 0;
            }
            feedBackButton.setVisibility(n2);
            this.c = feedBackButton;
            CampaignEx campaignEx = this.b;
            if (campaignEx != null && !campaignEx.isDynamicView()) {
                this.k();
            }
            feedBackButton.setOnClickListener(new View.OnClickListener(){

                public final void onClick(View view) {
                    a.this.a();
                }
            });
        }
    }

    public final void a(String string2) {
        this.f = string2;
    }

    public final void b() {
        MBFeedBackDialog mBFeedBackDialog = this.w;
        if (mBFeedBackDialog != null && mBFeedBackDialog.isShowing()) {
            this.w.cancel();
        }
    }

    public final void b(int n2) {
        this.d = n2;
    }

    public final FeedBackButton c() {
        if (this.c == null) {
            this.l();
        }
        return this.c;
    }

    public final void c(int n2) {
        this.e = n2;
    }

    public final void d() {
        MBFeedBackDialog mBFeedBackDialog;
        FeedBackButton feedBackButton = this.c;
        if (feedBackButton != null) {
            feedBackButton.setOnClickListener(null);
            this.c.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup)this.c.getParent();
            if (viewGroup != null) {
                viewGroup.removeView((View)this.c);
            }
        }
        if ((mBFeedBackDialog = this.w) != null) {
            mBFeedBackDialog.cancel();
            this.w.setListener(null);
        }
        this.w = null;
        this.x = null;
        this.c = null;
        this.A = null;
    }

    public final CampaignEx e() {
        return this.b;
    }

    public final int f() {
        return this.d;
    }

    public final int g() {
        return this.e;
    }

    public static final class a
    implements com.mbridge.msdk.widget.dialog.a {
        private com.mbridge.msdk.foundation.c.a a;
        private String b;

        public a(String string2, com.mbridge.msdk.foundation.c.a a2) {
            this.a = a2;
            this.b = string2;
        }

        public final void a() {
            com.mbridge.msdk.foundation.c.a a2 = this.a;
            if (a2 != null) {
                a2.b();
            }
        }

        public final void a(int n2) {
            b.c = true;
            com.mbridge.msdk.foundation.c.a a2 = this.a;
            if (a2 != null && n2 == 2) {
                a2.a();
            }
        }

        public final void b() {
            b.c = false;
            com.mbridge.msdk.foundation.c.a a2 = this.a;
            if (a2 != null) {
                a2.a(B);
            }
        }

        public final void c() {
            b.c = false;
            com.mbridge.msdk.foundation.c.a a2 = this.a;
            if (a2 != null) {
                a2.b();
            }
        }
    }

}

