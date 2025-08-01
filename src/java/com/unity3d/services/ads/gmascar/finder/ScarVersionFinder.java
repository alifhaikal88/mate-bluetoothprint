/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.gmascar.bridges.InitializeListenerBridge
 *  com.unity3d.services.ads.gmascar.finder.GMAInitializer
 *  com.unity3d.services.ads.gmascar.listeners.IInitializationStatusListener
 *  com.unity3d.services.ads.gmascar.utils.GMAEventSender
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.gmascar.finder;

import com.unity3d.services.ads.gmascar.bridges.InitializeListenerBridge;
import com.unity3d.services.ads.gmascar.bridges.mobileads.IMobileAdsBridge;
import com.unity3d.services.ads.gmascar.finder.GMAInitializer;
import com.unity3d.services.ads.gmascar.finder.PresenceDetector;
import com.unity3d.services.ads.gmascar.listeners.IInitializationStatusListener;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import com.unity3d.services.core.log.DeviceLog;

public class ScarVersionFinder
implements IInitializationStatusListener {
    private static IMobileAdsBridge _mobileAdsBridge;
    private GMAEventSender _gmaEventSender;
    private GMAInitializer _gmaInitializer;
    private int _gmaSdkVersionCode = -1;
    private PresenceDetector _presenceDetector;

    public ScarVersionFinder(IMobileAdsBridge iMobileAdsBridge, PresenceDetector presenceDetector, GMAInitializer gMAInitializer, GMAEventSender gMAEventSender) {
        _mobileAdsBridge = iMobileAdsBridge;
        this._presenceDetector = presenceDetector;
        this._gmaInitializer = gMAInitializer;
        this._gmaEventSender = gMAEventSender;
        gMAInitializer.getInitializeListenerBridge().setStatusListener((IInitializationStatusListener)this);
    }

    public void findAndSendVersion(boolean bl) {
        String string = bl ? _mobileAdsBridge.getVersionString() : "0.0.0";
        this._gmaEventSender.sendVersion(string);
    }

    public void getVersion() {
        try {
            if (!this._presenceDetector.areGMAClassesPresent()) {
                this._gmaEventSender.sendVersion("0.0.0");
                return;
            }
            if (this._gmaInitializer.shouldInitialize()) {
                this._gmaInitializer.initializeGMA();
                return;
            }
            this.findAndSendVersion(true);
            return;
        }
        catch (Exception exception) {
            Object[] arrobject = new Object[]{exception.getLocalizedMessage()};
            DeviceLog.debug("Got exception finding GMA SDK: %s", arrobject);
            return;
        }
    }

    public int getVersionCode() {
        String string;
        String[] arrstring;
        if (this._gmaSdkVersionCode == -1 && (string = _mobileAdsBridge.getVersionString()) != null && (arrstring = string.split("\\.")).length > _mobileAdsBridge.getVersionCodeIndex()) {
            try {
                this._gmaSdkVersionCode = Integer.parseInt((String)arrstring[_mobileAdsBridge.getVersionCodeIndex()]);
            }
            catch (NumberFormatException numberFormatException) {
                Object[] arrobject = new Object[]{arrstring[_mobileAdsBridge.getVersionCodeIndex()], numberFormatException.getLocalizedMessage()};
                DeviceLog.debug("Could not parse %s to an Integer: %s", arrobject);
            }
        }
        return this._gmaSdkVersionCode;
    }

    public void onInitializationComplete(Object object) {
        this.findAndSendVersion(this._gmaInitializer.initSuccessful(object));
    }
}

