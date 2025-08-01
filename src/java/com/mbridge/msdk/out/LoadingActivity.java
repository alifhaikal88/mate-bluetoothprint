/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.widget.MBImageView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.c.b;
import com.mbridge.msdk.foundation.same.c.c;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.widget.MBImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;

public class LoadingActivity
extends Activity {
    private Bitmap abitmap;
    BroadcastReceiver broadcastReceiver = new BroadcastReceiver(){

        public void onReceive(Context context, Intent intent) {
            Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/out/LoadingActivity$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            this.safedk_LoadingActivity$2_onReceive_5978b792635269d3f806b7dc22f76c4e(context, intent);
        }

        public void safedk_LoadingActivity$2_onReceive_5978b792635269d3f806b7dc22f76c4e(Context context, Intent intent) {
            LoadingActivity.this.finish();
        }
    };
    private c cipl = new c(){

        @Override
        public void onFailedLoad(String string2, String string3) {
        }

        @Override
        public void onSuccessLoad(Bitmap bitmap, String string2) {
            if (LoadingActivity.this.img_icon != null && bitmap != null && !bitmap.isRecycled() && ((String)LoadingActivity.this.img_icon.getTag()).equals((Object)string2)) {
                LoadingActivity.this.img_icon.setImageBitmap(bitmap);
                LoadingActivity.this.abitmap = bitmap;
            }
        }
    };
    private Drawable drawable;
    private String icon_url;
    private ImageView img_icon;
    private OnLoadingDialogCallback mCallback;
    private RelativeLayout rlayout;
    private RelativeLayout rlayout_main;

    private View initView() {
        if (this.rlayout_main == null) {
            this.rlayout_main = new RelativeLayout((Context)this);
            this.rlayout = new RelativeLayout((Context)this);
            int n2 = af.b((Context)this, 15.0f);
            this.rlayout.setPadding(n2, n2, n2, n2);
            int n3 = this.getResources().getIdentifier("mbridge_native_bg_loading_camera", "drawable", this.getPackageName());
            this.rlayout.setBackgroundResource(n3);
            TextView textView = new TextView((Context)this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(af.b((Context)this, 140.0f), af.b((Context)this, 31.5f));
            this.rlayout.addView((View)textView, (ViewGroup.LayoutParams)layoutParams);
            MBImageView mBImageView = new MBImageView((Context)this);
            this.img_icon = mBImageView;
            mBImageView.setId(af.a());
            this.img_icon.setTag((Object)this.icon_url);
            if (!TextUtils.isEmpty((CharSequence)this.icon_url)) {
                b.a(this.getApplicationContext()).a(this.icon_url, this.cipl);
            }
            int n4 = af.b((Context)this, 64.0f);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(n4, n4);
            layoutParams2.addRule(13, -1);
            this.rlayout.addView((View)this.img_icon, (ViewGroup.LayoutParams)layoutParams2);
            TextView textView2 = new TextView((Context)this);
            textView2.setSingleLine();
            textView2.setTextColor(-1);
            textView2.setTextSize(16.0f);
            textView2.setText((CharSequence)"Relax while loading....");
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(3, this.img_icon.getId());
            layoutParams3.addRule(14, -1);
            this.rlayout.addView((View)textView2, (ViewGroup.LayoutParams)layoutParams3);
            this.rlayout_main.addView((View)this.rlayout, (ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        }
        return this.rlayout_main;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.mintegral.msdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/out/LoadingActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_LoadingActivity_onCreate_06671d0a7fac8b0ff60d035c6c04ee3b(bundle);
    }

    protected void onDestroy() {
        ImageView imageView;
        BroadcastReceiver broadcastReceiver = this.broadcastReceiver;
        if (broadcastReceiver != null) {
            this.unregisterReceiver(broadcastReceiver);
        }
        if ((imageView = this.img_icon) != null) {
            imageView.setImageBitmap(null);
        }
        this.img_icon = null;
        this.rlayout_main = null;
        this.cipl = null;
        this.drawable = null;
        RelativeLayout relativeLayout = this.rlayout;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundDrawable(null);
        }
        this.rlayout = null;
        Bitmap bitmap = this.abitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.abitmap = null;
        }
        super.onDestroy();
    }

    protected void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ExitApp");
        BroadcastReceiver broadcastReceiver = this.broadcastReceiver;
        if (broadcastReceiver != null) {
            this.registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    protected void safedk_LoadingActivity_onCreate_06671d0a7fac8b0ff60d035c6c04ee3b(Bundle bundle) {
        super.onCreate(bundle);
        if (this.getIntent().hasExtra("icon_url")) {
            this.icon_url = this.getIntent().getStringExtra("icon_url");
        }
        this.setContentView(this.initView());
    }

    public static interface OnLoadingDialogCallback {
        public void onCancel(CampaignEx var1);
    }

}

