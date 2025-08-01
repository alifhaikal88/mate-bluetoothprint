/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkConfiguration
 *  com.applovin.sdk.AppLovinSdkConfiguration$ConsentDialogState
 *  com.applovin.sdk.AppLovinSdkSettings
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.impl.sdk;

import com.applovin.impl.mediation.debugger.ui.testmode.c;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import java.util.List;
import java.util.Map;

public class SdkConfigurationImpl
implements AppLovinSdkConfiguration {
    private final List<String> a;
    private final o b;

    public SdkConfigurationImpl(List<String> list, o o2) {
        this.a = list;
        this.b = o2;
    }

    public AppLovinSdkConfiguration.ConsentDialogState getConsentDialogState() {
        String string = (String)this.b.ay().getExtraParameters().get((Object)"consent_dialog_state");
        if (!StringUtils.isValidString(string)) {
            string = (String)this.b.a(b.gT);
        }
        if ("applies".equalsIgnoreCase(string)) {
            return AppLovinSdkConfiguration.ConsentDialogState.APPLIES;
        }
        if ("does_not_apply".equalsIgnoreCase(string)) {
            return AppLovinSdkConfiguration.ConsentDialogState.DOES_NOT_APPLY;
        }
        return AppLovinSdkConfiguration.ConsentDialogState.UNKNOWN;
    }

    public String getCountryCode() {
        return (String)this.b.a(b.gU);
    }

    public List<String> getEnabledAmazonAdUnitIds() {
        return this.a;
    }

    public boolean isTestModeEnabled() {
        return this.b.as().a();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinSdkConfiguration{, countryCode=");
        stringBuilder.append(this.getCountryCode());
        stringBuilder.append(", enabledAmazonAdUnitIds=");
        stringBuilder.append(this.getEnabledAmazonAdUnitIds());
        stringBuilder.append(", testModeEnabled=");
        stringBuilder.append(this.isTestModeEnabled());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

