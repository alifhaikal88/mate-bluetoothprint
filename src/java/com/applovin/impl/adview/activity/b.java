/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.view.Display
 *  android.view.WindowManager
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.applovin.impl.adview.activity;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.Display;
import android.view.WindowManager;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.utils.w;
import com.applovin.sdk.AppLovinSdkUtils;

public class b {
    private final Activity a;
    private final int b;
    private final int c;
    private final boolean d;
    private final boolean e;

    public b(Activity activity) {
        boolean bl;
        int n2;
        this.a = activity;
        this.c = n2 = w.c((Context)activity);
        this.d = bl = AppLovinSdkUtils.isTablet((Context)activity);
        this.b = this.a(n2, bl);
        boolean bl2 = bl && 2 == b.a((Context)activity);
        this.e = bl2;
    }

    private int a(int n2, boolean bl) {
        if (bl && this.e) {
            if (n2 == 0) {
                return 0;
            }
            if (n2 == 1) {
                return 9;
            }
            if (n2 == 2) {
                return 8;
            }
            if (n2 == 3) {
                return 1;
            }
        } else {
            if (n2 == 0) {
                return 1;
            }
            if (n2 == 1) {
                return 0;
            }
            if (n2 == 2) {
                return 9;
            }
            if (n2 == 3) {
                return 8;
            }
        }
        return -1;
    }

    private static int a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int n2 = ((WindowManager)context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (n2 != 0 && n2 != 2 || configuration.orientation != 2) {
            if ((n2 == 1 || n2 == 3) && configuration.orientation == 1) {
                return 2;
            }
            return 1;
        }
        return 2;
    }

    private void a(int n2) {
        try {
            this.a.setRequestedOrientation(n2);
        }
        catch (Throwable throwable) {}
    }

    private void a(e.b b2) {
        e.b b3 = e.b.b;
        int n2 = 1;
        if (b2 == b3) {
            if (this.d && this.e) {
                int n3 = this.c;
                if (n3 != n2 && n3 != 3) {
                    this.a(n2);
                    return;
                }
                if (n3 == n2) {
                    this.a(9);
                    return;
                }
                this.a(n2);
                return;
            }
            int n4 = this.c;
            if (n4 != 0 && n4 != 2) {
                this.a(n2);
                return;
            }
            if (n4 != 0) {
                n2 = 9;
            }
            this.a(n2);
            return;
        }
        if (b2 == e.b.c) {
            boolean bl = this.d;
            int n5 = 8;
            if (bl && this.e) {
                int n6 = this.c;
                if (n6 != 0 && n6 != 2) {
                    this.a(0);
                    return;
                }
                if (n6 != 2) {
                    n5 = 0;
                }
                this.a(n5);
                return;
            }
            int n7 = this.c;
            if (n7 != n2 && n7 != 3) {
                this.a(0);
                return;
            }
            if (n7 == n2) {
                n5 = 0;
            }
            this.a(n5);
        }
    }

    public void a(e e2) {
        int n2;
        if (e2.F() && (n2 = this.b) != -1) {
            this.a(n2);
            return;
        }
        this.a(e2.p());
    }
}

