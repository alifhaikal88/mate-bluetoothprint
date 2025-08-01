/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.gmascar.bridges.AdapterStatusStateBridge
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.ads.gmascar.bridges;

import com.unity3d.services.ads.gmascar.bridges.AdapterStatusStateBridge;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.reflection.GenericBridge;
import java.util.HashMap;
import java.util.Map;

public class AdapterStatusBridge
extends GenericBridge {
    private static final String initializeStateMethodName = "getInitializationState";
    private Class _adapterStateClass;

    public AdapterStatusBridge() {
        super((Map<String, Class<?>[]>)new HashMap<String, Class<?>[]>(){
            {
                this.put((Object)AdapterStatusBridge.initializeStateMethodName, (Object)new Class[0]);
            }
        });
        AdapterStatusStateBridge adapterStatusStateBridge = new AdapterStatusStateBridge();
        try {
            this._adapterStateClass = Class.forName((String)adapterStatusStateBridge.getClassName());
            return;
        }
        catch (ClassNotFoundException classNotFoundException) {
            Object[] arrobject = new Object[]{adapterStatusStateBridge.getClassName(), classNotFoundException.getLocalizedMessage()};
            DeviceLog.debug("ERROR: Could not find class %s %s", arrobject);
            return;
        }
    }

    public Object[] getAdapterStatesEnum() {
        return this._adapterStateClass.getEnumConstants();
    }

    @Override
    protected String getClassName() {
        return "com.google.android.gms.ads.initialization.AdapterStatus";
    }

    public boolean isGMAInitialized(Object object) {
        Object[] arrobject = this.getAdapterStatesEnum();
        if (arrobject == null) {
            DeviceLog.debug("ERROR: Could not get adapter states enum from AdapterStatus.State");
            return false;
        }
        Object t2 = this.callNonVoidMethod(initializeStateMethodName, object, new Object[0]);
        Object object2 = arrobject[1];
        boolean bl = false;
        if (t2 == object2) {
            bl = true;
        }
        return bl;
    }

}

