/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.lifecycle;

public final class LifecycleEvent
extends Enum<LifecycleEvent> {
    private static final /* synthetic */ LifecycleEvent[] $VALUES;
    public static final /* enum */ LifecycleEvent CREATED;
    public static final /* enum */ LifecycleEvent DESTROYED;
    public static final /* enum */ LifecycleEvent PAUSED;
    public static final /* enum */ LifecycleEvent RESUMED;
    public static final /* enum */ LifecycleEvent SAVE_INSTANCE_STATE;
    public static final /* enum */ LifecycleEvent STARTED;
    public static final /* enum */ LifecycleEvent STOPPED;

    static {
        LifecycleEvent lifecycleEvent;
        LifecycleEvent lifecycleEvent2;
        LifecycleEvent lifecycleEvent3;
        LifecycleEvent lifecycleEvent4;
        LifecycleEvent lifecycleEvent5;
        LifecycleEvent lifecycleEvent6;
        LifecycleEvent lifecycleEvent7;
        CREATED = lifecycleEvent6 = new LifecycleEvent();
        STARTED = lifecycleEvent5 = new LifecycleEvent();
        RESUMED = lifecycleEvent = new LifecycleEvent();
        PAUSED = lifecycleEvent7 = new LifecycleEvent();
        STOPPED = lifecycleEvent4 = new LifecycleEvent();
        SAVE_INSTANCE_STATE = lifecycleEvent3 = new LifecycleEvent();
        DESTROYED = lifecycleEvent2 = new LifecycleEvent();
        $VALUES = new LifecycleEvent[]{lifecycleEvent6, lifecycleEvent5, lifecycleEvent, lifecycleEvent7, lifecycleEvent4, lifecycleEvent3, lifecycleEvent2};
    }

    public static LifecycleEvent valueOf(String string2) {
        return (LifecycleEvent)Enum.valueOf(LifecycleEvent.class, (String)string2);
    }

    public static LifecycleEvent[] values() {
        return (LifecycleEvent[])$VALUES.clone();
    }
}

