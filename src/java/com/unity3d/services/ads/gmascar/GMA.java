/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.gmascar.GMAScarAdapterBridge
 *  com.unity3d.services.ads.gmascar.bridges.AdapterStatusBridge
 *  com.unity3d.services.ads.gmascar.bridges.InitializeListenerBridge
 *  com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase
 *  com.unity3d.services.ads.gmascar.handlers.WebViewErrorHandler
 *  com.unity3d.services.ads.gmascar.listeners.IBiddingSignalsListener
 *  com.unity3d.services.ads.gmascar.utils.GMAEventSender
 *  java.lang.Object
 */
package com.unity3d.services.ads.gmascar;

import com.unity3d.services.ads.gmascar.GMAScarAdapterBridge;
import com.unity3d.services.ads.gmascar.adapters.ScarAdapterFactory;
import com.unity3d.services.ads.gmascar.bridges.AdapterStatusBridge;
import com.unity3d.services.ads.gmascar.bridges.InitializationStatusBridge;
import com.unity3d.services.ads.gmascar.bridges.InitializeListenerBridge;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeFactory;
import com.unity3d.services.ads.gmascar.handlers.BiddingSignalsHandler;
import com.unity3d.services.ads.gmascar.handlers.WebViewErrorHandler;
import com.unity3d.services.ads.gmascar.listeners.IBiddingSignalsListener;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;

public class GMA {
    private static GMAScarAdapterBridge _gmaScarAdapterBridge;
    private static GMA instance;

    static {
        GMAScarAdapterBridge gMAScarAdapterBridge;
        _gmaScarAdapterBridge = gMAScarAdapterBridge = new GMAScarAdapterBridge(new MobileAdsBridgeFactory().createMobileAdsBridge(), new InitializeListenerBridge(), new InitializationStatusBridge(), new AdapterStatusBridge(), new WebViewErrorHandler(), new ScarAdapterFactory(), new GMAEventSender());
    }

    private GMA() {
    }

    public static GMA getInstance() {
        if (instance == null) {
            instance = new GMA();
        }
        return instance;
    }

    public GMAScarAdapterBridge getBridge() {
        return _gmaScarAdapterBridge;
    }

    public void getSCARBiddingSignals(boolean bl, IBiddingSignalsListener iBiddingSignalsListener) {
        _gmaScarAdapterBridge.getSCARBiddingSignals(bl, new BiddingSignalsHandler(bl, iBiddingSignalsListener));
    }

    public boolean hasSCARBiddingSupport() {
        return _gmaScarAdapterBridge.hasSCARBiddingSupport();
    }
}

