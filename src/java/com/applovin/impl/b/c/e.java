/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Point
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.Spannable
 *  android.text.SpannableString
 *  android.text.method.LinkMovementMethod
 *  android.text.method.MovementMethod
 *  android.text.style.ClickableSpan
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnLayoutChangeListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.Window
 *  android.widget.Button
 *  android.widget.CompoundButton
 *  android.widget.CompoundButton$OnCheckedChangeListener
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.Switch
 *  android.widget.TextView
 *  com.applovin.impl.b.c.a
 *  com.applovin.impl.b.c.b
 *  com.applovin.impl.b.c.c
 *  com.applovin.impl.b.c.f
 *  com.applovin.impl.b.c.g
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$string
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.util.regex.Pattern
 */
package com.applovin.impl.b.c;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.applovin.impl.b.a.h;
import com.applovin.impl.b.c.b;
import com.applovin.impl.b.c.c;
import com.applovin.impl.b.c.f;
import com.applovin.impl.b.c.g;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.regex.Pattern;

public class e
extends Dialog {
    private final RelativeLayout a;
    private final g b;
    private final c c;
    private final com.applovin.impl.b.c.a d;
    private final b e;
    private final f f;
    private int g;

    public e(final Activity activity, Bundle bundle, h h2, final o o2, final a a2) {
        com.applovin.impl.b.c.a a3;
        c c2;
        RelativeLayout relativeLayout;
        g g2;
        b b2;
        f f2;
        super((Context)activity, 16973834);
        this.getWindow().setLayout(-1, -1);
        this.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(this.getContext().getResources().getColor(17170445)));
        Boolean bl = true;
        this.requestWindowFeature(1);
        this.setCancelable(false);
        this.b = g2 = new g(this.getContext(), h2);
        g2.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        g2.getPrivacyPolicySwitch().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(){

            public void onCheckedChanged(CompoundButton compoundButton, boolean bl) {
                e.this.b.getContinueButton().setEnabled(bl);
            }
        });
        g2.getContinueButton().setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                boolean bl = e.this.b.getPersonalizedAdvertisingSwitch().isChecked();
                boolean bl2 = e.this.b.getAnalyticsPurposesSwitch().isChecked();
                if (bl && bl2) {
                    e.this.dismiss();
                    a2.a(bl, bl2);
                    return;
                }
                e e2 = e.this;
                e2.a((View)e2.c, 4);
            }
        });
        g2.getLearnMoreButton().setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                e e2 = e.this;
                e2.a((View)e2.f, 1);
            }
        });
        String string2 = this.getContext().getString(R.string.applovin_gdpr_main_screen_personalized_advertising_purposes_switch_text);
        SpannableString spannableString = new SpannableString((CharSequence)string2);
        StringUtils.addLinks((Spannable)spannableString, Pattern.compile((String)string2), new ClickableSpan(){

            public void onClick(View view) {
                e e2 = e.this;
                e2.a((View)e2.d, 2);
            }
        }, true);
        g2.getPersonalizedAdvertisingSwitchTextView().setText((CharSequence)spannableString);
        g2.getPersonalizedAdvertisingSwitchTextView().setMovementMethod(LinkMovementMethod.getInstance());
        String string3 = this.getContext().getString(R.string.applovin_gdpr_main_screen_analytics_purposes_switch_text);
        SpannableString spannableString2 = new SpannableString((CharSequence)string3);
        StringUtils.addLinks((Spannable)spannableString2, Pattern.compile((String)string3), new ClickableSpan(){

            public void onClick(View view) {
                e e2 = e.this;
                e2.a((View)e2.e, 3);
            }
        }, true);
        g2.getAnalyticsPurposesSwitchTextView().setText((CharSequence)spannableString2);
        g2.getAnalyticsPurposesSwitchTextView().setMovementMethod(LinkMovementMethod.getInstance());
        final Uri uri = o2.aa().e();
        boolean bl2 = uri != null;
        int n2 = bl2 ? R.string.applovin_gdpr_main_screen_pp_and_tos_switch_text : R.string.applovin_gdpr_main_screen_privacy_policy_switch_text;
        SpannableString spannableString3 = new SpannableString((CharSequence)this.getContext().getString(n2));
        Pattern pattern = Pattern.compile((String)this.getContext().getString(R.string.applovin_privacy_policy_text));
        ClickableSpan clickableSpan = new ClickableSpan(){

            public void onClick(View view) {
                w.a((Uri)o2.aa().d(), (Activity)activity, (o)o2);
            }
        };
        StringUtils.addLinks((Spannable)spannableString3, pattern, clickableSpan, true);
        String string4 = this.getContext().getString(R.string.applovin_alt_privacy_policy_text);
        if (AppLovinSdkUtils.isValidString((String)string4)) {
            StringUtils.addLinks((Spannable)spannableString3, Pattern.compile((String)string4), clickableSpan, true);
        }
        if (bl2) {
            StringUtils.addLinks((Spannable)spannableString3, Pattern.compile((String)this.getContext().getString(R.string.applovin_terms_of_use_text)), new ClickableSpan(){

                public void onClick(View view) {
                    w.a((Uri)uri, (Activity)activity, (o)o2);
                }
            }, true);
        }
        g2.getPrivacyPolicySwitchTextView().setText((CharSequence)spannableString3);
        g2.getPrivacyPolicySwitchTextView().setMovementMethod(LinkMovementMethod.getInstance());
        g2.getPersonalizedAdvertisingSwitch().setChecked(((Boolean)o2.b(d.t, (Object)bl)).booleanValue());
        g2.getAnalyticsPurposesSwitch().setChecked(((Boolean)o2.b(d.u, (Object)bl)).booleanValue());
        g2.getPrivacyPolicySwitch().setChecked(((Boolean)o2.b(d.v, (Object)bl)).booleanValue());
        this.c = c2 = new c(this.getContext(), h2);
        c2.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        c2.getBackButton().setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                e e2 = e.this;
                e2.a((View)e2.c);
            }
        });
        c2.getUnderstandAndConfirmButton().setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                boolean bl = e.this.b.getPersonalizedAdvertisingSwitch().isChecked();
                boolean bl2 = e.this.b.getAnalyticsPurposesSwitch().isChecked();
                e.this.dismiss();
                a2.a(bl, bl2);
            }
        });
        this.d = a3 = new com.applovin.impl.b.c.a(activity, h2, o2);
        a3.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        a3.getBackButton().setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                e e2 = e.this;
                e2.a((View)e2.d);
            }
        });
        this.e = b2 = new b(activity, h2, o2);
        b2.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        b2.getBackButton().setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                e e2 = e.this;
                e2.a((View)e2.e);
            }
        });
        this.f = f2 = new f(this.getContext(), h2);
        f2.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        f2.getBackButton().setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                e e2 = e.this;
                e2.a((View)e2.f);
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        g2.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a = relativeLayout = new RelativeLayout(this.getContext());
        relativeLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        relativeLayout.setBackgroundColor(this.getContext().getResources().getColor(17170445));
        relativeLayout.addView((View)g2);
        this.g = 0;
        this.a(bundle);
    }

    private View a(int n2) {
        if (n2 == 0) {
            return this.b;
        }
        if (n2 == 1) {
            return this.f;
        }
        if (n2 == 2) {
            return this.d;
        }
        if (n2 == 3) {
            return this.e;
        }
        return this.c;
    }

    private void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int n2 = bundle.getInt("current_showing_view_id");
        if (n2 != 0) {
            this.a(this.a(n2), n2);
        }
        boolean bl = bundle.getBoolean("advertising_partners_switch_state");
        this.b.getPersonalizedAdvertisingSwitch().setChecked(bl);
        boolean bl2 = bundle.getBoolean("analytics_partners_switch_state");
        this.b.getAnalyticsPurposesSwitch().setChecked(bl2);
        boolean bl3 = bundle.getBoolean("privacy_policy_switch_state");
        this.b.getPrivacyPolicySwitch().setChecked(bl3);
    }

    private void a(View view) {
        this.a.removeView(view);
        this.g = 0;
    }

    private void a(View view, int n2) {
        if (view.getParent() != null) {
            view.bringToFront();
            return;
        }
        this.a.addView(view);
        this.g = n2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void b() {
        block3 : {
            block2 : {
                var1_1 = com.applovin.impl.sdk.utils.h.a(this.getContext());
                var2_2 = AppLovinSdkUtils.getOrientation((Context)this.getContext()) == 1;
                var3_3 = true ^ AppLovinSdkUtils.isTablet((Context)this.getContext());
                var4_4 = 0.1;
                var6_5 = 0.05;
                if (!var3_3) break block2;
                if (!var2_2) ** GOTO lbl15
                var4_4 = var6_5;
                break block3;
            }
            if (var2_2) {
                var6_5 = var4_4;
            } else {
                var6_5 = 0.075;
lbl15: // 2 sources:
                var4_4 = 0.2;
            }
        }
        var8_6 = var1_1.x;
        Double.isNaN((double)var8_6);
        var11_7 = (int)(var8_6 * var4_4);
        var12_8 = var1_1.y;
        Double.isNaN((double)var12_8);
        var15_9 = (int)(var12_8 * var6_5);
        var16_10 = (FrameLayout.LayoutParams)this.a.getLayoutParams();
        var16_10.setMargins(var11_7, var15_9, var11_7, var15_9);
        this.a.setLayoutParams((ViewGroup.LayoutParams)var16_10);
        this.b.a();
        this.c.a();
        this.f.a();
        this.d.a();
        this.e.a();
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putInt("current_showing_view_id", this.g);
        bundle.putBoolean("advertising_partners_switch_state", this.b.getPersonalizedAdvertisingSwitch().isChecked());
        bundle.putBoolean("analytics_partners_switch_state", this.b.getAnalyticsPurposesSwitch().isChecked());
        bundle.putBoolean("privacy_policy_switch_state", this.b.getPrivacyPolicySwitch().isChecked());
        return bundle;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.getWindow().getDecorView().getRootView().addOnLayoutChangeListener(new View.OnLayoutChangeListener(){

            public void onLayoutChange(View view, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
                boolean bl = n2 != n6 || n4 != n8 || n5 != n9 || n3 != n7;
                if (!bl) {
                    return;
                }
                e.this.b();
            }
        });
        this.b();
        this.setContentView((View)this.a);
    }

    public static interface a {
        public void a(boolean var1, boolean var2);
    }

}

