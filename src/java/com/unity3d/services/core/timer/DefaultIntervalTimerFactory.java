/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.lifecycle.CachedLifecycle
 *  com.unity3d.services.core.lifecycle.LifecycleCache
 *  com.unity3d.services.core.timer.IIntervalTimer
 *  com.unity3d.services.core.timer.IIntervalTimerFactory
 *  com.unity3d.services.core.timer.IIntervalTimerListener
 *  com.unity3d.services.core.timer.IntervalTimer
 *  java.lang.Integer
 *  java.lang.Object
 */
package com.unity3d.services.core.timer;

import com.unity3d.services.core.lifecycle.CachedLifecycle;
import com.unity3d.services.core.lifecycle.LifecycleCache;
import com.unity3d.services.core.timer.IIntervalTimer;
import com.unity3d.services.core.timer.IIntervalTimerFactory;
import com.unity3d.services.core.timer.IIntervalTimerListener;
import com.unity3d.services.core.timer.IntervalTimer;

public class DefaultIntervalTimerFactory
implements IIntervalTimerFactory {
    public IIntervalTimer createTimer(Integer n2, Integer n3, IIntervalTimerListener iIntervalTimerListener) {
        return new IntervalTimer(n2, n3, iIntervalTimerListener, CachedLifecycle.getLifecycleListener());
    }
}

