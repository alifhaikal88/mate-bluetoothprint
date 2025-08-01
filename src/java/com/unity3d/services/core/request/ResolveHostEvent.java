/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.request;

public final class ResolveHostEvent
extends Enum<ResolveHostEvent> {
    private static final /* synthetic */ ResolveHostEvent[] $VALUES;
    public static final /* enum */ ResolveHostEvent COMPLETE;
    public static final /* enum */ ResolveHostEvent FAILED;

    static {
        ResolveHostEvent resolveHostEvent;
        ResolveHostEvent resolveHostEvent2;
        COMPLETE = resolveHostEvent = new ResolveHostEvent();
        FAILED = resolveHostEvent2 = new ResolveHostEvent();
        $VALUES = new ResolveHostEvent[]{resolveHostEvent, resolveHostEvent2};
    }

    public static ResolveHostEvent valueOf(String string) {
        return (ResolveHostEvent)Enum.valueOf(ResolveHostEvent.class, (String)string);
    }

    public static ResolveHostEvent[] values() {
        return (ResolveHostEvent[])$VALUES.clone();
    }
}

