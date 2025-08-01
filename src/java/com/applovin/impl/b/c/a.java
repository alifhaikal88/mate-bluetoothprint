/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.res.Resources
 *  android.text.SpannableString
 *  android.text.method.LinkMovementMethod
 *  android.text.method.MovementMethod
 *  android.text.style.URLSpan
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.ScrollView
 *  android.widget.TextView
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$dimen
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.applovin.sdk.R$string
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.b.c;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.applovin.impl.b.c.d;
import com.applovin.impl.b.c.h;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.R;

public class a
extends d {
    private final Button a;
    private final LinearLayout b;
    private final FrameLayout c;

    public a(Activity activity, com.applovin.impl.b.a.h h2, o o2) {
        super((Context)activity);
        View view = LayoutInflater.from((Context)activity).inflate(R.layout.applovin_consent_flow_gdpr_phase_partners_screen, (ViewGroup)this, true);
        ((TextView)view.findViewById(R.id.title_textview)).setText((CharSequence)activity.getString(R.string.applovin_gdpr_advertising_partners_screen_title));
        ((TextView)view.findViewById(R.id.message_textview)).setText((CharSequence)activity.getString(R.string.applovin_gdpr_advertising_partners_screen_message));
        TextView textView = (TextView)view.findViewById(R.id.partner_links_textview);
        textView.setText((CharSequence)h2.g());
        SpannableString spannableString = (SpannableString)textView.getText();
        int n2 = spannableString.length();
        for (URLSpan uRLSpan : (URLSpan[])spannableString.getSpans(0, n2, URLSpan.class)) {
            int n3 = spannableString.getSpanStart((Object)uRLSpan);
            int n4 = spannableString.getSpanEnd((Object)uRLSpan);
            spannableString.removeSpan((Object)uRLSpan);
            spannableString.setSpan((Object)new h(uRLSpan.getURL(), activity, o2), n3, n4, 33);
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        this.a = (Button)view.findViewById(R.id.back_button);
        this.b = (LinearLayout)view.findViewById(R.id.partners_content_view);
        this.c = (FrameLayout)view.findViewById(R.id.controls_view);
    }

    @Override
    protected void a() {
        int n2;
        super.a();
        ((FrameLayout.LayoutParams)this.b.getLayoutParams()).bottomMargin = n2 = this.getResources().getDimensionPixelSize(R.dimen.applovin_sdk_consentFlowGdprControlsViewHeight);
    }

    public Button getBackButton() {
        return this.a;
    }

    public LinearLayout getContentView() {
        return this.b;
    }

    protected FrameLayout getControlsView() {
        return this.c;
    }

    @Override
    protected ScrollView getScrollView() {
        return null;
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

