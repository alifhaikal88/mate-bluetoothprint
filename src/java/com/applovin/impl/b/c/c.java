/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.Button
 *  android.widget.LinearLayout
 *  android.widget.ScrollView
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 */
package com.applovin.impl.b.c;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.applovin.impl.b.a.h;
import com.applovin.impl.b.c.d;
import com.applovin.sdk.R;

public class c
extends d {
    private final Button a;
    private final Button b;
    private final ScrollView c;
    private final LinearLayout d;

    public c(Context context, h h2) {
        super(context);
        View view = LayoutInflater.from((Context)context).inflate(R.layout.applovin_consent_flow_gdpr_are_you_sure_screen, (ViewGroup)this, true);
        this.a = (Button)view.findViewById(R.id.back_button);
        this.b = (Button)view.findViewById(R.id.understand_and_confirm_button);
        this.c = (ScrollView)view.findViewById(R.id.scroll_view);
        this.d = (LinearLayout)view.findViewById(R.id.controls_view);
    }

    public Button getBackButton() {
        return this.a;
    }

    @Override
    protected ViewGroup getControlsView() {
        return this.d;
    }

    @Override
    protected ScrollView getScrollView() {
        return this.c;
    }

    public Button getUnderstandAndConfirmButton() {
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

