/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk;

import android.app.Activity;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinUserService;

public class UserServiceImpl
implements AppLovinUserService {
    private final o a;

    UserServiceImpl(o o2) {
        this.a = o2;
    }

    @Override
    public void preloadConsentDialog() {
        this.a.O().c();
    }

    @Override
    public void showConsentDialog(Activity activity, AppLovinUserService.OnConsentDialogDismissListener onConsentDialogDismissListener) {
        this.a.O().a(activity, onConsentDialogDismissListener);
    }

    public String toString() {
        return "UserService{}";
    }
}

