/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.analytics.interfaces.IAnalytics
 *  java.lang.Object
 */
package com.unity3d.services.analytics.interfaces;

import com.unity3d.services.analytics.interfaces.IAnalytics;

public class Analytics {
    public static void initialize(IAnalytics iAnalytics) {
        com.unity3d.services.analytics.core.api.Analytics.setAnalyticsInterface(iAnalytics);
    }
}

