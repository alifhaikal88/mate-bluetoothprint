/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.KeyEvent
 *  android.view.MotionEvent
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  com.unity3d.services.ads.adunit.AdUnitRelativeLayout
 *  com.unity3d.services.ads.adunit.IAdUnitViewHandlerFactory
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  java.lang.Integer
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Map
 */
package com.unity3d.services.ads.adunit;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import com.unity3d.services.ads.adunit.AdUnitActivityController;
import com.unity3d.services.ads.adunit.AdUnitRelativeLayout;
import com.unity3d.services.ads.adunit.AdUnitViewHandlerFactory;
import com.unity3d.services.ads.adunit.IAdUnitActivity;
import com.unity3d.services.ads.adunit.IAdUnitViewHandler;
import com.unity3d.services.ads.adunit.IAdUnitViewHandlerFactory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import java.util.ArrayList;
import java.util.Map;

public class AdUnitActivity
extends Activity
implements IAdUnitActivity {
    public static final String EXTRA_ACTIVITY_ID = "activityId";
    public static final String EXTRA_DISPLAY_CUTOUT_MODE = "displayCutoutMode";
    public static final String EXTRA_KEEP_SCREEN_ON = "keepScreenOn";
    public static final String EXTRA_KEY_EVENT_LIST = "keyEvents";
    public static final String EXTRA_ORIENTATION = "orientation";
    public static final String EXTRA_SYSTEM_UI_VISIBILITY = "systemUiVisibility";
    public static final String EXTRA_VIEWS = "views";
    protected AdUnitActivityController _controller;

    protected AdUnitActivityController createController() {
        return new AdUnitActivityController(this, SharedInstances.INSTANCE.getWebViewEventSender(), new AdUnitViewHandlerFactory());
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.unity3d.ads", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public Activity getActivity() {
        return this;
    }

    @Override
    public Context getContext() {
        return this;
    }

    @Override
    public AdUnitRelativeLayout getLayout() {
        return this._controller.getLayout();
    }

    @Override
    public Map<String, Integer> getViewFrame(String string) {
        return this._controller.getViewFrame(string);
    }

    public IAdUnitViewHandler getViewHandler(String string) {
        return this._controller.getViewHandler(string);
    }

    @Override
    public String[] getViews() {
        return this._controller.getViews();
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"UnityAds|SafeDK: Execution> Lcom/unity3d/services/ads/adunit/AdUnitActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_AdUnitActivity_onCreate_0dc9621edcc4334f87366c92436d2a28(bundle);
    }

    protected void onDestroy() {
        AdUnitActivityController adUnitActivityController = this._controller;
        if (adUnitActivityController != null) {
            adUnitActivityController.onDestroy();
        }
        super.onDestroy();
    }

    public boolean onKeyDown(int n2, KeyEvent keyEvent) {
        return this._controller.onKeyDown(n2, keyEvent);
    }

    protected void onPause() {
        super.onPause();
        this._controller.onPause();
    }

    public void onRequestPermissionsResult(int n2, String[] arrstring, int[] arrn) {
        this._controller.onRequestPermissionsResult(n2, arrstring, arrn);
    }

    protected void onResume() {
        super.onResume();
        this._controller.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this._controller.onSaveInstanceState(bundle);
    }

    protected void onStart() {
        super.onStart();
        this._controller.onStart();
    }

    protected void onStop() {
        super.onStop();
        this._controller.onStop();
    }

    public void onWindowFocusChanged(boolean bl) {
        this._controller.onWindowFocusChanged(bl);
        super.onWindowFocusChanged(bl);
    }

    protected void safedk_AdUnitActivity_onCreate_0dc9621edcc4334f87366c92436d2a28(Bundle bundle) {
        AdUnitActivityController adUnitActivityController;
        super.onCreate(bundle);
        this._controller = adUnitActivityController = this.createController();
        adUnitActivityController.onCreate(bundle);
    }

    @Override
    public boolean setKeepScreenOn(boolean bl) {
        return this._controller.setKeepScreenOn(bl);
    }

    @Override
    public void setKeyEventList(ArrayList<Integer> arrayList) {
        this._controller.setKeyEventList(arrayList);
    }

    @Override
    public void setLayoutInDisplayCutoutMode(int n2) {
        this._controller.setLayoutInDisplayCutoutMode(n2);
    }

    @Override
    public void setOrientation(int n2) {
        this._controller.setOrientation(n2);
    }

    @Override
    public boolean setSystemUiVisibility(int n2) {
        return this._controller.setSystemUiVisibility(n2);
    }

    @Override
    public void setViewFrame(String string, int n2, int n3, int n4, int n5) {
        this._controller.setViewFrame(string, n2, n3, n4, n5);
    }

    @Override
    public void setViews(String[] arrstring) {
        this._controller.setViews(arrstring);
    }
}

