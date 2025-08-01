/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c.j;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.widget.AnimationText;
import com.bytedance.sdk.component.utils.s;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

public class DynamicTextView
extends DynamicBaseWidgetImp {
    public DynamicTextView(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        if (this.l.H()) {
            AnimationText animationText = new AnimationText(context, this.l.g(), this.l.e(), 1, this.l.h());
            this.o = animationText;
            ((AnimationText)this.o).setMaxLines(1);
        } else {
            this.o = new TextView(context);
            ((TextView)this.o).setIncludeFontPadding(false);
        }
        this.o.setTag((Object)this.getClickArea());
        this.addView(this.o, (ViewGroup.LayoutParams)this.getWidgetLayoutParams());
    }

    private boolean a() {
        return this.n != null && this.n.getRenderRequest() != null && this.n.getRenderRequest().j() != 4;
    }

    private void j() {
        if (TextUtils.equals((CharSequence)this.m.j().b(), (CharSequence)"source") || TextUtils.equals((CharSequence)this.m.j().b(), (CharSequence)"title") || TextUtils.equals((CharSequence)this.m.j().b(), (CharSequence)"text_star")) {
            int n2;
            int[] arrn = j.b(this.l.f(), this.l.e(), true);
            int n3 = (int)e.a(this.getContext(), this.l.b());
            int n4 = (int)e.a(this.getContext(), this.l.c());
            int n5 = (int)e.a(this.getContext(), this.l.d());
            int n6 = (int)e.a(this.getContext(), this.l.a());
            int n7 = Math.min((int)n3, (int)n6);
            if (TextUtils.equals((CharSequence)this.m.j().b(), (CharSequence)"source") && (n2 = this.h - (int)e.a(this.getContext(), this.l.e()) - n3 - n6) > 1 && n2 <= n7 * 2) {
                int n8 = n2 / 2;
                this.o.setPadding(n4, n3 - n8, n5, n6 - (n2 - n8));
                return;
            }
            int n9 = n6 + (n3 + arrn[1]) - this.h - 2;
            if (n9 <= 1) {
                return;
            }
            if (n9 <= n7 * 2) {
                int n10 = n9 / 2;
                this.o.setPadding(n4, n3 - n10, n5, n6 - (n9 - n10));
            } else if (n9 <= n3 + n6) {
                if (n3 > n6) {
                    this.o.setPadding(n4, n3 - (n9 - n7), n5, n6 - n7);
                } else {
                    this.o.setPadding(n4, n3 - n7, n5, n6 - (n9 - n7));
                }
            } else {
                final int n11 = n9 - n3 - n6;
                this.o.setPadding(n4, 0, n5, 0);
                if (n11 <= 1 + (int)e.a(this.getContext(), 1.0f)) {
                    ((TextView)this.o).setTextSize(this.l.e() - 1.0f);
                } else if (n11 <= 2 * (1 + (int)e.a(this.getContext(), 1.0f))) {
                    ((TextView)this.o).setTextSize(this.l.e() - 2.0f);
                } else {
                    this.post(new Runnable(){

                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = DynamicTextView.this.o.getLayoutParams();
                                layoutParams.height = DynamicTextView.this.h + n11;
                                DynamicTextView.this.o.setLayoutParams(layoutParams);
                                DynamicTextView.this.o.setTranslationY((float)(-n11));
                                ((ViewGroup)DynamicTextView.this.o.getParent()).setClipChildren(false);
                                ((ViewGroup)DynamicTextView.this.o.getParent().getParent()).setClipChildren(false);
                            }
                            catch (Throwable throwable) {}
                        }
                    });
                }
            }
        }
        if (TextUtils.equals((CharSequence)this.m.j().b(), (CharSequence)"fillButton") && Build.VERSION.SDK_INT >= 17) {
            this.o.setTextAlignment(2);
            ((TextView)this.o).setGravity(17);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k() {
        ArrayList arrayList;
        block4 : {
            JSONArray jSONArray;
            if (!(this.o instanceof AnimationText)) {
                return;
            }
            String string2 = this.getText();
            arrayList = new ArrayList();
            try {
                jSONArray = new JSONArray(string2);
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
                arrayList.add((Object)string2);
                break block4;
            }
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                arrayList.add((Object)jSONArray.optString(i2));
            }
        }
        ((AnimationText)this.o).setMaxLines(1);
        ((AnimationText)this.o).setTextColor(this.l.g());
        ((AnimationText)this.o).setTextSize(this.l.e());
        ((AnimationText)this.o).setAnimationText((List<String>)arrayList);
        ((AnimationText)this.o).setAnimationType(this.l.J());
        ((AnimationText)this.o).setAnimationDuration(1000 * this.l.I());
        ((AnimationText)this.o).a();
    }

    public void a(TextView textView, int n2, Context context, String string2) {
        String string3 = s.a(context, string2);
        Object[] arrobject = new Object[]{n2};
        String string4 = String.format((String)string3, (Object[])arrobject);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        textView.setText((CharSequence)stringBuilder.toString());
        if (n2 == -1) {
            textView.setVisibility(8);
        }
    }

    public String getText() {
        String string2 = this.l.f();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            if (!d.b() && TextUtils.equals((CharSequence)this.m.j().b(), (CharSequence)"text_star")) {
                string2 = "5";
            }
            if (!d.b() && TextUtils.equals((CharSequence)this.m.j().b(), (CharSequence)"score-count")) {
                string2 = "6870";
            }
        }
        if (TextUtils.equals((CharSequence)this.m.j().b(), (CharSequence)"title") || TextUtils.equals((CharSequence)this.m.j().b(), (CharSequence)"subtitle")) {
            string2 = string2.replace((CharSequence)"\n", (CharSequence)"");
        }
        return string2;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean i() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl306 : ILOAD_3 : trying to set 1 previously set to 0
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

}

