/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.dycreator.binding.response.SplashResData
 *  com.mbridge.msdk.dycreator.bus.EventBus
 *  com.mbridge.msdk.dycreator.f.a
 *  com.mbridge.msdk.dycreator.wrapper.DyOption
 *  com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener
 *  java.lang.Object
 */
package com.mbridge.msdk.dycreator.viewmodel;

import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.binding.response.base.BaseRespData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.f.a;
import com.mbridge.msdk.dycreator.g.c;
import com.mbridge.msdk.dycreator.g.d;
import com.mbridge.msdk.dycreator.g.f;
import com.mbridge.msdk.dycreator.g.h;
import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;

public class MBRewardViewVModel
implements BaseViewModel {
    private d a;
    private c b;
    private f c;
    private h d;
    private DynamicViewBackListener e;
    private DyOption f;

    public MBRewardViewVModel(DyOption dyOption) {
        this.f = dyOption;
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
        c c2;
        f f2;
        h h2;
        a a2 = new a(this.f);
        d d2 = this.a;
        if (d2 != null) {
            d2.a((Object)a2);
        }
        if ((c2 = this.b) != null) {
            c2.a((Object)a2);
        }
        if ((f2 = this.c) != null) {
            f2.a((Object)a2);
        }
        if ((h2 = this.d) != null) {
            h2.a((Object)a2);
        }
    }

    @Override
    public void setReportSubject(h h2) {
        if (h2 != null) {
            this.d = h2;
        }
    }
}

