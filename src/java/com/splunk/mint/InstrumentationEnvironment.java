/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.splunk.mint;

public interface InstrumentationEnvironment {
    public void disableNetworkMonitoring();

    public boolean isAppliedAtBuildtime();

    public boolean isNetworkMonitoringDisabled();
}

