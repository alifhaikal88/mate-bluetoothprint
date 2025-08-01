/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Object
 */
package com.mbridge.msdk.dycreator.wrapper;

import android.view.View;
import com.mbridge.msdk.dycreator.b.a;
import com.mbridge.msdk.dycreator.binding.response.base.BaseRespData;

public interface DynamicViewBackListener {
    public void viewClicked(BaseRespData var1);

    public void viewCreateFail(a var1);

    public void viewCreatedSuccess(View var1);
}

