/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.ErrorState
 *  com.unity3d.services.core.configuration.IInitializationListener
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.configuration;

import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.IInitializationListener;

public interface IInitializationNotificationCenter {
    public void addListener(IInitializationListener var1);

    public void removeListener(IInitializationListener var1);

    public void triggerOnSdkInitializationFailed(String var1, ErrorState var2, int var3);

    public void triggerOnSdkInitialized();
}

