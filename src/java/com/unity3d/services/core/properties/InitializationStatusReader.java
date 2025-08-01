/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.properties.SdkProperties
 *  com.unity3d.services.core.properties.SdkProperties$InitializationState
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.properties;

import com.unity3d.services.core.properties.SdkProperties;

public class InitializationStatusReader {
    private static final String STATE_INITIALIZED_FAILED = "initialized_failed";
    private static final String STATE_INITIALIZED_SUCCESSFULLY = "initialized_successfully";
    private static final String STATE_INITIALIZING = "initializing";
    private static final String STATE_NOT_INITIALIZED = "not_initialized";

    public String getInitializationStateString(SdkProperties.InitializationState initializationState) {
        int n2 = 1.$SwitchMap$com$unity3d$services$core$properties$SdkProperties$InitializationState[initializationState.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        return null;
                    }
                    return STATE_INITIALIZED_FAILED;
                }
                return STATE_INITIALIZED_SUCCESSFULLY;
            }
            return STATE_INITIALIZING;
        }
        return STATE_NOT_INITIALIZED;
    }

}

