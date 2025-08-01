/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener
 *  java.lang.Object
 */
package com.mbridge.msdk.dycreator.viewmodel;

import com.mbridge.msdk.dycreator.g.c;
import com.mbridge.msdk.dycreator.g.d;
import com.mbridge.msdk.dycreator.g.f;
import com.mbridge.msdk.dycreator.g.h;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;

public interface BaseViewModel {
    public void setClickSubject(c var1);

    public void setConcreteSubject(d var1);

    public void setDynamicViewBackListener(DynamicViewBackListener var1);

    public void setEffectSubject(f var1);

    public void setModelDataAndBind();

    public void setReportSubject(h var1);
}

