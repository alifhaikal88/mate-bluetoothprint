/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.adplayer.ExposedFunctionLocation
 *  java.lang.Object
 *  kotlin.Metadata
 */
package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.ExposedFunctionLocation;
import kotlin.Metadata;

@Metadata(d1={"\u0000\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2={"LOAD_EVENTS", "", "Lcom/unity3d/ads/adplayer/ExposedFunctionLocation;", "[Lcom/unity3d/ads/adplayer/ExposedFunctionLocation;", "REQUEST_EVENTS", "SHOW_EVENTS", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class WebViewAdPlayerKt {
    private static final ExposedFunctionLocation[] LOAD_EVENTS;
    private static final ExposedFunctionLocation[] REQUEST_EVENTS;
    private static final ExposedFunctionLocation[] SHOW_EVENTS;

    static {
        ExposedFunctionLocation[] arrexposedFunctionLocation = new ExposedFunctionLocation[]{ExposedFunctionLocation.STARTED, ExposedFunctionLocation.CLICKED, ExposedFunctionLocation.COMPLETED, ExposedFunctionLocation.FAILED, ExposedFunctionLocation.CANCEL_SHOW_TIMEOUT};
        SHOW_EVENTS = arrexposedFunctionLocation;
        ExposedFunctionLocation[] arrexposedFunctionLocation2 = new ExposedFunctionLocation[]{ExposedFunctionLocation.LOAD_COMPLETE, ExposedFunctionLocation.LOAD_ERROR};
        LOAD_EVENTS = arrexposedFunctionLocation2;
        ExposedFunctionLocation[] arrexposedFunctionLocation3 = new ExposedFunctionLocation[]{ExposedFunctionLocation.REQUEST_GET, ExposedFunctionLocation.REQUEST_POST, ExposedFunctionLocation.REQUEST_HEAD};
        REQUEST_EVENTS = arrexposedFunctionLocation3;
    }

    public static final /* synthetic */ ExposedFunctionLocation[] access$getLOAD_EVENTS$p() {
        return LOAD_EVENTS;
    }

    public static final /* synthetic */ ExposedFunctionLocation[] access$getREQUEST_EVENTS$p() {
        return REQUEST_EVENTS;
    }

    public static final /* synthetic */ ExposedFunctionLocation[] access$getSHOW_EVENTS$p() {
        return SHOW_EVENTS;
    }
}

