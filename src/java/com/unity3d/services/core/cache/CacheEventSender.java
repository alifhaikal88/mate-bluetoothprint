/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.cache.CacheEvent
 *  com.unity3d.services.core.webview.WebViewEventCategory
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  java.io.Serializable
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.cache;

import com.unity3d.services.core.cache.CacheEvent;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J'\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/unity3d/services/core/cache/CacheEventSender;", "Ljava/io/Serializable;", "eventSender", "Lcom/unity3d/services/core/webview/bridge/IEventSender;", "(Lcom/unity3d/services/core/webview/bridge/IEventSender;)V", "sendEvent", "", "eventId", "Lcom/unity3d/services/core/cache/CacheEvent;", "params", "", "", "(Lcom/unity3d/services/core/cache/CacheEvent;[Ljava/lang/Object;)Z", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class CacheEventSender
implements Serializable {
    private final IEventSender eventSender;

    public CacheEventSender(IEventSender iEventSender) {
        Intrinsics.checkNotNullParameter((Object)iEventSender, (String)"eventSender");
        this.eventSender = iEventSender;
    }

    public final /* varargs */ boolean sendEvent(CacheEvent cacheEvent, Object ... arrobject) {
        Intrinsics.checkNotNullParameter((Object)cacheEvent, (String)"eventId");
        Intrinsics.checkNotNullParameter((Object)arrobject, (String)"params");
        return this.eventSender.sendEvent((Enum)WebViewEventCategory.CACHE, (Enum)cacheEvent, Arrays.copyOf((Object[])arrobject, (int)arrobject.length));
    }
}

