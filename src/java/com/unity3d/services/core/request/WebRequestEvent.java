/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.request;

public final class WebRequestEvent
extends Enum<WebRequestEvent> {
    private static final /* synthetic */ WebRequestEvent[] $VALUES;
    public static final /* enum */ WebRequestEvent COMPLETE;
    public static final /* enum */ WebRequestEvent FAILED;

    static {
        WebRequestEvent webRequestEvent;
        WebRequestEvent webRequestEvent2;
        COMPLETE = webRequestEvent = new WebRequestEvent();
        FAILED = webRequestEvent2 = new WebRequestEvent();
        $VALUES = new WebRequestEvent[]{webRequestEvent, webRequestEvent2};
    }

    public static WebRequestEvent valueOf(String string) {
        return (WebRequestEvent)Enum.valueOf(WebRequestEvent.class, (String)string);
    }

    public static WebRequestEvent[] values() {
        return (WebRequestEvent[])$VALUES.clone();
    }
}

