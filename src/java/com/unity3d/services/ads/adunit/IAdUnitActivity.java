/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  com.unity3d.services.ads.adunit.AdUnitRelativeLayout
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Map
 */
package com.unity3d.services.ads.adunit;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.unity3d.services.ads.adunit.AdUnitRelativeLayout;
import java.util.ArrayList;
import java.util.Map;

public interface IAdUnitActivity {
    public void addContentView(View var1, ViewGroup.LayoutParams var2);

    public void finish();

    public Activity getActivity();

    public Context getContext();

    public Intent getIntent();

    public AdUnitRelativeLayout getLayout();

    public int getRequestedOrientation();

    public Map<String, Integer> getViewFrame(String var1);

    public String[] getViews();

    public Window getWindow();

    public boolean isFinishing();

    public void requestPermissions(String[] var1, int var2);

    public boolean setKeepScreenOn(boolean var1);

    public void setKeyEventList(ArrayList<Integer> var1);

    public void setLayoutInDisplayCutoutMode(int var1);

    public void setOrientation(int var1);

    public void setRequestedOrientation(int var1);

    public boolean setSystemUiVisibility(int var1);

    public void setViewFrame(String var1, int var2, int var3, int var4, int var5);

    public void setViews(String[] var1);
}

