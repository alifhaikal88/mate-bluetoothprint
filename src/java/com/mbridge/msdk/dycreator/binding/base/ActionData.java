/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.dycreator.f.a.a
 *  com.mbridge.msdk.dycreator.listener.action.EAction
 *  java.lang.Object
 */
package com.mbridge.msdk.dycreator.binding.base;

import com.mbridge.msdk.dycreator.f.a.a;
import com.mbridge.msdk.dycreator.listener.action.EAction;

public class ActionData {
    private a a;
    private EAction b;

    public a getBaseViewData() {
        return this.a;
    }

    public EAction geteAction() {
        return this.b;
    }

    public void setBaseViewData(a a2) {
        this.a = a2;
    }

    public void seteAction(EAction eAction) {
        this.b = eAction;
    }
}

