/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnDismissListener
 *  android.content.DialogInterface$OnShowListener
 *  android.graphics.Color
 *  android.os.Bundle
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.view.WindowManager
 *  android.view.WindowManager$BadTokenException
 *  android.view.WindowManager$LayoutParams
 *  android.widget.AbsListView
 *  android.widget.AbsListView$LayoutParams
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.BaseAdapter
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.ListAdapter
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGImageView
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.dislike.TTDislikeListView
 *  com.bytedance.sdk.openadsdk.dislike.d
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.dislike;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.dislike.d;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class c
extends TTDislikeDialogAbstract {
    private TTDislikeListView a;
    private TTDislikeListView b;
    private RelativeLayout c;
    private View d;
    private b e;
    private b f;
    private a g;
    private String h;
    private String i;
    private List<FilterWord> j;

    public c(Context context, String string, List<FilterWord> list) {
        super(context, s.f((Context)context, (String)"tt_dislikeDialog"));
        this.i = string;
        this.j = list;
    }

    private void a() {
        Window window = this.getWindow();
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            layoutParams.y = 50;
            window.setAttributes(layoutParams);
        }
    }

    private void a(Context context) {
        TTDislikeListView tTDislikeListView;
        TTDislikeListView tTDislikeListView2;
        this.c = (RelativeLayout)this.findViewById(i.bk);
        this.d = this.findViewById(i.bn);
        TextView textView = (TextView)this.findViewById(i.bl);
        TextView textView2 = (TextView)this.findViewById(i.bm);
        PAGTextView pAGTextView = (PAGTextView)this.findViewById(i.by);
        textView.setText((CharSequence)s.a((Context)this.getContext(), (String)"tt_dislike_header_tv_back"));
        textView2.setText((CharSequence)s.a((Context)this.getContext(), (String)"tt_dislike_header_tv_title"));
        textView.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                c.this.c();
                if (c.this.g != null) {
                    c.this.g.d();
                }
            }
        });
        if (pAGTextView != null) {
            pAGTextView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    c.this.g.a();
                }
            });
        }
        this.a = tTDislikeListView = (TTDislikeListView)this.findViewById(i.bo);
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
        this.a.setClosedListenerKey(this.h);
        this.b = tTDislikeListView2 = (TTDislikeListView)this.findViewById(i.bp);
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
        this.b.setClosedListenerKey(this.h);
    }

    private void a(FilterWord filterWord) {
        TTDislikeListView tTDislikeListView;
        View view;
        RelativeLayout relativeLayout;
        TTDislikeListView tTDislikeListView2;
        if (filterWord == null) {
            return;
        }
        b b2 = this.f;
        if (b2 != null) {
            b2.a((List<FilterWord>)filterWord.getOptions());
        }
        if ((relativeLayout = this.c) != null) {
            relativeLayout.setVisibility(0);
        }
        if ((view = this.d) != null) {
            view.setVisibility(0);
        }
        if ((tTDislikeListView = this.a) != null) {
            tTDislikeListView.setVisibility(8);
        }
        if ((tTDislikeListView2 = this.b) != null) {
            tTDislikeListView2.setVisibility(0);
        }
    }

    static /* synthetic */ void a(c c2, FilterWord filterWord) {
        c2.a(filterWord);
    }

    private void b() {
        b b2;
        b b3;
        this.setOnShowListener(new DialogInterface.OnShowListener(){

            public void onShow(DialogInterface dialogInterface) {
                if (c.this.g != null) {
                    c.this.g.b();
                }
            }
        });
        this.setOnDismissListener(new DialogInterface.OnDismissListener(){

            public void onDismiss(DialogInterface dialogInterface) {
                if (c.this.g != null) {
                    c.this.g.c();
                }
            }
        });
        this.e = b2 = new b(this.getLayoutInflater(), this.j);
        this.a.setAdapter((ListAdapter)b2);
        this.f = b3 = new b(this.getLayoutInflater(), (List<FilterWord>)new ArrayList());
        b3.a(false);
        this.b.setAdapter((ListAdapter)this.f);
    }

    static /* synthetic */ List c(c c2) {
        return c2.j;
    }

    private void c() {
        View view;
        b b2;
        TTDislikeListView tTDislikeListView;
        TTDislikeListView tTDislikeListView2;
        RelativeLayout relativeLayout = this.c;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if ((view = this.d) != null) {
            view.setVisibility(8);
        }
        if ((tTDislikeListView2 = this.a) != null) {
            tTDislikeListView2.setVisibility(0);
        }
        if ((b2 = this.f) != null) {
            b2.a();
        }
        if ((tTDislikeListView = this.b) != null) {
            tTDislikeListView.setVisibility(8);
        }
    }

    public void a(a a2) {
        this.g = a2;
    }

    public void a(String string) {
        this.h = string;
    }

    public void a(String string, List<FilterWord> list) {
        b b2 = this.e;
        if (b2 != null && this.j != null) {
            if (string == null) {
                return;
            }
            this.i = string;
            this.j = list;
            b2.a(list);
            this.setMaterialMeta(string, list);
        }
    }

    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(-120 + ad.c((Context)this.getContext()), -2);
    }

    public View getLayoutView() {
        return new d().a(this.getContext());
    }

    public int[] getTTDislikeListViewIds() {
        int[] arrn = new int[]{i.bo, i.bp};
        return arrn;
    }

    protected void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
        }
        catch (Throwable throwable) {
            this.dismiss();
            return;
        }
        this.setCanceledOnTouchOutside(true);
        this.setCancelable(true);
        this.a();
        this.a(this.getContext());
        this.b();
        this.setMaterialMeta(this.i, this.j);
    }

    public void show() {
        try {
            super.show();
            this.c();
            return;
        }
        catch (WindowManager.BadTokenException badTokenException) {
            l.b((String)"dislike bad token");
            return;
        }
    }

    public static interface a {
        public void a();

        public void a(int var1, FilterWord var2);

        public void b();

        public void c();

        public void d();
    }

    public static class b
    extends BaseAdapter {
        private boolean a = true;
        private final List<FilterWord> b;
        private final LayoutInflater c;

        public b(LayoutInflater layoutInflater, List<FilterWord> list) {
            this.b = list;
            this.c = layoutInflater;
        }

        private View a(Context context) {
            PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
            pAGFrameLayout.setLayoutParams((ViewGroup.LayoutParams)new AbsListView.LayoutParams(-1, -1));
            PAGTextView pAGTextView = new PAGTextView(context);
            pAGTextView.setId(i.bq);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ad.b((Context)context, (float)44.0f));
            layoutParams.gravity = 17;
            pAGTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            pAGTextView.setGravity(17);
            pAGTextView.setTextColor(Color.parseColor((String)"#FF4A4A4A"));
            pAGTextView.setTextSize(16.0f);
            PAGImageView pAGImageView = new PAGImageView(context);
            pAGImageView.setId(i.br);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(ad.b((Context)context, (float)44.0f), ad.b((Context)context, (float)44.0f));
            layoutParams2.gravity = 8388629;
            pAGImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
            pAGImageView.setRotation(180.0f);
            pAGImageView.setScaleType(ImageView.ScaleType.CENTER);
            pAGImageView.setImageResource(s.d((Context)context, (String)"tt_lefterbackicon_titlebar_press_wrapper"));
            pAGFrameLayout.addView((View)pAGTextView);
            pAGFrameLayout.addView((View)pAGImageView);
            return pAGFrameLayout;
        }

        public void a() {
            this.b.clear();
            this.notifyDataSetChanged();
        }

        public void a(List<FilterWord> list) {
            if (list != null) {
                if (list.isEmpty()) {
                    return;
                }
                this.b.clear();
                this.b.addAll(list);
                this.notifyDataSetChanged();
            }
        }

        public void a(boolean bl) {
            this.a = bl;
        }

        public int getCount() {
            List<FilterWord> list = this.b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public Object getItem(int n2) {
            return this.b.get(n2);
        }

        public long getItemId(int n2) {
            return n2;
        }

        public View getView(int n2, View view, ViewGroup viewGroup) {
            a a2;
            View view2;
            if (view == null) {
                a2 = new a();
                view2 = this.a(this.c.getContext());
                a2.a = (TextView)view2.findViewById(i.bq);
                a2.b = (ImageView)view2.findViewById(i.br);
                view2.setTag((Object)a2);
            } else {
                a a3 = (a)view.getTag();
                view2 = view;
                a2 = a3;
            }
            FilterWord filterWord = (FilterWord)this.b.get(n2);
            a2.a.setText((CharSequence)filterWord.getName());
            if (o.ai().T()) {
                a2.a.setBackgroundResource(s.d((Context)this.c.getContext(), (String)"tt_dislike_middle_seletor"));
            } else if (n2 != -1 + this.b.size()) {
                a2.a.setBackgroundResource(s.d((Context)this.c.getContext(), (String)"tt_dislike_middle_seletor"));
            } else {
                a2.a.setBackgroundResource(s.d((Context)this.c.getContext(), (String)"tt_dislike_bottom_seletor"));
            }
            if (this.a && n2 == 0) {
                a2.a.setBackgroundResource(s.d((Context)this.c.getContext(), (String)"tt_dislike_top_seletor"));
            }
            if (filterWord.hasSecondOptions()) {
                a2.b.setVisibility(0);
                return view2;
            }
            a2.b.setVisibility(8);
            return view2;
        }

        private static class a {
            TextView a;
            ImageView b;

            private a() {
            }
        }

    }

}

