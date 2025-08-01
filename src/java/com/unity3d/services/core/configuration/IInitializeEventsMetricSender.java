/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.unity3d.services.core.configuration;

import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.request.metrics.Metric;
import java.util.Map;

public interface IInitializeEventsMetricSender {
    public Long configRequestDuration();

    public void didConfigRequestEnd(boolean var1);

    public void didConfigRequestStart();

    public void didInitStart();

    public void didPrivacyConfigRequestEnd(boolean var1);

    public void didPrivacyConfigRequestStart();

    public Long duration();

    public Map<String, String> getRetryTags();

    public Long initializationStartTimeStamp();

    public void onRetryConfig();

    public void onRetryWebview();

    public Long privacyConfigDuration();

    public void sdkDidInitialize();

    public void sdkInitializeFailed(String var1, ErrorState var2);

    public void sdkTokenDidBecomeAvailableWithConfig(boolean var1);

    public void sendMetric(Metric var1);

    public Long tokenDuration();
}

