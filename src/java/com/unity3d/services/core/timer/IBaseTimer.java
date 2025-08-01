/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.concurrent.ScheduledExecutorService
 */
package com.unity3d.services.core.timer;

import java.util.concurrent.ScheduledExecutorService;

public interface IBaseTimer {
    public void kill();

    public boolean pause();

    public boolean resume();

    public void start(ScheduledExecutorService var1);

    public void stop();
}

