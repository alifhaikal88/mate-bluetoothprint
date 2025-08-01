/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Deprecated
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.sdk;

import java.util.List;

public interface AppLovinSdkConfiguration {
    @Deprecated
    public ConsentDialogState getConsentDialogState();

    public String getCountryCode();

    public List<String> getEnabledAmazonAdUnitIds();

    public boolean isTestModeEnabled();

    @Deprecated
    public static final class ConsentDialogState
    extends Enum<ConsentDialogState> {
        public static final /* enum */ ConsentDialogState APPLIES;
        public static final /* enum */ ConsentDialogState DOES_NOT_APPLY;
        public static final /* enum */ ConsentDialogState UNKNOWN;
        private static final /* synthetic */ ConsentDialogState[] a;

        static {
            ConsentDialogState consentDialogState;
            ConsentDialogState consentDialogState2;
            ConsentDialogState consentDialogState3;
            UNKNOWN = consentDialogState = new ConsentDialogState();
            APPLIES = consentDialogState3 = new ConsentDialogState();
            DOES_NOT_APPLY = consentDialogState2 = new ConsentDialogState();
            a = new ConsentDialogState[]{consentDialogState, consentDialogState3, consentDialogState2};
        }

        public static ConsentDialogState valueOf(String string) {
            return (ConsentDialogState)Enum.valueOf(ConsentDialogState.class, (String)string);
        }

        public static ConsentDialogState[] values() {
            return (ConsentDialogState[])a.clone();
        }
    }

}

