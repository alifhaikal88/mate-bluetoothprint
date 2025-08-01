/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.media.AudioManager
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Parcelable
 *  android.text.TextUtils
 *  android.view.KeyEvent
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnSystemUiVisibilityChangeListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.Window
 *  android.webkit.WebView
 *  android.widget.FrameLayout
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.ironsource.environment.h
 *  com.ironsource.sdk.a.a
 *  com.ironsource.sdk.a.f
 *  com.ironsource.sdk.c.e
 *  com.ironsource.sdk.c.f
 *  com.ironsource.sdk.controller.g
 *  com.ironsource.sdk.g.b
 *  com.ironsource.sdk.i.a
 *  com.ironsource.sdk.utils.Logger
 *  com.ironsource.sdk.utils.SDKUtils
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.environment.h;
import com.ironsource.environment.thread.a;
import com.ironsource.sdk.a.h;
import com.ironsource.sdk.c.e;
import com.ironsource.sdk.c.f;
import com.ironsource.sdk.controller.A;
import com.ironsource.sdk.controller.g;
import com.ironsource.sdk.controller.n;
import com.ironsource.sdk.controller.x;
import com.ironsource.sdk.controller.z;
import com.ironsource.sdk.d.b;
import com.ironsource.sdk.g.d;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.sdk.utils.d;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;

