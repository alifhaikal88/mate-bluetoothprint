/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.net.SocketImpl
 *  java.net.SocketImplFactory
 */
package com.splunk.mint.network.socket;

import com.splunk.mint.Logger;
import com.splunk.mint.network.MonitorRegistry;
import com.splunk.mint.network.socket.MonitoringSocketImpl;
import java.net.SocketImpl;
import java.net.SocketImplFactory;

public class MonitoringSocketFactory
implements SocketImplFactory {
    private final MonitorRegistry registry;

    public MonitoringSocketFactory(MonitorRegistry monitorRegistry) {
        this.registry = monitorRegistry;
    }

    public SocketImpl createSocketImpl() {
        try {
            MonitoringSocketImpl monitoringSocketImpl = new MonitoringSocketImpl(this.registry);
            return monitoringSocketImpl;
        }
        catch (Exception exception) {
            Logger.logError("Could not create the Network Monitoring implementation, Network monitoring will be disabled.");
            throw new RuntimeException("Could not create the Network Monitoring implementation, Network monitoring will be disabled.");
        }
    }
}

