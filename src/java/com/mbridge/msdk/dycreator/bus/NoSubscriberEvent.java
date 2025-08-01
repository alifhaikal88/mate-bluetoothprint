/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.dycreator.bus.EventBus
 *  java.lang.Object
 */
package com.mbridge.msdk.dycreator.bus;

import com.mbridge.msdk.dycreator.bus.EventBus;

public final class NoSubscriberEvent {
    public final EventBus eventBus;
    public final Object originalEvent;

    public NoSubscriberEvent(EventBus eventBus, Object object) {
        this.eventBus = eventBus;
        this.originalEvent = object;
    }
}

