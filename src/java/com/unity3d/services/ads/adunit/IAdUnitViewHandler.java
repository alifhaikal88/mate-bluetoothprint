/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.view.View
 *  com.unity3d.services.ads.adunit.IAdUnitActivity
 *  java.lang.Object
 */
package com.unity3d.services.ads.adunit;

import android.os.Bundle;
import android.view.View;
import com.unity3d.services.ads.adunit.IAdUnitActivity;

public interface IAdUnitViewHandler {
    public boolean create(IAdUnitActivity var1);

    public boolean destroy();

    public View getView();

    public void onCreate(IAdUnitActivity var1, Bundle var2);

    public void onDestroy(IAdUnitActivity var1);

    public void onPause(IAdUnitActivity var1);

    public void onResume(IAdUnitActivity var1);

    public void onStart(IAdUnitActivity var1);

    public void onStop(IAdUnitActivity var1);
}

