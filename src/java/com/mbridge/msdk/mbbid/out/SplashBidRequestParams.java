/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.mbridge.msdk.mbbid.out.BannerBidRequestParams
 *  java.lang.String
 */
package com.mbridge.msdk.mbbid.out;

import android.content.Context;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbbid.out.BannerBidRequestParams;

public class SplashBidRequestParams
extends BannerBidRequestParams {
    private static int b = 1;
    private static int c;
    private static int d;
    private boolean a = false;

    public SplashBidRequestParams(String string, String string2) {
        this(string, string2, "");
    }

    public SplashBidRequestParams(String string, String string2, String string3) {
        this(string, string2, string3, false, b, d, c);
    }

    public SplashBidRequestParams(String string, String string2, String string3, boolean bl, int n2, int n3, int n4) {
        super(string, string2, string3, 0, 0);
        b = n2;
        int n5 = w.l(b.d().g());
        int n6 = w.m(b.d().g());
        int n7 = b;
        if (n7 == 1) {
            if (n6 > n4 * 4) {
                this.setHeight(n6 - n4);
                this.setWidth(n5);
            } else {
                this.setHeight(0);
                this.setWidth(0);
            }
        } else if (n7 == 2) {
            if (n5 > n3 * 4) {
                this.setWidth(n5 - n3);
                this.setHeight(n6);
            } else {
                this.setHeight(0);
                this.setWidth(0);
            }
        }
        this.a = bl;
    }

    public SplashBidRequestParams(String string, String string2, boolean bl, int n2, int n3, int n4) {
        this(string, string2, "", bl, n2, n4, n3);
    }

    protected final boolean a() {
        return this.a;
    }

    public int getOrientation() {
        return b;
    }
}

