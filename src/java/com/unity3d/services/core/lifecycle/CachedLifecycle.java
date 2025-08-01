/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  com.unity3d.services.core.lifecycle.LifecycleCache
 *  java.lang.Object
 */
package com.unity3d.services.core.lifecycle;

import android.app.Application;
import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.lifecycle.LifecycleCache;
import com.unity3d.services.core.properties.ClientProperties;

public class CachedLifecycle {
    private static LifecycleCache _listener;

    public static LifecycleCache getLifecycleListener() {
        return _listener;
    }

    public static void register() {
        if (ClientProperties.getApplication() != null && CachedLifecycle.getLifecycleListener() == null) {
            CachedLifecycle.setLifecycleListener(new LifecycleCache(new ConfigurationReader()));
            ClientProperties.getApplication().registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)CachedLifecycle.getLifecycleListener());
        }
    }

    public static void setLifecycleListener(LifecycleCache lifecycleCache) {
        _listener = lifecycleCache;
    }

    public static void unregister() {
        if (ClientProperties.getApplication() != null && CachedLifecycle.getLifecycleListener() != null) {
            ClientProperties.getApplication().unregisterActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)CachedLifecycle.getLifecycleListener());
            CachedLifecycle.setLifecycleListener(null);
        }
    }
}

