/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  com.mbridge.msdk.activity.DomainMBCommonActivity
 *  com.mbridge.msdk.foundation.webview.BrowserView
 *  com.mbridge.msdk.foundation.webview.BrowserView$a
 *  com.mbridge.msdk.foundation.webview.b
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 */
package com.mbridge.msdk.activity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import com.mbridge.msdk.activity.DomainMBCommonActivity;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.b;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

public class MBCommonActivity
extends DomainMBCommonActivity {
    private boolean b = false;

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.mintegral.msdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void finish() {
        BrowserView browserView;
        if (this.browserView != null) {
            this.browserView.setListener(null);
            this.browserView.destroy();
        }
        if ((browserView = (BrowserView)b.a.remove((Object)this.a)) != null) {
            browserView.setListener(null);
            browserView.destroy();
        }
        this.b = true;
        super.finish();
    }

    public void onCreate(Bundle bundle) {
        Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/activity/MBCommonActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_MBCommonActivity_onCreate_d4f4f5db23701c5c95d99ea979daa5ea(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        if (!this.b) {
            BrowserView browserView;
            if (this.browserView != null) {
                this.browserView.setListener(null);
                this.browserView.destroy();
            }
            if ((browserView = (BrowserView)b.a.remove((Object)this.a)) != null) {
                browserView.setListener(null);
                browserView.destroy();
            }
        }
    }

    public void safedk_MBCommonActivity_onCreate_d4f4f5db23701c5c95d99ea979daa5ea(Bundle bundle) {
        if (Build.VERSION.SDK_INT != 26) {
            this.setRequestedOrientation(1);
        }
        super.onCreate(bundle);
    }
}

