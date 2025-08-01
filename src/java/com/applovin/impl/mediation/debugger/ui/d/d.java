/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.StateListDrawable
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.BaseAdapter
 *  android.widget.ImageView
 *  android.widget.TextView
 *  com.applovin.impl.sdk.utils.g
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$color
 *  com.applovin.sdk.R$id
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.impl.mediation.debugger.ui.d;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.impl.mediation.debugger.ui.d.b;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.e;
import com.applovin.impl.sdk.utils.g;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class d
extends BaseAdapter
implements View.OnClickListener {
    private List<c> a = new ArrayList();
    private Map<Integer, Integer> b = new HashMap();
    protected Context c;
    private a d;

    protected d(Context context) {
        this.c = context.getApplicationContext();
    }

    private Drawable a(View view) {
        Drawable drawable = view.getBackground();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(g.a((int)R.color.applovin_sdk_highlightListItemColor, (Context)this.c));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, (Drawable)gradientDrawable);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    private com.applovin.impl.mediation.debugger.ui.d.a e(int n2) {
        for (int i2 = 0; i2 < this.e(); ++i2) {
            Integer n3 = (Integer)this.b.get((Object)i2);
            if (n3 == null || n2 > this.a(i2) + n3) continue;
            return new com.applovin.impl.mediation.debugger.ui.d.a(i2, n2 - (1 + n3));
        }
        return null;
    }

    protected abstract int a(int var1);

    public void a(a a2) {
        this.d = a2;
    }

    public boolean areAllItemsEnabled() {
        return false;
    }

    protected abstract c b(int var1);

    protected abstract List<c> c(int var1);

    public c d(int n2) {
        return (c)this.a.get(n2);
    }

    protected abstract int e();

    public int getCount() {
        return this.a.size();
    }

    public /* synthetic */ Object getItem(int n2) {
        return this.d(n2);
    }

    public long getItemId(int n2) {
        return n2;
    }

    public int getItemViewType(int n2) {
        return this.d(n2).i();
    }

    public View getView(int n2, View view, ViewGroup viewGroup) {
        b b2;
        c c2 = this.d(n2);
        if (view == null) {
            view = LayoutInflater.from((Context)viewGroup.getContext()).inflate(c2.j(), viewGroup, false);
            b2 = new b();
            b2.a = (TextView)view.findViewById(16908308);
            b2.b = (TextView)view.findViewById(16908309);
            b2.c = (ImageView)view.findViewById(R.id.imageView);
            b2.d = (ImageView)view.findViewById(R.id.detailImageView);
            view.setTag((Object)b2);
            view.setOnClickListener((View.OnClickListener)this);
            view.setBackground(this.a(view));
        } else {
            b2 = (b)view.getTag();
        }
        b2.a(n2);
        b2.a(c2);
        view.setEnabled(c2.c());
        return view;
    }

    public int getViewTypeCount() {
        return c.h();
    }

    public boolean isEnabled(int n2) {
        return this.d(n2).c();
    }

    public void m() {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                d.this.notifyDataSetChanged();
            }
        });
    }

    protected c n() {
        return null;
    }

    public void notifyDataSetChanged() {
        int n2;
        this.a = new ArrayList();
        int n3 = this.e();
        this.b = new HashMap(n3);
        c c2 = this.n();
        int n4 = 0;
        if (c2 != null) {
            this.a.add((Object)c2);
            n2 = 1;
            n4 = 0;
        } else {
            n2 = 0;
        }
        while (n4 < n3) {
            int n5 = this.a(n4);
            if (n5 != 0) {
                this.a.add((Object)this.b(n4));
                this.a.addAll(this.c(n4));
                this.b.put((Object)n4, (Object)n2);
                n2 += n5 + 1;
            }
            ++n4;
        }
        this.a.add((Object)new e(""));
        super.notifyDataSetChanged();
    }

    public void onClick(View view) {
        b b2 = (b)view.getTag();
        c c2 = b2.b();
        com.applovin.impl.mediation.debugger.ui.d.a a2 = this.e(b2.a());
        a a3 = this.d;
        if (a3 != null && a2 != null) {
            a3.onClick(a2, c2);
        }
    }

}

