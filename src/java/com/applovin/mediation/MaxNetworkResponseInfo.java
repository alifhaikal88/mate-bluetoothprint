/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.MaxMediatedNetworkInfo
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.mediation;

import android.os.Bundle;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;

public interface MaxNetworkResponseInfo {
    public AdLoadState getAdLoadState();

    public Bundle getCredentials();

    public MaxError getError();

    public long getLatencyMillis();

    public MaxMediatedNetworkInfo getMediatedNetwork();

    public boolean isBidding();

    public static final class AdLoadState
    extends Enum<AdLoadState> {
        public static final /* enum */ AdLoadState AD_LOADED;
        public static final /* enum */ AdLoadState AD_LOAD_NOT_ATTEMPTED;
        public static final /* enum */ AdLoadState FAILED_TO_LOAD;
        private static final /* synthetic */ AdLoadState[] a;

        static {
            AdLoadState adLoadState;
            AdLoadState adLoadState2;
            AdLoadState adLoadState3;
            AD_LOAD_NOT_ATTEMPTED = adLoadState2 = new AdLoadState();
            AD_LOADED = adLoadState = new AdLoadState();
            FAILED_TO_LOAD = adLoadState3 = new AdLoadState();
            a = new AdLoadState[]{adLoadState2, adLoadState, adLoadState3};
        }

        public static AdLoadState valueOf(String string) {
            return (AdLoadState)Enum.valueOf(AdLoadState.class, (String)string);
        }

        public static AdLoadState[] values() {
            return (AdLoadState[])a.clone();
        }
    }

}

