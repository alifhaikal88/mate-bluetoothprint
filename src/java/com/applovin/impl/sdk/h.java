/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.applovin.impl.b.a.b
 *  com.applovin.impl.sdk.AppLovinCFErrorImpl
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinCFError
 *  com.applovin.sdk.AppLovinSdkConfiguration
 *  com.applovin.sdk.AppLovinSdkConfiguration$ConsentDialogState
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk;

import android.app.Activity;
import com.applovin.impl.sdk.AppLovinCFErrorImpl;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinCFError;
import com.applovin.sdk.AppLovinCFService;
import com.applovin.sdk.AppLovinSdkConfiguration;

class h
implements AppLovinCFService {
    private o a;

    public h(o o2) {
        this.a = o2;
    }

    @Override
    public AppLovinCFService.CFType getCFType() {
        String string = (String)this.a.a(b.gT);
        if ("applies".equalsIgnoreCase(string)) {
            return AppLovinCFService.CFType.DETAILED;
        }
        if ("does_not_apply".equalsIgnoreCase(string)) {
            return AppLovinCFService.CFType.STANDARD;
        }
        return AppLovinCFService.CFType.UNKNOWN;
    }

    @Override
    public void scf(Activity activity, final AppLovinCFService.OnCFCompletionCallback onCFCompletionCallback) {
        if (this.a.aD().getConsentDialogState() != AppLovinSdkConfiguration.ConsentDialogState.APPLIES) {
            onCFCompletionCallback.onFlowCompleted((AppLovinCFError)new AppLovinCFErrorImpl(-300, "Re-showing a consent flow is only allowed in GDPR region."));
            return;
        }
        this.a.aa().a(true);
        this.a.aa().a(activity, new AppLovinCFService.OnCFCompletionCallback(){

            @Override
            public void onFlowCompleted(AppLovinCFError appLovinCFError) {
                onCFCompletionCallback.onFlowCompleted(appLovinCFError);
            }
        });
    }

}

