/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bytedance.sdk.component.utils.o
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
 *  com.bytedance.sdk.openadsdk.activity.TTDelegateActivity
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.b
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.a
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.t
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView$b
 *  com.bytedance.sdk.openadsdk.dislike.b
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.a;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.dislike.b;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.List;

public abstract class BackupView
extends PAGFrameLayout {
    private g a;
    protected Context b;
    protected q c;
    protected b d;
    protected TTDislikeDialogAbstract e;
    protected String f = "embeded_ad";
    protected int g;
    protected int h;
    protected int i;
    protected boolean j = true;
    protected boolean k = true;
    protected String l;

    public BackupView(Context context) {
        super(context);
        this.setTag("tt_express_backup_fl_tag_26");
    }

    public BackupView(Context context, String string) {
        super(context);
        this.l = string;
        this.setTag("tt_express_backup_fl_tag_26");
    }

    public void a() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.e;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        b b2 = this.d;
        if (b2 != null) {
            b2.a();
            return;
        }
        TTDelegateActivity.a((q)this.c, null);
    }

    protected void a(int n2) {
        this.k = o.d().c(String.valueOf((int)this.i));
        int n3 = o.d().b(n2);
        if (3 == n3) {
            this.j = false;
            return;
        }
        int n4 = com.bytedance.sdk.component.utils.o.c((Context)o.a());
        if (1 == n3 && ac.d(n4)) {
            this.j = true;
            return;
        }
        if (2 == n3) {
            if (ac.e(n4) || ac.d(n4) || ac.f(n4)) {
                this.j = true;
                return;
            }
        } else if (5 == n3 && (ac.d(n4) || ac.f(n4))) {
            this.j = true;
        }
    }

    protected void a(View view) {
        q q2 = this.c;
        if (q2 != null && q2.K() != null) {
            int n2;
            if (view == null) {
                return;
            }
            int n3 = this.c.w();
            if (n3 != (n2 = 1) || !this.j) {
                n2 = 0;
            }
            this.a(view, (boolean)n2);
        }
    }

    protected abstract void a(View var1, int var2, m var3);

    protected void a(View view, boolean bl) {
        com.bytedance.sdk.openadsdk.core.b.a a2;
        if (view == null) {
            return;
        }
        if (bl) {
            Context context = this.b;
            q q2 = this.c;
            String string = this.f;
            a2 = new com.bytedance.sdk.openadsdk.core.b.a(context, q2, string, ac.a(string));
        } else {
            Context context = this.b;
            q q3 = this.c;
            String string = this.f;
            a2 = new com.bytedance.sdk.openadsdk.core.b.b(context, q3, string, ac.a(string));
        }
        view.setOnTouchListener((View.OnTouchListener)a2);
        view.setOnClickListener((View.OnClickListener)a2);
        a2.a(new a(){

            public void a(View view, int n2, m m2) {
                BackupView.this.a(view, n2, m2);
            }
        });
    }

    protected String getDescription() {
        if (!TextUtils.isEmpty((CharSequence)this.c.V())) {
            return this.c.V();
        }
        if (!TextUtils.isEmpty((CharSequence)this.c.W())) {
            return this.c.W();
        }
        return "";
    }

    protected String getNameOrSource() {
        q q2 = this.c;
        if (q2 == null) {
            return "";
        }
        if (q2.aa() != null && !TextUtils.isEmpty((CharSequence)this.c.aa().b())) {
            return this.c.aa().b();
        }
        if (!TextUtils.isEmpty((CharSequence)this.c.L())) {
            return this.c.L();
        }
        return "";
    }

    public float getRealHeight() {
        return ad.c((Context)this.b, (float)this.h);
    }

    public float getRealWidth() {
        return ad.c((Context)this.b, (float)this.g);
    }

    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    protected String getTitle() {
        if (this.c.aa() != null && !TextUtils.isEmpty((CharSequence)this.c.aa().b())) {
            return this.c.aa().b();
        }
        if (!TextUtils.isEmpty((CharSequence)this.c.L())) {
            return this.c.L();
        }
        if (!TextUtils.isEmpty((CharSequence)this.c.V())) {
            return this.c.V();
        }
        return "";
    }

    /*
     * Exception decompiling
     */
    protected NativeVideoTsView getVideoView() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl57 : ALOAD_0 : trying to set 1 previously set to 0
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

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setDislikeInner(t t2) {
        if (t2 instanceof b) {
            this.d = (b)t2;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        q q2;
        if (tTDislikeDialogAbstract != null && (q2 = this.c) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(q2.ac(), this.c.ae());
        }
        this.e = tTDislikeDialogAbstract;
    }

    public void setTag(Object object) {
        super.setTag((Object)"tt_express_backup_fl_tag_26");
    }

}

