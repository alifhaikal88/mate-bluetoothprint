/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  com.applovin.communicator.AppLovinCommunicator
 *  com.applovin.communicator.AppLovinCommunicatorSubscriber
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$style
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Class
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.w;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

public abstract class a
extends Activity
implements AppLovinCommunicatorSubscriber {
    protected List<String> communicatorTopics = new ArrayList();

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public String getCommunicatorId() {
        return this.getClass().getSimpleName();
    }

    protected abstract o getSdk();

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/a;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_a_onCreate_3d16a3b8cb09e12b5c34c42c39cebef6(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        List<String> list = this.communicatorTopics;
        if (list != null && list.size() > 0) {
            AppLovinCommunicator.getInstance((Context)this).unsubscribe((AppLovinCommunicatorSubscriber)this, this.communicatorTopics);
        }
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
    }

    protected void safedk_a_onCreate_3d16a3b8cb09e12b5c34c42c39cebef6(Bundle bundle) {
        List<String> list;
        super.onCreate(bundle);
        if (this.getSdk() != null && !w.a((Context)this, (o)this.getSdk())) {
            this.setTheme(R.style.com_applovin_mediation_MaxDebuggerActivity_Theme_Live);
        }
        if ((list = this.communicatorTopics) != null && list.size() > 0) {
            AppLovinCommunicator.getInstance((Context)this).subscribe((AppLovinCommunicatorSubscriber)this, this.communicatorTopics);
        }
    }
}

