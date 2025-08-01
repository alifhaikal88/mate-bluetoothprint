/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  java.io.UnsupportedEncodingException
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.URLEncoder
 */
package com.unity3d.services.core.webview;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public class WebViewUrlBuilder {
    private final SDKMetricsSender _sdkMetricsSender = (SDKMetricsSender)Utilities.getService(SDKMetricsSender.class);
    private final String _urlWithQueryString;

    public WebViewUrlBuilder(String string, Configuration configuration) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("?platform=android");
        stringBuilder.append(this.buildQueryParam("origin", configuration.getWebViewUrl()));
        String string2 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string2);
        stringBuilder2.append(this.buildQueryParam("version", configuration.getWebViewVersion()));
        String string3 = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(string3);
        stringBuilder3.append(this.buildQueryParam("isNativeCollectingMetrics", String.valueOf((Object)configuration.areMetricsEnabledForCurrentSession())));
        String string4 = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(string);
        stringBuilder4.append(string4);
        this._urlWithQueryString = stringBuilder4.toString();
    }

    private String buildQueryParam(String string, String string2) {
        if (string2 != null) {
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append("&");
                stringBuilder.append(string);
                stringBuilder.append("=");
                stringBuilder.append(URLEncoder.encode((String)string2, (String)"UTF-8"));
                String string3 = stringBuilder.toString();
                return string3;
            }
            catch (UnsupportedEncodingException unsupportedEncodingException) {
                DeviceLog.exception(String.format((String)"Unsupported charset when encoding %s", (Object[])new Object[]{string}), (Exception)((Object)unsupportedEncodingException));
            }
        }
        return "";
    }

    public String getUrlWithQueryString() {
        return this._urlWithQueryString;
    }
}

