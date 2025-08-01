/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.mediation.MaxError
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;

public class MaxNetworkResponseInfoImpl
implements MaxNetworkResponseInfo {
    private final MaxNetworkResponseInfo.AdLoadState a;
    private final MaxMediatedNetworkInfo b;
    private final Bundle c;
    private final boolean d;
    private final long e;
    private final MaxError f;

    public MaxNetworkResponseInfoImpl(MaxNetworkResponseInfo.AdLoadState adLoadState, MaxMediatedNetworkInfo maxMediatedNetworkInfo, Bundle bundle, boolean bl, long l2, MaxError maxError) {
        this.a = adLoadState;
        this.b = maxMediatedNetworkInfo;
        this.c = bundle;
        this.d = bl;
        this.e = l2;
        this.f = maxError;
    }

    protected boolean canEqual(Object object) {
        return object instanceof MaxNetworkResponseInfoImpl;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof MaxNetworkResponseInfoImpl)) {
            return false;
        }
        MaxNetworkResponseInfoImpl maxNetworkResponseInfoImpl = (MaxNetworkResponseInfoImpl)object;
        if (!maxNetworkResponseInfoImpl.canEqual(this)) {
            return false;
        }
        if (this.isBidding() != maxNetworkResponseInfoImpl.isBidding()) {
            return false;
        }
        if (this.getLatencyMillis() != maxNetworkResponseInfoImpl.getLatencyMillis()) {
            return false;
        }
        MaxNetworkResponseInfo.AdLoadState adLoadState = this.getAdLoadState();
        MaxNetworkResponseInfo.AdLoadState adLoadState2 = maxNetworkResponseInfoImpl.getAdLoadState();
        if (adLoadState == null ? adLoadState2 != null : !adLoadState.equals((Object)adLoadState2)) {
            return false;
        }
        MaxMediatedNetworkInfo maxMediatedNetworkInfo = this.getMediatedNetwork();
        MaxMediatedNetworkInfo maxMediatedNetworkInfo2 = maxNetworkResponseInfoImpl.getMediatedNetwork();
        if (maxMediatedNetworkInfo == null ? maxMediatedNetworkInfo2 != null : !maxMediatedNetworkInfo.equals((Object)maxMediatedNetworkInfo2)) {
            return false;
        }
        Bundle bundle = this.getCredentials();
        Bundle bundle2 = maxNetworkResponseInfoImpl.getCredentials();
        if (bundle == null ? bundle2 != null : !bundle.equals((Object)bundle2)) {
            return false;
        }
        MaxError maxError = this.getError();
        MaxError maxError2 = maxNetworkResponseInfoImpl.getError();
        return !(maxError == null ? maxError2 != null : !maxError.equals((Object)maxError2));
    }

    @Override
    public MaxNetworkResponseInfo.AdLoadState getAdLoadState() {
        return this.a;
    }

    @Override
    public Bundle getCredentials() {
        return this.c;
    }

    @Override
    public MaxError getError() {
        return this.f;
    }

    @Override
    public long getLatencyMillis() {
        return this.e;
    }

    @Override
    public MaxMediatedNetworkInfo getMediatedNetwork() {
        return this.b;
    }

    public int hashCode() {
        int n2 = this.isBidding() ? 79 : 97;
        int n3 = n2 + 59;
        long l2 = this.getLatencyMillis();
        int n4 = n3 * 59 + (int)(l2 ^ l2 >>> 32);
        MaxNetworkResponseInfo.AdLoadState adLoadState = this.getAdLoadState();
        int n5 = n4 * 59;
        int n6 = 43;
        int n7 = adLoadState == null ? 43 : adLoadState.hashCode();
        int n8 = n5 + n7;
        MaxMediatedNetworkInfo maxMediatedNetworkInfo = this.getMediatedNetwork();
        int n9 = n8 * 59;
        int n10 = maxMediatedNetworkInfo == null ? 43 : maxMediatedNetworkInfo.hashCode();
        int n11 = n9 + n10;
        Bundle bundle = this.getCredentials();
        int n12 = n11 * 59;
        int n13 = bundle == null ? 43 : bundle.hashCode();
        int n14 = n12 + n13;
        MaxError maxError = this.getError();
        int n15 = n14 * 59;
        if (maxError != null) {
            n6 = maxError.hashCode();
        }
        return n15 + n6;
    }

    @Override
    public boolean isBidding() {
        return this.d;
    }

    public String toString() {
        StringBuilder stringBuilder;
        block2 : {
            block1 : {
                block0 : {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("MaxResponseInfo{adLoadState=");
                    stringBuilder2.append((Object)this.a);
                    stringBuilder2.append(", mediatedNetwork=");
                    stringBuilder2.append((Object)this.b);
                    stringBuilder2.append(", credentials=");
                    stringBuilder2.append((Object)this.c);
                    stringBuilder2.append(", isBidding=");
                    stringBuilder2.append(this.d);
                    stringBuilder = new StringBuilder(stringBuilder2.toString());
                    int n2 = 1.a[this.a.ordinal()];
                    if (n2 == 1) break block0;
                    if (n2 == 2) break block1;
                    break block2;
                }
                stringBuilder.append(", error=");
                stringBuilder.append((Object)this.f);
            }
            stringBuilder.append(", latencyMillis=");
            stringBuilder.append(this.e);
        }
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

}

