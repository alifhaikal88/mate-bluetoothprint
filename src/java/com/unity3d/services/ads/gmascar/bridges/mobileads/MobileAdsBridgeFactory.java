/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge
 *  com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase
 *  com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeLegacy
 *  java.lang.Object
 */
package com.unity3d.services.ads.gmascar.bridges.mobileads;

import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeLegacy;

public class MobileAdsBridgeFactory {
    public MobileAdsBridgeBase createMobileAdsBridge() {
        MobileAdsBridge mobileAdsBridge = new MobileAdsBridge();
        if (mobileAdsBridge.exists()) {
            return mobileAdsBridge;
        }
        MobileAdsBridgeLegacy mobileAdsBridgeLegacy = new MobileAdsBridgeLegacy();
        if (mobileAdsBridgeLegacy.exists()) {
            return mobileAdsBridgeLegacy;
        }
        return null;
    }
}

