/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  android.widget.TextView
 *  com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity
 *  com.applovin.impl.a.a.a.a
 *  com.applovin.impl.a.a.b.a.b
 *  com.applovin.impl.a.a.b.a.b$a
 *  com.applovin.impl.mediation.debugger.ui.d.a
 *  com.applovin.impl.mediation.debugger.ui.d.c
 *  com.applovin.impl.mediation.debugger.ui.d.d
 *  com.applovin.impl.sdk.a
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.impl.sdk.utils.b$a
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.applovin.sdk.R$string
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.impl.a.a.b.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.impl.a.a.b.a.b;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.b;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.List;

public class a
extends Activity {
    private b a;
    private FrameLayout b;
    private ListView c;

    private void a(int n2) {
        TextView textView = new TextView((Context)this);
        textView.setGravity(17);
        textView.setTextSize(18.0f);
        textView.setText(n2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        this.b.addView((View)textView, (ViewGroup.LayoutParams)layoutParams);
        this.b.bringChildToFront((View)textView);
    }

    public void a(b b2, final com.applovin.impl.sdk.a a2) {
        this.a = b2;
        b2.a(new d.a(){

            @Override
            public void onClick(final com.applovin.impl.mediation.debugger.ui.d.a a22, c c2) {
                if (a22.a() != b.a.a.ordinal()) {
                    return;
                }
                com.applovin.impl.sdk.utils.b.a((Context)a.this, MaxCreativeDebuggerDisplayedAdActivity.class, (com.applovin.impl.sdk.a)a2, (b.a)new b.a<MaxCreativeDebuggerDisplayedAdActivity>(){

                    public void a(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
                        maxCreativeDebuggerDisplayedAdActivity.a((com.applovin.impl.a.a.a.a)a.this.a.d().get(a22.b()), a.this.a.c());
                    }

                    public /* synthetic */ void onActivityCreated(Activity activity) {
                        this.a((MaxCreativeDebuggerDisplayedAdActivity)activity);
                    }
                });
            }

        });
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/a/a/b/a/a;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_a_onCreate_2971fe004f9495dcf4bd3f17701c63d0(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        b b2 = this.a;
        if (b2 != null) {
            b2.a(null);
            this.a.a();
        }
    }

    protected void onStart() {
        super.onStart();
        this.c.setAdapter((ListAdapter)this.a);
        b b2 = this.a;
        if (b2 != null && !b2.c().ac().d()) {
            this.a(R.string.applovin_creative_debugger_disabled_text);
            return;
        }
        b b3 = this.a;
        if (b3 != null && b3.b()) {
            this.a(R.string.applovin_creative_debugger_no_ads_text);
        }
    }

    protected void safedk_a_onCreate_2971fe004f9495dcf4bd3f17701c63d0(Bundle bundle) {
        super.onCreate(bundle);
        this.setTitle((CharSequence)"MAX Creative Debugger");
        this.setContentView(R.layout.mediation_debugger_list_view);
        this.b = (FrameLayout)this.findViewById(16908290);
        this.c = (ListView)this.findViewById(R.id.listView);
    }

}

