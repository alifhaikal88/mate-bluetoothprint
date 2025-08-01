/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.configuration;

import com.unity3d.services.core.configuration.PrivacyCallError;
import com.unity3d.services.core.configuration.PrivacyConfig;

public interface IPrivacyConfigurationListener {
    public void onError(PrivacyCallError var1, String var2);

    public void onSuccess(PrivacyConfig var1);
}

