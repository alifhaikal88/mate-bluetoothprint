/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.scar.adapter.common.DispatchGroup
 *  com.unity3d.scar.adapter.common.signals.ISignalCallbackListener
 *  com.unity3d.scar.adapter.common.signals.SignalsResult
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.scar.adapter.common.signals;

import com.unity3d.scar.adapter.common.DispatchGroup;
import com.unity3d.scar.adapter.common.signals.ISignalCallbackListener;
import com.unity3d.scar.adapter.common.signals.SignalsResult;
import com.unity3d.scar.adapter.common.signals.SignalsStorage;

public class SignalCallbackListener<T>
implements ISignalCallbackListener<T> {
    private DispatchGroup _dispatchGroup;
    private SignalsResult _signalsResult;
    private SignalsStorage<T> _signalsStorage;

    public SignalCallbackListener(DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        this(dispatchGroup, null, signalsResult);
    }

    public SignalCallbackListener(DispatchGroup dispatchGroup, SignalsStorage<T> signalsStorage, SignalsResult signalsResult) {
        this._dispatchGroup = dispatchGroup;
        this._signalsStorage = signalsStorage;
        this._signalsResult = signalsResult;
    }

    public void onFailure(String string) {
        this._signalsResult.setErrorMessage(string);
        this._dispatchGroup.leave();
    }

    public void onSuccess(String string, String string2, T t2) {
        this._signalsResult.addToSignalsMap(string, string2);
        SignalsStorage<T> signalsStorage = this._signalsStorage;
        if (signalsStorage != null) {
            signalsStorage.put(string, t2);
        }
        this._dispatchGroup.leave();
    }
}

