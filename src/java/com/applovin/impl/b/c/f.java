/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.ScrollView
 *  android.widget.TextView
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.applovin.impl.b.c;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.applovin.impl.b.a.h;
import com.applovin.impl.b.c.d;
import com.applovin.sdk.R;

public class f
extends d {
    private final Button a;
    private final ScrollView b;
    private final FrameLayout c;

    public f(Context context, h h2) {
        super(context);
        View view = LayoutInflater.from((Context)context).inflate(R.layout.applovin_consent_flow_gdpr_phase_learn_more_screen, (ViewGroup)this, true);
        ((TextView)view.findViewById(R.id.title_textview)).setText((CharSequence)h2.f());
        this.a = (Button)view.findViewById(R.id.back_button);
        this.b = (ScrollView)view.findViewById(R.id.scroll_view);
        this.c = (FrameLayout)view.findViewById(R.id.controls_view);
    }

    public Button getBackButton() {
        return this.a;
    }

    @Override
    protected ViewGroup getControlsView() {
        return this.c;
    }

    @Override
    protected ScrollView getScrollView() {
        return this.b;
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

