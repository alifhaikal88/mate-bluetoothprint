/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.os.Bundle
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.dislike.TTDislikeListView
 *  java.lang.IllegalArgumentException
 *  java.lang.String
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import java.util.List;

public abstract class TTDislikeDialogAbstract
extends Dialog {
    private View a;
    private String b;
    private List<FilterWord> c;

    public TTDislikeDialogAbstract(Context context) {
        super(context);
    }

    public TTDislikeDialogAbstract(Context context, int n2) {
        super(context, n2);
    }

    private void a() {
        IllegalArgumentException illegalArgumentException;
        if (this.c == null) {
            return;
        }
        if (this.a == null) {
            return;
        }
        int[] arrn = this.getTTDislikeListViewIds();
        if (arrn != null && arrn.length > 0) {
            for (int n2 : arrn) {
                View view = this.a.findViewById(n2);
                if (view != null) {
                    if (view instanceof TTDislikeListView) {
                        ((TTDislikeListView)view).setMaterialMeta(this.b);
                        continue;
                    }
                    throw new IllegalArgumentException("getTTDislikeListViewIds can not find view by Id , please check");
                }
                throw new IllegalArgumentException("getTTDislikeListViewIds can not find view by Id,please check");
            }
            return;
        }
        illegalArgumentException = new IllegalArgumentException("The options list of dislike is empty, please set TTDislikeListView");
        throw illegalArgumentException;
    }

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract View getLayoutView();

    public abstract int[] getTTDislikeListViewIds();

    protected void onCreate(Bundle bundle) {
        View view;
        super.onCreate(bundle);
        this.a = view = this.getLayoutView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
            View view2 = this.a;
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            this.setContentView(view2, layoutParams);
            this.a();
            return;
        }
        throw new IllegalArgumentException("getLayoutView,layout  may be abnormal, please check");
    }

    public void setMaterialMeta(String string, List<FilterWord> list) {
        this.b = string;
        this.c = list;
        this.a();
    }
}