public class ControllerActivity
extends Activity
implements z,
com.ironsource.sdk.j.f {
    private static final String a = "ControllerActivity";
    private static String b = "removeWebViewContainerView | mContainer is null";
    private static String c = "removeWebViewContainerView | view is null";
    public int currentRequestedRotation = -1;
    private String d;
    private A e;
    private RelativeLayout f;
    private FrameLayout g;
    private boolean h = false;
    private String i;
    private Handler j = new Handler();
    private final Runnable k = new Runnable(this){
        private /* synthetic */ ControllerActivity a;
        {
            this.a = controllerActivity;
        }

        public final void run() {
            this.a.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags((boolean)this.a.h));
        }
    };
    private RelativeLayout.LayoutParams l = new RelativeLayout.LayoutParams(-1, -1);
    private com.ironsource.sdk.g.b m;
    private boolean n;
    private boolean o;

    private void a() {
        String string = a;
        Logger.i((String)string, (String)"clearWebviewController");
        A a2 = this.e;
        if (a2 == null) {
            Logger.i((String)string, (String)"clearWebviewController, null");
            return;
        }
        a2.j = A.g.b;
        this.e.l = null;
        this.e.v = null;
        this.e.a(this.i, "onDestroy");
    }

    private void a(String string) {
        if (string != null) {
            if ("landscape".equalsIgnoreCase(string)) {
                this.b();
                return;
            }
            if ("portrait".equalsIgnoreCase(string)) {
                this.c();
                return;
            }
            if ("device".equalsIgnoreCase(string)) {
                if (h.q((Context)this)) {
                    this.setRequestedOrientation(1);
                    return;
                }
            } else if (this.getRequestedOrientation() == -1) {
                this.setRequestedOrientation(4);
            }
        }
    }

    private void b() {
        int n2 = h.k((Context)this);
        String string = a;
        Logger.i((String)string, (String)"setInitiateLandscapeOrientation");
        if (n2 == 0) {
            Logger.i((String)string, (String)"ROTATION_0");
            this.setRequestedOrientation(0);
            return;
        }
        if (n2 == 2) {
            Logger.i((String)string, (String)"ROTATION_180");
            this.setRequestedOrientation(8);
            return;
        }
        if (n2 == 3) {
            Logger.i((String)string, (String)"ROTATION_270 Right Landscape");
            this.setRequestedOrientation(8);
            return;
        }
        if (n2 == 1) {
            Logger.i((String)string, (String)"ROTATION_90 Left Landscape");
            this.setRequestedOrientation(0);
            return;
        }
        Logger.i((String)string, (String)"No Rotation");
    }

    private void c() {
        int n2 = h.k((Context)this);
        String string = a;
        Logger.i((String)string, (String)"setInitiatePortraitOrientation");
        if (n2 == 0) {
            Logger.i((String)string, (String)"ROTATION_0");
            this.setRequestedOrientation(1);
            return;
        }
        if (n2 == 2) {
            Logger.i((String)string, (String)"ROTATION_180");
            this.setRequestedOrientation(9);
            return;
        }
        if (n2 == 1) {
            Logger.i((String)string, (String)"ROTATION_270 Right Landscape");
            this.setRequestedOrientation(1);
            return;
        }
        if (n2 == 3) {
            Logger.i((String)string, (String)"ROTATION_90 Left Landscape");
            this.setRequestedOrientation(1);
            return;
        }
        Logger.i((String)string, (String)"No Rotation");
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.supersonicads", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public boolean onBackButtonPressed() {
        this.onBackPressed();
        return true;
    }

    public void onBackPressed() {
        Logger.i((String)a, (String)"onBackPressed");
        new com.ironsource.sdk.i.a();
        if (!com.ironsource.sdk.i.a.a((Activity)this)) {
            super.onBackPressed();
        }
    }

    @Override
    public void onCloseRequested() {
        this.finish();
    }

    protected void onCreate(Bundle bundle) {
        com.safedk.android.utils.Logger.d((String)"IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_ControllerActivity_onCreate_469413ac461e1898bf4288dcea1903af(bundle);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onDestroy() {
        super.onDestroy();
        Logger.i((String)a, (String)"onDestroy");
        try {
            ViewGroup viewGroup;
            if (this.f == null) {
                throw new Exception(b);
            }
            ViewGroup viewGroup2 = (ViewGroup)this.g.getParent();
            boolean bl = this.d == null;
            Object object = bl ? viewGroup2.findViewById(1) : e.a().a(this.d).a();
            if (object == null) {
                throw new Exception(c);
            }
            if (this.isFinishing() && (viewGroup = (ViewGroup)object.getParent()) != null) {
                viewGroup.removeView(object);
            }
            viewGroup2.removeView((View)this.g);
        }
        catch (Exception exception) {
            com.ironsource.sdk.a.f.a((h.a)com.ironsource.sdk.a.h.s, (Map)new com.ironsource.sdk.a.a().a((String)"callfailreason", (Object)exception.getMessage()).a);
            String string = a;
            StringBuilder stringBuilder = new StringBuilder("removeWebViewContainerView fail ");
            stringBuilder.append(exception.getMessage());
            Logger.i((String)string, (String)stringBuilder.toString());
        }
        if (!this.n) {
            Logger.i((String)a, (String)"onDestroy | destroyedFromBackground");
            this.a();
        }
    }

    public boolean onKeyDown(int n2, KeyEvent keyEvent) {
        boolean bl;
        if (n2 == 4 && (bl = this.e.h != null)) {
            this.e.g.onHideCustomView();
            return true;
        }
        if (this.h && (n2 == 25 || n2 == 24)) {
            this.j.removeCallbacks(this.k);
            this.j.postDelayed(this.k, 500L);
        }
        return super.onKeyDown(n2, keyEvent);
    }

    @Override
    public void onOrientationChanged(String string, int n2) {
        this.a(string);
    }

    protected void onPause() {
        super.onPause();
        String string = a;
        StringBuilder stringBuilder = new StringBuilder("onPause, isFinishing=");
        stringBuilder.append(this.isFinishing());
        Logger.i((String)string, (String)stringBuilder.toString());
        AudioManager audioManager = (AudioManager)this.getSystemService("audio");
        a.a.b(new Runnable(audioManager){
            private /* synthetic */ AudioManager a;
            {
                this.a = audioManager;
            }

            public final void run() {
                AudioManager audioManager = this.a;
                try {
                    audioManager.abandonAudioFocus(null);
                    return;
                }
                catch (java.lang.Throwable throwable) {
                    throwable.printStackTrace();
                    return;
                }
            }
        });
        A a2 = this.e;
        if (a2 != null) {
            a2.b((Context)this);
            if (!this.o) {
                this.e.i();
            }
            this.e.a(false, "main");
            this.e.a(this.i, "onPause");
        }
        if (this.isFinishing()) {
            this.n = true;
            this.a();
        }
    }

    protected void onResume() {
        super.onResume();
        Logger.i((String)a, (String)"onResume");
        A a2 = this.e;
        if (a2 != null) {
            a2.a((Context)this);
            if (!this.o) {
                this.e.j();
            }
            this.e.a(true, "main");
            this.e.a(this.i, "onResume");
        }
        AudioManager audioManager = (AudioManager)this.getSystemService("audio");
        a.a.b(new Runnable(audioManager){
            private /* synthetic */ AudioManager a;
            {
                this.a = audioManager;
            }

            public final void run() {
                AudioManager audioManager = this.a;
                try {
                    audioManager.requestAudioFocus(null, 3, 2);
                    return;
                }
                catch (java.lang.Throwable throwable) {
                    throwable.printStackTrace();
                    return;
                }
            }
        });
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (!TextUtils.isEmpty((CharSequence)this.i) && d.e.b.toString().equalsIgnoreCase(this.i)) {
            this.m.d = true;
            bundle.putParcelable("state", (Parcelable)this.m);
        }
    }

    protected void onStart() {
        super.onStart();
        Logger.i((String)a, (String)"onStart");
        A a2 = this.e;
        if (a2 != null) {
            a2.a(this.i, "onStart");
        }
    }

    protected void onStop() {
        super.onStop();
        Logger.i((String)a, (String)"onStop");
        A a2 = this.e;
        if (a2 != null) {
            a2.a(this.i, "onStop");
        }
    }

    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Logger.i((String)a, (String)"onUserLeaveHint");
        A a2 = this.e;
        if (a2 != null) {
            a2.a(this.i, "onUserLeaveHint");
        }
    }

    @Override
    public void onVideoEnded() {
        this.toggleKeepScreen(false);
    }

    @Override
    public void onVideoPaused() {
        this.toggleKeepScreen(false);
    }

    @Override
    public void onVideoResumed() {
        this.toggleKeepScreen(true);
    }

    @Override
    public void onVideoStarted() {
        this.toggleKeepScreen(true);
    }

    @Override
    public void onVideoStopped() {
        this.toggleKeepScreen(false);
    }

    public void onWindowFocusChanged(boolean bl) {
        super.onWindowFocusChanged(bl);
        if (this.h && bl) {
            this.runOnUiThread(this.k);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void safedk_ControllerActivity_onCreate_469413ac461e1898bf4288dcea1903af(Bundle bundle) {
        String string;
        boolean bl;
        super.onCreate(bundle);
        try {
            RelativeLayout relativeLayout;
            A a2;
            Logger.i((String)a, (String)"onCreate");
            this.requestWindowFeature(1);
            this.getWindow().setFlags(1024, 1024);
            this.e = a2 = (A)b.a((Context)this).a.a;
            a2.i.setId(1);
            this.e.v = this;
            this.e.l = this;
            Intent intent = this.getIntent();
            this.i = intent.getStringExtra("productType");
            this.h = intent.getBooleanExtra("immersive", false);
            this.d = intent.getStringExtra("adViewId");
            this.n = false;
            this.o = intent.getBooleanExtra("ctrWVPauseResume", false);
            if (this.h) {
                this.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener(this){
                    private /* synthetic */ ControllerActivity a;
                    {
                        this.a = controllerActivity;
                    }

                    public final void onSystemUiVisibilityChange(int n2) {
                        if ((n2 & 4098) == 0) {
                            this.a.j.removeCallbacks(this.a.k);
                            this.a.j.postDelayed(this.a.k, 500L);
                        }
                    }
                });
                this.runOnUiThread(this.k);
            }
            if (!TextUtils.isEmpty((CharSequence)this.i) && d.e.b.toString().equalsIgnoreCase(this.i)) {
                if (bundle != null) {
                    com.ironsource.sdk.g.b b2 = (com.ironsource.sdk.g.b)bundle.getParcelable("state");
                    if (b2 != null) {
                        this.m = b2;
                        this.e.a(b2);
                    }
                    this.finish();
                } else {
                    this.m = this.e.m;
                }
            }
            this.f = relativeLayout = new RelativeLayout((Context)this);
            this.setContentView((View)relativeLayout, (ViewGroup.LayoutParams)this.l);
            string = this.d;
            bl = !TextUtils.isEmpty((CharSequence)string) && !string.equals((Object)Integer.toString((int)1));
        }
        catch (Exception exception) {
            exception.printStackTrace();
            this.finish();
            return;
        }
        FrameLayout frameLayout = !bl ? this.e.i : d.a(this.getApplicationContext(), (View)e.a().a(string).a());
        this.g = frameLayout;
        if (this.f.findViewById(1) == null && this.g.getParent() != null) {
            this.finish();
        }
        Intent intent = this.getIntent();
        String string2 = intent.getStringExtra("orientation_set_flag");
        intent.getIntExtra("rotation_set_flag", 0);
        this.a(string2);
        this.f.addView((View)this.g, (ViewGroup.LayoutParams)this.l);
    }

    public void setRequestedOrientation(int n2) {
        if (this.currentRequestedRotation != n2) {
            String string = a;
            StringBuilder stringBuilder = new StringBuilder("Rotation: Req = ");
            stringBuilder.append(n2);
            stringBuilder.append(" Curr = ");
            stringBuilder.append(this.currentRequestedRotation);
            Logger.i((String)string, (String)stringBuilder.toString());
            this.currentRequestedRotation = n2;
            super.setRequestedOrientation(n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void toggleKeepScreen(boolean bl) {
        void var2_3;
        if (bl) {
            Runnable runnable = new Runnable(this){
                private /* synthetic */ ControllerActivity a;
                {
                    this.a = controllerActivity;
                }

                public final void run() {
                    this.a.getWindow().addFlags(128);
                }
            };
        } else {
            Runnable runnable = new Runnable(this){
                private /* synthetic */ ControllerActivity a;
                {
                    this.a = controllerActivity;
                }

                public final void run() {
                    this.a.getWindow().clearFlags(128);
                }
            };
        }
        this.runOnUiThread((Runnable)var2_3);
    }

}

