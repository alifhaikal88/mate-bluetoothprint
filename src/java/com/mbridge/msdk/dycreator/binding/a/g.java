/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.mbridge.msdk.dycreator.binding.response.SplashResData
 *  com.mbridge.msdk.dycreator.bus.EventBus
 *  java.lang.Object
 */
package com.mbridge.msdk.dycreator.binding.a;

import android.view.View;
import com.mbridge.msdk.dycreator.binding.base.BaseStrategy;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.f.a.a;
import com.mbridge.msdk.dycreator.listener.action.EAction;

public final class g<T extends View, K>
implements BaseStrategy {
    @Override
    public final void bindClickData(View view, a a2) {
        SplashResData splashResData = new SplashResData();
        splashResData.setBaseViewData(a2);
        splashResData.seteAction(EAction.PRIVATE_ADDRESS);
        EventBus.getDefault().post((Object)splashResData);
    }
}

