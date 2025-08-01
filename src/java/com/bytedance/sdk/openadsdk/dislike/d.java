/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.dislike.TTDislikeListView
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.dislike;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class d {
    public View a(Context context) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setBackgroundColor(Color.parseColor((String)"#ffffff"));
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setId(i.bk);
        pAGRelativeLayout.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b(context, 44.0f)));
        pAGRelativeLayout.setBackgroundResource(s.d(context, "tt_dislike_top_bg"));
        pAGRelativeLayout.setVisibility(8);
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setId(i.bl);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        pAGTextView.setCompoundDrawablesWithIntrinsicBounds(s.c(context, "tt_lefterbackicon_titlebar_press_wrapper"), null, null, null);
        pAGTextView.setGravity(17);
        pAGTextView.setTextColor(Color.parseColor((String)"#FF9B9B9B"));
        pAGTextView.setTextSize(14.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            pAGTextView.setTextDirection(5);
        }
        pAGRelativeLayout.addView((View)pAGTextView);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        pAGTextView2.setId(i.bm);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        pAGTextView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        pAGTextView2.setGravity(17);
        pAGTextView2.setTextColor(Color.parseColor((String)"#FF9B9B9B"));
        pAGTextView2.setTextSize(15.0f);
        pAGRelativeLayout.addView((View)pAGTextView2);
        View view = new View(context);
        view.setId(i.bn);
        view.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b(context, 1.0f)));
        view.setBackgroundColor(Color.parseColor((String)"#DCDCDC"));
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        TTDislikeListView tTDislikeListView = new TTDislikeListView(context);
        tTDislikeListView.setId(i.bo);
        tTDislikeListView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -2));
        tTDislikeListView.setDivider((Drawable)new ColorDrawable(Color.parseColor((String)"#DCDCDC")));
        tTDislikeListView.setDividerHeight(ad.b(context, 1.0f));
        tTDislikeListView.setSelector((Drawable)new ColorDrawable(Color.parseColor((String)"#00000000")));
        tTDislikeListView.setVerticalScrollBarEnabled(true);
        pAGFrameLayout.addView((View)tTDislikeListView);
        TTDislikeListView tTDislikeListView2 = new TTDislikeListView(context);
        tTDislikeListView2.setId(i.bp);
        tTDislikeListView2.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -2));
        tTDislikeListView2.setDivider((Drawable)new ColorDrawable(Color.parseColor((String)"#DCDCDC")));
        tTDislikeListView2.setDividerHeight(ad.b(context, 1.0f));
        tTDislikeListView2.setSelector((Drawable)new ColorDrawable(Color.parseColor((String)"#00000000")));
        tTDislikeListView2.setVerticalScrollBarEnabled(true);
        tTDislikeListView2.setVisibility(8);
        pAGFrameLayout.addView((View)tTDislikeListView2);
        pAGLinearLayout.addView((View)pAGRelativeLayout);
        pAGLinearLayout.addView(view);
        pAGLinearLayout.addView((View)pAGFrameLayout);
        if (o.ai().T()) {
            View view2 = new View(context);
            view2.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, ad.b(context, 1.0f)));
            view2.setBackgroundColor(Color.parseColor((String)"#DCDCDC"));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, ad.b(context, 50.0f)));
            frameLayout.setBackgroundResource(s.d(context, "tt_dislike_bottom_seletor"));
            PAGTextView pAGTextView3 = new PAGTextView(context);
            pAGTextView3.setId(i.by);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams3.leftMargin = ad.b(context, 20.0f);
            layoutParams3.rightMargin = ad.b(context, 20.0f);
            layoutParams3.gravity = 17;
            pAGTextView3.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
            pAGTextView3.setBackground(s.c(context, "tt_comment_tv"));
            Drawable drawable2 = s.c(context, "tt_suggestion_logo");
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
            pAGTextView3.setCompoundDrawables(drawable2, null, null, null);
            pAGTextView3.setCompoundDrawablePadding(ad.b(context, 5.0f));
            pAGTextView3.setPadding(ad.b(context, 8.6f), ad.b(context, 10.0f), ad.b(context, 8.6f), ad.b(context, 10.0f));
            pAGTextView3.setFocusable(false);
            pAGTextView3.setHint((CharSequence)s.a(context, "tt_display_error"));
            pAGTextView3.setHintTextColor(Color.parseColor((String)"#80161823"));
            pAGTextView3.setTextSize(12.0f);
            pAGTextView3.setGravity(8388615);
            pAGTextView3.setVisibility(0);
            frameLayout.addView((View)pAGTextView3);
            pAGLinearLayout.addView(view2);
            pAGLinearLayout.addView((View)frameLayout);
        }
        return pAGLinearLayout;
    }
}

