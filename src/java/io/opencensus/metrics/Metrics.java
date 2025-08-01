/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.internal.Provider
 *  io.opencensus.metrics.MetricRegistry
 *  io.opencensus.metrics.MetricsComponent
 *  io.opencensus.metrics.export.ExportComponent
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.logging.Level
 *  java.util.logging.Logger
 *  javax.annotation.Nullable
 */
package io.opencensus.metrics;

import io.opencensus.internal.Provider;
import io.opencensus.metrics.MetricRegistry;
import io.opencensus.metrics.MetricsComponent;
import io.opencensus.metrics.export.ExportComponent;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

public final class Metrics {
    private static final Logger logger = Logger.getLogger((String)Metrics.class.getName());
    private static final MetricsComponent metricsComponent = Metrics.loadMetricsComponent(MetricsComponent.class.getClassLoader());

    private Metrics() {
    }

    public static ExportComponent getExportComponent() {
        return metricsComponent.getExportComponent();
    }

    public static MetricRegistry getMetricRegistry() {
        return metricsComponent.getMetricRegistry();
    }

    static MetricsComponent loadMetricsComponent(@Nullable ClassLoader classLoader) {
        try {
            MetricsComponent metricsComponent = (MetricsComponent)Provider.createInstance((Class)Class.forName((String)"io.opencensus.impl.metrics.MetricsComponentImpl", (boolean)true, (ClassLoader)classLoader), MetricsComponent.class);
            return metricsComponent;
        }
        catch (ClassNotFoundException classNotFoundException) {
            logger.log(Level.FINE, "Couldn't load full implementation for MetricsComponent, now trying to load lite implementation.", (Throwable)classNotFoundException);
            try {
                MetricsComponent metricsComponent = (MetricsComponent)Provider.createInstance((Class)Class.forName((String)"io.opencensus.impllite.metrics.MetricsComponentImplLite", (boolean)true, (ClassLoader)classLoader), MetricsComponent.class);
                return metricsComponent;
            }
            catch (ClassNotFoundException classNotFoundException2) {
                logger.log(Level.FINE, "Couldn't load lite implementation for MetricsComponent, now using default implementation for MetricsComponent.", (Throwable)classNotFoundException2);
                return MetricsComponent.newNoopMetricsComponent();
            }
        }
    }
}

