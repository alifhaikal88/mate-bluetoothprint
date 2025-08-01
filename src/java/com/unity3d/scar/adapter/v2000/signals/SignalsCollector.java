/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.android.gms.ads.AdFormat
 *  com.google.android.gms.ads.AdRequest
 *  com.google.android.gms.ads.AdRequest$Builder
 *  com.google.android.gms.ads.query.QueryInfo
 *  com.google.android.gms.ads.query.QueryInfoGenerationCallback
 *  com.unity3d.scar.adapter.common.DispatchGroup
 *  com.unity3d.scar.adapter.common.signals.ISignalCallbackListener
 *  com.unity3d.scar.adapter.common.signals.ISignalsCollector
 *  com.unity3d.scar.adapter.common.signals.SignalsCollectorBase
 *  com.unity3d.scar.adapter.common.signals.SignalsResult
 *  com.unity3d.scar.adapter.v2000.signals.QueryInfoCallback
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.scar.adapter.v2000.signals;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.unity3d.scar.adapter.common.DispatchGroup;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import com.unity3d.scar.adapter.common.signals.ISignalCallbackListener;
import com.unity3d.scar.adapter.common.signals.ISignalsCollector;
import com.unity3d.scar.adapter.common.signals.SignalCallbackListener;
import com.unity3d.scar.adapter.common.signals.SignalsCollectorBase;
import com.unity3d.scar.adapter.common.signals.SignalsResult;
import com.unity3d.scar.adapter.common.signals.SignalsStorage;
import com.unity3d.scar.adapter.v2000.signals.QueryInfoCallback;

public class SignalsCollector
extends SignalsCollectorBase
implements ISignalsCollector {
    private SignalsStorage<QueryInfo> _signalsStorage;

    public SignalsCollector(SignalsStorage<QueryInfo> signalsStorage) {
        this._signalsStorage = signalsStorage;
    }

    public AdFormat getAdFormat(UnityAdFormat unityAdFormat) {
        int n2 = 1.$SwitchMap$com$unity3d$scar$adapter$common$scarads$UnityAdFormat[unityAdFormat.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    return AdFormat.BANNER;
                }
                return AdFormat.REWARDED;
            }
            return AdFormat.INTERSTITIAL;
        }
        return AdFormat.BANNER;
    }

    public void getSCARSignal(Context context, String string, UnityAdFormat unityAdFormat, DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        AdRequest adRequest = new AdRequest.Builder().build();
        QueryInfoCallback queryInfoCallback = new QueryInfoCallback(string, new SignalCallbackListener<QueryInfo>(dispatchGroup, this._signalsStorage, signalsResult));
        QueryInfo.generate((Context)context, (AdFormat)this.getAdFormat(unityAdFormat), (AdRequest)adRequest, (QueryInfoGenerationCallback)queryInfoCallback);
    }

    public void getSCARSignalForHB(Context context, UnityAdFormat unityAdFormat, DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        this.onOperationNotSupported("GMA v2000 - SCAR signal retrieval without a placementId not relevant", dispatchGroup, signalsResult);
    }

}

