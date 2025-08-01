/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.services.ads.gmascar.finder.ScarAdapterVersion
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.gmascar.bridges.mobileads;

import android.content.Context;
import com.unity3d.services.ads.gmascar.finder.ScarAdapterVersion;

public interface IMobileAdsBridge {
    public ScarAdapterVersion getAdapterVersion(int var1);

    public Object getInitializationStatus();

    public int getVersionCodeIndex();

    public String getVersionMethodName();

    public String getVersionString();

    public void initialize(Context var1, Object var2);

    public boolean shouldInitialize();
}

