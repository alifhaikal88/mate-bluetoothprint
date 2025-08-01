/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.gmascar.bridges.InitializeListenerBridge
 *  com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase
 *  java.lang.Object
 */
package com.unity3d.services.ads.gmascar.finder;

import com.unity3d.services.ads.gmascar.bridges.AdapterStatusBridge;
import com.unity3d.services.ads.gmascar.bridges.InitializationStatusBridge;
import com.unity3d.services.ads.gmascar.bridges.InitializeListenerBridge;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;

public class PresenceDetector {
    private AdapterStatusBridge _adapterStatusBridge;
    private InitializeListenerBridge _initializationListenerBridge;
    private InitializationStatusBridge _initializationStatusBridge;
    private MobileAdsBridgeBase _mobileAdsBridge;

    public PresenceDetector(MobileAdsBridgeBase mobileAdsBridgeBase, InitializeListenerBridge initializeListenerBridge, InitializationStatusBridge initializationStatusBridge, AdapterStatusBridge adapterStatusBridge) {
        this._mobileAdsBridge = mobileAdsBridgeBase;
        this._initializationListenerBridge = initializeListenerBridge;
        this._initializationStatusBridge = initializationStatusBridge;
        this._adapterStatusBridge = adapterStatusBridge;
    }

    public boolean areGMAClassesPresent() {
        MobileAdsBridgeBase mobileAdsBridgeBase = this._mobileAdsBridge;
        boolean bl = false;
        if (mobileAdsBridgeBase != null) {
            InitializeListenerBridge initializeListenerBridge = this._initializationListenerBridge;
            bl = false;
            if (initializeListenerBridge != null) {
                InitializationStatusBridge initializationStatusBridge = this._initializationStatusBridge;
                bl = false;
                if (initializationStatusBridge != null) {
                    if (this._adapterStatusBridge == null) {
                        return false;
                    }
                    boolean bl2 = mobileAdsBridgeBase.exists();
                    bl = false;
                    if (bl2) {
                        boolean bl3 = this._initializationListenerBridge.exists();
                        bl = false;
                        if (bl3) {
                            boolean bl4 = this._initializationStatusBridge.exists();
                            bl = false;
                            if (bl4) {
                                boolean bl5 = this._adapterStatusBridge.exists();
                                bl = false;
                                if (bl5) {
                                    bl = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return bl;
    }
}

