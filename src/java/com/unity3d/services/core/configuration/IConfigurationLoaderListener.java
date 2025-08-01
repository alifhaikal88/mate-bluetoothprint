/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.Configuration
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.configuration;

import com.unity3d.services.core.configuration.Configuration;

public interface IConfigurationLoaderListener {
    public void onError(String var1);

    public void onSuccess(Configuration var1);
}

