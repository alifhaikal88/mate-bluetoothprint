/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase
 *  com.unity3d.services.ads.gmascar.finder.ScarAdapterVersion
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.configuration.IExperiments
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Error
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.ads.gmascar.bridges.mobileads;

import android.content.Context;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.unity3d.services.ads.gmascar.finder.ScarAdapterVersion;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.log.DeviceLog;
import java.util.HashMap;
import java.util.Map;

public class MobileAdsBridge
extends MobileAdsBridgeBase {
    public static final int CODE_21 = 21;
    public static final String versionMethodName = "getVersion";
    private ConfigurationReader _configurationReader = new ConfigurationReader();

    public MobileAdsBridge() {
        super((Map)new HashMap<String, Class<?>[]>(){
            {
                try {
                    Class[] arrclass = new Class[]{Context.class, Class.forName((String)"com.google.android.gms.ads.initialization.OnInitializationCompleteListener")};
                    this.put((Object)"initialize", (Object)arrclass);
                }
                catch (ClassNotFoundException classNotFoundException) {
                    Object[] arrobject = new Object[]{classNotFoundException.getLocalizedMessage()};
                    DeviceLog.debug("Could not find class \"com.google.android.gms.ads.initialization.OnInitializationCompleteListener\" %s", arrobject);
                }
                this.put((Object)"getInitializationStatus", (Object)new Class[0]);
                this.put((Object)MobileAdsBridge.versionMethodName, (Object)new Class[0]);
            }
        });
    }

    public ScarAdapterVersion getAdapterVersion(int n2) {
        if (n2 == -1) {
            return ScarAdapterVersion.NA;
        }
        return ScarAdapterVersion.V21;
    }

    public int getVersionCodeIndex() {
        return 0;
    }

    public String getVersionMethodName() {
        return versionMethodName;
    }

    public boolean hasSCARBiddingSupport() {
        return true;
    }

    public boolean shouldInitialize() {
        return this._configurationReader.getCurrentConfiguration().getExperiments().isScarInitEnabled();
    }

}

