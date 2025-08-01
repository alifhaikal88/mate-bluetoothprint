/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.unity3d.services.core.request.metrics;

import android.text.TextUtils;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.InitializationStatusReader;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.MetricSender;
import com.unity3d.services.core.request.metrics.MetricSenderWithBatch;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public final class SDKMetrics {
    private static final String NULL_INSTANCE_METRICS_URL = "nullInstanceMetricsUrl";
    private static MetricSenderWithBatch _batchedSender;
    private static final AtomicBoolean _configurationIsSet;
    private static SDKMetricsSender _instance;

    static {
        _configurationIsSet = new AtomicBoolean(false);
    }

    public static SDKMetricsSender getInstance() {
        Class<SDKMetrics> class_ = SDKMetrics.class;
        synchronized (SDKMetrics.class) {
            if (_instance == null) {
                _instance = new NullInstance(null);
            }
            if (_batchedSender == null) {
                _batchedSender = new MetricSenderWithBatch(_instance, new InitializationStatusReader());
            }
            MetricSenderWithBatch metricSenderWithBatch = _batchedSender;
            // ** MonitorExit[var2] (shouldn't be in output)
            return metricSenderWithBatch;
        }
    }

    private static boolean isAllowedToSetConfiguration(Configuration configuration) {
        return !TextUtils.isEmpty((CharSequence)configuration.getMetricsUrl()) && _configurationIsSet.compareAndSet(false, true);
    }

    public static void setConfiguration(Configuration configuration) {
        if (configuration == null) {
            DeviceLog.debug("Metrics will not be sent from the device for this session due to misconfiguration");
            return;
        }
        if (!SDKMetrics.isAllowedToSetConfiguration(configuration)) {
            return;
        }
        SDKMetricsSender sDKMetricsSender = _instance;
        if (sDKMetricsSender instanceof MetricSender) {
            ((MetricSender)sDKMetricsSender).shutdown();
        }
        if (configuration.areMetricsEnabledForCurrentSession().booleanValue()) {
            _instance = new MetricSender(configuration, new InitializationStatusReader());
        } else {
            DeviceLog.debug("Metrics will not be sent from the device for this session");
            _instance = new NullInstance(NULL_INSTANCE_METRICS_URL);
        }
        MetricSenderWithBatch metricSenderWithBatch = _batchedSender;
        if (metricSenderWithBatch == null) {
            _batchedSender = new MetricSenderWithBatch(_instance, new InitializationStatusReader());
        } else {
            metricSenderWithBatch.updateOriginal(_instance);
        }
        _batchedSender.sendQueueIfNeeded();
    }

    private static final class NullInstance
    implements SDKMetricsSender {
        private final String _metricEndpoint;

        public NullInstance(String string2) {
            this._metricEndpoint = string2;
        }

        @Override
        public String getMetricEndPoint() {
            return this._metricEndpoint;
        }

        @Override
        public void sendEvent(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Metric ");
            stringBuilder.append(string2);
            stringBuilder.append(" was skipped from being sent");
            DeviceLog.debug(stringBuilder.toString());
        }

        @Override
        public void sendEvent(String string2, String string3, Map<String, String> map) {
            this.sendEvent(string2);
        }

        public void sendEvent(String string2, Map<String, String> map) {
            this.sendEvent(string2);
        }

        @Override
        public void sendMetric(Metric metric) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Metric ");
            stringBuilder.append((Object)metric);
            stringBuilder.append(" was skipped from being sent");
            DeviceLog.debug(stringBuilder.toString());
        }

        @Override
        public void sendMetricWithInitState(Metric metric) {
            this.sendMetric(metric);
        }

        @Override
        public void sendMetrics(List<Metric> list) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Metrics: ");
            stringBuilder.append(list);
            stringBuilder.append(" was skipped from being sent");
            DeviceLog.debug(stringBuilder.toString());
        }
    }

}

