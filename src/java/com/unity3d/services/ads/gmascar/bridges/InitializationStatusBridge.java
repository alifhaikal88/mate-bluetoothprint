/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.ads.gmascar.bridges;

import com.unity3d.services.core.reflection.GenericBridge;
import java.util.HashMap;
import java.util.Map;

public class InitializationStatusBridge
extends GenericBridge {
    private static final String adapterStatusMapMethodName = "getAdapterStatusMap";

    public InitializationStatusBridge() {
        super((Map<String, Class<?>[]>)new HashMap<String, Class<?>[]>(){
            {
                this.put((Object)InitializationStatusBridge.adapterStatusMapMethodName, (Object)new Class[0]);
            }
        });
    }

    public Map<String, Object> getAdapterStatusMap(Object object) {
        return (Map)this.callNonVoidMethod(adapterStatusMapMethodName, object, new Object[0]);
    }

    @Override
    public String getClassName() {
        return "com.google.android.gms.ads.initialization.InitializationStatus";
    }

}

