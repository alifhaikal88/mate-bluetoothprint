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
 *  android.widget.Switch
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
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import com.applovin.impl.b.a.h;
import com.applovin.impl.b.c.d;
import com.applovin.sdk.R;

public class g
extends d {
    private final TextView a;
    private final TextView b;
    private final TextView c;
    private final Switch d;
    private final Switch e;
    private final Switch f;
    private final Button g;
    private final Button h;
    private final ScrollView i;
    private final LinearLayout j;

    public g(Context context, h h2) {
        super(context);
        View view = LayoutInflater.from((Context)context).inflate(R.layout.applovin_consent_flow_gdpr_phase_main_screen, (ViewGroup)this, true);
        ((TextView)view.findViewById(R.id.title_textview)).setText((CharSequence)h2.e());
        this.a = (TextView)view.findViewById(R.id.personalized_advertising_switch_textview);
        this.b = (TextView)view.findViewById(R.id.analytics_purposes_switch_textview);
        this.c = (TextView)view.findViewById(R.id.privacy_policy_switch_textview);
        this.d = (Switch)view.findViewById(R.id.personalized_advertising_switch);
        this.e = (Switch)view.findViewById(R.id.analytics_purposes_switch);
        this.f = (Switch)view.findViewById(R.id.privacy_policy_switch);
        this.g = (Button)view.findViewById(R.id.continue_button);
        this.h = (Button)view.findViewById(R.id.learn_more_button);
        this.i = (ScrollView)view.findViewById(R.id.scroll_view);
        this.j = (LinearLayout)view.findViewById(R.id.controls_view);
    }

    public Switch getAnalyticsPurposesSwitch() {
        return this.e;
    }

    public TextView getAnalyticsPurposesSwitchTextView() {
        return this.b;
    }

    public Button getContinueButton() {
        return this.g;
    }

    @Override
    protected ViewGroup getControlsView() {
        return this.j;
    }

    public Button getLearnMoreButton() {
        return this.h;
    }

    public Switch getPersonalizedAdvertisingSwitch() {
        return this.d;
    }

    public TextView getPersonalizedAdvertisingSwitchTextView() {
        return this.a;
    }

    public Switch getPrivacyPolicySwitch() {
        return this.f;
    }

    public TextView getPrivacyPolicySwitchTextView() {
        return this.c;
    }

    @Override
    protected ScrollView getScrollView() {
        return this.i;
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

