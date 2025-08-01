/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Color
 *  android.util.AttributeSet
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ListAdapter
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.dislike.c;
import com.bytedance.sdk.openadsdk.dislike.d;
import com.bytedance.sdk.openadsdk.dislike.e;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class TTAdDislikeDialog
extends PAGFrameLayout {
    private View a;
    private TTDislikeListView b;
    private TTDislikeListView c;
    private RelativeLayout d;
    private View e;
    private c.b f;
    private c.b g;
    private q h;
    private a i;
    private Context j;
    private boolean k = false;
    private e l;

    public TTAdDislikeDialog(Context context) {
        this(context, (AttributeSet)null);
    }

    public TTAdDislikeDialog(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTAdDislikeDialog(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.a(context, attributeSet);
    }

    public TTAdDislikeDialog(Context context, q q2) {
        this(context.getApplicationContext());
        this.j = context;
        this.h = q2;
        this.d();
    }

    private void a(Context context, AttributeSet attributeSet) {
        this.setClickable(true);
        this.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                TTAdDislikeDialog.this.b();
            }
        });
        this.setBackgroundColor(Color.parseColor((String)"#80000000"));
        this.a = new d().a(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = ad.b(this.getContext(), 20.0f);
        layoutParams.rightMargin = ad.b(this.getContext(), 20.0f);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a.setClickable(true);
        this.e();
        this.d();
    }

    private void a(FilterWord filterWord) {
        TTDislikeListView tTDislikeListView;
        View view;
        RelativeLayout relativeLayout;
        TTDislikeListView tTDislikeListView2;
        if (filterWord == null) {
            return;
        }
        c.b b2 = this.g;
        if (b2 != null) {
            b2.a(filterWord.getOptions());
        }
        if ((relativeLayout = this.d) != null) {
            relativeLayout.setVisibility(0);
        }
        if ((view = this.e) != null) {
            view.setVisibility(0);
        }
        if ((tTDislikeListView = this.b) != null) {
            tTDislikeListView.setVisibility(8);
        }
        if ((tTDislikeListView2 = this.c) != null) {
            tTDislikeListView2.setVisibility(0);
        }
    }

    static /* synthetic */ void a(TTAdDislikeDialog tTAdDislikeDialog, FilterWord filterWord) {
        tTAdDislikeDialog.a(filterWord);
    }

    static /* synthetic */ q c(TTAdDislikeDialog tTAdDislikeDialog) {
        return tTAdDislikeDialog.h;
    }

    private void d() {
        c.b b2;
        c.b b3;
        if (this.h == null) {
            return;
        }
        LayoutInflater layoutInflater = LayoutInflater.from((Context)this.getContext());
        this.f = b2 = new c.b(layoutInflater, this.h.ae());
        this.b.setAdapter((ListAdapter)b2);
        this.g = b3 = new c.b(layoutInflater, (List<FilterWord>)new ArrayList());
        b3.a(false);
        this.c.setAdapter((ListAdapter)this.g);
        this.b.setMaterialMeta(this.h.ac());
        this.c.setMaterialMeta(this.h.ac());
    }

    private void e() {
        TTDislikeListView tTDislikeListView;
        TTDislikeListView tTDislikeListView2;
        this.d = (RelativeLayout)this.a.findViewById(i.bk);
        this.e = this.a.findViewById(i.bn);
        PAGTextView pAGTextView = (PAGTextView)this.a.findViewById(i.by);
        TextView textView = (TextView)this.a.findViewById(i.bl);
        TextView textView2 = (TextView)this.a.findViewById(i.bm);
        textView.setText((CharSequence)s.a(this.getContext(), "tt_dislike_header_tv_back"));
        textView2.setText((CharSequence)s.a(this.getContext(), "tt_dislike_header_tv_title"));
        textView.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                TTAdDislikeDialog.this.f();
                if (TTAdDislikeDialog.this.i != null) {
                    TTAdDislikeDialog.this.i.c(view);
                }
            }
        });
        if (pAGTextView != null) {
            pAGTextView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TTAdDislikeDialog.this.c();
                }
            });
        }
        this.b = tTDislikeListView2 = (TTDislikeListView)this.a.findViewById(i.bo);
        tTDislikeListView2.setOnItemClickListener(new AdapterView.OnItemClickListener(){

            /*
             * Exception decompiling
             */
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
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
        });
        this.c = tTDislikeListView = (TTDislikeListView)this.a.findViewById(i.bp);
        tTDislikeListView.setOnItemClickListener(new AdapterView.OnItemClickListener(){

            /*
             * Exception decompiling
             */
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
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
        });
    }

    private void f() {
        View view;
        c.b b2;
        TTDislikeListView tTDislikeListView;
        TTDislikeListView tTDislikeListView2;
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if ((view = this.e) != null) {
            view.setVisibility(8);
        }
        if ((tTDislikeListView2 = this.b) != null) {
            tTDislikeListView2.setVisibility(0);
        }
        if ((b2 = this.g) != null) {
            b2.a();
        }
        if ((tTDislikeListView = this.c) != null) {
            tTDislikeListView.setVisibility(8);
        }
    }

    private e.a g() {
        return new e.a(){

            @Override
            public void a() {
                TTAdDislikeDialog.this.setVisibility(8);
            }

            @Override
            public void a(int n2, FilterWord filterWord) {
                if (TTAdDislikeDialog.this.i != null) {
                    TTAdDislikeDialog.this.i.a(n2, filterWord);
                    TTAdDislikeDialog.this.i.b((View)TTAdDislikeDialog.this);
                }
            }

            @Override
            public void b() {
            }

            @Override
            public void c() {
                TTAdDislikeDialog.this.setVisibility(0);
            }

            @Override
            public void d() {
                TTAdDislikeDialog.this.setVisibility(0);
            }
        };
    }

    public void a() {
        l.b("TTAD.DisLD", "showDislike: ");
        if (this.a.getParent() == null) {
            this.addView(this.a);
        }
        this.f();
        this.setVisibility(0);
        this.k = true;
        a a2 = this.i;
        if (a2 != null) {
            a2.a((View)this);
        }
    }

    public void b() {
        this.setVisibility(8);
        this.k = false;
        a a2 = this.i;
        if (a2 != null) {
            a2.b((View)this);
        }
    }

    public void c() {
        e e2;
        Context context = this.j;
        if (!(context instanceof Activity)) {
            return;
        }
        boolean bl = true ^ ((Activity)context).isFinishing();
        this.l = e2 = new e(this.j);
        e2.a(this.g());
        this.l.a(this.h.ac(), this.h.ao().toString());
        if (bl && !this.l.isShowing()) {
            this.l.show();
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setCallback(a a2) {
        this.i = a2;
    }

    public static interface a {
        public void a(int var1, FilterWord var2);

        public void a(View var1);

        public void b(View var1);

        public void c(View var1);
    }

}

