/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.util.Log
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.AnalyticsClient$LogLevel
 *  com.vungle.ads.internal.model.ConfigPayload
 *  com.vungle.ads.internal.model.ConfigPayload$Endpoints
 *  com.vungle.ads.internal.model.ConfigPayload$GDPRSettings
 *  com.vungle.ads.internal.model.ConfigPayload$LoadOptimizationSettings
 *  com.vungle.ads.internal.model.ConfigPayload$LogMetricsSettings
 *  com.vungle.ads.internal.model.ConfigPayload$ReportIncentivizedSettings
 *  com.vungle.ads.internal.model.ConfigPayload$Session
 *  com.vungle.ads.internal.model.ConfigPayload$Template
 *  com.vungle.ads.internal.model.ConfigPayload$ViewabilitySettings
 *  com.vungle.ads.internal.model.Placement
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Iterator
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal;

import android.net.Uri;
import android.util.Log;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.model.Placement;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u000f\u001a\u00020\u0004J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0014\u001a\u00020\u0004J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0016\u001a\u00020\rJ\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\rJ\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u001d\u001a\u00020\u0004J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001f\u001a\u00020\u0004J\b\u0010 \u001a\u0004\u0018\u00010\u0004J\u0006\u0010!\u001a\u00020\u0019J\u0006\u0010\"\u001a\u00020\rJ\u000e\u0010#\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010%\u001a\u00020\rJ\u0006\u0010&\u001a\u00020\rJ\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nJ\u0006\u0010'\u001a\u00020\rJ\r\u0010(\u001a\u00020\rH\u0001\u00a2\u0006\u0002\b)R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2={"Lcom/vungle/ads/internal/ConfigManager;", "", "()V", "TAG", "", "config", "Lcom/vungle/ads/internal/model/ConfigPayload;", "endpoints", "Lcom/vungle/ads/internal/model/ConfigPayload$Endpoints;", "placements", "", "Lcom/vungle/ads/internal/model/Placement;", "adLoadOptimizationEnabled", "", "getAdsEndpoint", "getConfigExtension", "getErrorLoggingEndpoint", "getGDPRButtonAccept", "getGDPRButtonDeny", "getGDPRConsentMessage", "getGDPRConsentMessageVersion", "getGDPRConsentTitle", "getGDPRIsCountryDataProtected", "getLogEndpoint", "getLogLevel", "", "getMetricsEnabled", "getMetricsEndpoint", "getMraidEndpoint", "getMraidJsVersion", "getPlacement", "id", "getRiEndpoint", "getSessionTimeoutInSecond", "heartbeatEnabled", "initWithConfig", "", "isReportIncentivizedEnabled", "omEnabled", "shouldDisableAdId", "validateEndpoints", "validateEndpoints$vungle_ads_release", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class ConfigManager {
    public static final ConfigManager INSTANCE = new ConfigManager();
    public static final String TAG = "ConfigManager";
    private static ConfigPayload config;
    private static ConfigPayload.Endpoints endpoints;
    private static List<Placement> placements;

    private ConfigManager() {
    }

    public final boolean adLoadOptimizationEnabled() {
        ConfigPayload.LoadOptimizationSettings loadOptimizationSettings;
        ConfigPayload configPayload = config;
        if (configPayload != null && (loadOptimizationSettings = configPayload.isAdDownloadOptEnabled()) != null) {
            return loadOptimizationSettings.getEnabled();
        }
        return false;
    }

    public final String getAdsEndpoint() {
        ConfigPayload.Endpoints endpoints = ConfigManager.endpoints;
        if (endpoints != null) {
            return endpoints.getAdsEndpoint();
        }
        return null;
    }

    public final String getConfigExtension() {
        String string;
        ConfigPayload configPayload = config;
        if (configPayload == null || (string = configPayload.getConfigExtension()) == null) {
            string = "";
        }
        return string;
    }

    public final String getErrorLoggingEndpoint() {
        ConfigPayload.Endpoints endpoints = ConfigManager.endpoints;
        if (endpoints != null) {
            return endpoints.getErrorLogsEndpoint();
        }
        return null;
    }

    public final String getGDPRButtonAccept() {
        ConfigPayload.GDPRSettings gDPRSettings;
        ConfigPayload configPayload = config;
        if (configPayload != null && (gDPRSettings = configPayload.getGdpr()) != null) {
            return gDPRSettings.getButtonAccept();
        }
        return null;
    }

    public final String getGDPRButtonDeny() {
        ConfigPayload.GDPRSettings gDPRSettings;
        ConfigPayload configPayload = config;
        if (configPayload != null && (gDPRSettings = configPayload.getGdpr()) != null) {
            return gDPRSettings.getButtonDeny();
        }
        return null;
    }

    public final String getGDPRConsentMessage() {
        ConfigPayload.GDPRSettings gDPRSettings;
        ConfigPayload configPayload = config;
        if (configPayload != null && (gDPRSettings = configPayload.getGdpr()) != null) {
            return gDPRSettings.getConsentMessage();
        }
        return null;
    }

    public final String getGDPRConsentMessageVersion() {
        ConfigPayload.GDPRSettings gDPRSettings;
        String string;
        ConfigPayload configPayload = config;
        if (configPayload == null || (gDPRSettings = configPayload.getGdpr()) == null || (string = gDPRSettings.getConsentMessageVersion()) == null) {
            string = "";
        }
        return string;
    }

    public final String getGDPRConsentTitle() {
        ConfigPayload.GDPRSettings gDPRSettings;
        ConfigPayload configPayload = config;
        if (configPayload != null && (gDPRSettings = configPayload.getGdpr()) != null) {
            return gDPRSettings.getConsentTitle();
        }
        return null;
    }

    public final boolean getGDPRIsCountryDataProtected() {
        ConfigPayload.GDPRSettings gDPRSettings;
        ConfigPayload configPayload = config;
        if (configPayload != null && (gDPRSettings = configPayload.getGdpr()) != null) {
            return gDPRSettings.isCountryDataProtected();
        }
        return false;
    }

    public final String getLogEndpoint() {
        ConfigPayload.Endpoints endpoints = ConfigManager.endpoints;
        if (endpoints != null) {
            return endpoints.getBiEndpoint();
        }
        return null;
    }

    public final int getLogLevel() {
        ConfigPayload.LogMetricsSettings logMetricsSettings;
        ConfigPayload configPayload = config;
        if (configPayload != null && (logMetricsSettings = configPayload.getLogMetricsSettings()) != null) {
            return logMetricsSettings.getErrorLogLevel();
        }
        return AnalyticsClient.LogLevel.ERROR_LOG_LEVEL_ERROR.getLevel();
    }

    public final boolean getMetricsEnabled() {
        ConfigPayload.LogMetricsSettings logMetricsSettings;
        ConfigPayload configPayload = config;
        if (configPayload != null && (logMetricsSettings = configPayload.getLogMetricsSettings()) != null) {
            return logMetricsSettings.getMetricsEnabled();
        }
        return false;
    }

    public final String getMetricsEndpoint() {
        ConfigPayload.Endpoints endpoints = ConfigManager.endpoints;
        if (endpoints != null) {
            return endpoints.getMetricsEndpoint();
        }
        return null;
    }

    public final String getMraidEndpoint() {
        ConfigPayload.Endpoints endpoints = ConfigManager.endpoints;
        if (endpoints != null) {
            return endpoints.getMraidEndpoint();
        }
        return null;
    }

    public final String getMraidJsVersion() {
        String string;
        block3 : {
            block2 : {
                String string2 = this.getMraidEndpoint();
                if (string2 == null) break block2;
                String string3 = Uri.parse((String)string2).getLastPathSegment();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("mraid_");
                stringBuilder.append(string3);
                string = stringBuilder.toString();
                if (string != null) break block3;
            }
            string = "mraid_1";
        }
        return string;
    }

    public final Placement getPlacement(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"id");
        List<Placement> list = placements;
        Placement placement = null;
        if (list != null) {
            Object object;
            block2 : {
                Object object2;
                Iterator iterator = ((Iterable)list).iterator();
                do {
                    boolean bl = iterator.hasNext();
                    object = null;
                    if (!bl) break block2;
                } while (!Intrinsics.areEqual((Object)((Placement)(object2 = iterator.next())).getReferenceId(), (Object)string));
                object = object2;
            }
            placement = (Placement)object;
        }
        return placement;
    }

    public final String getRiEndpoint() {
        ConfigPayload.Endpoints endpoints = ConfigManager.endpoints;
        if (endpoints != null) {
            return endpoints.getRiEndpoint();
        }
        return null;
    }

    public final int getSessionTimeoutInSecond() {
        ConfigPayload.Session session;
        ConfigPayload configPayload = config;
        if (configPayload != null && (session = configPayload.getSession()) != null) {
            return session.getTimeout();
        }
        return 900;
    }

    public final boolean heartbeatEnabled() {
        ConfigPayload.Template template;
        ConfigPayload configPayload = config;
        if (configPayload != null && (template = configPayload.getTemplate()) != null) {
            return template.getHeartbeatEnabled();
        }
        return false;
    }

    public final void initWithConfig(ConfigPayload configPayload) {
        Intrinsics.checkNotNullParameter((Object)configPayload, (String)"config");
        config = configPayload;
        endpoints = configPayload.getEndpoints();
        placements = configPayload.getPlacements();
    }

    public final boolean isReportIncentivizedEnabled() {
        ConfigPayload.ReportIncentivizedSettings reportIncentivizedSettings;
        ConfigPayload configPayload = config;
        if (configPayload != null && (reportIncentivizedSettings = configPayload.isReportIncentivizedEnabled()) != null) {
            return reportIncentivizedSettings.getEnabled();
        }
        return false;
    }

    public final boolean omEnabled() {
        ConfigPayload.ViewabilitySettings viewabilitySettings;
        ConfigPayload configPayload = config;
        if (configPayload != null && (viewabilitySettings = configPayload.getViewability()) != null) {
            return viewabilitySettings.getOm();
        }
        return false;
    }

    public final List<Placement> placements() {
        return placements;
    }

    public final boolean shouldDisableAdId() {
        Boolean bl;
        ConfigPayload configPayload = config;
        if (configPayload != null && (bl = configPayload.getDisableAdId()) != null) {
            return bl;
        }
        return true;
    }

    public final boolean validateEndpoints$vungle_ads_release() {
        CharSequence charSequence;
        String string;
        ConfigPayload.Endpoints endpoints;
        CharSequence charSequence2;
        boolean bl;
        String string2;
        ConfigPayload.Endpoints endpoints2;
        CharSequence charSequence3;
        ConfigPayload.Endpoints endpoints3 = ConfigManager.endpoints;
        String string3 = endpoints3 != null ? endpoints3.getAdsEndpoint() : null;
        CharSequence charSequence4 = string3;
        boolean bl2 = true;
        boolean bl3 = charSequence4 == null || charSequence4.length() == 0;
        if (bl3) {
            AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (int)122, (String)"The ads endpoint was not provided in the config.", null, null, null, (int)28, null);
            bl = false;
        } else {
            bl = true;
        }
        ConfigPayload.Endpoints endpoints4 = ConfigManager.endpoints;
        String string4 = endpoints4 != null ? endpoints4.getRiEndpoint() : null;
        CharSequence charSequence5 = string4;
        boolean bl4 = charSequence5 == null || charSequence5.length() == 0;
        if (bl4) {
            AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (int)123, (String)"The ri endpoint was not provided in the config.", null, null, null, (int)28, null);
        }
        boolean bl5 = (charSequence2 = (CharSequence)(string2 = (endpoints2 = ConfigManager.endpoints) != null ? endpoints2.getMraidEndpoint() : null)) == null || charSequence2.length() == 0;
        if (bl5) {
            AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (int)130, (String)"The mraid endpoint was not provided in the config.", null, null, null, (int)28, null);
            bl = false;
        }
        boolean bl6 = (charSequence = (CharSequence)(string = (endpoints = ConfigManager.endpoints) != null ? endpoints.getMetricsEndpoint() : null)) == null || charSequence.length() == 0;
        if (bl6) {
            AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (int)125, (String)"The metrics endpoint was not provided in the config.", null, null, null, (int)28, null);
        }
        ConfigPayload.Endpoints endpoints5 = ConfigManager.endpoints;
        String string5 = null;
        if (endpoints5 != null) {
            string5 = endpoints5.getErrorLogsEndpoint();
        }
        if ((charSequence3 = (CharSequence)string5) != null && charSequence3.length() != 0) {
            bl2 = false;
        }
        if (bl2) {
            Log.e((String)TAG, (String)"The error logging endpoint was not provided in the config.");
        }
        return bl;
    }
}

