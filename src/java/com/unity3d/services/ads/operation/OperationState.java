/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.Configuration
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.UUID
 *  java.util.concurrent.TimeUnit
 */
package com.unity3d.services.ads.operation;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.timer.BaseTimer;
import com.unity3d.services.core.webview.bridge.IWebViewSharedObject;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class OperationState
implements IWebViewSharedObject {
    private static String _emptyPlacementId = "";
    public Configuration configuration;
    public String id;
    public String placementId;
    public long startTime;
    public BaseTimer timeoutTimer;

    public OperationState(String string, Configuration configuration) {
        if (string == null) {
            string = _emptyPlacementId;
        }
        this.placementId = string;
        this.configuration = configuration;
        this.id = UUID.randomUUID().toString();
    }

    public long duration() {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.startTime);
    }

    @Override
    public String getId() {
        return this.id;
    }

    public void start() {
        this.startTime = System.nanoTime();
    }
}

