/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.dycreator.wrapper.DyOption
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.bridge;

import com.mbridge.msdk.dycreator.f.a.a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

public class MBSplashData
implements a {
    private DyOption a;
    private String b;
    private String c;
    private String d;
    private String e;
    private CampaignEx f;
    private int g;
    private int h;
    private float i;
    private float j;
    private int k = 0;

    public MBSplashData(DyOption dyOption) {
        this.a = dyOption;
        this.f = dyOption.getCampaignEx();
    }

    public String getAdClickText() {
        return this.c;
    }

    public String getAppInfo() {
        return this.b;
    }

    @Override
    public CampaignEx getBindData() {
        return this.f;
    }

    public int getClickType() {
        return this.k;
    }

    public String getCountDownText() {
        return this.d;
    }

    public DyOption getDyOption() {
        return this.a;
    }

    @Override
    public DyOption getEffectData() {
        return this.a;
    }

    public int getLogoImage() {
        return this.h;
    }

    public String getLogoText() {
        return this.e;
    }

    public int getNoticeImage() {
        return this.g;
    }

    public float getxInScreen() {
        return this.i;
    }

    public float getyInScreen() {
        return this.j;
    }

    public void setAdClickText(String string) {
        this.c = string;
    }

    public void setAppInfo(String string) {
        this.b = string;
    }

    public void setClickType(int n2) {
        this.k = n2;
    }

    public void setCountDownText(String string) {
        this.d = string;
    }

    public void setLogoImage(int n2) {
        this.h = n2;
    }

    public void setLogoText(String string) {
        this.e = string;
    }

    public void setNoticeImage(int n2) {
        this.g = n2;
    }

    public void setxInScreen(float f2) {
        this.i = f2;
    }

    public void setyInScreen(float f2) {
        this.j = f2;
    }
}

