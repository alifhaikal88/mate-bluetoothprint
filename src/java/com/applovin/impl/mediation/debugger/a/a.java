/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.amazon.device.ads.AdError
 *  com.amazon.device.ads.DTBAdCallback
 *  com.amazon.device.ads.DTBAdRequest
 *  com.amazon.device.ads.DTBAdResponse
 *  com.amazon.device.ads.DTBAdSize
 *  com.applovin.impl.mediation.debugger.a.b
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.Object
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.a;

import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.applovin.impl.mediation.debugger.a.b;
import com.applovin.mediation.MaxAdFormat;
import java.util.Arrays;
import java.util.List;

public class a
implements DTBAdCallback {
    private final MaxAdFormat a;
    private final a b;
    private DTBAdRequest c;

    public a(b b2, MaxAdFormat maxAdFormat, a a2) {
        Object[] arrobject = new DTBAdSize[]{b2.a()};
        this(Arrays.asList((Object[])arrobject), maxAdFormat, a2);
    }

    public a(List<?> list, MaxAdFormat maxAdFormat, a a2) {
        this.a = maxAdFormat;
        this.b = a2;
        DTBAdSize[] arrdTBAdSize = new DTBAdSize[list.size()];
        int n2 = 0;
        do {
            block6 : {
                try {
                    DTBAdRequest dTBAdRequest;
                    if (n2 < list.size()) {
                        Object object = list.get(n2);
                        if (object instanceof DTBAdSize) {
                            arrdTBAdSize[n2] = (DTBAdSize)object;
                        }
                        break block6;
                    }
                    this.c = dTBAdRequest = new DTBAdRequest();
                    dTBAdRequest.setSizes(arrdTBAdSize);
                }
                catch (Throwable throwable) {}
                return;
            }
            ++n2;
        } while (true);
    }

    public void a() {
        DTBAdRequest dTBAdRequest = this.c;
        if (dTBAdRequest == null) {
            this.b.onAdLoadFailed(null, this.a);
            return;
        }
        dTBAdRequest.loadAd((DTBAdCallback)this);
    }

    public void onFailure(AdError adError) {
        this.b.onAdLoadFailed(adError, this.a);
    }

    public void onSuccess(DTBAdResponse dTBAdResponse) {
        this.b.onAdResponseLoaded(dTBAdResponse, this.a);
    }

    public static interface a {
        public void onAdLoadFailed(AdError var1, MaxAdFormat var2);

        public void onAdResponseLoaded(DTBAdResponse var1, MaxAdFormat var2);
    }

}

