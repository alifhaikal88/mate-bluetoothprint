/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.ads.query.QueryInfo
 *  com.google.android.gms.ads.query.QueryInfoGenerationCallback
 *  com.unity3d.scar.adapter.common.signals.ISignalCallbackListener
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.scar.adapter.v2100.signals;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.unity3d.scar.adapter.common.signals.ISignalCallbackListener;

public class QueryInfoCallback
extends QueryInfoGenerationCallback {
    private String _placementId;
    private ISignalCallbackListener _signalCallbackListener;

    public QueryInfoCallback(String string, ISignalCallbackListener iSignalCallbackListener) {
        this._placementId = string;
        this._signalCallbackListener = iSignalCallbackListener;
    }

    public void onFailure(String string) {
        this._signalCallbackListener.onFailure(string);
    }

    public void onSuccess(QueryInfo queryInfo) {
        this._signalCallbackListener.onSuccess(this._placementId, queryInfo.getQuery(), (Object)queryInfo);
    }
}

