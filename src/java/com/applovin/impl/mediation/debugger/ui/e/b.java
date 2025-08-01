/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.Menu
 *  android.view.MenuInflater
 *  android.view.MenuItem
 *  android.view.MotionEvent
 *  android.view.View
 *  android.widget.TextView
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.applovin.sdk.R$menu
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.applovin.impl.mediation.debugger.ui.e;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.applovin.impl.mediation.debugger.ui.a;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;

public class b
extends a {
    private o a;
    private String b;

    private void a() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", this.b);
        intent.putExtra("android.intent.extra.TITLE", "IABTCF_TCString");
        intent.putExtra("android.intent.extra.SUBJECT", "IABTCF_TCString");
        b.safedk_b_startActivity_8b87c7b33381c6910ff213f1f89ebacf(this, Intent.createChooser((Intent)intent, null));
    }

    public static void safedk_b_startActivity_8b87c7b33381c6910ff213f1f89ebacf(b b2, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Lcom/applovin/impl/mediation/debugger/ui/e/b;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.applovin");
        b2.startActivity(intent);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected o getSdk() {
        return this.a;
    }

    public void initialize(o o2) {
        this.a = o2;
        this.b = o2.ab().d();
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/e/b;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_b_onCreate_5968cae05d57bb21d90dcea26f99dde7(bundle);
    }

    public boolean onCreateOptionsMenu(Menu menu2) {
        this.getMenuInflater().inflate(R.menu.mediation_debugger_activity_menu, menu2);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (R.id.action_share == menuItem.getItemId()) {
            this.a();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    protected void safedk_b_onCreate_5968cae05d57bb21d90dcea26f99dde7(Bundle bundle) {
        super.onCreate(bundle);
        this.setContentView(R.layout.mediation_debugger_text_view_activity);
        this.setTitle((CharSequence)"IABTCF_TCString");
        ((TextView)this.findViewById(R.id.textView)).setText((CharSequence)this.b);
    }
}

