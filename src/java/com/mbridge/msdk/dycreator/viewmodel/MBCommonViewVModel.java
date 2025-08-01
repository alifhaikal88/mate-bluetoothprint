/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.dycreator.binding.response.SplashResData
 *  com.mbridge.msdk.dycreator.binding.response.base.BaseRespData
 *  com.mbridge.msdk.dycreator.bus.EventBus
 *  com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener
 *  java.lang.Object
 */
package com.mbridge.msdk.dycreator.viewmodel;

import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.binding.response.base.BaseRespData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.g.c;
import com.mbridge.msdk.dycreator.g.d;
import com.mbridge.msdk.dycreator.g.f;
import com.mbridge.msdk.dycreator.g.h;
import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;

public class MBCommonViewVModel
implements BaseViewModel {
    private d a;
    private c b;
    private f c;
    private h d;
    private DynamicViewBackListener e;

    public MBCommonViewVModel() {
        EventBus.getDefault().register((Object)this);
    }

    public void onEventMainThread(SplashResData splashResData) {
        DynamicViewBackListener dynamicViewBackListener = this.e;
        if (dynamicViewBackListener != null) {
            dynamicViewBackListener.viewClicked((BaseRespData)splashResData);
        }
    }

    @Override
    public void setClickSubject(c c2) {
        if (c2 != null) {
            this.b = c2;
        }
    }

    @Override
    public void setConcreteSubject(d d2) {
        if (d2 != null) {
            this.a = d2;
        }
    }

    @Override
    public void setDynamicViewBackListener(DynamicViewBackListener dynamicViewBackListener) {
        if (dynamicViewBackListener != null) {
            this.e = dynamicViewBackListener;
        }
    }

    @Override
    public void setEffectSubject(f f2) {
        if (f2 != null) {
            this.c = f2;
        }
    }

    @Override
    public void setModelDataAndBind() {
    }

    @Override
    public void setReportSubject(h h2) {
        if (h2 != null) {
            this.d = h2;
        }
    }
}

