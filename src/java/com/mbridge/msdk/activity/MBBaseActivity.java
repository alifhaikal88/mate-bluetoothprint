/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.view.Display
 *  android.view.DisplayCutout
 *  android.view.MotionEvent
 *  android.view.OrientationEventListener
 *  android.view.View
 *  android.view.Window
 *  android.view.WindowInsets
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.mbridge.msdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.mbridge.msdk.foundation.c.b;
import com.mbridge.msdk.foundation.tools.aa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;

public abstract class MBBaseActivity
extends Activity {
    private OrientationEventListener a;
    private Display b;
    private int c = -1;

    private int a() {
        Display display;
        if (this.b == null) {
            this.b = Build.VERSION.SDK_INT >= 30 ? this.getDisplay() : ((WindowManager)this.getSystemService("window")).getDefaultDisplay();
        }
        if ((display = this.b) != null) {
            return display.getRotation();
        }
        return -1;
    }

    private void b() {
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                this.getWindow().addFlags(67108864);
                this.getWindow().getDecorView().setSystemUiVisibility(4098);
                return;
            }
            this.getWindow().getDecorView().setSystemUiVisibility(2);
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)"MBBaseActivity", (String)throwable.getMessage());
            return;
        }
    }

    static /* synthetic */ void e(MBBaseActivity mBBaseActivity) {
        OrientationEventListener orientationEventListener;
        mBBaseActivity.a = orientationEventListener = new OrientationEventListener((Context)mBBaseActivity, 1){

            public final void onOrientationChanged(int n2) {
                int n3 = MBBaseActivity.this.b != null ? MBBaseActivity.this.b.getRotation() : 0;
                if (n3 == 1 && MBBaseActivity.this.c != 1) {
                    MBBaseActivity.this.c = 1;
                    MBBaseActivity.this.getNotchParams();
                    aa.d((String)"MBBaseActivity", (String)"Orientation Left");
                    return;
                }
                if (n3 == 3 && MBBaseActivity.this.c != 2) {
                    MBBaseActivity.this.c = 2;
                    MBBaseActivity.this.getNotchParams();
                    aa.d((String)"MBBaseActivity", (String)"Orientation Right");
                    return;
                }
                if (n3 == 0 && MBBaseActivity.this.c != 3) {
                    MBBaseActivity.this.c = 3;
                    MBBaseActivity.this.getNotchParams();
                    aa.d((String)"MBBaseActivity", (String)"Orientation Top");
                    return;
                }
                if (n3 == 2 && MBBaseActivity.this.c != 4) {
                    MBBaseActivity.this.c = 4;
                    MBBaseActivity.this.getNotchParams();
                    aa.d((String)"MBBaseActivity", (String)"Orientation Bottom");
                }
            }
        };
        if (orientationEventListener.canDetectOrientation()) {
            mBBaseActivity.a.enable();
            return;
        }
        mBBaseActivity.a.disable();
        mBBaseActivity.a = null;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.mintegral.msdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void getNotchParams() {
        this.getWindow().getDecorView().postDelayed(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final void run() {
                int n2;
                int n3;
                int n4;
                int n5;
                int n6;
                block14 : {
                    block12 : {
                        int n7;
                        int n8;
                        block13 : {
                            int n9;
                            MBBaseActivity mBBaseActivity;
                            try {
                                DisplayCutout displayCutout;
                                if (Build.VERSION.SDK_INT < 23) return;
                                WindowInsets windowInsets = MBBaseActivity.this.getWindow().getDecorView().getRootWindowInsets();
                                if (windowInsets == null || Build.VERSION.SDK_INT < 28 || (displayCutout = windowInsets.getDisplayCutout()) == null) break block12;
                                n5 = displayCutout.getSafeInsetLeft();
                                n2 = displayCutout.getSafeInsetRight();
                                n3 = displayCutout.getSafeInsetTop();
                                n8 = displayCutout.getSafeInsetBottom();
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("NOTCH Left:");
                                stringBuilder.append(n5);
                                stringBuilder.append(" Right:");
                                stringBuilder.append(n2);
                                stringBuilder.append(" Top:");
                                stringBuilder.append(n3);
                                stringBuilder.append(" Bottom:");
                                stringBuilder.append(n8);
                                aa.d((String)"MBBaseActivity", (String)stringBuilder.toString());
                                n7 = MBBaseActivity.this.b != null ? MBBaseActivity.this.b.getRotation() : MBBaseActivity.this.a();
                                if (MBBaseActivity.this.c == -1) {
                                    mBBaseActivity = MBBaseActivity.this;
                                    n9 = n7 == 0 ? 3 : (n7 == 1 ? 1 : (n7 == 2 ? 4 : (n7 == 3 ? 2 : -1)));
                                }
                                break block13;
                            }
                            catch (Exception exception) {
                                aa.d((String)"MBBaseActivity", (String)exception.getMessage());
                                return;
                            }
                            mBBaseActivity.c = n9;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(MBBaseActivity.this.c);
                            stringBuilder.append("");
                            aa.d((String)"MBBaseActivity", (String)stringBuilder.toString());
                        }
                        if (n7 != 0) {
                            if (n7 != 1) {
                                if (n7 != 2) {
                                    if (n7 != 3) {
                                        n4 = n8;
                                        n6 = -1;
                                    } else {
                                        n4 = n8;
                                        n6 = 270;
                                    }
                                } else {
                                    n4 = n8;
                                    n6 = 180;
                                }
                            } else {
                                n4 = n8;
                                n6 = 90;
                            }
                        } else {
                            n4 = n8;
                            n6 = 0;
                        }
                        break block14;
                    }
                    n6 = -1;
                    n5 = 0;
                    n2 = 0;
                    n3 = 0;
                    n4 = 0;
                }
                MBBaseActivity.this.setTopControllerPadding(n6, n5, n2, n3, n4);
                if (MBBaseActivity.this.a != null) return;
                {
                    MBBaseActivity.e(MBBaseActivity.this);
                    return;
                }
            }
        }, 500L);
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/activity/MBBaseActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_MBBaseActivity_onCreate_b268bdad8af27f0edf7301869840a58a(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        OrientationEventListener orientationEventListener = this.a;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.a = null;
        }
    }

    protected void onResume() {
        super.onResume();
        if (b.c) {
            return;
        }
        this.getNotchParams();
        this.b();
    }

    public void onWindowFocusChanged(boolean bl) {
        super.onWindowFocusChanged(bl);
        this.b();
    }

    protected void safedk_MBBaseActivity_onCreate_b268bdad8af27f0edf7301869840a58a(Bundle bundle) {
        super.onCreate(bundle);
        try {
            this.requestWindowFeature(1);
            this.getWindow().setFlags(1024, 1024);
            this.getWindow().addFlags(512);
            this.b();
            this.a();
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams layoutParams = this.getWindow().getAttributes();
                layoutParams.layoutInDisplayCutoutMode = 1;
                this.getWindow().setAttributes(layoutParams);
                return;
            }
        }
        catch (Exception exception) {
            aa.d((String)"MBBaseActivity", (String)exception.getMessage());
        }
    }

    public abstract void setTopControllerPadding(int var1, int var2, int var3, int var4, int var5);

}

