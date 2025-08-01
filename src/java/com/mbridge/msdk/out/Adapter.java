/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.mbridge.msdk.out.AdapterListener
 *  com.mbridge.msdk.out.Campaign
 *  java.lang.Object
 *  java.util.List
 */
package com.mbridge.msdk.out;

import android.view.View;
import com.mbridge.msdk.out.AdapterListener;
import com.mbridge.msdk.out.Campaign;
import java.util.List;

public interface Adapter {
    public /* varargs */ boolean init(Object ... var1);

    public boolean loadAd(AdapterListener var1);

    public void registerView(Campaign var1, View var2);

    public void registerView(Campaign var1, View var2, List<View> var3);

    public void unregisterView(Campaign var1, View var2);

    public void unregisterView(Campaign var1, View var2, List<View> var3);
}

