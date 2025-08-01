/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 */
package com.unity3d.services.core.device;

import kotlin.Metadata;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003\u00a8\u0006\u0004"}, d2={"Lcom/unity3d/services/core/device/DeviceInfoEvent;", "", "(Ljava/lang/String;I)V", "VOLUME_CHANGED", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class DeviceInfoEvent
extends Enum<DeviceInfoEvent> {
    private static final /* synthetic */ DeviceInfoEvent[] $VALUES;
    public static final /* enum */ DeviceInfoEvent VOLUME_CHANGED = new DeviceInfoEvent();

    static {
        $VALUES = arrdeviceInfoEvent = new DeviceInfoEvent[]{DeviceInfoEvent.VOLUME_CHANGED};
    }

    public static DeviceInfoEvent valueOf(String string2) {
        return (DeviceInfoEvent)Enum.valueOf(DeviceInfoEvent.class, (String)string2);
    }

    public static DeviceInfoEvent[] values() {
        return (DeviceInfoEvent[])$VALUES.clone();
    }
}

