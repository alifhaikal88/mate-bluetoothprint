/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.broadcast;

public final class BroadcastEvent
extends Enum<BroadcastEvent> {
    private static final /* synthetic */ BroadcastEvent[] $VALUES;
    public static final /* enum */ BroadcastEvent ACTION;

    static {
        BroadcastEvent broadcastEvent;
        ACTION = broadcastEvent = new BroadcastEvent();
        $VALUES = new BroadcastEvent[]{broadcastEvent};
    }

    public static BroadcastEvent valueOf(String string2) {
        return (BroadcastEvent)Enum.valueOf(BroadcastEvent.class, (String)string2);
    }

    public static BroadcastEvent[] values() {
        return (BroadcastEvent[])$VALUES.clone();
    }
}

