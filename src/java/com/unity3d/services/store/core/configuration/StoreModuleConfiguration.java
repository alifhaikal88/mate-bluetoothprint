/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.configuration.IModuleConfiguration
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.store.core.configuration;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.IModuleConfiguration;
import com.unity3d.services.store.core.api.Store;

public class StoreModuleConfiguration
implements IModuleConfiguration {
    private static final Class[] WEB_APP_API_CLASS_LIST = new Class[]{Store.class};

    public Class[] getWebAppApiClassList() {
        return WEB_APP_API_CLASS_LIST;
    }

    public boolean initCompleteState(Configuration configuration) {
        return true;
    }

    public boolean initErrorState(Configuration configuration, ErrorState errorState, String string) {
        return true;
    }

    public boolean resetState(Configuration configuration) {
        return true;
    }
}

