/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 */
package com.unity3d.services.ads.topics;

import kotlin.Metadata;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/unity3d/services/ads/topics/TopicsEvents;", "", "(Ljava/lang/String;I)V", "NOT_AVAILABLE", "TOPICS_AVAILABLE", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class TopicsEvents
extends Enum<TopicsEvents> {
    private static final /* synthetic */ TopicsEvents[] $VALUES;
    public static final /* enum */ TopicsEvents NOT_AVAILABLE = new TopicsEvents();
    public static final /* enum */ TopicsEvents TOPICS_AVAILABLE = new TopicsEvents();

    static {
        $VALUES = arrtopicsEvents = new TopicsEvents[]{TopicsEvents.NOT_AVAILABLE, TopicsEvents.TOPICS_AVAILABLE};
    }

    public static TopicsEvents valueOf(String string) {
        return (TopicsEvents)Enum.valueOf(TopicsEvents.class, (String)string);
    }

    public static TopicsEvents[] values() {
        return (TopicsEvents[])$VALUES.clone();
    }
}

